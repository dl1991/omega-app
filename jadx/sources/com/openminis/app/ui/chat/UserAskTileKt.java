package com.openminis.app.ui.chat;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import com.openminis.app.R;
import com.openminis.app.agent.userask.PendingAsk;
import com.openminis.app.agent.userask.UserAskAnswer;
import com.openminis.app.agent.userask.UserAskCenter;
import com.openminis.app.agent.userask.UserAskParser;
import com.openminis.app.agent.userask.UserAskQuestion;
import com.openminis.app.agent.userask.UserAskRequest;
import com.openminis.app.agent.userask.UserAskResolver;
import com.openminis.app.agent.userask.UserAskResultStatus;
import com.openminis.app.agent.userask.UserAskState;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: UserAskTile.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0001¢\u0006\u0002\u0010\u0007\u001a\u001f\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0003¢\u0006\u0002\u0010\u0013\u001a3\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b²\u0006\u0016\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001d0\u0010X\u008a\u0084\u0002"}, d2 = {"UserAskThumbContent", "", "block", "Lcom/openminis/app/ui/chat/AssistantBlock;", "fallback", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/openminis/app/ui/chat/AssistantBlock;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "UserAskTile", "content", "Lcom/openminis/app/ui/chat/UserAskTileContent;", "tint", "Landroidx/compose/ui/graphics/Color;", "UserAskTile-RPmYEkk", "(Lcom/openminis/app/ui/chat/UserAskTileContent;JLandroidx/compose/runtime/Composer;I)V", "statusWords", "", "Lcom/openminis/app/agent/userask/UserAskResultStatus;", "", "(Landroidx/compose/runtime/Composer;I)Ljava/util/Map;", "tileLineText", "Landroidx/compose/ui/text/AnnotatedString;", "l", "Lcom/openminis/app/ui/chat/UserAskTileLine;", "words", "tileLineText-bw27NRU", "(Lcom/openminis/app/ui/chat/UserAskTileLine;JLjava/util/Map;)Landroidx/compose/ui/text/AnnotatedString;", "app_githubDebug", "asks", "Lcom/openminis/app/agent/userask/PendingAsk;"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class UserAskTileKt {

    /* JADX INFO: compiled from: UserAskTile.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[UserAskCardPhase.values().length];
            try {
                iArr[UserAskCardPhase.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[UserAskCardPhase.WAITING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[UserAskCardPhase.RESOLVED_LIVE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[UserAskCardPhase.RESOLVED_STORED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[UserAskCardPhase.STOPPED_STORED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[UserAskCardPhase.NOT_ASKED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[UserAskTileTitle.values().length];
            try {
                iArr2[UserAskTileTitle.NEEDS_ANSWER.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[UserAskTileTitle.NEEDS_APPROVAL.ordinal()] = 2;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[UserAskTileTitle.HIGH_RISK.ordinal()] = 3;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr2[UserAskTileTitle.QUESTION_FOR_YOU.ordinal()] = 4;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskThumbContent$lambda$5(AssistantBlock assistantBlock, Function2 function2, int i, Composer composer, int i2) throws Throwable {
        UserAskThumbContent(assistantBlock, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskThumbContent$lambda$7(AssistantBlock assistantBlock, Function2 function2, int i, Composer composer, int i2) throws Throwable {
        UserAskThumbContent(assistantBlock, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskThumbContent$lambda$8(AssistantBlock assistantBlock, Function2 function2, int i, Composer composer, int i2) throws Throwable {
        UserAskThumbContent(assistantBlock, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskTile_RPmYEkk$lambda$12(UserAskTileContent userAskTileContent, long j, int i, Composer composer, int i2) throws Throwable {
        m818UserAskTileRPmYEkk(userAskTileContent, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void UserAskThumbContent(final AssistantBlock block, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) throws Throwable {
        Object element$iv;
        Pair pair;
        UserAskState state;
        PendingAsk it;
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(function2, "fallback");
        Composer $composer2 = $composer.startRestartGroup(-143630045);
        ComposerKt.sourceInformation($composer2, "C(UserAskThumbContent)176@8330L16,178@8434L76,179@8528L71,204@9944L26:UserAskTile.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(block) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-143630045, $dirty, -1, "com.openminis.app.ui.chat.UserAskThumbContent (UserAskTile.kt:175)");
            }
            State asks$delegate = SnapshotStateKt.collectAsState(UserAskCenter.INSTANCE.getAsks(), (CoroutineContext) null, $composer2, 0, 1);
            Iterable $this$firstOrNull$iv = UserAskThumbContent$lambda$0(asks$delegate).values();
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                } else {
                    element$iv = it2.next();
                    it = (PendingAsk) element$iv;
                }
            } while (!Intrinsics.areEqual(it.getToolCallId(), block.getId()));
            PendingAsk live = (PendingAsk) element$iv;
            String toolArgs = block.getToolArgs();
            $composer2.startReplaceGroup(1482014539);
            ComposerKt.sourceInformation($composer2, "CC(remember):UserAskTile.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(toolArgs);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object objM8parseIoAF18A = UserAskParser.INSTANCE.m8parseIoAF18A(block.getToolArgs());
                if (Result.isFailure-impl(objM8parseIoAF18A)) {
                    objM8parseIoAF18A = null;
                }
                Object value$iv = (UserAskRequest) objM8parseIoAF18A;
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            UserAskRequest request = (UserAskRequest) it$iv;
            $composer2.endReplaceGroup();
            String content = block.getContent();
            $composer2.startReplaceGroup(1482017542);
            ComposerKt.sourceInformation($composer2, "CC(remember):UserAskTile.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(content);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = UserAskResolver.INSTANCE.parseResults(block.getContent());
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            List<UserAskResolver.Parsed> list = (List) it$iv2;
            $composer2.endReplaceGroup();
            boolean z = true;
            UserAskCardPhase phase = UserAskCardPhase.INSTANCE.resolve((live != null ? live.getState() : null) == UserAskState.PENDING, (live == null || (state = live.getState()) == null || !state.isTerminal()) ? false : true, !list.isEmpty(), request != null, block.getToolStatus());
            switch (WhenMappings.$EnumSwitchMapping$0[phase.ordinal()]) {
                case SendReturnMode.PREF_SEND /* 1 */:
                    $composer2.startReplaceGroup(1482031674);
                    $composer2.endReplaceGroup();
                    Intrinsics.checkNotNull(live);
                    int i = RangesKt.coerceIn(live.getCurrentIndex(), CollectionsKt.getIndices(live.getQuestions()));
                    pair = TuplesKt.to(UserAskTileModel.INSTANCE.pendingTile(live.getQuestions(), i, (UserAskAnswer) CollectionsKt.getOrNull(live.getAnswers(), i)), Color.box-impl(UserAskTint.INSTANCE.m820forQuestionvNxB06k((UserAskQuestion) CollectionsKt.getOrNull(live.getQuestions(), i))));
                    break;
                case 2:
                    $composer2.startReplaceGroup(-1301404904);
                    ComposerKt.sourceInformation($composer2, "194@9301L10");
                    List<UserAskQuestion> questions = request != null ? request.getQuestions() : null;
                    List<UserAskQuestion> list2 = questions;
                    if (list2 != null && !list2.isEmpty()) {
                        z = false;
                    }
                    if (z) {
                        function2.invoke($composer2, Integer.valueOf(($dirty >> 3) & 14));
                        $composer2.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskTileKt$$ExternalSyntheticLambda0
                                public final Object invoke(Object obj, Object obj2) {
                                    return UserAskTileKt.UserAskThumbContent$lambda$5(block, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    pair = TuplesKt.to(UserAskTileModel.INSTANCE.pendingTile(questions, 0, null), Color.box-impl(UserAskTint.INSTANCE.m820forQuestionvNxB06k((UserAskQuestion) CollectionsKt.first(questions))));
                    $composer2.endReplaceGroup();
                    break;
                case 3:
                    $composer2.startReplaceGroup(1482047883);
                    $composer2.endReplaceGroup();
                    Intrinsics.checkNotNull(live);
                    pair = TuplesKt.to(UserAskTileModel.INSTANCE.resolvedTile(live.getQuestions(), UserAskResolver.INSTANCE.parseResults(live.getResultJson())), Color.box-impl(UserAskTint.INSTANCE.m824getQuestion0d7_KjU()));
                    break;
                case 4:
                    $composer2.startReplaceGroup(1482053745);
                    $composer2.endReplaceGroup();
                    UserAskTileModel userAskTileModel = UserAskTileModel.INSTANCE;
                    Intrinsics.checkNotNull(request);
                    pair = TuplesKt.to(userAskTileModel.resolvedTile(request.getQuestions(), list), Color.box-impl(UserAskTint.INSTANCE.m824getQuestion0d7_KjU()));
                    break;
                case 5:
                    $composer2.startReplaceGroup(1482057782);
                    $composer2.endReplaceGroup();
                    UserAskTileModel userAskTileModel2 = UserAskTileModel.INSTANCE;
                    Intrinsics.checkNotNull(request);
                    pair = TuplesKt.to(userAskTileModel2.resolvedTile(request.getQuestions(), CollectionsKt.emptyList()), Color.box-impl(UserAskTint.INSTANCE.m824getQuestion0d7_KjU()));
                    break;
                case 6:
                    $composer2.startReplaceGroup(-1300726035);
                    ComposerKt.sourceInformation($composer2, "202@9913L10");
                    function2.invoke($composer2, Integer.valueOf(($dirty >> 3) & 14));
                    $composer2.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskTileKt$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj, Object obj2) {
                                return UserAskTileKt.UserAskThumbContent$lambda$7(block, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                default:
                    $composer2.startReplaceGroup(1482030631);
                    $composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            UserAskTileContent content2 = (UserAskTileContent) pair.component1();
            long tint = ((Color) pair.component2()).unbox-impl();
            m818UserAskTileRPmYEkk(content2, tint, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskTileKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return UserAskTileKt.UserAskThumbContent$lambda$8(block, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Map<String, PendingAsk> UserAskThumbContent$lambda$0(State<? extends Map<String, PendingAsk>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:69:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x0456  */
    /* JADX WARN: Code duplicated, block: B:77:0x04b1 A[LOOP:0: B:75:0x04ab->B:77:0x04b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x0533  */
    /* JADX WARN: Code duplicated, block: B:83:0x05b9  */
    /* JADX WARN: Not found block with instruction: 0x0222: MOVE (r4v0 ?? I:??[OBJECT, ARRAY] A[D('$composer' androidx.compose.runtime.Composer)]) A[DONT_GENERATE, REMOVE] (LINE:349) */
    /* JADX INFO: renamed from: UserAskTile-RPmYEkk, reason: not valid java name */
    private static final void m818UserAskTileRPmYEkk(final UserAskTileContent content, long tint, Composer $composer, final int $changed) throws Throwable {
        int i;
        String it;
        MeasurePolicy measurePolicy$iv;
        boolean z;
        Composer $composer2;
        Map<UserAskResultStatus, String> map;
        int more;
        final long j;
        int more2;
        Composer $composer3 = $composer.startRestartGroup(-1294130264);
        ComposerKt.sourceInformation($composer3, "C(UserAskTile)P(!,1:c#ui.graphics.Color)212@10263L373,220@10702L13,221@10720L1434:UserAskTile.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(content) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(tint) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            j = tint;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1294130264, $dirty2, -1, "com.openminis.app.ui.chat.UserAskTile (UserAskTile.kt:208)");
            }
            Pair<List<UserAskTileLine>, Integer> pairFitTile = UserAskTileModel.INSTANCE.fitTile(content.getLines(), UserAskTileModel.capacity$default(UserAskTileModel.INSTANCE, 0.0f, 0.0f, 0.0f, 7, null));
            List<UserAskTileLine> lines = (List) pairFitTile.component1();
            int more3 = ((Number) pairFitTile.component2()).intValue();
            long titleSize = TextUnitKt.getSp(7.0f);
            long lineSize = TextUnitKt.getSp(5.5f);
            switch (WhenMappings.$EnumSwitchMapping$1[content.getTitle().ordinal()]) {
                case SendReturnMode.PREF_SEND /* 1 */:
                    i = R.string.user_ask_needs_answer;
                    break;
                case 2:
                    i = R.string.user_ask_needs_approval;
                    break;
                case 3:
                    i = R.string.user_ask_high_risk;
                    break;
                case 4:
                    i = R.string.user_ask_question_for_you;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            String strStringResource = StringResources_androidKt.stringResource(i, $composer3, 0);
            String it2 = content.getHeader();
            if (it2 == null || (it = " · " + it2) == null) {
                it = "";
            }
            String title = strStringResource + it;
            Map<UserAskResultStatus, String> mapStatusWords = statusWords($composer3, 0);
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4), Dp.constructor-impl(4), Dp.constructor-impl(4), Dp.constructor-impl(3));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -581713833, "C222@10833L807:UserAskTile.kt#6dln9g");
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv$iv = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(1), 7, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv = measurePolicy$iv3;
            } else {
                measurePolicy$iv = measurePolicy$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i5 = ((390 >> 6) & 112) | 6;
                RowScope $this$UserAskTile_RPmYEkk_u24lambda_u2411_u24lambda_u2410 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -633863700, "C223@10943L243:UserAskTile.kt#6dln9g");
                TextUnitKt.checkArithmetic--R2X_6o(titleSize);
                TextKt.Text--4IGK_g(title, RowScope.weight$default($this$UserAskTile_RPmYEkk_u24lambda_u2411_u24lambda_u2410, Modifier.Companion, 1.0f, false, 2, (Object) null), Color.Companion.getWhite-0d7_KjU(), titleSize, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.pack(TextUnit.getRawType-impl(titleSize), TextUnit.getValue-impl(titleSize) * 1.25f), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 200064, 3120, 119760);
                $composer3.startReplaceGroup(-851723273);
                ComposerKt.sourceInformation($composer3, "228@11252L28,231@11421L195");
                if (content.getTrailing().length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer3, 6);
                    String trailing = content.getTrailing();
                    TextUnitKt.checkArithmetic--R2X_6o(lineSize);
                    $composer2 = $composer3;
                    more = more3;
                    map = mapStatusWords;
                    TextKt.Text--4IGK_g(trailing, (Modifier) null, tint, lineSize, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.pack(TextUnit.getRawType-impl(lineSize), TextUnit.getValue-impl(lineSize) * 1.25f), 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, (($dirty2 << 3) & 896) | 199680, 3072, 121810);
                } else {
                    $composer2 = $composer3;
                    map = mapStatusWords;
                    more = more3;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r6.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r6);
                ComposerKt.sourceInformationMarkerEnd((Composer) r6);
                ComposerKt.sourceInformationMarkerEnd((Composer) r6);
                $composer3.startReplaceGroup(-1681307838);
                ComposerKt.sourceInformation($composer3, "*238@11680L272");
                for (UserAskTileLine l : lines) {
                    AnnotatedString annotatedStringM819tileLineTextbw27NRU = m819tileLineTextbw27NRU(l, tint, map);
                    TextUnitKt.checkArithmetic--R2X_6o(lineSize);
                    TextKt.Text-IbK3jfQ(annotatedStringM819tileLineTextbw27NRU, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(1), 7, (Object) null), 0L, lineSize, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.pack(TextUnit.getRawType-impl(lineSize), TextUnit.getValue-impl(lineSize) * 1.25f), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, l.getMaxLines(), 0, (Map) null, (Function1) null, (TextStyle) null, $composer3, 3120, 48, 250868);
                }
                j = tint;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1681297670);
                ComposerKt.sourceInformation($composer3, "246@11999L139");
                more2 = more;
                if (more2 > 0) {
                    TextUnitKt.checkArithmetic--R2X_6o(lineSize);
                    TextKt.Text--4IGK_g("+" + more2, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), lineSize, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.pack(TextUnit.getRawType-impl(lineSize), TextUnit.getValue-impl(lineSize) * 1.25f), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200064, 0, 130002);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r22.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r22);
                ComposerKt.sourceInformationMarkerEnd((Composer) r22);
                ComposerKt.sourceInformationMarkerEnd((Composer) r22);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i7 = ((390 >> 6) & 112) | 6;
            RowScope $this$UserAskTile_RPmYEkk_u24lambda_u2411_u24lambda_u2411 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -633863700, "C223@10943L243:UserAskTile.kt#6dln9g");
            TextUnitKt.checkArithmetic--R2X_6o(titleSize);
            TextKt.Text--4IGK_g(title, RowScope.weight$default($this$UserAskTile_RPmYEkk_u24lambda_u2411_u24lambda_u2411, Modifier.Companion, 1.0f, false, 2, (Object) null), Color.Companion.getWhite-0d7_KjU(), titleSize, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.pack(TextUnit.getRawType-impl(titleSize), TextUnit.getValue-impl(titleSize) * 1.25f), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 200064, 3120, 119760);
            $composer3.startReplaceGroup(-851723273);
            ComposerKt.sourceInformation($composer3, "228@11252L28,231@11421L195");
            if (content.getTrailing().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer3, 6);
                String trailing2 = content.getTrailing();
                TextUnitKt.checkArithmetic--R2X_6o(lineSize);
                $composer2 = $composer3;
                more = more3;
                map = mapStatusWords;
                TextKt.Text--4IGK_g(trailing2, (Modifier) null, tint, lineSize, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.pack(TextUnit.getRawType-impl(lineSize), TextUnit.getValue-impl(lineSize) * 1.25f), 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, (($dirty2 << 3) & 896) | 199680, 3072, 121810);
            } else {
                $composer2 = $composer3;
                map = mapStatusWords;
                more = more3;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            r6.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer) r6);
            ComposerKt.sourceInformationMarkerEnd((Composer) r6);
            ComposerKt.sourceInformationMarkerEnd((Composer) r6);
            $composer3.startReplaceGroup(-1681307838);
            ComposerKt.sourceInformation($composer3, "*238@11680L272");
            while (r1.hasNext()) {
                AnnotatedString annotatedStringM819tileLineTextbw27NRU2 = m819tileLineTextbw27NRU(l, tint, map);
                TextUnitKt.checkArithmetic--R2X_6o(lineSize);
                TextKt.Text-IbK3jfQ(annotatedStringM819tileLineTextbw27NRU2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(1), 7, (Object) null), 0L, lineSize, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.pack(TextUnit.getRawType-impl(lineSize), TextUnit.getValue-impl(lineSize) * 1.25f), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, l.getMaxLines(), 0, (Map) null, (Function1) null, (TextStyle) null, $composer3, 3120, 48, 250868);
            }
            j = tint;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1681297670);
            ComposerKt.sourceInformation($composer3, "246@11999L139");
            more2 = more;
            if (more2 > 0) {
                TextUnitKt.checkArithmetic--R2X_6o(lineSize);
                TextKt.Text--4IGK_g("+" + more2, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), lineSize, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.pack(TextUnit.getRawType-impl(lineSize), TextUnit.getValue-impl(lineSize) * 1.25f), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200064, 0, 130002);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            r22.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer) r22);
            ComposerKt.sourceInformationMarkerEnd((Composer) r22);
            ComposerKt.sourceInformationMarkerEnd((Composer) r22);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskTileKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return UserAskTileKt.UserAskTile_RPmYEkk$lambda$12(content, j, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Map<UserAskResultStatus, String> statusWords(Composer $composer, int $changed) {
        $composer.startReplaceGroup(-710467909);
        ComposerKt.sourceInformation($composer, "C(statusWords)253@12275L42,254@12352L42,255@12433L47,256@12518L39,257@12593L40,258@12670L43,259@12752L41,260@12834L47:UserAskTile.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-710467909, $changed, -1, "com.openminis.app.ui.chat.statusWords (UserAskTile.kt:252)");
        }
        Map<UserAskResultStatus, String> mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to(UserAskResultStatus.ANSWERED, StringResources_androidKt.stringResource(R.string.user_ask_answered, $composer, 0)), TuplesKt.to(UserAskResultStatus.OTHER, StringResources_androidKt.stringResource(R.string.user_ask_answered, $composer, 0)), TuplesKt.to(UserAskResultStatus.DELEGATED, StringResources_androidKt.stringResource(R.string.user_ask_left_to_minis, $composer, 0)), TuplesKt.to(UserAskResultStatus.APPROVED, StringResources_androidKt.stringResource(R.string.user_ask_allow, $composer, 0)), TuplesKt.to(UserAskResultStatus.DENIED, StringResources_androidKt.stringResource(R.string.user_ask_cancel, $composer, 0)), TuplesKt.to(UserAskResultStatus.TIMEOUT, StringResources_androidKt.stringResource(R.string.user_ask_timed_out, $composer, 0)), TuplesKt.to(UserAskResultStatus.DISMISSED, StringResources_androidKt.stringResource(R.string.user_ask_skipped, $composer, 0)), TuplesKt.to(UserAskResultStatus.UNAVAILABLE, StringResources_androidKt.stringResource(R.string.user_ask_could_not_ask, $composer, 0))});
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return mapMapOf;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: tileLineText-bw27NRU, reason: not valid java name */
    private static final AnnotatedString m819tileLineTextbw27NRU(UserAskTileLine l, long tint, Map<UserAskResultStatus, String> map) throws Throwable {
        AnnotatedString.Builder $this$tileLineText_bw27NRU_u24lambda_u2423 = new AnnotatedString.Builder(0, 1, (DefaultConstructorMarker) null);
        long white = Color.Companion.getWhite-0d7_KjU();
        UserAskTileLine.Kind k = l.getKind();
        if (Intrinsics.areEqual(k, UserAskTileLine.Kind.Question.INSTANCE)) {
            SpanStyle style$iv = new SpanStyle(Color.copy-wmQWz5c$default(white, 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65530, (DefaultConstructorMarker) null);
            int index$iv = $this$tileLineText_bw27NRU_u24lambda_u2423.pushStyle(style$iv);
            try {
                $this$tileLineText_bw27NRU_u24lambda_u2423.append(l.getText());
                Unit unit = Unit.INSTANCE;
            } finally {
                $this$tileLineText_bw27NRU_u24lambda_u2423.pop(index$iv);
            }
        } else if (Intrinsics.areEqual(k, UserAskTileLine.Kind.Command.INSTANCE)) {
            SpanStyle style$iv2 = new SpanStyle(Color.copy-wmQWz5c$default(white, 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65502, (DefaultConstructorMarker) null);
            int index$iv2 = $this$tileLineText_bw27NRU_u24lambda_u2423.pushStyle(style$iv2);
            try {
                $this$tileLineText_bw27NRU_u24lambda_u2423.append(l.getText());
                Unit unit2 = Unit.INSTANCE;
            } finally {
                $this$tileLineText_bw27NRU_u24lambda_u2423.pop(index$iv2);
            }
        } else if (Intrinsics.areEqual(k, UserAskTileLine.Kind.Impact.INSTANCE)) {
            SpanStyle style$iv3 = new SpanStyle(tint, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null);
            int index$iv3 = $this$tileLineText_bw27NRU_u24lambda_u2423.pushStyle(style$iv3);
            try {
                $this$tileLineText_bw27NRU_u24lambda_u2423.append("⚠ ");
                Unit unit3 = Unit.INSTANCE;
                $this$tileLineText_bw27NRU_u24lambda_u2423.pop(index$iv3);
                SpanStyle style$iv4 = new SpanStyle(Color.copy-wmQWz5c$default(white, 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null);
                int index$iv4 = $this$tileLineText_bw27NRU_u24lambda_u2423.pushStyle(style$iv4);
                try {
                    $this$tileLineText_bw27NRU_u24lambda_u2423.append(l.getText());
                    Unit unit4 = Unit.INSTANCE;
                } finally {
                    $this$tileLineText_bw27NRU_u24lambda_u2423.pop(index$iv4);
                }
            } catch (Throwable th) {
                $this$tileLineText_bw27NRU_u24lambda_u2423.pop(index$iv3);
                throw th;
            }
        } else if (Intrinsics.areEqual(k, UserAskTileLine.Kind.Topic.INSTANCE)) {
            SpanStyle style$iv5 = new SpanStyle(Color.copy-wmQWz5c$default(white, 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null);
            int index$iv5 = $this$tileLineText_bw27NRU_u24lambda_u2423.pushStyle(style$iv5);
            try {
                $this$tileLineText_bw27NRU_u24lambda_u2423.append(l.getText());
                Unit unit5 = Unit.INSTANCE;
            } finally {
                $this$tileLineText_bw27NRU_u24lambda_u2423.pop(index$iv5);
            }
        } else if (k instanceof UserAskTileLine.Kind.Option) {
            SpanStyle style$iv6 = new SpanStyle(((UserAskTileLine.Kind.Option) k).getSelected() ? tint : Color.copy-wmQWz5c$default(white, 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null);
            int index$iv6 = $this$tileLineText_bw27NRU_u24lambda_u2423.pushStyle(style$iv6);
            try {
                $this$tileLineText_bw27NRU_u24lambda_u2423.append(((UserAskTileLine.Kind.Option) k).getMarker() + " ");
                Unit unit6 = Unit.INSTANCE;
                $this$tileLineText_bw27NRU_u24lambda_u2423.pop(index$iv6);
                SpanStyle style$iv7 = new SpanStyle(((UserAskTileLine.Kind.Option) k).getSelected() ? tint : Color.copy-wmQWz5c$default(white, 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, ((UserAskTileLine.Kind.Option) k).getSelected() ? FontWeight.Companion.getSemiBold() : FontWeight.Companion.getNormal(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65530, (DefaultConstructorMarker) null);
                int index$iv7 = $this$tileLineText_bw27NRU_u24lambda_u2423.pushStyle(style$iv7);
                try {
                    $this$tileLineText_bw27NRU_u24lambda_u2423.append(l.getText());
                    Unit unit7 = Unit.INSTANCE;
                } finally {
                    $this$tileLineText_bw27NRU_u24lambda_u2423.pop(index$iv7);
                }
            } catch (Throwable th2) {
                $this$tileLineText_bw27NRU_u24lambda_u2423.pop(index$iv6);
                throw th2;
            }
        } else {
            if (!(k instanceof UserAskTileLine.Kind.Answer)) {
                throw new NoWhenBranchMatchedException();
            }
            SpanStyle style$iv8 = new SpanStyle(Color.copy-wmQWz5c$default(white, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null);
            int index$iv8 = $this$tileLineText_bw27NRU_u24lambda_u2423.pushStyle(style$iv8);
            try {
                $this$tileLineText_bw27NRU_u24lambda_u2423.append("→ ");
                Unit unit8 = Unit.INSTANCE;
                $this$tileLineText_bw27NRU_u24lambda_u2423.pop(index$iv8);
                SpanStyle style$iv9 = new SpanStyle(((UserAskTileLine.Kind.Answer) k).getMuted() ? Color.copy-wmQWz5c$default(white, 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : tint, 0L, FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65530, (DefaultConstructorMarker) null);
                int index$iv9 = $this$tileLineText_bw27NRU_u24lambda_u2423.pushStyle(style$iv9);
                try {
                    String text = l.getText();
                    if (text.length() == 0) {
                        try {
                            String str = map.get(((UserAskTileLine.Kind.Answer) k).getStatus());
                            if (str == null) {
                                str = "";
                            }
                            text = str;
                        } catch (Throwable th3) {
                            th = th3;
                            $this$tileLineText_bw27NRU_u24lambda_u2423.pop(index$iv9);
                            throw th;
                        }
                    }
                    $this$tileLineText_bw27NRU_u24lambda_u2423.append(text);
                    Unit unit9 = Unit.INSTANCE;
                    $this$tileLineText_bw27NRU_u24lambda_u2423.pop(index$iv9);
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                $this$tileLineText_bw27NRU_u24lambda_u2423.pop(index$iv8);
                throw th5;
            }
        }
        return $this$tileLineText_bw27NRU_u24lambda_u2423.toAnnotatedString();
    }
}
