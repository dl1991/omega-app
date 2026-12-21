package com.omegabot.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.mibot.core.tool.LinkPolicy;
import com.omegabot.core.OmegaControl;
import com.omegabot.core.OmegaSelfCheck;
import com.openminis.app.accessibility.MinisAccessibilityService;
import com.openminis.app.offload.ShizukuManager;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: OmegaSetup108.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a\u0018\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H\u0000\u001a#\u0010\t\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\f\u001a+\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010\u0013\u001a\u001b\u0010\u0014\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\u0015\u001aC\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010\u001e\u001a#\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\f\u001a7\u0010 \u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0004\b%\u0010&\u001a#\u0010'\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\f¨\u0006(²\u0006\f\u0010)\u001a\u0004\u0018\u00010*X\u008a\u0084\u0002²\u0006\n\u0010+\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\f\u0010,\u001a\u0004\u0018\u00010\u0004X\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\f\u0010-\u001a\u0004\u0018\u00010\u0004X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020/X\u008a\u0084\u0002²\u0006\n\u00100\u001a\u00020\u0018X\u008a\u0084\u0002"}, d2 = {"toast", "", "Landroid/content/Context;", "s", "", "openSelfCheckRoute", "nav", "Landroidx/navigation/NavController;", "route", "OmegaSelfCheckScreen", "onBack", "Lkotlin/Function0;", "(Landroidx/navigation/NavController;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SelfCheckRow", "item", "Lcom/omegabot/core/OmegaSelfCheck$Item;", "busy", "", "onFix", "(Lcom/omegabot/core/OmegaSelfCheck$Item;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "OmegaA11yGuideScreen", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "GuideStep", "n", "", ChatSearchUnits.TITLE, ChatSearchUnits.BODY, "mock", "", "onOpen", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "OmegaPermissionsHubScreen", "HubRow", "sub", "dot", "Landroidx/compose/ui/graphics/Color;", "onClick", "HubRow-gKt5lHk", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/Color;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "OmegaPcLinkScreen", "app_githubDebug", "report", "Lcom/omegabot/core/OmegaSelfCheck$Report;", "running", "busyAction", "result", Routes.SHIZUKU, "Lcom/openminis/app/offload/ShizukuManager$Snapshot;", "autonomy"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaSetup108Kt {

    /* JADX INFO: compiled from: OmegaSetup108.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OmegaSelfCheck.Status.values().length];
            try {
                iArr[OmegaSelfCheck.Status.PASS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[OmegaSelfCheck.Status.FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[OmegaSelfCheck.Status.UNSET.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[OmegaSelfCheck.Status.INFO.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GuideStep$lambda$31(int i, String str, String str2, List list, Function0 function0, int i2, Composer composer, int i3) {
        GuideStep(i, str, str2, list, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HubRow_gKt5lHk$lambda$36(String str, String str2, Color color, Function0 function0, int i, Composer composer, int i2) {
        m9311HubRowgKt5lHk(str, str2, color, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaA11yGuideScreen$lambda$25(Function0 function0, int i, Composer composer, int i2) {
        OmegaA11yGuideScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaPcLinkScreen$lambda$37(NavController navController, Function0 function0, int i, Composer composer, int i2) {
        OmegaPcLinkScreen(navController, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaPermissionsHubScreen$lambda$33(NavController navController, Function0 function0, int i, Composer composer, int i2) {
        OmegaPermissionsHubScreen(navController, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaSelfCheckScreen$lambda$10(NavController navController, Function0 function0, int i, Composer composer, int i2) {
        OmegaSelfCheckScreen(navController, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelfCheckRow$lambda$16(OmegaSelfCheck.Item item, boolean z, Function0 function0, int i, Composer composer, int i2) {
        SelfCheckRow(item, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toast(Context $this$toast, String s) {
        Toast.makeText($this$toast, s, 1).show();
    }

    public static final void openSelfCheckRoute(NavController nav, String route) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(nav, "nav");
        Intrinsics.checkNotNullParameter(route, "route");
        if (Intrinsics.areEqual(route, OmegaSelfCheck.ROUTE_DEVICES)) {
            OmegaShellState.INSTANCE.request(2);
            NavHostController navHostController = nav instanceof NavHostController ? (NavHostController) nav : null;
            if (navHostController != null) {
                OmegaNavKt.goOmegaHome(navHostController);
                return;
            } else {
                nav.popBackStack();
                return;
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            NavController.navigate$default(nav, route, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Result.m13174boximpl(objM13175constructorimpl);
    }

    public static final void OmegaSelfCheckScreen(final NavController nav, Function0<Unit> onBack, Composer $composer, int $changed) {
        Composer $composer2;
        final int i;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(nav, "nav");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(-149591984);
        ComposerKt.sourceInformation($composer3, "C(OmegaSelfCheckScreen)74@3140L7,75@3175L7,76@3199L24,77@3262L16,78@3321L16,79@3360L42,80@3428L144,80@3407L165,100@4456L287,104@4745L3158,100@4395L3508:OmegaSetup108.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(nav) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            i = $changed;
            function0 = onBack;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-149591984, $dirty2, -1, "com.omegabot.ui.OmegaSelfCheckScreen (OmegaSetup108.kt:73)");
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
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            State report$delegate = SnapshotStateKt.collectAsState(OmegaSelfCheck.INSTANCE.getLast(), null, $composer3, 0, 1);
            State running$delegate = SnapshotStateKt.collectAsState(OmegaSelfCheck.INSTANCE.getRunning(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(1956343952);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaSetup108.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState busyAction$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(1956346230);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaSetup108.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(ctx);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = (Function2) new OmegaSetup108Kt$OmegaSelfCheckScreen$1$1(ctx, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv2, $composer3, 6);
            $composer2 = $composer3;
            i = $changed;
            function0 = onBack;
            OmegaFormKt.OmegaPageScaffold("功能自检", onBack, ComposableLambdaKt.rememberComposableLambda(869144801, true, new C13862(report$delegate, ctx, s), $composer3, 54), ComposableLambdaKt.rememberComposableLambda(-2142975272, true, new AnonymousClass3(s, ctx, scope, report$delegate, running$delegate, nav, busyAction$delegate), $composer3, 54), $composer3, ($dirty2 & 112) | 3462, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaSetup108Kt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaSetup108Kt.OmegaSelfCheckScreen$lambda$10(nav, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaSelfCheck.Report OmegaSelfCheckScreen$lambda$1(State<OmegaSelfCheck.Report> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaSelfCheck.Report) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaSelfCheckScreen$lambda$2(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaSelfCheckScreen$lambda$4(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaSelfCheckScreen$fix(NavController $nav, CoroutineScope scope, Context ctx, MutableState<String> mutableState, OmegaSelfCheck.Item item) {
        Object objM13175constructorimpl;
        OmegaSelfCheck.Fix f = item.getFix();
        if (f == null) {
            return;
        }
        if (f.getRoute() == null) {
            if (f.getIntent() != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ctx.startActivity(OmegaSelfCheck.INSTANCE.systemIntent(ctx, f.getIntent()));
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        ctx.startActivity(new Intent(LinkPolicy.APP_DETAILS, Uri.parse("package:" + ctx.getPackageName())).addFlags(268435456));
                        Result.m13175constructorimpl(Unit.INSTANCE);
                        return;
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th2));
                        return;
                    }
                }
                return;
            }
            if (f.getAction() == null) {
                return;
            }
            mutableState.setValue(item.getId());
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new OmegaSetup108Kt$OmegaSelfCheckScreen$fix$3(ctx, f, mutableState, null), 3, null);
            return;
        }
        openSelfCheckRoute($nav, f.getRoute());
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaSetup108Kt$OmegaSelfCheckScreen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaSetup108.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C13862 implements Function3<RowScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ State<OmegaSelfCheck.Report> $report$delegate;
        final /* synthetic */ OmegaSkin $s;

        C13862(State<OmegaSelfCheck.Report> state, Context context, OmegaSkin omegaSkin) {
            this.$report$delegate = state;
            this.$ctx = context;
            this.$s = omegaSkin;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(State $report$delegate, RowScope $this_OmegaPageScaffold, Context $ctx) {
            OmegaSelfCheck.Report it = OmegaSetup108Kt.OmegaSelfCheckScreen$lambda$1($report$delegate);
            if (it != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    $ctx.startActivity(OmegaSelfCheck.INSTANCE.shareIntent($ctx, it));
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            }
            return Unit.INSTANCE;
        }

        public final void invoke(final RowScope OmegaPageScaffold, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Intrinsics.checkNotNullParameter(OmegaPageScaffold, "$this$OmegaPageScaffold");
            ComposerKt.sourceInformation($composer, "C101@4519L90,101@4466L271:OmegaSetup108.kt#ekthvz");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(OmegaPageScaffold) ? 4 : 2;
            }
            if (($dirty & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(869144801, $dirty, -1, "com.omegabot.ui.OmegaSelfCheckScreen.<anonymous> (OmegaSetup108.kt:101)");
            }
            Modifier modifierClip = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(40)), RoundedCornerShapeKt.getCircleShape());
            $composer.startReplaceGroup(778558111);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaSetup108.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$report$delegate) | (($dirty & 14) == 4) | $composer.changedInstance(this.$ctx);
            final State<OmegaSelfCheck.Report> state = this.$report$delegate;
            final Context context = this.$ctx;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaSetup108Kt$OmegaSelfCheckScreen$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaSetup108Kt.C13862.invoke$lambda$3$lambda$2(state, OmegaPageScaffold, context);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            Modifier modifier$iv = OmegaMotionKt.pressable$default(modifierClip, false, false, (Function0) it$iv, 3, null);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            OmegaSkin omegaSkin = this.$s;
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -2068537922, "C102@4662L65:OmegaSetup108.kt#ekthvz");
            OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getUpload(), "导出报告", null, Dp.m7946constructorimpl(20), omegaSkin.m9384getInk0d7_KjU(), false, 0L, null, false, $composer, 3126, 484);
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
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaSetup108Kt$OmegaSelfCheckScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSetup108.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $busyAction$delegate;
        final /* synthetic */ Context $ctx;
        final /* synthetic */ NavController $nav;
        final /* synthetic */ State<OmegaSelfCheck.Report> $report$delegate;
        final /* synthetic */ State<Boolean> $running$delegate;
        final /* synthetic */ OmegaSkin $s;
        final /* synthetic */ CoroutineScope $scope;

        AnonymousClass3(OmegaSkin omegaSkin, Context context, CoroutineScope coroutineScope, State<OmegaSelfCheck.Report> state, State<Boolean> state2, NavController navController, MutableState<String> mutableState) {
            this.$s = omegaSkin;
            this.$ctx = context;
            this.$scope = coroutineScope;
            this.$report$delegate = state;
            this.$running$delegate = state2;
            this.$nav = navController;
            this.$busyAction$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope OmegaPageScaffold, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Object value$iv;
            Object answer$iv$iv$iv;
            Intrinsics.checkNotNullParameter(OmegaPageScaffold, "$this$OmegaPageScaffold");
            ComposerKt.sourceInformation($composer, "C105@4800L21,105@4755L3142:OmegaSetup108.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2142975272, $changed, -1, "com.omegabot.ui.OmegaSelfCheckScreen.<anonymous> (OmegaSetup108.kt:105)");
            }
            Modifier modifier$iv = TestTagKt.testTag(PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m837paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl(16), 0.0f, 2, null)), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(28), 7, null), "omega_selfcheck");
            OmegaSkin omegaSkin = this.$s;
            final Context context = this.$ctx;
            CoroutineScope coroutineScope = this.$scope;
            final State<OmegaSelfCheck.Report> state = this.$report$delegate;
            State<Boolean> state2 = this.$running$delegate;
            NavController navController = this.$nav;
            MutableState<String> mutableState = this.$busyAction$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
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
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -2068144935, "C107@5024L1353,107@4969L1408,132@6390L505,152@7607L30,153@7650L237:OmegaSetup108.kt#ekthvz");
            final NavController navController2 = navController;
            OmegaFormKt.OmegaCard(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(6), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(-1265661747, true, new OmegaSetup108Kt$OmegaSelfCheckScreen$3$1$1(coroutineScope, context, omegaSkin, state, state2), $composer, 54), $composer, 54, 0);
            Modifier modifier$iv$iv = PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(10), 0.0f, 0.0f, 13, null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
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
            int $changed2 = ((54 >> 6) & 112) | 6;
            final RowScope $this$invoke_u24lambda_u2410_u24lambda_u247 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 184660846, "C133@6609L126,133@6511L224,136@6825L56,136@6752L129:OmegaSetup108.kt#ekthvz");
            Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u2410_u24lambda_u247, Modifier.INSTANCE, 1.0f, false, 2, null);
            OmegaGlyphDef upload = OmegaIcons.INSTANCE.getUpload();
            boolean z = OmegaSetup108Kt.OmegaSelfCheckScreen$lambda$1(state) != null;
            $composer.startReplaceGroup(-409682303);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaSetup108.kt#9igjgp");
            int $changed$iv = ($changed2 & 14) ^ 6;
            boolean invalid$iv = $composer.changed(state) | (($changed$iv > 4 && $composer.changed($this$invoke_u24lambda_u2410_u24lambda_u247)) || ($changed2 & 6) == 4) | $composer.changedInstance(context);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.omegabot.ui.OmegaSetup108Kt$OmegaSelfCheckScreen$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaSetup108Kt.AnonymousClass3.invoke$lambda$10$lambda$7$lambda$3$lambda$2(state, $this$invoke_u24lambda_u2410_u24lambda_u247, context);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            OmegaFormKt.OmegaPillButton("导出报告", modifierWeight$default, upload, false, false, z, (Function0) value$iv, $composer, 390, 24);
            Modifier modifierWeight$default2 = RowScope.weight$default($this$invoke_u24lambda_u2410_u24lambda_u247, Modifier.INSTANCE, 1.0f, false, 2, null);
            OmegaGlyphDef shield = OmegaIcons.INSTANCE.getShield();
            $composer.startReplaceGroup(-409675461);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaSetup108.kt#9igjgp");
            boolean invalid$iv2 = (((($changed2 & 14) ^ 6) > 4 && $composer.changed($this$invoke_u24lambda_u2410_u24lambda_u247)) || ($changed2 & 6) == 4) | $composer.changedInstance(navController2);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaSetup108Kt$OmegaSelfCheckScreen$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaSetup108Kt.AnonymousClass3.invoke$lambda$10$lambda$7$lambda$6$lambda$5($this$invoke_u24lambda_u2410_u24lambda_u247, navController2);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            OmegaFormKt.OmegaPillButton("无障碍引导", modifierWeight$default2, shield, false, false, false, (Function0) it$iv2, $composer, 390, 56);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            OmegaSelfCheck.Report reportOmegaSelfCheckScreen$lambda$1 = OmegaSetup108Kt.OmegaSelfCheckScreen$lambda$1(state);
            List<OmegaSelfCheck.Item> items = reportOmegaSelfCheckScreen$lambda$1 != null ? reportOmegaSelfCheckScreen$lambda$1.getItems() : null;
            if (items == null) {
                items = CollectionsKt.emptyList();
            }
            $composer.startReplaceGroup(-1313578443);
            ComposerKt.sourceInformation($composer, "*140@7026L24,141@7102L236,141@7067L271");
            Iterable $this$groupBy$iv = items;
            int $i$f$groupBy = 0;
            Map destination$iv$iv = new LinkedHashMap();
            for (Object element$iv$iv : $this$groupBy$iv) {
                OmegaSelfCheck.Item it = (OmegaSelfCheck.Item) element$iv$iv;
                String group = it.getGroup();
                Iterable $this$groupBy$iv2 = $this$groupBy$iv;
                Object value$iv$iv$iv = destination$iv$iv.get(group);
                if (value$iv$iv$iv == null) {
                    answer$iv$iv$iv = new ArrayList();
                    destination$iv$iv.put(group, answer$iv$iv$iv);
                } else {
                    answer$iv$iv$iv = value$iv$iv$iv;
                }
                List list$iv$iv = (List) answer$iv$iv$iv;
                list$iv$iv.add(element$iv$iv);
                $this$groupBy$iv = $this$groupBy$iv2;
                $i$f$groupBy = $i$f$groupBy;
            }
            Map $this$forEach$iv = destination$iv$iv;
            int $i$f$forEach = 0;
            for (Iterator it2 = $this$forEach$iv.entrySet().iterator(); it2.hasNext(); it2 = it2) {
                Map.Entry element$iv = (Map.Entry) it2.next();
                String group2 = (String) element$iv.getKey();
                List rows = (List) element$iv.getValue();
                OmegaFormKt.OmegaSectionTitle(group2, null, null, null, $composer, 0, 14);
                OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(-212424110, true, new OmegaSetup108Kt$OmegaSelfCheckScreen$3$1$4$1(rows, navController2, context, coroutineScope, mutableState), $composer, 54), $composer, 54, 0);
                $this$forEach$iv = $this$forEach$iv;
                $i$f$forEach = $i$f$forEach;
                navController2 = navController2;
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-1313566359);
            ComposerKt.sourceInformation($composer, "149@7415L30,150@7462L118");
            if (items.isEmpty() && OmegaSetup108Kt.OmegaSelfCheckScreen$lambda$2(state2)) {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), $composer, 6);
                TextKt.m3225Text4IGK_g("正在逐项检查（网络和沙箱最多约 45 秒）…", PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(6), 0.0f, 2, null), omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer, 54, 0, 65528);
            }
            $composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
            TextKt.m3225Text4IGK_g("自检只读取状态；「一键修复」会在你点按后才执行（Shizuku 授权、修复沙箱、启动插件、测试生图会生成一张图）。报告也保存在 Android/data/" + context.getPackageName() + "/files/omega-selfcheck.txt。", PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(6), 0.0f, 2, null), omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 48, 0, 65528);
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
        public static final Unit invoke$lambda$10$lambda$7$lambda$3$lambda$2(State $report$delegate, RowScope $this_Row, Context $ctx) {
            OmegaSelfCheck.Report it = OmegaSetup108Kt.OmegaSelfCheckScreen$lambda$1($report$delegate);
            if (it != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    $ctx.startActivity(OmegaSelfCheck.INSTANCE.shareIntent($ctx, it));
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$7$lambda$6$lambda$5(RowScope $this_Row, NavController $nav) {
            try {
                Result.Companion companion = Result.INSTANCE;
                NavController.navigate$default($nav, OmegaRoutes.A11Y_GUIDE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:107:0x0774  */
    /* JADX WARN: Code duplicated, block: B:108:0x0785  */
    /* JADX WARN: Code duplicated, block: B:110:0x079c  */
    /* JADX WARN: Code duplicated, block: B:111:0x079f  */
    /* JADX WARN: Code duplicated, block: B:114:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:115:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:119:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:57:0x027e  */
    /* JADX WARN: Code duplicated, block: B:60:0x028a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0290  */
    /* JADX WARN: Code duplicated, block: B:72:0x0338  */
    /* JADX WARN: Code duplicated, block: B:73:0x033f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0346  */
    /* JADX WARN: Code duplicated, block: B:77:0x041b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0427  */
    /* JADX WARN: Code duplicated, block: B:81:0x042d  */
    /* JADX WARN: Code duplicated, block: B:92:0x053e  */
    /* JADX WARN: Code duplicated, block: B:95:0x054a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0550  */
    public static final void SelfCheckRow(final OmegaSelfCheck.Item item, final boolean busy, final Function0<Unit> function0, Composer $composer, final int $changed) {
        long color;
        Modifier modifier$iv$iv;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        OmegaGlyphDef check;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        OmegaSelfCheck.Fix f;
        String label;
        boolean z;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1767626129);
        ComposerKt.sourceInformation($composer3, "C(SelfCheckRow)P(1)161@8034L7,168@8267L1439:OmegaSetup108.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(item) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(busy) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1767626129, $dirty2, -1, "com.omegabot.ui.SelfCheckRow (OmegaSetup108.kt:160)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            switch (WhenMappings.$EnumSwitchMapping$0[item.getStatus().ordinal()]) {
                case 1:
                    color = s.m9387getOk0d7_KjU();
                    break;
                case 2:
                    color = s.m9379getBad0d7_KjU();
                    break;
                case 3:
                    color = s.m9391getWarn0d7_KjU();
                    break;
                case 4:
                    color = s.m9385getInk20d7_KjU();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(12));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor4);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                modifier$iv$iv = modifier$iv;
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                modifier$iv$iv = modifier$iv;
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i2 = ((390 >> 6) & 112) | 6;
                RowScope $this$SelfCheckRow_u24lambda_u2415 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1557273421, "C169@8400L378,175@8787L29,176@8825L649:OmegaSetup108.kt#ekthvz");
                Modifier modifier$iv2 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), RoundedCornerShapeKt.getCircleShape()), Color.m5201copywmQWz5c(color, (14 & 1) != 0 ? Color.m5205getAlphaimpl(color) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(color) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(color) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(color) : 0.0f), null, 2, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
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
                    function1 = constructor;
                    $composer3.createNode(function1);
                } else {
                    function1 = constructor;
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
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1542283523, "C170@8533L235:OmegaSetup108.kt#ekthvz");
                switch (WhenMappings.$EnumSwitchMapping$0[item.getStatus().ordinal()]) {
                    case 1:
                        check = OmegaIcons.INSTANCE.getCheck();
                        break;
                    case 4:
                        check = OmegaIcons.INSTANCE.getInfo();
                        break;
                    default:
                        check = OmegaIcons.INSTANCE.getAlert();
                        break;
                }
                OmegaIconsKt.m9205OmegaGlyphvibLBgY(check, null, null, Dp.m7946constructorimpl(14), color, false, 0L, null, false, $composer3, 3120, 484);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
                Modifier modifier$iv3 = RowScope.weight$default($this$SelfCheckRow_u24lambda_u2415, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i6 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1541940973, "C177@8867L524,183@9404L60:OmegaSetup108.kt#ekthvz");
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv$iv2 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                int $changed$iv$iv$iv4 = ((384 >> 3) & 14) | ((384 >> 3) & 112);
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, $changed$iv$iv$iv4);
                int $changed$iv$iv4 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function3 = constructor3;
                    $composer3.createNode(function3);
                } else {
                    function3 = constructor3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i8 = ((384 >> 6) & 112) | 6;
                RowScope $this$SelfCheckRow_u24lambda_u2415_u24lambda_u2413_u24lambda_u2412 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 805979057, "C178@8937L125,179@9079L28,180@9124L253:OmegaSetup108.kt#ekthvz");
                String title = item.getTitle();
                TextStyle row = OmegaType.INSTANCE.getRow();
                TextKt.m3225Text4IGK_g(title, $this$SelfCheckRow_u24lambda_u2415_u24lambda_u2413_u24lambda_u2412.weight(Modifier.INSTANCE, 1.0f, false), s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, row.m7406copyp1EtxEg((16777183 & 1) != 0 ? row.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row.spanStyle.getFontSize() : TextUnitKt.getSp(15.5d), (16777183 & 4) != 0 ? row.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? row.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row.platformStyle : null, (16777183 & 1048576) != 0 ? row.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row.paragraphStyle.getTextMotion() : null), $composer3, 0, 0, 65528);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                String zh = item.getStatus().getZh();
                TextStyle caption = OmegaType.INSTANCE.getCaption();
                long j = color;
                TextKt.m3225Text4IGK_g(zh, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.m5201copywmQWz5c(j, (14 & 1) != 0 ? Color.m5205getAlphaimpl(j) : 0.14f, (14 & 2) != 0 ? Color.m5209getRedimpl(j) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(j) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(j) : 0.0f), null, 2, null), Dp.m7946constructorimpl(7), Dp.m7946constructorimpl(1)), color, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), $composer3, 0, 0, 65528);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextKt.m3225Text4IGK_g(item.getDetail(), (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                f = item.getFix();
                $composer3.startReplaceGroup(-1574221397);
                ComposerKt.sourceInformation($composer3, "*186@9516L28,187@9557L133");
                if (f == null) {
                    $composer2 = $composer3;
                } else {
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    if (busy) {
                        label = "处理中…";
                    } else {
                        label = f.getLabel();
                    }
                    if (item.getStatus() == OmegaSelfCheck.Status.FAIL) {
                        z = true;
                    } else {
                        z = false;
                    }
                    $composer2 = $composer3;
                    OmegaFormKt.OmegaPillButton(label, null, null, z, false, !busy, function0, $composer2, ($dirty2 << 12) & 3670016, 22);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i10 = ((390 >> 6) & 112) | 6;
            RowScope $this$SelfCheckRow_u24lambda_u2416 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1557273421, "C169@8400L378,175@8787L29,176@8825L649:OmegaSetup108.kt#ekthvz");
            Modifier modifier$iv4 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), RoundedCornerShapeKt.getCircleShape()), Color.m5201copywmQWz5c(color, (14 & 1) != 0 ? Color.m5205getAlphaimpl(color) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(color) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(color) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(color) : 0.0f), null, 2, null);
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv5 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function1 = constructor;
                $composer3.createNode(function1);
            } else {
                function1 = constructor;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = ($changed$iv$iv$iv6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i12 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1542283523, "C170@8533L235:OmegaSetup108.kt#ekthvz");
            switch (WhenMappings.$EnumSwitchMapping$0[item.getStatus().ordinal()]) {
                case 1:
                    check = OmegaIcons.INSTANCE.getCheck();
                    break;
                case 4:
                    check = OmegaIcons.INSTANCE.getInfo();
                    break;
                default:
                    check = OmegaIcons.INSTANCE.getAlert();
                    break;
            }
            OmegaIconsKt.m9205OmegaGlyphvibLBgY(check, null, null, Dp.m7946constructorimpl(14), color, false, 0L, null, false, $composer3, 3120, 484);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
            Modifier modifier$iv5 = RowScope.weight$default($this$SelfCheckRow_u24lambda_u2416, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv6 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv6 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
            int i13 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i14 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1541940973, "C177@8867L524,183@9404L60:OmegaSetup108.kt#ekthvz");
            Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv$iv3 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
            int $changed$iv$iv$iv8 = ((384 >> 3) & 14) | ((384 >> 3) & 112);
            MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, $changed$iv$iv$iv8);
            int $changed$iv$iv7 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv3);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv9 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function3 = constructor3;
                $composer3.createNode(function3);
            } else {
                function3 = constructor3;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash7);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i15 = ($changed$iv$iv$iv9 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i16 = ((384 >> 6) & 112) | 6;
            RowScope $this$SelfCheckRow_u24lambda_u2415_u24lambda_u2413_u24lambda_u2413 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 805979057, "C178@8937L125,179@9079L28,180@9124L253:OmegaSetup108.kt#ekthvz");
            String title2 = item.getTitle();
            TextStyle row2 = OmegaType.INSTANCE.getRow();
            TextKt.m3225Text4IGK_g(title2, $this$SelfCheckRow_u24lambda_u2415_u24lambda_u2413_u24lambda_u2413.weight(Modifier.INSTANCE, 1.0f, false), s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, row2.m7406copyp1EtxEg((16777183 & 1) != 0 ? row2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row2.spanStyle.getFontSize() : TextUnitKt.getSp(15.5d), (16777183 & 4) != 0 ? row2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? row2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row2.platformStyle : null, (16777183 & 1048576) != 0 ? row2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row2.paragraphStyle.getTextMotion() : null), $composer3, 0, 0, 65528);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
            String zh2 = item.getStatus().getZh();
            TextStyle caption2 = OmegaType.INSTANCE.getCaption();
            long j2 = color;
            TextKt.m3225Text4IGK_g(zh2, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.m5201copywmQWz5c(j2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(j2) : 0.14f, (14 & 2) != 0 ? Color.m5209getRedimpl(j2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(j2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(j2) : 0.0f), null, 2, null), Dp.m7946constructorimpl(7), Dp.m7946constructorimpl(1)), color, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption2.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption2.platformStyle : null, (16777183 & 1048576) != 0 ? caption2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption2.paragraphStyle.getTextMotion() : null), $composer3, 0, 0, 65528);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextKt.m3225Text4IGK_g(item.getDetail(), (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            f = item.getFix();
            $composer3.startReplaceGroup(-1574221397);
            ComposerKt.sourceInformation($composer3, "*186@9516L28,187@9557L133");
            if (f == null) {
                $composer2 = $composer3;
            } else {
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                if (busy) {
                    label = "处理中…";
                } else {
                    label = f.getLabel();
                }
                if (item.getStatus() == OmegaSelfCheck.Status.FAIL) {
                    z = true;
                } else {
                    z = false;
                }
                $composer2 = $composer3;
                OmegaFormKt.OmegaPillButton(label, null, null, z, false, !busy, function0, $composer2, ($dirty2 << 12) & 3670016, 22);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaSetup108Kt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaSetup108Kt.SelfCheckRow$lambda$16(item, busy, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void OmegaA11yGuideScreen(final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-2034895333);
        ComposerKt.sourceInformation($composer2, "C(OmegaA11yGuideScreen)196@9897L7,197@9932L7,198@9956L24,199@10000L76,200@10095L42,201@10181L16,202@10223L91,202@10202L112,204@10372L3831,204@10320L3883:OmegaSetup108.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2034895333, $dirty2, -1, "com.omegabot.ui.OmegaA11yGuideScreen (OmegaSetup108.kt:195)");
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
            $composer2.startReplaceGroup(-247227110);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetup108.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(MinisAccessibilityService.INSTANCE.getInstance() != null), null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState running$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-247224104);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetup108.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState result$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            final State shizuku$delegate = SnapshotStateKt.collectAsState(ShizukuManager.INSTANCE.getSnapshot(), null, $composer2, 0, 1);
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(-247219959);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetup108.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = (Function2) new OmegaSetup108Kt$OmegaA11yGuideScreen$1$1(running$delegate, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer2, 6);
            OmegaFormKt.OmegaPageScaffold("开启无障碍", onBack, null, ComposableLambdaKt.rememberComposableLambda(-1422334301, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaSetup108Kt.OmegaA11yGuideScreen.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope OmegaPageScaffold, Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function0;
                    Intrinsics.checkNotNullParameter(OmegaPageScaffold, "$this$OmegaPageScaffold");
                    ComposerKt.sourceInformation($composer3, "C205@10427L21,205@10382L3815:OmegaSetup108.kt#ekthvz");
                    if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1422334301, $changed2, -1, "com.omegabot.ui.OmegaA11yGuideScreen.<anonymous> (OmegaSetup108.kt:205)");
                    }
                    Modifier modifier$iv = TestTagKt.testTag(PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m837paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl(16), 0.0f, 2, null)), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(28), 7, null), OmegaRoutes.A11Y_GUIDE);
                    final OmegaSkin omegaSkin = s;
                    final MutableState<Boolean> mutableState = running$delegate;
                    CoroutineScope coroutineScope = scope;
                    Context context = ctx;
                    State<ShizukuManager.Snapshot> state = shizuku$delegate;
                    MutableState<String> mutableState2 = result$delegate;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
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
                        function0 = constructor;
                        $composer3.createNode(function0);
                    } else {
                        function0 = constructor;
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
                    int i = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i2 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1803793355, "C206@10624L852,206@10569L907,218@11489L45,219@11582L1202,219@11547L1237,237@12797L46,238@12891L1063,238@12856L1098,250@13967L30,251@14010L177:OmegaSetup108.kt#ekthvz");
                    OmegaFormKt.OmegaCard(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(6), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(-1850866344, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaSetup108Kt$OmegaA11yGuideScreen$2$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope OmegaCard, Composer $composer4, int $changed3) {
                            Function0<ComposeUiNode> function1;
                            Function0<ComposeUiNode> function2;
                            Function0<ComposeUiNode> function3;
                            Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                            ComposerKt.sourceInformation($composer4, "C207@10642L820:OmegaSetup108.kt#ekthvz");
                            if (($changed3 & 17) != 16 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1850866344, $changed3, -1, "com.omegabot.ui.OmegaA11yGuideScreen.<anonymous>.<anonymous>.<anonymous> (OmegaSetup108.kt:207)");
                                }
                                Modifier modifier$iv2 = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16));
                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                OmegaSkin omegaSkin2 = omegaSkin;
                                MutableState<Boolean> mutableState3 = mutableState;
                                ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                int $changed$iv$iv2 = (390 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                                CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer4.startReusableNode();
                                if ($composer4.getInserting()) {
                                    function1 = constructor2;
                                    $composer4.createNode(function1);
                                } else {
                                    function1 = constructor2;
                                    $composer4.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer4);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                int i4 = ((390 >> 6) & 112) | 6;
                                RowScope $this$invoke_u24lambda_u242 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer4, 520051706, "C208@10741L315,211@11077L29,212@11127L317:OmegaSetup108.kt#ekthvz");
                                Modifier modifierClip = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(40)), RoundedCornerShapeKt.getCircleShape());
                                long jM9387getOk0d7_KjU = OmegaSetup108Kt.OmegaA11yGuideScreen$lambda$18(mutableState3) ? omegaSkin2.m9387getOk0d7_KjU() : omegaSkin2.m9391getWarn0d7_KjU();
                                Modifier modifier$iv3 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM9387getOk0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9387getOk0d7_KjU) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9387getOk0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9387getOk0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9387getOk0d7_KjU) : 0.0f), null, 2, null);
                                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                                ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                int $changed$iv$iv3 = (48 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                                CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
                                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer4.startReusableNode();
                                if ($composer4.getInserting()) {
                                    function2 = constructor3;
                                    $composer4.createNode(function2);
                                } else {
                                    function2 = constructor3;
                                    $composer4.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                int i6 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer4, -1836832480, "C209@10912L122:OmegaSetup108.kt#ekthvz");
                                OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaSetup108Kt.OmegaA11yGuideScreen$lambda$18(mutableState3) ? OmegaIcons.INSTANCE.getCheck() : OmegaIcons.INSTANCE.getShield(), null, null, Dp.m7946constructorimpl(22), OmegaSetup108Kt.OmegaA11yGuideScreen$lambda$18(mutableState3) ? omegaSkin2.m9387getOk0d7_KjU() : omegaSkin2.m9391getWarn0d7_KjU(), false, 0L, null, false, $composer4, 3120, 484);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                $composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer4, 6);
                                Modifier modifier$iv4 = RowScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null);
                                ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                int $changed$iv$iv4 = (0 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                                CompositionLocalMap localMap$iv$iv4 = $composer4.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer4, modifier$iv4);
                                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer4.startReusableNode();
                                if ($composer4.getInserting()) {
                                    function3 = constructor4;
                                    $composer4.createNode(function3);
                                } else {
                                    function3 = constructor4;
                                    $composer4.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer4);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                int i8 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer4, -1836561943, "C213@11181L102,214@11308L114:OmegaSetup108.kt#ekthvz");
                                String str = OmegaSetup108Kt.OmegaA11yGuideScreen$lambda$18(mutableState3) ? "无障碍已开启" : "无障碍未开启";
                                TextStyle row = OmegaType.INSTANCE.getRow();
                                TextKt.m3225Text4IGK_g(str, (Modifier) null, omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, row.m7406copyp1EtxEg((16777183 & 1) != 0 ? row.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row.spanStyle.getFontSize() : TextUnitKt.getSp(18), (16777183 & 4) != 0 ? row.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? row.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row.platformStyle : null, (16777183 & 1048576) != 0 ? row.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row.paragraphStyle.getTextMotion() : null), $composer4, 0, 0, 65530);
                                TextKt.m3225Text4IGK_g(OmegaSetup108Kt.OmegaA11yGuideScreen$lambda$18(mutableState3) ? "Omega 可以读屏、点按、输入（操控手机）" : "开启后 Omega 才能替你操作其他应用", (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer4, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                $composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                $composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54), $composer3, 54, 0);
                    OmegaFormKt.OmegaSectionTitle("方法一 · 用 Shizuku 一键开启（推荐）", null, null, null, $composer3, 6, 14);
                    OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(-833523327, true, new OmegaSetup108Kt$OmegaA11yGuideScreen$2$1$2(omegaSkin, coroutineScope, context, state, mutableState2, mutableState), $composer3, 54), $composer3, 54, 0);
                    OmegaFormKt.OmegaSectionTitle("方法二 · 手动开启（侧载安装先放行「受限设置」）", null, null, null, $composer3, 6, 14);
                    OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(348709408, true, new OmegaSetup108Kt$OmegaA11yGuideScreen$2$1$3(context), $composer3, 54), $composer3, 54, 0);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
                    TextKt.m3225Text4IGK_g("无障碍只用于你让 Omega 做的操作：读屏、点按、输入、截图。遇到支付、密码、验证码页面，Omega 会自动暂停等你确认。", PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(6), 0.0f, 2, null), omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, 54, 0, 65528);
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
            }, $composer2, 54), $composer2, (($dirty2 << 3) & 112) | 3078, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaSetup108Kt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaSetup108Kt.OmegaA11yGuideScreen$lambda$25(onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaA11yGuideScreen$lambda$18(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaA11yGuideScreen$lambda$19(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaA11yGuideScreen$lambda$21(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShizukuManager.Snapshot OmegaA11yGuideScreen$lambda$23(State<ShizukuManager.Snapshot> state) {
        Object thisObj$iv = state.getValue();
        return (ShizukuManager.Snapshot) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:103:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:106:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:107:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:110:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:114:0x0704 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:121:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:124:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:125:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:128:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:129:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:132:0x083b  */
    /* JADX WARN: Code duplicated, block: B:133:0x0840  */
    /* JADX WARN: Code duplicated, block: B:136:0x086d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0883  */
    /* JADX WARN: Code duplicated, block: B:140:0x0939  */
    /* JADX WARN: Code duplicated, block: B:143:0x0977  */
    /* JADX WARN: Code duplicated, block: B:67:0x0258  */
    /* JADX WARN: Code duplicated, block: B:70:0x0264  */
    /* JADX WARN: Code duplicated, block: B:71:0x026a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0422  */
    /* JADX WARN: Code duplicated, block: B:85:0x042e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0434  */
    /* JADX WARN: Code duplicated, block: B:89:0x0467  */
    /* JADX WARN: Code duplicated, block: B:92:0x047a  */
    /* JADX WARN: Code duplicated, block: B:93:0x047d  */
    /* JADX WARN: Code duplicated, block: B:97:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:99:0x05e6  */
    public static final void GuideStep(final int n, final String title, final String body, final List<String> list, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function1;
        Arrangement.Horizontal horizontalArrangement$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        MeasurePolicy measurePolicy$iv2;
        Composer $composer2;
        long j;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function4;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        ColumnScope $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428;
        List<String> $this$forEachIndexed$iv;
        int $i$f$forEachIndexed;
        int index$iv;
        int i;
        boolean hl;
        FontWeight.Companion companion;
        FontWeight normal;
        long jM9384getInk0d7_KjU;
        long jM5238getTransparent0d7_KjU;
        Composer $composer3 = $composer.startRestartGroup(85591923);
        ComposerKt.sourceInformation($composer3, "C(GuideStep)P(2,4)260@14446L7,261@14458L1767:OmegaSetup108.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(n) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(title) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(body) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(list) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer3 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(85591923, $dirty2, -1, "com.omegabot.ui.GuideStep (OmegaSetup108.kt:259)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function1 = constructor4;
                $composer3.createNode(function1);
            } else {
                function1 = constructor4;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                horizontalArrangement$iv = horizontalArrangement$iv2;
            } else {
                horizontalArrangement$iv = horizontalArrangement$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i2 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i3 = ((384 >> 6) & 112) | 6;
                RowScope $this$GuideStep_u24lambda_u2430 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1041613899, "C262@14507L218,265@14734L29,266@14772L1447:OmegaSetup108.kt#ekthvz");
                Modifier modifier$iv2 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(26)), RoundedCornerShapeKt.getCircleShape()), s.m9377getAccent0d7_KjU(), null, 2, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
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
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i5 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1589445760, "C263@14623L92:OmegaSetup108.kt#ekthvz");
                String strValueOf = String.valueOf(n);
                TextStyle caption = OmegaType.INSTANCE.getCaption();
                TextKt.m3225Text4IGK_g(strValueOf, (Modifier) null, s.m9388getOnAccent0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), $composer3, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
                Modifier modifier$iv3 = RowScope.weight$default($this$GuideStep_u24lambda_u2430, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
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
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    measurePolicy$iv2 = measurePolicy$iv;
                } else {
                    measurePolicy$iv2 = measurePolicy$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i7 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1589215895, "C267@14814L74,268@14901L53:OmegaSetup108.kt#ekthvz");
                    TextStyle row = OmegaType.INSTANCE.getRow();
                    TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, row.m7406copyp1EtxEg((16777183 & 1) != 0 ? row.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row.spanStyle.getFontSize() : TextUnitKt.getSp(15.5d), (16777183 & 4) != 0 ? row.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? row.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row.platformStyle : null, (16777183 & 1048576) != 0 ? row.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row.paragraphStyle.getTextMotion() : null), $composer3, ($dirty2 >> 3) & 14, 0, 65530);
                    TextKt.m3225Text4IGK_g(body, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, ($dirty2 >> 6) & 14, 0, 65530);
                    $composer3.startReplaceGroup(-1159638943);
                    ComposerKt.sourceInformation($composer3, "270@15003L29,271@15049L1013,283@16079L29,284@16125L70");
                    if (list != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        Modifier modifierClip = ClipKt.clip(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(190)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(14)));
                        if (s.getDark()) {
                            j = 4280032288L;
                        } else {
                            j = 4294111989L;
                        }
                        Modifier modifier$iv4 = PaddingKt.m835padding3ABfNKs(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, ColorKt.Color(j), null, 2, null), Dp.m7946constructorimpl(1), s.m9381getEdge0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(14))), Dp.m7946constructorimpl(10));
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv4 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i8 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        int i9 = ((48 >> 6) & 112) | 6;
                        $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1880515221, "C276@15396L144:OmegaSetup108.kt#ekthvz");
                        Modifier modifierClip2 = ClipKt.clip(SizeKt.m873height3ABfNKs(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(44)), Dp.m7946constructorimpl(4)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(2)));
                        long jM9385getInk20d7_KjU = s.m9385getInk20d7_KjU();
                        BoxKt.Box($this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428.align(BackgroundKt.m260backgroundbw27NRU$default(modifierClip2, Color.m5201copywmQWz5c(jM9385getInk20d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9385getInk20d7_KjU) : 0.4f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9385getInk20d7_KjU) : 0.0f), null, 2, null), Alignment.INSTANCE.getCenterHorizontally()), $composer3, 0);
                        $composer3.startReplaceGroup(891951044);
                        ComposerKt.sourceInformation($composer3, "*279@15671L351");
                        $this$forEachIndexed$iv = list;
                        $i$f$forEachIndexed = 0;
                        index$iv = 0;
                        for (Object item$iv : $this$forEachIndexed$iv) {
                            int index$iv2 = index$iv + 1;
                            if (index$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            String line = (String) item$iv;
                            i = index$iv;
                            ColumnScope $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2429 = $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428;
                            if (i == CollectionsKt.getLastIndex(list)) {
                                hl = true;
                            } else {
                                hl = false;
                            }
                            TextStyle caption2 = OmegaType.INSTANCE.getCaption();
                            companion = FontWeight.INSTANCE;
                            if (hl) {
                                normal = companion.getBold();
                            } else {
                                normal = companion.getNormal();
                            }
                            TextStyle textStyleM7406copyp1EtxEg = caption2.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption2.spanStyle.getFontWeight() : normal, (16777183 & 8) != 0 ? caption2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption2.platformStyle : null, (16777183 & 1048576) != 0 ? caption2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption2.paragraphStyle.getTextMotion() : null);
                            if (hl) {
                                jM9384getInk0d7_KjU = s.m9377getAccent0d7_KjU();
                            } else {
                                jM9384getInk0d7_KjU = s.m9384getInk0d7_KjU();
                            }
                            long j2 = jM9384getInk0d7_KjU;
                            Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                            int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                            Modifier modifierClip3 = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
                            if (hl) {
                                long jM9377getAccent0d7_KjU = s.m9377getAccent0d7_KjU();
                                jM5238getTransparent0d7_KjU = Color.m5201copywmQWz5c(jM9377getAccent0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9377getAccent0d7_KjU) : 0.14f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9377getAccent0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9377getAccent0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9377getAccent0d7_KjU) : 0.0f);
                            } else {
                                jM5238getTransparent0d7_KjU = Color.INSTANCE.m5238getTransparent0d7_KjU();
                            }
                            TextKt.m3225Text4IGK_g(line, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip3, jM5238getTransparent0d7_KjU, null, 2, null), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(4)), j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg, $composer3, 0, 0, 65528);
                            index$iv = index$iv2;
                            $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428 = $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2429;
                            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                            $i$f$forEachIndexed = $i$f$forEachIndexed2;
                            s = s;
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                        $composer2 = $composer3;
                        OmegaFormKt.OmegaPillButton("去打开", null, OmegaIcons.INSTANCE.getChevRight(), false, false, false, function0, $composer2, (($dirty2 << 6) & 3670016) | 390, 58);
                    } else {
                        $composer2 = $composer3;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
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
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i11 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1589215895, "C267@14814L74,268@14901L53:OmegaSetup108.kt#ekthvz");
                TextStyle row2 = OmegaType.INSTANCE.getRow();
                TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, row2.m7406copyp1EtxEg((16777183 & 1) != 0 ? row2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row2.spanStyle.getFontSize() : TextUnitKt.getSp(15.5d), (16777183 & 4) != 0 ? row2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? row2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row2.platformStyle : null, (16777183 & 1048576) != 0 ? row2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row2.paragraphStyle.getTextMotion() : null), $composer3, ($dirty2 >> 3) & 14, 0, 65530);
                TextKt.m3225Text4IGK_g(body, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, ($dirty2 >> 6) & 14, 0, 65530);
                $composer3.startReplaceGroup(-1159638943);
                ComposerKt.sourceInformation($composer3, "270@15003L29,271@15049L1013,283@16079L29,284@16125L70");
                if (list != null) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    Modifier modifierClip4 = ClipKt.clip(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(190)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(14)));
                    if (s.getDark()) {
                        j = 4280032288L;
                    } else {
                        j = 4294111989L;
                    }
                    Modifier modifier$iv5 = PaddingKt.m835padding3ABfNKs(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(modifierClip4, ColorKt.Color(j), null, 2, null), Dp.m7946constructorimpl(1), s.m9381getEdge0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(14))), Dp.m7946constructorimpl(10));
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv5 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash5);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i12 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    int i13 = ((48 >> 6) & 112) | 6;
                    $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1880515221, "C276@15396L144:OmegaSetup108.kt#ekthvz");
                    Modifier modifierClip5 = ClipKt.clip(SizeKt.m873height3ABfNKs(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(44)), Dp.m7946constructorimpl(4)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(2)));
                    long jM9385getInk20d7_KjU2 = s.m9385getInk20d7_KjU();
                    BoxKt.Box($this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428.align(BackgroundKt.m260backgroundbw27NRU$default(modifierClip5, Color.m5201copywmQWz5c(jM9385getInk20d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9385getInk20d7_KjU2) : 0.4f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9385getInk20d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9385getInk20d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9385getInk20d7_KjU2) : 0.0f), null, 2, null), Alignment.INSTANCE.getCenterHorizontally()), $composer3, 0);
                    $composer3.startReplaceGroup(891951044);
                    ComposerKt.sourceInformation($composer3, "*279@15671L351");
                    $this$forEachIndexed$iv = list;
                    $i$f$forEachIndexed = 0;
                    index$iv = 0;
                    while (r60.hasNext()) {
                        int index$iv3 = index$iv + 1;
                        if (index$iv < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        String line2 = (String) item$iv;
                        i = index$iv;
                        ColumnScope $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u24210 = $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428;
                        if (i == CollectionsKt.getLastIndex(list)) {
                            hl = true;
                        } else {
                            hl = false;
                        }
                        TextStyle caption3 = OmegaType.INSTANCE.getCaption();
                        companion = FontWeight.INSTANCE;
                        if (hl) {
                            normal = companion.getBold();
                        } else {
                            normal = companion.getNormal();
                        }
                        TextStyle textStyleM7406copyp1EtxEg2 = caption3.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption3.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption3.spanStyle.getFontWeight() : normal, (16777183 & 8) != 0 ? caption3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption3.platformStyle : null, (16777183 & 1048576) != 0 ? caption3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption3.paragraphStyle.getTextMotion() : null);
                        if (hl) {
                            jM9384getInk0d7_KjU = s.m9377getAccent0d7_KjU();
                        } else {
                            jM9384getInk0d7_KjU = s.m9384getInk0d7_KjU();
                        }
                        long j3 = jM9384getInk0d7_KjU;
                        Iterable $this$forEachIndexed$iv3 = $this$forEachIndexed$iv;
                        int $i$f$forEachIndexed3 = $i$f$forEachIndexed;
                        Modifier modifierClip6 = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
                        if (hl) {
                            long jM9377getAccent0d7_KjU2 = s.m9377getAccent0d7_KjU();
                            jM5238getTransparent0d7_KjU = Color.m5201copywmQWz5c(jM9377getAccent0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9377getAccent0d7_KjU2) : 0.14f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9377getAccent0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9377getAccent0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9377getAccent0d7_KjU2) : 0.0f);
                        } else {
                            jM5238getTransparent0d7_KjU = Color.INSTANCE.m5238getTransparent0d7_KjU();
                        }
                        TextKt.m3225Text4IGK_g(line2, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip6, jM5238getTransparent0d7_KjU, null, 2, null), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(4)), j3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg2, $composer3, 0, 0, 65528);
                        index$iv = index$iv3;
                        $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428 = $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u24210;
                        $this$forEachIndexed$iv = $this$forEachIndexed$iv3;
                        $i$f$forEachIndexed = $i$f$forEachIndexed3;
                        s = s;
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                    $composer2 = $composer3;
                    OmegaFormKt.OmegaPillButton("去打开", null, OmegaIcons.INSTANCE.getChevRight(), false, false, false, function0, $composer2, (($dirty2 << 6) & 3670016) | 390, 58);
                } else {
                    $composer2 = $composer3;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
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
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i15 = ((384 >> 6) & 112) | 6;
            RowScope $this$GuideStep_u24lambda_u2431 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1041613899, "C262@14507L218,265@14734L29,266@14772L1447:OmegaSetup108.kt#ekthvz");
            Modifier modifier$iv6 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(26)), RoundedCornerShapeKt.getCircleShape()), s.m9377getAccent0d7_KjU(), null, 2, null);
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv6 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash6);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
            int i16 = ($changed$iv$iv$iv6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i17 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1589445760, "C263@14623L92:OmegaSetup108.kt#ekthvz");
            String strValueOf2 = String.valueOf(n);
            TextStyle caption4 = OmegaType.INSTANCE.getCaption();
            TextKt.m3225Text4IGK_g(strValueOf2, (Modifier) null, s.m9388getOnAccent0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption4.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption4.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption4.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption4.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption4.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption4.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption4.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption4.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption4.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption4.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption4.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption4.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption4.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption4.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption4.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption4.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption4.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption4.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption4.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption4.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption4.platformStyle : null, (16777183 & 1048576) != 0 ? caption4.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption4.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption4.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption4.paragraphStyle.getTextMotion() : null), $composer3, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
            Modifier modifier$iv7 = RowScope.weight$default($this$GuideStep_u24lambda_u2431, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
            measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv7 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv2 = measurePolicy$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i18 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i19 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1589215895, "C267@14814L74,268@14901L53:OmegaSetup108.kt#ekthvz");
                TextStyle row3 = OmegaType.INSTANCE.getRow();
                TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, row3.m7406copyp1EtxEg((16777183 & 1) != 0 ? row3.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row3.spanStyle.getFontSize() : TextUnitKt.getSp(15.5d), (16777183 & 4) != 0 ? row3.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? row3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row3.platformStyle : null, (16777183 & 1048576) != 0 ? row3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row3.paragraphStyle.getTextMotion() : null), $composer3, ($dirty2 >> 3) & 14, 0, 65530);
                TextKt.m3225Text4IGK_g(body, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, ($dirty2 >> 6) & 14, 0, 65530);
                $composer3.startReplaceGroup(-1159638943);
                ComposerKt.sourceInformation($composer3, "270@15003L29,271@15049L1013,283@16079L29,284@16125L70");
                if (list != null) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    Modifier modifierClip7 = ClipKt.clip(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(190)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(14)));
                    if (s.getDark()) {
                        j = 4280032288L;
                    } else {
                        j = 4294111989L;
                    }
                    Modifier modifier$iv8 = PaddingKt.m835padding3ABfNKs(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(modifierClip7, ColorKt.Color(j), null, 2, null), Dp.m7946constructorimpl(1), s.m9381getEdge0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(14))), Dp.m7946constructorimpl(10));
                    Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv8 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash8);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                    int i110 = ($changed$iv$iv$iv8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    int i111 = ((48 >> 6) & 112) | 6;
                    $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1880515221, "C276@15396L144:OmegaSetup108.kt#ekthvz");
                    Modifier modifierClip8 = ClipKt.clip(SizeKt.m873height3ABfNKs(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(44)), Dp.m7946constructorimpl(4)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(2)));
                    long jM9385getInk20d7_KjU3 = s.m9385getInk20d7_KjU();
                    BoxKt.Box($this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428.align(BackgroundKt.m260backgroundbw27NRU$default(modifierClip8, Color.m5201copywmQWz5c(jM9385getInk20d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9385getInk20d7_KjU3) : 0.4f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9385getInk20d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9385getInk20d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9385getInk20d7_KjU3) : 0.0f), null, 2, null), Alignment.INSTANCE.getCenterHorizontally()), $composer3, 0);
                    $composer3.startReplaceGroup(891951044);
                    ComposerKt.sourceInformation($composer3, "*279@15671L351");
                    $this$forEachIndexed$iv = list;
                    $i$f$forEachIndexed = 0;
                    index$iv = 0;
                    while (r60.hasNext()) {
                        int index$iv4 = index$iv + 1;
                        if (index$iv < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        String line3 = (String) item$iv;
                        i = index$iv;
                        ColumnScope $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u24211 = $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428;
                        if (i == CollectionsKt.getLastIndex(list)) {
                            hl = true;
                        } else {
                            hl = false;
                        }
                        TextStyle caption5 = OmegaType.INSTANCE.getCaption();
                        companion = FontWeight.INSTANCE;
                        if (hl) {
                            normal = companion.getBold();
                        } else {
                            normal = companion.getNormal();
                        }
                        TextStyle textStyleM7406copyp1EtxEg3 = caption5.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption5.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption5.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption5.spanStyle.getFontWeight() : normal, (16777183 & 8) != 0 ? caption5.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption5.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption5.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption5.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption5.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption5.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption5.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption5.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption5.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption5.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption5.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption5.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption5.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption5.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption5.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption5.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption5.platformStyle : null, (16777183 & 1048576) != 0 ? caption5.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption5.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption5.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption5.paragraphStyle.getTextMotion() : null);
                        if (hl) {
                            jM9384getInk0d7_KjU = s.m9377getAccent0d7_KjU();
                        } else {
                            jM9384getInk0d7_KjU = s.m9384getInk0d7_KjU();
                        }
                        long j4 = jM9384getInk0d7_KjU;
                        Iterable $this$forEachIndexed$iv4 = $this$forEachIndexed$iv;
                        int $i$f$forEachIndexed4 = $i$f$forEachIndexed;
                        Modifier modifierClip9 = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
                        if (hl) {
                            long jM9377getAccent0d7_KjU3 = s.m9377getAccent0d7_KjU();
                            jM5238getTransparent0d7_KjU = Color.m5201copywmQWz5c(jM9377getAccent0d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9377getAccent0d7_KjU3) : 0.14f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9377getAccent0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9377getAccent0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9377getAccent0d7_KjU3) : 0.0f);
                        } else {
                            jM5238getTransparent0d7_KjU = Color.INSTANCE.m5238getTransparent0d7_KjU();
                        }
                        TextKt.m3225Text4IGK_g(line3, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip9, jM5238getTransparent0d7_KjU, null, 2, null), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(4)), j4, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg3, $composer3, 0, 0, 65528);
                        index$iv = index$iv4;
                        $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428 = $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u24211;
                        $this$forEachIndexed$iv = $this$forEachIndexed$iv4;
                        $i$f$forEachIndexed = $i$f$forEachIndexed4;
                        s = s;
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                    $composer2 = $composer3;
                    OmegaFormKt.OmegaPillButton("去打开", null, OmegaIcons.INSTANCE.getChevRight(), false, false, false, function0, $composer2, (($dirty2 << 6) & 3670016) | 390, 58);
                } else {
                    $composer2 = $composer3;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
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
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv2 = measurePolicy$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash7);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i112 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            int i113 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1589215895, "C267@14814L74,268@14901L53:OmegaSetup108.kt#ekthvz");
            TextStyle row4 = OmegaType.INSTANCE.getRow();
            TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, row4.m7406copyp1EtxEg((16777183 & 1) != 0 ? row4.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row4.spanStyle.getFontSize() : TextUnitKt.getSp(15.5d), (16777183 & 4) != 0 ? row4.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? row4.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row4.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row4.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row4.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row4.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row4.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row4.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row4.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row4.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row4.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row4.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row4.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row4.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row4.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row4.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row4.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row4.platformStyle : null, (16777183 & 1048576) != 0 ? row4.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row4.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row4.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row4.paragraphStyle.getTextMotion() : null), $composer3, ($dirty2 >> 3) & 14, 0, 65530);
            TextKt.m3225Text4IGK_g(body, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, ($dirty2 >> 6) & 14, 0, 65530);
            $composer3.startReplaceGroup(-1159638943);
            ComposerKt.sourceInformation($composer3, "270@15003L29,271@15049L1013,283@16079L29,284@16125L70");
            if (list != null) {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                Modifier modifierClip10 = ClipKt.clip(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(190)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(14)));
                if (s.getDark()) {
                    j = 4280032288L;
                } else {
                    j = 4294111989L;
                }
                Modifier modifier$iv9 = PaddingKt.m835padding3ABfNKs(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(modifierClip10, ColorKt.Color(j), null, 2, null), Dp.m7946constructorimpl(1), s.m9381getEdge0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(14))), Dp.m7946constructorimpl(10));
                Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv6 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv9 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash9);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                int i114 = ($changed$iv$iv$iv9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i115 = ((48 >> 6) & 112) | 6;
                $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1880515221, "C276@15396L144:OmegaSetup108.kt#ekthvz");
                Modifier modifierClip11 = ClipKt.clip(SizeKt.m873height3ABfNKs(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(44)), Dp.m7946constructorimpl(4)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(2)));
                long jM9385getInk20d7_KjU4 = s.m9385getInk20d7_KjU();
                BoxKt.Box($this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428.align(BackgroundKt.m260backgroundbw27NRU$default(modifierClip11, Color.m5201copywmQWz5c(jM9385getInk20d7_KjU4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9385getInk20d7_KjU4) : 0.4f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9385getInk20d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9385getInk20d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9385getInk20d7_KjU4) : 0.0f), null, 2, null), Alignment.INSTANCE.getCenterHorizontally()), $composer3, 0);
                $composer3.startReplaceGroup(891951044);
                ComposerKt.sourceInformation($composer3, "*279@15671L351");
                $this$forEachIndexed$iv = list;
                $i$f$forEachIndexed = 0;
                index$iv = 0;
                while (r60.hasNext()) {
                    int index$iv5 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String line4 = (String) item$iv;
                    i = index$iv;
                    ColumnScope $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u24212 = $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428;
                    if (i == CollectionsKt.getLastIndex(list)) {
                        hl = true;
                    } else {
                        hl = false;
                    }
                    TextStyle caption6 = OmegaType.INSTANCE.getCaption();
                    companion = FontWeight.INSTANCE;
                    if (hl) {
                        normal = companion.getBold();
                    } else {
                        normal = companion.getNormal();
                    }
                    TextStyle textStyleM7406copyp1EtxEg4 = caption6.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption6.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption6.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption6.spanStyle.getFontWeight() : normal, (16777183 & 8) != 0 ? caption6.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption6.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption6.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption6.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption6.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption6.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption6.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption6.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption6.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption6.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption6.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption6.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption6.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption6.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption6.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption6.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption6.platformStyle : null, (16777183 & 1048576) != 0 ? caption6.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption6.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption6.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption6.paragraphStyle.getTextMotion() : null);
                    if (hl) {
                        jM9384getInk0d7_KjU = s.m9377getAccent0d7_KjU();
                    } else {
                        jM9384getInk0d7_KjU = s.m9384getInk0d7_KjU();
                    }
                    long j5 = jM9384getInk0d7_KjU;
                    Iterable $this$forEachIndexed$iv5 = $this$forEachIndexed$iv;
                    int $i$f$forEachIndexed5 = $i$f$forEachIndexed;
                    Modifier modifierClip12 = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
                    if (hl) {
                        long jM9377getAccent0d7_KjU4 = s.m9377getAccent0d7_KjU();
                        jM5238getTransparent0d7_KjU = Color.m5201copywmQWz5c(jM9377getAccent0d7_KjU4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9377getAccent0d7_KjU4) : 0.14f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9377getAccent0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9377getAccent0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9377getAccent0d7_KjU4) : 0.0f);
                    } else {
                        jM5238getTransparent0d7_KjU = Color.INSTANCE.m5238getTransparent0d7_KjU();
                    }
                    TextKt.m3225Text4IGK_g(line4, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip12, jM5238getTransparent0d7_KjU, null, 2, null), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(4)), j5, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg4, $composer3, 0, 0, 65528);
                    index$iv = index$iv5;
                    $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428 = $this$GuideStep_u24lambda_u2430_u24lambda_u2429_u24lambda_u24212;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv5;
                    $i$f$forEachIndexed = $i$f$forEachIndexed5;
                    s = s;
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                $composer2 = $composer3;
                OmegaFormKt.OmegaPillButton("去打开", null, OmegaIcons.INSTANCE.getChevRight(), false, false, false, function0, $composer2, (($dirty2 << 6) & 3670016) | 390, 58);
            } else {
                $composer2 = $composer3;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaSetup108Kt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaSetup108Kt.GuideStep$lambda$31(n, title, body, list, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void OmegaPermissionsHubScreen(final NavController nav, final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(nav, "nav");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(-620570891);
        ComposerKt.sourceInformation($composer3, "C(OmegaPermissionsHubScreen)294@16440L7,295@16475L7,296@16529L16,298@16666L3021,298@16613L3074:OmegaSetup108.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(nav) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-620570891, $dirty2, -1, "com.omegabot.ui.OmegaPermissionsHubScreen (OmegaSetup108.kt:293)");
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
            final State autonomy$delegate = SnapshotStateKt.collectAsState(OmegaControl.INSTANCE.getAutonomyFlow(), null, $composer3, 0, 1);
            final boolean a11y = MinisAccessibilityService.INSTANCE.getInstance() != null;
            $composer2 = $composer3;
            OmegaFormKt.OmegaPageScaffold("权限与自动化", onBack, null, ComposableLambdaKt.rememberComposableLambda(-634140307, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaSetup108Kt.OmegaPermissionsHubScreen.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope OmegaPageScaffold, Composer $composer4, int $changed2) {
                    Function0<ComposeUiNode> function0;
                    Intrinsics.checkNotNullParameter(OmegaPageScaffold, "$this$OmegaPageScaffold");
                    ComposerKt.sourceInformation($composer4, "C299@16721L21,299@16676L3005:OmegaSetup108.kt#ekthvz");
                    if (($changed2 & 17) == 16 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-634140307, $changed2, -1, "com.omegabot.ui.OmegaPermissionsHubScreen.<anonymous> (OmegaSetup108.kt:299)");
                    }
                    Modifier modifier$iv = TestTagKt.testTag(PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m837paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer4, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl(16), 0.0f, 2, null)), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(28), 7, null), OmegaRoutes.PERMS_HUB);
                    OmegaSkin omegaSkin = s;
                    Context context = ctx;
                    State<Integer> state = autonomy$delegate;
                    boolean z = a11y;
                    NavController navController = nav;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        function0 = constructor;
                        $composer4.createNode(function0);
                    } else {
                        function0 = constructor;
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i2 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -2053166035, "C300@16862L31,301@16941L1553,301@16906L1588,325@18507L25,326@18580L543,326@18545L578,333@19136L31,334@19215L456,334@19180L491:OmegaSetup108.kt#ekthvz");
                    OmegaFormKt.OmegaSectionTitle("自治等级（唯一开关）", null, null, null, $composer4, 6, 14);
                    OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(-366314344, true, new OmegaSetup108Kt$OmegaPermissionsHubScreen$1$1$1(omegaSkin, context, state), $composer4, 54), $composer4, 54, 0);
                    OmegaFormKt.OmegaSectionTitle("系统授权", null, null, null, $composer4, 6, 14);
                    OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(201516495, true, new OmegaSetup108Kt$OmegaPermissionsHubScreen$1$1$2(z, omegaSkin, navController), $composer4, 54), $composer4, 54, 0);
                    OmegaFormKt.OmegaSectionTitle("Agent 能做什么", null, null, null, $composer4, 6, 14);
                    OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(1467587280, true, new OmegaSetup108Kt$OmegaPermissionsHubScreen$1$1$3(navController), $composer4, 54), $composer4, 54, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), $composer3, ($dirty2 & 112) | 3078, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaSetup108Kt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaSetup108Kt.OmegaPermissionsHubScreen$lambda$33(nav, onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OmegaPermissionsHubScreen$lambda$32(State<Integer> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:76:0x046a  */
    /* JADX INFO: renamed from: HubRow-gKt5lHk, reason: not valid java name */
    public static final void m9311HubRowgKt5lHk(final String title, final String sub, final Color dot, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function1;
        MeasurePolicy measurePolicy$iv;
        CompositionLocalMap localMap$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(401837198);
        ComposerKt.sourceInformation($composer2, "C(HubRow)P(3,2,0:c#ui.graphics.Color)347@19813L7,348@19825L554:OmegaSetup108.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(sub) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(dot) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(401837198, $dirty2, -1, "com.omegabot.ui.HubRow (OmegaSetup108.kt:346)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, false, function0, 3, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(13));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((384 >> 6) & 112) | 6;
            RowScope $this$HubRow_gKt5lHk_u24lambda_u2435 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 808827390, "C350@20106L191,354@20306L67:OmegaSetup108.kt#ekthvz");
            $composer2.startReplaceGroup(-1082287727);
            ComposerKt.sourceInformation($composer2, "349@20006L58,349@20066L29");
            if (dot != null) {
                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), RoundedCornerShapeKt.getCircleShape()), dot.m5213unboximpl(), null, 2, null), $composer2, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer2, 6);
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv2 = RowScope.weight$default($this$HubRow_gKt5lHk_u24lambda_u2435, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv = measurePolicy$iv3;
                localMap$iv$iv = localMap$iv$iv3;
            } else {
                measurePolicy$iv = measurePolicy$iv3;
                localMap$iv$iv = localMap$iv$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -27752874, "C351@20148L74,352@20235L52:OmegaSetup108.kt#ekthvz");
                TextStyle row = OmegaType.INSTANCE.getRow();
                TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, row.m7406copyp1EtxEg((16777183 & 1) != 0 ? row.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row.spanStyle.getFontSize() : TextUnitKt.getSp(15.5d), (16777183 & 4) != 0 ? row.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? row.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row.platformStyle : null, (16777183 & 1048576) != 0 ? row.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row.paragraphStyle.getTextMotion() : null), $composer2, $dirty2 & 14, 0, 65530);
                TextKt.m3225Text4IGK_g(sub, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, ($dirty2 >> 3) & 14, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getChevRight(), null, null, Dp.m7946constructorimpl(18), s.m9385getInk20d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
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
            ComposerKt.sourceInformationMarkerStart($composer2, -27752874, "C351@20148L74,352@20235L52:OmegaSetup108.kt#ekthvz");
            TextStyle row2 = OmegaType.INSTANCE.getRow();
            TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, row2.m7406copyp1EtxEg((16777183 & 1) != 0 ? row2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row2.spanStyle.getFontSize() : TextUnitKt.getSp(15.5d), (16777183 & 4) != 0 ? row2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? row2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row2.platformStyle : null, (16777183 & 1048576) != 0 ? row2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row2.paragraphStyle.getTextMotion() : null), $composer2, $dirty2 & 14, 0, 65530);
            TextKt.m3225Text4IGK_g(sub, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, ($dirty2 >> 3) & 14, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getChevRight(), null, null, Dp.m7946constructorimpl(18), s.m9385getInk20d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaSetup108Kt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaSetup108Kt.HubRow_gKt5lHk$lambda$36(title, sub, dot, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void OmegaPcLinkScreen(final NavController nav, final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(nav, "nav");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-1634332999);
        ComposerKt.sourceInformation($composer2, "C(OmegaPcLinkScreen)362@20584L7,363@20647L1475,363@20596L1526:OmegaSetup108.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(nav) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1634332999, $dirty2, -1, "com.omegabot.ui.OmegaPcLinkScreen (OmegaSetup108.kt:361)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final OmegaSkin s = (OmegaSkin) objConsume;
            OmegaFormKt.OmegaPageScaffold("连接电脑", onBack, null, ComposableLambdaKt.rememberComposableLambda(-1774388943, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaSetup108Kt.OmegaPcLinkScreen.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope OmegaPageScaffold, Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function0;
                    Intrinsics.checkNotNullParameter(OmegaPageScaffold, "$this$OmegaPageScaffold");
                    ComposerKt.sourceInformation($composer3, "C364@20702L21,364@20657L1459:OmegaSetup108.kt#ekthvz");
                    if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1774388943, $changed2, -1, "com.omegabot.ui.OmegaPcLinkScreen.<anonymous> (OmegaSetup108.kt:364)");
                    }
                    Modifier modifier$iv = TestTagKt.testTag(PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m837paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl(16), 0.0f, 2, null)), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(28), 7, null), OmegaRoutes.PC_LINK);
                    final OmegaSkin omegaSkin = s;
                    NavController navController = nav;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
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
                        function0 = constructor;
                        $composer3.createNode(function0);
                    } else {
                        function0 = constructor;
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
                    int i = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i2 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -81446247, "C365@20896L443,365@20841L498,373@21352L29,374@21429L677,374@21394L712:OmegaSetup108.kt#ekthvz");
                    OmegaFormKt.OmegaCard(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(6), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(-962394276, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaSetup108Kt$OmegaPcLinkScreen$1$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope OmegaCard, Composer $composer4, int $changed3) {
                            Function0<ComposeUiNode> function1;
                            Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                            ComposerKt.sourceInformation($composer4, "C366@20914L411:OmegaSetup108.kt#ekthvz");
                            if (($changed3 & 17) != 16 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-962394276, $changed3, -1, "com.omegabot.ui.OmegaPcLinkScreen.<anonymous>.<anonymous>.<anonymous> (OmegaSetup108.kt:366)");
                                }
                                Modifier modifier$iv2 = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16));
                                OmegaSkin omegaSkin2 = omegaSkin;
                                ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer4, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                                int $changed$iv$iv2 = (6 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                                CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer4.startReusableNode();
                                if ($composer4.getInserting()) {
                                    function1 = constructor2;
                                    $composer4.createNode(function1);
                                } else {
                                    function1 = constructor2;
                                    $composer4.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer4);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                int i4 = ((6 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer4, -1839954983, "C367@20968L80,368@21069L29,369@21119L188:OmegaSetup108.kt#ekthvz");
                                TextStyle row = OmegaType.INSTANCE.getRow();
                                TextKt.m3225Text4IGK_g("电脑连接服务：未启用", (Modifier) null, omegaSkin2.m9391getWarn0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, row.m7406copyp1EtxEg((16777183 & 1) != 0 ? row.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row.spanStyle.getFontSize() : TextUnitKt.getSp(17), (16777183 & 4) != 0 ? row.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? row.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row.platformStyle : null, (16777183 & 1048576) != 0 ? row.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row.paragraphStyle.getTextMotion() : null), $composer4, 6, 0, 65530);
                                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer4, 6);
                                TextKt.m3225Text4IGK_g("Omega 里已经有一套电脑连接实现（本地任务 API + MCP 服务端，支持 USB 端口转发和局域网），但 1.0.8 还没有把它打开，也没有扫码配对。下一版会在这里加开关、二维码和电脑端 `npx omega-pc`。", (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer4, 6, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                $composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54), $composer3, 54, 0);
                    OmegaFormKt.OmegaSectionTitle("现在就能用的方式", null, null, null, $composer3, 6, 14);
                    OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(-2091411565, true, new OmegaSetup108Kt$OmegaPcLinkScreen$1$1$2(navController), $composer3, 54), $composer3, 54, 0);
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
            }, $composer2, 54), $composer2, ($dirty2 & 112) | 3078, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaSetup108Kt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaSetup108Kt.OmegaPcLinkScreen$lambda$37(nav, onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
