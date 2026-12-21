package com.openminis.app.mibot.feed;

import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.LineGlyph;
import com.openminis.app.mibot.design.LineIcons;
import com.openminis.app.mibot.design.MibotIconsKt;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.ui.glass.GlassTabBarKt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: FeedPage.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001aM\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u00072\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0002\u0010\n\u001a@\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u00032\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u0007H\u0002\u001a.\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00110\u00120\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0011H\u0002\u001a\r\u0010\u0015\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0016\u001a\u001d\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001aH\u0003¢\u0006\u0002\u0010\u001b\u001aW\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00032\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fH\u0003¢\u0006\u0002\u0010\"\u001a?\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0003¢\u0006\u0004\b,\u0010-¨\u0006.²\u0006\u0010\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0011X\u008a\u0084\u0002²\u0006\f\u0010/\u001a\u0004\u0018\u00010\u0013X\u008a\u008e\u0002²\u0006\n\u00100\u001a\u000201X\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020*X\u008a\u008e\u0002"}, d2 = {"kindStyle", "Lcom/openminis/app/mibot/feed/KindStyle;", "kind", "", "FeedPage", "", "onDiscuss", "Lkotlin/Function1;", "onOpenSession", "onOpenGroup", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "sourceOpener", "Lkotlin/Function0;", "ref", "onSession", "onGroup", "dayGroups", "", "Lkotlin/Pair;", "Lcom/openminis/app/mibot/feed/FeedEntry;", "entries", "FeedEmpty", "(Landroidx/compose/runtime/Composer;I)V", "KindDot", "s", "size", "", "(Lcom/openminis/app/mibot/feed/KindStyle;ILandroidx/compose/runtime/Composer;I)V", "FeedCard", "e", "timeLabel", "onLike", "onDelete", "onOpen", "(Lcom/openminis/app/mibot/feed/FeedEntry;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ActionPill", "glyph", "Lcom/openminis/app/mibot/design/LineGlyph;", "label", "tint", "Landroidx/compose/ui/graphics/Color;", "filled", "", "onClick", "ActionPill-T042LqI", "(Lcom/openminis/app/mibot/design/LineGlyph;Ljava/lang/String;JZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "confirmDelete", MainScreenWatch.KEY_NOW, "", UiStates.EXPANDED}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FeedPageKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionPill_T042LqI$lambda$40(LineGlyph lineGlyph, String str, long j, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        m9862ActionPillT042LqI(lineGlyph, str, j, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedCard$lambda$38(FeedEntry feedEntry, String str, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, Composer composer, int i2) {
        FeedCard(feedEntry, str, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedEmpty$lambda$31(int i, Composer composer, int i2) {
        FeedEmpty(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedPage$lambda$26(Function1 function1, Function1 function2, Function1 function3, int i, int i2, Composer composer, int i3) {
        FeedPage(function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KindDot$lambda$33(KindStyle kindStyle, int i, int i2, Composer composer, int i3) {
        KindDot(kindStyle, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final KindStyle kindStyle(String kind) {
        switch (kind.hashCode()) {
            case -1806412314:
                if (kind.equals(FeedKind.GROUP_SUMMARY)) {
                    return new KindStyle(LineIcons.INSTANCE.getUsers(), MibotTokens.INSTANCE.m9815getTeal0d7_KjU(), "群聊", "Group chat", null);
                }
                break;
            case 174524462:
                if (kind.equals(FeedKind.KEY_ACQUIRED)) {
                    return new KindStyle(LineIcons.INSTANCE.getKeyRound(), MibotTokens.INSTANCE.m9799getAmber0d7_KjU(), "保险库", "Vault", null);
                }
                break;
            case 1923117674:
                if (kind.equals(FeedKind.FEIYU_DIARY)) {
                    return new KindStyle(LineIcons.INSTANCE.getPencil(), MibotTokens.INSTANCE.m9803getGreen0d7_KjU(), "日记", "Diary", null);
                }
                break;
            case 1997422615:
                if (kind.equals(FeedKind.TASK_RESULT)) {
                    return new KindStyle(LineIcons.INSTANCE.getCalendarCheck(), MibotTokens.INSTANCE.m9811getSky0d7_KjU(), "定时任务", "Scheduled task", null);
                }
                break;
            case 2037961358:
                if (kind.equals(FeedKind.PLUGIN_EVENT)) {
                    return new KindStyle(LineIcons.INSTANCE.getPuzzle(), MibotTokens.INSTANCE.m9806getPurple0d7_KjU(), "插件", "Plugin", null);
                }
                break;
        }
        return new KindStyle(LineIcons.INSTANCE.getActivity(), MibotTokens.INSTANCE.m9800getBrick0d7_KjU(), "动态", "Activity", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedPage$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedPage$lambda$3$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:104:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:111:0x0319  */
    /* JADX WARN: Code duplicated, block: B:114:0x0378  */
    /* JADX WARN: Code duplicated, block: B:115:0x037e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0399  */
    /* JADX WARN: Code duplicated, block: B:118:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:122:0x0410  */
    /* JADX WARN: Code duplicated, block: B:95:0x02db  */
    /* JADX WARN: Code duplicated, block: B:96:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:99:0x02e5  */
    public static final void FeedPage(final Function1<? super String, Unit> onDiscuss, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Composer $composer, final int $changed, final int i) {
        Function1<? super String, Unit> function3;
        Function1<? super String, Unit> function4;
        Function1<? super String, Unit> function5;
        Function1<? super String, Unit> function6;
        boolean z;
        boolean z2;
        final boolean zh;
        boolean invalid$iv;
        Object it$iv;
        boolean invalid$iv2;
        Object it$iv2;
        final List groups;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean invalid$iv3;
        Object value$iv;
        boolean z6;
        Composer $composer2;
        final FeedEntry e;
        Object it$iv3;
        final MutableState confirmDelete$delegate;
        Intrinsics.checkNotNullParameter(onDiscuss, "onDiscuss");
        Composer $composer3 = $composer.startRestartGroup(982703656);
        ComposerKt.sourceInformation($composer3, "C(FeedPage)P(!1,2)72@3414L2,73@3454L2,75@3489L7,76@3536L7,77@3560L28,78@3622L16,79@3664L45,80@3725L59,*81@3817L7,82@3904L104,82@3883L125,86@4026L40,92@4246L1256,88@4072L1430,123@5586L24,126@5792L203,131@6025L78,125@5697L65,122@5542L572:FeedPage.kt#7bb67r");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(onDiscuss) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            function3 = function1;
        } else if (($changed & 48) == 0) {
            function3 = function1;
            $dirty |= $composer3.changedInstance(function3) ? 32 : 16;
        } else {
            function3 = function1;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            function4 = function2;
        } else if (($changed & 384) == 0) {
            function4 = function2;
            $dirty |= $composer3.changedInstance(function4) ? 256 : 128;
        } else {
            function4 = function2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function5 = function3;
            function6 = function4;
            $composer2 = $composer3;
        } else {
            if (i2 != 0) {
                $composer3.startReplaceGroup(555126790);
                ComposerKt.sourceInformation($composer3, "CC(remember):FeedPage.kt#9igjgp");
                Object it$iv4 = $composer3.rememberedValue();
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.mibot.feed.FeedPageKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FeedPageKt.FeedPage$lambda$1$lambda$0((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    it$iv4 = value$iv2;
                }
                $composer3.endReplaceGroup();
                function5 = (Function1) it$iv4;
            } else {
                function5 = function3;
            }
            if (i3 != 0) {
                $composer3.startReplaceGroup(555128070);
                ComposerKt.sourceInformation($composer3, "CC(remember):FeedPage.kt#9igjgp");
                Object it$iv5 = $composer3.rememberedValue();
                if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function1() { // from class: com.openminis.app.mibot.feed.FeedPageKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FeedPageKt.FeedPage$lambda$3$lambda$2((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                    it$iv5 = value$iv3;
                }
                $composer3.endReplaceGroup();
                function6 = (Function1) it$iv5;
            } else {
                function6 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(982703656, $dirty2, -1, "com.openminis.app.mibot.feed.FeedPage (FeedPage.kt:74)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx = (Context) objConsume;
            ProvidableCompositionLocal<Dp> localGlassBottomInset = GlassTabBarKt.getLocalGlassBottomInset();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localGlassBottomInset);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            float bottom = ((Dp) objConsume2).m7960unboximpl();
            $composer3.startReplaceGroup(555131488);
            ComposerKt.sourceInformation($composer3, "CC(remember):FeedPage.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = Feed.INSTANCE.store(ctx);
                $composer3.updateRememberedValue(value$iv4);
                it$iv6 = value$iv4;
            }
            final FeedStore store = (FeedStore) it$iv6;
            $composer3.endReplaceGroup();
            final State entries$delegate = SnapshotStateKt.collectAsState(store.getEntries(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(555134833);
            ComposerKt.sourceInformation($composer3, "CC(remember):FeedPage.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv7 = value$iv5;
            }
            final MutableState confirmDelete$delegate2 = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(555136799);
            ComposerKt.sourceInformation($composer3, "CC(remember):FeedPage.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotLongStateKt.mutableLongStateOf(System.currentTimeMillis());
                $composer3.updateRememberedValue(value$iv6);
                it$iv8 = value$iv6;
            }
            final MutableLongState now$delegate = (MutableLongState) it$iv8;
            $composer3.endReplaceGroup();
            ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer3.consume(localConfiguration);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            LocaleList it = ((Configuration) objConsume3).getLocales();
            if (it.isEmpty()) {
                z = false;
            } else {
                z = false;
                if (Intrinsics.areEqual(it.get(0).getLanguage(), "zh")) {
                    z2 = true;
                }
                zh = z2;
                Unit unit = Unit.INSTANCE;
                $composer3.startReplaceGroup(555142572);
                ComposerKt.sourceInformation($composer3, "CC(remember):FeedPage.kt#9igjgp");
                invalid$iv = $composer3.changedInstance(store);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv7 = (Function2) new FeedPageKt$FeedPage$3$1(store, now$delegate, null);
                    $composer3.updateRememberedValue(value$iv7);
                    it$iv = value$iv7;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv, $composer3, 6);
                List<FeedEntry> listFeedPage$lambda$5 = FeedPage$lambda$5(entries$delegate);
                $composer3.startReplaceGroup(555146412);
                ComposerKt.sourceInformation($composer3, "CC(remember):FeedPage.kt#9igjgp");
                invalid$iv2 = $composer3.changed(listFeedPage$lambda$5);
                it$iv2 = $composer3.rememberedValue();
                if (!invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv8 = dayGroups(FeedPage$lambda$5(entries$delegate));
                    $composer3.updateRememberedValue(value$iv8);
                    it$iv2 = value$iv8;
                }
                groups = (List) it$iv2;
                $composer3.endReplaceGroup();
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                float other$iv = Dp.m7946constructorimpl(24);
                PaddingValues paddingValuesM832PaddingValuesa9UjIt4$default = PaddingKt.m832PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(bottom + other$iv), 7, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
                $composer3.startReplaceGroup(555154668);
                ComposerKt.sourceInformation($composer3, "CC(remember):FeedPage.kt#9igjgp");
                boolean zChanged = $composer3.changed(entries$delegate) | $composer3.changedInstance(groups) | $composer3.changed(zh) | $composer3.changedInstance(store);
                if (($dirty2 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z7 = zChanged | z3;
                if (($dirty2 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z8 = z7 | z4;
                if (($dirty2 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv3 = z8 | z5;
                value$iv = $composer3.rememberedValue();
                if (!invalid$iv3 || value$iv == Composer.INSTANCE.getEmpty()) {
                    final Function1<? super String, Unit> function7 = function5;
                    final Function1<? super String, Unit> function8 = function6;
                    z6 = false;
                    value$iv = new Function1() { // from class: com.openminis.app.mibot.feed.FeedPageKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FeedPageKt.FeedPage$lambda$22$lambda$21(groups, entries$delegate, zh, store, onDiscuss, function7, function8, now$delegate, confirmDelete$delegate2, (LazyListScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    z6 = false;
                }
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, paddingValuesM832PaddingValuesa9UjIt4$default, false, horizontalOrVerticalM694spacedBy0680j_4, null, null, false, null, (Function1) value$iv, $composer2, 24582, 490);
                e = FeedPage$lambda$7(confirmDelete$delegate2);
                if (e == null) {
                    $composer2.startReplaceGroup(413080475);
                    ComposerKt.sourceInformation($composer2, "CC(remember):FeedPage.kt#9igjgp");
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        confirmDelete$delegate = confirmDelete$delegate2;
                        Object value$iv9 = new Function0() { // from class: com.openminis.app.mibot.feed.FeedPageKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FeedPageKt.FeedPage$lambda$25$lambda$24$lambda$23(confirmDelete$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv9);
                        it$iv3 = value$iv9;
                    } else {
                        confirmDelete$delegate = confirmDelete$delegate2;
                    }
                    $composer2.endReplaceGroup();
                    AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv3, ComposableLambdaKt.rememberComposableLambda(-28502417, true, new FeedPageKt$FeedPage$5$2(store, e, confirmDelete$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1396963027, true, new FeedPageKt$FeedPage$5$3(confirmDelete$delegate), $composer2, 54), null, ComposableSingletons$FeedPageKt.INSTANCE.m9850getLambda5$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(845313354, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.feed.FeedPageKt$FeedPage$5$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C125@5699L61:FeedPage.kt#7bb67r");
                            if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                                $composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(845313354, $changed2, -1, "com.openminis.app.mibot.feed.FeedPage.<anonymous>.<anonymous> (FeedPage.kt:125)");
                            }
                            TextKt.m3225Text4IGK_g(e.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 3, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 3120, 120830);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            z2 = z;
            zh = z2;
            Unit unit2 = Unit.INSTANCE;
            $composer3.startReplaceGroup(555142572);
            ComposerKt.sourceInformation($composer3, "CC(remember):FeedPage.kt#9igjgp");
            invalid$iv = $composer3.changedInstance(store);
            it$iv = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv10 = (Function2) new FeedPageKt$FeedPage$3$1(store, now$delegate, null);
            $composer3.updateRememberedValue(value$iv10);
            it$iv = value$iv10;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv, $composer3, 6);
            List<FeedEntry> listFeedPage$lambda$6 = FeedPage$lambda$5(entries$delegate);
            $composer3.startReplaceGroup(555146412);
            ComposerKt.sourceInformation($composer3, "CC(remember):FeedPage.kt#9igjgp");
            invalid$iv2 = $composer3.changed(listFeedPage$lambda$6);
            it$iv2 = $composer3.rememberedValue();
            if (!invalid$iv2) {
            }
            Object value$iv11 = dayGroups(FeedPage$lambda$5(entries$delegate));
            $composer3.updateRememberedValue(value$iv11);
            it$iv2 = value$iv11;
            groups = (List) it$iv2;
            $composer3.endReplaceGroup();
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            float other$iv2 = Dp.m7946constructorimpl(24);
            PaddingValues paddingValuesM832PaddingValuesa9UjIt4$default2 = PaddingKt.m832PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(bottom + other$iv2), 7, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_5 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
            $composer3.startReplaceGroup(555154668);
            ComposerKt.sourceInformation($composer3, "CC(remember):FeedPage.kt#9igjgp");
            boolean zChanged2 = $composer3.changed(entries$delegate) | $composer3.changedInstance(groups) | $composer3.changed(zh) | $composer3.changedInstance(store);
            if (($dirty2 & 14) == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z9 = zChanged2 | z3;
            if (($dirty2 & 112) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z10 = z9 | z4;
            if (($dirty2 & 896) == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            invalid$iv3 = z10 | z5;
            value$iv = $composer3.rememberedValue();
            if (invalid$iv3) {
                final Function1 function9 = function5;
                final Function1 function10 = function6;
                z6 = false;
                value$iv = new Function1() { // from class: com.openminis.app.mibot.feed.FeedPageKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FeedPageKt.FeedPage$lambda$22$lambda$21(groups, entries$delegate, zh, store, onDiscuss, function9, function10, now$delegate, confirmDelete$delegate2, (LazyListScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            } else {
                final Function1 function11 = function5;
                final Function1 function12 = function6;
                z6 = false;
                value$iv = new Function1() { // from class: com.openminis.app.mibot.feed.FeedPageKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FeedPageKt.FeedPage$lambda$22$lambda$21(groups, entries$delegate, zh, store, onDiscuss, function11, function12, now$delegate, confirmDelete$delegate2, (LazyListScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            LazyDslKt.LazyColumn(modifierFillMaxSize$default2, null, paddingValuesM832PaddingValuesa9UjIt4$default2, false, horizontalOrVerticalM694spacedBy0680j_5, null, null, false, null, (Function1) value$iv, $composer2, 24582, 490);
            e = FeedPage$lambda$7(confirmDelete$delegate2);
            if (e == null) {
                $composer2.startReplaceGroup(413080475);
                ComposerKt.sourceInformation($composer2, "CC(remember):FeedPage.kt#9igjgp");
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    confirmDelete$delegate = confirmDelete$delegate2;
                    Object value$iv12 = new Function0() { // from class: com.openminis.app.mibot.feed.FeedPageKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FeedPageKt.FeedPage$lambda$25$lambda$24$lambda$23(confirmDelete$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv12);
                    it$iv3 = value$iv12;
                } else {
                    confirmDelete$delegate = confirmDelete$delegate2;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv3, ComposableLambdaKt.rememberComposableLambda(-28502417, true, new FeedPageKt$FeedPage$5$2(store, e, confirmDelete$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1396963027, true, new FeedPageKt$FeedPage$5$3(confirmDelete$delegate), $composer2, 54), null, ComposableSingletons$FeedPageKt.INSTANCE.m9850getLambda5$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(845313354, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.feed.FeedPageKt$FeedPage$5$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C125@5699L61:FeedPage.kt#7bb67r");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(845313354, $changed2, -1, "com.openminis.app.mibot.feed.FeedPage.<anonymous>.<anonymous> (FeedPage.kt:125)");
                        }
                        TextKt.m3225Text4IGK_g(e.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 3, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 3120, 120830);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1<? super String, Unit> function13 = function5;
            final Function1<? super String, Unit> function14 = function6;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.feed.FeedPageKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FeedPageKt.FeedPage$lambda$26(onDiscuss, function13, function14, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<FeedEntry> FeedPage$lambda$5(State<? extends List<FeedEntry>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final FeedEntry FeedPage$lambda$7(MutableState<FeedEntry> mutableState) {
        MutableState<FeedEntry> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long FeedPage$lambda$10(MutableLongState $now$delegate) {
        MutableLongState $this$getValue$iv = $now$delegate;
        return $this$getValue$iv.getLongValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedPage$lambda$22$lambda$21(List $groups, State $entries$delegate, final boolean $zh, final FeedStore $store, final Function1 $onDiscuss, final Function1 $onOpenSession, final Function1 $onOpenGroup, final MutableLongState $now$delegate, final MutableState $confirmDelete$delegate, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$FeedPageKt.INSTANCE.m9846getLambda1$app_githubDebug(), 3, null);
        if (FeedPage$lambda$5($entries$delegate).isEmpty()) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$FeedPageKt.INSTANCE.m9847getLambda2$app_githubDebug(), 3, null);
        } else {
            List $this$forEach$iv = $groups;
            for (Object element$iv : $this$forEach$iv) {
                Pair pair = (Pair) element$iv;
                final String label = (String) pair.component1();
                final List list = (List) pair.component2();
                LazyListScope.item$default(LazyColumn, "h_" + label, null, ComposableLambdaKt.composableLambdaInstance(-660212520, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.feed.FeedPageKt$FeedPage$4$1$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        ComposerKt.sourceInformation($composer, "C103@4741L11,99@4551L336:FeedPage.kt#7bb67r");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-660212520, $changed, -1, "com.openminis.app.mibot.feed.FeedPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FeedPage.kt:99)");
                        }
                        long jM9833getSectionXSAIIZE = MibotType.INSTANCE.m9833getSectionXSAIIZE();
                        FontWeight semi = MibotType.INSTANCE.getSemi();
                        TextKt.m3225Text4IGK_g(label, PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(10), 0.0f, Dp.m7946constructorimpl(2), 4, null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), jM9833getSectionXSAIIZE, (FontStyle) null, semi, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199728, 0, 131024);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, null);
                final Function1 key$iv = new Function1() { // from class: com.openminis.app.mibot.feed.FeedPageKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FeedPageKt.FeedPage$lambda$22$lambda$21$lambda$20$lambda$15((FeedEntry) obj);
                    }
                };
                final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.mibot.feed.FeedPageKt$FeedPage$lambda$22$lambda$21$lambda$20$$inlined$items$default$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return invoke((FeedEntry) p1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Void invoke(FeedEntry feedEntry) {
                        return null;
                    }
                };
                LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.mibot.feed.FeedPageKt$FeedPage$lambda$22$lambda$21$lambda$20$$inlined$items$default$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int index) {
                        return key$iv.invoke(list.get(index));
                    }
                }, new Function1<Integer, Object>() { // from class: com.openminis.app.mibot.feed.FeedPageKt$FeedPage$lambda$22$lambda$21$lambda$20$$inlined$items$default$3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int index) {
                        return contentType$iv.invoke(list.get(index));
                    }
                }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.feed.FeedPageKt$FeedPage$lambda$22$lambda$21$lambda$20$$inlined$items$default$4
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                        invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                        ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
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
                            ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                        }
                        int $changed2 = $dirty & 14;
                        final FeedEntry e = (FeedEntry) list.get(it);
                        $composer.startReplaceGroup(-419058393);
                        ComposerKt.sourceInformation($composer, "C*111@5127L26,112@5191L84,113@5312L21,108@4978L476:FeedPage.kt#7bb67r");
                        String strRelativeTime = FeedStore.INSTANCE.relativeTime(e.getTs(), FeedPageKt.FeedPage$lambda$10($now$delegate), $zh);
                        $composer.startReplaceGroup(817770298);
                        ComposerKt.sourceInformation($composer, "CC(remember):FeedPage.kt#9igjgp");
                        boolean invalid$iv = $composer.changedInstance($store) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(e)) || ($changed2 & 48) == 32);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            final FeedStore feedStore = $store;
                            Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.mibot.feed.FeedPageKt$FeedPage$4$1$1$3$1$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    feedStore.toggleLike(e.getId());
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        Function0 function0 = (Function0) it$iv;
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(817772404);
                        ComposerKt.sourceInformation($composer, "CC(remember):FeedPage.kt#9igjgp");
                        boolean invalid$iv2 = $composer.changed($onDiscuss) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(e)) || ($changed2 & 48) == 32);
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            final Function1 function1 = $onDiscuss;
                            Object value$iv2 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.mibot.feed.FeedPageKt$FeedPage$4$1$1$3$2$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    Function1<String, Unit> function2 = function1;
                                    Iterable $this$filter$iv = CollectionsKt.listOf((Object[]) new String[]{e.getTitle(), e.getBody()});
                                    Collection destination$iv$iv = new ArrayList();
                                    for (Object element$iv$iv : $this$filter$iv) {
                                        String it2 = (String) element$iv$iv;
                                        if (!StringsKt.isBlank(it2)) {
                                            destination$iv$iv.add(element$iv$iv);
                                        }
                                    }
                                    function2.invoke(CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, null, 62, null));
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv2 = value$iv2;
                        }
                        Function0 function2 = (Function0) it$iv2;
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(817776213);
                        ComposerKt.sourceInformation($composer, "CC(remember):FeedPage.kt#9igjgp");
                        boolean invalid$iv3 = ((($changed2 & 112) ^ 48) > 32 && $composer.changed(e)) || ($changed2 & 48) == 32;
                        Object it$iv3 = $composer.rememberedValue();
                        if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                            final MutableState mutableState = $confirmDelete$delegate;
                            Object value$iv3 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.mibot.feed.FeedPageKt$FeedPage$4$1$1$3$3$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    mutableState.setValue(e);
                                }
                            };
                            $composer.updateRememberedValue(value$iv3);
                            it$iv3 = value$iv3;
                        }
                        Function0 function3 = (Function0) it$iv3;
                        $composer.endReplaceGroup();
                        String sourceRef = e.getSourceRef();
                        if (sourceRef == null) {
                            sourceRef = "";
                        }
                        FeedPageKt.FeedCard(e, strRelativeTime, function0, function2, function3, FeedPageKt.sourceOpener(sourceRef, $onOpenSession, $onOpenGroup), $composer, ($changed2 >> 3) & 14);
                        $composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }));
                $this$forEach$iv = $this$forEach$iv;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object FeedPage$lambda$22$lambda$21$lambda$20$lambda$15(FeedEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedPage$lambda$25$lambda$24$lambda$23(MutableState $confirmDelete$delegate) {
        $confirmDelete$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> sourceOpener(final String ref, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function2) {
        if (StringsKt.startsWith$default(ref, "session:", false, 2, (Object) null)) {
            return new Function0() { // from class: com.openminis.app.mibot.feed.FeedPageKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FeedPageKt.sourceOpener$lambda$27(function1, ref);
                }
            };
        }
        if (StringsKt.startsWith$default(ref, "group:", false, 2, (Object) null)) {
            return new Function0() { // from class: com.openminis.app.mibot.feed.FeedPageKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FeedPageKt.sourceOpener$lambda$28(function2, ref);
                }
            };
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sourceOpener$lambda$27(Function1 $onSession, String $ref) {
        $onSession.invoke(StringsKt.removePrefix($ref, (CharSequence) "session:"));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sourceOpener$lambda$28(Function1 $onGroup, String $ref) {
        $onGroup.invoke(StringsKt.removePrefix($ref, (CharSequence) "group:"));
        return Unit.INSTANCE;
    }

    private static final List<Pair<String, List<FeedEntry>>> dayGroups(List<FeedEntry> list) {
        int yesterday;
        String str;
        Object answer$iv$iv$iv;
        Calendar cal = Calendar.getInstance();
        long now = System.currentTimeMillis();
        cal.setTimeInMillis(now);
        int today = (cal.get(1) * 1000) + cal.get(6);
        cal.add(6, -1);
        int yesterday2 = (cal.get(1) * 1000) + cal.get(6);
        SimpleDateFormat fmt = new SimpleDateFormat("MM月dd日", Locale.getDefault());
        List<FeedEntry> $this$groupBy$iv = list;
        Map destination$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupBy$iv) {
            FeedEntry e = (FeedEntry) element$iv$iv;
            Calendar $this$dayGroups_u24lambda_u2430_u24lambda_u2429 = Calendar.getInstance();
            int yesterday3 = yesterday2;
            $this$dayGroups_u24lambda_u2430_u24lambda_u2429.setTimeInMillis(e.getTs());
            int day = ($this$dayGroups_u24lambda_u2430_u24lambda_u2429.get(1) * 1000) + $this$dayGroups_u24lambda_u2430_u24lambda_u2429.get(6);
            if (day == today) {
                yesterday = yesterday3;
                str = "今天";
            } else {
                yesterday = yesterday3;
                str = day == yesterday ? "昨天" : fmt.format(new Date(e.getTs()));
            }
            Object value$iv$iv$iv = destination$iv$iv.get(str);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv.put(str, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv);
            yesterday2 = yesterday;
            cal = cal;
            now = now;
        }
        return MapsKt.toList(destination$iv$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FeedEmpty(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-2113601721);
        ComposerKt.sourceInformation($composer2, "C(FeedEmpty)163@7357L2203:FeedPage.kt#7bb67r");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2113601721, $changed, -1, "com.openminis.app.mibot.feed.FeedEmpty (FeedPage.kt:162)");
            }
            MibotUiKt.MibotCard(PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(4), 0.0f, 0.0f, 13, null), null, null, ComposableSingletons$FeedPageKt.INSTANCE.m9851getLambda6$app_githubDebug(), $composer2, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.feed.FeedPageKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FeedPageKt.FeedEmpty$lambda$31($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void KindDot(final KindStyle s, final int size, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(-1182421521);
        ComposerKt.sourceInformation($composer2, "C(KindDot)206@9627L194:FeedPage.kt#7bb67r");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(s) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(size) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1182421521, $dirty, -1, "com.openminis.app.mibot.feed.KindDot (FeedPage.kt:205)");
            }
            Modifier modifierClip = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(size)), RoundedCornerShapeKt.getCircleShape());
            long jM9871getColor0d7_KjU = s.m9871getColor0d7_KjU();
            Modifier modifier$iv = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM9871getColor0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9871getColor0d7_KjU) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9871getColor0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9871getColor0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9871getColor0d7_KjU) : 0.0f), null, 2, null);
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
            ComposerKt.sourceInformationMarkerStart($composer2, 897697679, "C207@9760L55:FeedPage.kt#7bb67r");
            float $this$dp$iv = size * 0.6f;
            MibotIconsKt.m9782Glyph1WOgKVk(s.getGlyph(), null, Dp.m7946constructorimpl($this$dp$iv), s.m9871getColor0d7_KjU(), false, null, $composer2, 0, 50);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.feed.FeedPageKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FeedPageKt.KindDot$lambda$33(s, size, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FeedCard(final FeedEntry e, final String timeLabel, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1604165257);
        ComposerKt.sourceInformation($composer2, "C(FeedCard)P(!1,5,3,2)221@10081L25,221@10058L48,222@10134L10,223@10209L1664,223@10149L1724:FeedPage.kt#7bb67r");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(e) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(timeLabel) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 131072 : 65536;
        }
        if ((74899 & $dirty) != 74898 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1604165257, $dirty, -1, "com.openminis.app.mibot.feed.FeedCard (FeedPage.kt:219)");
            }
            KindStyle s = kindStyle(e.getKind());
            Object[] objArr = {e.getId()};
            $composer2.startReplaceGroup(183487934);
            ComposerKt.sourceInformation($composer2, "CC(remember):FeedPage.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.mibot.feed.FeedPageKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FeedPageKt.FeedCard$lambda$35$lambda$34();
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            MutableState expanded$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv, $composer2, 48);
            long tint = MibotTokens.INSTANCE.m9818iconTintWaAFU9c($composer2, 6);
            MibotUiKt.MibotCard(null, function3, PaddingKt.m828PaddingValues0680j_4(Dp.m7946constructorimpl(14)), ComposableLambdaKt.rememberComposableLambda(1641637740, true, new AnonymousClass1(e, expanded$delegate, s, timeLabel, tint, function0, function1, function2), $composer2, 54), $composer2, (($dirty >> 12) & 112) | 3456, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.feed.FeedPageKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FeedPageKt.FeedCard$lambda$38(e, timeLabel, function0, function1, function2, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState FeedCard$lambda$35$lambda$34() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FeedCard$lambda$36(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FeedCard$lambda$37(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.feed.FeedPageKt$FeedCard$1, reason: invalid class name */
    /* JADX INFO: compiled from: FeedPage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ FeedEntry $e;
        final /* synthetic */ MutableState<Boolean> $expanded$delegate;
        final /* synthetic */ Function0<Unit> $onDelete;
        final /* synthetic */ Function0<Unit> $onDiscuss;
        final /* synthetic */ Function0<Unit> $onLike;
        final /* synthetic */ KindStyle $s;
        final /* synthetic */ String $timeLabel;
        final /* synthetic */ long $tint;

        AnonymousClass1(FeedEntry feedEntry, MutableState<Boolean> mutableState, KindStyle kindStyle, String str, long j, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2) {
            this.$e = feedEntry;
            this.$expanded$delegate = mutableState;
            this.$s = kindStyle;
            this.$timeLabel = str;
            this.$tint = j;
            this.$onLike = function0;
            this.$onDiscuss = function1;
            this.$onDelete = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
            String str;
            String str2;
            Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
            ComposerKt.sourceInformation($composer, "C224@10219L423,230@10651L29,231@10781L11,231@10689L114,244@11293L30,245@11332L535:FeedPage.kt#7bb67r");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1641637740, $changed, -1, "com.openminis.app.mibot.feed.FeedCard.<anonymous> (FeedPage.kt:224)");
            }
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            KindStyle kindStyle = this.$s;
            String str3 = this.$timeLabel;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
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
            int i2 = ((384 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 150698181, "C225@10285L14,226@10312L29,227@10359L13,227@10459L11,227@10354L166,228@10603L11,228@10533L99:FeedPage.kt#7bb67r");
            FeedPageKt.KindDot(kindStyle, 30, $composer, 48);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
            TextKt.m3225Text4IGK_g(LangKt.t(kindStyle.getZh(), kindStyle.getEn(), $composer, 0), RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131024);
            TextKt.m3225Text4IGK_g(str3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
            TextKt.m3225Text4IGK_g(this.$e.getTitle(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
            $composer.startReplaceGroup(1956793692);
            ComposerKt.sourceInformation($composer, "233@10851L29,238@11053L11,241@11235L24,234@10893L381");
            if (!StringsKt.isBlank(this.$e.getBody())) {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer, 6);
                String body = this.$e.getBody();
                long jM9824getBodyXSAIIZE = MibotType.INSTANCE.m9824getBodyXSAIIZE();
                long jM9825getBodyLineXSAIIZE = MibotType.INSTANCE.m9825getBodyLineXSAIIZE();
                long onSurface = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface();
                int i3 = FeedPageKt.FeedCard$lambda$36(this.$expanded$delegate) ? Integer.MAX_VALUE : 5;
                int iM7854getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
                Modifier.Companion companion = Modifier.INSTANCE;
                $composer.startReplaceGroup(1956806780);
                ComposerKt.sourceInformation($composer, "CC(remember):FeedPage.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$expanded$delegate);
                final MutableState<Boolean> mutableState = this.$expanded$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.mibot.feed.FeedPageKt$FeedCard$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FeedPageKt.AnonymousClass1.invoke$lambda$2$lambda$1(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                TextKt.m3225Text4IGK_g(body, ClickableKt.m300clickableoSLSa3U(companion, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), onSurface, jM9824getBodyXSAIIZE, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, jM9825getBodyLineXSAIIZE, iM7854getEllipsisgIe3tQ8, false, i3, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 54, 119792);
            }
            $composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            FeedEntry feedEntry = this.$e;
            long j = this.$tint;
            Function0<Unit> function0 = this.$onLike;
            Function0<Unit> function1 = this.$onDiscuss;
            Function0<Unit> function2 = this.$onDelete;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv2 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor2);
            } else {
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
            int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i5 = ((432 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u243 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 151855721, "C247@11515L121,248@11685L18,248@11649L82,249@11744L27,250@11813L17,250@11784L73:FeedPage.kt#7bb67r");
            long heart = feedEntry.getLiked() ? MibotTokens.INSTANCE.m9800getBrick0d7_KjU() : j;
            LineGlyph heart2 = LineIcons.INSTANCE.getHeart();
            if (feedEntry.getLiked()) {
                $composer.startReplaceGroup(-1657666413);
                ComposerKt.sourceInformation($composer, "247@11556L16");
                str = "已赞";
                str2 = "Liked";
            } else {
                $composer.startReplaceGroup(-1657665711);
                ComposerKt.sourceInformation($composer, "247@11578L14");
                str = "赞";
                str2 = "Like";
            }
            String strT = LangKt.t(str, str2, $composer, 54);
            $composer.endReplaceGroup();
            FeedPageKt.m9862ActionPillT042LqI(heart2, strT, heart, feedEntry.getLiked(), function0, $composer, 0, 0);
            FeedPageKt.m9862ActionPillT042LqI(LineIcons.INSTANCE.getMessageCircle(), LangKt.t("讨论", "Discuss", $composer, 54), j, false, function1, $composer, 0, 8);
            SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 0);
            FeedPageKt.m9862ActionPillT042LqI(LineIcons.INSTANCE.getTrash2(), LangKt.t("删除", "Delete", $composer, 54), j, false, function2, $composer, 0, 8);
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
        public static final Unit invoke$lambda$2$lambda$1(MutableState $expanded$delegate) {
            FeedPageKt.FeedCard$lambda$37($expanded$delegate, !FeedPageKt.FeedCard$lambda$36($expanded$delegate));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ActionPill-T042LqI, reason: not valid java name */
    public static final void m9862ActionPillT042LqI(final LineGlyph glyph, final String label, final long tint, boolean filled, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        boolean z;
        Function0<ComposeUiNode> function1;
        boolean filled2;
        Composer $composer2 = $composer.startRestartGroup(62908799);
        ComposerKt.sourceInformation($composer2, "C(ActionPill)P(1,2,4:c#ui.graphics.Color)257@12010L363:FeedPage.kt#7bb67r");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(glyph) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(tint) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            z = filled;
        } else if (($changed & 3072) == 0) {
            z = filled;
            $dirty |= $composer2.changed(z) ? 2048 : 1024;
        } else {
            z = filled;
        }
        if ((i & 16) != 0) {
            $dirty |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if (($dirty & 9363) != 9362 || !$composer2.getSkipping()) {
            boolean filled3 = i2 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(62908799, $dirty, -1, "com.openminis.app.mibot.feed.ActionPill (FeedPage.kt:256)");
            }
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(6));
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
            int i4 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1377100510, "C261@12207L57,262@12273L28,263@12310L57:FeedPage.kt#7bb67r");
            MibotIconsKt.m9782Glyph1WOgKVk(glyph, null, Dp.m7946constructorimpl(16), tint, filled3, null, $composer2, ($dirty & 14) | 384 | (($dirty << 3) & 7168) | (($dirty << 3) & 57344), 34);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
            TextKt.m3225Text4IGK_g(label, (Modifier) null, tint, MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty >> 3) & 14) | 3072 | ($dirty & 896), 0, 131058);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            filled2 = filled3;
        } else {
            $composer2.skipToGroupEnd();
            filled2 = z;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = filled2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.feed.FeedPageKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FeedPageKt.ActionPill_T042LqI$lambda$40(glyph, label, tint, z2, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
