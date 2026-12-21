package com.omegabot.ui;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.DialogWindowProvider;
import androidx.core.view.WindowCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.omegabot.core.OmegaActivityFeed;
import com.omegabot.core.OmegaControl;
import com.omegabot.core.OmegaEngine;
import com.omegabot.core.OmegaPlanner;
import com.omegabot.core.Plan;
import com.omegabot.core.PlanState;
import com.omegabot.core.PlanStep;
import com.omegabot.core.ProactiveEngine;
import com.omegabot.core.StepStatus;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.service.SessionUnreadStore;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: OmegaEngineUi.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000x\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\u001a\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004\u001a9\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0002\u0010\u0016\u001a=\u0010\u0017\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0007¢\u0006\u0002\u0010\u001c\u001a\u0015\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u001eH\u0003¢\u0006\u0002\u0010\u001f\u001a?\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b%\u0010&\u001a=\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020*2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010+\u001a\u00020,2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0003¢\u0006\u0002\u0010-\u001a%\u0010.\u001a\u00020\u00062\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u00100\u001a\u001f\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00022\u0006\u00103\u001a\u00020,H\u0007¢\u0006\u0004\b4\u00105¨\u00066²\u0006\n\u00107\u001a\u00020\bX\u008a\u0084\u0002²\u0006\u0010\u00108\u001a\b\u0012\u0004\u0012\u00020:09X\u008a\u0084\u0002²\u0006\u0010\u0010;\u001a\b\u0012\u0004\u0012\u00020<09X\u008a\u0084\u0002²\u0006\u0010\u0010=\u001a\b\u0012\u0004\u0012\u00020>09X\u008a\u0084\u0002²\u0006\u0010\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00120@X\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0014X\u008a\u008e\u0002"}, d2 = {"engineTint", "Lkotlin/Pair;", "Landroidx/compose/ui/graphics/Color;", "st", "Lcom/omegabot/core/OmegaEngine$Status;", "OmegaEngineOrb", "", "snapshot", "Lcom/omegabot/core/OmegaEngine$Snapshot;", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "orbSize", "Landroidx/compose/ui/unit/Dp;", "OmegaEngineOrb--jt2gSs", "(Lcom/omegabot/core/OmegaEngine$Snapshot;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/Composer;II)V", "mins", "", "since", "", MainScreenWatch.KEY_NOW, "(Ljava/lang/Long;J)Ljava/lang/String;", "OmegaEngineSheet", "onDismiss", "onOpenSession", "Lkotlin/Function1;", "onConfigureModel", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "StepMark", "Lcom/omegabot/core/OmegaActivityFeed$State;", "(Lcom/omegabot/core/OmegaActivityFeed$State;Landroidx/compose/runtime/Composer;I)V", "StatTile", "label", "value", "dot", "valueColor", "StatTile-x3qM97A", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Landroidx/compose/runtime/Composer;II)V", "BigAction", "text", "glyph", "Lcom/omegabot/ui/OmegaGlyphDef;", "danger", "", "(Ljava/lang/String;Lcom/omegabot/ui/OmegaGlyphDef;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "OmegaModelBanner", "onConfigure", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "OmegaSheetSystemBars", "color", "dark", "OmegaSheetSystemBars-Iv8Zu3U", "(JZLandroidx/compose/runtime/Composer;I)V", "app_githubDebug", "snap", "steps", "", "Lcom/omegabot/core/OmegaActivityFeed$Step;", "plans", "Lcom/omegabot/core/Plan;", "sugs", "Lcom/omegabot/core/Suggestion;", "unreadIds", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaEngineUiKt {

    /* JADX INFO: compiled from: OmegaEngineUi.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OmegaEngine.Status.values().length];
            try {
                iArr[OmegaEngine.Status.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[OmegaEngine.Status.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[OmegaEngine.Status.FULL_AUTO.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[OmegaEngine.Status.UNAVAILABLE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OmegaActivityFeed.State.values().length];
            try {
                iArr2[OmegaActivityFeed.State.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[OmegaActivityFeed.State.OK.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[OmegaActivityFeed.State.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[OmegaActivityFeed.State.CANCELLED.ordinal()] = 4;
            } catch (NoSuchFieldError e8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BigAction$lambda$22(String str, OmegaGlyphDef omegaGlyphDef, Modifier modifier, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        BigAction(str, omegaGlyphDef, modifier, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaEngineOrb__jt2gSs$lambda$3(OmegaEngine.Snapshot snapshot, Function0 function0, Modifier modifier, float f, int i, int i2, Composer composer, int i3) {
        m9185OmegaEngineOrbjt2gSs(snapshot, function0, modifier, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaEngineSheet$lambda$14(Function0 function0, Function1 function1, Function0 function2, int i, Composer composer, int i2) {
        OmegaEngineSheet(function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaModelBanner$lambda$26(Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        OmegaModelBanner(function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaSheetSystemBars_Iv8Zu3U$lambda$30(long j, boolean z, int i, Composer composer, int i2) {
        m9186OmegaSheetSystemBarsIv8Zu3U(j, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatTile_x3qM97A$lambda$20(String str, String str2, Modifier modifier, Color color, Color color2, int i, int i2, Composer composer, int i3) {
        m9187StatTilex3qM97A(str, str2, modifier, color, color2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepMark$lambda$17(OmegaActivityFeed.State state, int i, Composer composer, int i2) {
        StepMark(state, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Pair<Color, Color> engineTint(OmegaEngine.Status st) {
        Intrinsics.checkNotNullParameter(st, "st");
        switch (WhenMappings.$EnumSwitchMapping$0[st.ordinal()]) {
            case 1:
                return TuplesKt.to(Color.m5193boximpl(ColorKt.Color(4290032828L)), Color.m5193boximpl(ColorKt.Color(4284374630L)));
            case 2:
                return TuplesKt.to(Color.m5193boximpl(ColorKt.Color(4283096704L)), Color.m5193boximpl(ColorKt.Color(4279149425L)));
            case 3:
                return TuplesKt.to(Color.m5193boximpl(ColorKt.Color(4290356991L)), Color.m5193boximpl(ColorKt.Color(4285353215L)));
            case 4:
                return TuplesKt.to(Color.m5193boximpl(ColorKt.Color(4294951245L)), Color.m5193boximpl(ColorKt.Color(4294937149L)));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: OmegaEngineOrb--jt2gSs, reason: not valid java name */
    public static final void m9185OmegaEngineOrbjt2gSs(final OmegaEngine.Snapshot snapshot, final Function0<Unit> onClick, Modifier modifier, float orbSize, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        float f;
        float orbSize2;
        String str;
        Function0<ComposeUiNode> function0;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer $composer2 = $composer.startRestartGroup(1284364491);
        ComposerKt.sourceInformation($composer2, "C(OmegaEngineOrb)P(3,1!,2:c#ui.unit.Dp)79@3804L29,78@3713L508:OmegaEngineUi.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(snapshot) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onClick) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            f = orbSize;
        } else if (($changed & 3072) == 0) {
            f = orbSize;
            $dirty |= $composer2.changed(f) ? 2048 : 1024;
        } else {
            f = orbSize;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            orbSize2 = f;
        } else {
            Modifier modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            orbSize2 = i3 != 0 ? Dp.m7946constructorimpl(24) : f;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1284364491, $dirty2, -1, "com.omegabot.ui.OmegaEngineOrb (OmegaEngineUi.kt:74)");
            }
            Pair<Color, Color> pairEngineTint = engineTint(snapshot.getStatus());
            long a = pairEngineTint.component1().m5213unboximpl();
            long b = pairEngineTint.component2().m5213unboximpl();
            boolean running = snapshot.getStatus() == OmegaEngine.Status.RUNNING;
            String label = snapshot.getStatus().getLabel();
            if (snapshot.getUnread() > 0) {
                str = ScheduledTaskDetailModel.CARD_SEPARATOR + OmegaNavBarsKt.badgeText(snapshot.getUnread()) + " 条未读";
            } else {
                str = "";
            }
            final String desc = "Omega 引擎 · " + label + str;
            Modifier modifierPressable$default = OmegaMotionKt.pressable$default(ClipKt.clip(SizeKt.m887size3ABfNKs(modifier4, Dp.m7946constructorimpl(44)), RoundedCornerShapeKt.getCircleShape()), false, false, onClick, 3, null);
            $composer2.startReplaceGroup(2061385176);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaEngineUi.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(desc);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaEngineUiKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaEngineUiKt.OmegaEngineOrb__jt2gSs$lambda$1$lambda$0(desc, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = TestTagKt.testTag(SemanticsModifierKt.semantics$default(modifierPressable$default, false, (Function1) it$iv, 1, null), "omega_engine_orb");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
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
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i5 = ((48 >> 6) & 112) | 6;
            BoxScope $this$OmegaEngineOrb__jt2gSs_u24lambda_u242 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1466620998, "C82@3924L191,87@4124L91:OmegaEngineUi.kt#ekthvz");
            OmegaComponentsKt.m9140OmegaOrbmoGryEg(running ? OrbState.ACTING : OrbState.IDLE, null, orbSize2, 0.0f, Color.m5193boximpl(a), Color.m5193boximpl(b), running ? 1100 : 3800, $composer2, ($dirty2 >> 3) & 896, 10);
            OmegaNavBarsKt.OmegaBadge(snapshot.getUnread(), OffsetKt.m789offsetVpY3zN4($this$OmegaEngineOrb__jt2gSs_u24lambda_u242.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m7946constructorimpl(-2), Dp.m7946constructorimpl(4)), $composer2, 0, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final float f2 = orbSize2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaEngineUiKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaEngineUiKt.OmegaEngineOrb__jt2gSs$lambda$3(snapshot, onClick, modifier5, f2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaEngineOrb__jt2gSs$lambda$1$lambda$0(String $desc, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, $desc);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String mins(Long since, long now) {
        StringBuilder sbAppend;
        String str;
        if (since == null) {
            return "";
        }
        long m = RangesKt.coerceAtLeast((now - since.longValue()) / ((long) 60000), 0L);
        if (m < 1) {
            return "刚刚开始";
        }
        if (m < 60) {
            sbAppend = new StringBuilder().append("后台运行 ").append(m);
            str = " 分钟";
        } else {
            long j = 60;
            sbAppend = new StringBuilder().append("后台运行 ").append(m / j).append(" 小时 ").append(m % j);
            str = " 分";
        }
        return sbAppend.append(str).toString();
    }

    public static final void OmegaEngineSheet(Function0<Unit> onDismiss, final Function1<? super String, Unit> onOpenSession, final Function0<Unit> onConfigureModel, Composer $composer, final int $changed) {
        Composer $composer2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onOpenSession, "onOpenSession");
        Intrinsics.checkNotNullParameter(onConfigureModel, "onConfigureModel");
        Composer $composer3 = $composer.startRestartGroup(-1232875589);
        ComposerKt.sourceInformation($composer3, "C(OmegaEngineSheet)P(1,2)105@4837L7,106@4872L7,107@4898L22,108@4955L16,109@5013L16,110@5066L16,111@5127L16,112@5214L16,113@5246L59,114@5331L68,114@5310L89,115@5416L59,116@5490L52,121@5753L9677,117@5547L9883:OmegaEngineUi.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(onDismiss) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onOpenSession) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onConfigureModel) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1232875589, $dirty2, -1, "com.omegabot.ui.OmegaEngineSheet (OmegaEngineUi.kt:104)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx = (Context) objConsume;
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume2;
            OmegaHaptics haptics = OmegaNavKt.rememberOmegaHaptics($composer3, 0);
            State snap$delegate = SnapshotStateKt.collectAsState(OmegaEngine.INSTANCE.getState(), null, $composer3, 0, 1);
            State steps$delegate = SnapshotStateKt.collectAsState(OmegaActivityFeed.INSTANCE.getSteps(), null, $composer3, 0, 1);
            State plans$delegate = SnapshotStateKt.collectAsState(OmegaPlanner.INSTANCE.getPlans(), null, $composer3, 0, 1);
            State sugs$delegate = SnapshotStateKt.collectAsState(ProactiveEngine.INSTANCE.getSuggestions(), null, $composer3, 0, 1);
            State unreadIds$delegate = SnapshotStateKt.collectAsState(SessionUnreadStore.INSTANCE.getIds(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(-130963018);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaEngineUi.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotLongStateKt.mutableLongStateOf(System.currentTimeMillis());
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableLongState now$delegate = (MutableLongState) it$iv;
            $composer3.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-130960289);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaEngineUi.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = (Function2) new OmegaEngineUiKt$OmegaEngineSheet$1$1(now$delegate, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv2, $composer3, 6);
            SheetState sheet = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer3, 6, 2);
            $composer3.startReplaceGroup(-130955217);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaEngineUi.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new SimpleDateFormat("HH:mm", Locale.CHINA);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            SimpleDateFormat fmt = (SimpleDateFormat) it$iv3;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            function0 = onDismiss;
            ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(onDismiss, TestTagKt.testTag(Modifier.INSTANCE, "omega_engine_sheet"), sheet, 0.0f, null, s.getDark() ? s.m9389getSurface0d7_KjU() : Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1187632360, true, new AnonymousClass2(s, onDismiss, onConfigureModel, haptics, ctx, snap$delegate, now$delegate, plans$delegate, steps$delegate, fmt, sugs$delegate, unreadIds$delegate, onOpenSession), $composer2, 54), $composer2, ($dirty2 & 14) | 48, 384, 4056);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            function0 = onDismiss;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaEngineUiKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaEngineUiKt.OmegaEngineSheet$lambda$14(function0, onOpenSession, onConfigureModel, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaEngine.Snapshot OmegaEngineSheet$lambda$4(State<OmegaEngine.Snapshot> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaEngine.Snapshot) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<OmegaActivityFeed.Step> OmegaEngineSheet$lambda$5(State<? extends List<OmegaActivityFeed.Step>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Plan> OmegaEngineSheet$lambda$6(State<? extends List<Plan>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<com.omegabot.core.Suggestion> OmegaEngineSheet$lambda$7(State<? extends List<com.omegabot.core.Suggestion>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> OmegaEngineSheet$lambda$8(State<? extends Set<String>> state) {
        Object thisObj$iv = state.getValue();
        return (Set) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long OmegaEngineSheet$lambda$10(MutableLongState $now$delegate) {
        MutableLongState $this$getValue$iv = $now$delegate;
        return $this$getValue$iv.getLongValue();
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaEngineUi.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ SimpleDateFormat $fmt;
        final /* synthetic */ OmegaHaptics $haptics;
        final /* synthetic */ MutableLongState $now$delegate;
        final /* synthetic */ Function0<Unit> $onConfigureModel;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ Function1<String, Unit> $onOpenSession;
        final /* synthetic */ State<List<Plan>> $plans$delegate;
        final /* synthetic */ OmegaSkin $s;
        final /* synthetic */ State<OmegaEngine.Snapshot> $snap$delegate;
        final /* synthetic */ State<List<OmegaActivityFeed.Step>> $steps$delegate;
        final /* synthetic */ State<List<com.omegabot.core.Suggestion>> $sugs$delegate;
        final /* synthetic */ State<Set<String>> $unreadIds$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(OmegaSkin omegaSkin, Function0<Unit> function0, Function0<Unit> function1, OmegaHaptics omegaHaptics, Context context, State<OmegaEngine.Snapshot> state, MutableLongState mutableLongState, State<? extends List<Plan>> state2, State<? extends List<OmegaActivityFeed.Step>> state3, SimpleDateFormat simpleDateFormat, State<? extends List<com.omegabot.core.Suggestion>> state4, State<? extends Set<String>> state5, Function1<? super String, Unit> function2) {
            this.$s = omegaSkin;
            this.$onDismiss = function0;
            this.$onConfigureModel = function1;
            this.$haptics = omegaHaptics;
            this.$ctx = context;
            this.$snap$delegate = state;
            this.$now$delegate = mutableLongState;
            this.$plans$delegate = state2;
            this.$steps$delegate = state3;
            this.$fmt = simpleDateFormat;
            this.$sugs$delegate = state4;
            this.$unreadIds$delegate = state5;
            this.$onOpenSession = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:103:0x081f  */
        /* JADX WARN: Code duplicated, block: B:106:0x08c8  */
        /* JADX WARN: Code duplicated, block: B:107:0x08d9  */
        /* JADX WARN: Code duplicated, block: B:110:0x0a36  */
        /* JADX WARN: Code duplicated, block: B:113:0x0a42  */
        /* JADX WARN: Code duplicated, block: B:114:0x0a48  */
        /* JADX WARN: Code duplicated, block: B:125:0x0b53  */
        /* JADX WARN: Code duplicated, block: B:131:0x0b90  */
        /* JADX WARN: Code duplicated, block: B:133:0x0baa  */
        /* JADX WARN: Code duplicated, block: B:140:0x0c0a  */
        /* JADX WARN: Code duplicated, block: B:143:0x0c69  */
        /* JADX WARN: Code duplicated, block: B:144:0x0c6e  */
        /* JADX WARN: Code duplicated, block: B:145:0x0c73  */
        /* JADX WARN: Code duplicated, block: B:148:0x0d3f  */
        /* JADX WARN: Code duplicated, block: B:151:0x0d4b  */
        /* JADX WARN: Code duplicated, block: B:152:0x0d51  */
        /* JADX WARN: Code duplicated, block: B:163:0x0df6  */
        /* JADX WARN: Code duplicated, block: B:164:0x0df9  */
        /* JADX WARN: Code duplicated, block: B:167:0x0e17  */
        /* JADX WARN: Code duplicated, block: B:168:0x0e1c  */
        /* JADX WARN: Code duplicated, block: B:171:0x0e8c  */
        /* JADX WARN: Code duplicated, block: B:172:0x0e97  */
        /* JADX WARN: Code duplicated, block: B:176:0x0ee2  */
        /* JADX WARN: Code duplicated, block: B:178:0x0ef4  */
        /* JADX WARN: Code duplicated, block: B:179:0x0ef6  */
        /* JADX WARN: Code duplicated, block: B:182:0x0efa A[LOOP:0: B:174:0x0edc->B:182:0x0efa, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:186:0x0f25  */
        /* JADX WARN: Code duplicated, block: B:187:0x0f2a  */
        /* JADX WARN: Code duplicated, block: B:190:0x0fdc  */
        /* JADX WARN: Code duplicated, block: B:193:0x0fe8  */
        /* JADX WARN: Code duplicated, block: B:194:0x0fee  */
        /* JADX WARN: Code duplicated, block: B:205:0x1106  */
        /* JADX WARN: Code duplicated, block: B:208:0x1112  */
        /* JADX WARN: Code duplicated, block: B:209:0x1118  */
        /* JADX WARN: Code duplicated, block: B:220:0x11b6  */
        /* JADX WARN: Code duplicated, block: B:221:0x11f0  */
        /* JADX WARN: Code duplicated, block: B:224:0x128e  */
        /* JADX WARN: Code duplicated, block: B:229:0x12a4  */
        /* JADX WARN: Code duplicated, block: B:232:0x12af  */
        /* JADX WARN: Code duplicated, block: B:234:0x12c5  */
        /* JADX WARN: Code duplicated, block: B:238:0x12d0  */
        /* JADX WARN: Code duplicated, block: B:242:0x12d7  */
        /* JADX WARN: Code duplicated, block: B:247:0x1351  */
        /* JADX WARN: Code duplicated, block: B:256:0x13f5  */
        /* JADX WARN: Code duplicated, block: B:258:0x1490  */
        /* JADX WARN: Code duplicated, block: B:261:0x149c  */
        /* JADX WARN: Code duplicated, block: B:262:0x14a2  */
        /* JADX WARN: Code duplicated, block: B:273:0x15d2  */
        /* JADX WARN: Code duplicated, block: B:274:0x15da  */
        /* JADX WARN: Code duplicated, block: B:278:0x1658  */
        /* JADX WARN: Code duplicated, block: B:280:0x1664  */
        /* JADX WARN: Code duplicated, block: B:285:0x167b  */
        /* JADX WARN: Code duplicated, block: B:288:0x1685  */
        /* JADX WARN: Code duplicated, block: B:290:0x1699  */
        /* JADX WARN: Code duplicated, block: B:291:0x169b  */
        /* JADX WARN: Code duplicated, block: B:294:0x16a0 A[LOOP:4: B:286:0x167f->B:294:0x16a0, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:297:0x16ac  */
        /* JADX WARN: Code duplicated, block: B:298:0x16ae  */
        /* JADX WARN: Code duplicated, block: B:301:0x16b5  */
        /* JADX WARN: Code duplicated, block: B:302:0x16b8  */
        /* JADX WARN: Code duplicated, block: B:306:0x16c9  */
        /* JADX WARN: Code duplicated, block: B:307:0x16cd  */
        /* JADX WARN: Code duplicated, block: B:309:0x1755  */
        /* JADX WARN: Code duplicated, block: B:312:0x1761  */
        /* JADX WARN: Code duplicated, block: B:313:0x1767  */
        /* JADX WARN: Code duplicated, block: B:316:0x179a  */
        /* JADX WARN: Code duplicated, block: B:320:0x17b0 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:326:0x18de  */
        /* JADX WARN: Code duplicated, block: B:328:0x18f4  */
        /* JADX WARN: Code duplicated, block: B:32:0x025a  */
        /* JADX WARN: Code duplicated, block: B:332:0x191a  */
        /* JADX WARN: Code duplicated, block: B:336:0x1930  */
        /* JADX WARN: Code duplicated, block: B:338:0x19b4  */
        /* JADX WARN: Code duplicated, block: B:341:0x19c0  */
        /* JADX WARN: Code duplicated, block: B:342:0x19c6  */
        /* JADX WARN: Code duplicated, block: B:345:0x19f9  */
        /* JADX WARN: Code duplicated, block: B:349:0x1a0f A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:353:0x1af7  */
        /* JADX WARN: Code duplicated, block: B:355:0x1b66  */
        /* JADX WARN: Code duplicated, block: B:356:0x1b78  */
        /* JADX WARN: Code duplicated, block: B:358:0x1bb7  */
        /* JADX WARN: Code duplicated, block: B:35:0x0266  */
        /* JADX WARN: Code duplicated, block: B:362:0x1cac  */
        /* JADX WARN: Code duplicated, block: B:365:0x1cb8  */
        /* JADX WARN: Code duplicated, block: B:366:0x1cbe  */
        /* JADX WARN: Code duplicated, block: B:369:0x1cf1  */
        /* JADX WARN: Code duplicated, block: B:36:0x026c  */
        /* JADX WARN: Code duplicated, block: B:373:0x1d07 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:377:0x1d5f  */
        /* JADX WARN: Code duplicated, block: B:378:0x1d62  */
        /* JADX WARN: Code duplicated, block: B:381:0x1d6e  */
        /* JADX WARN: Code duplicated, block: B:382:0x1d75  */
        /* JADX WARN: Code duplicated, block: B:385:0x1dbe  */
        /* JADX WARN: Code duplicated, block: B:388:0x1dc9  */
        /* JADX WARN: Code duplicated, block: B:389:0x1dcc  */
        /* JADX WARN: Code duplicated, block: B:393:0x1e27  */
        /* JADX WARN: Code duplicated, block: B:397:0x1e33 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:401:0x1ef3  */
        /* JADX WARN: Code duplicated, block: B:404:0x1eff  */
        /* JADX WARN: Code duplicated, block: B:405:0x1f03  */
        /* JADX WARN: Code duplicated, block: B:408:0x1f31  */
        /* JADX WARN: Code duplicated, block: B:412:0x1f47 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:417:0x1faa A[LOOP:3: B:415:0x1fa4->B:417:0x1faa, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:420:0x2099  */
        /* JADX WARN: Code duplicated, block: B:422:0x0f00 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:423:0x0efd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:429:0x18f7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:431:0x169e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:432:0x16a5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:434:0x12df A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:435:0x12d3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:440:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:47:0x0331  */
        /* JADX WARN: Code duplicated, block: B:48:0x0334  */
        /* JADX WARN: Code duplicated, block: B:51:0x0354  */
        /* JADX WARN: Code duplicated, block: B:52:0x0357  */
        /* JADX WARN: Code duplicated, block: B:55:0x0404  */
        /* JADX WARN: Code duplicated, block: B:58:0x0410  */
        /* JADX WARN: Code duplicated, block: B:59:0x0416  */
        /* JADX WARN: Code duplicated, block: B:70:0x05b7  */
        /* JADX WARN: Code duplicated, block: B:73:0x05c3  */
        /* JADX WARN: Code duplicated, block: B:74:0x05c9  */
        /* JADX WARN: Code duplicated, block: B:85:0x071d  */
        /* JADX WARN: Code duplicated, block: B:88:0x0729  */
        /* JADX WARN: Code duplicated, block: B:89:0x072f  */
        public final void invoke(ColumnScope ModalBottomSheet, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            OmegaHaptics omegaHaptics;
            int compositeKeyHash$iv$iv;
            Function0<ComposeUiNode> constructor;
            Function0<ComposeUiNode> function1;
            Composer $this$Layout_u24lambda_u240$iv$iv;
            OrbState orbState;
            int i;
            int compositeKeyHash$iv$iv2;
            Function0<ComposeUiNode> constructor2;
            Function0<ComposeUiNode> function2;
            Composer $this$Layout_u24lambda_u240$iv$iv2;
            int compositeKeyHash$iv$iv3;
            Function0<ComposeUiNode> constructor3;
            Function0<ComposeUiNode> function3;
            Composer $this$Layout_u24lambda_u240$iv$iv3;
            int compositeKeyHash$iv$iv4;
            Function0<ComposeUiNode> constructor4;
            Function0<ComposeUiNode> function4;
            Composer $this$Layout_u24lambda_u240$iv$iv4;
            String label;
            String strMins;
            final OmegaHaptics omegaHaptics2;
            SimpleDateFormat simpleDateFormat;
            int compositeKeyHash$iv$iv5;
            Function0<ComposeUiNode> constructor5;
            String str;
            Function0<ComposeUiNode> function5;
            Composer $this$Layout_u24lambda_u240$iv$iv5;
            final Function0<Unit> function6;
            boolean invalid$iv;
            Object it$iv;
            String str2;
            int compositeKeyHash$iv$iv6;
            Function0<ComposeUiNode> constructor6;
            Function0<ComposeUiNode> function7;
            Composer $this$Layout_u24lambda_u240$iv$iv6;
            String str3;
            long jM9391getWarn0d7_KjU;
            Color colorM5193boximpl;
            Iterable $this$firstOrNull$iv;
            Iterator it;
            Object element$iv;
            Plan plan;
            long jColor;
            int compositeKeyHash$iv$iv7;
            Function0<ComposeUiNode> constructor7;
            Function0<Unit> function8;
            Function0<ComposeUiNode> function9;
            Composer $this$Layout_u24lambda_u240$iv$iv7;
            int compositeKeyHash$iv$iv8;
            Function0<ComposeUiNode> constructor8;
            Function0<ComposeUiNode> function10;
            Composer $this$Layout_u24lambda_u240$iv$iv8;
            List recent;
            List $this$forEach$iv;
            int $i$f$forEach;
            Iterator it2;
            String str4;
            String doing;
            String d;
            int compositeKeyHash$iv$iv9;
            Function0<ComposeUiNode> constructor9;
            String str5;
            Function0<ComposeUiNode> function11;
            Composer $this$Layout_u24lambda_u240$iv$iv9;
            Iterable $this$filter$iv;
            Collection destination$iv$iv;
            List fresh;
            int compositeKeyHash$iv$iv10;
            Function0<ComposeUiNode> constructor10;
            Function0<ComposeUiNode> function12;
            Composer $this$Layout_u24lambda_u240$iv$iv10;
            String str6;
            String str7;
            int i2;
            Object it$iv2;
            Object it$iv3;
            int compositeKeyHash$iv$iv11;
            Function0<ComposeUiNode> constructor11;
            Function0<ComposeUiNode> function13;
            Composer $this$Layout_u24lambda_u240$iv$iv11;
            String str8;
            OmegaGlyphDef pause;
            boolean invalid$iv2;
            Object it$iv4;
            OmegaSkin omegaSkin;
            boolean invalid$iv3;
            Object it$iv5;
            int compositeKeyHash$iv$iv12;
            Function0<ComposeUiNode> constructor12;
            Composer $this$Layout_u24lambda_u240$iv$iv12;
            int $changed$iv;
            Iterable $this$forEach$iv2;
            int $i$f$forEach2;
            com.omegabot.core.Suggestion it3;
            String str9;
            List $this$none$iv;
            Iterator it4;
            boolean z;
            OmegaActivityFeed.Step it5;
            List recent2;
            boolean z2;
            OmegaActivityFeed.Step st;
            int compositeKeyHash$iv$iv13;
            Function0<ComposeUiNode> constructor13;
            Function0<ComposeUiNode> function14;
            Composer $this$Layout_u24lambda_u240$iv$iv13;
            SimpleDateFormat simpleDateFormat2;
            String str10;
            Iterable $this$count$iv;
            int $i$f$count;
            int count$iv;
            PlanStep it6;
            boolean z3;
            Plan it7;
            Iterable $this$firstOrNull$iv2;
            boolean z4;
            boolean invalid$iv4;
            Object it$iv6;
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C122@5763L68,123@5909L21,123@5840L9584:OmegaEngineUi.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1187632360, $changed, -1, "com.omegabot.ui.OmegaEngineSheet.<anonymous> (OmegaEngineUi.kt:122)");
            }
            OmegaEngineUiKt.m9186OmegaSheetSystemBarsIv8Zu3U(this.$s.getDark() ? this.$s.m9389getSurface0d7_KjU() : Color.INSTANCE.m5240getWhite0d7_KjU(), this.$s.getDark(), $composer, 0);
            Modifier modifier$iv$iv = PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m837paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(760), 1, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl(18), 0.0f, 2, null)), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(16), 7, null);
            Function0<Unit> function15 = this.$onDismiss;
            final Function0<Unit> function16 = this.$onConfigureModel;
            OmegaHaptics omegaHaptics3 = this.$haptics;
            final Context context = this.$ctx;
            OmegaSkin omegaSkin2 = this.$s;
            final State<OmegaEngine.Snapshot> state = this.$snap$delegate;
            MutableLongState mutableLongState = this.$now$delegate;
            State<List<Plan>> state2 = this.$plans$delegate;
            State<List<OmegaActivityFeed.Step>> state3 = this.$steps$delegate;
            SimpleDateFormat simpleDateFormat3 = this.$fmt;
            State<List<com.omegabot.core.Suggestion>> state4 = this.$sugs$delegate;
            State<Set<String>> state5 = this.$unreadIds$delegate;
            Function1<String, Unit> function17 = this.$onOpenSession;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
            Function0<ComposeUiNode> constructor14 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor14;
                $composer.createNode(function0);
            } else {
                function0 = constructor14;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv14 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv14.getInserting()) {
                omegaHaptics = omegaHaptics3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv14.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv14))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1107173423, "C125@6045L1758,152@7994L30,155@8154L56,153@8037L265,158@8315L30,159@8358L397,167@8768L30,168@8811L416,173@9240L30,177@9483L2641,245@14191L30,246@14234L638,256@14885L30,257@14928L486:OmegaEngineUi.kt#ekthvz");
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i6 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2431_u24lambda_u244 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1173281119, "C127@6168L144,128@6329L29,129@6375L1167,144@7559L230:OmegaEngineUi.kt#ekthvz");
                Pair<Color, Color> pairEngineTint = OmegaEngineUiKt.engineTint(OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getStatus());
                long a = pairEngineTint.component1().m5213unboximpl();
                long b = pairEngineTint.component2().m5213unboximpl();
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getRunning()) {
                    orbState = OrbState.ACTING;
                } else {
                    orbState = OrbState.IDLE;
                }
                OrbState orbState2 = orbState;
                float fM7946constructorimpl = Dp.m7946constructorimpl(52);
                Color colorM5193boximpl2 = Color.m5193boximpl(a);
                Color colorM5193boximpl3 = Color.m5193boximpl(b);
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getRunning()) {
                    i = 1100;
                } else {
                    i = 3800;
                }
                OmegaComponentsKt.m9140OmegaOrbmoGryEg(orbState2, null, fM7946constructorimpl, 0.0f, colorM5193boximpl2, colorM5193boximpl3, i, $composer, 384, 10);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function2 = constructor2;
                    $composer.createNode(function2);
                } else {
                    function2 = constructor2;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i8 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1696832479, "C130@6425L104,131@6550L974:OmegaEngineUi.kt#ekthvz");
                TextStyle title = OmegaType.INSTANCE.getTitle();
                long arg0$iv = OmegaType.INSTANCE.getRow().m7411getFontSizeXSAIIZE();
                TextUnitKt.m8153checkArithmeticR2X_6o(arg0$iv);
                TextKt.m3225Text4IGK_g("Omega 引擎", (Modifier) null, omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, title.m7406copyp1EtxEg((16777183 & 1) != 0 ? title.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? title.spanStyle.getFontSize() : TextUnitKt.pack(TextUnit.m8138getRawTypeimpl(arg0$iv), TextUnit.m8140getValueimpl(arg0$iv) * 1.25f), (16777183 & 4) != 0 ? title.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? title.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? title.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? title.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? title.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? title.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? title.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? title.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? title.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? title.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? title.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? title.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? title.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? title.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? title.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? title.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? title.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? title.platformStyle : null, (16777183 & 1048576) != 0 ? title.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? title.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? title.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? title.paragraphStyle.getTextMotion() : null), $composer, 6, 0, 65530);
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv3 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                int $i$f$Row = ((384 >> 3) & 14) | ((384 >> 3) & 112);
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, $i$f$Row);
                int $changed$iv$iv4 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function3 = constructor3;
                    $composer.createNode(function3);
                } else {
                    function3 = constructor3;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i10 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 471688163, "C132@6628L632,140@7285L28,141@7338L164:OmegaEngineUi.kt#ekthvz");
                Modifier modifier$iv4 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.m5201copywmQWz5c(a, (14 & 1) != 0 ? Color.m5205getAlphaimpl(a) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(a) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(a) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(a) : 0.0f), null, 2, null), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3));
                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                int $i$f$Row2 = ((384 >> 3) & 14) | ((384 >> 3) & 112);
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer, $i$f$Row2);
                int $changed$iv$iv5 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function4 = constructor4;
                    $composer.createNode(function4);
                } else {
                    function4 = constructor4;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash5);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i12 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 674818219, "C136@6911L56,137@6996L28,138@7053L181:OmegaEngineUi.kt#ekthvz");
                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), RoundedCornerShapeKt.getCircleShape()), a, null, 2, null), $composer, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPaused() || OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getStatus() == OmegaEngine.Status.UNAVAILABLE) {
                    label = OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getStatus().getLabel();
                } else {
                    label = "已暂停";
                }
                TextStyle caption = OmegaType.INSTANCE.getCaption();
                TextKt.m3225Text4IGK_g(label, (Modifier) null, omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), $composer, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getRunning()) {
                    strMins = OmegaEngineUiKt.mins(OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getRunningSince(), OmegaEngineUiKt.OmegaEngineSheet$lambda$10(mutableLongState));
                } else {
                    strMins = CollectionsKt.listOf((Object[]) new String[]{"手动", "半自动", "全自动"}).get(RangesKt.coerceIn(OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getAutonomy(), 0, 2)) + "模式";
                }
                TextKt.m3225Text4IGK_g(strMins, (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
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
                omegaHaptics2 = omegaHaptics;
                simpleDateFormat = simpleDateFormat3;
                Modifier modifier$iv5 = OmegaMotionKt.pressable$default(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(40)), RoundedCornerShapeKt.getCircleShape()), omegaSkin2.m9382getGlass0d7_KjU(), null, 2, null), false, false, function15, 3, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv6 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function5 = constructor5;
                    $composer.createNode(function5);
                } else {
                    function5 = constructor5;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash6);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i14 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1695587054, "C145@7713L58:OmegaEngineUi.kt#ekthvz");
                OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getX(), "关闭", null, Dp.m7946constructorimpl(20), omegaSkin2.m9384getInk0d7_KjU(), false, 0L, null, false, $composer, 3126, 484);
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
                $composer.startReplaceGroup(1903994846);
                ComposerKt.sourceInformation($composer, "149@7853L30,150@7931L35,150@7900L67");
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getModelOk()) {
                    function6 = function15;
                } else {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                    $composer.startReplaceGroup(1903998396);
                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaEngineUi.kt#9igjgp");
                    function6 = function15;
                    invalid$iv4 = $composer.changed(function6) | $composer.changed(function16);
                    it$iv6 = $composer.rememberedValue();
                    if (invalid$iv4 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$6$lambda$5(function6, function16);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv6 = value$iv;
                    }
                    $composer.endReplaceGroup();
                    OmegaEngineUiKt.OmegaModelBanner((Function0) it$iv6, null, $composer, 0, 2);
                }
                $composer.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                List listListOf = CollectionsKt.listOf((Object[]) new String[]{"手动", "半自动", "全自动"});
                int iCoerceIn = RangesKt.coerceIn(OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getAutonomy(), 0, 2);
                $composer.startReplaceGroup(1904005553);
                ComposerKt.sourceInformation($composer, "CC(remember):OmegaEngineUi.kt#9igjgp");
                invalid$iv = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context);
                it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$8$lambda$7(omegaHaptics2, context, ((Integer) obj).intValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer.endReplaceGroup();
                OmegaFormKt.m9195OmegaSegmentedPfoAEA0(listListOf, iCoerceIn, (Function1) it$iv, null, CollectionsKt.listOf((Object[]) new OmegaGlyphDef[]{null, null, OmegaIcons.INSTANCE.getZap()}), Dp.m7946constructorimpl(48), null, $composer, 221190, 72);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                switch (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getAutonomy()) {
                    case 0:
                        str2 = "手动：Omega 只在你开口时做事，主动发现的事情只给建议，不会自己执行。";
                        break;
                    case 1:
                        str2 = "半自动：Omega 先拆好步骤给你看，你确认后再执行；低风险的小事会直接做。";
                        break;
                    default:
                        str2 = "全自动：Omega 会主动执行任务，敏感操作（付款、发消息、删除）仍会先问你。运行时显示常驻通知。";
                        break;
                }
                TextKt.m3225Text4IGK_g(str2, (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer, 0, 0, 65530);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv$iv2 = Modifier.INSTANCE;
                Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv7 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv2);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function7 = constructor6;
                    $composer.createNode(function7);
                } else {
                    function7 = constructor6;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash7);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i15 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i16 = ((48 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2431_u24lambda_u249 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1170574044, "C169@8886L112,170@9015L67,171@9099L114:OmegaEngineUi.kt#ekthvz");
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getModelOk()) {
                    str3 = "可用";
                } else {
                    str3 = "不可用";
                }
                Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u249, Modifier.INSTANCE, 1.0f, false, 2, null);
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getModelOk()) {
                    jM9391getWarn0d7_KjU = omegaSkin2.m9387getOk0d7_KjU();
                } else {
                    jM9391getWarn0d7_KjU = omegaSkin2.m9391getWarn0d7_KjU();
                }
                OmegaEngineUiKt.m9187StatTilex3qM97A("模型", str3, modifierWeight$default, Color.m5193boximpl(jM9391getWarn0d7_KjU), null, $composer, 6, 16);
                OmegaEngineUiKt.m9187StatTilex3qM97A("今日动作", String.valueOf(OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getTodayActions()), RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u249, Modifier.INSTANCE, 1.0f, false, 2, null), null, null, $composer, 6, 24);
                String strValueOf = String.valueOf(OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPending());
                Modifier modifierWeight$default2 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u249, Modifier.INSTANCE, 1.0f, false, 2, null);
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPending() > 0) {
                    colorM5193boximpl = Color.m5193boximpl(omegaSkin2.m9391getWarn0d7_KjU());
                } else {
                    colorM5193boximpl = null;
                }
                OmegaEngineUiKt.m9187StatTilex3qM97A("待确认", strValueOf, modifierWeight$default2, null, colorM5193boximpl, $composer, 6, 8);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                $this$firstOrNull$iv = OmegaEngineUiKt.OmegaEngineSheet$lambda$6(state2);
                it = $this$firstOrNull$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        it7 = (Plan) element$iv;
                        $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                        if (it7.getState() == PlanState.RUNNING) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            $this$firstOrNull$iv = $this$firstOrNull$iv2;
                        }
                    } else {
                        element$iv = null;
                    }
                }
                plan = (Plan) element$iv;
                RoundedCornerShape shape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9278getCardD9Ej5fM());
                Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), shape);
                if (omegaSkin2.getDark()) {
                    jColor = omegaSkin2.m9390getSurface20d7_KjU();
                } else {
                    jColor = ColorKt.Color(4294243574L);
                }
                Modifier modifier$iv6 = TestTagKt.testTag(PaddingKt.m835padding3ABfNKs(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, jColor, null, 2, null), Dp.m7946constructorimpl((float) 0.8d), omegaSkin2.m9381getEdge0d7_KjU(), shape), Dp.m7946constructorimpl(16)), "omega_engine_activity");
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv8 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer, modifier$iv6);
                constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                function8 = function6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function9 = constructor7;
                    $composer.createNode(function9);
                } else {
                    function9 = constructor7;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                    $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                    $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash8);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i18 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1169670270, "C181@9733L757:OmegaEngineUi.kt#ekthvz");
                Alignment.Vertical verticalAlignment$iv5 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv7 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getStart();
                int $changed$iv$iv$iv9 = ((384 >> 3) & 14) | ((384 >> 3) & 112);
                MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer, $changed$iv$iv$iv9);
                int $changed$iv$iv9 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer, modifier$iv7);
                constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv10 = (($changed$iv$iv9 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function10 = constructor8;
                    $composer.createNode(function10);
                } else {
                    function10 = constructor8;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv8 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                    $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                    $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash9);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                int i19 = ($changed$iv$iv$iv10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i20 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2412 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1693490989, "C184@10020L29,185@10070L83:OmegaEngineUi.kt#ekthvz");
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getRunning()) {
                    $composer.startReplaceGroup(1746486572);
                    ComposerKt.sourceInformation($composer, "182@9825L85");
                    ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), omegaSkin2.m9377getAccent0d7_KjU(), Dp.m7946constructorimpl(2), 0L, 0, $composer, 390, 24);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1693381684);
                    ComposerKt.sourceInformation($composer, "183@9936L63");
                    OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getPulse(), null, null, Dp.m7946constructorimpl(18), omegaSkin2.m9385getInk20d7_KjU(), false, 0L, null, false, $composer, 3126, 484);
                    $composer.endReplaceGroup();
                }
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                TextKt.m3225Text4IGK_g("正在做什么", RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2412, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer, 6, 0, 65528);
                $composer.startReplaceGroup(1746497953);
                ComposerKt.sourceInformation($composer, "188@10338L112");
                if (plan != null) {
                    $this$count$iv = plan.getSteps();
                    $i$f$count = 0;
                    if (($this$count$iv instanceof Collection) || !((Collection) $this$count$iv).isEmpty()) {
                        count$iv = 0;
                        for (Object element$iv2 : $this$count$iv) {
                            it6 = (PlanStep) element$iv2;
                            $this$count$iv = $this$count$iv;
                            $i$f$count = $i$f$count;
                            if (it6.getStatus() != StepStatus.DONE || it6.getStatus() == StepStatus.SKIPPED) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                count$iv++;
                                if (count$iv < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                    } else {
                        count$iv = 0;
                    }
                    int done = count$iv;
                    TextKt.m3225Text4IGK_g(StringsKt.take(plan.getGoal(), 8) + ScheduledTaskDetailModel.CARD_SEPARATOR + done + "/" + plan.getSteps().size(), (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 3072, 57338);
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                recent = CollectionsKt.takeLast(OmegaEngineUiKt.OmegaEngineSheet$lambda$5(state3), 6);
                $composer.startReplaceGroup(100840142);
                ComposerKt.sourceInformation($composer, "193@10615L30,194@10666L84");
                if (recent.isEmpty() && !OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getRunning()) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                    TextKt.m3225Text4IGK_g("现在没有在做的事。交给 Omega 的任务和主动执行的动作会显示在这里。", (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer, 6, 0, 65530);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(100848268);
                ComposerKt.sourceInformation($composer, "*197@10828L30,198@10879L619");
                $this$forEach$iv = recent;
                $i$f$forEach = 0;
                it2 = $this$forEach$iv.iterator();
                while (it2.hasNext()) {
                    Object element$iv3 = it2.next();
                    st = (OmegaActivityFeed.Step) element$iv3;
                    Iterable $this$forEach$iv3 = $this$forEach$iv;
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                    Alignment.Vertical verticalAlignment$iv6 = Alignment.INSTANCE.getTop();
                    int $i$f$forEach3 = $i$f$forEach;
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv8 = Modifier.INSTANCE;
                    Iterator it8 = it2;
                    Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv10 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv10 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer, modifier$iv8);
                    constructor13 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11 = (($changed$iv$iv10 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function14 = constructor13;
                        $composer.createNode(function14);
                    } else {
                        function14 = constructor13;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv13 = Updater.m4522constructorimpl($composer);
                    String str11 = str;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv13.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv13.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv13))) {
                        $this$Layout_u24lambda_u240$iv$iv13.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv13));
                        $this$Layout_u24lambda_u240$iv$iv13.apply(Integer.valueOf(compositeKeyHash$iv$iv13), setCompositeKeyHash10);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                    int i21 = ($changed$iv$iv$iv11 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i22 = ((384 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2414_u24lambda_u2413 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, 475959033, "C199@10944L18,200@10987L29,201@11041L218,202@11284L28,203@11337L139:OmegaEngineUi.kt#ekthvz");
                    OmegaEngineUiKt.StepMark(st.getState(), $composer, 0);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                    String strOmegaStepLabel = OmegaActivityPanelKt.omegaStepLabel(st.getTool(), st.getTitle());
                    TextStyle body = OmegaType.INSTANCE.getBody();
                    st.getState();
                    OmegaActivityFeed.State state6 = OmegaActivityFeed.State.RUNNING;
                    TextKt.m3225Text4IGK_g(strOmegaStepLabel, RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2414_u24lambda_u2413, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, body, $composer, 0, 3120, 55288);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                    if (st.getState() == OmegaActivityFeed.State.RUNNING) {
                        str10 = "进行中";
                        simpleDateFormat2 = simpleDateFormat;
                    } else {
                        simpleDateFormat2 = simpleDateFormat;
                        str10 = simpleDateFormat2.format(new Date(st.getStartedAt()));
                    }
                    Intrinsics.checkNotNull(str10);
                    TextKt.m3225Text4IGK_g(str10, (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    simpleDateFormat = simpleDateFormat2;
                    $i$f$forEach = $i$f$forEach3;
                    $this$forEach$iv = $this$forEach$iv3;
                    it2 = it8;
                    str = str11;
                }
                str4 = str;
                $composer.endReplaceGroup();
                doing = OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getDoing();
                if (doing == null) {
                    if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getRunning()) {
                        $this$none$iv = recent;
                        if (($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
                            it4 = $this$none$iv.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    Object element$iv4 = it4.next();
                                    it5 = (OmegaActivityFeed.Step) element$iv4;
                                    recent2 = recent;
                                    str9 = doing;
                                    if (it5.getState() == OmegaActivityFeed.State.RUNNING) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        z = false;
                                    } else {
                                        recent = recent2;
                                        doing = str9;
                                    }
                                } else {
                                    str9 = doing;
                                    z = true;
                                }
                            }
                        } else {
                            str9 = doing;
                            z = true;
                        }
                        boolean z5 = z;
                        d = z5 ? str9 : null;
                        $composer.startReplaceGroup(100874933);
                        ComposerKt.sourceInformation($composer, "*207@11664L30,208@11715L377");
                        if (d == null) {
                            str5 = str4;
                        } else {
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                            Alignment.Vertical verticalAlignment$iv7 = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Modifier modifier$iv9 = Modifier.INSTANCE;
                            Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv11 = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv11 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer, modifier$iv9);
                            constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv12 = (($changed$iv$iv11 << 6) & 896) | 6;
                            str5 = str4;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, str5);
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function11 = constructor9;
                                $composer.createNode(function11);
                            } else {
                                function11 = constructor9;
                                $composer.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv9 = Updater.m4522constructorimpl($composer);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                                $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                                $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), setCompositeKeyHash11);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                            int i23 = ($changed$iv$iv$iv12 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i24 = ((384 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2418_u24lambda_u2417 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, 476793336, "C209@11793L41,210@11859L29,211@11913L78,212@12016L54:OmegaEngineUi.kt#ekthvz");
                            OmegaEngineUiKt.StepMark(OmegaActivityFeed.State.RUNNING, $composer, 6);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                            TextKt.m3225Text4IGK_g(d, RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2418_u24lambda_u2417, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer, 0, 0, 65528);
                            TextKt.m3225Text4IGK_g("进行中", (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 6, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            Unit unit = Unit.INSTANCE;
                            Unit unit2 = Unit.INSTANCE;
                        }
                        $composer.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $this$filter$iv = OmegaEngineUiKt.OmegaEngineSheet$lambda$7(state4);
                        destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$filter$iv) {
                            it3 = (com.omegabot.core.Suggestion) element$iv$iv;
                            Iterable $this$filter$iv2 = $this$filter$iv;
                            if (Intrinsics.areEqual(it3.getStatus(), "new")) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                            $this$filter$iv = $this$filter$iv2;
                        }
                        fresh = (List) destination$iv$iv;
                        $composer.startReplaceGroup(1904138497);
                        ComposerKt.sourceInformation($composer, "219@12318L30,220@12365L424,224@12806L29,225@12887L1277,225@12852L1312");
                        if (OmegaEngineUiKt.OmegaEngineSheet$lambda$8(state5).isEmpty() || !fresh.isEmpty()) {
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                            Alignment.Vertical verticalAlignment$iv8 = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Modifier modifier$iv10 = Modifier.INSTANCE;
                            Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv8, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv12 = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv12 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer, modifier$iv10);
                            constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv13 = (($changed$iv$iv12 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, str5);
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function12 = constructor10;
                                $composer.createNode(function12);
                            } else {
                                function12 = constructor10;
                                $composer.useNode();
                            }
                            String str12 = str5;
                            $this$Layout_u24lambda_u240$iv$iv10 = Updater.m4522constructorimpl($composer);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv10.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv10.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv10))) {
                                $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                                $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), setCompositeKeyHash12);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                            int i25 = ($changed$iv$iv$iv13 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i26 = ((384 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u2431_u24lambda_u2423 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, -1167049313, "C221@12439L126:OmegaEngineUi.kt#ekthvz");
                            TextStyle caption2 = OmegaType.INSTANCE.getCaption();
                            TextKt.m3225Text4IGK_g("未读结果", RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2423, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption2.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption2.platformStyle : null, (16777183 & 1048576) != 0 ? caption2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption2.paragraphStyle.getTextMotion() : null), $composer, 6, 0, 65528);
                            $composer.startReplaceGroup(100905137);
                            ComposerKt.sourceInformation($composer, "222@12741L29,222@12614L157");
                            if (OmegaEngineUiKt.OmegaEngineSheet$lambda$8(state5).isEmpty()) {
                                str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                            } else {
                                TextStyle caption3 = OmegaType.INSTANCE.getCaption();
                                TextStyle textStyleM7406copyp1EtxEg = caption3.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption3.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption3.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption3.platformStyle : null, (16777183 & 1048576) != 0 ? caption3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption3.paragraphStyle.getTextMotion() : null);
                                long jM9377getAccent0d7_KjU = omegaSkin2.m9377getAccent0d7_KjU();
                                Modifier.Companion companion = Modifier.INSTANCE;
                                $composer.startReplaceGroup(100909941);
                                str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                                ComposerKt.sourceInformation($composer, str6);
                                it$iv2 = $composer.rememberedValue();
                                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$23$lambda$22$lambda$21();
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv3);
                                    it$iv3 = value$iv3;
                                } else {
                                    it$iv3 = it$iv2;
                                }
                                $composer.endReplaceGroup();
                                TextKt.m3225Text4IGK_g("全部已读", OmegaMotionKt.pressable$default(companion, false, false, (Function0) it$iv3, 3, null), jM9377getAccent0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg, $composer, 6, 0, 65528);
                            }
                            $composer.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                            str7 = str12;
                            i2 = 844473419;
                            OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(641118011, true, new OmegaEngineUiKt$OmegaEngineSheet$2$1$7(fresh, state5, omegaSkin2, function8, function17, context, omegaHaptics2), $composer, 54), $composer, 54, 0);
                        } else {
                            str7 = str5;
                            str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                            i2 = 844473419;
                        }
                        $composer.endReplaceGroup();
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                        Arrangement.Horizontal horizontalArrangement$iv9 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
                        ComposerKt.sourceInformationMarkerStart($composer, i2, r15);
                        Modifier modifier$iv11 = Modifier.INSTANCE;
                        Alignment.Vertical verticalAlignment$iv9 = Alignment.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv13 = RowKt.rowMeasurePolicy(horizontalArrangement$iv9, verticalAlignment$iv9, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv13 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv13 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer, modifier$iv11);
                        constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv14 = (($changed$iv$iv13 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function13 = constructor11;
                            $composer.createNode(function13);
                        } else {
                            function13 = constructor11;
                            $composer.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv11 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv11.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv11.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv11))) {
                            $this$Layout_u24lambda_u240$iv$iv11.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv11));
                            $this$Layout_u24lambda_u240$iv$iv11.apply(Integer.valueOf(compositeKeyHash$iv$iv11), setCompositeKeyHash13);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                        int i27 = ($changed$iv$iv$iv14 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, r14);
                        int i28 = ((48 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u2431_u24lambda_u2428 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, -1165187546, "C247@14428L186,247@14309L305,251@14700L158,251@14631L227:OmegaEngineUi.kt#ekthvz");
                        if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPaused()) {
                            str8 = "继续";
                        } else {
                            str8 = "暂停";
                        }
                        if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPaused()) {
                            pause = OmegaIcons.INSTANCE.getZap();
                        } else {
                            pause = OmegaIcons.INSTANCE.getPause();
                        }
                        Modifier modifierWeight$default3 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2428, Modifier.INSTANCE, 1.0f, false, 2, null);
                        $composer.startReplaceGroup(100964082);
                        ComposerKt.sourceInformation($composer, str6);
                        invalid$iv2 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context) | $composer.changed(state);
                        it$iv4 = $composer.rememberedValue();
                        if (!invalid$iv2) {
                            omegaSkin = omegaSkin2;
                            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                            }
                            $composer.endReplaceGroup();
                            OmegaEngineUiKt.BigAction(str8, pause, modifierWeight$default3, false, (Function0) it$iv4, $composer, 0, 8);
                            OmegaGlyphDef stop = OmegaIcons.INSTANCE.getStop();
                            Modifier modifierWeight$default4 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2428, Modifier.INSTANCE, 1.0f, false, 2, null);
                            $composer.startReplaceGroup(100972758);
                            ComposerKt.sourceInformation($composer, str6);
                            invalid$iv3 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context);
                            it$iv5 = $composer.rememberedValue();
                            if (!invalid$iv3 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv4 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$27$lambda$26(omegaHaptics2, context);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv4);
                                it$iv5 = value$iv4;
                            }
                            $composer.endReplaceGroup();
                            OmegaEngineUiKt.BigAction("停止", stop, modifierWeight$default4, true, (Function0) it$iv5, $composer, 3126, 0);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                            Modifier modifier$iv12 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Arrangement.Horizontal horizontalArrangement$iv10 = Arrangement.INSTANCE.getCenter();
                            Alignment.Vertical verticalAlignment$iv10 = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalArrangement$iv10, verticalAlignment$iv10, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            int $changed$iv$iv14 = (438 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv14 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer, modifier$iv12);
                            constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv15 = (($changed$iv$iv14 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                $composer.createNode(constructor12);
                            } else {
                                $composer.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv12 = Updater.m4522constructorimpl($composer);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv12.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv12.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv12))) {
                                $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                                $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv12), setCompositeKeyHash14);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                            $changed$iv = ($changed$iv$iv$iv15 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                            int i29 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -1164442306, "C:OmegaEngineUi.kt#ekthvz");
                            $composer.startReplaceGroup(100985514);
                            ComposerKt.sourceInformation($composer, "*259@15130L75,260@15226L28,261@15275L57,262@15353L29");
                            $this$forEach$iv2 = OmegaEngine.Status.getEntries();
                            $i$f$forEach2 = 0;
                            for (Object element$iv5 : $this$forEach$iv2) {
                                OmegaEngine.Status st2 = (OmegaEngine.Status) element$iv5;
                                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(9)), RoundedCornerShapeKt.getCircleShape()), OmegaEngineUiKt.engineTint(st2).getFirst().m5213unboximpl(), null, 2, null), $composer, 0);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer, 6);
                                TextKt.m3225Text4IGK_g(st2.getLabel(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                                $i$f$forEach2 = $i$f$forEach2;
                                $this$forEach$iv2 = $this$forEach$iv2;
                                $changed$iv = $changed$iv;
                            }
                            $composer.endReplaceGroup();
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
                            }
                        }
                        omegaSkin = omegaSkin2;
                        Object value$iv5 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$25$lambda$24(omegaHaptics2, context, state);
                            }
                        };
                        $composer.updateRememberedValue(value$iv5);
                        it$iv4 = value$iv5;
                        $composer.endReplaceGroup();
                        OmegaEngineUiKt.BigAction(str8, pause, modifierWeight$default3, false, (Function0) it$iv4, $composer, 0, 8);
                        OmegaGlyphDef stop2 = OmegaIcons.INSTANCE.getStop();
                        Modifier modifierWeight$default5 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2428, Modifier.INSTANCE, 1.0f, false, 2, null);
                        $composer.startReplaceGroup(100972758);
                        ComposerKt.sourceInformation($composer, str6);
                        invalid$iv3 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context);
                        it$iv5 = $composer.rememberedValue();
                        if (!invalid$iv3) {
                        }
                        Object value$iv6 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$27$lambda$26(omegaHaptics2, context);
                            }
                        };
                        $composer.updateRememberedValue(value$iv6);
                        it$iv5 = value$iv6;
                        $composer.endReplaceGroup();
                        OmegaEngineUiKt.BigAction("停止", stop2, modifierWeight$default5, true, (Function0) it$iv5, $composer, 3126, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                        Modifier modifier$iv13 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.Horizontal horizontalArrangement$iv11 = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical verticalAlignment$iv11 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(horizontalArrangement$iv11, verticalAlignment$iv11, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        int $changed$iv$iv15 = (438 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv15 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer, modifier$iv13);
                        constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv16 = (($changed$iv$iv15 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            $composer.createNode(constructor12);
                        } else {
                            $composer.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv12 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv12.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                        $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv12), setCompositeKeyHash15);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
                        $changed$iv = ($changed$iv$iv$iv16 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                        int i210 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -1164442306, "C:OmegaEngineUi.kt#ekthvz");
                        $composer.startReplaceGroup(100985514);
                        ComposerKt.sourceInformation($composer, "*259@15130L75,260@15226L28,261@15275L57,262@15353L29");
                        $this$forEach$iv2 = OmegaEngine.Status.getEntries();
                        $i$f$forEach2 = 0;
                        while (r34.hasNext()) {
                            OmegaEngine.Status st3 = (OmegaEngine.Status) element$iv5;
                            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(9)), RoundedCornerShapeKt.getCircleShape()), OmegaEngineUiKt.engineTint(st3).getFirst().m5213unboximpl(), null, 2, null), $composer, 0);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer, 6);
                            TextKt.m3225Text4IGK_g(st3.getLabel(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                            $i$f$forEach2 = $i$f$forEach2;
                            $this$forEach$iv2 = $this$forEach$iv2;
                            $changed$iv = $changed$iv;
                        }
                        $composer.endReplaceGroup();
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
                        }
                    }
                    str9 = doing;
                    if (z5) {
                    }
                    $composer.startReplaceGroup(100874933);
                    ComposerKt.sourceInformation($composer, "*207@11664L30,208@11715L377");
                    if (d == null) {
                        str5 = str4;
                    } else {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                        Alignment.Vertical verticalAlignment$iv12 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv14 = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv12 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv16 = RowKt.rowMeasurePolicy(horizontalArrangement$iv12, verticalAlignment$iv12, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv16 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv16 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer, modifier$iv14);
                        constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv17 = (($changed$iv$iv16 << 6) & 896) | 6;
                        str5 = str4;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, str5);
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function11 = constructor9;
                            $composer.createNode(function11);
                        } else {
                            function11 = constructor9;
                            $composer.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv9 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv9.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                        $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), setCompositeKeyHash16);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv16, ComposeUiNode.INSTANCE.getSetModifier());
                        int i211 = ($changed$iv$iv$iv17 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i212 = ((384 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2418_u24lambda_u2418 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, 476793336, "C209@11793L41,210@11859L29,211@11913L78,212@12016L54:OmegaEngineUi.kt#ekthvz");
                        OmegaEngineUiKt.StepMark(OmegaActivityFeed.State.RUNNING, $composer, 6);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                        TextKt.m3225Text4IGK_g(d, RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2418_u24lambda_u2418, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer, 0, 0, 65528);
                        TextKt.m3225Text4IGK_g("进行中", (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 6, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        Unit unit3 = Unit.INSTANCE;
                        Unit unit4 = Unit.INSTANCE;
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $this$filter$iv = OmegaEngineUiKt.OmegaEngineSheet$lambda$7(state4);
                    destination$iv$iv = new ArrayList();
                    while (r8.hasNext()) {
                        it3 = (com.omegabot.core.Suggestion) element$iv$iv;
                        Iterable $this$filter$iv3 = $this$filter$iv;
                        if (Intrinsics.areEqual(it3.getStatus(), "new")) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        $this$filter$iv = $this$filter$iv3;
                    }
                    fresh = (List) destination$iv$iv;
                    $composer.startReplaceGroup(1904138497);
                    ComposerKt.sourceInformation($composer, "219@12318L30,220@12365L424,224@12806L29,225@12887L1277,225@12852L1312");
                    if (OmegaEngineUiKt.OmegaEngineSheet$lambda$8(state5).isEmpty()) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                        Alignment.Vertical verticalAlignment$iv13 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv15 = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv13 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv17 = RowKt.rowMeasurePolicy(horizontalArrangement$iv13, verticalAlignment$iv13, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv17 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv17 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer, modifier$iv15);
                        constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv18 = (($changed$iv$iv17 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, str5);
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function12 = constructor10;
                            $composer.createNode(function12);
                        } else {
                            function12 = constructor10;
                            $composer.useNode();
                        }
                        String str13 = str5;
                        $this$Layout_u24lambda_u240$iv$iv10 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash17 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv10.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                        $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), setCompositeKeyHash17);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv17, ComposeUiNode.INSTANCE.getSetModifier());
                        int i213 = ($changed$iv$iv$iv18 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i214 = ((384 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u2431_u24lambda_u2424 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, -1167049313, "C221@12439L126:OmegaEngineUi.kt#ekthvz");
                        TextStyle caption4 = OmegaType.INSTANCE.getCaption();
                        TextKt.m3225Text4IGK_g("未读结果", RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2424, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption4.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption4.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption4.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption4.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption4.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption4.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption4.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption4.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption4.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption4.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption4.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption4.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption4.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption4.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption4.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption4.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption4.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption4.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption4.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption4.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption4.platformStyle : null, (16777183 & 1048576) != 0 ? caption4.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption4.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption4.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption4.paragraphStyle.getTextMotion() : null), $composer, 6, 0, 65528);
                        $composer.startReplaceGroup(100905137);
                        ComposerKt.sourceInformation($composer, "222@12741L29,222@12614L157");
                        if (OmegaEngineUiKt.OmegaEngineSheet$lambda$8(state5).isEmpty()) {
                            TextStyle caption5 = OmegaType.INSTANCE.getCaption();
                            TextStyle textStyleM7406copyp1EtxEg2 = caption5.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption5.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption5.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption5.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption5.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption5.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption5.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption5.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption5.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption5.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption5.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption5.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption5.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption5.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption5.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption5.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption5.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption5.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption5.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption5.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption5.platformStyle : null, (16777183 & 1048576) != 0 ? caption5.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption5.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption5.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption5.paragraphStyle.getTextMotion() : null);
                            long jM9377getAccent0d7_KjU2 = omegaSkin2.m9377getAccent0d7_KjU();
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            $composer.startReplaceGroup(100909941);
                            str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                            ComposerKt.sourceInformation($composer, str6);
                            it$iv2 = $composer.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv7 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$23$lambda$22$lambda$21();
                                    }
                                };
                                $composer.updateRememberedValue(value$iv7);
                                it$iv3 = value$iv7;
                            } else {
                                it$iv3 = it$iv2;
                            }
                            $composer.endReplaceGroup();
                            TextKt.m3225Text4IGK_g("全部已读", OmegaMotionKt.pressable$default(companion2, false, false, (Function0) it$iv3, 3, null), jM9377getAccent0d7_KjU2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg2, $composer, 6, 0, 65528);
                        } else {
                            str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                        }
                        $composer.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                        str7 = str13;
                        i2 = 844473419;
                        OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(641118011, true, new OmegaEngineUiKt$OmegaEngineSheet$2$1$7(fresh, state5, omegaSkin2, function8, function17, context, omegaHaptics2), $composer, 54), $composer, 54, 0);
                    } else {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                        Alignment.Vertical verticalAlignment$iv14 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv16 = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv14 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv18 = RowKt.rowMeasurePolicy(horizontalArrangement$iv14, verticalAlignment$iv14, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv18 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv18 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer, modifier$iv16);
                        constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv19 = (($changed$iv$iv18 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, str5);
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function12 = constructor10;
                            $composer.createNode(function12);
                        } else {
                            function12 = constructor10;
                            $composer.useNode();
                        }
                        String str14 = str5;
                        $this$Layout_u24lambda_u240$iv$iv10 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash18 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv10.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                        $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), setCompositeKeyHash18);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv18, ComposeUiNode.INSTANCE.getSetModifier());
                        int i215 = ($changed$iv$iv$iv19 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i216 = ((384 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u2431_u24lambda_u2425 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, -1167049313, "C221@12439L126:OmegaEngineUi.kt#ekthvz");
                        TextStyle caption6 = OmegaType.INSTANCE.getCaption();
                        TextKt.m3225Text4IGK_g("未读结果", RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2425, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption6.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption6.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption6.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption6.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption6.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption6.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption6.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption6.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption6.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption6.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption6.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption6.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption6.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption6.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption6.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption6.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption6.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption6.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption6.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption6.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption6.platformStyle : null, (16777183 & 1048576) != 0 ? caption6.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption6.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption6.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption6.paragraphStyle.getTextMotion() : null), $composer, 6, 0, 65528);
                        $composer.startReplaceGroup(100905137);
                        ComposerKt.sourceInformation($composer, "222@12741L29,222@12614L157");
                        if (OmegaEngineUiKt.OmegaEngineSheet$lambda$8(state5).isEmpty()) {
                            TextStyle caption7 = OmegaType.INSTANCE.getCaption();
                            TextStyle textStyleM7406copyp1EtxEg3 = caption7.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption7.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption7.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption7.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption7.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption7.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption7.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption7.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption7.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption7.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption7.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption7.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption7.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption7.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption7.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption7.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption7.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption7.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption7.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption7.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption7.platformStyle : null, (16777183 & 1048576) != 0 ? caption7.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption7.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption7.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption7.paragraphStyle.getTextMotion() : null);
                            long jM9377getAccent0d7_KjU3 = omegaSkin2.m9377getAccent0d7_KjU();
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            $composer.startReplaceGroup(100909941);
                            str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                            ComposerKt.sourceInformation($composer, str6);
                            it$iv2 = $composer.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv8 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$23$lambda$22$lambda$21();
                                    }
                                };
                                $composer.updateRememberedValue(value$iv8);
                                it$iv3 = value$iv8;
                            } else {
                                it$iv3 = it$iv2;
                            }
                            $composer.endReplaceGroup();
                            TextKt.m3225Text4IGK_g("全部已读", OmegaMotionKt.pressable$default(companion3, false, false, (Function0) it$iv3, 3, null), jM9377getAccent0d7_KjU3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg3, $composer, 6, 0, 65528);
                        } else {
                            str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                        }
                        $composer.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                        str7 = str14;
                        i2 = 844473419;
                        OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(641118011, true, new OmegaEngineUiKt$OmegaEngineSheet$2$1$7(fresh, state5, omegaSkin2, function8, function17, context, omegaHaptics2), $composer, 54), $composer, 54, 0);
                    }
                    $composer.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                    Arrangement.Horizontal horizontalArrangement$iv15 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
                    ComposerKt.sourceInformationMarkerStart($composer, i2, r15);
                    Modifier modifier$iv17 = Modifier.INSTANCE;
                    Alignment.Vertical verticalAlignment$iv15 = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv19 = RowKt.rowMeasurePolicy(horizontalArrangement$iv15, verticalAlignment$iv15, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv19 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv19 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer, modifier$iv17);
                    constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv110 = (($changed$iv$iv19 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function13 = constructor11;
                        $composer.createNode(function13);
                    } else {
                        function13 = constructor11;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv11 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash19 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv11.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv11.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv11));
                    $this$Layout_u24lambda_u240$iv$iv11.apply(Integer.valueOf(compositeKeyHash$iv$iv11), setCompositeKeyHash19);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv19, ComposeUiNode.INSTANCE.getSetModifier());
                    int i217 = ($changed$iv$iv$iv110 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, r14);
                    int i218 = ((48 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2431_u24lambda_u2429 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -1165187546, "C247@14428L186,247@14309L305,251@14700L158,251@14631L227:OmegaEngineUi.kt#ekthvz");
                    if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPaused()) {
                        str8 = "继续";
                    } else {
                        str8 = "暂停";
                    }
                    if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPaused()) {
                        pause = OmegaIcons.INSTANCE.getZap();
                    } else {
                        pause = OmegaIcons.INSTANCE.getPause();
                    }
                    Modifier modifierWeight$default6 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2429, Modifier.INSTANCE, 1.0f, false, 2, null);
                    $composer.startReplaceGroup(100964082);
                    ComposerKt.sourceInformation($composer, str6);
                    invalid$iv2 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context) | $composer.changed(state);
                    it$iv4 = $composer.rememberedValue();
                    if (!invalid$iv2) {
                        omegaSkin = omegaSkin2;
                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                        }
                        $composer.endReplaceGroup();
                        OmegaEngineUiKt.BigAction(str8, pause, modifierWeight$default6, false, (Function0) it$iv4, $composer, 0, 8);
                        OmegaGlyphDef stop3 = OmegaIcons.INSTANCE.getStop();
                        Modifier modifierWeight$default7 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2429, Modifier.INSTANCE, 1.0f, false, 2, null);
                        $composer.startReplaceGroup(100972758);
                        ComposerKt.sourceInformation($composer, str6);
                        invalid$iv3 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context);
                        it$iv5 = $composer.rememberedValue();
                        if (!invalid$iv3) {
                        }
                        Object value$iv9 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$27$lambda$26(omegaHaptics2, context);
                            }
                        };
                        $composer.updateRememberedValue(value$iv9);
                        it$iv5 = value$iv9;
                        $composer.endReplaceGroup();
                        OmegaEngineUiKt.BigAction("停止", stop3, modifierWeight$default7, true, (Function0) it$iv5, $composer, 3126, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                        Modifier modifier$iv18 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.Horizontal horizontalArrangement$iv16 = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical verticalAlignment$iv16 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv16, verticalAlignment$iv16, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        int $changed$iv$iv110 = (438 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv110 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer, modifier$iv18);
                        constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv111 = (($changed$iv$iv110 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            $composer.createNode(constructor12);
                        } else {
                            $composer.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv12 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv12.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                        $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv12), setCompositeKeyHash110);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv110, ComposeUiNode.INSTANCE.getSetModifier());
                        $changed$iv = ($changed$iv$iv$iv111 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                        int i219 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -1164442306, "C:OmegaEngineUi.kt#ekthvz");
                        $composer.startReplaceGroup(100985514);
                        ComposerKt.sourceInformation($composer, "*259@15130L75,260@15226L28,261@15275L57,262@15353L29");
                        $this$forEach$iv2 = OmegaEngine.Status.getEntries();
                        $i$f$forEach2 = 0;
                        while (r34.hasNext()) {
                            OmegaEngine.Status st4 = (OmegaEngine.Status) element$iv5;
                            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(9)), RoundedCornerShapeKt.getCircleShape()), OmegaEngineUiKt.engineTint(st4).getFirst().m5213unboximpl(), null, 2, null), $composer, 0);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer, 6);
                            TextKt.m3225Text4IGK_g(st4.getLabel(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                            $i$f$forEach2 = $i$f$forEach2;
                            $this$forEach$iv2 = $this$forEach$iv2;
                            $changed$iv = $changed$iv;
                        }
                        $composer.endReplaceGroup();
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
                        }
                    }
                    omegaSkin = omegaSkin2;
                    Object value$iv10 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$25$lambda$24(omegaHaptics2, context, state);
                        }
                    };
                    $composer.updateRememberedValue(value$iv10);
                    it$iv4 = value$iv10;
                    $composer.endReplaceGroup();
                    OmegaEngineUiKt.BigAction(str8, pause, modifierWeight$default6, false, (Function0) it$iv4, $composer, 0, 8);
                    OmegaGlyphDef stop4 = OmegaIcons.INSTANCE.getStop();
                    Modifier modifierWeight$default8 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2429, Modifier.INSTANCE, 1.0f, false, 2, null);
                    $composer.startReplaceGroup(100972758);
                    ComposerKt.sourceInformation($composer, str6);
                    invalid$iv3 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context);
                    it$iv5 = $composer.rememberedValue();
                    if (!invalid$iv3) {
                    }
                    Object value$iv11 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$27$lambda$26(omegaHaptics2, context);
                        }
                    };
                    $composer.updateRememberedValue(value$iv11);
                    it$iv5 = value$iv11;
                    $composer.endReplaceGroup();
                    OmegaEngineUiKt.BigAction("停止", stop4, modifierWeight$default8, true, (Function0) it$iv5, $composer, 3126, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                    Modifier modifier$iv19 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal horizontalArrangement$iv17 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical verticalAlignment$iv17 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv111 = RowKt.rowMeasurePolicy(horizontalArrangement$iv17, verticalAlignment$iv17, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    int $changed$iv$iv111 = (438 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv111 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer, modifier$iv19);
                    constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv112 = (($changed$iv$iv111 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        $composer.createNode(constructor12);
                    } else {
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv12 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv12.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                    $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv12), setCompositeKeyHash111);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv111, ComposeUiNode.INSTANCE.getSetModifier());
                    $changed$iv = ($changed$iv$iv$iv112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                    int i2110 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1164442306, "C:OmegaEngineUi.kt#ekthvz");
                    $composer.startReplaceGroup(100985514);
                    ComposerKt.sourceInformation($composer, "*259@15130L75,260@15226L28,261@15275L57,262@15353L29");
                    $this$forEach$iv2 = OmegaEngine.Status.getEntries();
                    $i$f$forEach2 = 0;
                    while (r34.hasNext()) {
                        OmegaEngine.Status st5 = (OmegaEngine.Status) element$iv5;
                        BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(9)), RoundedCornerShapeKt.getCircleShape()), OmegaEngineUiKt.engineTint(st5).getFirst().m5213unboximpl(), null, 2, null), $composer, 0);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer, 6);
                        TextKt.m3225Text4IGK_g(st5.getLabel(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                        $i$f$forEach2 = $i$f$forEach2;
                        $this$forEach$iv2 = $this$forEach$iv2;
                        $changed$iv = $changed$iv;
                    }
                    $composer.endReplaceGroup();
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
                    }
                }
                $composer.startReplaceGroup(100874933);
                ComposerKt.sourceInformation($composer, "*207@11664L30,208@11715L377");
                if (d == null) {
                    str5 = str4;
                } else {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                    Alignment.Vertical verticalAlignment$iv18 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv110 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv18 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv18, verticalAlignment$iv18, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv112 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv112 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer, modifier$iv110);
                    constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv113 = (($changed$iv$iv112 << 6) & 896) | 6;
                    str5 = str4;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str5);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function11 = constructor9;
                        $composer.createNode(function11);
                    } else {
                        function11 = constructor9;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv9 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv9.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                    $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), setCompositeKeyHash112);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv112, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2111 = ($changed$iv$iv$iv113 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i2112 = ((384 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2418_u24lambda_u2419 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, 476793336, "C209@11793L41,210@11859L29,211@11913L78,212@12016L54:OmegaEngineUi.kt#ekthvz");
                    OmegaEngineUiKt.StepMark(OmegaActivityFeed.State.RUNNING, $composer, 6);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                    TextKt.m3225Text4IGK_g(d, RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2418_u24lambda_u2419, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer, 0, 0, 65528);
                    TextKt.m3225Text4IGK_g("进行中", (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 6, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $this$filter$iv = OmegaEngineUiKt.OmegaEngineSheet$lambda$7(state4);
                destination$iv$iv = new ArrayList();
                while (r8.hasNext()) {
                    it3 = (com.omegabot.core.Suggestion) element$iv$iv;
                    Iterable $this$filter$iv4 = $this$filter$iv;
                    if (Intrinsics.areEqual(it3.getStatus(), "new")) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$filter$iv = $this$filter$iv4;
                }
                fresh = (List) destination$iv$iv;
                $composer.startReplaceGroup(1904138497);
                ComposerKt.sourceInformation($composer, "219@12318L30,220@12365L424,224@12806L29,225@12887L1277,225@12852L1312");
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$8(state5).isEmpty()) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                    Alignment.Vertical verticalAlignment$iv19 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv111 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv19 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv113 = RowKt.rowMeasurePolicy(horizontalArrangement$iv19, verticalAlignment$iv19, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv113 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv113 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer, modifier$iv111);
                    constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv114 = (($changed$iv$iv113 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str5);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function12 = constructor10;
                        $composer.createNode(function12);
                    } else {
                        function12 = constructor10;
                        $composer.useNode();
                    }
                    String str15 = str5;
                    $this$Layout_u24lambda_u240$iv$iv10 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv10.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                    $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), setCompositeKeyHash113);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv113, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2113 = ($changed$iv$iv$iv114 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i2114 = ((384 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2431_u24lambda_u2426 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -1167049313, "C221@12439L126:OmegaEngineUi.kt#ekthvz");
                    TextStyle caption8 = OmegaType.INSTANCE.getCaption();
                    TextKt.m3225Text4IGK_g("未读结果", RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2426, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption8.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption8.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption8.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption8.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption8.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption8.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption8.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption8.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption8.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption8.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption8.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption8.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption8.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption8.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption8.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption8.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption8.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption8.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption8.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption8.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption8.platformStyle : null, (16777183 & 1048576) != 0 ? caption8.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption8.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption8.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption8.paragraphStyle.getTextMotion() : null), $composer, 6, 0, 65528);
                    $composer.startReplaceGroup(100905137);
                    ComposerKt.sourceInformation($composer, "222@12741L29,222@12614L157");
                    if (OmegaEngineUiKt.OmegaEngineSheet$lambda$8(state5).isEmpty()) {
                        TextStyle caption9 = OmegaType.INSTANCE.getCaption();
                        TextStyle textStyleM7406copyp1EtxEg4 = caption9.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption9.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption9.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption9.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption9.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption9.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption9.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption9.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption9.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption9.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption9.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption9.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption9.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption9.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption9.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption9.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption9.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption9.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption9.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption9.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption9.platformStyle : null, (16777183 & 1048576) != 0 ? caption9.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption9.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption9.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption9.paragraphStyle.getTextMotion() : null);
                        long jM9377getAccent0d7_KjU4 = omegaSkin2.m9377getAccent0d7_KjU();
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        $composer.startReplaceGroup(100909941);
                        str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                        ComposerKt.sourceInformation($composer, str6);
                        it$iv2 = $composer.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv12 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$23$lambda$22$lambda$21();
                                }
                            };
                            $composer.updateRememberedValue(value$iv12);
                            it$iv3 = value$iv12;
                        } else {
                            it$iv3 = it$iv2;
                        }
                        $composer.endReplaceGroup();
                        TextKt.m3225Text4IGK_g("全部已读", OmegaMotionKt.pressable$default(companion4, false, false, (Function0) it$iv3, 3, null), jM9377getAccent0d7_KjU4, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg4, $composer, 6, 0, 65528);
                    } else {
                        str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                    str7 = str15;
                    i2 = 844473419;
                    OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(641118011, true, new OmegaEngineUiKt$OmegaEngineSheet$2$1$7(fresh, state5, omegaSkin2, function8, function17, context, omegaHaptics2), $composer, 54), $composer, 54, 0);
                } else {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                    Alignment.Vertical verticalAlignment$iv110 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv112 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv110 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv110, verticalAlignment$iv110, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv114 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv114 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv114 = ComposedModifierKt.materializeModifier($composer, modifier$iv112);
                    constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv115 = (($changed$iv$iv114 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str5);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function12 = constructor10;
                        $composer.createNode(function12);
                    } else {
                        function12 = constructor10;
                        $composer.useNode();
                    }
                    String str16 = str5;
                    $this$Layout_u24lambda_u240$iv$iv10 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv10.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                    $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), setCompositeKeyHash114);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv114, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2115 = ($changed$iv$iv$iv115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i2116 = ((384 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2431_u24lambda_u2427 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -1167049313, "C221@12439L126:OmegaEngineUi.kt#ekthvz");
                    TextStyle caption10 = OmegaType.INSTANCE.getCaption();
                    TextKt.m3225Text4IGK_g("未读结果", RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2427, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption10.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption10.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption10.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption10.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption10.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption10.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption10.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption10.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption10.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption10.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption10.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption10.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption10.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption10.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption10.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption10.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption10.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption10.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption10.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption10.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption10.platformStyle : null, (16777183 & 1048576) != 0 ? caption10.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption10.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption10.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption10.paragraphStyle.getTextMotion() : null), $composer, 6, 0, 65528);
                    $composer.startReplaceGroup(100905137);
                    ComposerKt.sourceInformation($composer, "222@12741L29,222@12614L157");
                    if (OmegaEngineUiKt.OmegaEngineSheet$lambda$8(state5).isEmpty()) {
                        TextStyle caption11 = OmegaType.INSTANCE.getCaption();
                        TextStyle textStyleM7406copyp1EtxEg5 = caption11.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption11.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption11.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption11.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption11.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption11.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption11.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption11.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption11.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption11.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption11.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption11.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption11.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption11.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption11.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption11.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption11.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption11.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption11.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption11.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption11.platformStyle : null, (16777183 & 1048576) != 0 ? caption11.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption11.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption11.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption11.paragraphStyle.getTextMotion() : null);
                        long jM9377getAccent0d7_KjU5 = omegaSkin2.m9377getAccent0d7_KjU();
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        $composer.startReplaceGroup(100909941);
                        str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                        ComposerKt.sourceInformation($composer, str6);
                        it$iv2 = $composer.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv13 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$23$lambda$22$lambda$21();
                                }
                            };
                            $composer.updateRememberedValue(value$iv13);
                            it$iv3 = value$iv13;
                        } else {
                            it$iv3 = it$iv2;
                        }
                        $composer.endReplaceGroup();
                        TextKt.m3225Text4IGK_g("全部已读", OmegaMotionKt.pressable$default(companion5, false, false, (Function0) it$iv3, 3, null), jM9377getAccent0d7_KjU5, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg5, $composer, 6, 0, 65528);
                    } else {
                        str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                    str7 = str16;
                    i2 = 844473419;
                    OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(641118011, true, new OmegaEngineUiKt$OmegaEngineSheet$2$1$7(fresh, state5, omegaSkin2, function8, function17, context, omegaHaptics2), $composer, 54), $composer, 54, 0);
                }
                $composer.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                Arrangement.Horizontal horizontalArrangement$iv111 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart($composer, i2, r15);
                Modifier modifier$iv113 = Modifier.INSTANCE;
                Alignment.Vertical verticalAlignment$iv111 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv115 = RowKt.rowMeasurePolicy(horizontalArrangement$iv111, verticalAlignment$iv111, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv115 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv115 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv115 = ComposedModifierKt.materializeModifier($composer, modifier$iv113);
                constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv116 = (($changed$iv$iv115 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function13 = constructor11;
                    $composer.createNode(function13);
                } else {
                    function13 = constructor11;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv11 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv11.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv11.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv11));
                $this$Layout_u24lambda_u240$iv$iv11.apply(Integer.valueOf(compositeKeyHash$iv$iv11), setCompositeKeyHash115);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv115, ComposeUiNode.INSTANCE.getSetModifier());
                int i2117 = ($changed$iv$iv$iv116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, r14);
                int i2118 = ((48 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2431_u24lambda_u24210 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1165187546, "C247@14428L186,247@14309L305,251@14700L158,251@14631L227:OmegaEngineUi.kt#ekthvz");
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPaused()) {
                    str8 = "继续";
                } else {
                    str8 = "暂停";
                }
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPaused()) {
                    pause = OmegaIcons.INSTANCE.getZap();
                } else {
                    pause = OmegaIcons.INSTANCE.getPause();
                }
                Modifier modifierWeight$default9 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24210, Modifier.INSTANCE, 1.0f, false, 2, null);
                $composer.startReplaceGroup(100964082);
                ComposerKt.sourceInformation($composer, str6);
                invalid$iv2 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context) | $composer.changed(state);
                it$iv4 = $composer.rememberedValue();
                if (!invalid$iv2) {
                    omegaSkin = omegaSkin2;
                    if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    }
                    $composer.endReplaceGroup();
                    OmegaEngineUiKt.BigAction(str8, pause, modifierWeight$default9, false, (Function0) it$iv4, $composer, 0, 8);
                    OmegaGlyphDef stop5 = OmegaIcons.INSTANCE.getStop();
                    Modifier modifierWeight$default10 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24210, Modifier.INSTANCE, 1.0f, false, 2, null);
                    $composer.startReplaceGroup(100972758);
                    ComposerKt.sourceInformation($composer, str6);
                    invalid$iv3 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context);
                    it$iv5 = $composer.rememberedValue();
                    if (!invalid$iv3) {
                    }
                    Object value$iv14 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$27$lambda$26(omegaHaptics2, context);
                        }
                    };
                    $composer.updateRememberedValue(value$iv14);
                    it$iv5 = value$iv14;
                    $composer.endReplaceGroup();
                    OmegaEngineUiKt.BigAction("停止", stop5, modifierWeight$default10, true, (Function0) it$iv5, $composer, 3126, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                    Modifier modifier$iv114 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal horizontalArrangement$iv112 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical verticalAlignment$iv112 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv116 = RowKt.rowMeasurePolicy(horizontalArrangement$iv112, verticalAlignment$iv112, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    int $changed$iv$iv116 = (438 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv116 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer, modifier$iv114);
                    constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv117 = (($changed$iv$iv116 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        $composer.createNode(constructor12);
                    } else {
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv12 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv12.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                    $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv12), setCompositeKeyHash116);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv116, ComposeUiNode.INSTANCE.getSetModifier());
                    $changed$iv = ($changed$iv$iv$iv117 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                    int i2119 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1164442306, "C:OmegaEngineUi.kt#ekthvz");
                    $composer.startReplaceGroup(100985514);
                    ComposerKt.sourceInformation($composer, "*259@15130L75,260@15226L28,261@15275L57,262@15353L29");
                    $this$forEach$iv2 = OmegaEngine.Status.getEntries();
                    $i$f$forEach2 = 0;
                    while (r34.hasNext()) {
                        OmegaEngine.Status st6 = (OmegaEngine.Status) element$iv5;
                        BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(9)), RoundedCornerShapeKt.getCircleShape()), OmegaEngineUiKt.engineTint(st6).getFirst().m5213unboximpl(), null, 2, null), $composer, 0);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer, 6);
                        TextKt.m3225Text4IGK_g(st6.getLabel(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                        $i$f$forEach2 = $i$f$forEach2;
                        $this$forEach$iv2 = $this$forEach$iv2;
                        $changed$iv = $changed$iv;
                    }
                    $composer.endReplaceGroup();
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
                    }
                }
                omegaSkin = omegaSkin2;
                Object value$iv15 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$25$lambda$24(omegaHaptics2, context, state);
                    }
                };
                $composer.updateRememberedValue(value$iv15);
                it$iv4 = value$iv15;
                $composer.endReplaceGroup();
                OmegaEngineUiKt.BigAction(str8, pause, modifierWeight$default9, false, (Function0) it$iv4, $composer, 0, 8);
                OmegaGlyphDef stop6 = OmegaIcons.INSTANCE.getStop();
                Modifier modifierWeight$default11 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24210, Modifier.INSTANCE, 1.0f, false, 2, null);
                $composer.startReplaceGroup(100972758);
                ComposerKt.sourceInformation($composer, str6);
                invalid$iv3 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context);
                it$iv5 = $composer.rememberedValue();
                if (!invalid$iv3) {
                }
                Object value$iv16 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$27$lambda$26(omegaHaptics2, context);
                    }
                };
                $composer.updateRememberedValue(value$iv16);
                it$iv5 = value$iv16;
                $composer.endReplaceGroup();
                OmegaEngineUiKt.BigAction("停止", stop6, modifierWeight$default11, true, (Function0) it$iv5, $composer, 3126, 0);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                Modifier modifier$iv115 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalArrangement$iv113 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical verticalAlignment$iv113 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv113, verticalAlignment$iv113, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv117 = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv117 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer, modifier$iv115);
                constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv118 = (($changed$iv$iv117 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(constructor12);
                } else {
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv12 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv12.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv12), setCompositeKeyHash117);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv117, ComposeUiNode.INSTANCE.getSetModifier());
                $changed$iv = ($changed$iv$iv$iv118 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
                int i21110 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1164442306, "C:OmegaEngineUi.kt#ekthvz");
                $composer.startReplaceGroup(100985514);
                ComposerKt.sourceInformation($composer, "*259@15130L75,260@15226L28,261@15275L57,262@15353L29");
                $this$forEach$iv2 = OmegaEngine.Status.getEntries();
                $i$f$forEach2 = 0;
                while (r34.hasNext()) {
                    OmegaEngine.Status st7 = (OmegaEngine.Status) element$iv5;
                    BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(9)), RoundedCornerShapeKt.getCircleShape()), OmegaEngineUiKt.engineTint(st7).getFirst().m5213unboximpl(), null, 2, null), $composer, 0);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer, 6);
                    TextKt.m3225Text4IGK_g(st7.getLabel(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                    $i$f$forEach2 = $i$f$forEach2;
                    $this$forEach$iv2 = $this$forEach$iv2;
                    $changed$iv = $changed$iv;
                }
                $composer.endReplaceGroup();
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
                }
            }
            omegaHaptics = omegaHaptics3;
            $this$Layout_u24lambda_u240$iv$iv14.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv14));
            $this$Layout_u24lambda_u240$iv$iv14.apply(Integer.valueOf(compositeKeyHash$iv$iv14), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i30 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            int i31 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1107173423, "C125@6045L1758,152@7994L30,155@8154L56,153@8037L265,158@8315L30,159@8358L397,167@8768L30,168@8811L416,173@9240L30,177@9483L2641,245@14191L30,246@14234L638,256@14885L30,257@14928L486:OmegaEngineUi.kt#ekthvz");
            Alignment.Vertical verticalAlignment$iv20 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv20 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv20 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv20 = RowKt.rowMeasurePolicy(horizontalArrangement$iv20, verticalAlignment$iv20, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv20 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv20 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv20 = ComposedModifierKt.materializeModifier($composer, modifier$iv20);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv20 = (($changed$iv$iv20 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor;
                $composer.createNode(function1);
            } else {
                function1 = constructor;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv20, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv20, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash20 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash20);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv20, ComposeUiNode.INSTANCE.getSetModifier());
            int i32 = ($changed$iv$iv$iv20 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i33 = ((384 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2431_u24lambda_u245 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1173281119, "C127@6168L144,128@6329L29,129@6375L1167,144@7559L230:OmegaEngineUi.kt#ekthvz");
            Pair<Color, Color> pairEngineTint2 = OmegaEngineUiKt.engineTint(OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getStatus());
            long a2 = pairEngineTint2.component1().m5213unboximpl();
            long b2 = pairEngineTint2.component2().m5213unboximpl();
            if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getRunning()) {
                orbState = OrbState.ACTING;
            } else {
                orbState = OrbState.IDLE;
            }
            OrbState orbState3 = orbState;
            float fM7946constructorimpl2 = Dp.m7946constructorimpl(52);
            Color colorM5193boximpl4 = Color.m5193boximpl(a2);
            Color colorM5193boximpl5 = Color.m5193boximpl(b2);
            if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getRunning()) {
                i = 1100;
            } else {
                i = 3800;
            }
            OmegaComponentsKt.m9140OmegaOrbmoGryEg(orbState3, null, fM7946constructorimpl2, 0.0f, colorM5193boximpl4, colorM5193boximpl5, i, $composer, 384, 10);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
            Modifier modifier$iv21 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv21 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv21 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv21 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv21 = ComposedModifierKt.materializeModifier($composer, modifier$iv21);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv21 = (($changed$iv$iv21 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor2;
                $composer.createNode(function2);
            } else {
                function2 = constructor2;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv21, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv21, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash21 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash21);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv21, ComposeUiNode.INSTANCE.getSetModifier());
            int i34 = ($changed$iv$iv$iv21 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
            int i35 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1696832479, "C130@6425L104,131@6550L974:OmegaEngineUi.kt#ekthvz");
            TextStyle title2 = OmegaType.INSTANCE.getTitle();
            long arg0$iv2 = OmegaType.INSTANCE.getRow().m7411getFontSizeXSAIIZE();
            TextUnitKt.m8153checkArithmeticR2X_6o(arg0$iv2);
            TextKt.m3225Text4IGK_g("Omega 引擎", (Modifier) null, omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, title2.m7406copyp1EtxEg((16777183 & 1) != 0 ? title2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? title2.spanStyle.getFontSize() : TextUnitKt.pack(TextUnit.m8138getRawTypeimpl(arg0$iv2), TextUnit.m8140getValueimpl(arg0$iv2) * 1.25f), (16777183 & 4) != 0 ? title2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? title2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? title2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? title2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? title2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? title2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? title2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? title2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? title2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? title2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? title2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? title2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? title2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? title2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? title2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? title2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? title2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? title2.platformStyle : null, (16777183 & 1048576) != 0 ? title2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? title2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? title2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? title2.paragraphStyle.getTextMotion() : null), $composer, 6, 0, 65530);
            Alignment.Vertical verticalAlignment$iv21 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv22 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv21 = Arrangement.INSTANCE.getStart();
            int $i$f$Row3 = ((384 >> 3) & 14) | ((384 >> 3) & 112);
            MeasurePolicy measurePolicy$iv22 = RowKt.rowMeasurePolicy(horizontalArrangement$iv21, verticalAlignment$iv21, $composer, $i$f$Row3);
            int $changed$iv$iv22 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv22 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv22 = ComposedModifierKt.materializeModifier($composer, modifier$iv22);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv22 = (($changed$iv$iv22 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function3 = constructor3;
                $composer.createNode(function3);
            } else {
                function3 = constructor3;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv22, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv22, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash22 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash22);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv22, ComposeUiNode.INSTANCE.getSetModifier());
            int i36 = ($changed$iv$iv$iv22 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance9 = RowScopeInstance.INSTANCE;
            int i110 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 471688163, "C132@6628L632,140@7285L28,141@7338L164:OmegaEngineUi.kt#ekthvz");
            Modifier modifier$iv23 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.m5201copywmQWz5c(a2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(a2) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(a2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(a2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(a2) : 0.0f), null, 2, null), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3));
            Alignment.Vertical verticalAlignment$iv22 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv22 = Arrangement.INSTANCE.getStart();
            int $i$f$Row4 = ((384 >> 3) & 14) | ((384 >> 3) & 112);
            MeasurePolicy measurePolicy$iv23 = RowKt.rowMeasurePolicy(horizontalArrangement$iv22, verticalAlignment$iv22, $composer, $i$f$Row4);
            int $changed$iv$iv23 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv23 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv23 = ComposedModifierKt.materializeModifier($composer, modifier$iv23);
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv23 = (($changed$iv$iv23 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function4 = constructor4;
                $composer.createNode(function4);
            } else {
                function4 = constructor4;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv23, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv23, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash23 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash23);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv23, ComposeUiNode.INSTANCE.getSetModifier());
            int i111 = ($changed$iv$iv$iv23 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance10 = RowScopeInstance.INSTANCE;
            int i112 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 674818219, "C136@6911L56,137@6996L28,138@7053L181:OmegaEngineUi.kt#ekthvz");
            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), RoundedCornerShapeKt.getCircleShape()), a2, null, 2, null), $composer, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
            if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPaused()) {
                label = OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getStatus().getLabel();
            } else {
                label = OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getStatus().getLabel();
            }
            TextStyle caption12 = OmegaType.INSTANCE.getCaption();
            TextKt.m3225Text4IGK_g(label, (Modifier) null, omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption12.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption12.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption12.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption12.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption12.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption12.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption12.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption12.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption12.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption12.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption12.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption12.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption12.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption12.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption12.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption12.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption12.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption12.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption12.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption12.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption12.platformStyle : null, (16777183 & 1048576) != 0 ? caption12.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption12.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption12.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption12.paragraphStyle.getTextMotion() : null), $composer, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
            if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getRunning()) {
                strMins = OmegaEngineUiKt.mins(OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getRunningSince(), OmegaEngineUiKt.OmegaEngineSheet$lambda$10(mutableLongState));
            } else {
                strMins = CollectionsKt.listOf((Object[]) new String[]{"手动", "半自动", "全自动"}).get(RangesKt.coerceIn(OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getAutonomy(), 0, 2)) + "模式";
            }
            TextKt.m3225Text4IGK_g(strMins, (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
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
            omegaHaptics2 = omegaHaptics;
            simpleDateFormat = simpleDateFormat3;
            Modifier modifier$iv24 = OmegaMotionKt.pressable$default(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(40)), RoundedCornerShapeKt.getCircleShape()), omegaSkin2.m9382getGlass0d7_KjU(), null, 2, null), false, false, function15, 3, null);
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv24 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv24 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv24 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv24 = ComposedModifierKt.materializeModifier($composer, modifier$iv24);
            constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv24 = (($changed$iv$iv24 << 6) & 896) | 6;
            str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function5 = constructor5;
                $composer.createNode(function5);
            } else {
                function5 = constructor5;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv24, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv24, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash24 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash24);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv24, ComposeUiNode.INSTANCE.getSetModifier());
            int i113 = ($changed$iv$iv$iv24 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i114 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1695587054, "C145@7713L58:OmegaEngineUi.kt#ekthvz");
            OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getX(), "关闭", null, Dp.m7946constructorimpl(20), omegaSkin2.m9384getInk0d7_KjU(), false, 0L, null, false, $composer, 3126, 484);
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
            $composer.startReplaceGroup(1903994846);
            ComposerKt.sourceInformation($composer, "149@7853L30,150@7931L35,150@7900L67");
            if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getModelOk()) {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                $composer.startReplaceGroup(1903998396);
                ComposerKt.sourceInformation($composer, "CC(remember):OmegaEngineUi.kt#9igjgp");
                function6 = function15;
                invalid$iv4 = $composer.changed(function6) | $composer.changed(function16);
                it$iv6 = $composer.rememberedValue();
                if (invalid$iv4) {
                    Object value$iv17 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$6$lambda$5(function6, function16);
                        }
                    };
                    $composer.updateRememberedValue(value$iv17);
                    it$iv6 = value$iv17;
                } else {
                    Object value$iv18 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$6$lambda$5(function6, function16);
                        }
                    };
                    $composer.updateRememberedValue(value$iv18);
                    it$iv6 = value$iv18;
                }
                $composer.endReplaceGroup();
                OmegaEngineUiKt.OmegaModelBanner((Function0) it$iv6, null, $composer, 0, 2);
            } else {
                function6 = function15;
            }
            $composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
            List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"手动", "半自动", "全自动"});
            int iCoerceIn2 = RangesKt.coerceIn(OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getAutonomy(), 0, 2);
            $composer.startReplaceGroup(1904005553);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaEngineUi.kt#9igjgp");
            invalid$iv = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context);
            it$iv = $composer.rememberedValue();
            if (invalid$iv) {
                Object value$iv19 = new Function1() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$8$lambda$7(omegaHaptics2, context, ((Integer) obj).intValue());
                    }
                };
                $composer.updateRememberedValue(value$iv19);
                it$iv = value$iv19;
            } else {
                Object value$iv110 = new Function1() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$8$lambda$7(omegaHaptics2, context, ((Integer) obj).intValue());
                    }
                };
                $composer.updateRememberedValue(value$iv110);
                it$iv = value$iv110;
            }
            $composer.endReplaceGroup();
            OmegaFormKt.m9195OmegaSegmentedPfoAEA0(listListOf2, iCoerceIn2, (Function1) it$iv, null, CollectionsKt.listOf((Object[]) new OmegaGlyphDef[]{null, null, OmegaIcons.INSTANCE.getZap()}), Dp.m7946constructorimpl(48), null, $composer, 221190, 72);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
            switch (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getAutonomy()) {
                case 0:
                    str2 = "手动：Omega 只在你开口时做事，主动发现的事情只给建议，不会自己执行。";
                    break;
                case 1:
                    str2 = "半自动：Omega 先拆好步骤给你看，你确认后再执行；低风险的小事会直接做。";
                    break;
                default:
                    str2 = "全自动：Omega 会主动执行任务，敏感操作（付款、发消息、删除）仍会先问你。运行时显示常驻通知。";
                    break;
            }
            TextKt.m3225Text4IGK_g(str2, (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer, 0, 0, 65530);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
            Arrangement.Horizontal horizontalArrangement$iv23 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv$iv3 = Modifier.INSTANCE;
            Alignment.Vertical verticalAlignment$iv23 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv25 = RowKt.rowMeasurePolicy(horizontalArrangement$iv23, verticalAlignment$iv23, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv25 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv25 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv25 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv3);
            constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv25 = (($changed$iv$iv25 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function7 = constructor6;
                $composer.createNode(function7);
            } else {
                function7 = constructor6;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv25, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv25, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash25 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
            $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash25);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv25, ComposeUiNode.INSTANCE.getSetModifier());
            int i115 = ($changed$iv$iv$iv25 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i116 = ((48 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2431_u24lambda_u2410 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1170574044, "C169@8886L112,170@9015L67,171@9099L114:OmegaEngineUi.kt#ekthvz");
            if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getModelOk()) {
                str3 = "可用";
            } else {
                str3 = "不可用";
            }
            Modifier modifierWeight$default12 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2410, Modifier.INSTANCE, 1.0f, false, 2, null);
            if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getModelOk()) {
                jM9391getWarn0d7_KjU = omegaSkin2.m9387getOk0d7_KjU();
            } else {
                jM9391getWarn0d7_KjU = omegaSkin2.m9391getWarn0d7_KjU();
            }
            OmegaEngineUiKt.m9187StatTilex3qM97A("模型", str3, modifierWeight$default12, Color.m5193boximpl(jM9391getWarn0d7_KjU), null, $composer, 6, 16);
            OmegaEngineUiKt.m9187StatTilex3qM97A("今日动作", String.valueOf(OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getTodayActions()), RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2410, Modifier.INSTANCE, 1.0f, false, 2, null), null, null, $composer, 6, 24);
            String strValueOf2 = String.valueOf(OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPending());
            Modifier modifierWeight$default13 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2410, Modifier.INSTANCE, 1.0f, false, 2, null);
            if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPending() > 0) {
                colorM5193boximpl = Color.m5193boximpl(omegaSkin2.m9391getWarn0d7_KjU());
            } else {
                colorM5193boximpl = null;
            }
            OmegaEngineUiKt.m9187StatTilex3qM97A("待确认", strValueOf2, modifierWeight$default13, null, colorM5193boximpl, $composer, 6, 8);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
            $this$firstOrNull$iv = OmegaEngineUiKt.OmegaEngineSheet$lambda$6(state2);
            it = $this$firstOrNull$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    element$iv = it.next();
                    it7 = (Plan) element$iv;
                    $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                    if (it7.getState() == PlanState.RUNNING) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        $this$firstOrNull$iv = $this$firstOrNull$iv2;
                    }
                } else {
                    element$iv = null;
                }
            }
            plan = (Plan) element$iv;
            RoundedCornerShape shape2 = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9278getCardD9Ej5fM());
            Modifier modifierClip2 = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), shape2);
            if (omegaSkin2.getDark()) {
                jColor = omegaSkin2.m9390getSurface20d7_KjU();
            } else {
                jColor = ColorKt.Color(4294243574L);
            }
            Modifier modifier$iv25 = TestTagKt.testTag(PaddingKt.m835padding3ABfNKs(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(modifierClip2, jColor, null, 2, null), Dp.m7946constructorimpl((float) 0.8d), omegaSkin2.m9381getEdge0d7_KjU(), shape2), Dp.m7946constructorimpl(16)), "omega_engine_activity");
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv26 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv26 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv26 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv26 = ComposedModifierKt.materializeModifier($composer, modifier$iv25);
            constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv26 = (($changed$iv$iv26 << 6) & 896) | 6;
            function8 = function6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function9 = constructor7;
                $composer.createNode(function9);
            } else {
                function9 = constructor7;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv26, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv26, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash26 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
            $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash26);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv26, ComposeUiNode.INSTANCE.getSetModifier());
            int i117 = ($changed$iv$iv$iv26 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
            int i118 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1169670270, "C181@9733L757:OmegaEngineUi.kt#ekthvz");
            Alignment.Vertical verticalAlignment$iv24 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv26 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv24 = Arrangement.INSTANCE.getStart();
            int $changed$iv$iv$iv27 = ((384 >> 3) & 14) | ((384 >> 3) & 112);
            MeasurePolicy measurePolicy$iv27 = RowKt.rowMeasurePolicy(horizontalArrangement$iv24, verticalAlignment$iv24, $composer, $changed$iv$iv$iv27);
            int $changed$iv$iv27 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv27 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv27 = ComposedModifierKt.materializeModifier($composer, modifier$iv26);
            constructor8 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv119 = (($changed$iv$iv27 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function10 = constructor8;
                $composer.createNode(function10);
            } else {
                function10 = constructor8;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv8 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv27, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv27, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash27 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
            $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash27);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv27, ComposeUiNode.INSTANCE.getSetModifier());
            int i119 = ($changed$iv$iv$iv119 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i220 = ((384 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2413 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1693490989, "C184@10020L29,185@10070L83:OmegaEngineUi.kt#ekthvz");
            if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getRunning()) {
                $composer.startReplaceGroup(1746486572);
                ComposerKt.sourceInformation($composer, "182@9825L85");
                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), omegaSkin2.m9377getAccent0d7_KjU(), Dp.m7946constructorimpl(2), 0L, 0, $composer, 390, 24);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1693381684);
                ComposerKt.sourceInformation($composer, "183@9936L63");
                OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getPulse(), null, null, Dp.m7946constructorimpl(18), omegaSkin2.m9385getInk20d7_KjU(), false, 0L, null, false, $composer, 3126, 484);
                $composer.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
            TextKt.m3225Text4IGK_g("正在做什么", RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2413, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer, 6, 0, 65528);
            $composer.startReplaceGroup(1746497953);
            ComposerKt.sourceInformation($composer, "188@10338L112");
            if (plan != null) {
                $this$count$iv = plan.getSteps();
                $i$f$count = 0;
                if ($this$count$iv instanceof Collection) {
                    count$iv = 0;
                    while (r90.hasNext()) {
                        it6 = (PlanStep) element$iv2;
                        $this$count$iv = $this$count$iv;
                        $i$f$count = $i$f$count;
                        if (it6.getStatus() != StepStatus.DONE) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            count$iv++;
                            if (count$iv < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                } else {
                    count$iv = 0;
                    while (r90.hasNext()) {
                        it6 = (PlanStep) element$iv2;
                        $this$count$iv = $this$count$iv;
                        $i$f$count = $i$f$count;
                        if (it6.getStatus() != StepStatus.DONE) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            count$iv++;
                            if (count$iv < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                }
                int done2 = count$iv;
                TextKt.m3225Text4IGK_g(StringsKt.take(plan.getGoal(), 8) + ScheduledTaskDetailModel.CARD_SEPARATOR + done2 + "/" + plan.getSteps().size(), (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 3072, 57338);
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            recent = CollectionsKt.takeLast(OmegaEngineUiKt.OmegaEngineSheet$lambda$5(state3), 6);
            $composer.startReplaceGroup(100840142);
            ComposerKt.sourceInformation($composer, "193@10615L30,194@10666L84");
            if (recent.isEmpty()) {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                TextKt.m3225Text4IGK_g("现在没有在做的事。交给 Omega 的任务和主动执行的动作会显示在这里。", (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer, 6, 0, 65530);
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(100848268);
            ComposerKt.sourceInformation($composer, "*197@10828L30,198@10879L619");
            $this$forEach$iv = recent;
            $i$f$forEach = 0;
            it2 = $this$forEach$iv.iterator();
            while (it2.hasNext()) {
                Object element$iv6 = it2.next();
                st = (OmegaActivityFeed.Step) element$iv6;
                Iterable $this$forEach$iv4 = $this$forEach$iv;
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                Alignment.Vertical verticalAlignment$iv25 = Alignment.INSTANCE.getTop();
                int $i$f$forEach4 = $i$f$forEach;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv27 = Modifier.INSTANCE;
                Iterator it9 = it2;
                Arrangement.Horizontal horizontalArrangement$iv25 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv118 = RowKt.rowMeasurePolicy(horizontalArrangement$iv25, verticalAlignment$iv25, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv118 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv118 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv118 = ComposedModifierKt.materializeModifier($composer, modifier$iv27);
                constructor13 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv120 = (($changed$iv$iv118 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function14 = constructor13;
                    $composer.createNode(function14);
                } else {
                    function14 = constructor13;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv13 = Updater.m4522constructorimpl($composer);
                String str17 = str;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv13.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv13.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv13));
                $this$Layout_u24lambda_u240$iv$iv13.apply(Integer.valueOf(compositeKeyHash$iv$iv13), setCompositeKeyHash118);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv118, ComposeUiNode.INSTANCE.getSetModifier());
                int i221 = ($changed$iv$iv$iv120 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i222 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2414_u24lambda_u2414 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 475959033, "C199@10944L18,200@10987L29,201@11041L218,202@11284L28,203@11337L139:OmegaEngineUi.kt#ekthvz");
                OmegaEngineUiKt.StepMark(st.getState(), $composer, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                String strOmegaStepLabel2 = OmegaActivityPanelKt.omegaStepLabel(st.getTool(), st.getTitle());
                TextStyle body2 = OmegaType.INSTANCE.getBody();
                st.getState();
                OmegaActivityFeed.State state7 = OmegaActivityFeed.State.RUNNING;
                TextKt.m3225Text4IGK_g(strOmegaStepLabel2, RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2414_u24lambda_u2414, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, body2, $composer, 0, 3120, 55288);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                if (st.getState() == OmegaActivityFeed.State.RUNNING) {
                    str10 = "进行中";
                    simpleDateFormat2 = simpleDateFormat;
                } else {
                    simpleDateFormat2 = simpleDateFormat;
                    str10 = simpleDateFormat2.format(new Date(st.getStartedAt()));
                }
                Intrinsics.checkNotNull(str10);
                TextKt.m3225Text4IGK_g(str10, (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                simpleDateFormat = simpleDateFormat2;
                $i$f$forEach = $i$f$forEach4;
                $this$forEach$iv = $this$forEach$iv4;
                it2 = it9;
                str = str17;
            }
            str4 = str;
            $composer.endReplaceGroup();
            doing = OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getDoing();
            if (doing == null) {
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getRunning()) {
                    $this$none$iv = recent;
                    if ($this$none$iv instanceof Collection) {
                        it4 = $this$none$iv.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                Object element$iv7 = it4.next();
                                it5 = (OmegaActivityFeed.Step) element$iv7;
                                recent2 = recent;
                                str9 = doing;
                                if (it5.getState() == OmegaActivityFeed.State.RUNNING) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    z = false;
                                } else {
                                    recent = recent2;
                                    doing = str9;
                                }
                            } else {
                                str9 = doing;
                                z = true;
                            }
                        }
                    } else {
                        it4 = $this$none$iv.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                Object element$iv8 = it4.next();
                                it5 = (OmegaActivityFeed.Step) element$iv8;
                                recent2 = recent;
                                str9 = doing;
                                if (it5.getState() == OmegaActivityFeed.State.RUNNING) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    z = false;
                                } else {
                                    recent = recent2;
                                    doing = str9;
                                }
                            } else {
                                str9 = doing;
                                z = true;
                            }
                        }
                    }
                    if (z) {
                    }
                    if (z5) {
                    }
                    $composer.startReplaceGroup(100874933);
                    ComposerKt.sourceInformation($composer, "*207@11664L30,208@11715L377");
                    if (d == null) {
                        str5 = str4;
                    } else {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                        Alignment.Vertical verticalAlignment$iv114 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv116 = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv114 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv119 = RowKt.rowMeasurePolicy(horizontalArrangement$iv114, verticalAlignment$iv114, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv119 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv119 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv119 = ComposedModifierKt.materializeModifier($composer, modifier$iv116);
                        constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1110 = (($changed$iv$iv119 << 6) & 896) | 6;
                        str5 = str4;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, str5);
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function11 = constructor9;
                            $composer.createNode(function11);
                        } else {
                            function11 = constructor9;
                            $composer.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv9 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv9.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                        $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), setCompositeKeyHash119);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv119, ComposeUiNode.INSTANCE.getSetModifier());
                        int i21111 = ($changed$iv$iv$iv1110 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i21112 = ((384 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2418_u24lambda_u24110 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, 476793336, "C209@11793L41,210@11859L29,211@11913L78,212@12016L54:OmegaEngineUi.kt#ekthvz");
                        OmegaEngineUiKt.StepMark(OmegaActivityFeed.State.RUNNING, $composer, 6);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                        TextKt.m3225Text4IGK_g(d, RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2418_u24lambda_u24110, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer, 0, 0, 65528);
                        TextKt.m3225Text4IGK_g("进行中", (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 6, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        Unit unit7 = Unit.INSTANCE;
                        Unit unit8 = Unit.INSTANCE;
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $this$filter$iv = OmegaEngineUiKt.OmegaEngineSheet$lambda$7(state4);
                    destination$iv$iv = new ArrayList();
                    while (r8.hasNext()) {
                        it3 = (com.omegabot.core.Suggestion) element$iv$iv;
                        Iterable $this$filter$iv5 = $this$filter$iv;
                        if (Intrinsics.areEqual(it3.getStatus(), "new")) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        $this$filter$iv = $this$filter$iv5;
                    }
                    fresh = (List) destination$iv$iv;
                    $composer.startReplaceGroup(1904138497);
                    ComposerKt.sourceInformation($composer, "219@12318L30,220@12365L424,224@12806L29,225@12887L1277,225@12852L1312");
                    if (OmegaEngineUiKt.OmegaEngineSheet$lambda$8(state5).isEmpty()) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                        Alignment.Vertical verticalAlignment$iv115 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv117 = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv115 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv1110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv115, verticalAlignment$iv115, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv1110 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv1110 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1110 = ComposedModifierKt.materializeModifier($composer, modifier$iv117);
                        constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1111 = (($changed$iv$iv1110 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, str5);
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function12 = constructor10;
                            $composer.createNode(function12);
                        } else {
                            function12 = constructor10;
                            $composer.useNode();
                        }
                        String str18 = str5;
                        $this$Layout_u24lambda_u240$iv$iv10 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv1110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv10.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                        $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), setCompositeKeyHash1110);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv1110, ComposeUiNode.INSTANCE.getSetModifier());
                        int i21113 = ($changed$iv$iv$iv1111 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i21114 = ((384 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u2431_u24lambda_u24211 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, -1167049313, "C221@12439L126:OmegaEngineUi.kt#ekthvz");
                        TextStyle caption13 = OmegaType.INSTANCE.getCaption();
                        TextKt.m3225Text4IGK_g("未读结果", RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24211, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption13.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption13.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption13.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption13.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption13.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption13.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption13.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption13.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption13.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption13.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption13.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption13.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption13.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption13.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption13.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption13.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption13.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption13.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption13.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption13.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption13.platformStyle : null, (16777183 & 1048576) != 0 ? caption13.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption13.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption13.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption13.paragraphStyle.getTextMotion() : null), $composer, 6, 0, 65528);
                        $composer.startReplaceGroup(100905137);
                        ComposerKt.sourceInformation($composer, "222@12741L29,222@12614L157");
                        if (OmegaEngineUiKt.OmegaEngineSheet$lambda$8(state5).isEmpty()) {
                            TextStyle caption14 = OmegaType.INSTANCE.getCaption();
                            TextStyle textStyleM7406copyp1EtxEg6 = caption14.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption14.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption14.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption14.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption14.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption14.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption14.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption14.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption14.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption14.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption14.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption14.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption14.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption14.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption14.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption14.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption14.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption14.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption14.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption14.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption14.platformStyle : null, (16777183 & 1048576) != 0 ? caption14.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption14.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption14.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption14.paragraphStyle.getTextMotion() : null);
                            long jM9377getAccent0d7_KjU6 = omegaSkin2.m9377getAccent0d7_KjU();
                            Modifier.Companion companion6 = Modifier.INSTANCE;
                            $composer.startReplaceGroup(100909941);
                            str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                            ComposerKt.sourceInformation($composer, str6);
                            it$iv2 = $composer.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv111 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$23$lambda$22$lambda$21();
                                    }
                                };
                                $composer.updateRememberedValue(value$iv111);
                                it$iv3 = value$iv111;
                            } else {
                                it$iv3 = it$iv2;
                            }
                            $composer.endReplaceGroup();
                            TextKt.m3225Text4IGK_g("全部已读", OmegaMotionKt.pressable$default(companion6, false, false, (Function0) it$iv3, 3, null), jM9377getAccent0d7_KjU6, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg6, $composer, 6, 0, 65528);
                        } else {
                            str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                        }
                        $composer.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                        str7 = str18;
                        i2 = 844473419;
                        OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(641118011, true, new OmegaEngineUiKt$OmegaEngineSheet$2$1$7(fresh, state5, omegaSkin2, function8, function17, context, omegaHaptics2), $composer, 54), $composer, 54, 0);
                    } else {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                        Alignment.Vertical verticalAlignment$iv116 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv118 = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv116 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv1111 = RowKt.rowMeasurePolicy(horizontalArrangement$iv116, verticalAlignment$iv116, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv1111 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv1111 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1111 = ComposedModifierKt.materializeModifier($composer, modifier$iv118);
                        constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1112 = (($changed$iv$iv1111 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, str5);
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function12 = constructor10;
                            $composer.createNode(function12);
                        } else {
                            function12 = constructor10;
                            $composer.useNode();
                        }
                        String str19 = str5;
                        $this$Layout_u24lambda_u240$iv$iv10 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv1111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv10.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                        $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), setCompositeKeyHash1111);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv1111, ComposeUiNode.INSTANCE.getSetModifier());
                        int i21115 = ($changed$iv$iv$iv1112 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i21116 = ((384 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u2431_u24lambda_u24212 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, -1167049313, "C221@12439L126:OmegaEngineUi.kt#ekthvz");
                        TextStyle caption15 = OmegaType.INSTANCE.getCaption();
                        TextKt.m3225Text4IGK_g("未读结果", RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24212, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption15.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption15.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption15.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption15.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption15.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption15.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption15.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption15.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption15.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption15.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption15.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption15.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption15.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption15.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption15.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption15.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption15.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption15.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption15.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption15.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption15.platformStyle : null, (16777183 & 1048576) != 0 ? caption15.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption15.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption15.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption15.paragraphStyle.getTextMotion() : null), $composer, 6, 0, 65528);
                        $composer.startReplaceGroup(100905137);
                        ComposerKt.sourceInformation($composer, "222@12741L29,222@12614L157");
                        if (OmegaEngineUiKt.OmegaEngineSheet$lambda$8(state5).isEmpty()) {
                            TextStyle caption16 = OmegaType.INSTANCE.getCaption();
                            TextStyle textStyleM7406copyp1EtxEg7 = caption16.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption16.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption16.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption16.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption16.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption16.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption16.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption16.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption16.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption16.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption16.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption16.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption16.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption16.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption16.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption16.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption16.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption16.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption16.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption16.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption16.platformStyle : null, (16777183 & 1048576) != 0 ? caption16.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption16.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption16.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption16.paragraphStyle.getTextMotion() : null);
                            long jM9377getAccent0d7_KjU7 = omegaSkin2.m9377getAccent0d7_KjU();
                            Modifier.Companion companion7 = Modifier.INSTANCE;
                            $composer.startReplaceGroup(100909941);
                            str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                            ComposerKt.sourceInformation($composer, str6);
                            it$iv2 = $composer.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv112 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$23$lambda$22$lambda$21();
                                    }
                                };
                                $composer.updateRememberedValue(value$iv112);
                                it$iv3 = value$iv112;
                            } else {
                                it$iv3 = it$iv2;
                            }
                            $composer.endReplaceGroup();
                            TextKt.m3225Text4IGK_g("全部已读", OmegaMotionKt.pressable$default(companion7, false, false, (Function0) it$iv3, 3, null), jM9377getAccent0d7_KjU7, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg7, $composer, 6, 0, 65528);
                        } else {
                            str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                        }
                        $composer.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                        str7 = str19;
                        i2 = 844473419;
                        OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(641118011, true, new OmegaEngineUiKt$OmegaEngineSheet$2$1$7(fresh, state5, omegaSkin2, function8, function17, context, omegaHaptics2), $composer, 54), $composer, 54, 0);
                    }
                    $composer.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                    Arrangement.Horizontal horizontalArrangement$iv117 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
                    ComposerKt.sourceInformationMarkerStart($composer, i2, r15);
                    Modifier modifier$iv119 = Modifier.INSTANCE;
                    Alignment.Vertical verticalAlignment$iv117 = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv1112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv117, verticalAlignment$iv117, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv1112 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv1112 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1112 = ComposedModifierKt.materializeModifier($composer, modifier$iv119);
                    constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1113 = (($changed$iv$iv1112 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function13 = constructor11;
                        $composer.createNode(function13);
                    } else {
                        function13 = constructor11;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv11 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv1112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv1112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv11.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv11.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv11));
                    $this$Layout_u24lambda_u240$iv$iv11.apply(Integer.valueOf(compositeKeyHash$iv$iv11), setCompositeKeyHash1112);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv1112, ComposeUiNode.INSTANCE.getSetModifier());
                    int i21117 = ($changed$iv$iv$iv1113 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, r14);
                    int i21118 = ((48 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2431_u24lambda_u24213 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -1165187546, "C247@14428L186,247@14309L305,251@14700L158,251@14631L227:OmegaEngineUi.kt#ekthvz");
                    if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPaused()) {
                        str8 = "继续";
                    } else {
                        str8 = "暂停";
                    }
                    if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPaused()) {
                        pause = OmegaIcons.INSTANCE.getZap();
                    } else {
                        pause = OmegaIcons.INSTANCE.getPause();
                    }
                    Modifier modifierWeight$default14 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24213, Modifier.INSTANCE, 1.0f, false, 2, null);
                    $composer.startReplaceGroup(100964082);
                    ComposerKt.sourceInformation($composer, str6);
                    invalid$iv2 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context) | $composer.changed(state);
                    it$iv4 = $composer.rememberedValue();
                    if (!invalid$iv2) {
                        omegaSkin = omegaSkin2;
                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                        }
                        $composer.endReplaceGroup();
                        OmegaEngineUiKt.BigAction(str8, pause, modifierWeight$default14, false, (Function0) it$iv4, $composer, 0, 8);
                        OmegaGlyphDef stop7 = OmegaIcons.INSTANCE.getStop();
                        Modifier modifierWeight$default15 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24213, Modifier.INSTANCE, 1.0f, false, 2, null);
                        $composer.startReplaceGroup(100972758);
                        ComposerKt.sourceInformation($composer, str6);
                        invalid$iv3 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context);
                        it$iv5 = $composer.rememberedValue();
                        if (!invalid$iv3) {
                        }
                        Object value$iv113 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$27$lambda$26(omegaHaptics2, context);
                            }
                        };
                        $composer.updateRememberedValue(value$iv113);
                        it$iv5 = value$iv113;
                        $composer.endReplaceGroup();
                        OmegaEngineUiKt.BigAction("停止", stop7, modifierWeight$default15, true, (Function0) it$iv5, $composer, 3126, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                        Modifier modifier$iv1110 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.Horizontal horizontalArrangement$iv118 = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical verticalAlignment$iv118 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv1113 = RowKt.rowMeasurePolicy(horizontalArrangement$iv118, verticalAlignment$iv118, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        int $changed$iv$iv1113 = (438 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv1113 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1113 = ComposedModifierKt.materializeModifier($composer, modifier$iv1110);
                        constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1114 = (($changed$iv$iv1113 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            $composer.createNode(constructor12);
                        } else {
                            $composer.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv12 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv1113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv1113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv12.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                        $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv12), setCompositeKeyHash1113);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv1113, ComposeUiNode.INSTANCE.getSetModifier());
                        $changed$iv = ($changed$iv$iv$iv1114 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance11 = RowScopeInstance.INSTANCE;
                        int i21119 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -1164442306, "C:OmegaEngineUi.kt#ekthvz");
                        $composer.startReplaceGroup(100985514);
                        ComposerKt.sourceInformation($composer, "*259@15130L75,260@15226L28,261@15275L57,262@15353L29");
                        $this$forEach$iv2 = OmegaEngine.Status.getEntries();
                        $i$f$forEach2 = 0;
                        while (r34.hasNext()) {
                            OmegaEngine.Status st8 = (OmegaEngine.Status) element$iv5;
                            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(9)), RoundedCornerShapeKt.getCircleShape()), OmegaEngineUiKt.engineTint(st8).getFirst().m5213unboximpl(), null, 2, null), $composer, 0);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer, 6);
                            TextKt.m3225Text4IGK_g(st8.getLabel(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                            $i$f$forEach2 = $i$f$forEach2;
                            $this$forEach$iv2 = $this$forEach$iv2;
                            $changed$iv = $changed$iv;
                        }
                        $composer.endReplaceGroup();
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
                        }
                    }
                    omegaSkin = omegaSkin2;
                    Object value$iv114 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$25$lambda$24(omegaHaptics2, context, state);
                        }
                    };
                    $composer.updateRememberedValue(value$iv114);
                    it$iv4 = value$iv114;
                    $composer.endReplaceGroup();
                    OmegaEngineUiKt.BigAction(str8, pause, modifierWeight$default14, false, (Function0) it$iv4, $composer, 0, 8);
                    OmegaGlyphDef stop8 = OmegaIcons.INSTANCE.getStop();
                    Modifier modifierWeight$default16 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24213, Modifier.INSTANCE, 1.0f, false, 2, null);
                    $composer.startReplaceGroup(100972758);
                    ComposerKt.sourceInformation($composer, str6);
                    invalid$iv3 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context);
                    it$iv5 = $composer.rememberedValue();
                    if (!invalid$iv3) {
                    }
                    Object value$iv115 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$27$lambda$26(omegaHaptics2, context);
                        }
                    };
                    $composer.updateRememberedValue(value$iv115);
                    it$iv5 = value$iv115;
                    $composer.endReplaceGroup();
                    OmegaEngineUiKt.BigAction("停止", stop8, modifierWeight$default16, true, (Function0) it$iv5, $composer, 3126, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                    Modifier modifier$iv1111 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal horizontalArrangement$iv119 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical verticalAlignment$iv119 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv1114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv119, verticalAlignment$iv119, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    int $changed$iv$iv1114 = (438 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv1114 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1114 = ComposedModifierKt.materializeModifier($composer, modifier$iv1111);
                    constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1115 = (($changed$iv$iv1114 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        $composer.createNode(constructor12);
                    } else {
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv12 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv1114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv1114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv12.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                    $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv12), setCompositeKeyHash1114);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv1114, ComposeUiNode.INSTANCE.getSetModifier());
                    $changed$iv = ($changed$iv$iv$iv1115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance12 = RowScopeInstance.INSTANCE;
                    int i211110 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1164442306, "C:OmegaEngineUi.kt#ekthvz");
                    $composer.startReplaceGroup(100985514);
                    ComposerKt.sourceInformation($composer, "*259@15130L75,260@15226L28,261@15275L57,262@15353L29");
                    $this$forEach$iv2 = OmegaEngine.Status.getEntries();
                    $i$f$forEach2 = 0;
                    while (r34.hasNext()) {
                        OmegaEngine.Status st9 = (OmegaEngine.Status) element$iv5;
                        BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(9)), RoundedCornerShapeKt.getCircleShape()), OmegaEngineUiKt.engineTint(st9).getFirst().m5213unboximpl(), null, 2, null), $composer, 0);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer, 6);
                        TextKt.m3225Text4IGK_g(st9.getLabel(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                        $i$f$forEach2 = $i$f$forEach2;
                        $this$forEach$iv2 = $this$forEach$iv2;
                        $changed$iv = $changed$iv;
                    }
                    $composer.endReplaceGroup();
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
                    }
                }
                str9 = doing;
                if (z5) {
                }
                $composer.startReplaceGroup(100874933);
                ComposerKt.sourceInformation($composer, "*207@11664L30,208@11715L377");
                if (d == null) {
                    str5 = str4;
                } else {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                    Alignment.Vertical verticalAlignment$iv1110 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv1112 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv1110 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv1115 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1110, verticalAlignment$iv1110, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv1115 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv1115 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1115 = ComposedModifierKt.materializeModifier($composer, modifier$iv1112);
                    constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1116 = (($changed$iv$iv1115 << 6) & 896) | 6;
                    str5 = str4;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str5);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function11 = constructor9;
                        $composer.createNode(function11);
                    } else {
                        function11 = constructor9;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv9 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv1115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv1115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv9.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                    $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), setCompositeKeyHash1115);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv1115, ComposeUiNode.INSTANCE.getSetModifier());
                    int i211111 = ($changed$iv$iv$iv1116 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i211112 = ((384 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2418_u24lambda_u24111 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, 476793336, "C209@11793L41,210@11859L29,211@11913L78,212@12016L54:OmegaEngineUi.kt#ekthvz");
                    OmegaEngineUiKt.StepMark(OmegaActivityFeed.State.RUNNING, $composer, 6);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                    TextKt.m3225Text4IGK_g(d, RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2418_u24lambda_u24111, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer, 0, 0, 65528);
                    TextKt.m3225Text4IGK_g("进行中", (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 6, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    Unit unit9 = Unit.INSTANCE;
                    Unit unit10 = Unit.INSTANCE;
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $this$filter$iv = OmegaEngineUiKt.OmegaEngineSheet$lambda$7(state4);
                destination$iv$iv = new ArrayList();
                while (r8.hasNext()) {
                    it3 = (com.omegabot.core.Suggestion) element$iv$iv;
                    Iterable $this$filter$iv6 = $this$filter$iv;
                    if (Intrinsics.areEqual(it3.getStatus(), "new")) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$filter$iv = $this$filter$iv6;
                }
                fresh = (List) destination$iv$iv;
                $composer.startReplaceGroup(1904138497);
                ComposerKt.sourceInformation($composer, "219@12318L30,220@12365L424,224@12806L29,225@12887L1277,225@12852L1312");
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$8(state5).isEmpty()) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                    Alignment.Vertical verticalAlignment$iv1111 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv1113 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv1111 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv1116 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1111, verticalAlignment$iv1111, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv1116 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv1116 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1116 = ComposedModifierKt.materializeModifier($composer, modifier$iv1113);
                    constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1117 = (($changed$iv$iv1116 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str5);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function12 = constructor10;
                        $composer.createNode(function12);
                    } else {
                        function12 = constructor10;
                        $composer.useNode();
                    }
                    String str110 = str5;
                    $this$Layout_u24lambda_u240$iv$iv10 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv1116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv1116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv10.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                    $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), setCompositeKeyHash1116);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv1116, ComposeUiNode.INSTANCE.getSetModifier());
                    int i211113 = ($changed$iv$iv$iv1117 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i211114 = ((384 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2431_u24lambda_u24214 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -1167049313, "C221@12439L126:OmegaEngineUi.kt#ekthvz");
                    TextStyle caption17 = OmegaType.INSTANCE.getCaption();
                    TextKt.m3225Text4IGK_g("未读结果", RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24214, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption17.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption17.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption17.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption17.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption17.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption17.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption17.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption17.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption17.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption17.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption17.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption17.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption17.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption17.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption17.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption17.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption17.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption17.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption17.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption17.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption17.platformStyle : null, (16777183 & 1048576) != 0 ? caption17.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption17.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption17.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption17.paragraphStyle.getTextMotion() : null), $composer, 6, 0, 65528);
                    $composer.startReplaceGroup(100905137);
                    ComposerKt.sourceInformation($composer, "222@12741L29,222@12614L157");
                    if (OmegaEngineUiKt.OmegaEngineSheet$lambda$8(state5).isEmpty()) {
                        TextStyle caption18 = OmegaType.INSTANCE.getCaption();
                        TextStyle textStyleM7406copyp1EtxEg8 = caption18.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption18.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption18.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption18.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption18.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption18.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption18.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption18.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption18.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption18.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption18.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption18.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption18.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption18.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption18.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption18.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption18.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption18.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption18.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption18.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption18.platformStyle : null, (16777183 & 1048576) != 0 ? caption18.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption18.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption18.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption18.paragraphStyle.getTextMotion() : null);
                        long jM9377getAccent0d7_KjU8 = omegaSkin2.m9377getAccent0d7_KjU();
                        Modifier.Companion companion8 = Modifier.INSTANCE;
                        $composer.startReplaceGroup(100909941);
                        str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                        ComposerKt.sourceInformation($composer, str6);
                        it$iv2 = $composer.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv116 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$23$lambda$22$lambda$21();
                                }
                            };
                            $composer.updateRememberedValue(value$iv116);
                            it$iv3 = value$iv116;
                        } else {
                            it$iv3 = it$iv2;
                        }
                        $composer.endReplaceGroup();
                        TextKt.m3225Text4IGK_g("全部已读", OmegaMotionKt.pressable$default(companion8, false, false, (Function0) it$iv3, 3, null), jM9377getAccent0d7_KjU8, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg8, $composer, 6, 0, 65528);
                    } else {
                        str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                    str7 = str110;
                    i2 = 844473419;
                    OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(641118011, true, new OmegaEngineUiKt$OmegaEngineSheet$2$1$7(fresh, state5, omegaSkin2, function8, function17, context, omegaHaptics2), $composer, 54), $composer, 54, 0);
                } else {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                    Alignment.Vertical verticalAlignment$iv1112 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv1114 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv1112 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv1117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1112, verticalAlignment$iv1112, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv1117 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv1117 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1117 = ComposedModifierKt.materializeModifier($composer, modifier$iv1114);
                    constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1118 = (($changed$iv$iv1117 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str5);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function12 = constructor10;
                        $composer.createNode(function12);
                    } else {
                        function12 = constructor10;
                        $composer.useNode();
                    }
                    String str111 = str5;
                    $this$Layout_u24lambda_u240$iv$iv10 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv1117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv1117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv10.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                    $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), setCompositeKeyHash1117);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv1117, ComposeUiNode.INSTANCE.getSetModifier());
                    int i211115 = ($changed$iv$iv$iv1118 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i211116 = ((384 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2431_u24lambda_u24215 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -1167049313, "C221@12439L126:OmegaEngineUi.kt#ekthvz");
                    TextStyle caption19 = OmegaType.INSTANCE.getCaption();
                    TextKt.m3225Text4IGK_g("未读结果", RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24215, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption19.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption19.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption19.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption19.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption19.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption19.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption19.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption19.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption19.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption19.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption19.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption19.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption19.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption19.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption19.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption19.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption19.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption19.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption19.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption19.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption19.platformStyle : null, (16777183 & 1048576) != 0 ? caption19.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption19.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption19.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption19.paragraphStyle.getTextMotion() : null), $composer, 6, 0, 65528);
                    $composer.startReplaceGroup(100905137);
                    ComposerKt.sourceInformation($composer, "222@12741L29,222@12614L157");
                    if (OmegaEngineUiKt.OmegaEngineSheet$lambda$8(state5).isEmpty()) {
                        TextStyle caption110 = OmegaType.INSTANCE.getCaption();
                        TextStyle textStyleM7406copyp1EtxEg9 = caption110.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption110.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption110.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption110.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption110.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption110.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption110.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption110.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption110.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption110.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption110.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption110.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption110.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption110.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption110.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption110.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption110.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption110.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption110.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption110.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption110.platformStyle : null, (16777183 & 1048576) != 0 ? caption110.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption110.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption110.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption110.paragraphStyle.getTextMotion() : null);
                        long jM9377getAccent0d7_KjU9 = omegaSkin2.m9377getAccent0d7_KjU();
                        Modifier.Companion companion9 = Modifier.INSTANCE;
                        $composer.startReplaceGroup(100909941);
                        str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                        ComposerKt.sourceInformation($composer, str6);
                        it$iv2 = $composer.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv117 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$23$lambda$22$lambda$21();
                                }
                            };
                            $composer.updateRememberedValue(value$iv117);
                            it$iv3 = value$iv117;
                        } else {
                            it$iv3 = it$iv2;
                        }
                        $composer.endReplaceGroup();
                        TextKt.m3225Text4IGK_g("全部已读", OmegaMotionKt.pressable$default(companion9, false, false, (Function0) it$iv3, 3, null), jM9377getAccent0d7_KjU9, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg9, $composer, 6, 0, 65528);
                    } else {
                        str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                    str7 = str111;
                    i2 = 844473419;
                    OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(641118011, true, new OmegaEngineUiKt$OmegaEngineSheet$2$1$7(fresh, state5, omegaSkin2, function8, function17, context, omegaHaptics2), $composer, 54), $composer, 54, 0);
                }
                $composer.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                Arrangement.Horizontal horizontalArrangement$iv1113 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart($composer, i2, r15);
                Modifier modifier$iv1115 = Modifier.INSTANCE;
                Alignment.Vertical verticalAlignment$iv1113 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv1118 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1113, verticalAlignment$iv1113, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv1118 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv1118 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1118 = ComposedModifierKt.materializeModifier($composer, modifier$iv1115);
                constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv1119 = (($changed$iv$iv1118 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function13 = constructor11;
                    $composer.createNode(function13);
                } else {
                    function13 = constructor11;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv11 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv1118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv1118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv11.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv11.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv11));
                $this$Layout_u24lambda_u240$iv$iv11.apply(Integer.valueOf(compositeKeyHash$iv$iv11), setCompositeKeyHash1118);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv1118, ComposeUiNode.INSTANCE.getSetModifier());
                int i211117 = ($changed$iv$iv$iv1119 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, r14);
                int i211118 = ((48 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2431_u24lambda_u24216 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1165187546, "C247@14428L186,247@14309L305,251@14700L158,251@14631L227:OmegaEngineUi.kt#ekthvz");
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPaused()) {
                    str8 = "继续";
                } else {
                    str8 = "暂停";
                }
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPaused()) {
                    pause = OmegaIcons.INSTANCE.getZap();
                } else {
                    pause = OmegaIcons.INSTANCE.getPause();
                }
                Modifier modifierWeight$default17 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24216, Modifier.INSTANCE, 1.0f, false, 2, null);
                $composer.startReplaceGroup(100964082);
                ComposerKt.sourceInformation($composer, str6);
                invalid$iv2 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context) | $composer.changed(state);
                it$iv4 = $composer.rememberedValue();
                if (!invalid$iv2) {
                    omegaSkin = omegaSkin2;
                    if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    }
                    $composer.endReplaceGroup();
                    OmegaEngineUiKt.BigAction(str8, pause, modifierWeight$default17, false, (Function0) it$iv4, $composer, 0, 8);
                    OmegaGlyphDef stop9 = OmegaIcons.INSTANCE.getStop();
                    Modifier modifierWeight$default18 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24216, Modifier.INSTANCE, 1.0f, false, 2, null);
                    $composer.startReplaceGroup(100972758);
                    ComposerKt.sourceInformation($composer, str6);
                    invalid$iv3 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context);
                    it$iv5 = $composer.rememberedValue();
                    if (!invalid$iv3) {
                    }
                    Object value$iv118 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$27$lambda$26(omegaHaptics2, context);
                        }
                    };
                    $composer.updateRememberedValue(value$iv118);
                    it$iv5 = value$iv118;
                    $composer.endReplaceGroup();
                    OmegaEngineUiKt.BigAction("停止", stop9, modifierWeight$default18, true, (Function0) it$iv5, $composer, 3126, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                    Modifier modifier$iv1116 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal horizontalArrangement$iv1114 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical verticalAlignment$iv1114 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv1119 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1114, verticalAlignment$iv1114, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    int $changed$iv$iv1119 = (438 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv1119 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1119 = ComposedModifierKt.materializeModifier($composer, modifier$iv1116);
                    constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11110 = (($changed$iv$iv1119 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        $composer.createNode(constructor12);
                    } else {
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv12 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv1119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv1119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv12.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                    $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv12), setCompositeKeyHash1119);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv1119, ComposeUiNode.INSTANCE.getSetModifier());
                    $changed$iv = ($changed$iv$iv$iv11110 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance13 = RowScopeInstance.INSTANCE;
                    int i211119 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1164442306, "C:OmegaEngineUi.kt#ekthvz");
                    $composer.startReplaceGroup(100985514);
                    ComposerKt.sourceInformation($composer, "*259@15130L75,260@15226L28,261@15275L57,262@15353L29");
                    $this$forEach$iv2 = OmegaEngine.Status.getEntries();
                    $i$f$forEach2 = 0;
                    while (r34.hasNext()) {
                        OmegaEngine.Status st10 = (OmegaEngine.Status) element$iv5;
                        BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(9)), RoundedCornerShapeKt.getCircleShape()), OmegaEngineUiKt.engineTint(st10).getFirst().m5213unboximpl(), null, 2, null), $composer, 0);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer, 6);
                        TextKt.m3225Text4IGK_g(st10.getLabel(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                        $i$f$forEach2 = $i$f$forEach2;
                        $this$forEach$iv2 = $this$forEach$iv2;
                        $changed$iv = $changed$iv;
                    }
                    $composer.endReplaceGroup();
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
                    }
                }
                omegaSkin = omegaSkin2;
                Object value$iv119 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$25$lambda$24(omegaHaptics2, context, state);
                    }
                };
                $composer.updateRememberedValue(value$iv119);
                it$iv4 = value$iv119;
                $composer.endReplaceGroup();
                OmegaEngineUiKt.BigAction(str8, pause, modifierWeight$default17, false, (Function0) it$iv4, $composer, 0, 8);
                OmegaGlyphDef stop10 = OmegaIcons.INSTANCE.getStop();
                Modifier modifierWeight$default19 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24216, Modifier.INSTANCE, 1.0f, false, 2, null);
                $composer.startReplaceGroup(100972758);
                ComposerKt.sourceInformation($composer, str6);
                invalid$iv3 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context);
                it$iv5 = $composer.rememberedValue();
                if (!invalid$iv3) {
                }
                Object value$iv1110 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$27$lambda$26(omegaHaptics2, context);
                    }
                };
                $composer.updateRememberedValue(value$iv1110);
                it$iv5 = value$iv1110;
                $composer.endReplaceGroup();
                OmegaEngineUiKt.BigAction("停止", stop10, modifierWeight$default19, true, (Function0) it$iv5, $composer, 3126, 0);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                Modifier modifier$iv1117 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalArrangement$iv1115 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical verticalAlignment$iv1115 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv11110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1115, verticalAlignment$iv1115, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv11110 = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv11110 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11110 = ComposedModifierKt.materializeModifier($composer, modifier$iv1117);
                constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11111 = (($changed$iv$iv11110 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(constructor12);
                } else {
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv12 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv11110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv11110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv12.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv12), setCompositeKeyHash11110);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv11110, ComposeUiNode.INSTANCE.getSetModifier());
                $changed$iv = ($changed$iv$iv$iv11111 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance14 = RowScopeInstance.INSTANCE;
                int i2111110 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1164442306, "C:OmegaEngineUi.kt#ekthvz");
                $composer.startReplaceGroup(100985514);
                ComposerKt.sourceInformation($composer, "*259@15130L75,260@15226L28,261@15275L57,262@15353L29");
                $this$forEach$iv2 = OmegaEngine.Status.getEntries();
                $i$f$forEach2 = 0;
                while (r34.hasNext()) {
                    OmegaEngine.Status st11 = (OmegaEngine.Status) element$iv5;
                    BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(9)), RoundedCornerShapeKt.getCircleShape()), OmegaEngineUiKt.engineTint(st11).getFirst().m5213unboximpl(), null, 2, null), $composer, 0);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer, 6);
                    TextKt.m3225Text4IGK_g(st11.getLabel(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                    $i$f$forEach2 = $i$f$forEach2;
                    $this$forEach$iv2 = $this$forEach$iv2;
                    $changed$iv = $changed$iv;
                }
                $composer.endReplaceGroup();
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
                }
            }
            $composer.startReplaceGroup(100874933);
            ComposerKt.sourceInformation($composer, "*207@11664L30,208@11715L377");
            if (d == null) {
                str5 = str4;
            } else {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                Alignment.Vertical verticalAlignment$iv1116 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv1118 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv1116 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11111 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1116, verticalAlignment$iv1116, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv11111 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv11111 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11111 = ComposedModifierKt.materializeModifier($composer, modifier$iv1118);
                constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11112 = (($changed$iv$iv11111 << 6) & 896) | 6;
                str5 = str4;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str5);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function11 = constructor9;
                    $composer.createNode(function11);
                } else {
                    function11 = constructor9;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv9 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv11111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv11111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv9.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), setCompositeKeyHash11111);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv11111, ComposeUiNode.INSTANCE.getSetModifier());
                int i2111111 = ($changed$iv$iv$iv11112 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i2111112 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2418_u24lambda_u24112 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 476793336, "C209@11793L41,210@11859L29,211@11913L78,212@12016L54:OmegaEngineUi.kt#ekthvz");
                OmegaEngineUiKt.StepMark(OmegaActivityFeed.State.RUNNING, $composer, 6);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                TextKt.m3225Text4IGK_g(d, RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2419_u24lambda_u2418_u24lambda_u24112, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer, 0, 0, 65528);
                TextKt.m3225Text4IGK_g("进行中", (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                Unit unit11 = Unit.INSTANCE;
                Unit unit12 = Unit.INSTANCE;
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $this$filter$iv = OmegaEngineUiKt.OmegaEngineSheet$lambda$7(state4);
            destination$iv$iv = new ArrayList();
            while (r8.hasNext()) {
                it3 = (com.omegabot.core.Suggestion) element$iv$iv;
                Iterable $this$filter$iv7 = $this$filter$iv;
                if (Intrinsics.areEqual(it3.getStatus(), "new")) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$filter$iv = $this$filter$iv7;
            }
            fresh = (List) destination$iv$iv;
            $composer.startReplaceGroup(1904138497);
            ComposerKt.sourceInformation($composer, "219@12318L30,220@12365L424,224@12806L29,225@12887L1277,225@12852L1312");
            if (OmegaEngineUiKt.OmegaEngineSheet$lambda$8(state5).isEmpty()) {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                Alignment.Vertical verticalAlignment$iv1117 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv1119 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv1117 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1117, verticalAlignment$iv1117, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv11112 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv11112 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11112 = ComposedModifierKt.materializeModifier($composer, modifier$iv1119);
                constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11113 = (($changed$iv$iv11112 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str5);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function12 = constructor10;
                    $composer.createNode(function12);
                } else {
                    function12 = constructor10;
                    $composer.useNode();
                }
                String str112 = str5;
                $this$Layout_u24lambda_u240$iv$iv10 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv11112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv11112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv10.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), setCompositeKeyHash11112);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv11112, ComposeUiNode.INSTANCE.getSetModifier());
                int i2111113 = ($changed$iv$iv$iv11113 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i2111114 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2431_u24lambda_u24217 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1167049313, "C221@12439L126:OmegaEngineUi.kt#ekthvz");
                TextStyle caption111 = OmegaType.INSTANCE.getCaption();
                TextKt.m3225Text4IGK_g("未读结果", RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24217, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption111.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption111.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption111.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption111.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption111.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption111.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption111.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption111.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption111.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption111.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption111.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption111.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption111.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption111.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption111.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption111.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption111.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption111.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption111.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption111.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption111.platformStyle : null, (16777183 & 1048576) != 0 ? caption111.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption111.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption111.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption111.paragraphStyle.getTextMotion() : null), $composer, 6, 0, 65528);
                $composer.startReplaceGroup(100905137);
                ComposerKt.sourceInformation($composer, "222@12741L29,222@12614L157");
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$8(state5).isEmpty()) {
                    TextStyle caption112 = OmegaType.INSTANCE.getCaption();
                    TextStyle textStyleM7406copyp1EtxEg10 = caption112.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption112.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption112.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption112.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption112.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption112.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption112.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption112.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption112.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption112.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption112.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption112.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption112.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption112.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption112.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption112.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption112.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption112.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption112.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption112.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption112.platformStyle : null, (16777183 & 1048576) != 0 ? caption112.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption112.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption112.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption112.paragraphStyle.getTextMotion() : null);
                    long jM9377getAccent0d7_KjU10 = omegaSkin2.m9377getAccent0d7_KjU();
                    Modifier.Companion companion10 = Modifier.INSTANCE;
                    $composer.startReplaceGroup(100909941);
                    str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                    ComposerKt.sourceInformation($composer, str6);
                    it$iv2 = $composer.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv1111 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$23$lambda$22$lambda$21();
                            }
                        };
                        $composer.updateRememberedValue(value$iv1111);
                        it$iv3 = value$iv1111;
                    } else {
                        it$iv3 = it$iv2;
                    }
                    $composer.endReplaceGroup();
                    TextKt.m3225Text4IGK_g("全部已读", OmegaMotionKt.pressable$default(companion10, false, false, (Function0) it$iv3, 3, null), jM9377getAccent0d7_KjU10, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg10, $composer, 6, 0, 65528);
                } else {
                    str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                str7 = str112;
                i2 = 844473419;
                OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(641118011, true, new OmegaEngineUiKt$OmegaEngineSheet$2$1$7(fresh, state5, omegaSkin2, function8, function17, context, omegaHaptics2), $composer, 54), $composer, 54, 0);
            } else {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                Alignment.Vertical verticalAlignment$iv1118 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv11110 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv1118 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11113 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1118, verticalAlignment$iv1118, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv11113 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv11113 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11113 = ComposedModifierKt.materializeModifier($composer, modifier$iv11110);
                constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11114 = (($changed$iv$iv11113 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str5);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function12 = constructor10;
                    $composer.createNode(function12);
                } else {
                    function12 = constructor10;
                    $composer.useNode();
                }
                String str113 = str5;
                $this$Layout_u24lambda_u240$iv$iv10 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv11113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv11113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv10.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), setCompositeKeyHash11113);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv11113, ComposeUiNode.INSTANCE.getSetModifier());
                int i2111115 = ($changed$iv$iv$iv11114 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i2111116 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2431_u24lambda_u24218 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1167049313, "C221@12439L126:OmegaEngineUi.kt#ekthvz");
                TextStyle caption113 = OmegaType.INSTANCE.getCaption();
                TextKt.m3225Text4IGK_g("未读结果", RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24218, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption113.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption113.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption113.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption113.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption113.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption113.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption113.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption113.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption113.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption113.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption113.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption113.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption113.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption113.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption113.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption113.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption113.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption113.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption113.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption113.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption113.platformStyle : null, (16777183 & 1048576) != 0 ? caption113.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption113.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption113.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption113.paragraphStyle.getTextMotion() : null), $composer, 6, 0, 65528);
                $composer.startReplaceGroup(100905137);
                ComposerKt.sourceInformation($composer, "222@12741L29,222@12614L157");
                if (OmegaEngineUiKt.OmegaEngineSheet$lambda$8(state5).isEmpty()) {
                    TextStyle caption114 = OmegaType.INSTANCE.getCaption();
                    TextStyle textStyleM7406copyp1EtxEg11 = caption114.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption114.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption114.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption114.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption114.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption114.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption114.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption114.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption114.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption114.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption114.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption114.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption114.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption114.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption114.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption114.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption114.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption114.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption114.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption114.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption114.platformStyle : null, (16777183 & 1048576) != 0 ? caption114.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption114.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption114.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption114.paragraphStyle.getTextMotion() : null);
                    long jM9377getAccent0d7_KjU11 = omegaSkin2.m9377getAccent0d7_KjU();
                    Modifier.Companion companion11 = Modifier.INSTANCE;
                    $composer.startReplaceGroup(100909941);
                    str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                    ComposerKt.sourceInformation($composer, str6);
                    it$iv2 = $composer.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv1112 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$23$lambda$22$lambda$21();
                            }
                        };
                        $composer.updateRememberedValue(value$iv1112);
                        it$iv3 = value$iv1112;
                    } else {
                        it$iv3 = it$iv2;
                    }
                    $composer.endReplaceGroup();
                    TextKt.m3225Text4IGK_g("全部已读", OmegaMotionKt.pressable$default(companion11, false, false, (Function0) it$iv3, 3, null), jM9377getAccent0d7_KjU11, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg11, $composer, 6, 0, 65528);
                } else {
                    str6 = "CC(remember):OmegaEngineUi.kt#9igjgp";
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                str7 = str113;
                i2 = 844473419;
                OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(641118011, true, new OmegaEngineUiKt$OmegaEngineSheet$2$1$7(fresh, state5, omegaSkin2, function8, function17, context, omegaHaptics2), $composer, 54), $composer, 54, 0);
            }
            $composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
            Arrangement.Horizontal horizontalArrangement$iv1119 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer, i2, r15);
            Modifier modifier$iv11111 = Modifier.INSTANCE;
            Alignment.Vertical verticalAlignment$iv1119 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv11114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1119, verticalAlignment$iv1119, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv11114 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv11114 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11114 = ComposedModifierKt.materializeModifier($composer, modifier$iv11111);
            constructor11 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv11115 = (($changed$iv$iv11114 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function13 = constructor11;
                $composer.createNode(function13);
            } else {
                function13 = constructor11;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv11 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv11.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv11.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv11));
            $this$Layout_u24lambda_u240$iv$iv11.apply(Integer.valueOf(compositeKeyHash$iv$iv11), setCompositeKeyHash11114);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11114, ComposeUiNode.INSTANCE.getSetModifier());
            int i2111117 = ($changed$iv$iv$iv11115 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, r14);
            int i2111118 = ((48 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2431_u24lambda_u24219 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1165187546, "C247@14428L186,247@14309L305,251@14700L158,251@14631L227:OmegaEngineUi.kt#ekthvz");
            if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPaused()) {
                str8 = "继续";
            } else {
                str8 = "暂停";
            }
            if (OmegaEngineUiKt.OmegaEngineSheet$lambda$4(state).getPaused()) {
                pause = OmegaIcons.INSTANCE.getZap();
            } else {
                pause = OmegaIcons.INSTANCE.getPause();
            }
            Modifier modifierWeight$default110 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24219, Modifier.INSTANCE, 1.0f, false, 2, null);
            $composer.startReplaceGroup(100964082);
            ComposerKt.sourceInformation($composer, str6);
            invalid$iv2 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context) | $composer.changed(state);
            it$iv4 = $composer.rememberedValue();
            if (!invalid$iv2) {
                omegaSkin = omegaSkin2;
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                }
                $composer.endReplaceGroup();
                OmegaEngineUiKt.BigAction(str8, pause, modifierWeight$default110, false, (Function0) it$iv4, $composer, 0, 8);
                OmegaGlyphDef stop11 = OmegaIcons.INSTANCE.getStop();
                Modifier modifierWeight$default111 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24219, Modifier.INSTANCE, 1.0f, false, 2, null);
                $composer.startReplaceGroup(100972758);
                ComposerKt.sourceInformation($composer, str6);
                invalid$iv3 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context);
                it$iv5 = $composer.rememberedValue();
                if (!invalid$iv3) {
                }
                Object value$iv1113 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$27$lambda$26(omegaHaptics2, context);
                    }
                };
                $composer.updateRememberedValue(value$iv1113);
                it$iv5 = value$iv1113;
                $composer.endReplaceGroup();
                OmegaEngineUiKt.BigAction("停止", stop11, modifierWeight$default111, true, (Function0) it$iv5, $composer, 3126, 0);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                Modifier modifier$iv11112 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalArrangement$iv11110 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical verticalAlignment$iv11110 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv11115 = RowKt.rowMeasurePolicy(horizontalArrangement$iv11110, verticalAlignment$iv11110, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv11115 = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv11115 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11115 = ComposedModifierKt.materializeModifier($composer, modifier$iv11112);
                constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11116 = (($changed$iv$iv11115 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(constructor12);
                } else {
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv12 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv11115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv11115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv12.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv12), setCompositeKeyHash11115);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv11115, ComposeUiNode.INSTANCE.getSetModifier());
                $changed$iv = ($changed$iv$iv$iv11116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance15 = RowScopeInstance.INSTANCE;
                int i2111119 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1164442306, "C:OmegaEngineUi.kt#ekthvz");
                $composer.startReplaceGroup(100985514);
                ComposerKt.sourceInformation($composer, "*259@15130L75,260@15226L28,261@15275L57,262@15353L29");
                $this$forEach$iv2 = OmegaEngine.Status.getEntries();
                $i$f$forEach2 = 0;
                while (r34.hasNext()) {
                    OmegaEngine.Status st12 = (OmegaEngine.Status) element$iv5;
                    BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(9)), RoundedCornerShapeKt.getCircleShape()), OmegaEngineUiKt.engineTint(st12).getFirst().m5213unboximpl(), null, 2, null), $composer, 0);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer, 6);
                    TextKt.m3225Text4IGK_g(st12.getLabel(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                    $i$f$forEach2 = $i$f$forEach2;
                    $this$forEach$iv2 = $this$forEach$iv2;
                    $changed$iv = $changed$iv;
                }
                $composer.endReplaceGroup();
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
                }
            }
            omegaSkin = omegaSkin2;
            Object value$iv1114 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$25$lambda$24(omegaHaptics2, context, state);
                }
            };
            $composer.updateRememberedValue(value$iv1114);
            it$iv4 = value$iv1114;
            $composer.endReplaceGroup();
            OmegaEngineUiKt.BigAction(str8, pause, modifierWeight$default110, false, (Function0) it$iv4, $composer, 0, 8);
            OmegaGlyphDef stop12 = OmegaIcons.INSTANCE.getStop();
            Modifier modifierWeight$default112 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u24219, Modifier.INSTANCE, 1.0f, false, 2, null);
            $composer.startReplaceGroup(100972758);
            ComposerKt.sourceInformation($composer, str6);
            invalid$iv3 = $composer.changedInstance(omegaHaptics2) | $composer.changedInstance(context);
            it$iv5 = $composer.rememberedValue();
            if (!invalid$iv3) {
            }
            Object value$iv1115 = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$OmegaEngineSheet$2$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OmegaEngineUiKt.AnonymousClass2.invoke$lambda$31$lambda$28$lambda$27$lambda$26(omegaHaptics2, context);
                }
            };
            $composer.updateRememberedValue(value$iv1115);
            it$iv5 = value$iv1115;
            $composer.endReplaceGroup();
            OmegaEngineUiKt.BigAction("停止", stop12, modifierWeight$default112, true, (Function0) it$iv5, $composer, 3126, 0);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
            Modifier modifier$iv11113 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalArrangement$iv11111 = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical verticalAlignment$iv11111 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv11116 = RowKt.rowMeasurePolicy(horizontalArrangement$iv11111, verticalAlignment$iv11111, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv11116 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv11116 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11116 = ComposedModifierKt.materializeModifier($composer, modifier$iv11113);
            constructor12 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv11117 = (($changed$iv$iv11116 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor12);
            } else {
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv12 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv11116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv11116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv12.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
            $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv12), setCompositeKeyHash11116);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv11116, ComposeUiNode.INSTANCE.getSetModifier());
            $changed$iv = ($changed$iv$iv$iv11117 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance16 = RowScopeInstance.INSTANCE;
            int i21111110 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1164442306, "C:OmegaEngineUi.kt#ekthvz");
            $composer.startReplaceGroup(100985514);
            ComposerKt.sourceInformation($composer, "*259@15130L75,260@15226L28,261@15275L57,262@15353L29");
            $this$forEach$iv2 = OmegaEngine.Status.getEntries();
            $i$f$forEach2 = 0;
            while (r34.hasNext()) {
                OmegaEngine.Status st13 = (OmegaEngine.Status) element$iv5;
                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(9)), RoundedCornerShapeKt.getCircleShape()), OmegaEngineUiKt.engineTint(st13).getFirst().m5213unboximpl(), null, 2, null), $composer, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer, 6);
                TextKt.m3225Text4IGK_g(st13.getLabel(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                $i$f$forEach2 = $i$f$forEach2;
                $this$forEach$iv2 = $this$forEach$iv2;
                $changed$iv = $changed$iv;
            }
            $composer.endReplaceGroup();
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
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$6$lambda$5(Function0 $onDismiss, Function0 $onConfigureModel) {
            $onDismiss.invoke();
            $onConfigureModel.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$8$lambda$7(OmegaHaptics $haptics, Context $ctx, int it) {
            $haptics.confirm();
            OmegaControl.INSTANCE.setAutonomy($ctx, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$23$lambda$22$lambda$21() {
            OmegaEngine.INSTANCE.markAllRead();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$28$lambda$25$lambda$24(OmegaHaptics $haptics, Context $ctx, State $snap$delegate) {
            $haptics.confirm();
            OmegaEngine.INSTANCE.togglePause($ctx);
            OmegaToast.INSTANCE.show(OmegaEngineUiKt.OmegaEngineSheet$lambda$4($snap$delegate).getPaused() ? "已继续" : "已暂停主动引擎", OmegaToastData.Tone.OK);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$28$lambda$27$lambda$26(OmegaHaptics $haptics, Context $ctx) {
            $haptics.m9197long();
            OmegaEngine.INSTANCE.stopAll($ctx);
            OmegaToast.INSTANCE.show("已停止所有正在执行的任务", OmegaToastData.Tone.WARN);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StepMark(final OmegaActivityFeed.State st, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(830513118);
        ComposerKt.sourceInformation($composer2, "C(StepMark)271@15525L7:OmegaEngineUi.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(st) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(830513118, $dirty2, -1, "com.omegabot.ui.StepMark (OmegaEngineUi.kt:270)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            switch (WhenMappings.$EnumSwitchMapping$1[st.ordinal()]) {
                case 1:
                    $composer2.startReplaceGroup(-333900179);
                    ComposerKt.sourceInformation($composer2, "273@15592L85");
                    ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(22)), s.m9377getAccent0d7_KjU(), Dp.m7946constructorimpl(2), 0L, 0, $composer2, 390, 24);
                    $composer2.endReplaceGroup();
                    break;
                case 2:
                    $composer2.startReplaceGroup(-333896114);
                    ComposerKt.sourceInformation($composer2, "274@15716L182");
                    Modifier modifierClip = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(22)), RoundedCornerShapeKt.getCircleShape());
                    long jM9387getOk0d7_KjU = s.m9387getOk0d7_KjU();
                    Modifier modifier$iv = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM9387getOk0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9387getOk0d7_KjU) : 0.2f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9387getOk0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9387getOk0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9387getOk0d7_KjU) : 0.0f), null, 2, null);
                    Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv = (48 << 3) & 112;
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
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i2 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1356121039, "C274@15835L61:OmegaEngineUi.kt#ekthvz");
                    OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getCheck(), null, null, Dp.m7946constructorimpl(14), s.m9387getOk0d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceGroup();
                    break;
                case 3:
                    $composer2.startReplaceGroup(-333888916);
                    ComposerKt.sourceInformation($composer2, "275@15941L180");
                    Modifier modifierClip2 = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(22)), RoundedCornerShapeKt.getCircleShape());
                    long jM9379getBad0d7_KjU = s.m9379getBad0d7_KjU();
                    Modifier modifier$iv2 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip2, Color.m5201copywmQWz5c(jM9379getBad0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9379getBad0d7_KjU) : 0.2f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9379getBad0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9379getBad0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9379getBad0d7_KjU) : 0.0f), null, 2, null);
                    Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                    int $changed$iv$iv2 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    int i4 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1356345138, "C275@16061L58:OmegaEngineUi.kt#ekthvz");
                    OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getX(), null, null, Dp.m7946constructorimpl(14), s.m9379getBad0d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceGroup();
                    break;
                case 4:
                    $composer2.startReplaceGroup(-333881787);
                    ComposerKt.sourceInformation($composer2, "276@16167L77");
                    BoxKt.Box(BorderKt.m272borderxT4_qwU(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(22)), RoundedCornerShapeKt.getCircleShape()), Dp.m7946constructorimpl(1), s.m9385getInk20d7_KjU(), RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                    $composer2.endReplaceGroup();
                    break;
                default:
                    $composer2.startReplaceGroup(-333901311);
                    $composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaEngineUiKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaEngineUiKt.StepMark$lambda$17(st, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:106:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:107:0x0417  */
    /* JADX WARN: Code duplicated, block: B:110:0x0463  */
    /* JADX WARN: Code duplicated, block: B:111:0x0468  */
    /* JADX WARN: Code duplicated, block: B:114:0x04dc  */
    /* JADX INFO: renamed from: StatTile-x3qM97A, reason: not valid java name */
    public static final void m9187StatTilex3qM97A(final String label, final String value, final Modifier modifier, Color dot, Color valueColor, Composer $composer, final int $changed, final int i) {
        Color color;
        Color color2;
        Color dot2;
        Function0<ComposeUiNode> function0;
        Arrangement.Horizontal horizontalArrangement$iv;
        long jM9384getInk0d7_KjU;
        Color valueColor2;
        Composer $composer2 = $composer.startRestartGroup(1912515665);
        ComposerKt.sourceInformation($composer2, "C(StatTile)P(1,3,2,0:c#ui.graphics.Color,4:c#ui.graphics.Color)282@16413L7,284@16479L576:OmegaEngineUi.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(value) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(modifier) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            color = dot;
        } else if (($changed & 3072) == 0) {
            color = dot;
            $dirty |= $composer2.changed(color) ? 2048 : 1024;
        } else {
            color = dot;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            color2 = valueColor;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            color2 = valueColor;
            $dirty |= $composer2.changed(color2) ? 16384 : 8192;
        } else {
            color2 = valueColor;
        }
        if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            dot2 = color;
            valueColor2 = color2;
        } else {
            dot2 = i2 != 0 ? null : color;
            Color valueColor3 = i3 != 0 ? null : color2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1912515665, $dirty, -1, "com.omegabot.ui.StatTile (OmegaEngineUi.kt:281)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            RoundedCornerShape shape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM());
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(modifier, shape), s.getDark() ? s.m9390getSurface20d7_KjU() : ColorKt.Color(4294243574L), null, 2, null), Dp.m7946constructorimpl((float) 0.6d), s.m9381getEdge0d7_KjU(), shape), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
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
                $composer2.createNode(constructor);
            } else {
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
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i5 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1406542806, "C285@16652L54,286@16715L29,287@16753L296:OmegaEngineUi.kt#ekthvz");
            TextKt.m3225Text4IGK_g(label, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, $dirty & 14, 0, 65530);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(2)), $composer2, 6);
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor2;
                $composer2.createNode(function0);
            } else {
                function0 = constructor2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                horizontalArrangement$iv = horizontalArrangement$iv2;
            } else {
                horizontalArrangement$iv = horizontalArrangement$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i7 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 53064552, "C289@16941L98:OmegaEngineUi.kt#ekthvz");
                $composer2.startReplaceGroup(-691025012);
                ComposerKt.sourceInformation($composer2, "288@16838L58,288@16898L28");
                if (dot2 != null) {
                    BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), RoundedCornerShapeKt.getCircleShape()), dot2.m5213unboximpl(), null, 2, null), $composer2, 0);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                }
                $composer2.endReplaceGroup();
                TextStyle row = OmegaType.INSTANCE.getRow();
                TextStyle textStyleM7406copyp1EtxEg = row.m7406copyp1EtxEg((16777183 & 1) != 0 ? row.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? row.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? row.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row.platformStyle : null, (16777183 & 1048576) != 0 ? row.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row.paragraphStyle.getTextMotion() : null);
                if (valueColor3 != null) {
                    jM9384getInk0d7_KjU = valueColor3.m5213unboximpl();
                } else {
                    jM9384getInk0d7_KjU = s.m9384getInk0d7_KjU();
                }
                TextKt.m3225Text4IGK_g(value, (Modifier) null, jM9384getInk0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg, $composer2, ($dirty >> 3) & 14, 0, 65530);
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
                valueColor2 = valueColor3;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i9 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 53064552, "C289@16941L98:OmegaEngineUi.kt#ekthvz");
            $composer2.startReplaceGroup(-691025012);
            ComposerKt.sourceInformation($composer2, "288@16838L58,288@16898L28");
            if (dot2 != null) {
                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), RoundedCornerShapeKt.getCircleShape()), dot2.m5213unboximpl(), null, 2, null), $composer2, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
            }
            $composer2.endReplaceGroup();
            TextStyle row2 = OmegaType.INSTANCE.getRow();
            TextStyle textStyleM7406copyp1EtxEg2 = row2.m7406copyp1EtxEg((16777183 & 1) != 0 ? row2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? row2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? row2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row2.platformStyle : null, (16777183 & 1048576) != 0 ? row2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row2.paragraphStyle.getTextMotion() : null);
            if (valueColor3 != null) {
                jM9384getInk0d7_KjU = valueColor3.m5213unboximpl();
            } else {
                jM9384getInk0d7_KjU = s.m9384getInk0d7_KjU();
            }
            TextKt.m3225Text4IGK_g(value, (Modifier) null, jM9384getInk0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg2, $composer2, ($dirty >> 3) & 14, 0, 65530);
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
            valueColor2 = valueColor3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Color color3 = dot2;
            final Color color4 = valueColor2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaEngineUiKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaEngineUiKt.StatTile_x3qM97A$lambda$20(label, value, modifier, color3, color4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BigAction(final String text, final OmegaGlyphDef glyph, final Modifier modifier, boolean danger, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        boolean z;
        long jM9382getGlass0d7_KjU;
        long jM9381getEdge0d7_KjU;
        Function0<ComposeUiNode> function1;
        boolean danger2;
        Composer $composer2 = $composer.startRestartGroup(-16949758);
        ComposerKt.sourceInformation($composer2, "C(BigAction)P(4,1,2)296@17224L7,298@17290L539:OmegaEngineUi.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(glyph) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(modifier) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            z = danger;
        } else if (($changed & 3072) == 0) {
            z = danger;
            $dirty |= $composer2.changed(z) ? 2048 : 1024;
        } else {
            z = danger;
        }
        if ((i & 16) != 0) {
            $dirty |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) != 9362 || !$composer2.getSkipping()) {
            boolean danger3 = i2 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-16949758, $dirty2, -1, "com.omegabot.ui.BigAction (OmegaEngineUi.kt:295)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            RoundedCornerShape shape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM());
            Modifier modifierClip = ClipKt.clip(SizeKt.m873height3ABfNKs(modifier, Dp.m7946constructorimpl(52)), shape);
            if (danger3) {
                long jM9379getBad0d7_KjU = s.m9379getBad0d7_KjU();
                jM9382getGlass0d7_KjU = Color.m5201copywmQWz5c(jM9379getBad0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9379getBad0d7_KjU) : 0.14f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9379getBad0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9379getBad0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9379getBad0d7_KjU) : 0.0f);
            } else {
                jM9382getGlass0d7_KjU = s.m9382getGlass0d7_KjU();
            }
            Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, jM9382getGlass0d7_KjU, null, 2, null);
            float fM7946constructorimpl = Dp.m7946constructorimpl((float) 0.8d);
            if (danger3) {
                long jM9379getBad0d7_KjU2 = s.m9379getBad0d7_KjU();
                jM9381getEdge0d7_KjU = Color.m5201copywmQWz5c(jM9379getBad0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9379getBad0d7_KjU2) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9379getBad0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9379getBad0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9379getBad0d7_KjU2) : 0.0f);
            } else {
                jM9381getEdge0d7_KjU = s.m9381getEdge0d7_KjU();
            }
            Modifier modifier$iv = OmegaMotionKt.pressable$default(BorderKt.m272borderxT4_qwU(modifierM260backgroundbw27NRU$default, fM7946constructorimpl, jM9381getEdge0d7_KjU, shape), false, false, function0, 3, null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i4 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1226735538, "C303@17632L74,304@17715L28,305@17752L71:OmegaEngineUi.kt#ekthvz");
            OmegaIconsKt.m9205OmegaGlyphvibLBgY(glyph, null, null, Dp.m7946constructorimpl(18), danger3 ? s.m9379getBad0d7_KjU() : s.m9384getInk0d7_KjU(), false, 0L, null, false, $composer2, (($dirty2 >> 3) & 14) | 3120, 484);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
            TextKt.m3225Text4IGK_g(text, (Modifier) null, danger3 ? s.m9379getBad0d7_KjU() : s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer2, $dirty2 & 14, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            danger2 = danger3;
        } else {
            $composer2.skipToGroupEnd();
            danger2 = z;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = danger2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaEngineUiKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaEngineUiKt.BigAction$lambda$22(text, glyph, modifier, z2, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:55:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:56:0x02da  */
    /* JADX WARN: Code duplicated, block: B:67:0x0445  */
    /* JADX WARN: Code duplicated, block: B:70:0x0451  */
    /* JADX WARN: Code duplicated, block: B:71:0x0457  */
    /* JADX WARN: Code duplicated, block: B:82:0x0654  */
    public static final void OmegaModelBanner(final Function0<Unit> onConfigure, Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        MeasurePolicy measurePolicy$iv;
        CompositionLocalMap localMap$iv$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function0;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        Intrinsics.checkNotNullParameter(onConfigure, "onConfigure");
        Composer $composer2 = $composer.startRestartGroup(1740493469);
        ComposerKt.sourceInformation($composer2, "C(OmegaModelBanner)P(1)312@18001L7,314@18066L1085:OmegaEngineUi.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onConfigure) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1740493469, $dirty2, -1, "com.omegabot.ui.OmegaModelBanner (OmegaEngineUi.kt:311)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            RoundedCornerShape shape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9278getCardD9Ej5fM());
            Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), shape);
            long jM9391getWarn0d7_KjU = s.m9391getWarn0d7_KjU();
            Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM9391getWarn0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9391getWarn0d7_KjU) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9391getWarn0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9391getWarn0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9391getWarn0d7_KjU) : 0.0f), null, 2, null);
            float fM7946constructorimpl = Dp.m7946constructorimpl(1);
            long jM9391getWarn0d7_KjU2 = s.m9391getWarn0d7_KjU();
            Modifier modifier$iv = TestTagKt.testTag(PaddingKt.m836paddingVpY3zN4(BorderKt.m272borderxT4_qwU(modifierM260backgroundbw27NRU$default, fM7946constructorimpl, Color.m5201copywmQWz5c(jM9391getWarn0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9391getWarn0d7_KjU2) : 0.45f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9391getWarn0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9391getWarn0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9391getWarn0d7_KjU2) : 0.0f), shape), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(12)), "omega_model_banner");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor3);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((384 >> 6) & 112) | 6;
                RowScope $this$OmegaModelBanner_u24lambda_u2425 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 1565076644, "C319@18364L221,322@18594L29,323@18632L188,327@18829L28,328@18866L279:OmegaEngineUi.kt#ekthvz");
                Modifier modifierClip2 = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(40)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12)));
                long jM9391getWarn0d7_KjU3 = s.m9391getWarn0d7_KjU();
                Modifier modifier$iv2 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip2, Color.m5201copywmQWz5c(jM9391getWarn0d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9391getWarn0d7_KjU3) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9391getWarn0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9391getWarn0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9391getWarn0d7_KjU3) : 0.0f), null, 2, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                Modifier modifier4 = modifier3;
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1252011027, "C320@18512L63:OmegaEngineUi.kt#ekthvz");
                OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getAlert(), null, null, Dp.m7946constructorimpl(22), s.m9391getWarn0d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
                Modifier modifier$iv3 = RowScope.weight$default($this$OmegaModelBanner_u24lambda_u2425, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i8 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1252173994, "C324@18674L51,325@18738L72:OmegaEngineUi.kt#ekthvz");
                TextKt.m3225Text4IGK_g("模型不可用", (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer2, 6, 0, 65530);
                TextKt.m3225Text4IGK_g("添加一个服务商或 API Key 即可开始", (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
                TextStyle body = OmegaType.INSTANCE.getBody();
                TextKt.m3225Text4IGK_g("去配置", PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), s.m9391getWarn0d7_KjU(), null, 2, null), false, false, onConfigure, 3, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(9)), ColorKt.Color(4279898630L), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body.m7406copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null), $composer2, 390, 0, 65528);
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
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i10 = ((384 >> 6) & 112) | 6;
            RowScope $this$OmegaModelBanner_u24lambda_u2426 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1565076644, "C319@18364L221,322@18594L29,323@18632L188,327@18829L28,328@18866L279:OmegaEngineUi.kt#ekthvz");
            Modifier modifierClip3 = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(40)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12)));
            long jM9391getWarn0d7_KjU4 = s.m9391getWarn0d7_KjU();
            Modifier modifier$iv4 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip3, Color.m5201copywmQWz5c(jM9391getWarn0d7_KjU4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9391getWarn0d7_KjU4) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9391getWarn0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9391getWarn0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9391getWarn0d7_KjU4) : 0.0f), null, 2, null);
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            Modifier modifier5 = modifier3;
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv4 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i12 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1252011027, "C320@18512L63:OmegaEngineUi.kt#ekthvz");
            OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getAlert(), null, null, Dp.m7946constructorimpl(22), s.m9391getWarn0d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
            Modifier modifier$iv5 = RowScope.weight$default($this$OmegaModelBanner_u24lambda_u2426, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv5 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i13 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i14 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1252173994, "C324@18674L51,325@18738L72:OmegaEngineUi.kt#ekthvz");
            TextKt.m3225Text4IGK_g("模型不可用", (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer2, 6, 0, 65530);
            TextKt.m3225Text4IGK_g("添加一个服务商或 API Key 即可开始", (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, 6, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
            TextStyle body2 = OmegaType.INSTANCE.getBody();
            TextKt.m3225Text4IGK_g("去配置", PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), s.m9391getWarn0d7_KjU(), null, 2, null), false, false, onConfigure, 3, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(9)), ColorKt.Color(4279898630L), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body2.m7406copyp1EtxEg((16777183 & 1) != 0 ? body2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? body2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body2.platformStyle : null, (16777183 & 1048576) != 0 ? body2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body2.paragraphStyle.getTextMotion() : null), $composer2, 390, 0, 65528);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaEngineUiKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaEngineUiKt.OmegaModelBanner$lambda$26(onConfigure, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: OmegaSheetSystemBars-Iv8Zu3U, reason: not valid java name */
    public static final void m9186OmegaSheetSystemBarsIv8Zu3U(final long color, final boolean dark, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1305757828);
        ComposerKt.sourceInformation($composer2, "C(OmegaSheetSystemBars)P(0:c#ui.graphics.Color)343@19497L7,344@19545L629,344@19534L640:OmegaEngineUi.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(color) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(dark) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1305757828, $dirty, -1, "com.omegabot.ui.OmegaSheetSystemBars (OmegaEngineUi.kt:342)");
            }
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final View view = (View) objConsume;
            $composer2.startReplaceGroup(-242067423);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaEngineUi.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(view) | (($dirty & 14) == 4) | (($dirty & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaEngineUiKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaEngineUiKt.OmegaSheetSystemBars_Iv8Zu3U$lambda$29$lambda$28(view, color, dark);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.SideEffect((Function0) it$iv, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaEngineUiKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaEngineUiKt.OmegaSheetSystemBars_Iv8Zu3U$lambda$30(color, dark, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaSheetSystemBars_Iv8Zu3U$lambda$29$lambda$28(View view, long j, boolean z) {
        Window window;
        Object parent;
        Object obj = view;
        while (true) {
            Object parent2 = null;
            if (obj == null || (obj instanceof DialogWindowProvider)) {
                break;
            }
            View view2 = obj instanceof View ? (View) obj : null;
            if (view2 == null || (parent = view2.getParent()) == null) {
                ViewParent viewParent = obj instanceof ViewParent ? (ViewParent) obj : null;
                if (viewParent != null) {
                    parent2 = viewParent.getParent();
                }
            } else {
                parent2 = parent;
            }
            obj = parent2;
        }
        DialogWindowProvider dialogWindowProvider = obj instanceof DialogWindowProvider ? (DialogWindowProvider) obj : null;
        if (dialogWindowProvider == null || (window = dialogWindowProvider.getWindow()) == null) {
            return Unit.INSTANCE;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            if (Build.VERSION.SDK_INT >= 29) {
                window.setNavigationBarContrastEnforced(false);
            }
            window.setNavigationBarColor(ColorKt.m5257toArgb8_81llA(j));
            WindowCompat.getInsetsController(window, view).setAppearanceLightNavigationBars(z ? false : true);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
