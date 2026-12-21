package com.omegabot.ui;

import android.content.Context;
import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.outlined.ArrowBackKt;
import androidx.compose.material.icons.outlined.DeleteKt;
import androidx.compose.material.icons.outlined.KeyboardArrowDownKt;
import androidx.compose.material.icons.outlined.KeyboardArrowUpKt;
import androidx.compose.material.icons.outlined.RefreshKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.omegabot.core.Magpie;
import com.omegabot.core.OmegaControl;
import com.omegabot.core.OmegaPlanner;
import com.omegabot.core.OmegaShizuku;
import com.omegabot.core.OmegaTaste;
import com.omegabot.core.Plan;
import com.omegabot.core.PlanState;
import com.omegabot.core.PlanStep;
import com.omegabot.core.ProactiveEngine;
import com.omegabot.core.ProactiveLogEntry;
import com.omegabot.core.StepStatus;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaScreens.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000|\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aD\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0015\b\u0002\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\tH\u0007¢\u0006\u0002\u0010\n\u001aO\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u001e\b\u0002\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\t¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001aS\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0015\b\u0002\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\t2\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0002\u0010\u0014\u001a;\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\rH\u0003¢\u0006\u0002\u0010\u001a\u001a$\u0010\u001b\u001a\u00020\u0001*\u00020\u00132\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\tH\u0002¢\u0006\u0002\u0010\u001c\u001a)\u0010\u001d\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u001f\u001a\u001b\u0010 \u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010!\u001a(\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020$2\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\tH\u0003¢\u0006\u0002\u0010%\u001a9\u0010&\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010)\u001a\u001b\u0010*\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010!\u001a\u001b\u0010+\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010!\u001a1\u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\rH\u0003¢\u0006\u0002\u0010.\u001a\u001b\u0010/\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010!\u001aC\u00100\u001a\u00020\u00012\b\u00101\u001a\u0004\u0018\u00010\u00032\b\u00102\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\rH\u0007¢\u0006\u0002\u00104\u001a\u000e\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u000207¨\u00068²\u0006\n\u00109\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020;X\u008a\u008e\u0002²\u0006\u0010\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=X\u008a\u0084\u0002²\u0006\n\u0010?\u001a\u00020\u0003X\u008a\u0084\u0002²\u0006\n\u0010@\u001a\u00020;X\u008a\u0084\u0002²\u0006\n\u0010:\u001a\u00020;X\u008a\u008e\u0002²\u0006\u0010\u0010A\u001a\b\u0012\u0004\u0012\u00020B0=X\u008a\u008e\u0002²\u0006\n\u0010C\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\f\u0010D\u001a\u0004\u0018\u00010EX\u008a\u008e\u0002²\u0006\u0010\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00030=X\u008a\u008e\u0002²\u0006\n\u0010G\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\f\u0010H\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\n\u0010I\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u00109\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\f\u0010J\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\u0010\u0010K\u001a\b\u0012\u0004\u0012\u00020L0=X\u008a\u0084\u0002²\u0006\f\u0010M\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\n\u0010N\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\n\u0010O\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"OmegaTopBar", "", ChatSearchUnits.TITLE, "", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "trailing", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "OmegaBar", "actions", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "OmegaPage", "content", "Landroidx/compose/foundation/lazy/LazyListScope;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ToggleRow", "sub", "value", "", "onChange", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "card", "(Landroidx/compose/foundation/lazy/LazyListScope;Lkotlin/jvm/functions/Function2;)V", "OmegaAppearanceScreen", "onMore", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "OmegaProactiveScreen", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "key", "k", "", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "StepperRow", "onMinus", "onPlus", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "OmegaControlScreen", "OmegaMagpieScreen", "Field", "label", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "OmegaTasteScreen", "OmegaPlanScreen", "goal", "planId", "onOpenSession", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "planStateLabel", "st", "Lcom/omegabot/core/PlanState;", "app_githubDebug", "on", "tick", "", "log", "", "Lcom/omegabot/core/ProactiveLogEntry;", NotificationCompat.CATEGORY_STATUS, "autonomy", "grants", "Lcom/omegabot/core/OmegaShizuku$Grant;", ImagesContract.URL, "hello", "Lcom/omegabot/core/Magpie$Hello;", "models", "busy", "saved", "text", NotificationCompat.CATEGORY_MESSAGE, "plans", "Lcom/omegabot/core/Plan;", "id", "drafting", "goalText"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaScreensKt {

    /* JADX INFO: compiled from: OmegaScreens.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlanState.values().length];
            try {
                iArr[PlanState.DRAFT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[PlanState.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[PlanState.DONE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[PlanState.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[PlanState.CANCELLED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Field$lambda$67(String str, String str2, Function1 function1, int i, Composer composer, int i2) {
        Field(str, str2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAppearanceScreen$lambda$11(Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        OmegaAppearanceScreen(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaBar$lambda$2(String str, Function0 function0, Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        OmegaBar(str, function0, modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaControlScreen$lambda$40(Function0 function0, int i, Composer composer, int i2) {
        OmegaControlScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaMagpieScreen$lambda$65(Function0 function0, int i, Composer composer, int i2) {
        OmegaMagpieScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaPage$lambda$7(String str, Function0 function0, Function2 function2, Function1 function1, int i, int i2, Composer composer, int i3) {
        OmegaPage(str, function0, function2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaPlanScreen$lambda$102(String str, String str2, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        OmegaPlanScreen(str, str2, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaProactiveScreen$lambda$26(Function0 function0, int i, Composer composer, int i2) {
        OmegaProactiveScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaTasteScreen$lambda$80(Function0 function0, int i, Composer composer, int i2) {
        OmegaTasteScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaTopBar$lambda$0(String str, Function0 function0, Modifier modifier, Function2 function2, int i, int i2, Composer composer, int i3) {
        OmegaTopBar(str, function0, modifier, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepperRow$lambda$30(String str, String str2, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        StepperRow(str, str2, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToggleRow$lambda$10(String str, String str2, boolean z, Function1 function1, int i, Composer composer, int i2) {
        ToggleRow(str, str2, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit key$lambda$27(Object obj, Function2 function2, int i, Composer composer, int i2) {
        key(obj, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OmegaTopBar(final String title, final Function0<Unit> onBack, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function2<? super Composer, ? super Integer, Unit> function3;
        Modifier modifier3;
        final Function2<? super Composer, ? super Integer, Unit> function4;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-505031215);
        ComposerKt.sourceInformation($composer2, "C(OmegaTopBar)P(2,1)84@3848L36,84@3814L70:OmegaScreens.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 32 : 16;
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
            function3 = function2;
        } else if (($changed & 3072) == 0) {
            function3 = function2;
            $dirty |= $composer2.changedInstance(function3) ? 2048 : 1024;
        } else {
            function3 = function2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            function4 = i3 != 0 ? null : function3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-505031215, $dirty2, -1, "com.omegabot.ui.OmegaTopBar (OmegaScreens.kt:83)");
            }
            OmegaBar(title, onBack, modifier3, ComposableLambdaKt.rememberComposableLambda(-95619653, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt.OmegaTopBar.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope OmegaBar, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter(OmegaBar, "$this$OmegaBar");
                    ComposerKt.sourceInformation($composer3, "C84@3872L10:OmegaScreens.kt#ekthvz");
                    if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-95619653, $changed2, -1, "com.omegabot.ui.OmegaTopBar.<anonymous> (OmegaScreens.kt:84)");
                    }
                    if (function4 != null) {
                        function4.invoke($composer3, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, ($dirty2 & 14) | 3072 | ($dirty2 & 112) | ($dirty2 & 896), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            function4 = function3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            final Function2<? super Composer, ? super Integer, Unit> function5 = function4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaScreensKt.OmegaTopBar$lambda$0(title, onBack, modifier4, function5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void OmegaBar(final String title, final Function0<Unit> function0, Modifier modifier, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4;
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3M9075getLambda1$app_githubDebug;
        String str;
        float f;
        Modifier modifier3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Composer $composer3 = $composer.startRestartGroup(2127162209);
        ComposerKt.sourceInformation($composer3, "C(OmegaBar)P(3,2,1)99@4352L7,100@4364L710:OmegaScreens.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            function4 = function3;
        } else if (($changed & 3072) == 0) {
            function4 = function3;
            $dirty |= $composer3.changedInstance(function4) ? 2048 : 1024;
        } else {
            function4 = function3;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            function3M9075getLambda1$app_githubDebug = function4;
            $composer2 = $composer3;
        } else {
            Modifier modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            function3M9075getLambda1$app_githubDebug = i3 != 0 ? ComposableSingletons$OmegaScreensKt.INSTANCE.m9075getLambda1$app_githubDebug() : function4;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2127162209, $dirty2, -1, "com.omegabot.ui.OmegaBar (OmegaScreens.kt:98)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv = SizeKt.m873height3ABfNKs(PaddingKt.m836paddingVpY3zN4(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null)), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8)), Dp.m7946constructorimpl(48));
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i5 = ((0 >> 6) & 112) | 6;
            BoxScope $this$OmegaBar_u24lambda_u241 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1751430697, "C104@4665L235,106@4909L159:OmegaScreens.kt#ekthvz");
            $composer3.startReplaceGroup(1857612670);
            ComposerKt.sourceInformation($composer3, "102@4516L130");
            if (function0 != null) {
                str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                f = 0.0f;
                OmegaComponentsKt.m9137GlassCircleButtonhrj1xCI(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Outlined.INSTANCE), "返回", $this$OmegaBar_u24lambda_u241.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), 0.0f, null, function0, $composer3, (($dirty2 << 12) & 458752) | 48, 24);
            } else {
                str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                f = 0.0f;
            }
            r8.endReplaceGroup();
            TextStyle row = OmegaType.INSTANCE.getRow();
            TextStyle textStyleM7406copyp1EtxEg = row.m7406copyp1EtxEg((16777183 & 1) != 0 ? row.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row.spanStyle.getFontSize() : TextUnitKt.getSp(18), (16777183 & 4) != 0 ? row.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? row.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row.platformStyle : null, (16777183 & 1048576) != 0 ? row.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row.paragraphStyle.getTextMotion() : null);
            modifier3 = modifier4;
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(title, PaddingKt.m837paddingVpY3zN4$default(r9.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), Dp.m7946constructorimpl(56), f, 2, null), s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg, (Composer) r8, $dirty2 & 14, 3120, 55288);
            Modifier modifier$iv$iv = $this$OmegaBar_u24lambda_u241.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
            int $changed$iv = ($dirty2 & 7168) | 432;
            Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5 = function3M9075getLambda1$app_githubDebug;
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer3, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv2 = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor2);
            } else {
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
            int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            function5.invoke(RowScopeInstance.INSTANCE, $composer3, Integer.valueOf((($changed$iv >> 6) & 112) | 6));
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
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
            final Modifier modifier5 = modifier3;
            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function6 = function3M9075getLambda1$app_githubDebug;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaScreensKt.OmegaBar$lambda$2(title, function0, modifier5, function6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0346  */
    /* JADX WARN: Code duplicated, block: B:88:0x0348  */
    /* JADX WARN: Code duplicated, block: B:95:0x035e  */
    /* JADX WARN: Code duplicated, block: B:98:0x03bc  */
    public static final void OmegaPage(final String title, final Function0<Unit> onBack, Function2<? super Composer, ? super Integer, Unit> function2, final Function1<? super LazyListScope, Unit> content, Composer $composer, final int $changed, final int i) {
        Function2<? super Composer, ? super Integer, Unit> function3;
        Function2<? super Composer, ? super Integer, Unit> function4;
        MeasurePolicy measurePolicy$iv;
        boolean z;
        boolean invalid$iv;
        Object it$iv;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-890703438);
        ComposerKt.sourceInformation($composer2, "C(OmegaPage)P(2,1,3)112@5257L319:OmegaScreens.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            function3 = function2;
        } else if (($changed & 384) == 0) {
            function3 = function2;
            $dirty |= $composer2.changedInstance(function3) ? 256 : 128;
        } else {
            function3 = function2;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function4 = function3;
        } else {
            function4 = i2 != 0 ? null : function3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-890703438, $dirty2, -1, "com.omegabot.ui.OmegaPage (OmegaScreens.kt:111)");
            }
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                $composer2.createNode(constructor);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i4 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 695350560, "C113@5295L15,114@5319L251:OmegaScreens.kt#ekthvz");
            OmegaComponentsKt.OmegaBackdrop(null, $composer2, 0, 1);
            Modifier modifier$iv2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv2 = (6 << 3) & 112;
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
                $composer2.createNode(constructor2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv = measurePolicy$iv3;
            } else {
                measurePolicy$iv = measurePolicy$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i6 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 508243152, "C115@5364L47,116@5519L41,116@5424L136:OmegaScreens.kt#ekthvz");
                OmegaTopBar(title, onBack, null, function4, $composer2, ($dirty2 & 14) | ($dirty2 & 112) | (($dirty2 << 3) & 7168), 4);
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                PaddingValues paddingValuesM832PaddingValuesa9UjIt4$default = PaddingKt.m832PaddingValuesa9UjIt4$default(0.0f, Dp.m7946constructorimpl(4), 0.0f, Dp.m7946constructorimpl(48), 5, null);
                $composer2.startReplaceGroup(-1369073576);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                if (($dirty2 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv = z;
                it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OmegaScreensKt.OmegaPage$lambda$6$lambda$5$lambda$4$lambda$3(content, (LazyListScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, paddingValuesM832PaddingValuesa9UjIt4$default, false, null, null, null, false, null, (Function1) it$iv, $composer2, 390, 506);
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
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i8 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 508243152, "C115@5364L47,116@5519L41,116@5424L136:OmegaScreens.kt#ekthvz");
            OmegaTopBar(title, onBack, null, function4, $composer2, ($dirty2 & 14) | ($dirty2 & 112) | (($dirty2 << 3) & 7168), 4);
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            PaddingValues paddingValuesM832PaddingValuesa9UjIt4$default2 = PaddingKt.m832PaddingValuesa9UjIt4$default(0.0f, Dp.m7946constructorimpl(4), 0.0f, Dp.m7946constructorimpl(48), 5, null);
            $composer2.startReplaceGroup(-1369073576);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
            if (($dirty2 & 7168) == 2048) {
                z = true;
            } else {
                z = false;
            }
            invalid$iv = z;
            it$iv = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaScreensKt.OmegaPage$lambda$6$lambda$5$lambda$4$lambda$3(content, (LazyListScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            } else {
                Object value$iv3 = new Function1() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaScreensKt.OmegaPage$lambda$6$lambda$5$lambda$4$lambda$3(content, (LazyListScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv = value$iv3;
            }
            $composer2.endReplaceGroup();
            LazyDslKt.LazyColumn(modifierFillMaxSize$default2, null, paddingValuesM832PaddingValuesa9UjIt4$default2, false, null, null, null, false, null, (Function1) it$iv, $composer2, 390, 506);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function2<? super Composer, ? super Integer, Unit> function5 = function4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaScreensKt.OmegaPage$lambda$7(title, onBack, function5, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaPage$lambda$6$lambda$5$lambda$4$lambda$3(Function1 $content, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        $content.invoke(LazyColumn);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:59:0x024b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0257  */
    /* JADX WARN: Code duplicated, block: B:63:0x025b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0289  */
    /* JADX WARN: Code duplicated, block: B:69:0x029c  */
    /* JADX WARN: Code duplicated, block: B:70:0x029f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0328  */
    /* JADX WARN: Code duplicated, block: B:75:0x0390  */
    /* JADX WARN: Code duplicated, block: B:78:0x0406  */
    public static final void ToggleRow(final String title, final String sub, final boolean value, final Function1<? super Boolean, Unit> function1, Composer $composer, final int $changed) {
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        Function0<ComposeUiNode> constructor;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv3;
        MeasurePolicy measurePolicy$iv3;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1504744152);
        ComposerKt.sourceInformation($composer3, "C(ToggleRow)P(2,1,3)125@5717L7,126@5729L359:OmegaScreens.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(sub) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(value) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1504744152, $dirty2, -1, "com.omegabot.ui.ToggleRow (OmegaScreens.kt:124)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(10));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor2);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                localMap$iv$iv = localMap$iv$iv4;
                measurePolicy$iv = measurePolicy$iv4;
            } else {
                localMap$iv$iv = localMap$iv$iv4;
                measurePolicy$iv = measurePolicy$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i2 = ((390 >> 6) & 112) | 6;
                RowScope $this$ToggleRow_u24lambda_u249 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1726200449, "C127@5862L183,131@6054L28:OmegaScreens.kt#ekthvz");
                Modifier modifier$iv2 = RowScope.weight$default($this$ToggleRow_u24lambda_u249, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv3 = localMap$iv$iv2;
                    measurePolicy$iv3 = measurePolicy$iv2;
                } else {
                    localMap$iv$iv3 = localMap$iv$iv2;
                    measurePolicy$iv3 = measurePolicy$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i4 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1807694171, "C128@5904L49:OmegaScreens.kt#ekthvz");
                    TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, $dirty2 & 14, 0, 65530);
                    $composer3.startReplaceGroup(1028145962);
                    ComposerKt.sourceInformation($composer3, "129@5983L52");
                    if (sub != null) {
                        $composer2 = $composer3;
                        TextKt.m3225Text4IGK_g(sub, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, ($dirty2 >> 3) & 14, 0, 65530);
                    } else {
                        $composer2 = $composer3;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    r4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r4);
                    ComposerKt.sourceInformationMarkerEnd(r4);
                    ComposerKt.sourceInformationMarkerEnd(r4);
                    OmegaFormKt.OmegaSwitch(value, function1, null, false, r4, (($dirty2 >> 6) & 14) | (($dirty2 >> 6) & 112), 12);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i6 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1807694171, "C128@5904L49:OmegaScreens.kt#ekthvz");
                TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, $dirty2 & 14, 0, 65530);
                $composer3.startReplaceGroup(1028145962);
                ComposerKt.sourceInformation($composer3, "129@5983L52");
                if (sub != null) {
                    $composer2 = $composer3;
                    TextKt.m3225Text4IGK_g(sub, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, ($dirty2 >> 3) & 14, 0, 65530);
                } else {
                    $composer2 = $composer3;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r4.endNode();
                ComposerKt.sourceInformationMarkerEnd(r4);
                ComposerKt.sourceInformationMarkerEnd(r4);
                ComposerKt.sourceInformationMarkerEnd(r4);
                OmegaFormKt.OmegaSwitch(value, function1, null, false, r4, (($dirty2 >> 6) & 14) | (($dirty2 >> 6) & 112), 12);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i8 = ((390 >> 6) & 112) | 6;
            RowScope $this$ToggleRow_u24lambda_u2410 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1726200449, "C127@5862L183,131@6054L28:OmegaScreens.kt#ekthvz");
            Modifier modifier$iv3 = RowScope.weight$default($this$ToggleRow_u24lambda_u2410, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv3 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv3 = localMap$iv$iv2;
                measurePolicy$iv3 = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i10 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1807694171, "C128@5904L49:OmegaScreens.kt#ekthvz");
                TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, $dirty2 & 14, 0, 65530);
                $composer3.startReplaceGroup(1028145962);
                ComposerKt.sourceInformation($composer3, "129@5983L52");
                if (sub != null) {
                    $composer2 = $composer3;
                    TextKt.m3225Text4IGK_g(sub, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, ($dirty2 >> 3) & 14, 0, 65530);
                } else {
                    $composer2 = $composer3;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r4.endNode();
                ComposerKt.sourceInformationMarkerEnd(r4);
                ComposerKt.sourceInformationMarkerEnd(r4);
                ComposerKt.sourceInformationMarkerEnd(r4);
                OmegaFormKt.OmegaSwitch(value, function1, null, false, r4, (($dirty2 >> 6) & 14) | (($dirty2 >> 6) & 112), 12);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                localMap$iv$iv3 = localMap$iv$iv2;
                measurePolicy$iv3 = measurePolicy$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            int i12 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1807694171, "C128@5904L49:OmegaScreens.kt#ekthvz");
            TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, $dirty2 & 14, 0, 65530);
            $composer3.startReplaceGroup(1028145962);
            ComposerKt.sourceInformation($composer3, "129@5983L52");
            if (sub != null) {
                $composer2 = $composer3;
                TextKt.m3225Text4IGK_g(sub, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, ($dirty2 >> 3) & 14, 0, 65530);
            } else {
                $composer2 = $composer3;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            r4.endNode();
            ComposerKt.sourceInformationMarkerEnd(r4);
            ComposerKt.sourceInformationMarkerEnd(r4);
            ComposerKt.sourceInformationMarkerEnd(r4);
            OmegaFormKt.OmegaSwitch(value, function1, null, false, r4, (($dirty2 >> 6) & 14) | (($dirty2 >> 6) & 112), 12);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer3 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaScreensKt.ToggleRow$lambda$10(title, sub, value, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void card(LazyListScope $this$card, final Function2<? super Composer, ? super Integer, Unit> function2) {
        LazyListScope.item$default($this$card, null, null, ComposableLambdaKt.composableLambdaInstance(1180571343, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt.card.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                invoke(lazyItemScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                ComposerKt.sourceInformation($composer, "C136@6282L59,136@6202L139:OmegaScreens.kt#ekthvz");
                if (($changed & 17) == 16 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1180571343, $changed, -1, "com.omegabot.ui.card.<anonymous> (OmegaScreens.kt:136)");
                }
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(6)), 0.0f, 1, null);
                final Function2<Composer, Integer, Unit> function3 = function2;
                OmegaComponentsKt.GlassCard(modifierFillMaxWidth$default, null, null, ComposableLambdaKt.rememberComposableLambda(-30625423, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt.card.1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        Function0<ComposeUiNode> function0;
                        ComposerKt.sourceInformation($composer2, "C136@6284L55:OmegaScreens.kt#ekthvz");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-30625423, $changed2, -1, "com.omegabot.ui.card.<anonymous>.<anonymous> (OmegaScreens.kt:136)");
                        }
                        Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(6), 1, null);
                        Function2<Composer, Integer, Unit> function4 = function3;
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
                        ComposerKt.sourceInformationMarkerStart($composer2, 1250499214, "C136@6328L9:OmegaScreens.kt#ekthvz");
                        function4.invoke($composer2, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), $composer, 3078, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 3, null);
    }

    public static final void OmegaAppearanceScreen(final Function0<Unit> onBack, final Function0<Unit> onMore, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onMore, "onMore");
        Composer $composer2 = $composer.startRestartGroup(810502018);
        ComposerKt.sourceInformation($composer2, "C(OmegaAppearanceScreen)144@6568L35:OmegaScreens.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onMore) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(810502018, $dirty, -1, "com.omegabot.ui.OmegaAppearanceScreen (OmegaScreens.kt:142)");
            }
            OmegaAppearanceKt.OmegaAppearancePage(onBack, onMore, $composer2, ($dirty & 14) | ($dirty & 112));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaScreensKt.OmegaAppearanceScreen$lambda$11(onBack, onMore, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void OmegaProactiveScreen(final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer2 = $composer.startRestartGroup(456939391);
        ComposerKt.sourceInformation($composer2, "C(OmegaProactiveScreen)151@6754L7,152@6789L7,153@6813L24,154@6852L57,155@6926L30,156@6992L16,157@7050L16,158@7092L29,158@7071L50,159@7152L3323,159@7126L3349:OmegaScreens.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(456939391, $dirty2, -1, "com.omegabot.ui.OmegaProactiveScreen (OmegaScreens.kt:150)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context ctx = (Context) objConsume;
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final OmegaSkin s = (OmegaSkin) objConsume2;
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            final CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(-1016773386);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(ProactiveEngine.INSTANCE.enabled(ctx)), null, 2, null);
                $composer2.updateRememberedValue(objMutableStateOf$default);
                it$iv = objMutableStateOf$default;
            }
            final MutableState on$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1016771045);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            final MutableState tick$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            final State log$delegate = SnapshotStateKt.collectAsState(ProactiveEngine.INSTANCE.getLog(), null, $composer2, 0, 1);
            final State status$delegate = SnapshotStateKt.collectAsState(ProactiveEngine.INSTANCE.getStatus(), null, $composer2, 0, 1);
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(-1016765734);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(ctx);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = (Function2) new OmegaScreensKt$OmegaProactiveScreen$1$1(ctx, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer2, 6);
            $composer2.startReplaceGroup(-1016760520);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(status$delegate) | $composer2.changedInstance(ctx) | $composer2.changed(s) | $composer2.changedInstance(scope) | $composer2.changed(log$delegate);
            Object value$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new Function1() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaScreensKt.OmegaProactiveScreen$lambda$25$lambda$24(status$delegate, ctx, on$delegate, s, scope, tick$delegate, log$delegate, (LazyListScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
            }
            $composer2.endReplaceGroup();
            OmegaPage("主动引擎", onBack, null, (Function1) value$iv3, $composer2, (($dirty2 << 3) & 112) | 6, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaScreensKt.OmegaProactiveScreen$lambda$26(onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaProactiveScreen$lambda$13(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaProactiveScreen$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OmegaProactiveScreen$lambda$16(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaProactiveScreen$lambda$17(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    private static final List<ProactiveLogEntry> OmegaProactiveScreen$lambda$18(State<? extends List<ProactiveLogEntry>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaProactiveScreen$lambda$19(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaProactiveScreen$lambda$25$lambda$24(final State $status$delegate, final Context $ctx, MutableState $on$delegate, final OmegaSkin $s, CoroutineScope $scope, final MutableState $tick$delegate, State $log$delegate, LazyListScope OmegaPage) {
        Intrinsics.checkNotNullParameter(OmegaPage, "$this$OmegaPage");
        LazyListScope.item$default(OmegaPage, null, null, ComposableLambdaKt.composableLambdaInstance(802283986, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$2$1$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                invoke(lazyItemScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                ComposerKt.sourceInformation($composer, "C160@7169L135:OmegaScreens.kt#ekthvz");
                if (($changed & 17) == 16 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802283986, $changed, -1, "com.omegabot.ui.OmegaProactiveScreen.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:160)");
                }
                OmegaComponentsKt.ThoughtStream(OmegaScreensKt.OmegaProactiveScreen$lambda$19($status$delegate), SizeKt.fillMaxWidth$default(PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), 0.0f, 2, null), 0.0f, 1, null), StringsKt.startsWith$default(OmegaScreensKt.OmegaProactiveScreen$lambda$19($status$delegate), "思考", false, 2, (Object) null) || StringsKt.startsWith$default(OmegaScreensKt.OmegaProactiveScreen$lambda$19($status$delegate), "执行", false, 2, (Object) null), $composer, 48, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 3, null);
        card(OmegaPage, ComposableLambdaKt.composableLambdaInstance(-1055725394, true, new OmegaScreensKt$OmegaProactiveScreen$2$1$2($ctx, $on$delegate, $s, $scope)));
        LazyListScope.item$default(OmegaPage, null, null, ComposableSingletons$OmegaScreensKt.INSTANCE.m9076getLambda2$app_githubDebug(), 3, null);
        card(OmegaPage, ComposableLambdaKt.composableLambdaInstance(646673445, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$2$1$3

            /* JADX INFO: renamed from: com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$2$1$3$1, reason: invalid class name */
            /* JADX INFO: compiled from: OmegaScreens.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                final /* synthetic */ Context $ctx;
                final /* synthetic */ MutableState<Integer> $tick$delegate;

                AnonymousClass1(Context context, MutableState<Integer> mutableState) {
                    this.$ctx = context;
                    this.$tick$delegate = mutableState;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer, int $changed) {
                    ComposerKt.sourceInformation($composer, "C*174@8567L49,174@8510L106:OmegaScreens.kt#ekthvz");
                    if (($changed & 3) != 2 || !$composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-307619880, $changed, -1, "com.omegabot.ui.OmegaProactiveScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:173)");
                        }
                        Iterable $this$forEach$iv = ProactiveEngine.INSTANCE.getSIGNALS();
                        final Context context = this.$ctx;
                        final MutableState<Integer> mutableState = this.$tick$delegate;
                        for (Object element$iv : $this$forEach$iv) {
                            Pair pair = (Pair) element$iv;
                            final String k = (String) pair.component1();
                            String label = (String) pair.component2();
                            boolean zSignalOn = ProactiveEngine.INSTANCE.signalOn(context, k);
                            $composer.startReplaceGroup(206496457);
                            ComposerKt.sourceInformation($composer, "CC(remember):OmegaScreens.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(context) | $composer.changed(k);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x008e: CONSTRUCTOR (r0v3 'value$iv' java.lang.Object) = 
                                      (r10v0 'context' android.content.Context A[DONT_INLINE])
                                      (r6v1 'k' java.lang.String A[D('k' java.lang.String), DONT_INLINE])
                                      (r11v0 'mutableState' androidx.compose.runtime.MutableState<java.lang.Integer> A[DONT_INLINE])
                                     A[DECLARE_VAR, MD:(android.content.Context, java.lang.String, androidx.compose.runtime.MutableState):void (m)] call: com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$2$1$3$1$$ExternalSyntheticLambda0.<init>(android.content.Context, java.lang.String, androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$2$1$3.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes30.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:207)
                                    	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$2$1$3$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 35 more
                                    */
                                /*
                                    this = this;
                                    r0 = r19
                                    r7 = r20
                                    r8 = r21
                                    java.lang.String r1 = "C*174@8567L49,174@8510L106:OmegaScreens.kt#ekthvz"
                                    androidx.compose.runtime.ComposerKt.sourceInformation(r7, r1)
                                    r1 = r8 & 3
                                    r2 = 2
                                    if (r1 != r2) goto L1c
                                    boolean r1 = r20.getSkipping()
                                    if (r1 != 0) goto L17
                                    goto L1c
                                L17:
                                    r20.skipToGroupEnd()
                                    goto Lb8
                                L1c:
                                    boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                    if (r1 == 0) goto L2b
                                    r1 = -1
                                    java.lang.String r2 = "com.omegabot.ui.OmegaProactiveScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:173)"
                                    r3 = -307619880(0xffffffffedaa17d8, float:-6.5801596E27)
                                    androidx.compose.runtime.ComposerKt.traceEventStart(r3, r8, r1, r2)
                                L2b:
                                    com.omegabot.core.ProactiveEngine r1 = com.omegabot.core.ProactiveEngine.INSTANCE
                                    java.util.List r1 = r1.getSIGNALS()
                                    r9 = r1
                                    java.lang.Iterable r9 = (java.lang.Iterable) r9
                                    android.content.Context r10 = r0.$ctx
                                    androidx.compose.runtime.MutableState<java.lang.Integer> r11 = r0.$tick$delegate
                                    r12 = 0
                                    java.util.Iterator r13 = r9.iterator()
                                L3d:
                                    boolean r1 = r13.hasNext()
                                    if (r1 == 0) goto Lae
                                    java.lang.Object r14 = r13.next()
                                    r1 = r14
                                    kotlin.Pair r1 = (kotlin.Pair) r1
                                    r15 = 0
                                    java.lang.Object r2 = r1.component1()
                                    r6 = r2
                                    java.lang.String r6 = (java.lang.String) r6
                                    java.lang.Object r1 = r1.component2()
                                    r16 = r1
                                    java.lang.String r16 = (java.lang.String) r16
                                    com.omegabot.core.ProactiveEngine r1 = com.omegabot.core.ProactiveEngine.INSTANCE
                                    boolean r3 = r1.signalOn(r10, r6)
                                    r1 = 206496457(0xc4ee2c9, float:1.5937908E-31)
                                    r7.startReplaceGroup(r1)
                                    java.lang.String r1 = "CC(remember):OmegaScreens.kt#9igjgp"
                                    androidx.compose.runtime.ComposerKt.sourceInformation(r7, r1)
                                    boolean r1 = r7.changedInstance(r10)
                                    boolean r2 = r7.changed(r6)
                                    r1 = r1 | r2
                                    r2 = r20
                                    r4 = 0
                                    java.lang.Object r5 = r2.rememberedValue()
                                    r17 = 0
                                    if (r1 != 0) goto L89
                                    androidx.compose.runtime.Composer$Companion r18 = androidx.compose.runtime.Composer.INSTANCE
                                    java.lang.Object r0 = r18.getEmpty()
                                    if (r5 != r0) goto L88
                                    goto L89
                                L88:
                                    goto L96
                                L89:
                                    r0 = 0
                                    r18 = r0
                                    com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$2$1$3$1$$ExternalSyntheticLambda0 r0 = new com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$2$1$3$1$$ExternalSyntheticLambda0
                                    r0.<init>(r10, r6, r11)
                                    r2.updateRememberedValue(r0)
                                    r5 = r0
                                L96:
                                    r4 = r5
                                    kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
                                    r20.endReplaceGroup()
                                    r0 = 48
                                    r2 = 0
                                    r1 = r16
                                    r5 = r20
                                    r17 = r6
                                    r6 = r0
                                    com.omegabot.ui.OmegaScreensKt.access$ToggleRow(r1, r2, r3, r4, r5, r6)
                                    r0 = r19
                                    goto L3d
                                Lae:
                                    boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                    if (r0 == 0) goto Lb8
                                    androidx.compose.runtime.ComposerKt.traceEventEnd()
                                Lb8:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$2$1$3.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$2$lambda$1$lambda$0(Context $ctx, String $k, MutableState $tick$delegate, boolean it) {
                                ProactiveEngine.INSTANCE.setSignal($ctx, $k, it);
                                OmegaScreensKt.OmegaProactiveScreen$lambda$17($tick$delegate, OmegaScreensKt.OmegaProactiveScreen$lambda$16($tick$delegate) + 1);
                                return Unit.INSTANCE;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer, int $changed) {
                            ComposerKt.sourceInformation($composer, "C172@8424L224,172@8414L234:OmegaScreens.kt#ekthvz");
                            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(646673445, $changed, -1, "com.omegabot.ui.OmegaProactiveScreen.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:172)");
                                }
                                OmegaScreensKt.key(Integer.valueOf(OmegaScreensKt.OmegaProactiveScreen$lambda$16($tick$delegate)), ComposableLambdaKt.rememberComposableLambda(-307619880, true, new AnonymousClass1($ctx, $tick$delegate), $composer, 54), $composer, 48);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer.skipToGroupEnd();
                        }
                    }));
                    LazyListScope.item$default(OmegaPage, null, null, ComposableSingletons$OmegaScreensKt.INSTANCE.m9077getLambda3$app_githubDebug(), 3, null);
                    card(OmegaPage, ComposableLambdaKt.composableLambdaInstance(-247261466, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$2$1$4

                        /* JADX INFO: renamed from: com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$2$1$4$1, reason: invalid class name */
                        /* JADX INFO: compiled from: OmegaScreens.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ Context $ctx;
                            final /* synthetic */ MutableState<Integer> $tick$delegate;

                            AnonymousClass1(Context context, MutableState<Integer> mutableState) {
                                this.$ctx = context;
                                this.$tick$delegate = mutableState;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(Context $ctx, MutableState $tick$delegate) {
                                ProactiveEngine.INSTANCE.setInterval($ctx, ProactiveEngine.INSTANCE.intervalMin($ctx) - 5);
                                OmegaScreensKt.OmegaProactiveScreen$lambda$17($tick$delegate, OmegaScreensKt.OmegaProactiveScreen$lambda$16($tick$delegate) + 1);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$3$lambda$2(Context $ctx, MutableState $tick$delegate) {
                                ProactiveEngine.INSTANCE.setInterval($ctx, ProactiveEngine.INSTANCE.intervalMin($ctx) + 5);
                                OmegaScreensKt.OmegaProactiveScreen$lambda$17($tick$delegate, OmegaScreensKt.OmegaProactiveScreen$lambda$16($tick$delegate) + 1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer, int $changed) {
                                ComposerKt.sourceInformation($composer, "C181@8858L82,181@8942L82,181@8788L236,182@9112L117,182@9231L116,182@9041L306,183@9433L117,183@9552L116,183@9364L304:OmegaScreens.kt#ekthvz");
                                if (($changed & 3) == 2 && $composer.getSkipping()) {
                                    $composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1201554791, $changed, -1, "com.omegabot.ui.OmegaProactiveScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:181)");
                                }
                                String str = ProactiveEngine.INSTANCE.intervalMin(this.$ctx) + " 分钟（高优先信号立即）";
                                $composer.startReplaceGroup(-343944501);
                                ComposerKt.sourceInformation($composer, "CC(remember):OmegaScreens.kt#9igjgp");
                                boolean invalid$iv = $composer.changedInstance(this.$ctx);
                                final Context context = this.$ctx;
                                final MutableState<Integer> mutableState = this.$tick$delegate;
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0072: CONSTRUCTOR (r13v0 'value$iv' java.lang.Object) = 
                                          (r3v0 'context' android.content.Context A[DONT_INLINE])
                                          (r4v0 'mutableState' androidx.compose.runtime.MutableState<java.lang.Integer> A[DONT_INLINE])
                                         A[DECLARE_VAR, MD:(android.content.Context, androidx.compose.runtime.MutableState):void (m)] (LINE:182) call: com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$2$1$4$1$$ExternalSyntheticLambda0.<init>(android.content.Context, androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$2$1$4.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes30.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$2$1$4$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 25 more
                                        */
                                    /*
                                        Method dump skipped, instruction units count: 508
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$2$1$4.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$5$lambda$4(Context $ctx, MutableState $tick$delegate) {
                                    ProactiveEngine.INSTANCE.setQuiet($ctx, (ProactiveEngine.INSTANCE.quietStart($ctx) + 23) % 24, ProactiveEngine.INSTANCE.quietEnd($ctx));
                                    OmegaScreensKt.OmegaProactiveScreen$lambda$17($tick$delegate, OmegaScreensKt.OmegaProactiveScreen$lambda$16($tick$delegate) + 1);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$7$lambda$6(Context $ctx, MutableState $tick$delegate) {
                                    ProactiveEngine.INSTANCE.setQuiet($ctx, (ProactiveEngine.INSTANCE.quietStart($ctx) + 1) % 24, ProactiveEngine.INSTANCE.quietEnd($ctx));
                                    OmegaScreensKt.OmegaProactiveScreen$lambda$17($tick$delegate, OmegaScreensKt.OmegaProactiveScreen$lambda$16($tick$delegate) + 1);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$11$lambda$10(Context $ctx, MutableState $tick$delegate) {
                                    ProactiveEngine.INSTANCE.setQuiet($ctx, ProactiveEngine.INSTANCE.quietStart($ctx), (ProactiveEngine.INSTANCE.quietEnd($ctx) + 1) % 24);
                                    OmegaScreensKt.OmegaProactiveScreen$lambda$17($tick$delegate, OmegaScreensKt.OmegaProactiveScreen$lambda$16($tick$delegate) + 1);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$9$lambda$8(Context $ctx, MutableState $tick$delegate) {
                                    ProactiveEngine.INSTANCE.setQuiet($ctx, ProactiveEngine.INSTANCE.quietStart($ctx), (ProactiveEngine.INSTANCE.quietEnd($ctx) + 23) % 24);
                                    OmegaScreensKt.OmegaProactiveScreen$lambda$17($tick$delegate, OmegaScreensKt.OmegaProactiveScreen$lambda$16($tick$delegate) + 1);
                                    return Unit.INSTANCE;
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer, int $changed) {
                                ComposerKt.sourceInformation($composer, "C180@8770L912,180@8760L922:OmegaScreens.kt#ekthvz");
                                if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-247261466, $changed, -1, "com.omegabot.ui.OmegaProactiveScreen.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:180)");
                                    }
                                    OmegaScreensKt.key(Integer.valueOf(OmegaScreensKt.OmegaProactiveScreen$lambda$16($tick$delegate)), ComposableLambdaKt.rememberComposableLambda(-1201554791, true, new AnonymousClass1($ctx, $tick$delegate), $composer, 54), $composer, 48);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer.skipToGroupEnd();
                            }
                        }));
                        LazyListScope.item$default(OmegaPage, null, null, ComposableSingletons$OmegaScreensKt.INSTANCE.m9078getLambda4$app_githubDebug(), 3, null);
                        final SimpleDateFormat fmt = new SimpleDateFormat("MM-dd HH:mm", Locale.CHINA);
                        if (OmegaProactiveScreen$lambda$18($log$delegate).isEmpty()) {
                            LazyListScope.item$default(OmegaPage, null, null, ComposableLambdaKt.composableLambdaInstance(-537902739, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$2$1$5
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                    invoke(lazyItemScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                                    Intrinsics.checkNotNullParameter(item, "$this$item");
                                    ComposerKt.sourceInformation($composer, "C188@9869L90:OmegaScreens.kt#ekthvz");
                                    if (($changed & 17) == 16 && $composer.getSkipping()) {
                                        $composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-537902739, $changed, -1, "com.omegabot.ui.OmegaProactiveScreen.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:188)");
                                    }
                                    TextKt.m3225Text4IGK_g("还没有记录。", PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer, 54, 0, 65528);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }), 3, null);
                        }
                        final List items$iv = CollectionsKt.take(OmegaProactiveScreen$lambda$18($log$delegate), 60);
                        final Function2 key$iv = new Function2() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OmegaScreensKt.OmegaProactiveScreen$lambda$25$lambda$24$lambda$21(((Integer) obj).intValue(), (ProactiveLogEntry) obj2);
                            }
                        };
                        OmegaPage.items(items$iv.size(), new Function1<Integer, Object>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$lambda$25$lambda$24$$inlined$itemsIndexed$default$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                return invoke(num.intValue());
                            }

                            public final Object invoke(int index) {
                                return key$iv.invoke(Integer.valueOf(index), items$iv.get(index));
                            }
                        }, new Function1<Integer, Object>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$lambda$25$lambda$24$$inlined$itemsIndexed$default$2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                return invoke(num.intValue());
                            }

                            public final Object invoke(int index) {
                                items$iv.get(index);
                                return null;
                            }
                        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaProactiveScreen$lambda$25$lambda$24$$inlined$itemsIndexed$default$3
                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                                Function0<ComposeUiNode> function0;
                                ComposerKt.sourceInformation($composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                                }
                                if (($changed & 48) == 0) {
                                    $dirty |= $composer.changed(it) ? 32 : 16;
                                }
                                if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2039820996, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                                    }
                                    int i = ($dirty & 14) | ($dirty & 112);
                                    ProactiveLogEntry e = (ProactiveLogEntry) items$iv.get(it);
                                    $composer.startReplaceGroup(-1765271535);
                                    ComposerKt.sourceInformation($composer, "C*190@10051L408:OmegaScreens.kt#ekthvz");
                                    Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(6));
                                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                                    int $changed$iv$iv = (6 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                    CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
                                    int i2 = ($changed$iv$iv$iv >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                    int i3 = ((6 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer, -2071063396, "C191@10143L68,192@10228L28,193@10273L55,194@10345L28,195@10390L55:OmegaScreens.kt#ekthvz");
                                    String str = fmt.format(new Date(e.getAt()));
                                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                    TextKt.m3225Text4IGK_g(str, (Modifier) null, $s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getMono(), $composer, 0, 0, 65530);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                                    TextKt.m3225Text4IGK_g(e.getKind(), (Modifier) null, $s.m9378getAccent20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getMono(), $composer, 0, 0, 65530);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                                    TextKt.m3225Text4IGK_g(e.getText(), (Modifier) null, $s.m9386getInk30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    $composer.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    $composer.endReplaceGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer.skipToGroupEnd();
                            }
                        }));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Object OmegaProactiveScreen$lambda$25$lambda$24$lambda$21(int i, ProactiveLogEntry e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        return e.getAt() + "-" + i;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void key(final Object k, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
                        Composer $composer2 = $composer.startRestartGroup(37802967);
                        ComposerKt.sourceInformation($composer2, "C(key)P(1):OmegaScreens.kt#ekthvz");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer2.changedInstance(k) ? 4 : 2;
                        }
                        if (($changed & 48) == 0) {
                            $dirty |= $composer2.changedInstance(function2) ? 32 : 16;
                        }
                        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(37802967, $dirty, -1, "com.omegabot.ui.key (OmegaScreens.kt:202)");
                            }
                            $composer2.startMovableGroup(1106759092, k);
                            ComposerKt.sourceInformation($composer2, "202@10584L9");
                            function2.invoke($composer2, Integer.valueOf(($dirty >> 3) & 14));
                            $composer2.endMovableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return OmegaScreensKt.key$lambda$27(k, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX WARN: Code duplicated, block: B:75:0x041c  */
                    public static final void StepperRow(final String title, final String value, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
                        Function0<ComposeUiNode> function2;
                        MeasurePolicy measurePolicy$iv;
                        Modifier modifier$iv$iv;
                        Composer $composer2 = $composer.startRestartGroup(-188897386);
                        ComposerKt.sourceInformation($composer2, "C(StepperRow)P(2,3)206@10732L7,207@10744L543:OmegaScreens.kt#ekthvz");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer2.changed(title) ? 4 : 2;
                        }
                        if (($changed & 48) == 0) {
                            $dirty |= $composer2.changed(value) ? 32 : 16;
                        }
                        if (($changed & 384) == 0) {
                            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
                        }
                        if (($changed & 3072) == 0) {
                            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
                        }
                        if (($dirty & 1171) != 1170 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-188897386, $dirty, -1, "com.omegabot.ui.StepperRow (OmegaScreens.kt:205)");
                            }
                            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
                            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume = $composer2.consume(localOmegaSkin);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            OmegaSkin s = (OmegaSkin) objConsume;
                            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8));
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                            int $changed$iv$iv = (390 << 3) & 112;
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
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i2 = ((390 >> 6) & 112) | 6;
                            RowScope $this$StepperRow_u24lambda_u2429 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1192936057, "C208@10876L134,209@11019L127,210@11155L126:OmegaScreens.kt#ekthvz");
                            Modifier modifier$iv2 = RowScope.weight$default($this$StepperRow_u24lambda_u2429, Modifier.INSTANCE, 1.0f, false, 2, null);
                            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv2 = (0 << 3) & 112;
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
                                function2 = constructor2;
                                $composer2.createNode(function2);
                            } else {
                                function2 = constructor2;
                                $composer2.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                measurePolicy$iv = measurePolicy$iv3;
                                modifier$iv$iv = modifier$iv;
                            } else {
                                measurePolicy$iv = measurePolicy$iv3;
                                modifier$iv$iv = modifier$iv;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                int i4 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, 1900895607, "C208@10906L49,208@10957L51:OmegaScreens.kt#ekthvz");
                                TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer2, $dirty & 14, 0, 65530);
                                TextKt.m3225Text4IGK_g(value, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getMono(), $composer2, ($dirty >> 3) & 14, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                TextKt.m3225Text4IGK_g("−", PaddingKt.m837paddingVpY3zN4$default(OmegaMotionKt.pressable$default(Modifier.INSTANCE, false, false, function0, 3, null), Dp.m7946constructorimpl(12), 0.0f, 2, null), s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getTitle(), $composer2, 6, 0, 65528);
                                TextKt.m3225Text4IGK_g("+", PaddingKt.m837paddingVpY3zN4$default(OmegaMotionKt.pressable$default(Modifier.INSTANCE, false, false, function1, 3, null), Dp.m7946constructorimpl(12), 0.0f, 2, null), s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getTitle(), $composer2, 6, 0, 65528);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            int i6 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1900895607, "C208@10906L49,208@10957L51:OmegaScreens.kt#ekthvz");
                            TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer2, $dirty & 14, 0, 65530);
                            TextKt.m3225Text4IGK_g(value, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getMono(), $composer2, ($dirty >> 3) & 14, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            TextKt.m3225Text4IGK_g("−", PaddingKt.m837paddingVpY3zN4$default(OmegaMotionKt.pressable$default(Modifier.INSTANCE, false, false, function0, 3, null), Dp.m7946constructorimpl(12), 0.0f, 2, null), s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getTitle(), $composer2, 6, 0, 65528);
                            TextKt.m3225Text4IGK_g("+", PaddingKt.m837paddingVpY3zN4$default(OmegaMotionKt.pressable$default(Modifier.INSTANCE, false, false, function1, 3, null), Dp.m7946constructorimpl(12), 0.0f, 2, null), s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getTitle(), $composer2, 6, 0, 65528);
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
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return OmegaScreensKt.StepperRow$lambda$30(title, value, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }

                    public static final void OmegaControlScreen(final Function0<Unit> onBack, Composer $composer, final int $changed) {
                        Intrinsics.checkNotNullParameter(onBack, "onBack");
                        Composer $composer2 = $composer.startRestartGroup(1928520361);
                        ComposerKt.sourceInformation($composer2, "C(OmegaControlScreen)218@11437L7,219@11472L7,220@11496L24,221@11567L16,222@11600L30,223@11649L66,224@11747L3772,224@11720L3799:OmegaScreens.kt#ekthvz");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer2.changedInstance(onBack) ? 4 : 2;
                        }
                        int $dirty2 = $dirty;
                        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1928520361, $dirty2, -1, "com.omegabot.ui.OmegaControlScreen (OmegaScreens.kt:217)");
                            }
                            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume = $composer2.consume(localContext);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            final Context ctx = (Context) objConsume;
                            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
                            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume2 = $composer2.consume(localOmegaSkin);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            final OmegaSkin s = (OmegaSkin) objConsume2;
                            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
                            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
                            Object it$iv$iv = $composer2.rememberedValue();
                            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                                $composer2.updateRememberedValue(value$iv$iv);
                                it$iv$iv = value$iv$iv;
                            }
                            final CoroutineScope scope = (CoroutineScope) it$iv$iv;
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            final State autonomy$delegate = SnapshotStateKt.collectAsState(OmegaControl.INSTANCE.getAutonomyFlow(), null, $composer2, 0, 1);
                            $composer2.startReplaceGroup(815369541);
                            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                            Object it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                                $composer2.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            final MutableState tick$delegate = (MutableState) it$iv;
                            $composer2.endReplaceGroup();
                            $composer2.startReplaceGroup(815371145);
                            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                            Object it$iv2 = $composer2.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                                $composer2.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            final MutableState grants$delegate = (MutableState) it$iv2;
                            $composer2.endReplaceGroup();
                            $composer2.startReplaceGroup(815377987);
                            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                            boolean invalid$iv = $composer2.changed(autonomy$delegate) | $composer2.changedInstance(ctx) | $composer2.changed(s) | $composer2.changedInstance(scope);
                            Object value$iv3 = $composer2.rememberedValue();
                            if (invalid$iv || value$iv3 == Composer.INSTANCE.getEmpty()) {
                                value$iv3 = new Function1() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda17
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OmegaScreensKt.OmegaControlScreen$lambda$39$lambda$38(ctx, autonomy$delegate, s, tick$delegate, scope, grants$delegate, (LazyListScope) obj);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv3);
                            }
                            $composer2.endReplaceGroup();
                            OmegaPage("控制与授权", onBack, null, (Function1) value$iv3, $composer2, (($dirty2 << 3) & 112) | 6, 4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return OmegaScreensKt.OmegaControlScreen$lambda$40(onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final int OmegaControlScreen$lambda$31(State<Integer> state) {
                        Object thisObj$iv = state.getValue();
                        return ((Number) thisObj$iv).intValue();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final int OmegaControlScreen$lambda$33(MutableState<Integer> mutableState) {
                        MutableState<Integer> $this$getValue$iv = mutableState;
                        return $this$getValue$iv.getValue().intValue();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void OmegaControlScreen$lambda$34(MutableState<Integer> mutableState, int i) {
                        mutableState.setValue(Integer.valueOf(i));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final List<OmegaShizuku.Grant> OmegaControlScreen$lambda$36(MutableState<List<OmegaShizuku.Grant>> mutableState) {
                        MutableState<List<OmegaShizuku.Grant>> $this$getValue$iv = mutableState;
                        return $this$getValue$iv.getValue();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit OmegaControlScreen$lambda$39$lambda$38(final Context $ctx, State $autonomy$delegate, final OmegaSkin $s, final MutableState $tick$delegate, CoroutineScope $scope, MutableState $grants$delegate, LazyListScope OmegaPage) {
                        Intrinsics.checkNotNullParameter(OmegaPage, "$this$OmegaPage");
                        LazyListScope.item$default(OmegaPage, null, null, ComposableSingletons$OmegaScreensKt.INSTANCE.m9079getLambda5$app_githubDebug(), 3, null);
                        LazyListScope.item$default(OmegaPage, null, null, ComposableLambdaKt.composableLambdaInstance(-347346445, true, new OmegaScreensKt$OmegaControlScreen$1$1$1($ctx, $autonomy$delegate)), 3, null);
                        LazyListScope.item$default(OmegaPage, null, null, ComposableLambdaKt.composableLambdaInstance(-312522508, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaControlScreen$1$1$2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                invoke(lazyItemScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter(item, "$this$item");
                                ComposerKt.sourceInformation($composer, "C228@11984L196:OmegaScreens.kt#ekthvz");
                                if (($changed & 17) == 16 && $composer.getSkipping()) {
                                    $composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-312522508, $changed, -1, "com.omegabot.ui.OmegaControlScreen.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:228)");
                                }
                                TextKt.m3225Text4IGK_g("建议：只提醒 · 半自动：点一下再执行 · 全自动：直接执行（付款确认仍按下方开关）。全自动同时把原有自动化等级设为「最高」。", PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(8)), $s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 54, 0, 65528);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), 3, null);
                        LazyListScope.item$default(OmegaPage, null, null, ComposableSingletons$OmegaScreensKt.INSTANCE.m9080getLambda6$app_githubDebug(), 3, null);
                        card(OmegaPage, ComposableLambdaKt.composableLambdaInstance(-1840647272, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaControlScreen$1$1$3

                            /* JADX INFO: renamed from: com.omegabot.ui.OmegaScreensKt$OmegaControlScreen$1$1$3$1, reason: invalid class name */
                            /* JADX INFO: compiled from: OmegaScreens.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                                final /* synthetic */ Context $ctx;
                                final /* synthetic */ MutableState<Integer> $tick$delegate;

                                AnonymousClass1(Context context, MutableState<Integer> mutableState) {
                                    this.$ctx = context;
                                    this.$tick$delegate = mutableState;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(Context $ctx, MutableState $tick$delegate, boolean it) {
                                    OmegaControl.INSTANCE.setFlag($ctx, "confirm_pay", it);
                                    OmegaScreensKt.OmegaControlScreen$lambda$34($tick$delegate, OmegaScreensKt.OmegaControlScreen$lambda$33($tick$delegate) + 1);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer, int $changed) {
                                    ComposerKt.sourceInformation($composer, "C234@12382L56,234@12320L118,235@12520L56,235@12455L121,236@12660L58,236@12593L125,237@12809L56,237@12735L130:OmegaScreens.kt#ekthvz");
                                    if (($changed & 3) == 2 && $composer.getSkipping()) {
                                        $composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2128373963, $changed, -1, "com.omegabot.ui.OmegaControlScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:234)");
                                    }
                                    boolean zConfirmPayments = OmegaControl.INSTANCE.confirmPayments(this.$ctx);
                                    $composer.startReplaceGroup(-1602861541);
                                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaScreens.kt#9igjgp");
                                    boolean invalid$iv = $composer.changedInstance(this.$ctx);
                                    final Context context = this.$ctx;
                                    final MutableState<Integer> mutableState = this.$tick$delegate;
                                    Object it$iv = $composer.rememberedValue();
                                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv = 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0058: CONSTRUCTOR (r10v0 'value$iv' java.lang.Object) = 
                                              (r2v0 'context' android.content.Context A[DONT_INLINE])
                                              (r3v0 'mutableState' androidx.compose.runtime.MutableState<java.lang.Integer> A[DONT_INLINE])
                                             A[DECLARE_VAR, MD:(android.content.Context, androidx.compose.runtime.MutableState):void (m)] (LINE:235) call: com.omegabot.ui.OmegaScreensKt$OmegaControlScreen$1$1$3$1$$ExternalSyntheticLambda0.<init>(android.content.Context, androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.omegabot.ui.OmegaScreensKt$OmegaControlScreen$1$1$3.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes30.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.omegabot.ui.OmegaScreensKt$OmegaControlScreen$1$1$3$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 25 more
                                            */
                                        /*
                                            Method dump skipped, instruction units count: 347
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.omegabot.ui.OmegaScreensKt$OmegaControlScreen$1$1$3.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$3$lambda$2(Context $ctx, MutableState $tick$delegate, boolean it) {
                                        OmegaControl.INSTANCE.setFlag($ctx, "confirm_msg", it);
                                        OmegaScreensKt.OmegaControlScreen$lambda$34($tick$delegate, OmegaScreensKt.OmegaControlScreen$lambda$33($tick$delegate) + 1);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$5$lambda$4(Context $ctx, MutableState $tick$delegate, boolean it) {
                                        OmegaControl.INSTANCE.setFlag($ctx, "confirm_other", it);
                                        OmegaScreensKt.OmegaControlScreen$lambda$34($tick$delegate, OmegaScreensKt.OmegaControlScreen$lambda$33($tick$delegate) + 1);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$7$lambda$6(Context $ctx, MutableState $tick$delegate, boolean it) {
                                        OmegaControl.INSTANCE.setFlag($ctx, "auto_replan", it);
                                        OmegaScreensKt.OmegaControlScreen$lambda$34($tick$delegate, OmegaScreensKt.OmegaControlScreen$lambda$33($tick$delegate) + 1);
                                        return Unit.INSTANCE;
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer, int $changed) {
                                    ComposerKt.sourceInformation($composer, "C233@12302L577,233@12292L587:OmegaScreens.kt#ekthvz");
                                    if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1840647272, $changed, -1, "com.omegabot.ui.OmegaControlScreen.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:233)");
                                        }
                                        OmegaScreensKt.key(Integer.valueOf(OmegaScreensKt.OmegaControlScreen$lambda$33($tick$delegate)), ComposableLambdaKt.rememberComposableLambda(2128373963, true, new AnonymousClass1($ctx, $tick$delegate), $composer, 54), $composer, 48);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer.skipToGroupEnd();
                                }
                            }));
                            LazyListScope.item$default(OmegaPage, null, null, ComposableSingletons$OmegaScreensKt.INSTANCE.m9081getLambda7$app_githubDebug(), 3, null);
                            card(OmegaPage, ComposableLambdaKt.composableLambdaInstance(2089611471, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaControlScreen$1$1$4

                                /* JADX INFO: renamed from: com.omegabot.ui.OmegaScreensKt$OmegaControlScreen$1$1$4$1, reason: invalid class name */
                                /* JADX INFO: compiled from: OmegaScreens.kt */
                                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                                    final /* synthetic */ Context $ctx;
                                    final /* synthetic */ MutableState<Integer> $tick$delegate;

                                    AnonymousClass1(Context context, MutableState<Integer> mutableState) {
                                        this.$ctx = context;
                                        this.$tick$delegate = mutableState;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                        invoke(composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer, int $changed) {
                                        ComposerKt.sourceInformation($composer, "C*245@13243L46,245@13291L46,245@13201L136:OmegaScreens.kt#ekthvz");
                                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                                            $composer.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1906907838, $changed, -1, "com.omegabot.ui.OmegaControlScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:243)");
                                        }
                                        Iterable $this$forEach$iv = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("parallel", "并行虚拟屏数"), TuplesKt.to("steps", "单任务步数"), TuplesKt.to("minutes", "单任务时长(分)")});
                                        final Context context = this.$ctx;
                                        final MutableState<Integer> mutableState = this.$tick$delegate;
                                        for (Object element$iv : $this$forEach$iv) {
                                            Pair pair = (Pair) element$iv;
                                            final String k = (String) pair.component1();
                                            String l = (String) pair.component2();
                                            final int v = OmegaControl.INSTANCE.cap(context, k);
                                            String strValueOf = v == 0 ? "不限" : String.valueOf(v);
                                            $composer.startReplaceGroup(700634928);
                                            ComposerKt.sourceInformation($composer, "CC(remember):OmegaScreens.kt#9igjgp");
                                            boolean invalid$iv = $composer.changedInstance(context) | $composer.changed(k) | $composer.changed(v);
                                            Object value$iv = $composer.rememberedValue();
                                            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                                                value$iv = 
                                                /*  JADX ERROR: Method code generation error
                                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00c3: CONSTRUCTOR (r0v13 'value$iv' java.lang.Object) = 
                                                      (r10v0 'context' android.content.Context A[DONT_INLINE])
                                                      (r6v1 'k' java.lang.String A[D('k' java.lang.String), DONT_INLINE])
                                                      (r5v0 'v' int A[D('v' int), DONT_INLINE])
                                                      (r11v0 'mutableState' androidx.compose.runtime.MutableState<java.lang.Integer> A[DONT_INLINE])
                                                     A[MD:(android.content.Context, java.lang.String, int, androidx.compose.runtime.MutableState):void (m)] call: com.omegabot.ui.OmegaScreensKt$OmegaControlScreen$1$1$4$1$$ExternalSyntheticLambda0.<init>(android.content.Context, java.lang.String, int, androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.omegabot.ui.OmegaScreensKt$OmegaControlScreen$1$1$4.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes30.dex
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:207)
                                                    	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.omegabot.ui.OmegaScreensKt$OmegaControlScreen$1$1$4$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                    	... 31 more
                                                    */
                                                /*
                                                    Method dump skipped, instruction units count: 308
                                                    To view this dump add '--comments-level debug' option
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: com.omegabot.ui.OmegaScreensKt$OmegaControlScreen$1$1$4.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$4$lambda$1$lambda$0(Context $ctx, String $k, int $v, MutableState $tick$delegate) {
                                                OmegaControl.INSTANCE.setCap($ctx, $k, $v - 1);
                                                OmegaScreensKt.OmegaControlScreen$lambda$34($tick$delegate, OmegaScreensKt.OmegaControlScreen$lambda$33($tick$delegate) + 1);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$4$lambda$3$lambda$2(Context $ctx, String $k, int $v, MutableState $tick$delegate) {
                                                OmegaControl.INSTANCE.setCap($ctx, $k, $v + 1);
                                                OmegaScreensKt.OmegaControlScreen$lambda$34($tick$delegate, OmegaScreensKt.OmegaControlScreen$lambda$33($tick$delegate) + 1);
                                                return Unit.INSTANCE;
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                            invoke(composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer $composer, int $changed) {
                                            ComposerKt.sourceInformation($composer, "C242@13014L355,242@13004L365:OmegaScreens.kt#ekthvz");
                                            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(2089611471, $changed, -1, "com.omegabot.ui.OmegaControlScreen.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:242)");
                                                }
                                                OmegaScreensKt.key(Integer.valueOf(OmegaScreensKt.OmegaControlScreen$lambda$33($tick$delegate)), ComposableLambdaKt.rememberComposableLambda(-1906907838, true, new AnonymousClass1($ctx, $tick$delegate), $composer, 54), $composer, 48);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer.skipToGroupEnd();
                                        }
                                    }));
                                    LazyListScope.item$default(OmegaPage, null, null, ComposableSingletons$OmegaScreensKt.INSTANCE.m9082getLambda8$app_githubDebug(), 3, null);
                                    card(OmegaPage, ComposableLambdaKt.composableLambdaInstance(2124435408, true, new OmegaScreensKt$OmegaControlScreen$1$1$5($s, $scope, $ctx, $grants$delegate)));
                                    LazyListScope.item$default(OmegaPage, null, null, ComposableLambdaKt.composableLambdaInstance(-173226760, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaControlScreen$1$1$6
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                            invoke(lazyItemScope, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                                            Intrinsics.checkNotNullParameter(item, "$this$item");
                                            ComposerKt.sourceInformation($composer, "C272@15196L116:OmegaScreens.kt#ekthvz");
                                            if (($changed & 17) == 16 && $composer.getSkipping()) {
                                                $composer.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-173226760, $changed, -1, "com.omegabot.ui.OmegaControlScreen.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:272)");
                                            }
                                            TextKt.m3225Text4IGK_g("图片/滑块验证码始终交给你处理，Omega 不会尝试破解。", PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 54, 0, 65528);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }), 3, null);
                                    LazyListScope.item$default(OmegaPage, null, null, ComposableLambdaKt.composableLambdaInstance(-138402823, true, new OmegaScreensKt$OmegaControlScreen$1$1$7($ctx)), 3, null);
                                    return Unit.INSTANCE;
                                }

                                public static final void OmegaMagpieScreen(final Function0<Unit> onBack, Composer $composer, final int $changed) {
                                    Intrinsics.checkNotNullParameter(onBack, "onBack");
                                    Composer $composer2 = $composer.startRestartGroup(-502473365);
                                    ComposerKt.sourceInformation($composer2, "C(OmegaMagpieScreen)285@15669L7,286@15704L7,287@15728L24,288@15768L49,289@15833L31,290@15882L48,291@15949L54,292@16020L34,293@16072L42,294@16150L2931,294@16119L2962:OmegaScreens.kt#ekthvz");
                                    int $dirty = $changed;
                                    if (($changed & 6) == 0) {
                                        $dirty |= $composer2.changedInstance(onBack) ? 4 : 2;
                                    }
                                    int $dirty2 = $dirty;
                                    if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
                                        $composer2.skipToGroupEnd();
                                    } else {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-502473365, $dirty2, -1, "com.omegabot.ui.OmegaMagpieScreen (OmegaScreens.kt:284)");
                                        }
                                        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume = $composer2.consume(localContext);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        final Context ctx = (Context) objConsume;
                                        ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
                                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume2 = $composer2.consume(localOmegaSkin);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        final OmegaSkin s = (OmegaSkin) objConsume2;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
                                        ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
                                        Object it$iv$iv = $composer2.rememberedValue();
                                        if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                                            Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                                            $composer2.updateRememberedValue(value$iv$iv);
                                            it$iv$iv = value$iv$iv;
                                        }
                                        final CoroutineScope scope = (CoroutineScope) it$iv$iv;
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        $composer2.startReplaceGroup(1518279192);
                                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                        Object it$iv = $composer2.rememberedValue();
                                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                                            Object objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Magpie.INSTANCE.savedUrl(ctx), null, 2, null);
                                            $composer2.updateRememberedValue(objMutableStateOf$default);
                                            it$iv = objMutableStateOf$default;
                                        }
                                        final MutableState url$delegate = (MutableState) it$iv;
                                        $composer2.endReplaceGroup();
                                        $composer2.startReplaceGroup(1518281254);
                                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                        Object it$iv2 = $composer2.rememberedValue();
                                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                            Object objMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                                            $composer2.updateRememberedValue(objMutableStateOf$default2);
                                            it$iv2 = objMutableStateOf$default2;
                                        }
                                        final MutableState key$delegate = (MutableState) it$iv2;
                                        $composer2.endReplaceGroup();
                                        $composer2.startReplaceGroup(1518282839);
                                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                        Object it$iv3 = $composer2.rememberedValue();
                                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                                            Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                                            $composer2.updateRememberedValue(value$iv);
                                            it$iv3 = value$iv;
                                        }
                                        final MutableState hello$delegate = (MutableState) it$iv3;
                                        $composer2.endReplaceGroup();
                                        $composer2.startReplaceGroup(1518284989);
                                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                        Object it$iv4 = $composer2.rememberedValue();
                                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                                            Object objMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                                            $composer2.updateRememberedValue(objMutableStateOf$default3);
                                            it$iv4 = objMutableStateOf$default3;
                                        }
                                        final MutableState models$delegate = (MutableState) it$iv4;
                                        $composer2.endReplaceGroup();
                                        $composer2.startReplaceGroup(1518287241);
                                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                        Object it$iv5 = $composer2.rememberedValue();
                                        if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                                            Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                            $composer2.updateRememberedValue(value$iv2);
                                            it$iv5 = value$iv2;
                                        }
                                        final MutableState busy$delegate = (MutableState) it$iv5;
                                        $composer2.endReplaceGroup();
                                        $composer2.startReplaceGroup(1518288913);
                                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                        Object it$iv6 = $composer2.rememberedValue();
                                        if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                                            Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                                            $composer2.updateRememberedValue(value$iv3);
                                            it$iv6 = value$iv3;
                                        }
                                        final MutableState saved$delegate = (MutableState) it$iv6;
                                        $composer2.endReplaceGroup();
                                        $composer2.startReplaceGroup(1518294298);
                                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                        boolean invalid$iv = $composer2.changed(s) | $composer2.changedInstance(scope) | $composer2.changedInstance(ctx);
                                        Object it$iv7 = $composer2.rememberedValue();
                                        if (invalid$iv || it$iv7 == Composer.INSTANCE.getEmpty()) {
                                            Object value$iv4 = new Function1() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda3
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return OmegaScreensKt.OmegaMagpieScreen$lambda$64$lambda$63(s, url$delegate, key$delegate, scope, ctx, busy$delegate, hello$delegate, models$delegate, saved$delegate, (LazyListScope) obj);
                                                }
                                            };
                                            $composer2.updateRememberedValue(value$iv4);
                                            it$iv7 = value$iv4;
                                        }
                                        $composer2.endReplaceGroup();
                                        OmegaPage("magpie 网关", onBack, null, (Function1) it$iv7, $composer2, (($dirty2 << 3) & 112) | 6, 4);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                    if (scopeUpdateScopeEndRestartGroup != null) {
                                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda4
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return OmegaScreensKt.OmegaMagpieScreen$lambda$65(onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                            }
                                        });
                                    }
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final String OmegaMagpieScreen$lambda$42(MutableState<String> mutableState) {
                                    MutableState<String> $this$getValue$iv = mutableState;
                                    return $this$getValue$iv.getValue();
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final String OmegaMagpieScreen$lambda$45(MutableState<String> mutableState) {
                                    MutableState<String> $this$getValue$iv = mutableState;
                                    return $this$getValue$iv.getValue();
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Magpie.Hello OmegaMagpieScreen$lambda$48(MutableState<Magpie.Hello> mutableState) {
                                    MutableState<Magpie.Hello> $this$getValue$iv = mutableState;
                                    return $this$getValue$iv.getValue();
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final List<String> OmegaMagpieScreen$lambda$51(MutableState<List<String>> mutableState) {
                                    MutableState<List<String>> $this$getValue$iv = mutableState;
                                    return $this$getValue$iv.getValue();
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final boolean OmegaMagpieScreen$lambda$54(MutableState<Boolean> mutableState) {
                                    MutableState<Boolean> $this$getValue$iv = mutableState;
                                    return $this$getValue$iv.getValue().booleanValue();
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final void OmegaMagpieScreen$lambda$55(MutableState<Boolean> mutableState, boolean z) {
                                    mutableState.setValue(Boolean.valueOf(z));
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final String OmegaMagpieScreen$lambda$57(MutableState<String> mutableState) {
                                    MutableState<String> $this$getValue$iv = mutableState;
                                    return $this$getValue$iv.getValue();
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit OmegaMagpieScreen$lambda$64$lambda$63(final OmegaSkin $s, MutableState $url$delegate, MutableState $key$delegate, CoroutineScope $scope, final Context $ctx, MutableState $busy$delegate, MutableState $hello$delegate, final MutableState $models$delegate, MutableState $saved$delegate, LazyListScope OmegaPage) {
                                    Intrinsics.checkNotNullParameter(OmegaPage, "$this$OmegaPage");
                                    LazyListScope.item$default(OmegaPage, null, null, ComposableLambdaKt.composableLambdaInstance(284994552, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaMagpieScreen$1$1$1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                            invoke(lazyItemScope, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                                            Intrinsics.checkNotNullParameter(item, "$this$item");
                                            ComposerKt.sourceInformation($composer, "C296@16179L246:OmegaScreens.kt#ekthvz");
                                            if (($changed & 17) == 16 && $composer.getSkipping()) {
                                                $composer.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(284994552, $changed, -1, "com.omegabot.ui.OmegaMagpieScreen.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:296)");
                                            }
                                            TextKt.m3225Text4IGK_g("magpie（github.com/yetone/magpie）是本地/VPS 模型网关，兼容 OpenAI / Anthropic / Gemini 协议。手机上用 Termux 运行时保持默认地址；也可以填 VPS 地址。", PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(6)), $s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 54, 0, 65528);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }), 3, null);
                                    card(OmegaPage, ComposableLambdaKt.composableLambdaInstance(1177055900, true, new OmegaScreensKt$OmegaMagpieScreen$1$1$2($url$delegate, $key$delegate, $s, $scope, $ctx, $busy$delegate, $hello$delegate, $models$delegate, $saved$delegate)));
                                    if (!OmegaMagpieScreen$lambda$51($models$delegate).isEmpty()) {
                                        LazyListScope.item$default(OmegaPage, null, null, ComposableSingletons$OmegaScreensKt.INSTANCE.m9083getLambda9$app_githubDebug(), 3, null);
                                        final List<String> listOmegaMagpieScreen$lambda$51 = OmegaMagpieScreen$lambda$51($models$delegate);
                                        final Function2 key$iv = new Function2() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda9
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return OmegaScreensKt.OmegaMagpieScreen$lambda$64$lambda$63$lambda$59(((Integer) obj).intValue(), (String) obj2);
                                            }
                                        };
                                        OmegaPage.items(listOmegaMagpieScreen$lambda$51.size(), new Function1<Integer, Object>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaMagpieScreen$lambda$64$lambda$63$$inlined$itemsIndexed$default$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                                return invoke(num.intValue());
                                            }

                                            public final Object invoke(int index) {
                                                return key$iv.invoke(Integer.valueOf(index), listOmegaMagpieScreen$lambda$51.get(index));
                                            }
                                        }, new Function1<Integer, Object>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaMagpieScreen$lambda$64$lambda$63$$inlined$itemsIndexed$default$2
                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                                return invoke(num.intValue());
                                            }

                                            public final Object invoke(int index) {
                                                listOmegaMagpieScreen$lambda$51.get(index);
                                                return null;
                                            }
                                        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaMagpieScreen$lambda$64$lambda$63$$inlined$itemsIndexed$default$3
                                            @Override // kotlin.jvm.functions.Function4
                                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                                                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                                                ComposerKt.sourceInformation($composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                                                int $dirty = $changed;
                                                if (($changed & 6) == 0) {
                                                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                                                }
                                                if (($changed & 48) == 0) {
                                                    $dirty |= $composer.changed(it) ? 32 : 16;
                                                }
                                                boolean z = true;
                                                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                                                    $composer.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(2039820996, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                                                }
                                                int $changed2 = ($dirty & 14) | ($dirty & 112);
                                                final String m = (String) listOmegaMagpieScreen$lambda$51.get(it);
                                                $composer.startReplaceGroup(953405531);
                                                ComposerKt.sourceInformation($composer, "C*327@18682L96,327@18631L420:OmegaScreens.kt#ekthvz");
                                                boolean sel = Intrinsics.areEqual(OmegaControl.INSTANCE.proactiveModel($ctx), m);
                                                Modifier modifierStaggerIn$default = OmegaMotionKt.staggerIn$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), it, null, 2, null);
                                                $composer.startReplaceGroup(-1077620348);
                                                ComposerKt.sourceInformation($composer, "CC(remember):OmegaScreens.kt#9igjgp");
                                                boolean zChangedInstance = $composer.changedInstance($ctx);
                                                if (((($changed2 & 896) ^ 384) <= 256 || !$composer.changed(m)) && ($changed2 & 384) != 256) {
                                                    z = false;
                                                }
                                                boolean invalid$iv = zChangedInstance | z;
                                                Object it$iv = $composer.rememberedValue();
                                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                                    final Context context = $ctx;
                                                    final MutableState mutableState = $models$delegate;
                                                    Object value$iv = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaMagpieScreen$1$1$4$1$1
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public /* bridge */ /* synthetic */ Unit invoke() {
                                                            invoke2();
                                                            return Unit.INSTANCE;
                                                        }

                                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                        public final void invoke2() {
                                                            OmegaControl.INSTANCE.p(context).edit().putString("proactive_model", m).apply();
                                                            mutableState.setValue(CollectionsKt.toList(OmegaScreensKt.OmegaMagpieScreen$lambda$51(mutableState)));
                                                        }
                                                    };
                                                    $composer.updateRememberedValue(value$iv);
                                                    it$iv = value$iv;
                                                }
                                                $composer.endReplaceGroup();
                                                Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(modifierStaggerIn$default, false, false, (Function0) it$iv, 3, null), Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(9));
                                                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                                                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                                int $changed$iv$iv = (0 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                if (!($composer.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer.startReusableNode();
                                                if ($composer.getInserting()) {
                                                    $composer.createNode(constructor);
                                                } else {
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
                                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                int i2 = ((0 >> 6) & 112) | 6;
                                                RowScope $this$OmegaMagpieScreen_u24lambda_u2464_u24lambda_u2463_u24lambda_u2462_u24lambda_u2461 = RowScopeInstance.INSTANCE;
                                                ComposerKt.sourceInformationMarkerStart($composer, -1032856282, "C328@18847L102:OmegaScreens.kt#ekthvz");
                                                TextStyle mono = OmegaType.INSTANCE.getMono();
                                                OmegaSkin omegaSkin = $s;
                                                TextKt.m3225Text4IGK_g(m, RowScope.weight$default($this$OmegaMagpieScreen_u24lambda_u2464_u24lambda_u2463_u24lambda_u2462_u24lambda_u2461, Modifier.INSTANCE, 1.0f, false, 2, null), sel ? omegaSkin.m9377getAccent0d7_KjU() : omegaSkin.m9386getInk30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, mono, $composer, ($changed2 >> 6) & 14, 0, 65528);
                                                $composer.startReplaceGroup(1767801186);
                                                ComposerKt.sourceInformation($composer, "329@18979L54");
                                                if (sel) {
                                                    TextKt.m3225Text4IGK_g("主动引擎", (Modifier) null, $s.m9377getAccent0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getMono(), $composer, 6, 0, 65530);
                                                }
                                                $composer.endReplaceGroup();
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                $composer.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                $composer.endReplaceGroup();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }));
                                    }
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Object OmegaMagpieScreen$lambda$64$lambda$63$lambda$59(int i, String m) {
                                    Intrinsics.checkNotNullParameter(m, "m");
                                    return m;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                /* JADX WARN: Code duplicated, block: B:49:0x02dc  */
                                public static final void Field(final String label, final String value, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
                                    Function0<ComposeUiNode> function0;
                                    Composer $composer2;
                                    Composer $composer3 = $composer.startRestartGroup(-1223804960);
                                    ComposerKt.sourceInformation($composer3, "C(Field)P(!1,2)338@19202L7,339@19214L474:OmegaScreens.kt#ekthvz");
                                    int $dirty = $changed;
                                    if (($changed & 6) == 0) {
                                        $dirty |= $composer3.changed(label) ? 4 : 2;
                                    }
                                    if (($changed & 48) == 0) {
                                        $dirty |= $composer3.changed(value) ? 32 : 16;
                                    }
                                    if (($changed & 384) == 0) {
                                        $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
                                    }
                                    int $dirty2 = $dirty;
                                    if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1223804960, $dirty2, -1, "com.omegabot.ui.Field (OmegaScreens.kt:337)");
                                        }
                                        ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
                                        ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume = $composer3.consume(localOmegaSkin);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        OmegaSkin s = (OmegaSkin) objConsume;
                                        Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8));
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                                        int $changed$iv$iv = (6 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer3.startReusableNode();
                                        if ($composer3.getInserting()) {
                                            $composer3.createNode(constructor);
                                        } else {
                                            $composer3.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                            function0 = constructor;
                                        } else {
                                            function0 = constructor;
                                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                            }
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i = ($changed$iv$iv$iv >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                            int i2 = ((6 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1197519805, "C340@19286L54,341@19349L29,342@19387L295:OmegaScreens.kt#ekthvz");
                                            $composer2 = $composer3;
                                            TextKt.m3225Text4IGK_g(label, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, $dirty2 & 14, 0, 65530);
                                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                                            TextStyle mono = OmegaType.INSTANCE.getMono();
                                            BasicTextFieldKt.BasicTextField(value, function1, PaddingKt.m835padding3ABfNKs(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), s.m9382getGlass0d7_KjU(), null, 2, null), Dp.m7946constructorimpl(12)), false, false, mono.m7406copyp1EtxEg((16777183 & 1) != 0 ? mono.spanStyle.m7321getColor0d7_KjU() : s.m9384getInk0d7_KjU(), (16777183 & 2) != 0 ? mono.spanStyle.getFontSize() : TextUnitKt.getSp(14), (16777183 & 4) != 0 ? mono.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? mono.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? mono.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? mono.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? mono.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? mono.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? mono.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? mono.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? mono.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? mono.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? mono.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? mono.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? mono.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? mono.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? mono.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? mono.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? mono.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? mono.platformStyle : null, (16777183 & 1048576) != 0 ? mono.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? mono.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? mono.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? mono.paragraphStyle.getTextMotion() : null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) new SolidColor(s.m9377getAccent0d7_KjU(), null), (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer3, (($dirty2 >> 3) & 14) | 100663296 | (($dirty2 >> 3) & 112), 0, 48856);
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
                                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i3 = ($changed$iv$iv$iv >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                        int i4 = ((6 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1197519805, "C340@19286L54,341@19349L29,342@19387L295:OmegaScreens.kt#ekthvz");
                                        $composer2 = $composer3;
                                        TextKt.m3225Text4IGK_g(label, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, $dirty2 & 14, 0, 65530);
                                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                                        TextStyle mono2 = OmegaType.INSTANCE.getMono();
                                        BasicTextFieldKt.BasicTextField(value, function1, PaddingKt.m835padding3ABfNKs(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), s.m9382getGlass0d7_KjU(), null, 2, null), Dp.m7946constructorimpl(12)), false, false, mono2.m7406copyp1EtxEg((16777183 & 1) != 0 ? mono2.spanStyle.m7321getColor0d7_KjU() : s.m9384getInk0d7_KjU(), (16777183 & 2) != 0 ? mono2.spanStyle.getFontSize() : TextUnitKt.getSp(14), (16777183 & 4) != 0 ? mono2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? mono2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? mono2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? mono2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? mono2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? mono2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? mono2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? mono2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? mono2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? mono2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? mono2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? mono2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? mono2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? mono2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? mono2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? mono2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? mono2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? mono2.platformStyle : null, (16777183 & 1048576) != 0 ? mono2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? mono2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? mono2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? mono2.paragraphStyle.getTextMotion() : null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) new SolidColor(s.m9377getAccent0d7_KjU(), null), (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer3, (($dirty2 >> 3) & 14) | 100663296 | (($dirty2 >> 3) & 112), 0, 48856);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        $composer2.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    } else {
                                        $composer3.skipToGroupEnd();
                                        $composer2 = $composer3;
                                    }
                                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                    if (scopeUpdateScopeEndRestartGroup != null) {
                                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return OmegaScreensKt.Field$lambda$67(label, value, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                            }
                                        });
                                    }
                                }

                                public static final void OmegaTasteScreen(final Function0<Unit> onBack, Composer $composer, final int $changed) {
                                    Intrinsics.checkNotNullParameter(onBack, "onBack");
                                    Composer $composer2 = $composer.startRestartGroup(1444831139);
                                    ComposerKt.sourceInformation($composer2, "C(OmegaTasteScreen)351@19836L7,352@19871L7,353@19895L49,354@19959L52,355@20027L42,356@20101L1133,356@20074L1160:OmegaScreens.kt#ekthvz");
                                    int $dirty = $changed;
                                    if (($changed & 6) == 0) {
                                        $dirty |= $composer2.changedInstance(onBack) ? 4 : 2;
                                    }
                                    int $dirty2 = $dirty;
                                    if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1444831139, $dirty2, -1, "com.omegabot.ui.OmegaTasteScreen (OmegaScreens.kt:350)");
                                        }
                                        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume = $composer2.consume(localContext);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        final Context ctx = (Context) objConsume;
                                        ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
                                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume2 = $composer2.consume(localOmegaSkin);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        final OmegaSkin s = (OmegaSkin) objConsume2;
                                        $composer2.startReplaceGroup(-487059726);
                                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                        Object it$iv = $composer2.rememberedValue();
                                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                                            Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(OmegaTaste.INSTANCE.load(ctx), null, 2, null);
                                            $composer2.updateRememberedValue(value$iv);
                                            it$iv = value$iv;
                                        }
                                        final MutableState text$delegate = (MutableState) it$iv;
                                        $composer2.endReplaceGroup();
                                        $composer2.startReplaceGroup(-487057675);
                                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                        Object it$iv2 = $composer2.rememberedValue();
                                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                            Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(OmegaTaste.INSTANCE.enabled(ctx)), null, 2, null);
                                            $composer2.updateRememberedValue(value$iv2);
                                            it$iv2 = value$iv2;
                                        }
                                        final MutableState on$delegate = (MutableState) it$iv2;
                                        $composer2.endReplaceGroup();
                                        $composer2.startReplaceGroup(-487055509);
                                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                        Object it$iv3 = $composer2.rememberedValue();
                                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                                            Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                                            $composer2.updateRememberedValue(value$iv3);
                                            it$iv3 = value$iv3;
                                        }
                                        final MutableState msg$delegate = (MutableState) it$iv3;
                                        $composer2.endReplaceGroup();
                                        $composer2.startReplaceGroup(-487052050);
                                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                        boolean invalid$iv = $composer2.changedInstance(ctx) | $composer2.changed(s);
                                        Object it$iv4 = $composer2.rememberedValue();
                                        if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                                            Object value$iv4 = new Function1() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda10
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return OmegaScreensKt.OmegaTasteScreen$lambda$79$lambda$78(ctx, on$delegate, s, text$delegate, msg$delegate, (LazyListScope) obj);
                                                }
                                            };
                                            $composer2.updateRememberedValue(value$iv4);
                                            it$iv4 = value$iv4;
                                        }
                                        $composer2.endReplaceGroup();
                                        OmegaPage("审美与表达", onBack, null, (Function1) it$iv4, $composer2, (($dirty2 << 3) & 112) | 6, 4);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    } else {
                                        $composer2.skipToGroupEnd();
                                    }
                                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                    if (scopeUpdateScopeEndRestartGroup != null) {
                                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda12
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return OmegaScreensKt.OmegaTasteScreen$lambda$80(onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                            }
                                        });
                                    }
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final String OmegaTasteScreen$lambda$69(MutableState<String> mutableState) {
                                    MutableState<String> $this$getValue$iv = mutableState;
                                    return $this$getValue$iv.getValue();
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final boolean OmegaTasteScreen$lambda$72(MutableState<Boolean> mutableState) {
                                    MutableState<Boolean> $this$getValue$iv = mutableState;
                                    return $this$getValue$iv.getValue().booleanValue();
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final void OmegaTasteScreen$lambda$73(MutableState<Boolean> mutableState, boolean z) {
                                    mutableState.setValue(Boolean.valueOf(z));
                                }

                                private static final String OmegaTasteScreen$lambda$75(MutableState<String> mutableState) {
                                    MutableState<String> $this$getValue$iv = mutableState;
                                    return $this$getValue$iv.getValue();
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit OmegaTasteScreen$lambda$79$lambda$78(Context $ctx, MutableState $on$delegate, final OmegaSkin $s, final MutableState $text$delegate, MutableState $msg$delegate, LazyListScope OmegaPage) {
                                    Intrinsics.checkNotNullParameter(OmegaPage, "$this$OmegaPage");
                                    card(OmegaPage, ComposableLambdaKt.composableLambdaInstance(1083367506, true, new OmegaScreensKt$OmegaTasteScreen$1$1$1($ctx, $on$delegate)));
                                    LazyListScope.item$default(OmegaPage, null, null, ComposableLambdaKt.composableLambdaInstance(1608780662, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaTasteScreen$1$1$2

                                        /* JADX INFO: renamed from: com.omegabot.ui.OmegaScreensKt$OmegaTasteScreen$1$1$2$1, reason: invalid class name */
                                        /* JADX INFO: compiled from: OmegaScreens.kt */
                                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                                            final /* synthetic */ OmegaSkin $s;
                                            final /* synthetic */ MutableState<String> $text$delegate;

                                            AnonymousClass1(OmegaSkin omegaSkin, MutableState<String> mutableState) {
                                                this.$s = omegaSkin;
                                                this.$text$delegate = mutableState;
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                invoke(composer, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$1$lambda$0(MutableState $text$delegate, String it) {
                                                Intrinsics.checkNotNullParameter(it, "it");
                                                $text$delegate.setValue(it);
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer $composer, int $changed) {
                                                ComposerKt.sourceInformation($composer, "C360@20353L13,360@20332L231:OmegaScreens.kt#ekthvz");
                                                if (($changed & 3) == 2 && $composer.getSkipping()) {
                                                    $composer.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1202671636, $changed, -1, "com.omegabot.ui.OmegaTasteScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:360)");
                                                }
                                                String strOmegaTasteScreen$lambda$69 = OmegaScreensKt.OmegaTasteScreen$lambda$69(this.$text$delegate);
                                                TextStyle body = OmegaType.INSTANCE.getBody();
                                                TextStyle textStyleM7406copyp1EtxEg = body.m7406copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m7321getColor0d7_KjU() : this.$s.m9384getInk0d7_KjU(), (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : TextUnitKt.getSp(14), (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null);
                                                SolidColor solidColor = new SolidColor(this.$s.m9377getAccent0d7_KjU(), null);
                                                Modifier modifierM835padding3ABfNKs = PaddingKt.m835padding3ABfNKs(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(320), 0.0f, 2, null), Dp.m7946constructorimpl(14));
                                                $composer.startReplaceGroup(2056684298);
                                                ComposerKt.sourceInformation($composer, "CC(remember):OmegaScreens.kt#9igjgp");
                                                final MutableState<String> mutableState = this.$text$delegate;
                                                Object it$iv = $composer.rememberedValue();
                                                if (it$iv == Composer.INSTANCE.getEmpty()) {
                                                    Object value$iv = 
                                                    /*  JADX ERROR: Method code generation error
                                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00c3: CONSTRUCTOR (r12v2 'value$iv' java.lang.Object) = (r5v4 'mutableState' androidx.compose.runtime.MutableState<java.lang.String> A[DONT_INLINE]) A[DECLARE_VAR, MD:(androidx.compose.runtime.MutableState):void (m)] (LINE:361) call: com.omegabot.ui.OmegaScreensKt$OmegaTasteScreen$1$1$2$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.omegabot.ui.OmegaScreensKt$OmegaTasteScreen$1$1$2.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes30.dex
                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.omegabot.ui.OmegaScreensKt$OmegaTasteScreen$1$1$2$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                        	... 25 more
                                                        */
                                                    /*
                                                        Method dump skipped, instruction units count: 254
                                                        To view this dump add '--comments-level debug' option
                                                    */
                                                    throw new UnsupportedOperationException("Method not decompiled: com.omegabot.ui.OmegaScreensKt$OmegaTasteScreen$1$1$2.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                                invoke(lazyItemScope, composer, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                                                Intrinsics.checkNotNullParameter(item, "$this$item");
                                                ComposerKt.sourceInformation($composer, "C359@20314L263,359@20264L313:OmegaScreens.kt#ekthvz");
                                                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(1608780662, $changed, -1, "com.omegabot.ui.OmegaTasteScreen.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:359)");
                                                    }
                                                    OmegaComponentsKt.GlassCard(SizeKt.fillMaxWidth$default(PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), 0.0f, 1, null), null, null, ComposableLambdaKt.rememberComposableLambda(1202671636, true, new AnonymousClass1($s, $text$delegate), $composer, 54), $composer, 3078, 6);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                $composer.skipToGroupEnd();
                                            }
                                        }), 3, null);
                                        LazyListScope.item$default(OmegaPage, null, null, ComposableLambdaKt.composableLambdaInstance(1589948781, true, new OmegaScreensKt$OmegaTasteScreen$1$1$3($s, $ctx, $text$delegate, $msg$delegate)), 3, null);
                                        final String m = OmegaTasteScreen$lambda$75($msg$delegate);
                                        if (m != null) {
                                            LazyListScope.item$default(OmegaPage, null, null, ComposableLambdaKt.composableLambdaInstance(359114326, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaTasteScreen$1$1$4$1
                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                                    invoke(lazyItemScope, composer, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                                                    Intrinsics.checkNotNullParameter(item, "$this$item");
                                                    ComposerKt.sourceInformation($composer, "C370@21138L86:OmegaScreens.kt#ekthvz");
                                                    if (($changed & 17) == 16 && $composer.getSkipping()) {
                                                        $composer.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(359114326, $changed, -1, "com.omegabot.ui.OmegaTasteScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:370)");
                                                    }
                                                    TextStyle mono = OmegaType.INSTANCE.getMono();
                                                    TextKt.m3225Text4IGK_g(m, PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $s.m9378getAccent20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, mono, $composer, 48, 0, 65528);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }), 3, null);
                                        }
                                        return Unit.INSTANCE;
                                    }

                                    public static final void OmegaPlanScreen(final String goal, final String planId, final Function0<Unit> onBack, final Function1<? super String, Unit> onOpenSession, Composer $composer, final int $changed) {
                                        PlanState planState;
                                        boolean z;
                                        boolean z2;
                                        Object element$iv;
                                        String id;
                                        PlanState state;
                                        List<PlanStep> steps;
                                        List<PlanStep> listEmptyList;
                                        Composer $composer2;
                                        Intrinsics.checkNotNullParameter(onBack, "onBack");
                                        Intrinsics.checkNotNullParameter(onOpenSession, "onOpenSession");
                                        Composer $composer3 = $composer.startRestartGroup(-1112147416);
                                        ComposerKt.sourceInformation($composer3, "C(OmegaPlanScreen)P(!1,3)378@21443L7,379@21478L7,380@21502L24,381@21563L16,382@21594L63,383@21678L34,384@21733L43,385@21802L164,385@21781L185,390@22031L108,393@22259L6136,393@22235L6160:OmegaScreens.kt#ekthvz");
                                        int $dirty = $changed;
                                        if (($changed & 6) == 0) {
                                            $dirty |= $composer3.changed(goal) ? 4 : 2;
                                        }
                                        if (($changed & 48) == 0) {
                                            $dirty |= $composer3.changed(planId) ? 32 : 16;
                                        }
                                        if (($changed & 384) == 0) {
                                            $dirty |= $composer3.changedInstance(onBack) ? 256 : 128;
                                        }
                                        if (($changed & 3072) == 0) {
                                            $dirty |= $composer3.changedInstance(onOpenSession) ? 2048 : 1024;
                                        }
                                        int $dirty2 = $dirty;
                                        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
                                            $composer3.skipToGroupEnd();
                                            $composer2 = $composer3;
                                        } else {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1112147416, $dirty2, -1, "com.omegabot.ui.OmegaPlanScreen (OmegaScreens.kt:377)");
                                            }
                                            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                                            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                            Object objConsume = $composer3.consume(localContext);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            final Context ctx = (Context) objConsume;
                                            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
                                            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                            Object objConsume2 = $composer3.consume(localOmegaSkin);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            final OmegaSkin s = (OmegaSkin) objConsume2;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
                                            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
                                            Object it$iv$iv = $composer3.rememberedValue();
                                            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                                                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                                                $composer3.updateRememberedValue(value$iv$iv);
                                                it$iv$iv = value$iv$iv;
                                            }
                                            final CoroutineScope scope = (CoroutineScope) it$iv$iv;
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            State plans$delegate = SnapshotStateKt.collectAsState(OmegaPlanner.INSTANCE.getPlans(), null, $composer3, 0, 1);
                                            $composer3.startReplaceGroup(329899702);
                                            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaScreens.kt#9igjgp");
                                            Object it$iv = $composer3.rememberedValue();
                                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default((planId == null || StringsKt.isBlank(planId)) ? null : planId, null, 2, null);
                                                $composer3.updateRememberedValue(value$iv);
                                                it$iv = value$iv;
                                            }
                                            final MutableState id$delegate = (MutableState) it$iv;
                                            $composer3.endReplaceGroup();
                                            $composer3.startReplaceGroup(329902361);
                                            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaScreens.kt#9igjgp");
                                            Object it$iv2 = $composer3.rememberedValue();
                                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                                $composer3.updateRememberedValue(value$iv2);
                                                it$iv2 = value$iv2;
                                            }
                                            final MutableState drafting$delegate = (MutableState) it$iv2;
                                            $composer3.endReplaceGroup();
                                            $composer3.startReplaceGroup(329904130);
                                            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaScreens.kt#9igjgp");
                                            Object it$iv3 = $composer3.rememberedValue();
                                            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                                                planState = null;
                                                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(goal == null ? "" : goal, null, 2, null);
                                                $composer3.updateRememberedValue(value$iv3);
                                                it$iv3 = value$iv3;
                                            } else {
                                                planState = null;
                                            }
                                            final MutableState goalText$delegate = (MutableState) it$iv3;
                                            $composer3.endReplaceGroup();
                                            Unit unit = Unit.INSTANCE;
                                            $composer3.startReplaceGroup(329906459);
                                            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaScreens.kt#9igjgp");
                                            boolean invalid$iv = $composer3.changedInstance(ctx) | (($dirty2 & 14) == 4);
                                            Object value$iv4 = $composer3.rememberedValue();
                                            if (invalid$iv || value$iv4 == Composer.INSTANCE.getEmpty()) {
                                                z = true;
                                                z2 = false;
                                                value$iv4 = new OmegaScreensKt$OmegaPlanScreen$1$1(ctx, goal, id$delegate, drafting$delegate, null);
                                                $composer3.updateRememberedValue(value$iv4);
                                            } else {
                                                z = true;
                                                z2 = false;
                                            }
                                            $composer3.endReplaceGroup();
                                            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv4, $composer3, 6);
                                            Iterable $this$firstOrNull$iv = OmegaPlanScreen$lambda$81(plans$delegate);
                                            Iterator it = $this$firstOrNull$iv.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    element$iv = planState;
                                                    break;
                                                }
                                                element$iv = it.next();
                                                Plan it2 = (Plan) element$iv;
                                                Iterable $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                                                if (Intrinsics.areEqual(it2.getId(), OmegaPlanScreen$lambda$84(id$delegate))) {
                                                    break;
                                                } else {
                                                    $this$firstOrNull$iv = $this$firstOrNull$iv2;
                                                }
                                            }
                                            final Plan plan = (Plan) element$iv;
                                            if (plan != null) {
                                                id = plan.getId();
                                            }
                                            if (plan != null) {
                                                id = planState;
                                                state = plan.getState();
                                            } else {
                                                id = planState;
                                                state = planState;
                                            }
                                            $composer3.startReplaceGroup(329913731);
                                            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaScreens.kt#9igjgp");
                                            boolean invalid$iv2 = $composer3.changed(state) | $composer3.changed(id);
                                            Object it$iv4 = $composer3.rememberedValue();
                                            if (invalid$iv2 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                                                SnapshotStateList $this$OmegaPlanScreen_u24lambda_u2496_u24lambda_u2495 = SnapshotStateKt.mutableStateListOf();
                                                if (plan != null && (steps = plan.getSteps()) != null) {
                                                    $this$OmegaPlanScreen_u24lambda_u2496_u24lambda_u2495.addAll(steps);
                                                }
                                                $composer3.updateRememberedValue($this$OmegaPlanScreen_u24lambda_u2496_u24lambda_u2495);
                                                it$iv4 = $this$OmegaPlanScreen_u24lambda_u2496_u24lambda_u2495;
                                            }
                                            final SnapshotStateList edit = (SnapshotStateList) it$iv4;
                                            $composer3.endReplaceGroup();
                                            if (plan == null || (listEmptyList = plan.getSteps()) == null) {
                                                listEmptyList = CollectionsKt.emptyList();
                                            }
                                            final boolean editing = (plan != null ? plan.getState() : planState) == PlanState.DRAFT ? z : z2;
                                            $composer3.startReplaceGroup(329927055);
                                            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaScreens.kt#9igjgp");
                                            boolean invalid$iv3 = $composer3.changedInstance(plan) | $composer3.changedInstance(scope) | $composer3.changedInstance(ctx) | $composer3.changed(s) | $composer3.changedInstance(listEmptyList) | $composer3.changed(editing) | $composer3.changed(edit) | (($dirty2 & 7168) == 2048 ? z : z2);
                                            Object it$iv5 = $composer3.rememberedValue();
                                            if (invalid$iv3 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                                                final List<PlanStep> list = listEmptyList;
                                                Object value$iv5 = new Function1() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda0
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return OmegaScreensKt.OmegaPlanScreen$lambda$101$lambda$100(plan, editing, edit, list, drafting$delegate, goalText$delegate, scope, ctx, id$delegate, s, onOpenSession, (LazyListScope) obj);
                                                    }
                                                };
                                                $composer3.updateRememberedValue(value$iv5);
                                                it$iv5 = value$iv5;
                                            }
                                            $composer3.endReplaceGroup();
                                            $composer2 = $composer3;
                                            OmegaPage("计划", onBack, null, (Function1) it$iv5, $composer3, (($dirty2 >> 3) & 112) | 6, 4);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                        if (scopeUpdateScopeEndRestartGroup != null) {
                                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda11
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return OmegaScreensKt.OmegaPlanScreen$lambda$102(goal, planId, onBack, onOpenSession, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                                }
                                            });
                                        }
                                    }

                                    private static final List<Plan> OmegaPlanScreen$lambda$81(State<? extends List<Plan>> state) {
                                        Object thisObj$iv = state.getValue();
                                        return (List) thisObj$iv;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final String OmegaPlanScreen$lambda$84(MutableState<String> mutableState) {
                                        MutableState<String> $this$getValue$iv = mutableState;
                                        return $this$getValue$iv.getValue();
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final boolean OmegaPlanScreen$lambda$87(MutableState<Boolean> mutableState) {
                                        MutableState<Boolean> $this$getValue$iv = mutableState;
                                        return $this$getValue$iv.getValue().booleanValue();
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final void OmegaPlanScreen$lambda$88(MutableState<Boolean> mutableState, boolean z) {
                                        mutableState.setValue(Boolean.valueOf(z));
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final String OmegaPlanScreen$lambda$90(MutableState<String> mutableState) {
                                        MutableState<String> $this$getValue$iv = mutableState;
                                        return $this$getValue$iv.getValue();
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit OmegaPlanScreen$lambda$101$lambda$100(final Plan $plan, final boolean $editing, final SnapshotStateList $edit, final List $live, final MutableState $drafting$delegate, final MutableState $goalText$delegate, final CoroutineScope $scope, final Context $ctx, final MutableState $id$delegate, final OmegaSkin $s, final Function1 $onOpenSession, LazyListScope OmegaPage) {
                                        Intrinsics.checkNotNullParameter(OmegaPage, "$this$OmegaPage");
                                        if ($plan == null) {
                                            LazyListScope.item$default(OmegaPage, null, null, ComposableLambdaKt.composableLambdaInstance(45399418, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$1

                                                /* JADX INFO: renamed from: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$1$1, reason: invalid class name */
                                                /* JADX INFO: compiled from: OmegaScreens.kt */
                                                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                                                    final /* synthetic */ Context $ctx;
                                                    final /* synthetic */ MutableState<Boolean> $drafting$delegate;
                                                    final /* synthetic */ MutableState<String> $goalText$delegate;
                                                    final /* synthetic */ MutableState<String> $id$delegate;
                                                    final /* synthetic */ CoroutineScope $scope;

                                                    AnonymousClass1(MutableState<Boolean> mutableState, MutableState<String> mutableState2, CoroutineScope coroutineScope, Context context, MutableState<String> mutableState3) {
                                                        this.$drafting$delegate = mutableState;
                                                        this.$goalText$delegate = mutableState2;
                                                        this.$scope = coroutineScope;
                                                        this.$ctx = context;
                                                        this.$id$delegate = mutableState3;
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                        invoke(composer, num.intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(Composer $composer, int $changed) {
                                                        Function0<ComposeUiNode> function0;
                                                        ComposerKt.sourceInformation($composer, "C397@22396L611:OmegaScreens.kt#ekthvz");
                                                        if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(-1443036004, $changed, -1, "com.omegabot.ui.OmegaPlanScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:397)");
                                                            }
                                                            Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14));
                                                            final MutableState<Boolean> mutableState = this.$drafting$delegate;
                                                            final MutableState<String> mutableState2 = this.$goalText$delegate;
                                                            final CoroutineScope coroutineScope = this.$scope;
                                                            final Context context = this.$ctx;
                                                            final MutableState<String> mutableState3 = this.$id$delegate;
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
                                                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                            if (!($composer.getApplier() instanceof Applier)) {
                                                                ComposablesKt.invalidApplier();
                                                            }
                                                            $composer.startReusableNode();
                                                            if ($composer.getInserting()) {
                                                                $composer.createNode(constructor);
                                                            } else {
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
                                                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                                            int i2 = ((6 >> 6) & 112) | 6;
                                                            $composer.startReplaceGroup(1823817758);
                                                            ComposerKt.sourceInformation($composer, "C399@22583L17,399@22561L39,400@22625L360:OmegaScreens.kt#ekthvz");
                                                            $composer.startReplaceGroup(-1880830268);
                                                            ComposerKt.sourceInformation($composer, "398@22470L49");
                                                            if (OmegaScreensKt.OmegaPlanScreen$lambda$87(mutableState)) {
                                                                OmegaComponentsKt.ThoughtStream("正在拆解目标…", SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, $composer, 54, 4);
                                                                $composer.endReplaceGroup();
                                                                $composer.endReplaceGroup();
                                                            } else {
                                                                $composer.endReplaceGroup();
                                                                String strOmegaPlanScreen$lambda$90 = OmegaScreensKt.OmegaPlanScreen$lambda$90(mutableState2);
                                                                $composer.startReplaceGroup(-1880826205);
                                                                ComposerKt.sourceInformation($composer, "CC(remember):OmegaScreens.kt#9igjgp");
                                                                Object value$iv = $composer.rememberedValue();
                                                                if (value$iv == Composer.INSTANCE.getEmpty()) {
                                                                    value$iv = 
                                                                    /*  JADX ERROR: Method code generation error
                                                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01bf: CONSTRUCTOR (r10v8 'value$iv' java.lang.Object) = (r8v0 'mutableState2' androidx.compose.runtime.MutableState<java.lang.String> A[DONT_INLINE]) A[MD:(androidx.compose.runtime.MutableState):void (m)] call: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$1$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$1.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes30.dex
                                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$1$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                                        	... 35 more
                                                                        */
                                                                    /*
                                                                        Method dump skipped, instruction units count: 927
                                                                        To view this dump add '--comments-level debug' option
                                                                    */
                                                                    throw new UnsupportedOperationException("Method not decompiled: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$1.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                                                }

                                                                /* JADX INFO: Access modifiers changed from: private */
                                                                public static final Unit invoke$lambda$5$lambda$1$lambda$0(MutableState $goalText$delegate, String it) {
                                                                    Intrinsics.checkNotNullParameter(it, "it");
                                                                    $goalText$delegate.setValue(it);
                                                                    return Unit.INSTANCE;
                                                                }

                                                                /* JADX INFO: Access modifiers changed from: private */
                                                                public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(CoroutineScope $scope, MutableState $drafting$delegate, Context $ctx, MutableState $goalText$delegate, MutableState $id$delegate) {
                                                                    OmegaScreensKt.OmegaPlanScreen$lambda$88($drafting$delegate, true);
                                                                    BuildersKt__Builders_commonKt.launch$default($scope, null, null, new OmegaScreensKt$OmegaPlanScreen$2$1$1$1$1$2$1$1$1($ctx, $goalText$delegate, $id$delegate, $drafting$delegate, null), 3, null);
                                                                    return Unit.INSTANCE;
                                                                }
                                                            }

                                                            @Override // kotlin.jvm.functions.Function3
                                                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                                                invoke(lazyItemScope, composer, num.intValue());
                                                                return Unit.INSTANCE;
                                                            }

                                                            public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                                                                Intrinsics.checkNotNullParameter(item, "$this$item");
                                                                ComposerKt.sourceInformation($composer, "C396@22374L651,396@22324L701:OmegaScreens.kt#ekthvz");
                                                                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                        ComposerKt.traceEventStart(45399418, $changed, -1, "com.omegabot.ui.OmegaPlanScreen.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:396)");
                                                                    }
                                                                    OmegaComponentsKt.GlassCard(SizeKt.fillMaxWidth$default(PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), 0.0f, 1, null), null, null, ComposableLambdaKt.rememberComposableLambda(-1443036004, true, new AnonymousClass1($drafting$delegate, $goalText$delegate, $scope, $ctx, $id$delegate), $composer, 54), $composer, 3078, 6);
                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                        ComposerKt.traceEventEnd();
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                $composer.skipToGroupEnd();
                                                            }
                                                        }), 3, null);
                                                        return Unit.INSTANCE;
                                                    }
                                                    LazyListScope.item$default(OmegaPage, null, null, ComposableLambdaKt.composableLambdaInstance(1174974709, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$2
                                                        @Override // kotlin.jvm.functions.Function3
                                                        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                                            invoke(lazyItemScope, composer, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                                                            Function0<ComposeUiNode> function0;
                                                            Function0<ComposeUiNode> function1;
                                                            Intrinsics.checkNotNullParameter(item, "$this$item");
                                                            ComposerKt.sourceInformation($composer, "C411@23106L682:OmegaScreens.kt#ekthvz");
                                                            if (($changed & 17) == 16 && $composer.getSkipping()) {
                                                                $composer.skipToGroupEnd();
                                                                return;
                                                            }
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(1174974709, $changed, -1, "com.omegabot.ui.OmegaPlanScreen.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:411)");
                                                            }
                                                            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(4));
                                                            Plan plan = $plan;
                                                            OmegaSkin omegaSkin = $s;
                                                            List<PlanStep> list = $live;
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
                                                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                                            int i2 = ((6 >> 6) & 112) | 6;
                                                            ComposerKt.sourceInformationMarkerStart($composer, 1653815588, "C412@23186L55,413@23258L388:OmegaScreens.kt#ekthvz");
                                                            TextKt.m3225Text4IGK_g(plan.getGoal(), (Modifier) null, omegaSkin.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getTitle(), $composer, 0, 0, 65530);
                                                            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                                                            Modifier modifier$iv$iv = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(6), 0.0f, 0.0f, 13, null);
                                                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                                                            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                                            int $changed$iv$iv2 = (54 << 3) & 112;
                                                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                                            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                                                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                                                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                            if (!($composer.getApplier() instanceof Applier)) {
                                                                ComposablesKt.invalidApplier();
                                                            }
                                                            $composer.startReusableNode();
                                                            if ($composer.getInserting()) {
                                                                function1 = constructor2;
                                                                $composer.createNode(function1);
                                                            } else {
                                                                function1 = constructor2;
                                                                $composer.useNode();
                                                            }
                                                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                                            }
                                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                                            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                                            int i4 = ((54 >> 6) & 112) | 6;
                                                            ComposerKt.sourceInformationMarkerStart($composer, 1824724694, "C414@23377L41,415@23439L31,416@23491L54,417@23566L62:OmegaScreens.kt#ekthvz");
                                                            OmegaComponentsKt.TelemetryChip(OmegaScreensKt.planStateLabel(plan.getState()), null, $composer, 0, 2);
                                                            OmegaComponentsKt.TelemetryChip(list.size() + " 步", null, $composer, 0, 2);
                                                            Iterator<T> it = list.iterator();
                                                            int estimateMin = 0;
                                                            while (it.hasNext()) {
                                                                estimateMin += ((PlanStep) it.next()).getEstimateMin();
                                                            }
                                                            OmegaComponentsKt.TelemetryChip("约 " + estimateMin + " 分钟", null, $composer, 0, 2);
                                                            List<PlanStep> $this$map$iv = list;
                                                            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                                            for (Object item$iv$iv : $this$map$iv) {
                                                                destination$iv$iv.add(Integer.valueOf(((PlanStep) item$iv$iv).getDisplay()));
                                                            }
                                                            OmegaComponentsKt.TelemetryChip(CollectionsKt.distinct((List) destination$iv$iv).size() + " 块屏", null, $composer, 0, 2);
                                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                                            $composer.endNode();
                                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                                            String it2 = plan.getNote();
                                                            $composer.startReplaceGroup(1300290007);
                                                            ComposerKt.sourceInformation($composer, "*419@23680L92");
                                                            if (it2 != null) {
                                                                TextKt.m3225Text4IGK_g(it2, PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(6), 0.0f, 0.0f, 13, null), omegaSkin.m9391getWarn0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 48, 0, 65528);
                                                            }
                                                            $composer.endReplaceGroup();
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
                                                    }), 3, null);
                                                    final String d = $plan.getDiff();
                                                    if (d != null) {
                                                        LazyListScope.item$default(OmegaPage, null, null, ComposableLambdaKt.composableLambdaInstance(2121587221, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$3$1
                                                            @Override // kotlin.jvm.functions.Function3
                                                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                                                invoke(lazyItemScope, composer, num.intValue());
                                                                return Unit.INSTANCE;
                                                            }

                                                            public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                                                                Intrinsics.checkNotNullParameter(item, "$this$item");
                                                                ComposerKt.sourceInformation($composer, "C423@23898L87,423@23848L137:OmegaScreens.kt#ekthvz");
                                                                if (($changed & 17) == 16 && $composer.getSkipping()) {
                                                                    $composer.skipToGroupEnd();
                                                                    return;
                                                                }
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventStart(2121587221, $changed, -1, "com.omegabot.ui.OmegaPlanScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:423)");
                                                                }
                                                                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), 0.0f, 1, null);
                                                                final OmegaSkin omegaSkin = $s;
                                                                final String str = d;
                                                                OmegaComponentsKt.GlassCard(modifierFillMaxWidth$default, null, null, ComposableLambdaKt.rememberComposableLambda(-1899220557, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$3$1.1
                                                                    @Override // kotlin.jvm.functions.Function2
                                                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                                        invoke(composer, num.intValue());
                                                                        return Unit.INSTANCE;
                                                                    }

                                                                    public final void invoke(Composer $composer2, int $changed2) {
                                                                        ComposerKt.sourceInformation($composer2, "C423@23900L83:OmegaScreens.kt#ekthvz");
                                                                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                                                            $composer2.skipToGroupEnd();
                                                                            return;
                                                                        }
                                                                        if (ComposerKt.isTraceInProgress()) {
                                                                            ComposerKt.traceEventStart(-1899220557, $changed2, -1, "com.omegabot.ui.OmegaPlanScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:423)");
                                                                        }
                                                                        TextStyle mono = OmegaType.INSTANCE.getMono();
                                                                        TextKt.m3225Text4IGK_g(str, PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), omegaSkin.m9386getInk30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, mono, $composer2, 48, 0, 65528);
                                                                        if (ComposerKt.isTraceInProgress()) {
                                                                            ComposerKt.traceEventEnd();
                                                                        }
                                                                    }
                                                                }, $composer, 54), $composer, 3078, 6);
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventEnd();
                                                                }
                                                            }
                                                        }), 3, null);
                                                    }
                                                    final List list = $editing ? $edit.toList() : $live;
                                                    final Function2 key$iv = new Function2() { // from class: com.omegabot.ui.OmegaScreensKt$$ExternalSyntheticLambda5
                                                        @Override // kotlin.jvm.functions.Function2
                                                        public final Object invoke(Object obj, Object obj2) {
                                                            return OmegaScreensKt.OmegaPlanScreen$lambda$101$lambda$100$lambda$98(((Integer) obj).intValue(), (PlanStep) obj2);
                                                        }
                                                    };
                                                    OmegaPage.items(list.size(), new Function1<Integer, Object>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$lambda$101$lambda$100$$inlined$itemsIndexed$default$1
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                                            return invoke(num.intValue());
                                                        }

                                                        public final Object invoke(int index) {
                                                            return key$iv.invoke(Integer.valueOf(index), list.get(index));
                                                        }
                                                    }, new Function1<Integer, Object>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$lambda$101$lambda$100$$inlined$itemsIndexed$default$2
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                                            return invoke(num.intValue());
                                                        }

                                                        public final Object invoke(int index) {
                                                            list.get(index);
                                                            return null;
                                                        }
                                                    }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$lambda$101$lambda$100$$inlined$itemsIndexed$default$3
                                                        @Override // kotlin.jvm.functions.Function4
                                                        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                                                            invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        public final void invoke(LazyItemScope $this$items, final int it, Composer $composer, int $changed) {
                                                            ComposerKt.sourceInformation($composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                                                            int $dirty = $changed;
                                                            if (($changed & 6) == 0) {
                                                                $dirty |= $composer.changed($this$items) ? 4 : 2;
                                                            }
                                                            if (($changed & 48) == 0) {
                                                                $dirty |= $composer.changed(it) ? 32 : 16;
                                                            }
                                                            if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                                                                $composer.skipToGroupEnd();
                                                                return;
                                                            }
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(2039820996, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                                                            }
                                                            int i = ($dirty & 14) | ($dirty & 112);
                                                            final PlanStep st = (PlanStep) list.get(it);
                                                            $composer.startReplaceGroup(-1902790731);
                                                            ComposerKt.sourceInformation($composer, "C*427@24244L2856,427@24130L2970:OmegaScreens.kt#ekthvz");
                                                            Modifier modifierAnimateContentSize$default = AnimationModifierKt.animateContentSize$default(OmegaMotionKt.staggerIn$default(SizeKt.fillMaxWidth$default(PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(4)), 0.0f, 1, null), it, null, 2, null), null, null, 3, null);
                                                            final OmegaSkin omegaSkin = $s;
                                                            final Context context = $ctx;
                                                            final Plan plan = $plan;
                                                            final boolean z = $editing;
                                                            final SnapshotStateList snapshotStateList = $edit;
                                                            final Function1 function1 = $onOpenSession;
                                                            OmegaComponentsKt.GlassCard(modifierAnimateContentSize$default, null, null, ComposableLambdaKt.rememberComposableLambda(1597363626, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$5$1
                                                                @Override // kotlin.jvm.functions.Function2
                                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                                    invoke(composer, num.intValue());
                                                                    return Unit.INSTANCE;
                                                                }

                                                                public final void invoke(Composer $composer2, int $changed2) {
                                                                    Function0<ComposeUiNode> function0;
                                                                    Function0<ComposeUiNode> function2;
                                                                    Function0<ComposeUiNode> function3;
                                                                    Modifier.Companion companionPressable$default;
                                                                    ComposerKt.sourceInformation($composer2, "C428@24262L2824:OmegaScreens.kt#ekthvz");
                                                                    if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                                                        $composer2.skipToGroupEnd();
                                                                        return;
                                                                    }
                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                        ComposerKt.traceEventStart(1597363626, $changed2, -1, "com.omegabot.ui.OmegaPlanScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:428)");
                                                                    }
                                                                    Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12));
                                                                    final PlanStep planStep = st;
                                                                    OmegaSkin omegaSkin2 = omegaSkin;
                                                                    final Context context2 = context;
                                                                    final Plan plan2 = plan;
                                                                    final int i2 = it;
                                                                    boolean z2 = z;
                                                                    final SnapshotStateList<PlanStep> snapshotStateList2 = snapshotStateList;
                                                                    final Function1<String, Unit> function4 = function1;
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
                                                                    int i3 = ($changed$iv$iv$iv >> 6) & 14;
                                                                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                                                    int i4 = ((6 >> 6) & 112) | 6;
                                                                    ComposerKt.sourceInformationMarkerStart($composer2, 1825733713, "C429@24316L1472,443@25809L486:OmegaScreens.kt#ekthvz");
                                                                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                                                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                                    Modifier modifier$iv2 = Modifier.INSTANCE;
                                                                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                                                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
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
                                                                    int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                                                                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                                    int i6 = ((384 >> 6) & 112) | 6;
                                                                    RowScope $this$invoke_u24lambda_u2410_u24lambda_u245 = RowScopeInstance.INSTANCE;
                                                                    ComposerKt.sourceInformationMarkerStart($composer2, 1644338262, "C430@24394L90,431@24509L20,432@24554L28:OmegaScreens.kt#ekthvz");
                                                                    TextKt.m3225Text4IGK_g(String.valueOf(i2 + 1), SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getMono(), $composer2, 48, 0, 65528);
                                                                    OmegaShellKt.StatusDot(planStep.getStatus(), $composer2, 0);
                                                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
                                                                    if (z2) {
                                                                        $composer2.startReplaceGroup(1644544628);
                                                                        ComposerKt.sourceInformation($composer2, "434@24675L37,434@24650L178,435@24957L74,435@24857L175,436@25163L87,436@25061L190,437@25370L20,437@25280L111");
                                                                        String title = planStep.getTitle();
                                                                        TextStyle row = OmegaType.INSTANCE.getRow();
                                                                        TextStyle textStyleM7406copyp1EtxEg = row.m7406copyp1EtxEg((16777183 & 1) != 0 ? row.spanStyle.m7321getColor0d7_KjU() : omegaSkin2.m9384getInk0d7_KjU(), (16777183 & 2) != 0 ? row.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? row.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? row.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row.platformStyle : null, (16777183 & 1048576) != 0 ? row.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row.paragraphStyle.getTextMotion() : null);
                                                                        SolidColor solidColor = new SolidColor(omegaSkin2.m9377getAccent0d7_KjU(), null);
                                                                        Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u2410_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null);
                                                                        $composer2.startReplaceGroup(-639685834);
                                                                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                                                        boolean invalid$iv = $composer2.changed(snapshotStateList2) | $composer2.changed(i2) | $composer2.changedInstance(planStep);
                                                                        Object value$iv = $composer2.rememberedValue();
                                                                        if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                                                                            value$iv = (Function1) new Function1<String, Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$5$1$1$1$1$1
                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                public /* bridge */ /* synthetic */ Unit invoke(String str) throws Throwable {
                                                                                    invoke2(str);
                                                                                    return Unit.INSTANCE;
                                                                                }

                                                                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                                public final void invoke2(String v) throws Throwable {
                                                                                    Intrinsics.checkNotNullParameter(v, "v");
                                                                                    SnapshotStateList<PlanStep> snapshotStateList3 = snapshotStateList2;
                                                                                    int i7 = i2;
                                                                                    PlanStep planStep2 = planStep;
                                                                                    snapshotStateList3.set(i7, planStep2.copy((7679 & 1) != 0 ? planStep2.id : null, (7679 & 2) != 0 ? planStep2.title : v, (7679 & 4) != 0 ? planStep2.detail : null, (7679 & 8) != 0 ? planStep2.deps : null, (7679 & 16) != 0 ? planStep2.estimateMin : 0, (7679 & 32) != 0 ? planStep2.display : 0, (7679 & 64) != 0 ? planStep2.needsApproval : false, (7679 & 128) != 0 ? planStep2.priority : 0, (7679 & 256) != 0 ? planStep2.deadline : null, (7679 & 512) != 0 ? planStep2.status : null, (7679 & 1024) != 0 ? planStep2.approved : false, (7679 & 2048) != 0 ? planStep2.result : null, (7679 & 4096) != 0 ? planStep2.sessionId : null));
                                                                                }
                                                                            };
                                                                            $composer2.updateRememberedValue(value$iv);
                                                                        }
                                                                        $composer2.endReplaceGroup();
                                                                        BasicTextFieldKt.BasicTextField(title, (Function1<? super String, Unit>) value$iv, modifierWeight$default, false, false, textStyleM7406copyp1EtxEg, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer2, 0, 0, 49112);
                                                                        ImageVector keyboardArrowUp = KeyboardArrowUpKt.getKeyboardArrowUp(Icons.Outlined.INSTANCE);
                                                                        long jM9385getInk20d7_KjU = omegaSkin2.m9385getInk20d7_KjU();
                                                                        Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24));
                                                                        $composer2.startReplaceGroup(-639676773);
                                                                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                                                        boolean invalid$iv2 = $composer2.changed(i2) | $composer2.changed(snapshotStateList2);
                                                                        Object it$iv = $composer2.rememberedValue();
                                                                        if (invalid$iv2 || it$iv == Composer.INSTANCE.getEmpty()) {
                                                                            Object value$iv2 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$5$1$1$1$2$1
                                                                                @Override // kotlin.jvm.functions.Function0
                                                                                public /* bridge */ /* synthetic */ Unit invoke() throws Throwable {
                                                                                    invoke2();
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
                                                                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                                public final void invoke2() throws Throwable {
                                                                                    if (i2 > 0) {
                                                                                        PlanStep t = snapshotStateList2.get(i2);
                                                                                        snapshotStateList2.set(i2, snapshotStateList2.get(i2 - 1));
                                                                                        snapshotStateList2.set(i2 - 1, t);
                                                                                    }
                                                                                }
                                                                            };
                                                                            $composer2.updateRememberedValue(value$iv2);
                                                                            it$iv = value$iv2;
                                                                        }
                                                                        $composer2.endReplaceGroup();
                                                                        IconKt.m2682Iconww6aTOc(keyboardArrowUp, "上移", OmegaMotionKt.pressable$default(modifierM887size3ABfNKs, false, false, (Function0) it$iv, 3, null), jM9385getInk20d7_KjU, $composer2, 48, 0);
                                                                        ImageVector keyboardArrowDown = KeyboardArrowDownKt.getKeyboardArrowDown(Icons.Outlined.INSTANCE);
                                                                        long jM9385getInk20d7_KjU2 = omegaSkin2.m9385getInk20d7_KjU();
                                                                        Modifier modifierM887size3ABfNKs2 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24));
                                                                        $composer2.startReplaceGroup(-639670168);
                                                                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                                                        boolean invalid$iv3 = $composer2.changed(i2) | $composer2.changed(snapshotStateList2);
                                                                        Object it$iv2 = $composer2.rememberedValue();
                                                                        if (invalid$iv3 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                                                            Object value$iv3 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$5$1$1$1$3$1
                                                                                @Override // kotlin.jvm.functions.Function0
                                                                                public /* bridge */ /* synthetic */ Unit invoke() throws Throwable {
                                                                                    invoke2();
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
                                                                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                                public final void invoke2() throws Throwable {
                                                                                    if (i2 < CollectionsKt.getLastIndex(snapshotStateList2)) {
                                                                                        PlanStep t = snapshotStateList2.get(i2);
                                                                                        snapshotStateList2.set(i2, snapshotStateList2.get(i2 + 1));
                                                                                        snapshotStateList2.set(i2 + 1, t);
                                                                                    }
                                                                                }
                                                                            };
                                                                            $composer2.updateRememberedValue(value$iv3);
                                                                            it$iv2 = value$iv3;
                                                                        }
                                                                        $composer2.endReplaceGroup();
                                                                        IconKt.m2682Iconww6aTOc(keyboardArrowDown, "下移", OmegaMotionKt.pressable$default(modifierM887size3ABfNKs2, false, false, (Function0) it$iv2, 3, null), jM9385getInk20d7_KjU2, $composer2, 48, 0);
                                                                        ImageVector delete = DeleteKt.getDelete(Icons.Outlined.INSTANCE);
                                                                        long jM9379getBad0d7_KjU = omegaSkin2.m9379getBad0d7_KjU();
                                                                        Modifier modifierM887size3ABfNKs3 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(22));
                                                                        $composer2.startReplaceGroup(-639663611);
                                                                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                                                        boolean invalid$iv4 = $composer2.changed(snapshotStateList2) | $composer2.changed(i2);
                                                                        Object it$iv3 = $composer2.rememberedValue();
                                                                        if (invalid$iv4 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                                                            Object value$iv4 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$5$1$1$1$4$1
                                                                                @Override // kotlin.jvm.functions.Function0
                                                                                public /* bridge */ /* synthetic */ Unit invoke() {
                                                                                    invoke2();
                                                                                    return Unit.INSTANCE;
                                                                                }

                                                                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                                public final void invoke2() {
                                                                                    snapshotStateList2.remove(i2);
                                                                                }
                                                                            };
                                                                            $composer2.updateRememberedValue(value$iv4);
                                                                            it$iv3 = value$iv4;
                                                                        }
                                                                        $composer2.endReplaceGroup();
                                                                        IconKt.m2682Iconww6aTOc(delete, "删除", OmegaMotionKt.pressable$default(modifierM887size3ABfNKs3, false, false, (Function0) it$iv3, 3, null), jM9379getBad0d7_KjU, $composer2, 48, 0);
                                                                        $composer2.endReplaceGroup();
                                                                    } else {
                                                                        $composer2.startReplaceGroup(1645327130);
                                                                        ComposerKt.sourceInformation($composer2, "439@25453L84,440@25696L43,440@25602L138");
                                                                        TextKt.m3225Text4IGK_g(planStep.getTitle(), RowScope.weight$default($this$invoke_u24lambda_u2410_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer2, 0, 0, 65528);
                                                                        if (planStep.getStatus() == StepStatus.FAILED) {
                                                                            ImageVector refresh = RefreshKt.getRefresh(Icons.Outlined.INSTANCE);
                                                                            long jM9377getAccent0d7_KjU = omegaSkin2.m9377getAccent0d7_KjU();
                                                                            Modifier modifierM887size3ABfNKs4 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(22));
                                                                            $composer2.startReplaceGroup(-639653156);
                                                                            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                                                            boolean invalid$iv5 = $composer2.changedInstance(context2) | $composer2.changedInstance(plan2) | $composer2.changedInstance(planStep);
                                                                            Object it$iv4 = $composer2.rememberedValue();
                                                                            if (invalid$iv5 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                                                                                Object value$iv5 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$5$1$1$1$5$1
                                                                                    @Override // kotlin.jvm.functions.Function0
                                                                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                                                                        invoke2();
                                                                                        return Unit.INSTANCE;
                                                                                    }

                                                                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                                    public final void invoke2() {
                                                                                        OmegaPlanner.INSTANCE.retry(context2, plan2.getId(), planStep.getId());
                                                                                    }
                                                                                };
                                                                                $composer2.updateRememberedValue(value$iv5);
                                                                                it$iv4 = value$iv5;
                                                                            }
                                                                            $composer2.endReplaceGroup();
                                                                            IconKt.m2682Iconww6aTOc(refresh, "重试", OmegaMotionKt.pressable$default(modifierM887size3ABfNKs4, false, false, (Function0) it$iv4, 3, null), jM9377getAccent0d7_KjU, $composer2, 48, 0);
                                                                        }
                                                                        $composer2.endReplaceGroup();
                                                                    }
                                                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                    $composer2.endNode();
                                                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                    Modifier modifier$iv3 = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(28), Dp.m7946constructorimpl(6), 0.0f, 0.0f, 12, null);
                                                                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                                                                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                                                                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                                                    int $changed$iv$iv3 = (54 << 3) & 112;
                                                                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                                                    CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                                                                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                                                                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                                                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                                                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                                    if (!($composer2.getApplier() instanceof Applier)) {
                                                                        ComposablesKt.invalidApplier();
                                                                    }
                                                                    $composer2.startReusableNode();
                                                                    if ($composer2.getInserting()) {
                                                                        function3 = constructor3;
                                                                        $composer2.createNode(function3);
                                                                    } else {
                                                                        function3 = constructor3;
                                                                        $composer2.useNode();
                                                                    }
                                                                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                                                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                                                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                                                                    }
                                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                                                    int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                                                                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                                                    int i8 = ((54 >> 6) & 112) | 6;
                                                                    ComposerKt.sourceInformationMarkerStart($composer2, 1645835841, "C444@25936L32,445@25993L35:OmegaScreens.kt#ekthvz");
                                                                    OmegaComponentsKt.TelemetryChip("屏#" + planStep.getDisplay(), null, $composer2, 0, 2);
                                                                    OmegaComponentsKt.TelemetryChip(planStep.getEstimateMin() + "m", null, $composer2, 0, 2);
                                                                    $composer2.startReplaceGroup(-639641721);
                                                                    ComposerKt.sourceInformation($composer2, "446@26075L32");
                                                                    if (planStep.getPriority() != 0) {
                                                                        OmegaComponentsKt.TelemetryChip("P" + planStep.getPriority(), null, $composer2, 0, 2);
                                                                    }
                                                                    $composer2.endReplaceGroup();
                                                                    $composer2.startReplaceGroup(-639639173);
                                                                    ComposerKt.sourceInformation($composer2, "447@26158L48");
                                                                    if (!planStep.getDeps().isEmpty()) {
                                                                        OmegaComponentsKt.TelemetryChip("依赖 " + CollectionsKt.joinToString$default(planStep.getDeps(), ",", null, null, 0, null, null, 62, null), null, $composer2, 0, 2);
                                                                    }
                                                                    $composer2.endReplaceGroup();
                                                                    $composer2.startReplaceGroup(-639636037);
                                                                    ComposerKt.sourceInformation($composer2, "448@26253L20");
                                                                    if (planStep.getNeedsApproval()) {
                                                                        OmegaComponentsKt.TelemetryChip("需批准", null, $composer2, 6, 2);
                                                                    }
                                                                    $composer2.endReplaceGroup();
                                                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                    $composer2.endNode();
                                                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                    $composer2.startReplaceGroup(-1880706316);
                                                                    ComposerKt.sourceInformation($composer2, "452@26653L45,451@26379L365");
                                                                    if (planStep.getStatus() == StepStatus.WAITING) {
                                                                        TextStyle caption = OmegaType.INSTANCE.getCaption();
                                                                        TextStyle textStyleM7406copyp1EtxEg2 = caption.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null);
                                                                        long jM9388getOnAccent0d7_KjU = omegaSkin2.m9388getOnAccent0d7_KjU();
                                                                        Modifier modifierBackground$default = BackgroundKt.background$default(ClipKt.clip(PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(28), Dp.m7946constructorimpl(8), 0.0f, 0.0f, 12, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), omegaSkin2.getAccentBrush(), null, 0.0f, 6, null);
                                                                        $composer2.startReplaceGroup(-1880695937);
                                                                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                                                        boolean invalid$iv6 = $composer2.changedInstance(context2) | $composer2.changedInstance(plan2) | $composer2.changedInstance(planStep);
                                                                        Object it$iv5 = $composer2.rememberedValue();
                                                                        if (invalid$iv6 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                                                                            Object value$iv6 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$5$1$1$3$1
                                                                                @Override // kotlin.jvm.functions.Function0
                                                                                public /* bridge */ /* synthetic */ Unit invoke() {
                                                                                    invoke2();
                                                                                    return Unit.INSTANCE;
                                                                                }

                                                                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                                public final void invoke2() {
                                                                                    OmegaPlanner.INSTANCE.approve(context2, plan2.getId(), planStep.getId());
                                                                                }
                                                                            };
                                                                            $composer2.updateRememberedValue(value$iv6);
                                                                            it$iv5 = value$iv6;
                                                                        }
                                                                        $composer2.endReplaceGroup();
                                                                        TextKt.m3225Text4IGK_g("批准执行", PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(modifierBackground$default, false, false, (Function0) it$iv5, 3, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(6)), jM9388getOnAccent0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg2, $composer2, 6, 0, 65528);
                                                                    }
                                                                    $composer2.endReplaceGroup();
                                                                    String r = planStep.getResult();
                                                                    $composer2.startReplaceGroup(-1880691072);
                                                                    ComposerKt.sourceInformation($composer2, "*455@26833L213");
                                                                    if (r != null) {
                                                                        String strTake = StringsKt.take(r, 240);
                                                                        TextStyle caption2 = OmegaType.INSTANCE.getCaption();
                                                                        long jM9385getInk20d7_KjU3 = omegaSkin2.m9385getInk20d7_KjU();
                                                                        Modifier modifierM839paddingqDBjuR0$default = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(28), Dp.m7946constructorimpl(6), 0.0f, 0.0f, 12, null);
                                                                        $composer2.startReplaceGroup(-1880686260);
                                                                        ComposerKt.sourceInformation($composer2, "455@26999L31");
                                                                        if (planStep.getSessionId() != null) {
                                                                            Modifier.Companion companion = Modifier.INSTANCE;
                                                                            $composer2.startReplaceGroup(-639611472);
                                                                            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaScreens.kt#9igjgp");
                                                                            boolean invalid$iv7 = $composer2.changed(function4) | $composer2.changedInstance(planStep);
                                                                            Object it$iv6 = $composer2.rememberedValue();
                                                                            if (invalid$iv7 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                                                                                Object value$iv7 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$5$1$1$4$1$1
                                                                                    @Override // kotlin.jvm.functions.Function0
                                                                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                                                                        invoke2();
                                                                                        return Unit.INSTANCE;
                                                                                    }

                                                                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                                    public final void invoke2() {
                                                                                        function4.invoke(planStep.getSessionId());
                                                                                    }
                                                                                };
                                                                                $composer2.updateRememberedValue(value$iv7);
                                                                                it$iv6 = value$iv7;
                                                                            }
                                                                            $composer2.endReplaceGroup();
                                                                            companionPressable$default = OmegaMotionKt.pressable$default(companion, false, false, (Function0) it$iv6, 3, null);
                                                                        } else {
                                                                            companionPressable$default = Modifier.INSTANCE;
                                                                        }
                                                                        $composer2.endReplaceGroup();
                                                                        TextKt.m3225Text4IGK_g(strTake, modifierM839paddingqDBjuR0$default.then(companionPressable$default), jM9385getInk20d7_KjU3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption2, $composer2, 0, 0, 65528);
                                                                        Unit unit = Unit.INSTANCE;
                                                                        Unit unit2 = Unit.INSTANCE;
                                                                    }
                                                                    $composer2.endReplaceGroup();
                                                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                    $composer2.endNode();
                                                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                        ComposerKt.traceEventEnd();
                                                                    }
                                                                }
                                                            }, $composer, 54), $composer, 3072, 6);
                                                            $composer.endReplaceGroup();
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventEnd();
                                                            }
                                                        }
                                                    }));
                                                    if ($editing) {
                                                        LazyListScope.item$default(OmegaPage, null, null, ComposableLambdaKt.composableLambdaInstance(-207993757, true, new OmegaScreensKt$OmegaPlanScreen$2$1$6($s, $edit)), 3, null);
                                                        LazyListScope.item$default(OmegaPage, null, null, ComposableLambdaKt.composableLambdaInstance(1896801036, true, new OmegaScreensKt$OmegaPlanScreen$2$1$7($s, $scope, $ctx, $plan, $edit)), 3, null);
                                                    } else if ($plan.getState() == PlanState.RUNNING) {
                                                        LazyListScope.item$default(OmegaPage, null, null, ComposableLambdaKt.composableLambdaInstance(-101324390, true, new OmegaScreensKt$OmegaPlanScreen$2$1$8($ctx, $plan)), 3, null);
                                                    }
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: Access modifiers changed from: private */
                                                public static final Object OmegaPlanScreen$lambda$101$lambda$100$lambda$98(int i, PlanStep st) {
                                                    Intrinsics.checkNotNullParameter(st, "st");
                                                    return st.getId();
                                                }

                                                public static final String planStateLabel(PlanState st) {
                                                    Intrinsics.checkNotNullParameter(st, "st");
                                                    switch (WhenMappings.$EnumSwitchMapping$0[st.ordinal()]) {
                                                        case 1:
                                                            return "待确认";
                                                        case 2:
                                                            return "执行中";
                                                        case 3:
                                                            return "已完成";
                                                        case 4:
                                                            return "失败";
                                                        case 5:
                                                            return "已停止";
                                                        default:
                                                            throw new NoWhenBranchMatchedException();
                                                    }
                                                }
                                            }
