package com.omegabot.ui;

import android.content.Context;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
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
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.LongState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.omegabot.core.OmegaEngine;
import com.openminis.app.MinisApp;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.repository.MCPRepository;
import com.openminis.app.data.repository.MemoryRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.data.repository.SkillRepository;
import com.openminis.app.tools.AgentToolSwitch;
import com.openminis.app.ui.chat.ChatScreenKt;
import com.openminis.app.ui.navigation.FilePreviewHolder;
import com.openminis.app.ui.navigation.Routes;
import com.openminis.app.ui.sandbox.FileItem;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: OmegaChatHome.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0002\u001aQ\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a9\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0003¢\u0006\u0002\u0010\u0012\u001aM\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0007¢\u0006\u0002\u0010\u0018\u001a!\u0010\u001c\u001a\u00020\u00032\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\fH\u0007¢\u0006\u0002\u0010\u001e\u001a+\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0007¢\u0006\u0002\u0010$\u001a3\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00012\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020!2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0003¢\u0006\u0002\u0010+\u001a\u001b\u0010,\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0007¢\u0006\u0002\u0010-\"\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006.²\u0006\n\u0010/\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\n\u00100\u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u00101\u001a\u000202X\u008a\u0084\u0002²\u0006\f\u00103\u001a\u0004\u0018\u00010\u0001X\u008a\u0084\u0002²\u0006\n\u00104\u001a\u00020!X\u008a\u008e\u0002²\u0006\n\u00101\u001a\u000202X\u008a\u0084\u0002²\u0006\n\u00105\u001a\u000206X\u008a\u008e\u0002"}, d2 = {"greeting", "", "OmegaChatHomeTab", "", "nav", "Landroidx/navigation/NavController;", "bottomInset", "Landroidx/compose/ui/unit/Dp;", "onOpenDrawer", "Lkotlin/Function0;", "onOpenEngine", "onTab", "Lkotlin/Function1;", "", "OmegaChatHomeTab-EUb7tLY", "(Landroidx/navigation/NavController;FLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "OmegaChatContent", "sid", "(Landroidx/navigation/NavController;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "OmegaChatTopBar", "info", "Lcom/omegabot/ui/OmegaChatModelInfo;", "onNewChat", "onConfigure", "(Lcom/omegabot/ui/OmegaChatModelInfo;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "suggestions", "", "Lcom/omegabot/ui/Suggestion;", "OmegaChatEmptyState", "fill", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "OmegaComposerChips", "thinkingOn", "", "thinkingSupported", "onThinking", "(ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ComposerChip", "label", "glyph", "Lcom/omegabot/ui/OmegaGlyphDef;", "on", "onClick", "(Ljava/lang/String;Lcom/omegabot/ui/OmegaGlyphDef;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "OmegaActivityPill", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "sid0", "inChat", "engine", "Lcom/omegabot/core/OmegaEngine$Snapshot;", "pending", "web", "now", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaChatHomeKt {
    private static final List<Suggestion> suggestions = CollectionsKt.listOf(new Suggestion[]{new Suggestion(OmegaIcons.INSTANCE.getPen(), "帮我写一段", "周报 / 邮件 / 文案", "帮我写一段"), new Suggestion(OmegaIcons.INSTANCE.getGlobe(), "搜一搜最新", "新闻、价格、攻略", "帮我搜一搜最新的"), new Suggestion(OmegaIcons.INSTANCE.getTerminal(), "在沙箱里跑代码", "Python / Shell", "在沙箱里用 Python 帮我"), new Suggestion(OmegaIcons.INSTANCE.getDevices(), "操控我的设备", "打开应用、读屏、点按", "帮我打开设置，看看手机还剩多少存储空间")});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposerChip$lambda$81(String str, OmegaGlyphDef omegaGlyphDef, boolean z, Function0 function0, int i, Composer composer, int i2) {
        ComposerChip(str, omegaGlyphDef, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaActivityPill$lambda$88(Function0 function0, int i, Composer composer, int i2) {
        OmegaActivityPill(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaActivityPill$lambda$93(Function0 function0, int i, Composer composer, int i2) {
        OmegaActivityPill(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatContent$lambda$23(NavController navController, String str, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        OmegaChatContent(navController, str, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatContent$lambda$51(NavController navController, String str, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        OmegaChatContent(navController, str, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatEmptyState$lambda$70(Function1 function1, int i, Composer composer, int i2) {
        OmegaChatEmptyState(function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatHomeTab_EUb7tLY$lambda$11(NavController navController, float f, Function0 function0, Function0 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        m80OmegaChatHomeTabEUb7tLY(navController, f, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatTopBar$lambda$58(OmegaChatModelInfo omegaChatModelInfo, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, Composer composer, int i2) {
        OmegaChatTopBar(omegaChatModelInfo, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaComposerChips$lambda$79(boolean z, boolean z2, Function0 function0, int i, Composer composer, int i2) {
        OmegaComposerChips(z, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final String greeting() {
        int i = Calendar.getInstance().get(11);
        if (5 <= i && i < 11) {
            return "早上好";
        }
        if (11 <= i && i < 13) {
            return "中午好";
        }
        return 13 <= i && i < 18 ? "下午好" : "晚上好";
    }

    /* JADX INFO: renamed from: OmegaChatHomeTab-EUb7tLY, reason: not valid java name */
    public static final void m80OmegaChatHomeTabEUb7tLY(final NavController nav, final float bottomInset, final Function0<Unit> function0, final Function0<Unit> function1, Function1<? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
        Function1<? super Integer, Unit> function3;
        Function1<? super Integer, Unit> function4;
        Intrinsics.checkNotNullParameter(nav, "nav");
        Intrinsics.checkNotNullParameter(function0, "onOpenDrawer");
        Intrinsics.checkNotNullParameter(function1, "onOpenEngine");
        Composer $composer2 = $composer.startRestartGroup(-658479726);
        ComposerKt.sourceInformation($composer2, "C(OmegaChatHomeTab)P(1,0:c#ui.unit.Dp)114@5406L2,115@5439L7,119@5631L16,120@5687L16,123@5916L58,125@6072L7,128@6183L1104,140@7328L232,126@6111L1449:OmegaChatHome.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(nav) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(bottomInset) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty |= 24576;
            function3 = function2;
        } else if (($changed & 24576) == 0) {
            function3 = function2;
            $dirty |= $composer2.changedInstance(function3) ? 16384 : 8192;
        } else {
            function3 = function2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) != 9362 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                $composer2.startReplaceGroup(1422039230);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return OmegaChatHomeKt.OmegaChatHomeTab_EUb7tLY$lambda$1$lambda$0(((Integer) obj).intValue());
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                function4 = (Function1) it$iv;
            } else {
                function4 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-658479726, $dirty2, -1, "com.omegabot.ui.OmegaChatHomeTab (OmegaChatHome.kt:114)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context ctx = (Context) objConsume;
            MinisApp applicationContext = ctx.getApplicationContext();
            MinisApp app = applicationContext instanceof MinisApp ? applicationContext : null;
            ChatRepository chatRepositoryOrNull = app != null ? app.getChatRepositoryOrNull() : null;
            ProviderRepository providerRepositoryOrNull = app != null ? app.getProviderRepositoryOrNull() : null;
            State sid0$delegate = SnapshotStateKt.collectAsState(OmegaHomeChat.INSTANCE.getSessionId(), (CoroutineContext) null, $composer2, 0, 1);
            State inChat$delegate = SnapshotStateKt.collectAsState(OmegaHomeChat.INSTANCE.getInChat(), (CoroutineContext) null, $composer2, 0, 1);
            $composer2.startReplaceGroup(1422055606);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(OmegaChatHomeTab_EUb7tLY$lambda$2(sid0$delegate), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState lastSid = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            if (OmegaChatHomeTab_EUb7tLY$lambda$3(inChat$delegate) && !Intrinsics.areEqual(lastSid.getValue(), OmegaChatHomeTab_EUb7tLY$lambda$2(sid0$delegate))) {
                lastSid.setValue(OmegaChatHomeTab_EUb7tLY$lambda$2(sid0$delegate));
            }
            CompositionLocal this_$iv2 = OmegaSkinsKt.getLocalReduceMotion();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final boolean reduce = ((Boolean) objConsume2).booleanValue();
            Boolean boolValueOf = Boolean.valueOf(OmegaChatHomeTab_EUb7tLY$lambda$3(inChat$delegate));
            $composer2.startReplaceGroup(1422065196);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(reduce);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj) {
                        return OmegaChatHomeKt.OmegaChatHomeTab_EUb7tLY$lambda$10$lambda$9(reduce, (AnimatedContentTransitionScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            final Function1<? super Integer, Unit> function5 = function4;
            AnimatedContentKt.AnimatedContent(boolValueOf, (Modifier) null, (Function1) it$iv3, (Alignment) null, "omegaHomeChat", (Function1) null, ComposableLambdaKt.rememberComposableLambda(-1764022865, true, new Function4<AnimatedContentScope, Boolean, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaChatHomeKt$OmegaChatHomeTab$3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                    invoke((AnimatedContentScope) p1, ((Boolean) p2).booleanValue(), (Composer) p3, ((Number) p4).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(AnimatedContentScope $this$AnimatedContent, boolean chat, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$AnimatedContent, "$this$AnimatedContent");
                    ComposerKt.sourceInformation($composer3, "C:OmegaChatHome.kt#ekthvz");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1764022865, $changed2, -1, "com.omegabot.ui.OmegaChatHomeTab.<anonymous> (OmegaChatHome.kt:141)");
                    }
                    if (chat) {
                        $composer3.startReplaceGroup(1062815099);
                        ComposerKt.sourceInformation($composer3, "142@7490L64");
                        OmegaChatHomeKt.OmegaChatContent(nav, (String) lastSid.getValue(), function0, function1, $composer3, 0);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(1062810898);
                        ComposerKt.sourceInformation($composer3, "141@7357L119");
                        OmegaOpenBotKt.m232OmegaAgentHomeDzVHIIc(nav, bottomInset, function0, function1, function5, $composer3, 0);
                        $composer3.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, 1597440, 42);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            function4 = function3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1<? super Integer, Unit> function6 = function4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaChatHomeKt.OmegaChatHomeTab_EUb7tLY$lambda$11(nav, bottomInset, function0, function1, function6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatHomeTab_EUb7tLY$lambda$1$lambda$0(int it) {
        return Unit.INSTANCE;
    }

    private static final String OmegaChatHomeTab_EUb7tLY$lambda$2(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    private static final boolean OmegaChatHomeTab_EUb7tLY$lambda$3(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentTransform OmegaChatHomeTab_EUb7tLY$lambda$10$lambda$9(boolean $reduce, AnimatedContentTransitionScope $this$AnimatedContent) {
        Intrinsics.checkNotNullParameter($this$AnimatedContent, "$this$AnimatedContent");
        if ($reduce) {
            return AnimatedContentKt.togetherWith(EnterTransition.Companion.getNone(), ExitTransition.Companion.getNone());
        }
        if (((Boolean) $this$AnimatedContent.getTargetState()).booleanValue()) {
            return AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInHorizontally(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), new Function1() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return Integer.valueOf(OmegaChatHomeKt.OmegaChatHomeTab_EUb7tLY$lambda$10$lambda$9$lambda$5(((Integer) obj).intValue()));
                }
            }).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(220, 60, (Easing) null, 4, (Object) null), 0.0f, 2, (Object) null)), EnterExitTransitionKt.slideOutHorizontally(AnimationSpecKt.tween$default(240, 0, (Easing) null, 6, (Object) null), new Function1() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj) {
                    return Integer.valueOf(OmegaChatHomeKt.OmegaChatHomeTab_EUb7tLY$lambda$10$lambda$9$lambda$6(((Integer) obj).intValue()));
                }
            }).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(140, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null)));
        }
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInHorizontally(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), new Function1() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda22
            public final Object invoke(Object obj) {
                return Integer.valueOf(OmegaChatHomeKt.OmegaChatHomeTab_EUb7tLY$lambda$10$lambda$9$lambda$7(((Integer) obj).intValue()));
            }
        }).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(220, 60, (Easing) null, 4, (Object) null), 0.0f, 2, (Object) null)), EnterExitTransitionKt.slideOutHorizontally(AnimationSpecKt.tween$default(240, 0, (Easing) null, 6, (Object) null), new Function1() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda26
            public final Object invoke(Object obj) {
                return Integer.valueOf(OmegaChatHomeKt.OmegaChatHomeTab_EUb7tLY$lambda$10$lambda$9$lambda$8(((Integer) obj).intValue()));
            }
        }).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(140, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OmegaChatHomeTab_EUb7tLY$lambda$10$lambda$9$lambda$5(int it) {
        return it / 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OmegaChatHomeTab_EUb7tLY$lambda$10$lambda$9$lambda$6(int it) {
        return (-it) / 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OmegaChatHomeTab_EUb7tLY$lambda$10$lambda$9$lambda$7(int it) {
        return (-it) / 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OmegaChatHomeTab_EUb7tLY$lambda$10$lambda$9$lambda$8(int it) {
        return it / 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaChatContent(final NavController nav, final String sid, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Object obj;
        Object obj2;
        Object obj3;
        Composer $composer2 = $composer.startRestartGroup(-477905699);
        ComposerKt.sourceInformation($composer2, "C(OmegaChatContent)P(!1,3)148@7696L41,149@7765L7,154@8040L496:OmegaChatHome.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(nav) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(sid) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-477905699, $dirty, -1, "com.omegabot.ui.OmegaChatContent (OmegaChatHome.kt:147)");
            }
            $composer2.startReplaceGroup(-1092471640);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            boolean invalid$iv = ($dirty & 112) == 32;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                OmegaEnterMemo.INSTANCE.arm();
                $composer2.updateRememberedValue(0);
                it$iv = 0;
            }
            ((Number) it$iv).intValue();
            $composer2.endReplaceGroup();
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context ctx = (Context) objConsume;
            MinisApp applicationContext = ctx.getApplicationContext();
            MinisApp app = applicationContext instanceof MinisApp ? applicationContext : null;
            ChatRepository chatRepo = app != null ? app.getChatRepositoryOrNull() : null;
            ProviderRepository provRepo = app != null ? app.getProviderRepositoryOrNull() : null;
            $composer2.startReplaceGroup(-1092460177);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv = new OmegaChatHooks(ComposableLambdaKt.composableLambdaInstance(-987426020, true, new OmegaChatHomeKt$OmegaChatContent$hooks$1$1(function1, nav)), ComposableSingletons$OmegaChatHomeKt.INSTANCE.m0getLambda1$app_githubDebug(), ComposableLambdaKt.composableLambdaInstance(-1265758756, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaChatHomeKt$OmegaChatContent$hooks$1$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C158@8390L31:OmegaChatHome.kt#ekthvz");
                        if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                            $composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1265758756, $changed2, -1, "com.omegabot.ui.OmegaChatContent.<anonymous>.<anonymous> (OmegaChatHome.kt:158)");
                        }
                        OmegaChatHomeKt.OmegaActivityPill(function1, $composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), Dp.constructor-impl(0), new Function1() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda7
                    public final Object invoke(Object obj4) {
                        return OmegaChatHomeKt.OmegaChatContent$lambda$14$lambda$13((String) obj4);
                    }
                }, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            OmegaChatHooks hooks = (OmegaChatHooks) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1092444207);
            ComposerKt.sourceInformation($composer2, "164@8593L361");
            if (chatRepo == null || provRepo == null) {
                Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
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
                    $composer2.createNode(factory$iv$iv$iv2);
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
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i2 = ((6 >> 6) & 112) | 6;
                ColumnScope $this$OmegaChatContent_u24lambda_u2422 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 41137939, "C165@8708L2,165@8741L2,165@8745L2,165@8638L110,166@8761L183:OmegaChatHome.kt#ekthvz");
                $composer2.startReplaceGroup(1940991616);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
                Object it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda16
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv3 = value$iv2;
                }
                $composer2.endReplaceGroup();
                OmegaChatModelInfo omegaChatModelInfo = new OmegaChatModelInfo("…", false, (Function0) it$iv3);
                $composer2.startReplaceGroup(1940992672);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
                Object it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda17
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv4 = value$iv3;
                }
                Function0 function2 = (Function0) it$iv4;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1940992800);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
                Object it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda18
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    it$iv5 = value$iv4;
                }
                $composer2.endReplaceGroup();
                OmegaChatTopBar(omegaChatModelInfo, function0, function1, function2, (Function0) it$iv5, $composer2, (($dirty >> 3) & 112) | 27648 | (($dirty >> 3) & 896));
                Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$OmegaChatContent_u24lambda_u2422, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1454419300, "C167@8917L7,167@8856L74:OmegaChatHome.kt#ekthvz");
                TextStyle body = OmegaType.INSTANCE.getBody();
                CompositionLocal this_$iv2 = OmegaSkinsKt.getLocalOmegaSkin();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = $composer2.consume(this_$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                TextKt.Text--4IGK_g("正在启动…", (Modifier) null, ((OmegaSkin) objConsume2).m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, body, $composer2, 6, 0, 65530);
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
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda19
                        public final Object invoke(Object obj4, Object obj5) {
                            return OmegaChatHomeKt.OmegaChatContent$lambda$23(nav, sid, function0, function1, $changed, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            $composer2.startMovableGroup(-1092428886, sid);
            ComposerKt.sourceInformation($composer2, "180@9404L28,182@9499L27,183@9557L73,184@9672L99,185@9809L56,186@9897L40,187@9971L74,188@10080L88,189@10204L277,194@10516L37,195@10589L49,173@9025L1656");
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(app.getMemoryRepository());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            MemoryRepository memoryRepository = (MemoryRepository) obj;
            try {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.constructor-impl(app.getSkillRepository());
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            SkillRepository skillRepository = (SkillRepository) obj2;
            try {
                Result.Companion companion5 = Result.Companion;
                obj3 = Result.constructor-impl(app.getMcpRepository());
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            if (Result.isFailure-impl(obj3)) {
                obj3 = null;
            }
            MCPRepository mCPRepository = (MCPRepository) obj3;
            $composer2.startReplaceGroup(-1092416997);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda20
                    public final Object invoke() {
                        return OmegaChatHomeKt.OmegaChatContent$lambda$28$lambda$27();
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv6 = value$iv5;
            }
            Function0 function3 = (Function0) it$iv6;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1092413958);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv6 = new Function0() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda21
                    public final Object invoke() {
                        return OmegaChatHomeKt.OmegaChatContent$lambda$30$lambda$29();
                    }
                };
                $composer2.updateRememberedValue(value$iv6);
                it$iv7 = value$iv6;
            }
            Function0 function4 = (Function0) it$iv7;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1092412056);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(nav);
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv7 = new Function0() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda23
                    public final Object invoke() {
                        return OmegaChatHomeKt.OmegaChatContent$lambda$32$lambda$31(nav);
                    }
                };
                $composer2.updateRememberedValue(value$iv7);
                it$iv8 = value$iv7;
            }
            Function0 function5 = (Function0) it$iv8;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1092408350);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changedInstance(nav);
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv8 = new Function1() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda24
                    public final Object invoke(Object obj4) {
                        return OmegaChatHomeKt.OmegaChatContent$lambda$34$lambda$33(nav, (String) obj4);
                    }
                };
                $composer2.updateRememberedValue(value$iv8);
                it$iv9 = value$iv8;
            }
            Function1 function6 = (Function1) it$iv9;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1092404009);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changedInstance(nav);
            Object it$iv10 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv9 = new Function1() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda25
                    public final Object invoke(Object obj4) {
                        return OmegaChatHomeKt.OmegaChatContent$lambda$36$lambda$35(nav, (String) obj4);
                    }
                };
                $composer2.updateRememberedValue(value$iv9);
                it$iv10 = value$iv9;
            }
            Function1 function7 = (Function1) it$iv10;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1092401209);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            Object it$iv11 = $composer2.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv10 = new Function1() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda8
                    public final Object invoke(Object obj4) {
                        return OmegaChatHomeKt.OmegaChatContent$lambda$38$lambda$37((String) obj4);
                    }
                };
                $composer2.updateRememberedValue(value$iv10);
                it$iv11 = value$iv10;
            }
            Function1 function8 = (Function1) it$iv11;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1092398807);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            boolean invalid$iv5 = $composer2.changedInstance(nav);
            Object it$iv12 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv11 = new Function0() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda9
                    public final Object invoke() {
                        return OmegaChatHomeKt.OmegaChatContent$lambda$41$lambda$40(nav);
                    }
                };
                $composer2.updateRememberedValue(value$iv11);
                it$iv12 = value$iv11;
            }
            Function0 function9 = (Function0) it$iv12;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1092395305);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            boolean invalid$iv6 = $composer2.changedInstance(nav);
            Object it$iv13 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv12 = new Function1() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda10
                    public final Object invoke(Object obj4) {
                        return OmegaChatHomeKt.OmegaChatContent$lambda$44$lambda$43(nav, (String) obj4);
                    }
                };
                $composer2.updateRememberedValue(value$iv12);
                it$iv13 = value$iv12;
            }
            Function1 function10 = (Function1) it$iv13;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1092391148);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            boolean invalid$iv7 = $composer2.changedInstance(nav) | (($dirty & 112) == 32);
            Object it$iv14 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv14 == Composer.Companion.getEmpty()) {
                Object value$iv13 = new Function1() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda12
                    public final Object invoke(Object obj4) {
                        return OmegaChatHomeKt.OmegaChatContent$lambda$46$lambda$45(sid, nav, (FileItem) obj4);
                    }
                };
                $composer2.updateRememberedValue(value$iv13);
                it$iv14 = value$iv13;
            }
            Function1 function11 = (Function1) it$iv14;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1092381404);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            boolean invalid$iv8 = $composer2.changedInstance(nav);
            Object it$iv15 = $composer2.rememberedValue();
            if (invalid$iv8 || it$iv15 == Composer.Companion.getEmpty()) {
                Object value$iv14 = new Function0() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda13
                    public final Object invoke() {
                        return OmegaChatHomeKt.OmegaChatContent$lambda$48$lambda$47(nav);
                    }
                };
                $composer2.updateRememberedValue(value$iv14);
                it$iv15 = value$iv14;
            }
            Function0 function12 = (Function0) it$iv15;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1092379056);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            boolean invalid$iv9 = $composer2.changedInstance(nav);
            Object it$iv16 = $composer2.rememberedValue();
            if (invalid$iv9 || it$iv16 == Composer.Companion.getEmpty()) {
                Object value$iv15 = new Function1() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda14
                    public final Object invoke(Object obj4) {
                        return OmegaChatHomeKt.OmegaChatContent$lambda$50$lambda$49(nav, (String) obj4);
                    }
                };
                $composer2.updateRememberedValue(value$iv15);
                it$iv16 = value$iv15;
            }
            $composer2.endReplaceGroup();
            ChatScreenKt.ChatScreen(sid, chatRepo, provRepo, memoryRepository, skillRepository, mCPRepository, function3, false, function0, (Function0) null, false, function4, function5, function6, function7, function8, function9, function10, function11, function12, (Function1) it$iv16, hooks, $composer2, (($dirty >> 3) & 14) | 1572864 | (($dirty << 18) & 234881024), 196656, 48, 1664);
            $composer2.endMovableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda15
                public final Object invoke(Object obj4, Object obj5) {
                    return OmegaChatHomeKt.OmegaChatContent$lambda$51(nav, sid, function0, function1, $changed, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatContent$lambda$14$lambda$13(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        OmegaHomeChat.INSTANCE.onCurrent(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatContent$lambda$28$lambda$27() {
        OmegaHomeChat.INSTANCE.showHome();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatContent$lambda$30$lambda$29() {
        OmegaHomeChat.newChat$default(OmegaHomeChat.INSTANCE, null, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatContent$lambda$32$lambda$31(NavController $nav) {
        NavController.navigate$default($nav, Routes.terminal$default(Routes.INSTANCE, (String) null, (String) OmegaHomeChat.INSTANCE.getRealId().getValue(), 1, (Object) null), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatContent$lambda$34$lambda$33(NavController $nav, String cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        NavController.navigate$default($nav, Routes.INSTANCE.terminal(cmd, (String) OmegaHomeChat.INSTANCE.getRealId().getValue()), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatContent$lambda$36$lambda$35(NavController $nav, String child) {
        Intrinsics.checkNotNullParameter(child, "child");
        NavController.navigate$default($nav, Routes.INSTANCE.agentTranscript(child), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatContent$lambda$38$lambda$37(String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        OmegaHomeChat.INSTANCE.open(target);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatContent$lambda$41$lambda$40(NavController $nav) {
        String it = (String) OmegaHomeChat.INSTANCE.getRealId().getValue();
        if (it != null) {
            NavController.navigate$default($nav, Routes.chatFiles$default(Routes.INSTANCE, it, (String) null, 2, (Object) null), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatContent$lambda$44$lambda$43(NavController $nav, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String it = (String) OmegaHomeChat.INSTANCE.getRealId().getValue();
        if (it != null) {
            NavController.navigate$default($nav, Routes.INSTANCE.chatFiles(it, path), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatContent$lambda$46$lambda$45(String $sid, NavController $nav, FileItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        FilePreviewHolder.INSTANCE.setCurrentItem(item);
        FilePreviewHolder filePreviewHolder = FilePreviewHolder.INSTANCE;
        String str = (String) OmegaHomeChat.INSTANCE.getRealId().getValue();
        if (str == null) {
            str = $sid;
        }
        filePreviewHolder.setCurrentSessionId(str);
        NavController.navigate$default($nav, "file_preview", (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatContent$lambda$48$lambda$47(NavController $nav) {
        NavController.navigate$default($nav, "model_groups", (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatContent$lambda$50$lambda$49(NavController $nav, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        NavController.navigate$default($nav, Routes.INSTANCE.providerDetail(id), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0706  */
    /* JADX WARN: Code duplicated, block: B:109:0x0709  */
    /* JADX WARN: Code duplicated, block: B:112:0x087c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0888  */
    /* JADX WARN: Code duplicated, block: B:116:0x088e  */
    /* JADX WARN: Code duplicated, block: B:129:0x099b  */
    /* JADX WARN: Code duplicated, block: B:132:0x09dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x03de  */
    /* JADX WARN: Code duplicated, block: B:81:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:82:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:93:0x057f  */
    /* JADX WARN: Code duplicated, block: B:96:0x058b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0591  */
    public static final void OmegaChatTopBar(final OmegaChatModelInfo info, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        String label;
        Composer $composer2;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv6;
        Function0 factory$iv$iv$iv7;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(function0, "onOpenDrawer");
        Intrinsics.checkNotNullParameter(function1, "onOpenEngine");
        Intrinsics.checkNotNullParameter(function2, "onNewChat");
        Intrinsics.checkNotNullParameter(function3, "onConfigure");
        Composer $composer3 = $composer.startRestartGroup(-67934976);
        ComposerKt.sourceInformation($composer3, "C(OmegaChatTopBar)P(!1,3,4,2)204@10948L7,205@10992L16,206@11013L1850:OmegaChatHome.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(info) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-67934976, $dirty2, -1, "com.omegabot.ui.OmegaChatTopBar (OmegaChatHome.kt:203)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            State engine$delegate = SnapshotStateKt.collectAsState(OmegaEngine.INSTANCE.getState(), (CoroutineContext) null, $composer3, 0, 1);
            Modifier modifier$iv = WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv8);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -19012010, "C207@11075L1603:OmegaChatHome.kt#ekthvz");
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56)), Dp.constructor-impl(6), 0.0f, 2, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv9;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv9;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                localMap$iv$iv = localMap$iv$iv3;
            } else {
                localMap$iv$iv = localMap$iv$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((390 >> 6) & 112) | 6;
                RowScope $this$OmegaChatTopBar_u24lambda_u2457_u24lambda_u2456 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 76588888, "C208@11207L239,211@11459L928,224@12400L46,225@12459L209:OmegaChatHome.kt#ekthvz");
                Modifier modifier$iv3 = TestTagKt.testTag(OmegaMotionKt.pressable$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(44)), RoundedCornerShapeKt.getCircleShape()), false, false, function0, 3, null), "omega_open_drawer");
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv3 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer3.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 533516463, "C209@11369L63:OmegaChatHome.kt#ekthvz");
                OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getMenu(), "会话列表", null, Dp.constructor-impl(24), s.m389getInk0d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4(OmegaMotionKt.pressable$default(ClipKt.clip(RowScope.weight$default($this$OmegaChatTopBar_u24lambda_u2457_u24lambda_u2456, Modifier.Companion, 1.0f, false, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12))), false, false, info.getOpenPicker(), 3, null), Dp.constructor-impl(8), Dp.constructor-impl(6));
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv4 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv4);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i8 = ((432 >> 6) & 112) | 6;
                RowScope $this$OmegaChatTopBar_u24lambda_u2457_u24lambda_u2456_u24lambda_u2454 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 533915619, "C215@11754L88,216@11859L73,217@11949L294,221@12260L28,222@12305L68:OmegaChatHome.kt#ekthvz");
                TextKt.Text--4IGK_g("Omega", (Modifier) null, s.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getRow(), 0L, TextUnitKt.getSp(18), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer3, 6, 3072, 57338);
                TextKt.Text--4IGK_g(" · ", (Modifier) null, s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getRow(), 0L, TextUnitKt.getSp(18), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer3, 6, 0, 65530);
                if (info.getNoModel()) {
                    label = "未配置模型";
                } else {
                    label = info.getLabel();
                }
                TextKt.Text--4IGK_g(label, $this$OmegaChatTopBar_u24lambda_u2457_u24lambda_u2456_u24lambda_u2454.weight(Modifier.Companion, 1.0f, false), s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getRow(), 0L, TextUnitKt.getSp(17), FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (Object) null), $composer3, 0, 3120, 55288);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
                OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getChevDown(), "选择模型", null, Dp.constructor-impl(18), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2 = $composer3;
                OmegaEngineUiKt.m153OmegaEngineOrbjt2gSs(OmegaChatTopBar$lambda$52(engine$delegate), function1, null, 0.0f, $composer3, ($dirty2 >> 3) & 112, 12);
                Modifier modifier$iv5 = OmegaMotionKt.pressable$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(44)), RoundedCornerShapeKt.getCircleShape()), false, false, function2, 3, null);
                Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv5 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.createNode(factory$iv$iv$iv7);
                } else {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv5);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                int i10 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 534726765, "C226@12589L65:OmegaChatHome.kt#ekthvz");
                OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getNewChat(), "新对话", null, Dp.constructor-impl(24), s.m389getInk0d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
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
                $composer3.startReplaceGroup(-277657983);
                ComposerKt.sourceInformation($composer3, "230@12738L109");
                if (info.getNoModel() || !OmegaChatTopBar$lambda$52(engine$delegate).getModelOk()) {
                    OmegaEngineUiKt.OmegaModelBanner(function3, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(6)), $composer3, (($dirty2 >> 12) & 14) | 48, 0);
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
            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i11 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i12 = ((390 >> 6) & 112) | 6;
            RowScope $this$OmegaChatTopBar_u24lambda_u2457_u24lambda_u2457 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 76588888, "C208@11207L239,211@11459L928,224@12400L46,225@12459L209:OmegaChatHome.kt#ekthvz");
            Modifier modifier$iv6 = TestTagKt.testTag(OmegaMotionKt.pressable$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(44)), RoundedCornerShapeKt.getCircleShape()), false, false, function0, 3, null), "omega_open_drawer");
            Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
            int $changed$iv$iv6 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer3.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv6);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
            int i14 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 533516463, "C209@11369L63:OmegaChatHome.kt#ekthvz");
            OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getMenu(), "会话列表", null, Dp.constructor-impl(24), s.m389getInk0d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifier$iv7 = PaddingKt.padding-VpY3zN4(OmegaMotionKt.pressable$default(ClipKt.clip(RowScope.weight$default($this$OmegaChatTopBar_u24lambda_u2457_u24lambda_u2457, Modifier.Companion, 1.0f, false, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12))), false, false, info.getOpenPicker(), 3, null), Dp.constructor-impl(8), Dp.constructor-impl(6));
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv7 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer3.createNode(factory$iv$iv$iv5);
            } else {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            int i15 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i16 = ((432 >> 6) & 112) | 6;
            RowScope $this$OmegaChatTopBar_u24lambda_u2457_u24lambda_u2456_u24lambda_u2455 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 533915619, "C215@11754L88,216@11859L73,217@11949L294,221@12260L28,222@12305L68:OmegaChatHome.kt#ekthvz");
            TextKt.Text--4IGK_g("Omega", (Modifier) null, s.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getRow(), 0L, TextUnitKt.getSp(18), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer3, 6, 3072, 57338);
            TextKt.Text--4IGK_g(" · ", (Modifier) null, s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getRow(), 0L, TextUnitKt.getSp(18), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer3, 6, 0, 65530);
            if (info.getNoModel()) {
                label = "未配置模型";
            } else {
                label = info.getLabel();
            }
            TextKt.Text--4IGK_g(label, $this$OmegaChatTopBar_u24lambda_u2457_u24lambda_u2456_u24lambda_u2455.weight(Modifier.Companion, 1.0f, false), s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getRow(), 0L, TextUnitKt.getSp(17), FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (Object) null), $composer3, 0, 3120, 55288);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
            OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getChevDown(), "选择模型", null, Dp.constructor-impl(18), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2 = $composer3;
            OmegaEngineUiKt.m153OmegaEngineOrbjt2gSs(OmegaChatTopBar$lambda$52(engine$delegate), function1, null, 0.0f, $composer3, ($dirty2 >> 3) & 112, 12);
            Modifier modifier$iv8 = OmegaMotionKt.pressable$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(44)), RoundedCornerShapeKt.getCircleShape()), false, false, function2, 3, null);
            Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
            int $changed$iv$iv8 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
            factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv7 = factory$iv$iv$iv6;
                $composer3.createNode(factory$iv$iv$iv7);
            } else {
                factory$iv$iv$iv7 = factory$iv$iv$iv6;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv8);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
            int i17 = ($changed$iv$iv$iv8 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
            int i18 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 534726765, "C226@12589L65:OmegaChatHome.kt#ekthvz");
            OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getNewChat(), "新对话", null, Dp.constructor-impl(24), s.m389getInk0d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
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
            $composer3.startReplaceGroup(-277657983);
            ComposerKt.sourceInformation($composer3, "230@12738L109");
            if (info.getNoModel()) {
                OmegaEngineUiKt.OmegaModelBanner(function3, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(6)), $composer3, (($dirty2 >> 12) & 14) | 48, 0);
            } else {
                OmegaEngineUiKt.OmegaModelBanner(function3, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(6)), $composer3, (($dirty2 >> 12) & 14) | 48, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaChatHomeKt.OmegaChatTopBar$lambda$58(info, function0, function1, function2, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final OmegaEngine.Snapshot OmegaChatTopBar$lambda$52(State<OmegaEngine.Snapshot> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaEngine.Snapshot) thisObj$iv;
    }

    public static final void OmegaChatEmptyState(final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        final Function1<? super String, Unit> function2 = function1;
        Intrinsics.checkNotNullParameter(function2, "fill");
        Composer $composer2 = $composer.startRestartGroup(-2081651091);
        ComposerKt.sourceInformation($composer2, "C(OmegaChatEmptyState)247@13490L7,248@13539L16,249@13584L45,249@13560L69,250@13634L2006:OmegaChatHome.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2081651091, $dirty, -1, "com.omegabot.ui.OmegaChatEmptyState (OmegaChatHome.kt:246)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            State pending$delegate = SnapshotStateKt.collectAsState(OmegaHomeChat.INSTANCE.getPrefill(), (CoroutineContext) null, $composer2, 0, 1);
            String strOmegaChatEmptyState$lambda$59 = OmegaChatEmptyState$lambda$59(pending$delegate);
            $composer2.startReplaceGroup(-42085781);
            String str = "CC(remember):OmegaChatHome.kt#9igjgp";
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new OmegaChatHomeKt$OmegaChatEmptyState$1$1(function2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(strOmegaChatEmptyState$lambda$59, (Function2) it$iv, $composer2, 0);
            Modifier modifier$iv = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), "omega_home_empty");
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (54 << 3) & 112;
            String str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            String str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv6;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv6;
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
            int i2 = ((54 >> 6) & 112) | 6;
            Composer $composer3 = $composer2;
            ComposerKt.sourceInformationMarkerStart($composer3, 2105374461, "C252@13818L21,251@13737L1897:OmegaChatHome.kt#ekthvz");
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(520), 1, (Object) null), 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(12));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv7;
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv7;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            String str4 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            Composer $composer$iv = $composer3;
            int i4 = 0;
            String str5 = "C89@4557L9:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i5 = ((384 >> 6) & 112) | 6;
            ColumnScope $this$OmegaChatEmptyState_u24lambda_u2469_u24lambda_u2468 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1502115927, "C255@13976L16,256@14005L30,257@14048L128,258@14189L29,259@14231L96,260@14340L30:OmegaChatHome.kt#ekthvz");
            OmegaComponentsKt.m95OmegaFaceKz89ssw(Dp.constructor-impl(64), null, false, $composer$iv, 6, 6);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), $composer$iv, 6);
            TextKt.Text--4IGK_g(greeting(), (Modifier) null, s.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getHero(), 0L, TextUnitKt.getSp(30), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(36), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646141, (Object) null), $composer$iv, 0, 0, 65018);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer$iv, 6);
            TextKt.Text--4IGK_g("今天想让 Omega 帮你做点什么？", (Modifier) null, s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getBody(), $composer$iv, 6, 0, 65018);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(26)), $composer$iv, 6);
            $composer$iv.startReplaceGroup(-367173314);
            ComposerKt.sourceInformation($composer$iv, "*262@14440L1123,279@15580L30");
            Iterable $this$forEach$iv = CollectionsKt.chunked(suggestions, 2);
            int $i$f$forEach = 0;
            Iterator it = $this$forEach$iv.iterator();
            while (it.hasNext()) {
                Object element$iv = it.next();
                Iterable pair = (List) element$iv;
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                int $i$f$forEach2 = $i$f$forEach;
                Iterator it2 = it;
                int i6 = i4;
                Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                int $changed$iv = 54;
                ColumnScope $this$OmegaChatEmptyState_u24lambda_u2469_u24lambda_u2469 = $this$OmegaChatEmptyState_u24lambda_u2469_u24lambda_u2468;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv3 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str2);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer$iv.getCurrentCompositionLocalMap();
                Composer $composer4 = $composer3;
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv3);
                Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                Composer $composer$iv2 = $composer$iv;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str3);
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv8;
                    $composer$iv.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv8;
                    $composer$iv.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv);
                String str6 = str5;
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int $changed2 = ((54 >> 6) & 112) | 6;
                RowScope $this$OmegaChatEmptyState_u24lambda_u2469_u24lambda_u2468_u24lambda_u2467_u24lambda_u2466 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 757459264, "C:OmegaChatHome.kt#ekthvz");
                $composer$iv.startReplaceGroup(1409907646);
                ComposerKt.sourceInformation($composer$iv, "*267@14822L19,265@14662L861");
                Iterable $this$forEach$iv3 = pair;
                int $i$f$forEach3 = 0;
                for (Object element$iv2 : $this$forEach$iv3) {
                    Iterable $this$forEach$iv4 = $this$forEach$iv3;
                    final Suggestion sg = (Suggestion) element$iv2;
                    RowScope $this$OmegaChatEmptyState_u24lambda_u2469_u24lambda_u2468_u24lambda_u2467_u24lambda_u2467 = $this$OmegaChatEmptyState_u24lambda_u2469_u24lambda_u2468_u24lambda_u2467_u24lambda_u2466;
                    int $i$f$forEach4 = $i$f$forEach3;
                    Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(RowScope.weight$default($this$OmegaChatEmptyState_u24lambda_u2469_u24lambda_u2468_u24lambda_u2467_u24lambda_u2466, Modifier.Companion, 1.0f, false, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.m264getCardD9Ej5fM())), s.getDark() ? s.m395getSurface20d7_KjU() : Color.Companion.getWhite-0d7_KjU(), (Shape) null, 2, (Object) null);
                    $composer$iv.startReplaceGroup(1778308364);
                    ComposerKt.sourceInformation($composer$iv, str);
                    boolean invalid$iv2 = (($dirty & 14) == 4) | $composer2.changed(sg);
                    Object it$iv2 = $composer$iv.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda27
                            public final Object invoke() {
                                return OmegaChatHomeKt.OmegaChatEmptyState$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$62$lambda$61(function2, sg);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer$iv.endReplaceGroup();
                    String str7 = str;
                    Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4(OmegaMotionKt.pressable$default(modifier, false, false, (Function0) it$iv2, 3, null), Dp.constructor-impl(14), Dp.constructor-impl(14));
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                    int $changed$iv2 = $changed$iv;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer$iv, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv4 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str2);
                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer$iv.getCurrentCompositionLocalMap();
                    int $changed$iv$iv$iv4 = $changed$iv$iv$iv3;
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv4);
                    Function0 factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv5 = (($changed$iv$iv4 << 6) & 896) | 6;
                    int $changed3 = $changed2;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str3);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv4 = factory$iv$iv$iv9;
                        $composer$iv.createNode(factory$iv$iv$iv4);
                    } else {
                        factory$iv$iv$iv4 = factory$iv$iv$iv9;
                        $composer$iv.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv4);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    int i8 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    int i9 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 295940482, "C270@15008L55,271@15092L29,272@15150L347:OmegaChatHome.kt#ekthvz");
                    OmegaIconsKt.m173OmegaGlyphvibLBgY(sg.getGlyph(), null, null, Dp.constructor-impl(20), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer$iv, 3120, 484);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer$iv, 6);
                    String str8 = str4;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, str8);
                    Modifier modifier$iv5 = Modifier.Companion;
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv5 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str2);
                    int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv5 = $composer$iv.getCurrentCompositionLocalMap();
                    String str9 = str2;
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv5);
                    Function0 factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv6 = (($changed$iv$iv5 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str3);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv10;
                        $composer$iv.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv10;
                        $composer$iv.useNode();
                    }
                    String str10 = str3;
                    Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv5);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                    int i10 = ($changed$iv$iv$iv6 >> 6) & 14;
                    String str11 = str6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, str11);
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i11 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1033907896, "C273@15191L140,274@15364L103:OmegaChatHome.kt#ekthvz");
                    TextKt.Text--4IGK_g(sg.getTitle(), (Modifier) null, s.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getBody(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer$iv, 0, 3120, 55290);
                    TextKt.Text--4IGK_g(sg.getSub(), (Modifier) null, s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, OmegaType.INSTANCE.getCaption(), $composer$iv, 0, 3120, 55290);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    function2 = function1;
                    str = str7;
                    $i$f$forEach3 = $i$f$forEach4;
                    $changed$iv = $changed$iv2;
                    $dirty = $dirty;
                    $this$forEach$iv3 = $this$forEach$iv4;
                    $this$OmegaChatEmptyState_u24lambda_u2469_u24lambda_u2468_u24lambda_u2467_u24lambda_u2466 = $this$OmegaChatEmptyState_u24lambda_u2469_u24lambda_u2468_u24lambda_u2467_u24lambda_u2467;
                    $changed$iv$iv$iv3 = $changed$iv$iv$iv4;
                    $changed2 = $changed3;
                    str4 = str8;
                    str2 = str9;
                    str3 = str10;
                    str6 = str11;
                }
                $composer$iv.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer$iv, 6);
                function2 = function1;
                it = it2;
                i4 = i6;
                $i$f$forEach = $i$f$forEach2;
                $this$forEach$iv = $this$forEach$iv2;
                $this$OmegaChatEmptyState_u24lambda_u2469_u24lambda_u2468 = $this$OmegaChatEmptyState_u24lambda_u2469_u24lambda_u2469;
                $composer3 = $composer4;
                $composer$iv = $composer$iv2;
                $dirty = $dirty;
                str5 = str6;
            }
            Composer $composer5 = $composer3;
            $composer$iv.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda28
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaChatHomeKt.OmegaChatEmptyState$lambda$70(function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String OmegaChatEmptyState$lambda$59(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatEmptyState$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$62$lambda$61(Function1 $fill, Suggestion $sg) {
        $fill.invoke($sg.getPrompt());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0279  */
    /* JADX WARN: Code duplicated, block: B:62:0x027b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0282  */
    /* JADX WARN: Code duplicated, block: B:66:0x0284  */
    /* JADX WARN: Code duplicated, block: B:77:0x02e9  */
    public static final void OmegaComposerChips(final boolean thinkingOn, final boolean thinkingSupported, final Function0<Unit> function0, Composer $composer, final int $changed) {
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        boolean invalid$iv;
        Object it$iv;
        boolean z;
        boolean z2;
        boolean invalid$iv2;
        Object it$iv2;
        Intrinsics.checkNotNullParameter(function0, "onThinking");
        Composer $composer2 = $composer.startRestartGroup(1687068113);
        ComposerKt.sourceInformation($composer2, "C(OmegaComposerChips)P(1,2)288@15827L7,289@15850L67,290@15922L837:OmegaChatHome.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(thinkingOn) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(thinkingSupported) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1687068113, $dirty2, -1, "com.omegabot.ui.OmegaComposerChips (OmegaChatHome.kt:287)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context ctx = (Context) objConsume;
            $composer2.startReplaceGroup(244623720);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(AgentToolSwitch.BROWSER.isEnabled(ctx)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                it$iv3 = value$iv;
            }
            final MutableState web$delegate = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i2 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -257925006, "C291@16036L28,292@16132L7,293@16195L358,293@16148L405,299@16616L137,299@16562L191:OmegaChatHome.kt#ekthvz");
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(0)), $composer2, 6);
                CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalHapticFeedback();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = $composer2.consume(this_$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                final HapticFeedback hap = (HapticFeedback) objConsume2;
                OmegaGlyphDef globe = OmegaIcons.INSTANCE.getGlobe();
                boolean zOmegaComposerChips$lambda$72 = OmegaComposerChips$lambda$72(web$delegate);
                $composer2.startReplaceGroup(-1532336086);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
                invalid$iv = $composer2.changedInstance(hap) | $composer2.changedInstance(ctx);
                it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda31
                        public final Object invoke() {
                            return OmegaChatHomeKt.OmegaComposerChips$lambda$78$lambda$75$lambda$74(hap, ctx, web$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer2.endReplaceGroup();
                ComposerChip("联网", globe, zOmegaComposerChips$lambda$72, (Function0) it$iv, $composer2, 54);
                OmegaGlyphDef zap = OmegaIcons.INSTANCE.getZap();
                $composer2.startReplaceGroup(-1532322835);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
                if (($dirty2 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                if (($dirty2 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv2 = z | z2;
                it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda32
                        public final Object invoke() {
                            return OmegaChatHomeKt.OmegaComposerChips$lambda$78$lambda$77$lambda$76(thinkingSupported, function0);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                }
                $composer2.endReplaceGroup();
                ComposerChip("深度思考", zap, thinkingOn, (Function0) it$iv2, $composer2, (($dirty2 << 6) & 896) | 54);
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
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            int i4 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -257925006, "C291@16036L28,292@16132L7,293@16195L358,293@16148L405,299@16616L137,299@16562L191:OmegaChatHome.kt#ekthvz");
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(0)), $composer2, 6);
            CompositionLocal this_$iv3 = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer2.consume(this_$iv3);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final HapticFeedback hap2 = (HapticFeedback) objConsume3;
            OmegaGlyphDef globe2 = OmegaIcons.INSTANCE.getGlobe();
            boolean zOmegaComposerChips$lambda$73 = OmegaComposerChips$lambda$72(web$delegate);
            $composer2.startReplaceGroup(-1532336086);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            invalid$iv = $composer2.changedInstance(hap2) | $composer2.changedInstance(ctx);
            it$iv = $composer2.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv4 = new Function0() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda31
                public final Object invoke() {
                    return OmegaChatHomeKt.OmegaComposerChips$lambda$78$lambda$75$lambda$74(hap2, ctx, web$delegate);
                }
            };
            $composer2.updateRememberedValue(value$iv4);
            it$iv = value$iv4;
            $composer2.endReplaceGroup();
            ComposerChip("联网", globe2, zOmegaComposerChips$lambda$73, (Function0) it$iv, $composer2, 54);
            OmegaGlyphDef zap2 = OmegaIcons.INSTANCE.getZap();
            $composer2.startReplaceGroup(-1532322835);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            if (($dirty2 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            if (($dirty2 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv2 = z | z2;
            it$iv2 = $composer2.rememberedValue();
            if (!invalid$iv2) {
            }
            Object value$iv5 = new Function0() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda32
                public final Object invoke() {
                    return OmegaChatHomeKt.OmegaComposerChips$lambda$78$lambda$77$lambda$76(thinkingSupported, function0);
                }
            };
            $composer2.updateRememberedValue(value$iv5);
            it$iv2 = value$iv5;
            $composer2.endReplaceGroup();
            ComposerChip("深度思考", zap2, thinkingOn, (Function0) it$iv2, $composer2, (($dirty2 << 6) & 896) | 54);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaChatHomeKt.OmegaComposerChips$lambda$79(thinkingOn, thinkingSupported, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean OmegaComposerChips$lambda$72(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void OmegaComposerChips$lambda$73(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaComposerChips$lambda$78$lambda$75$lambda$74(HapticFeedback $hap, Context $ctx, MutableState $web$delegate) {
        OmegaComposerChips$lambda$73($web$delegate, !OmegaComposerChips$lambda$72($web$delegate));
        $hap.performHapticFeedback-CdsT49E(OmegaComposerChips$lambda$72($web$delegate) ? HapticFeedbackType.Companion.getToggleOn-5zf0vsI() : HapticFeedbackType.Companion.getToggleOff-5zf0vsI());
        AgentToolSwitch.BROWSER.setEnabled($ctx, OmegaComposerChips$lambda$72($web$delegate));
        OmegaToast.show$default(OmegaToast.INSTANCE, OmegaComposerChips$lambda$72($web$delegate) ? "联网已开：Omega 可以打开网页查资料" : "联网已关：本轮只用已有知识和本机工具", null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaComposerChips$lambda$78$lambda$77$lambda$76(boolean $thinkingSupported, Function0 $onThinking) {
        if ($thinkingSupported) {
            $onThinking.invoke();
        } else {
            OmegaToast.INSTANCE.show("当前模型不支持深度思考，可以在模型选择里换一个推理模型", OmegaToastData.Tone.WARN);
        }
        return Unit.INSTANCE;
    }

    private static final void ComposerChip(final String label, final OmegaGlyphDef glyph, final boolean on, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1188888824);
        ComposerKt.sourceInformation($composer2, "C(ComposerChip)P(1)308@17013L7,309@17025L492:OmegaChatHome.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(glyph) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(on) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1188888824, $dirty2, -1, "com.omegabot.ui.ComposerChip (OmegaChatHome.kt:307)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv = TestTagKt.testTag(OmegaMotionKt.pressable$default(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), RoundedCornerShapeKt.getCircleShape()), on ? Color.copy-wmQWz5c$default(s.m382getAccent0d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : Color.Companion.getTransparent-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 0.8d), on ? Color.copy-wmQWz5c$default(s.m382getAccent0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : Color.copy-wmQWz5c$default(s.m386getEdge0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), false, false, function0, 3, null), "omega_chip_" + label);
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1259638225, "C316@17407L104:OmegaChatHome.kt#ekthvz");
            int $this$dp$iv = $dirty2 >> 3;
            OmegaIconsKt.m173OmegaGlyphvibLBgY(glyph, label + (on ? "（已开）" : "（已关）"), null, Dp.constructor-impl(18), on ? s.m382getAccent0d7_KjU() : s.m390getInk20d7_KjU(), false, 0L, null, false, $composer2, ($this$dp$iv & 14) | 3072, 484);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaChatHomeKt.ComposerChip$lambda$81(label, glyph, on, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:58:0x02be  */
    /* JADX WARN: Code duplicated, block: B:61:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:76:0x0455  */
    /* JADX WARN: Code duplicated, block: B:77:0x0466  */
    /* JADX WARN: Code duplicated, block: B:80:0x0526  */
    /* JADX WARN: Code duplicated, block: B:82:0x0538  */
    /* JADX WARN: Code duplicated, block: B:85:0x0547  */
    /* JADX WARN: Code duplicated, block: B:86:0x054f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0652  */
    public static final void OmegaActivityPill(final Function0<Unit> function0, Composer $composer, final int $changed) {
        String text;
        Function0 factory$iv$iv$iv;
        MeasurePolicy measurePolicy$iv;
        long jM395getSurface20d7_KjU;
        Long l;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        long jM382getAccent0d7_KjU;
        Long runningSince;
        String it;
        Intrinsics.checkNotNullParameter(function0, "onOpenEngine");
        Composer $composer2 = $composer.startRestartGroup(16100642);
        ComposerKt.sourceInformation($composer2, "C(OmegaActivityPill)323@17698L7,324@17742L16,325@17774L59,326@17869L76,326@17838L107,332@18144L1310:OmegaChatHome.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(16100642, $dirty2, -1, "com.omegabot.ui.OmegaActivityPill (OmegaChatHome.kt:322)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            State engine$delegate = SnapshotStateKt.collectAsState(OmegaEngine.INSTANCE.getState(), (CoroutineContext) null, $composer2, 0, 1);
            $composer2.startReplaceGroup(1639468005);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotLongStateKt.mutableLongStateOf(System.currentTimeMillis());
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableLongState now$delegate = (MutableLongState) it$iv;
            $composer2.endReplaceGroup();
            Boolean boolValueOf = Boolean.valueOf(OmegaActivityPill$lambda$82(engine$delegate).getRunning());
            $composer2.startReplaceGroup(1639471062);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaChatHome.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(engine$delegate);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new OmegaChatHomeKt$OmegaActivityPill$1$1(engine$delegate, now$delegate, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) it$iv2, $composer2, 0);
            if (OmegaActivityPill$lambda$82(engine$delegate).getRunning()) {
                String it2 = OmegaActivityPill$lambda$82(engine$delegate).getDoing();
                if (it2 == null || (it = " · " + it2) == null) {
                    it = "工作";
                }
                text = "Omega 正在" + it;
            } else {
                if (OmegaActivityPill$lambda$82(engine$delegate).getUnread() <= 0) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda29
                            public final Object invoke(Object obj, Object obj2) {
                                return OmegaChatHomeKt.OmegaActivityPill$lambda$88(function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                text = OmegaNavBarsKt.badgeText(OmegaActivityPill$lambda$82(engine$delegate).getUnread()) + " 条后台结果";
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(8), 7, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv4);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i2 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -463102964, "C333@18250L1198:OmegaChatHome.kt#ekthvz");
                Modifier modifierClip = ClipKt.clip(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(340), 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(50));
                if (s.getDark()) {
                    jM395getSurface20d7_KjU = s.m395getSurface20d7_KjU();
                } else {
                    jM395getSurface20d7_KjU = Color.Companion.getWhite-0d7_KjU();
                }
                l = null;
                Modifier modifier$iv2 = TestTagKt.testTag(PaddingKt.padding-VpY3zN4(OmegaMotionKt.pressable$default(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(modifierClip, jM395getSurface20d7_KjU, (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 0.8d), s.m386getEdge0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape(50)), false, false, function0, 3, null), Dp.constructor-impl(14), Dp.constructor-impl(7)), "omega_activity_pill");
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((384 >> 6) & 112) | 6;
                RowScope $this$OmegaActivityPill_u24lambda_u2492_u24lambda_u2491 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 1795092108, "C339@18655L124,340@18792L28,341@18833L185,347@19330L28,348@19371L67:OmegaChatHome.kt#ekthvz");
                if (OmegaActivityPill$lambda$82(engine$delegate).getRunning()) {
                    jM382getAccent0d7_KjU = ((Color) OmegaEngineUiKt.engineTint(OmegaEngine.Status.RUNNING).getFirst()).unbox-impl();
                } else {
                    jM382getAccent0d7_KjU = s.m382getAccent0d7_KjU();
                }
                OmegaComponentsKt.m94LiveDotooI7E80(jM382getAccent0d7_KjU, null, OmegaActivityPill$lambda$82(engine$delegate).getRunning(), Dp.constructor-impl(7), 0L, $composer2, 3072, 18);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                TextKt.Text--4IGK_g(text, $this$OmegaActivityPill_u24lambda_u2492_u24lambda_u2491.weight(Modifier.Companion, 1.0f, false), s.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getCaption(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer2, 0, 3120, 55288);
                runningSince = OmegaActivityPill$lambda$82(engine$delegate).getRunningSince();
                if (runningSince != null) {
                    runningSince.longValue();
                    if (OmegaActivityPill$lambda$82(engine$delegate).getRunning()) {
                        l = runningSince;
                    }
                }
                $composer2.startReplaceGroup(-2020290762);
                ComposerKt.sourceInformation($composer2, "*344@19176L28,345@19221L82");
                if (l == null) {
                    long since = l.longValue();
                    long sec = RangesKt.coerceAtLeast((OmegaActivityPill$lambda$84(now$delegate) - since) / ((long) 1000), 0L);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
                    long j = 60;
                    String str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(sec / j), Long.valueOf(sec % j)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    TextKt.Text--4IGK_g(str, (Modifier) null, s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getMono(), $composer2, 0, 0, 65530);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer2, 6);
                OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getChevRight(), null, null, Dp.constructor-impl(14), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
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
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            int i6 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -463102964, "C333@18250L1198:OmegaChatHome.kt#ekthvz");
            Modifier modifierClip2 = ClipKt.clip(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(340), 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(50));
            if (s.getDark()) {
                jM395getSurface20d7_KjU = s.m395getSurface20d7_KjU();
            } else {
                jM395getSurface20d7_KjU = Color.Companion.getWhite-0d7_KjU();
            }
            l = null;
            Modifier modifier$iv3 = TestTagKt.testTag(PaddingKt.padding-VpY3zN4(OmegaMotionKt.pressable$default(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(modifierClip2, jM395getSurface20d7_KjU, (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 0.8d), s.m386getEdge0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape(50)), false, false, function0, 3, null), Dp.constructor-impl(14), Dp.constructor-impl(7)), "omega_activity_pill");
            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i8 = ((384 >> 6) & 112) | 6;
            RowScope $this$OmegaActivityPill_u24lambda_u2492_u24lambda_u2492 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1795092108, "C339@18655L124,340@18792L28,341@18833L185,347@19330L28,348@19371L67:OmegaChatHome.kt#ekthvz");
            if (OmegaActivityPill$lambda$82(engine$delegate).getRunning()) {
                jM382getAccent0d7_KjU = ((Color) OmegaEngineUiKt.engineTint(OmegaEngine.Status.RUNNING).getFirst()).unbox-impl();
            } else {
                jM382getAccent0d7_KjU = s.m382getAccent0d7_KjU();
            }
            OmegaComponentsKt.m94LiveDotooI7E80(jM382getAccent0d7_KjU, null, OmegaActivityPill$lambda$82(engine$delegate).getRunning(), Dp.constructor-impl(7), 0L, $composer2, 3072, 18);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
            TextKt.Text--4IGK_g(text, $this$OmegaActivityPill_u24lambda_u2492_u24lambda_u2492.weight(Modifier.Companion, 1.0f, false), s.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getCaption(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer2, 0, 3120, 55288);
            runningSince = OmegaActivityPill$lambda$82(engine$delegate).getRunningSince();
            if (runningSince != null) {
                runningSince.longValue();
                if (OmegaActivityPill$lambda$82(engine$delegate).getRunning()) {
                    l = runningSince;
                }
            }
            $composer2.startReplaceGroup(-2020290762);
            ComposerKt.sourceInformation($composer2, "*344@19176L28,345@19221L82");
            if (l == null) {
                long since2 = l.longValue();
                long sec2 = RangesKt.coerceAtLeast((OmegaActivityPill$lambda$84(now$delegate) - since2) / ((long) 1000), 0L);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
                long j2 = 60;
                String str2 = String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(sec2 / j2), Long.valueOf(sec2 % j2)}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                TextKt.Text--4IGK_g(str2, (Modifier) null, s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getMono(), $composer2, 0, 0, 65530);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer2, 6);
            OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getChevRight(), null, null, Dp.constructor-impl(14), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaChatHomeKt$$ExternalSyntheticLambda30
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaChatHomeKt.OmegaActivityPill$lambda$93(function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaEngine.Snapshot OmegaActivityPill$lambda$82(State<OmegaEngine.Snapshot> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaEngine.Snapshot) thisObj$iv;
    }

    private static final long OmegaActivityPill$lambda$84(MutableLongState $now$delegate) {
        LongState $this$getValue$iv = (LongState) $now$delegate;
        return $this$getValue$iv.getLongValue();
    }
}
