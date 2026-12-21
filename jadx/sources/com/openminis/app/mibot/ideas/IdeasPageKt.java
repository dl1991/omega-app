package com.openminis.app.mibot.ideas;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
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
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt;
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope;
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope;
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState;
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells;
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DatePickerColors;
import androidx.compose.material3.DatePickerDialog_androidKt;
import androidx.compose.material3.DatePickerFormatter;
import androidx.compose.material3.DatePickerKt;
import androidx.compose.material3.DatePickerState;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ModalBottomSheetProperties;
import androidx.compose.material3.SelectableDates;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TimePickerColors;
import androidx.compose.material3.TimePickerKt;
import androidx.compose.material3.TimePickerState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.LongState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotControlsKt;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.scheduled.ScheduledTaskManager;
import com.openminis.app.ui.glass.GlassTabBarKt;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IdeasPage.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes18.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u000f\u001a\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0002¢\u0006\u0002\u0010\n\u001a!\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u000eH\u0007¢\u0006\u0002\u0010\u0010\u001a#\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u0015H\u0003¢\u0006\u0002\u0010\u0016\u001a\u0087\u0001\u0010\u0017\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u00152\u001e\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f0\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u00152\u001e\u0010\u001d\u001a\u001a\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f0\u001a2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u000eH\u0003¢\u0006\u0002\u0010\u001e\u001aI\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u000f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u00152$\u0010!\u001a \u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\"H\u0003¢\u0006\u0002\u0010$\u001a\u0010\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020#H\u0002\u001a\u0010\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020#H\u0002\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0010\u0010\u0005\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006)²\u0006\u0010\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130\u0001X\u008a\u0084\u0002²\u0006\f\u0010+\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\f\u0010,\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020#X\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\u001bX\u008a\u008e\u0002"}, d2 = {"IdeaColors", "", "Landroidx/compose/ui/graphics/Color;", "getIdeaColors", "()Ljava/util/List;", "NoteInk", "J", "ideaColor", "i", "", "(I)J", "IdeasPage", "", "onChat", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "IdeaNote", "idea", "Lcom/openminis/app/mibot/ideas/Idea;", "onClick", "Lkotlin/Function0;", "(Lcom/openminis/app/mibot/ideas/Idea;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "IdeaSheet", "onDismiss", "onSave", "Lkotlin/Function3;", "", "onDelete", "onTask", "(Lcom/openminis/app/mibot/ideas/Idea;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "IdeaTaskDialog", "text", "onCreate", "Lkotlin/Function4;", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)V", "utcMidnightOf", "localDayStart", "localDayFromUtcMidnight", "utcMs", "app_githubDebug", "ideas", "editing", "taskFor", "color", "pinned", "confirmDelete", "label", "day", "showDate"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class IdeasPageKt {
    private static final List<Color> IdeaColors = CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294964418L)), Color.box-impl(ColorKt.Color(4293127423L)), Color.box-impl(ColorKt.Color(4292736490L)), Color.box-impl(ColorKt.Color(4294960108L)), Color.box-impl(ColorKt.Color(4293780735L)), Color.box-impl(ColorKt.Color(4294961622L))});
    private static final long NoteInk = ColorKt.Color(4280427819L);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdeaNote$lambda$36(Idea idea, Function0 function0, int i, Composer composer, int i2) {
        IdeaNote(idea, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdeaSheet$lambda$51(Idea idea, Function0 function0, Function3 function3, Function0 function1, Function3 function4, Function1 function2, int i, Composer composer, int i2) {
        IdeaSheet(idea, function0, function3, function1, function4, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdeaTaskDialog$lambda$66(String str, Function0 function0, Function4 function4, int i, Composer composer, int i2) {
        IdeaTaskDialog(str, function0, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdeasPage$lambda$34(Function1 function1, int i, Composer composer, int i2) {
        IdeasPage(function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final List<Color> getIdeaColors() {
        return IdeaColors;
    }

    private static final long ideaColor(int i) {
        return IdeaColors.get(IdeaStore.INSTANCE.clampColor(i)).unbox-impl();
    }

    public static final void IdeasPage(final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2;
        Object element$iv;
        Idea idea;
        Idea it;
        String str;
        final MutableState editing$delegate;
        final MutableState taskFor$delegate;
        Object element$iv2;
        Idea it2;
        Intrinsics.checkNotNullParameter(function1, "onChat");
        Composer $composer3 = $composer.startRestartGroup(2017500384);
        ComposerKt.sourceInformation($composer3, "C(IdeasPage)106@4592L7,107@4639L7,108@4663L29,109@4722L16,111@4821L42,112@4883L42,113@4951L19,113@4930L40,121@5290L1635,115@4976L1949:IdeasPage.kt#dowxk3");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2017500384, $dirty2, -1, "com.openminis.app.mibot.ideas.IdeasPage (IdeasPage.kt:105)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context ctx = (Context) objConsume;
            CompositionLocal this_$iv2 = GlassTabBarKt.getLocalGlassBottomInset();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            float bottom = ((Dp) objConsume2).unbox-impl();
            $composer3.startReplaceGroup(-121464419);
            ComposerKt.sourceInformation($composer3, "CC(remember):IdeasPage.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = Ideas.INSTANCE.store(ctx);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final IdeaStore store = (IdeaStore) it$iv;
            $composer3.endReplaceGroup();
            final State ideas$delegate = SnapshotStateKt.collectAsState(store.getIdeas(), (CoroutineContext) null, $composer3, 0, 1);
            $composer3.startReplaceGroup(-121459350);
            ComposerKt.sourceInformation($composer3, "CC(remember):IdeasPage.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState editing$delegate2 = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-121457366);
            ComposerKt.sourceInformation($composer3, "CC(remember):IdeasPage.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState taskFor$delegate2 = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-121455213);
            ComposerKt.sourceInformation($composer3, "CC(remember):IdeasPage.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(store);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (Function2) new IdeasPageKt$IdeasPage$1$1(store, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) it$iv4, $composer3, 6);
            StaggeredGridCells fixed = new StaggeredGridCells.Fixed(2);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            float f = Dp.constructor-impl(16);
            float f2 = Dp.constructor-impl(16);
            float other$iv = Dp.constructor-impl(24);
            PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4$default(f, 0.0f, f2, Dp.constructor-impl(bottom + other$iv), 2, (Object) null);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
            float f3 = Dp.constructor-impl(12);
            StaggeredGridCells staggeredGridCells = fixed;
            Arrangement.Horizontal horizontal2 = horizontal;
            $composer3.startReplaceGroup(-121442749);
            ComposerKt.sourceInformation($composer3, "CC(remember):IdeasPage.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(ideas$delegate);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function1() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$$ExternalSyntheticLambda11
                    public final Object invoke(Object obj) {
                        return IdeasPageKt.IdeasPage$lambda$13$lambda$12(editing$delegate2, ideas$delegate, (LazyStaggeredGridScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer3.endReplaceGroup();
            LazyStaggeredGridDslKt.LazyVerticalStaggeredGrid-6qCrX9Q(staggeredGridCells, modifierFillMaxSize$default, (LazyStaggeredGridState) null, paddingValues, false, f3, horizontal2, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv5, $composer3, 1769520, 0, 916);
            String id = IdeasPage$lambda$3(editing$delegate2);
            $composer2 = $composer3;
            $composer2.startReplaceGroup(-121390352);
            ComposerKt.sourceInformation($composer2, "*156@7101L18,157@7142L387,166@7554L53,167@7630L419,175@8072L83,154@7041L1125");
            if (id == null) {
                taskFor$delegate = taskFor$delegate2;
                str = "CC(remember):IdeasPage.kt#9igjgp";
            } else {
                if (id.length() == 0) {
                    idea = null;
                } else {
                    Iterable $this$firstOrNull$iv = IdeasPage$lambda$1(ideas$delegate);
                    Iterator it3 = $this$firstOrNull$iv.iterator();
                    do {
                        if (!it3.hasNext()) {
                            element$iv = null;
                            break;
                        } else {
                            element$iv = it3.next();
                            it = (Idea) element$iv;
                        }
                    } while (!Intrinsics.areEqual(it.getId(), id));
                    idea = (Idea) element$iv;
                }
                final Idea idea2 = idea;
                $composer2.startReplaceGroup(1218845777);
                str = "CC(remember):IdeasPage.kt#9igjgp";
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    editing$delegate = editing$delegate2;
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$$ExternalSyntheticLambda12
                        public final Object invoke() {
                            return IdeasPageKt.IdeasPage$lambda$26$lambda$16$lambda$15(editing$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    it$iv6 = value$iv6;
                } else {
                    editing$delegate = editing$delegate2;
                }
                Function0 function0 = (Function0) it$iv6;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1218847458);
                ComposerKt.sourceInformation($composer2, str);
                boolean invalid$iv3 = $composer2.changed(idea2) | $composer2.changedInstance(store);
                Object it$iv7 = $composer2.rememberedValue();
                if (invalid$iv3 || it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv7 = new Function3() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$$ExternalSyntheticLambda13
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return IdeasPageKt.IdeasPage$lambda$26$lambda$18$lambda$17(idea2, store, editing$delegate, (String) obj, ((Integer) obj2).intValue(), ((Boolean) obj3).booleanValue());
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                    it$iv7 = value$iv7;
                }
                Function3 function3 = (Function3) it$iv7;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1218860308);
                ComposerKt.sourceInformation($composer2, str);
                boolean invalid$iv4 = $composer2.changed(idea2) | $composer2.changedInstance(store);
                Object it$iv8 = $composer2.rememberedValue();
                if (invalid$iv4 || it$iv8 == Composer.Companion.getEmpty()) {
                    Object value$iv8 = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$$ExternalSyntheticLambda14
                        public final Object invoke() {
                            return IdeasPageKt.IdeasPage$lambda$26$lambda$21$lambda$20(idea2, store, editing$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv8);
                    it$iv8 = value$iv8;
                }
                Function0 function2 = (Function0) it$iv8;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1218863106);
                ComposerKt.sourceInformation($composer2, str);
                boolean invalid$iv5 = $composer2.changed(idea2) | $composer2.changedInstance(store);
                Object it$iv9 = $composer2.rememberedValue();
                if (invalid$iv5 || it$iv9 == Composer.Companion.getEmpty()) {
                    taskFor$delegate = taskFor$delegate2;
                    Object value$iv9 = new Function3() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return IdeasPageKt.IdeasPage$lambda$26$lambda$23$lambda$22(idea2, store, editing$delegate, taskFor$delegate, (String) obj, ((Integer) obj2).intValue(), ((Boolean) obj3).booleanValue());
                        }
                    };
                    $composer2.updateRememberedValue(value$iv9);
                    it$iv9 = value$iv9;
                } else {
                    taskFor$delegate = taskFor$delegate2;
                }
                Function3 function4 = (Function3) it$iv9;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1218876914);
                ComposerKt.sourceInformation($composer2, str);
                boolean invalid$iv6 = ($dirty2 & 14) == 4;
                Object it$iv10 = $composer2.rememberedValue();
                if (invalid$iv6 || it$iv10 == Composer.Companion.getEmpty()) {
                    Object value$iv10 = new Function1() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return IdeasPageKt.IdeasPage$lambda$26$lambda$25$lambda$24(function1, editing$delegate, (String) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv10);
                    it$iv10 = value$iv10;
                }
                $composer2.endReplaceGroup();
                IdeaSheet(idea2, function0, function3, function2, function4, (Function1) it$iv10, $composer2, 48);
                Unit unit2 = Unit.INSTANCE;
                Unit unit3 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            String id2 = IdeasPage$lambda$6(taskFor$delegate);
            if (id2 != null) {
                Iterable $this$firstOrNull$iv2 = IdeasPage$lambda$1(ideas$delegate);
                Iterator it4 = $this$firstOrNull$iv2.iterator();
                do {
                    if (!it4.hasNext()) {
                        element$iv2 = null;
                        break;
                    } else {
                        element$iv2 = it4.next();
                        it2 = (Idea) element$iv2;
                    }
                } while (!Intrinsics.areEqual(it2.getId(), id2));
                final Idea idea3 = (Idea) element$iv2;
                $composer2.startReplaceGroup(-121348594);
                ComposerKt.sourceInformation($composer2, "185@8330L18,185@8350L650,185@8292L708");
                if (idea3 != null) {
                    String text = idea3.getText();
                    $composer2.startReplaceGroup(1218885105);
                    ComposerKt.sourceInformation($composer2, str);
                    Object it$iv11 = $composer2.rememberedValue();
                    if (it$iv11 == Composer.Companion.getEmpty()) {
                        Object value$iv11 = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$$ExternalSyntheticLambda3
                            public final Object invoke() {
                                return IdeasPageKt.IdeasPage$lambda$33$lambda$29$lambda$28(taskFor$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11);
                        it$iv11 = value$iv11;
                    }
                    Function0 function5 = (Function0) it$iv11;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(1218886377);
                    ComposerKt.sourceInformation($composer2, str);
                    boolean invalid$iv7 = $composer2.changedInstance(ctx) | $composer2.changed(idea3);
                    Object it$iv12 = $composer2.rememberedValue();
                    if (invalid$iv7 || it$iv12 == Composer.Companion.getEmpty()) {
                        Object value$iv12 = new Function4() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$$ExternalSyntheticLambda4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return IdeasPageKt.IdeasPage$lambda$33$lambda$32$lambda$31(ctx, idea3, taskFor$delegate, (String) obj, ((Long) obj2).longValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                            }
                        };
                        $composer2.updateRememberedValue(value$iv12);
                        it$iv12 = value$iv12;
                    }
                    $composer2.endReplaceGroup();
                    IdeaTaskDialog(text, function5, (Function4) it$iv12, $composer2, 48);
                }
                $composer2.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
                Unit unit5 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return IdeasPageKt.IdeasPage$lambda$34(function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<Idea> IdeasPage$lambda$1(State<? extends List<Idea>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final String IdeasPage$lambda$3(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String IdeasPage$lambda$6(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdeasPage$lambda$13$lambda$12(final MutableState $editing$delegate, State $ideas$delegate, LazyStaggeredGridScope $this$LazyVerticalStaggeredGrid) {
        Intrinsics.checkNotNullParameter($this$LazyVerticalStaggeredGrid, "$this$LazyVerticalStaggeredGrid");
        LazyStaggeredGridScope.item$default($this$LazyVerticalStaggeredGrid, (Object) null, (Object) null, StaggeredGridItemSpan.Companion.getFullLine(), ComposableLambdaKt.composableLambdaInstance(-1956745942, true, new IdeasPageKt$IdeasPage$2$1$1($editing$delegate)), 3, (Object) null);
        if (IdeasPage$lambda$1($ideas$delegate).isEmpty()) {
            LazyStaggeredGridScope.item$default($this$LazyVerticalStaggeredGrid, (Object) null, (Object) null, StaggeredGridItemSpan.Companion.getFullLine(), ComposableSingletons$IdeasPageKt.INSTANCE.m46getLambda1$app_githubDebug(), 3, (Object) null);
        } else {
            final List<Idea> listIdeasPage$lambda$1 = IdeasPage$lambda$1($ideas$delegate);
            final Function1 key$iv = new Function1() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return IdeasPageKt.IdeasPage$lambda$13$lambda$12$lambda$9((Idea) obj);
                }
            };
            $this$LazyVerticalStaggeredGrid.items(listIdeasPage$lambda$1.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeasPage$lambda$13$lambda$12$$inlined$items$default$1
                public final Object invoke(int index) {
                    return key$iv.invoke(listIdeasPage$lambda$1.get(index));
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }
            }, new Function1<Integer, Object>() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeasPage$lambda$13$lambda$12$$inlined$items$default$2
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    listIdeasPage$lambda$1.get(index);
                    return null;
                }
            }, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-334987442, true, new Function4<LazyStaggeredGridItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeasPage$lambda$13$lambda$12$$inlined$items$default$4
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                    invoke((LazyStaggeredGridItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyStaggeredGridItemScope $this$items, int index, Composer $composer, int $changed) {
                    ComposerKt.sourceInformation($composer, "CN(index)400@18558L25:LazyStaggeredGridDsl.kt#fzvcnm");
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed($this$items) ? 4 : 2;
                    }
                    if (($changed & 48) == 0) {
                        $dirty |= $composer.changed(index) ? 32 : 16;
                    }
                    if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-334987442, $dirty, -1, "androidx.compose.foundation.lazy.staggeredgrid.items.<anonymous> (LazyStaggeredGridDsl.kt:400)");
                    }
                    int $changed2 = $dirty & 14;
                    final Idea idea = (Idea) listIdeasPage$lambda$1.get(index);
                    $composer.startReplaceGroup(-1856785406);
                    ComposerKt.sourceInformation($composer, "C*148@6886L21,148@6871L36:IdeasPage.kt#dowxk3");
                    $composer.startReplaceGroup(494293490);
                    ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
                    boolean invalid$iv = ((($changed2 & 112) ^ 48) > 32 && $composer.changed(idea)) || ($changed2 & 48) == 32;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        final MutableState mutableState = $editing$delegate;
                        Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeasPage$2$1$3$1$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m72invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m72invoke() {
                                mutableState.setValue(idea.getId());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    IdeasPageKt.IdeaNote(idea, (Function0) it$iv, $composer, ($changed2 >> 3) & 14);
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
    public static final Object IdeasPage$lambda$13$lambda$12$lambda$9(Idea it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdeasPage$lambda$26$lambda$16$lambda$15(MutableState $editing$delegate) {
        $editing$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdeasPage$lambda$26$lambda$18$lambda$17(Idea $idea, IdeaStore $store, MutableState $editing$delegate, String text, int color, boolean pinned) {
        Intrinsics.checkNotNullParameter(text, "text");
        if ($idea == null) {
            IdeaStore.add$default($store, text, color, pinned, 0L, 8, null);
        } else {
            if (!Intrinsics.areEqual(StringsKt.trim(text).toString(), $idea.getText()) || color != $idea.getColor()) {
                IdeaStore.update$default($store, $idea.getId(), text, Integer.valueOf(color), 0L, 8, null);
            }
            if (pinned != $idea.getPinned()) {
                $store.setPinned($idea.getId(), pinned);
            }
        }
        $editing$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdeasPage$lambda$26$lambda$21$lambda$20(Idea $idea, IdeaStore $store, MutableState $editing$delegate) {
        if ($idea != null) {
            $store.delete($idea.getId());
        }
        $editing$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdeasPage$lambda$26$lambda$23$lambda$22(Idea $idea, IdeaStore $store, MutableState $editing$delegate, MutableState $taskFor$delegate, String text, int color, boolean pinned) {
        Idea saved;
        Intrinsics.checkNotNullParameter(text, "text");
        if ($idea == null) {
            saved = IdeaStore.add$default($store, text, color, pinned, 0L, 8, null);
        } else {
            if (pinned != $idea.getPinned()) {
                $store.setPinned($idea.getId(), pinned);
            }
            saved = (Intrinsics.areEqual(StringsKt.trim(text).toString(), $idea.getText()) && color == $idea.getColor()) ? $store.get($idea.getId()) : IdeaStore.update$default($store, $idea.getId(), text, Integer.valueOf(color), 0L, 8, null);
        }
        $editing$delegate.setValue(null);
        $taskFor$delegate.setValue(saved != null ? saved.getId() : null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdeasPage$lambda$26$lambda$25$lambda$24(Function1 $onChat, MutableState $editing$delegate, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        $editing$delegate.setValue(null);
        $onChat.invoke(text);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdeasPage$lambda$33$lambda$29$lambda$28(MutableState $taskFor$delegate) {
        $taskFor$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdeasPage$lambda$33$lambda$32$lambda$31(Context $ctx, Idea $idea, MutableState $taskFor$delegate, String label, long dayStart, int h, int m) {
        Object obj;
        Intrinsics.checkNotNullParameter(label, "label");
        try {
            Result.Companion companion = Result.Companion;
            Context applicationContext = $ctx.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            obj = Result.constructor-impl(new ScheduledTaskManager(applicationContext).create(IdeaTasks.INSTANCE.oneShot($idea.getText(), dayStart, h, m, label)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        boolean ok = Result.isSuccess-impl(obj);
        String whenText = new SimpleDateFormat("MM-dd HH:mm", Locale.getDefault()).format(new Date(IdeaTasks.INSTANCE.fireAt(dayStart, h, m)));
        Toast.makeText($ctx, ok ? LangKt.tc($ctx, "已创建定时任务 · " + whenText, "Scheduled task created · " + whenText) : LangKt.tc($ctx, "创建任务失败", "Could not create the task"), 0).show();
        $taskFor$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IdeaNote(final Idea idea, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(-439440998);
        ComposerKt.sourceInformation($composer2, "C(IdeaNote)202@9092L888:IdeasPage.kt#dowxk3");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(idea) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-439440998, $dirty2, -1, "com.openminis.app.mibot.ideas.IdeaNote (IdeasPage.kt:201)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-oSLSa3U$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getCard-D9Ej5fM())), Color.copy-wmQWz5c$default(ideaColor(idea.getColor()), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(14));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $i$f$Column = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Column & 896) | 6;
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
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 343381429, "C214@9584L141,215@9734L29,216@9772L202:IdeasPage.kt#dowxk3");
            $composer2.startReplaceGroup(1950739071);
            ComposerKt.sourceInformation($composer2, "211@9407L17,211@9402L121,212@9536L29");
            if (idea.getPinned()) {
                TextKt.Text--4IGK_g(LangKt.t("置顶", "Pinned", $composer2, 54), (Modifier) null, Color.copy-wmQWz5c$default(NoteInk, 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 200064, 0, 131026);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer2, 6);
            }
            $composer2.endReplaceGroup();
            TextKt.Text--4IGK_g(idea.getText(), (Modifier) null, NoteInk, MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getBodyLine-XSAIIZE(), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 12, 0, (Function1) null, (TextStyle) null, $composer2, 3456, 3126, 119794);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
            String str = new SimpleDateFormat("MM-dd HH:mm", Locale.getDefault()).format(new Date(idea.getUpdatedAt()));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            TextKt.Text--4IGK_g(str, (Modifier) null, Color.copy-wmQWz5c$default(NoteInk, 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3456, 0, 131058);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return IdeasPageKt.IdeaNote$lambda$36(idea, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void IdeaSheet(final Idea idea, final Function0<Unit> function0, final Function3<? super String, ? super Integer, ? super Boolean, Unit> function3, final Function0<Unit> function1, final Function3<? super String, ? super Integer, ? super Boolean, Unit> function4, final Function1<? super String, Unit> function2, Composer $composer, final int $changed) {
        Composer $composer2;
        final MutableState confirmDelete$delegate;
        Composer $composer3 = $composer.startRestartGroup(-664541242);
        ComposerKt.sourceInformation($composer3, "C(IdeaSheet)P(!1,3,4,2,5)234@10267L59,235@10344L58,236@10421L60,237@10507L34,238@10558L59,240@10725L3139,240@10658L3206,295@13942L25,298@14145L160,301@14335L79,297@14053L62,294@13898L527:IdeasPage.kt#dowxk3");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(idea) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function4) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) != 74898 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-664541242, $dirty2, -1, "com.openminis.app.mibot.ideas.IdeaSheet (IdeasPage.kt:233)");
            }
            String id = idea != null ? idea.getId() : null;
            $composer3.startReplaceGroup(-2060850536);
            ComposerKt.sourceInformation($composer3, "CC(remember):IdeasPage.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(id);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                String text = idea != null ? idea.getText() : null;
                if (text == null) {
                    text = "";
                }
                Object value$iv = SnapshotStateKt.mutableStateOf$default(text, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState text$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            String id2 = idea != null ? idea.getId() : null;
            $composer3.startReplaceGroup(-2060848073);
            ComposerKt.sourceInformation($composer3, "CC(remember):IdeasPage.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(id2);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotIntStateKt.mutableIntStateOf(idea != null ? idea.getColor() : 0);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableIntState color$delegate = (MutableIntState) it$iv2;
            $composer3.endReplaceGroup();
            String id3 = idea != null ? idea.getId() : null;
            $composer3.startReplaceGroup(-2060845607);
            ComposerKt.sourceInformation($composer3, "CC(remember):IdeasPage.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(id3);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(idea != null ? idea.getPinned() : false), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState pinned$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-2060842881);
            ComposerKt.sourceInformation($composer3, "CC(remember):IdeasPage.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            MutableState confirmDelete$delegate2 = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            SheetState sheet = ModalBottomSheetKt.rememberModalBottomSheetState(true, (Function1) null, $composer3, 6, 2);
            boolean hasText = !StringsKt.isBlank(IdeaSheet$lambda$38(text$delegate));
            $composer2 = $composer3;
            ModalBottomSheetKt.ModalBottomSheet-dYc4hso(function0, (Modifier) null, sheet, 0.0f, (Shape) null, 0L, 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(609600931, true, new AnonymousClass1(idea, text$delegate, color$delegate, pinned$delegate, function4, hasText, function2, function0, function3, confirmDelete$delegate2), $composer3, 54), $composer2, ($dirty2 >> 3) & 14, 384, 4090);
            if (IdeaSheet$lambda$47(confirmDelete$delegate2)) {
                $composer2.startReplaceGroup(-2060732970);
                ComposerKt.sourceInformation($composer2, "CC(remember):IdeasPage.kt#9igjgp");
                Object it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    confirmDelete$delegate = confirmDelete$delegate2;
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$$ExternalSyntheticLambda9
                        public final Object invoke() {
                            return IdeasPageKt.IdeaSheet$lambda$50$lambda$49(confirmDelete$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv5 = value$iv5;
                } else {
                    confirmDelete$delegate = confirmDelete$delegate2;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv5, ComposableLambdaKt.rememberComposableLambda(-774737959, true, new AnonymousClass3(function1, confirmDelete$delegate), $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1386007017, true, new AnonymousClass4(confirmDelete$delegate), $composer2, 54), (Function2) null, ComposableSingletons$IdeasPageKt.INSTANCE.m49getLambda4$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(1992056692, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt.IdeaSheet.5
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C297@14055L58:IdeasPage.kt#dowxk3");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1992056692, $changed2, -1, "com.openminis.app.mibot.ideas.IdeaSheet.<anonymous> (IdeasPage.kt:297)");
                        }
                        TextKt.Text--4IGK_g(IdeasPageKt.IdeaSheet$lambda$38(text$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 3, 0, (Function1) null, (TextStyle) null, $composer4, 0, 3120, 120830);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj, Object obj2) {
                    return IdeasPageKt.IdeaSheet$lambda$51(idea, function0, function3, function1, function4, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String IdeaSheet$lambda$38(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IdeaSheet$lambda$39(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int IdeaSheet$lambda$41(MutableIntState $color$delegate) {
        IntState $this$getValue$iv = (IntState) $color$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IdeaSheet$lambda$42(MutableIntState $color$delegate, int i) {
        $color$delegate.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean IdeaSheet$lambda$44(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IdeaSheet$lambda$45(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean IdeaSheet$lambda$47(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IdeaSheet$lambda$48(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaSheet$1, reason: invalid class name */
    /* JADX INFO: compiled from: IdeasPage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableIntState $color$delegate;
        final /* synthetic */ MutableState<Boolean> $confirmDelete$delegate;
        final /* synthetic */ boolean $hasText;
        final /* synthetic */ Idea $idea;
        final /* synthetic */ Function1<String, Unit> $onChat;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ Function3<String, Integer, Boolean, Unit> $onSave;
        final /* synthetic */ Function3<String, Integer, Boolean, Unit> $onTask;
        final /* synthetic */ MutableState<Boolean> $pinned$delegate;
        final /* synthetic */ MutableState<String> $text$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Idea idea, MutableState<String> mutableState, MutableIntState mutableIntState, MutableState<Boolean> mutableState2, Function3<? super String, ? super Integer, ? super Boolean, Unit> function3, boolean z, Function1<? super String, Unit> function1, Function0<Unit> function0, Function3<? super String, ? super Integer, ? super Boolean, Unit> function4, MutableState<Boolean> mutableState3) {
            this.$idea = idea;
            this.$text$delegate = mutableState;
            this.$color$delegate = mutableIntState;
            this.$pinned$delegate = mutableState2;
            this.$onTask = function3;
            this.$hasText = z;
            this.$onChat = function1;
            this.$onDismiss = function0;
            this.$onSave = function4;
            this.$confirmDelete$delegate = mutableState3;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:143:0x0a44  */
        /* JADX WARN: Code duplicated, block: B:145:0x0a8e  */
        /* JADX WARN: Code duplicated, block: B:146:0x0aa0  */
        /* JADX WARN: Code duplicated, block: B:148:0x0abf  */
        /* JADX WARN: Code duplicated, block: B:159:0x0bb3  */
        /* JADX WARN: Code duplicated, block: B:165:? A[RETURN, SYNTHETIC] */
        public final void invoke(ColumnScope $this$ModalBottomSheet, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            String str;
            String str2;
            Function0 factory$iv$iv$iv2;
            Object value$iv;
            Function0 factory$iv$iv$iv3;
            Function0 factory$iv$iv$iv4;
            Function0 factory$iv$iv$iv5;
            CompositionLocalMap localMap$iv$iv;
            RowScope $this$invoke_u24lambda_u2417_u24lambda_u2416;
            boolean invalid$iv;
            Object value$iv2;
            Object value$iv3;
            Function3<String, Integer, Boolean, Unit> function3;
            float f;
            Intrinsics.checkNotNullParameter($this$ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C241@10805L21,241@10735L3123:IdeasPage.kt#dowxk3");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(609600931, $changed, -1, "com.openminis.app.mibot.ideas.IdeaSheet.<anonymous> (IdeasPage.kt:241)");
            }
            Modifier modifier$iv$iv = PaddingKt.padding-qDBjuR0$default(ScrollKt.verticalScroll$default(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null)), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(16), 7, (Object) null);
            Idea idea = this.$idea;
            final MutableState<String> mutableState = this.$text$delegate;
            final MutableIntState mutableIntState = this.$color$delegate;
            final MutableState<Boolean> mutableState2 = this.$pinned$delegate;
            Function3<String, Integer, Boolean, Unit> function4 = this.$onTask;
            boolean z = this.$hasText;
            final Function1<String, Unit> function1 = this.$onChat;
            Function0<Unit> function0 = this.$onDismiss;
            final Function3<String, Integer, Boolean, Unit> function5 = this.$onSave;
            final MutableState<Boolean> mutableState3 = this.$confirmDelete$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv6;
                $composer.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv6;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1064691581, "C242@10867L274,248@11154L400,258@11586L16,258@11567L36,259@11616L651,272@12280L30,273@12333L442,273@12323L452,279@12788L453,283@13254L594:IdeasPage.kt#dowxk3");
            if (idea == null) {
                $composer.startReplaceGroup(1905316079);
                ComposerKt.sourceInformation($composer, "243@10907L20");
                str = "新点子";
                str2 = "New idea";
            } else {
                $composer.startReplaceGroup(1905316913);
                ComposerKt.sourceInformation($composer, "243@10933L22");
                str = "编辑点子";
                str2 = "Edit idea";
            }
            String strT = LangKt.t(str, str2, $composer, 54);
            $composer.endReplaceGroup();
            TextKt.Text--4IGK_g(strT, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(20), Dp.constructor-impl(8)), 0L, MibotType.INSTANCE.getTitle-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199728, 0, 131028);
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16), 0.0f, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv7;
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv7;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i4 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -784308733, "C251@11296L38,252@11364L15,253@11415L32,249@11214L326:IdeasPage.kt#dowxk3");
            String strIdeaSheet$lambda$38 = IdeasPageKt.IdeaSheet$lambda$38(mutableState);
            $composer.startReplaceGroup(1914364704);
            ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(mutableState);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                value$iv = new Function1() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaSheet$1$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return IdeasPageKt.AnonymousClass1.invoke$lambda$17$lambda$2$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            MibotControlsKt.GlassField-llUQ5bY(strIdeaSheet$lambda$38, (Function1) value$iv, LangKt.t("内容", "Note", $composer, 54), (Modifier) null, LangKt.t("写下你的点子…", "Write your idea…", $composer, 54), false, false, 4, 0, (String) null, $composer, 14155776, 808);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            MibotUiKt.MibotSectionHeader(LangKt.t("颜色", "Color", $composer, 54), (String) null, (Function0) null, $composer, 0, 6);
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(20), 0.0f, 2, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv3 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv8;
                $composer.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv8;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            int i6 = 0;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i7 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -783777300, "C:IdeasPage.kt#dowxk3");
            $composer.startReplaceGroup(1914379852);
            ComposerKt.sourceInformation($composer, "*268@12199L13,262@11840L395");
            Iterable $this$forEachIndexed$iv = IdeasPageKt.getIdeaColors();
            int $i$f$forEachIndexed = 0;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                long c = ((Color) item$iv).unbox-impl();
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                int $changed$iv$iv$iv4 = $changed$iv$iv$iv3;
                final int $changed$iv$iv$iv5 = index$iv;
                boolean on = $changed$iv$iv$iv5 == IdeasPageKt.IdeaSheet$lambda$41(mutableIntState);
                int i8 = i6;
                int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                Modifier materialized$iv$iv4 = materialized$iv$iv3;
                Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(34)), RoundedCornerShapeKt.getCircleShape()), c, (Shape) null, 2, (Object) null);
                if (on) {
                    function3 = function4;
                    f = Dp.constructor-impl((float) 2.5d);
                } else {
                    function3 = function4;
                    f = Dp.constructor-impl(1);
                }
                $composer.startReplaceGroup(1914389540);
                ComposerKt.sourceInformation($composer, "267@12093L11");
                long j = on ? MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU() : Color.copy-wmQWz5c$default(IdeasPageKt.NoteInk, 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                $composer.endReplaceGroup();
                Modifier modifier2 = BorderKt.border-xT4_qwU(modifier, f, j, RoundedCornerShapeKt.getCircleShape());
                $composer.startReplaceGroup(1759244006);
                ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
                boolean invalid$iv3 = $composer.changed(mutableIntState) | $composer.changed($changed$iv$iv$iv5);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaSheet$1$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return IdeasPageKt.AnonymousClass1.invoke$lambda$17$lambda$6$lambda$5$lambda$4$lambda$3($changed$iv$iv$iv5, mutableIntState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                    it$iv2 = value$iv4;
                }
                $composer.endReplaceGroup();
                BoxKt.Box(ClickableKt.clickable-oSLSa3U$default(modifier2, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv2, 15, (Object) null), $composer, 0);
                index$iv = index$iv2;
                function4 = function3;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                $changed$iv$iv$iv3 = $changed$iv$iv$iv4;
                i6 = i8;
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                materialized$iv$iv3 = materialized$iv$iv4;
            }
            final Function3<String, Integer, Boolean, Unit> function6 = function4;
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
            MibotUiKt.MibotCard((Modifier) null, (Function0) null, (PaddingValues) null, ComposableLambdaKt.rememberComposableLambda(1001577936, true, new IdeasPageKt$IdeaSheet$1$1$3(mutableState2), $composer, 54), $composer, 3072, 7);
            Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(12));
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv4 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
            Function0 factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv4 = factory$iv$iv$iv9;
                $composer.createNode(factory$iv$iv$iv4);
            } else {
                factory$iv$iv$iv4 = factory$iv$iv$iv9;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv4);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            int i9 = ($changed$iv$iv$iv6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i10 = ((54 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2417_u24lambda_u2411 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -782603516, "C280@12946L24,280@12982L31,280@12934L145,281@13108L25,281@13145L16,281@13096L131:IdeasPage.kt#dowxk3");
            String strT2 = LangKt.t("变成任务", "Make a task", $composer, 54);
            Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u2417_u24lambda_u2411, Modifier.Companion, 1.0f, false, 2, (Object) null);
            $composer.startReplaceGroup(1914418649);
            ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
            boolean invalid$iv4 = $composer.changed(function6) | $composer.changed(mutableState) | $composer.changed(mutableIntState) | $composer.changed(mutableState2);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaSheet$1$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return IdeasPageKt.AnonymousClass1.invoke$lambda$17$lambda$11$lambda$8$lambda$7(function6, mutableState, mutableIntState, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv3 = value$iv5;
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotButton(strT2, (Function0) it$iv3, modifierWeight$default, z, true, false, $composer, 24576, 32);
            String strT3 = LangKt.t("去对话", "Chat about it", $composer, 54);
            Modifier modifierWeight$default2 = RowScope.weight$default($this$invoke_u24lambda_u2417_u24lambda_u2411, Modifier.Companion, 1.0f, false, 2, (Object) null);
            $composer.startReplaceGroup(1914423850);
            ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
            boolean invalid$iv5 = $composer.changed(function1) | $composer.changed(mutableState);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv6 = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaSheet$1$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return IdeasPageKt.AnonymousClass1.invoke$lambda$17$lambda$11$lambda$10$lambda$9(function1, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv6);
                it$iv4 = value$iv6;
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotButton(strT3, (Function0) it$iv4, modifierWeight$default2, z, true, false, $composer, 24576, 32);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier modifier$iv$iv2 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv5 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv2);
            Function0 factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv5 = factory$iv$iv$iv10;
                $composer.createNode(factory$iv$iv$iv5);
            } else {
                factory$iv$iv$iv5 = factory$iv$iv$iv10;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                localMap$iv$iv = localMap$iv$iv6;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                int i11 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i12 = ((54 >> 6) & 112) | 6;
                $this$invoke_u24lambda_u2417_u24lambda_u2416 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -782154171, "C289@13724L15,289@13751L31,289@13712L122:IdeasPage.kt#dowxk3");
                if (idea != null) {
                    $composer.startReplaceGroup(-782145616);
                    ComposerKt.sourceInformation($composer, "285@13434L17,285@13463L24,285@13422L112");
                    String strT4 = LangKt.t("删除", "Delete", $composer, 54);
                    Modifier modifierWeight$default3 = RowScope.weight$default($this$invoke_u24lambda_u2417_u24lambda_u2416, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    $composer.startReplaceGroup(1914434034);
                    ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
                    value$iv3 = $composer.rememberedValue();
                    if (value$iv3 == Composer.Companion.getEmpty()) {
                        value$iv3 = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaSheet$1$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return IdeasPageKt.AnonymousClass1.invoke$lambda$17$lambda$16$lambda$13$lambda$12(mutableState3);
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                    }
                    $composer.endReplaceGroup();
                    MibotUiKt.MibotButton(strT4, (Function0) value$iv3, modifierWeight$default3, false, true, false, $composer, 24624, 40);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-781989345);
                    ComposerKt.sourceInformation($composer, "287@13592L17,287@13580L97");
                    MibotUiKt.MibotButton(LangKt.t("取消", "Cancel", $composer, 54), function0, RowScope.weight$default($this$invoke_u24lambda_u2417_u24lambda_u2416, Modifier.Companion, 1.0f, false, 2, (Object) null), false, true, false, $composer, 24576, 40);
                    $composer.endReplaceGroup();
                }
                String strT5 = LangKt.t("保存", "Save", $composer, 54);
                Modifier modifierWeight$default4 = RowScope.weight$default($this$invoke_u24lambda_u2417_u24lambda_u2416, Modifier.Companion, 1.0f, false, 2, (Object) null);
                $composer.startReplaceGroup(1914443257);
                ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
                invalid$iv = $composer.changed(function5) | $composer.changed(mutableState) | $composer.changed(mutableIntState) | $composer.changed(mutableState2);
                value$iv2 = $composer.rememberedValue();
                if (!invalid$iv || value$iv2 == Composer.Companion.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaSheet$1$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return IdeasPageKt.AnonymousClass1.invoke$lambda$17$lambda$16$lambda$15$lambda$14(function5, mutableState, mutableIntState, mutableState2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                }
                $composer.endReplaceGroup();
                MibotUiKt.MibotButton(strT5, (Function0) value$iv2, modifierWeight$default4, z, false, false, $composer, 0, 48);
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
            localMap$iv$iv = localMap$iv$iv6;
            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv5);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            int i13 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i14 = ((54 >> 6) & 112) | 6;
            $this$invoke_u24lambda_u2417_u24lambda_u2416 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -782154171, "C289@13724L15,289@13751L31,289@13712L122:IdeasPage.kt#dowxk3");
            if (idea != null) {
                $composer.startReplaceGroup(-782145616);
                ComposerKt.sourceInformation($composer, "285@13434L17,285@13463L24,285@13422L112");
                String strT6 = LangKt.t("删除", "Delete", $composer, 54);
                Modifier modifierWeight$default5 = RowScope.weight$default($this$invoke_u24lambda_u2417_u24lambda_u2416, Modifier.Companion, 1.0f, false, 2, (Object) null);
                $composer.startReplaceGroup(1914434034);
                ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
                value$iv3 = $composer.rememberedValue();
                if (value$iv3 == Composer.Companion.getEmpty()) {
                    value$iv3 = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaSheet$1$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return IdeasPageKt.AnonymousClass1.invoke$lambda$17$lambda$16$lambda$13$lambda$12(mutableState3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                }
                $composer.endReplaceGroup();
                MibotUiKt.MibotButton(strT6, (Function0) value$iv3, modifierWeight$default5, false, true, false, $composer, 24624, 40);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-781989345);
                ComposerKt.sourceInformation($composer, "287@13592L17,287@13580L97");
                MibotUiKt.MibotButton(LangKt.t("取消", "Cancel", $composer, 54), function0, RowScope.weight$default($this$invoke_u24lambda_u2417_u24lambda_u2416, Modifier.Companion, 1.0f, false, 2, (Object) null), false, true, false, $composer, 24576, 40);
                $composer.endReplaceGroup();
            }
            String strT7 = LangKt.t("保存", "Save", $composer, 54);
            Modifier modifierWeight$default6 = RowScope.weight$default($this$invoke_u24lambda_u2417_u24lambda_u2416, Modifier.Companion, 1.0f, false, 2, (Object) null);
            $composer.startReplaceGroup(1914443257);
            ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
            invalid$iv = $composer.changed(function5) | $composer.changed(mutableState) | $composer.changed(mutableIntState) | $composer.changed(mutableState2);
            value$iv2 = $composer.rememberedValue();
            if (!invalid$iv) {
            }
            value$iv2 = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaSheet$1$$ExternalSyntheticLambda5
                public final Object invoke() {
                    return IdeasPageKt.AnonymousClass1.invoke$lambda$17$lambda$16$lambda$15$lambda$14(function5, mutableState, mutableIntState, mutableState2);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            $composer.endReplaceGroup();
            MibotUiKt.MibotButton(strT7, (Function0) value$iv2, modifierWeight$default6, z, false, false, $composer, 0, 48);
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
        public static final Unit invoke$lambda$17$lambda$2$lambda$1$lambda$0(MutableState $text$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            IdeasPageKt.IdeaSheet$lambda$39($text$delegate, StringsKt.take(it, IdeaStore.MAX_TEXT));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$17$lambda$6$lambda$5$lambda$4$lambda$3(int $i, MutableIntState $color$delegate) {
            IdeasPageKt.IdeaSheet$lambda$42($color$delegate, $i);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$17$lambda$11$lambda$8$lambda$7(Function3 $onTask, MutableState $text$delegate, MutableIntState $color$delegate, MutableState $pinned$delegate) {
            $onTask.invoke(IdeasPageKt.IdeaSheet$lambda$38($text$delegate), Integer.valueOf(IdeasPageKt.IdeaSheet$lambda$41($color$delegate)), Boolean.valueOf(IdeasPageKt.IdeaSheet$lambda$44($pinned$delegate)));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$17$lambda$11$lambda$10$lambda$9(Function1 $onChat, MutableState $text$delegate) {
            $onChat.invoke(IdeasPageKt.IdeaSheet$lambda$38($text$delegate));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$17$lambda$16$lambda$13$lambda$12(MutableState $confirmDelete$delegate) {
            IdeasPageKt.IdeaSheet$lambda$48($confirmDelete$delegate, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$17$lambda$16$lambda$15$lambda$14(Function3 $onSave, MutableState $text$delegate, MutableIntState $color$delegate, MutableState $pinned$delegate) {
            $onSave.invoke(IdeasPageKt.IdeaSheet$lambda$38($text$delegate), Integer.valueOf(IdeasPageKt.IdeaSheet$lambda$41($color$delegate)), Boolean.valueOf(IdeasPageKt.IdeaSheet$lambda$44($pinned$delegate)));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdeaSheet$lambda$50$lambda$49(MutableState $confirmDelete$delegate) {
        IdeaSheet$lambda$48($confirmDelete$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaSheet$3, reason: invalid class name */
    /* JADX INFO: compiled from: IdeasPage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmDelete$delegate;
        final /* synthetic */ Function0<Unit> $onDelete;

        AnonymousClass3(Function0<Unit> function0, MutableState<Boolean> mutableState) {
            this.$onDelete = function0;
            this.$confirmDelete$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 $onDelete, MutableState $confirmDelete$delegate) {
            IdeasPageKt.IdeaSheet$lambda$48($confirmDelete$delegate, false);
            $onDelete.invoke();
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C299@14184L37,299@14163L128:IdeasPage.kt#dowxk3");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-774737959, $changed, -1, "com.openminis.app.mibot.ideas.IdeaSheet.<anonymous> (IdeasPage.kt:299)");
            }
            $composer.startReplaceGroup(-999718239);
            ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$onDelete);
            final Function0<Unit> function0 = this.$onDelete;
            final MutableState<Boolean> mutableState = this.$confirmDelete$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaSheet$3$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return IdeasPageKt.AnonymousClass3.invoke$lambda$1$lambda$0(function0, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IdeasPageKt.INSTANCE.m47getLambda2$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaSheet$4, reason: invalid class name */
    /* JADX INFO: compiled from: IdeasPage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmDelete$delegate;

        AnonymousClass4(MutableState<Boolean> mutableState) {
            this.$confirmDelete$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmDelete$delegate) {
            IdeasPageKt.IdeaSheet$lambda$48($confirmDelete$delegate, false);
            return Unit.INSTANCE;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C301@14358L25,301@14337L75:IdeasPage.kt#dowxk3");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1386007017, $changed, -1, "com.openminis.app.mibot.ideas.IdeaSheet.<anonymous> (IdeasPage.kt:301)");
            }
            $composer.startReplaceGroup(-999712683);
            ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$confirmDelete$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaSheet$4$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return IdeasPageKt.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IdeasPageKt.INSTANCE.m48getLambda3$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final void IdeaTaskDialog(final String text, final Function0<Unit> function0, final Function4<? super String, ? super Long, ? super Integer, ? super Integer, Unit> function4, Composer $composer, final int $changed) {
        Composer $composer2;
        final MutableState showDate$delegate;
        Composer $composer3 = $composer.startRestartGroup(-996009621);
        ComposerKt.sourceInformation($composer3, "C(IdeaTaskDialog)P(2,1)310@14685L62,311@14765L50,312@14831L62,313@14914L34,314@14963L68,315@15047L127,347@16991L142,350@17159L63,324@15554L1411,321@15424L1805,354@17271L71,356@17400L20,357@17450L222,363@17702L74,364@17788L29,355@17351L466:IdeasPage.kt#dowxk3");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function4) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-996009621, $dirty2, -1, "com.openminis.app.mibot.ideas.IdeaTaskDialog (IdeasPage.kt:309)");
            }
            $composer3.startReplaceGroup(-357727955);
            ComposerKt.sourceInformation($composer3, "CC(remember):IdeasPage.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = Long.valueOf(IdeaTasks.INSTANCE.defaultFire(System.currentTimeMillis()));
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            long initial = ((Number) it$iv).longValue();
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-357725407);
            ComposerKt.sourceInformation($composer3, "CC(remember):IdeasPage.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(IdeaTasks.INSTANCE.label(text), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState label$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-357723283);
            ComposerKt.sourceInformation($composer3, "CC(remember):IdeasPage.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotLongStateKt.mutableLongStateOf(IdeaTasks.INSTANCE.startOfDay(initial));
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableLongState day$delegate = (MutableLongState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-357720655);
            ComposerKt.sourceInformation($composer3, "CC(remember):IdeasPage.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            MutableState showDate$delegate2 = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-357719053);
            ComposerKt.sourceInformation($composer3, "CC(remember):IdeasPage.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Calendar $this$IdeaTaskDialog_u24lambda_u2463_u24lambda_u2462 = Calendar.getInstance();
                $this$IdeaTaskDialog_u24lambda_u2463_u24lambda_u2462.setTimeInMillis(initial);
                $composer3.updateRememberedValue($this$IdeaTaskDialog_u24lambda_u2463_u24lambda_u2462);
                it$iv5 = $this$IdeaTaskDialog_u24lambda_u2463_u24lambda_u2462;
            }
            Calendar cal = (Calendar) it$iv5;
            $composer3.endReplaceGroup();
            TimePickerState time = TimePickerKt.rememberTimePickerState(cal.get(11), cal.get(12), true, $composer3, 384, 0);
            long today = IdeaTasks.INSTANCE.startOfDay(System.currentTimeMillis());
            long tomorrow = IdeaTasks.INSTANCE.startOfDay(today + 129600000);
            long fire = IdeaTasks.INSTANCE.fireAt(IdeaTaskDialog$lambda$57(day$delegate), time.getHour(), time.getMinute());
            boolean inFuture = fire > System.currentTimeMillis();
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0(function0, ComposableLambdaKt.rememberComposableLambda(68784051, true, new C01501(function4, time, inFuture, label$delegate, day$delegate), $composer3, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(556831157, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt.IdeaTaskDialog.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C350@17161L59:IdeasPage.kt#dowxk3");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(556831157, $changed2, -1, "com.openminis.app.mibot.ideas.IdeaTaskDialog.<anonymous> (IdeasPage.kt:350)");
                    }
                    ButtonKt.TextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IdeasPageKt.INSTANCE.m51getLambda6$app_githubDebug(), $composer4, 805306368, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), (Function2) null, ComposableSingletons$IdeasPageKt.INSTANCE.m52getLambda7$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-858581832, true, new C01513(time, inFuture, label$delegate, today, tomorrow, day$delegate, showDate$delegate2), $composer3, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer3, (($dirty2 >> 3) & 14) | 1772592, 0, 16276);
            if (IdeaTaskDialog$lambda$60(showDate$delegate2)) {
                final DatePickerState state = DatePickerKt.rememberDatePickerState-EU0dCGE(Long.valueOf(utcMidnightOf(IdeaTaskDialog$lambda$57(day$delegate))), (Long) null, (IntRange) null, 0, (SelectableDates) null, $composer3, 0, 30);
                $composer2 = $composer3;
                $composer2.startReplaceGroup(-357641117);
                ComposerKt.sourceInformation($composer2, "CC(remember):IdeasPage.kt#9igjgp");
                Object it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    showDate$delegate = showDate$delegate2;
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$$ExternalSyntheticLambda6
                        public final Object invoke() {
                            return IdeasPageKt.IdeaTaskDialog$lambda$65$lambda$64(showDate$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv6 = value$iv5;
                } else {
                    showDate$delegate = showDate$delegate2;
                }
                $composer2.endReplaceGroup();
                DatePickerDialog_androidKt.DatePickerDialog-GmEhDVc((Function0) it$iv6, ComposableLambdaKt.rememberComposableLambda(1976112542, true, new C01525(state, day$delegate, showDate$delegate), $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1900966052, true, new AnonymousClass6(showDate$delegate), $composer2, 54), (Shape) null, 0.0f, (DatePickerColors) null, (DialogProperties) null, ComposableLambdaKt.rememberComposableLambda(764132903, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt.IdeaTaskDialog.7
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$DatePickerDialog, Composer $composer4, int $changed2) {
                        Intrinsics.checkNotNullParameter($this$DatePickerDialog, "$this$DatePickerDialog");
                        ComposerKt.sourceInformation($composer4, "C364@17790L25:IdeasPage.kt#dowxk3");
                        if (($changed2 & 17) == 16 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(764132903, $changed2, -1, "com.openminis.app.mibot.ideas.IdeaTaskDialog.<anonymous> (IdeasPage.kt:364)");
                        }
                        DatePickerKt.DatePicker(state, (Modifier) null, (DatePickerFormatter) null, (Function2) null, (Function2) null, false, (DatePickerColors) null, $composer4, 0, 126);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), $composer2, 100666422, 244);
            } else {
                $composer2 = $composer3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2) {
                    return IdeasPageKt.IdeaTaskDialog$lambda$66(text, function0, function4, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String IdeaTaskDialog$lambda$54(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IdeaTaskDialog$lambda$55(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long IdeaTaskDialog$lambda$57(MutableLongState $day$delegate) {
        LongState $this$getValue$iv = (LongState) $day$delegate;
        return $this$getValue$iv.getLongValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IdeaTaskDialog$lambda$58(MutableLongState $day$delegate, long j) {
        $day$delegate.setLongValue(j);
    }

    private static final boolean IdeaTaskDialog$lambda$60(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IdeaTaskDialog$lambda$61(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaTaskDialog$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: IdeasPage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C01513 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableLongState $day$delegate;
        final /* synthetic */ boolean $inFuture;
        final /* synthetic */ MutableState<String> $label$delegate;
        final /* synthetic */ MutableState<Boolean> $showDate$delegate;
        final /* synthetic */ TimePickerState $time;
        final /* synthetic */ long $today;
        final /* synthetic */ long $tomorrow;

        C01513(TimePickerState timePickerState, boolean z, MutableState<String> mutableState, long j, long j2, MutableLongState mutableLongState, MutableState<Boolean> mutableState2) {
            this.$time = timePickerState;
            this.$inFuture = z;
            this.$label$delegate = mutableState;
            this.$today = j;
            this.$tomorrow = j2;
            this.$day$delegate = mutableLongState;
            this.$showDate$delegate = mutableState2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Function0 factory$iv$iv$iv2;
            Object value$iv;
            int i;
            String strT;
            ComposerKt.sourceInformation($composer, "C325@15599L21,325@15568L1387:IdeasPage.kt#dowxk3");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-858581832, $changed, -1, "com.openminis.app.mibot.ideas.IdeaTaskDialog.<anonymous> (IdeasPage.kt:325)");
            }
            Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
            TimePickerState timePickerState = this.$time;
            boolean z = this.$inFuture;
            final MutableState<String> mutableState = this.$label$delegate;
            final long j = this.$today;
            final long j2 = this.$tomorrow;
            final MutableLongState mutableLongState = this.$day$delegate;
            final MutableState<Boolean> mutableState2 = this.$showDate$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv3;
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
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -674987486, "C326@15683L23,326@15716L21,326@15641L97,327@15755L30,328@15802L739,339@16558L30,340@16605L23,344@16856L84,344@16842L99:IdeasPage.kt#dowxk3");
            String strIdeaTaskDialog$lambda$54 = IdeasPageKt.IdeaTaskDialog$lambda$54(mutableState);
            $composer.startReplaceGroup(-1130152380);
            ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
            Object value$iv2 = $composer.rememberedValue();
            if (value$iv2 == Composer.Companion.getEmpty()) {
                value$iv2 = new Function1() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaTaskDialog$3$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return IdeasPageKt.C01513.invoke$lambda$9$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
            }
            $composer.endReplaceGroup();
            MibotControlsKt.GlassField-llUQ5bY(strIdeaTaskDialog$lambda$54, (Function1) value$iv2, LangKt.t("任务名", "Task name", $composer, 54), (Modifier) null, (String) null, false, false, 0, 0, (String) null, $composer, 48, 1016);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv$iv = Modifier.Companion;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv2 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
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
            int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i5 = ((48 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u249_u24lambda_u248 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 610839060, "C329@15892L16,329@15920L15,329@15880L110,330@16023L19,330@16054L18,330@16011L119,334@16385L19,332@16215L308:IdeasPage.kt#dowxk3");
            String strT2 = LangKt.t("今天", "Today", $composer, 54);
            boolean z2 = IdeasPageKt.IdeaTaskDialog$lambda$57(mutableLongState) != j;
            Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u249_u24lambda_u248, Modifier.Companion, 1.0f, false, 2, (Object) null);
            $composer.startReplaceGroup(1405178459);
            ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
            boolean invalid$iv = $composer.changed(j);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                value$iv = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaTaskDialog$3$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return IdeasPageKt.C01513.invoke$lambda$9$lambda$8$lambda$3$lambda$2(j, mutableLongState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotButton(strT2, (Function0) value$iv, modifierWeight$default, false, z2, false, $composer, 0, 40);
            String strT3 = LangKt.t("明天", "Tomorrow", $composer, 54);
            boolean z3 = IdeasPageKt.IdeaTaskDialog$lambda$57(mutableLongState) != j2;
            Modifier modifierWeight$default2 = RowScope.weight$default($this$invoke_u24lambda_u249_u24lambda_u248, Modifier.Companion, 1.0f, false, 2, (Object) null);
            $composer.startReplaceGroup(1405182750);
            ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(j2);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaTaskDialog$3$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return IdeasPageKt.C01513.invoke$lambda$9$lambda$8$lambda$5$lambda$4(j2, mutableLongState);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv2 = value$iv3;
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotButton(strT3, (Function0) it$iv2, modifierWeight$default2, false, z3, false, $composer, 0, 40);
            boolean other = (IdeasPageKt.IdeaTaskDialog$lambda$57(mutableLongState) == j || IdeasPageKt.IdeaTaskDialog$lambda$57(mutableLongState) == j2) ? false : true;
            $composer.startReplaceGroup(1405189165);
            ComposerKt.sourceInformation($composer, "333@16333L16");
            if (other) {
                strT = new SimpleDateFormat("MM-dd", Locale.getDefault()).format(new Date(IdeasPageKt.IdeaTaskDialog$lambda$57(mutableLongState)));
                i = 54;
            } else {
                i = 54;
                strT = LangKt.t("选日期", "Pick", $composer, 54);
            }
            $composer.endReplaceGroup();
            Intrinsics.checkNotNull(strT);
            boolean z4 = !other;
            Modifier modifierWeight$default3 = RowScope.weight$default($this$invoke_u24lambda_u249_u24lambda_u248, Modifier.Companion, 1.0f, false, 2, (Object) null);
            $composer.startReplaceGroup(1405193343);
            ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
            Object it$iv3 = $composer.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaTaskDialog$3$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return IdeasPageKt.C01513.invoke$lambda$9$lambda$8$lambda$7$lambda$6(mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv3 = value$iv4;
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotButton(strT, (Function0) it$iv3, modifierWeight$default3, false, z4, false, $composer, 48, 40);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
            int i6 = i;
            TimePickerKt.TimeInput(timePickerState, (Modifier) null, (TimePickerColors) null, $composer, 0, 6);
            $composer.startReplaceGroup(-1130121439);
            ComposerKt.sourceInformation($composer, "342@16687L46,342@16757L11,342@16682L125");
            if (!z) {
                TextKt.Text--4IGK_g(LangKt.t("这个时间已经过去了", "That time has already passed", $composer, i6), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 131058);
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotFootnote(LangKt.t("到点后会在新对话里把这个点子交给 AI 执行，只运行一次。", "At that time the idea runs once in a new chat.", $composer, i6), $composer, 0);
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
        public static final Unit invoke$lambda$9$lambda$1$lambda$0(MutableState $label$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            IdeasPageKt.IdeaTaskDialog$lambda$55($label$delegate, StringsKt.take(it, 60));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$3$lambda$2(long $today, MutableLongState $day$delegate) {
            IdeasPageKt.IdeaTaskDialog$lambda$58($day$delegate, $today);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$5$lambda$4(long $tomorrow, MutableLongState $day$delegate) {
            IdeasPageKt.IdeaTaskDialog$lambda$58($day$delegate, $tomorrow);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$6(MutableState $showDate$delegate) {
            IdeasPageKt.IdeaTaskDialog$lambda$61($showDate$delegate, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaTaskDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: IdeasPage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C01501 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableLongState $day$delegate;
        final /* synthetic */ boolean $inFuture;
        final /* synthetic */ MutableState<String> $label$delegate;
        final /* synthetic */ Function4<String, Long, Integer, Integer, Unit> $onCreate;
        final /* synthetic */ TimePickerState $time;

        /* JADX WARN: Multi-variable type inference failed */
        C01501(Function4<? super String, ? super Long, ? super Integer, ? super Integer, Unit> function4, TimePickerState timePickerState, boolean z, MutableState<String> mutableState, MutableLongState mutableLongState) {
            this.$onCreate = function4;
            this.$time = timePickerState;
            this.$inFuture = z;
            this.$label$delegate = mutableState;
            this.$day$delegate = mutableLongState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function4 $onCreate, TimePickerState $time, MutableState $label$delegate, MutableLongState $day$delegate) {
            $onCreate.invoke(IdeasPageKt.IdeaTaskDialog$lambda$54($label$delegate), Long.valueOf(IdeasPageKt.IdeaTaskDialog$lambda$57($day$delegate)), Integer.valueOf($time.getHour()), Integer.valueOf($time.getMinute()));
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C348@17026L48,348@17005L118:IdeasPage.kt#dowxk3");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(68784051, $changed, -1, "com.openminis.app.mibot.ideas.IdeaTaskDialog.<anonymous> (IdeasPage.kt:348)");
            }
            $composer.startReplaceGroup(-1557173954);
            ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$onCreate) | $composer.changedInstance(this.$time);
            final Function4<String, Long, Integer, Integer, Unit> function4 = this.$onCreate;
            final TimePickerState timePickerState = this.$time;
            final MutableState<String> mutableState = this.$label$delegate;
            final MutableLongState mutableLongState = this.$day$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaTaskDialog$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return IdeasPageKt.C01501.invoke$lambda$1$lambda$0(function4, timePickerState, mutableState, mutableLongState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, (Modifier) null, this.$inFuture, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IdeasPageKt.INSTANCE.m50getLambda5$app_githubDebug(), $composer, 805306368, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaTaskDialog$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: IdeasPage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C01525 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableLongState $day$delegate;
        final /* synthetic */ MutableState<Boolean> $showDate$delegate;
        final /* synthetic */ DatePickerState $state;

        C01525(DatePickerState datePickerState, MutableLongState mutableLongState, MutableState<Boolean> mutableState) {
            this.$state = datePickerState;
            this.$day$delegate = mutableLongState;
            this.$showDate$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C358@17489L144,358@17468L190:IdeasPage.kt#dowxk3");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1976112542, $changed, -1, "com.openminis.app.mibot.ideas.IdeaTaskDialog.<anonymous> (IdeasPage.kt:358)");
            }
            $composer.startReplaceGroup(-1557159042);
            ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$state);
            final DatePickerState datePickerState = this.$state;
            final MutableLongState mutableLongState = this.$day$delegate;
            final MutableState<Boolean> mutableState = this.$showDate$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaTaskDialog$5$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return IdeasPageKt.C01525.invoke$lambda$2$lambda$1(datePickerState, mutableLongState, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IdeasPageKt.INSTANCE.m53getLambda8$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(DatePickerState $state, MutableLongState $day$delegate, MutableState $showDate$delegate) {
            Long selectedDateMillis = $state.getSelectedDateMillis();
            if (selectedDateMillis != null) {
                long it = selectedDateMillis.longValue();
                IdeasPageKt.IdeaTaskDialog$lambda$58($day$delegate, IdeasPageKt.localDayFromUtcMidnight(it));
            }
            IdeasPageKt.IdeaTaskDialog$lambda$61($showDate$delegate, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdeaTaskDialog$lambda$65$lambda$64(MutableState $showDate$delegate) {
        IdeaTaskDialog$lambda$61($showDate$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaTaskDialog$6, reason: invalid class name */
    /* JADX INFO: compiled from: IdeasPage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showDate$delegate;

        AnonymousClass6(MutableState<Boolean> mutableState) {
            this.$showDate$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showDate$delegate) {
            IdeasPageKt.IdeaTaskDialog$lambda$61($showDate$delegate, false);
            return Unit.INSTANCE;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C363@17725L20,363@17704L70:IdeasPage.kt#dowxk3");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1900966052, $changed, -1, "com.openminis.app.mibot.ideas.IdeaTaskDialog.<anonymous> (IdeasPage.kt:363)");
            }
            $composer.startReplaceGroup(-1557151614);
            ComposerKt.sourceInformation($composer, "CC(remember):IdeasPage.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showDate$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.mibot.ideas.IdeasPageKt$IdeaTaskDialog$6$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return IdeasPageKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IdeasPageKt.INSTANCE.m54getLambda9$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final long utcMidnightOf(long localDayStart) {
        Calendar l = Calendar.getInstance();
        l.setTimeInMillis(localDayStart);
        Calendar $this$utcMidnightOf_u24lambda_u2468 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        $this$utcMidnightOf_u24lambda_u2468.clear();
        $this$utcMidnightOf_u24lambda_u2468.set(l.get(1), l.get(2), l.get(5), 0, 0, 0);
        return $this$utcMidnightOf_u24lambda_u2468.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long localDayFromUtcMidnight(long utcMs) {
        Calendar u = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        u.setTimeInMillis(utcMs);
        Calendar $this$localDayFromUtcMidnight_u24lambda_u2470 = Calendar.getInstance();
        $this$localDayFromUtcMidnight_u24lambda_u2470.clear();
        $this$localDayFromUtcMidnight_u24lambda_u2470.set(u.get(1), u.get(2), u.get(5), 0, 0, 0);
        return $this$localDayFromUtcMidnight_u24lambda_u2470.getTimeInMillis();
    }
}
