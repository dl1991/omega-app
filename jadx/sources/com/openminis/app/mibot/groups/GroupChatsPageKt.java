package com.openminis.app.mibot.groups;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.OverscrollEffect;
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
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ModalBottomSheetProperties;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.mibot.cap.web.WebDownloads;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotControlsKt;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.glass.GlassTabBarKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GroupChatsPage.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes18.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0015\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\u0010\b\u001a)\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0011\u001a\u00020\n2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\u0013H\u0007¢\u0006\u0002\u0010\u0014\u001aO\u0010\u0015\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00192$\u0010\u001a\u001a \u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0001\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\n0\u001bH\u0007¢\u0006\u0002\u0010\u001d\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u001e²\u0006\u0010\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0001X\u008a\u0084\u0002²\u0006\u0010\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\"X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020$X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u001cX\u008a\u008e\u0002"}, d2 = {"GroupAvatarColors", "", "Landroidx/compose/ui/graphics/Color;", "getGroupAvatarColors", "()Ljava/util/List;", "avatarColorFor", "id", "", "(Ljava/lang/String;)J", "InitialAvatar", "", "name", "colorKey", "size", "Landroidx/compose/ui/unit/Dp;", "InitialAvatar-6a0pyJM", "(Ljava/lang/String;Ljava/lang/String;FLandroidx/compose/runtime/Composer;II)V", "GroupChatsPage", "onOpen", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "NewGroupSheet", "roster", "Lcom/openminis/app/data/model/SubAgentDefinition;", "onDismiss", "Lkotlin/Function0;", "onCreate", "Lkotlin/Function3;", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "groups", "Lcom/openminis/app/mibot/groups/GroupChat;", WebDownloads.RUNNING, "", "showNew", "", "rosterGen", "title", "rounds"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GroupChatsPageKt {
    private static final List<Color> GroupAvatarColors = CollectionsKt.listOf(new Color[]{Color.box-impl(MibotTokens.INSTANCE.getBrick-0d7_KjU()), Color.box-impl(MibotTokens.INSTANCE.getSky-0d7_KjU()), Color.box-impl(MibotTokens.INSTANCE.getGreen-0d7_KjU()), Color.box-impl(MibotTokens.INSTANCE.getPurple-0d7_KjU()), Color.box-impl(MibotTokens.INSTANCE.getAmber-0d7_KjU()), Color.box-impl(MibotTokens.INSTANCE.getTeal-0d7_KjU())});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupChatsPage$lambda$23(Function1 function1, int i, int i2, Composer composer, int i3) {
        GroupChatsPage(function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InitialAvatar_6a0pyJM$lambda$1(String str, String str2, float f, int i, int i2, Composer composer, int i3) {
        m38InitialAvatar6a0pyJM(str, str2, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NewGroupSheet$lambda$31(List list, Function0 function0, Function3 function3, int i, Composer composer, int i2) {
        NewGroupSheet(list, function0, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final List<Color> getGroupAvatarColors() {
        return GroupAvatarColors;
    }

    public static final long avatarColorFor(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return GroupAvatarColors.get((id.hashCode() & Integer.MAX_VALUE) % GroupAvatarColors.size()).unbox-impl();
    }

    /* JADX INFO: renamed from: InitialAvatar-6a0pyJM, reason: not valid java name */
    public static final void m38InitialAvatar6a0pyJM(final String name, final String colorKey, float size, Composer $composer, final int $changed, final int i) {
        float f;
        Function0 factory$iv$iv$iv;
        float size2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(colorKey, "colorKey");
        Composer $composer2 = $composer.startRestartGroup(1195501301);
        ComposerKt.sourceInformation($composer2, "C(InitialAvatar)P(1!,2:c#ui.unit.Dp)70@3337L254:GroupChatsPage.kt#2girbn");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(name) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(colorKey) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            f = size;
        } else if (($changed & 384) == 0) {
            f = size;
            $dirty |= $composer2.changed(f) ? 256 : 128;
        } else {
            f = size;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            size2 = f;
        } else {
            float size3 = i2 != 0 ? Dp.constructor-impl(32) : f;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1195501301, $dirty2, -1, "com.openminis.app.mibot.groups.InitialAvatar (GroupChatsPage.kt:69)");
            }
            Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, size3), RoundedCornerShapeKt.getCircleShape()), avatarColorFor(colorKey), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $i$f$Box = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Box & 896) | 6;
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -633419409, "C71@3464L121:GroupChatsPage.kt#2girbn");
            String upperCase = StringsKt.take(name, 1).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            TextKt.Text--4IGK_g(upperCase, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(0.42f * size3), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 196992, 0, 131026);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            size2 = size3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final float f2 = size2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.groups.GroupChatsPageKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return GroupChatsPageKt.InitialAvatar_6a0pyJM$lambda$1(name, colorKey, f2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void GroupChatsPage(Function1<? super String, Unit> function1, Composer composer, final int i, final int i2) {
        Function1<? super String, Unit> function2;
        Function1<? super String, Unit> function3;
        boolean z;
        Object obj;
        Composer composer2;
        final Function1<? super String, Unit> function4;
        final MutableState mutableState;
        Composer composerStartRestartGroup = composer.startRestartGroup(713132112);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(GroupChatsPage)80@3817L2,81@3850L7,82@3897L7,83@3921L34,84@3987L16,85@4042L16,86@4078L34,87@4134L33,88@4185L55,89@4260L70,90@4356L19,90@4335L40,92@4473L3155,92@4381L3247,156@7725L19,157@7769L236,154@7657L359:GroupChatsPage.kt#2girbn");
        int i3 = i;
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 |= 6;
            function2 = function1;
        } else if ((i & 6) == 0) {
            function2 = function1;
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 4 : 2;
        } else {
            function2 = function1;
        }
        int i5 = i3;
        if ((i5 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
            function4 = function2;
        } else {
            if (i4 != 0) {
                composerStartRestartGroup.startReplaceGroup(1769607854);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):GroupChatsPage.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Function1 function5 = new Function1() { // from class: com.openminis.app.mibot.groups.GroupChatsPageKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj2) {
                            return GroupChatsPageKt.GroupChatsPage$lambda$3$lambda$2((String) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function5);
                    objRememberedValue = function5;
                }
                composerStartRestartGroup.endReplaceGroup();
                function3 = (Function1) objRememberedValue;
            } else {
                function3 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(713132112, i5, -1, "com.openminis.app.mibot.groups.GroupChatsPage (GroupChatsPage.kt:80)");
            }
            CompositionLocal localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            CompositionLocal localGlassBottomInset = GlassTabBarKt.getLocalGlassBottomInset();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localGlassBottomInset);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            float f = ((Dp) objConsume2).unbox-impl();
            composerStartRestartGroup.startReplaceGroup(1769611214);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):GroupChatsPage.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                GroupChatStore groupChatStoreStore = GroupChats.INSTANCE.store(context);
                composerStartRestartGroup.updateRememberedValue(groupChatStoreStore);
                objRememberedValue2 = groupChatStoreStore;
            }
            final GroupChatStore groupChatStore = (GroupChatStore) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            final State stateCollectAsState = SnapshotStateKt.collectAsState(groupChatStore.getGroups(), (CoroutineContext) null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(GroupChats.INSTANCE.getRunning(), (CoroutineContext) null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1769616238);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):GroupChatsPage.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue3 = mutableStateMutableStateOf$default;
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1769618029);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):GroupChatsPage.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                z = false;
                MutableIntState mutableIntStateMutableIntStateOf = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(mutableIntStateMutableIntStateOf);
                objRememberedValue4 = mutableIntStateMutableIntStateOf;
            } else {
                z = false;
            }
            final MutableIntState mutableIntState = (MutableIntState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            int iGroupChatsPage$lambda$11 = GroupChatsPage$lambda$11(mutableIntState);
            boolean zGroupChatsPage$lambda$8 = GroupChatsPage$lambda$8(mutableState2);
            composerStartRestartGroup.startReplaceGroup(1769619683);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):GroupChatsPage.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(iGroupChatsPage$lambda$11) | composerStartRestartGroup.changed(zGroupChatsPage$lambda$8);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue5 == Composer.Companion.getEmpty()) {
                List<SubAgentDefinition> listRoster = GroupChats.INSTANCE.roster(context);
                composerStartRestartGroup.updateRememberedValue(listRoster);
                objRememberedValue5 = listRoster;
            }
            final List list = (List) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1769622098);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):GroupChatsPage.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(list);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue6 == Composer.Companion.getEmpty()) {
                List<SubAgentDefinition> list2 = list;
                int iCoerceAtLeast = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16);
                LinkedHashMap linkedHashMap = new LinkedHashMap(iCoerceAtLeast);
                for (SubAgentDefinition subAgentDefinition : list2) {
                    List list3 = list2;
                    Pair pair = TuplesKt.to(subAgentDefinition.getId(), subAgentDefinition.displayName(context));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    list2 = list3;
                    iCoerceAtLeast = iCoerceAtLeast;
                }
                composerStartRestartGroup.updateRememberedValue(linkedHashMap);
                obj = linkedHashMap;
            } else {
                obj = objRememberedValue6;
            }
            final Map map = (Map) obj;
            composerStartRestartGroup.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(1769625119);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):GroupChatsPage.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(groupChatStore);
            GroupChatsPageKt$GroupChatsPage$2$1 groupChatsPageKt$GroupChatsPage$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || groupChatsPageKt$GroupChatsPage$2$1RememberedValue == Composer.Companion.getEmpty()) {
                groupChatsPageKt$GroupChatsPage$2$1RememberedValue = new GroupChatsPageKt$GroupChatsPage$2$1(groupChatStore, null);
                composerStartRestartGroup.updateRememberedValue(groupChatsPageKt$GroupChatsPage$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) groupChatsPageKt$GroupChatsPage$2$1RememberedValue, composerStartRestartGroup, 6);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(f + Dp.constructor-impl(24)), 7, (Object) null);
            composerStartRestartGroup.startReplaceGroup(1769631999);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):GroupChatsPage.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(map) | ((i5 & 14) == 4 ? true : z) | composerStartRestartGroup.changed(stateCollectAsState2);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue7 == Composer.Companion.getEmpty()) {
                final Function1<? super String, Unit> function6 = function3;
                Function1 function7 = new Function1() { // from class: com.openminis.app.mibot.groups.GroupChatsPageKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj2) {
                        return GroupChatsPageKt.GroupChatsPage$lambda$18$lambda$17(list, mutableIntState, mutableState2, stateCollectAsState, map, function6, stateCollectAsState2, (LazyListScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function7);
                objRememberedValue7 = function7;
            }
            composerStartRestartGroup.endReplaceGroup();
            boolean z2 = z;
            Function1<? super String, Unit> function8 = function3;
            composer2 = composerStartRestartGroup;
            LazyDslKt.LazyColumn(modifierFillMaxSize$default, (LazyListState) null, paddingValues, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue7, composerStartRestartGroup, 6, 506);
            if (GroupChatsPage$lambda$8(mutableState2)) {
                composer2.startReplaceGroup(1769732927);
                ComposerKt.sourceInformation(composer2, "CC(remember):GroupChatsPage.kt#9igjgp");
                Object objRememberedValue8 = composer2.rememberedValue();
                if (objRememberedValue8 == Composer.Companion.getEmpty()) {
                    mutableState = mutableState2;
                    Function0 function0 = new Function0() { // from class: com.openminis.app.mibot.groups.GroupChatsPageKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return GroupChatsPageKt.GroupChatsPage$lambda$20$lambda$19(mutableState);
                        }
                    };
                    composer2.updateRememberedValue(function0);
                    objRememberedValue8 = function0;
                } else {
                    mutableState = mutableState2;
                }
                Function0 function9 = (Function0) objRememberedValue8;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1769734552);
                ComposerKt.sourceInformation(composer2, "CC(remember):GroupChatsPage.kt#9igjgp");
                boolean zChangedInstance3 = composer2.changedInstance(groupChatStore) | ((i5 & 14) == 4 ? true : z2);
                Object objRememberedValue9 = composer2.rememberedValue();
                if (zChangedInstance3 || objRememberedValue9 == Composer.Companion.getEmpty()) {
                    function4 = function8;
                    Function3 function10 = new Function3() { // from class: com.openminis.app.mibot.groups.GroupChatsPageKt$$ExternalSyntheticLambda5
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return GroupChatsPageKt.GroupChatsPage$lambda$22$lambda$21(groupChatStore, function4, mutableState, (String) obj2, (List) obj3, ((Integer) obj4).intValue());
                        }
                    };
                    composer2.updateRememberedValue(function10);
                    objRememberedValue9 = function10;
                } else {
                    function4 = function8;
                }
                composer2.endReplaceGroup();
                NewGroupSheet(list, function9, (Function3) objRememberedValue9, composer2, 48);
            } else {
                function4 = function8;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.groups.GroupChatsPageKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj2, Object obj3) {
                    return GroupChatsPageKt.GroupChatsPage$lambda$23(function4, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupChatsPage$lambda$3$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<GroupChat> GroupChatsPage$lambda$5(State<? extends List<GroupChat>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> GroupChatsPage$lambda$6(State<? extends Set<String>> state) {
        Object thisObj$iv = state.getValue();
        return (Set) thisObj$iv;
    }

    private static final boolean GroupChatsPage$lambda$8(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GroupChatsPage$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int GroupChatsPage$lambda$11(MutableIntState $rosterGen$delegate) {
        IntState $this$getValue$iv = (IntState) $rosterGen$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupChatsPage$lambda$18$lambda$17(List $roster, MutableIntState $rosterGen$delegate, MutableState $showNew$delegate, final State $groups$delegate, final Map $nameById, final Function1 $onOpen, final State $running$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableSingletons$GroupChatsPageKt.INSTANCE.m26getLambda1$app_githubDebug(), 3, (Object) null);
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1106555300, true, new GroupChatsPageKt$GroupChatsPage$3$1$1($roster, $rosterGen$delegate, $showNew$delegate)), 3, (Object) null);
        if (GroupChatsPage$lambda$5($groups$delegate).isEmpty()) {
            LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableSingletons$GroupChatsPageKt.INSTANCE.m28getLambda3$app_githubDebug(), 3, (Object) null);
        } else {
            LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-930190839, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.groups.GroupChatsPageKt$GroupChatsPage$3$1$2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                    Intrinsics.checkNotNullParameter($this$item, "$this$item");
                    ComposerKt.sourceInformation($composer, "C128@6444L27,128@6425L69,129@6531L20,130@6611L46,131@6684L914,131@6674L924:GroupChatsPage.kt#2girbn");
                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-930190839, $changed, -1, "com.openminis.app.mibot.groups.GroupChatsPage.<anonymous>.<anonymous>.<anonymous> (GroupChatsPage.kt:128)");
                        }
                        MibotUiKt.MibotSectionHeader(LangKt.t("我的群聊", "My group chats", $composer, 54) + ScheduledTaskDetailModel.CARD_SEPARATOR + GroupChatsPageKt.GroupChatsPage$lambda$5($groups$delegate).size(), (String) null, (Function0) null, $composer, 0, 6);
                        final String replyingLabel = LangKt.t("回复中", "Replying", $composer, 54);
                        Function2 replyingChip = ComposableLambdaKt.rememberComposableLambda(396330919, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.groups.GroupChatsPageKt$GroupChatsPage$3$1$2$replyingChip$1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed2) {
                                ComposerKt.sourceInformation($composer2, "C130@6613L42:GroupChatsPage.kt#2girbn");
                                if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                    $composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(396330919, $changed2, -1, "com.openminis.app.mibot.groups.GroupChatsPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupChatsPage.kt:130)");
                                }
                                MibotUiKt.StatusChip(replyingLabel, ChipKind.ACCENT, $composer2, 48);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer, 54);
                        MibotUiKt.MibotCard((Modifier) null, (Function0) null, (PaddingValues) null, ComposableLambdaKt.rememberComposableLambda(457028870, true, new AnonymousClass1($groups$delegate, $nameById, $onOpen, replyingChip, $running$delegate), $composer, 54), $composer, 3072, 7);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.mibot.groups.GroupChatsPageKt$GroupChatsPage$3$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: GroupChatsPage.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ State<List<GroupChat>> $groups$delegate;
                    final /* synthetic */ Map<String, String> $nameById;
                    final /* synthetic */ Function1<String, Unit> $onOpen;
                    final /* synthetic */ Function2<Composer, Integer, Unit> $replyingChip;
                    final /* synthetic */ State<Set<String>> $running$delegate;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(State<? extends List<GroupChat>> state, Map<String, String> map, Function1<? super String, Unit> function1, Function2<? super Composer, ? super Integer, Unit> function2, State<? extends Set<String>> state2) {
                        this.$groups$delegate = state;
                        this.$nameById = map;
                        this.$onOpen = function1;
                        this.$replyingChip = function2;
                        this.$running$delegate = state2;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$MibotCard, Composer $composer, int $changed) {
                        Function0 factory$iv$iv$iv;
                        Function0 factory$iv$iv$iv2;
                        Composer composer = $composer;
                        Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation(composer, "C*134@6841L717:GroupChatsPage.kt#2girbn");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(457028870, $changed, -1, "com.openminis.app.mibot.groups.GroupChatsPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupChatsPage.kt:132)");
                            }
                            Iterable $this$forEachIndexed$iv = GroupChatsPageKt.GroupChatsPage$lambda$5(this.$groups$delegate);
                            Map<String, String> map = this.$nameById;
                            final Function1<String, Unit> function1 = this.$onOpen;
                            Function2<Composer, Integer, Unit> function2 = this.$replyingChip;
                            State<List<GroupChat>> state = this.$groups$delegate;
                            State<Set<String>> state2 = this.$running$delegate;
                            int $i$f$forEachIndexed = 0;
                            int index$iv = 0;
                            Iterator it = $this$forEachIndexed$iv.iterator();
                            while (it.hasNext()) {
                                Object item$iv = it.next();
                                int index$iv2 = index$iv + 1;
                                if (index$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final GroupChat g = (GroupChat) item$iv;
                                Iterable $this$map$iv = g.getMemberBotIds();
                                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                for (Object item$iv$iv : $this$map$iv) {
                                    Iterable $this$map$iv2 = $this$map$iv;
                                    String it2 = (String) item$iv$iv;
                                    String str = map.get(it2);
                                    if (str == null) {
                                        str = "?";
                                    }
                                    String it3 = str;
                                    destination$iv$iv.add(it3);
                                    $this$map$iv = $this$map$iv2;
                                }
                                List names = (List) destination$iv$iv;
                                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                                Map<String, String> map2 = map;
                                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Modifier modifier$iv = Modifier.Companion;
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                Function2<Composer, Integer, Unit> function3 = function2;
                                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                int $changed$iv$iv = (384 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(composer, modifier$iv);
                                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                                Iterator it4 = it;
                                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer.startReusableNode();
                                if ($composer.getInserting()) {
                                    factory$iv$iv$iv = factory$iv$iv$iv3;
                                    composer.createNode(factory$iv$iv$iv);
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
                                int i = ($changed$iv$iv$iv >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                int i2 = ((384 >> 6) & 112) | 6;
                                RowScope $this$invoke_u24lambda_u245_u24lambda_u244 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer, 1636950300, "C135@6923L29,136@6981L35,137@7045L487:GroupChatsPage.kt#2girbn");
                                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer, 6);
                                GroupChatsPageKt.m38InitialAvatar6a0pyJM(g.getTitle(), g.getId(), Dp.constructor-impl(36), $composer, 384, 0);
                                Modifier modifier$iv$iv = RowScope.weight$default($this$invoke_u24lambda_u245_u24lambda_u244, Modifier.Companion, 1.0f, false, 2, (Object) null);
                                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                int $changed$iv$iv2 = (0 << 3) & 112;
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
                                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                                int i4 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, -248235056, "C141@7287L16,138@7104L398:GroupChatsPage.kt#2girbn");
                                String title = g.getTitle();
                                String strJoinToString$default = CollectionsKt.joinToString$default(names, ScheduledTaskDetailModel.CARD_SEPARATOR, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                                $composer.startReplaceGroup(1654565877);
                                ComposerKt.sourceInformation($composer, "CC(remember):GroupChatsPage.kt#9igjgp");
                                boolean invalid$iv = $composer.changed(function1) | $composer.changedInstance(g);
                                Object value$iv = $composer.rememberedValue();
                                if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                                    value$iv = 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0381: CONSTRUCTOR (r0v16 'value$iv' java.lang.Object) = 
                                          (r6v0 'function1' kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> A[DONT_INLINE])
                                          (r15v1 'g' com.openminis.app.mibot.groups.GroupChat A[D('g' com.openminis.app.mibot.groups.GroupChat), DONT_INLINE])
                                         A[MD:(kotlin.jvm.functions.Function1, com.openminis.app.mibot.groups.GroupChat):void (m)] call: com.openminis.app.mibot.groups.GroupChatsPageKt$GroupChatsPage$3$1$2$1$$ExternalSyntheticLambda0.<init>(kotlin.jvm.functions.Function1, com.openminis.app.mibot.groups.GroupChat):void type: CONSTRUCTOR in method: com.openminis.app.mibot.groups.GroupChatsPageKt$GroupChatsPage$3$1$2.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: /tmp/omega108dex/classes18.dex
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
                                        	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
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
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.mibot.groups.GroupChatsPageKt$GroupChatsPage$3$1$2$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 35 more
                                        */
                                    /*
                                        Method dump skipped, instruction units count: 1047
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.groups.GroupChatsPageKt$GroupChatsPage$3$1$2.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(Function1 $onOpen, GroupChat $g) {
                                    $onOpen.invoke($g.getId());
                                    return Unit.INSTANCE;
                                }
                            }
                        }), 3, (Object) null);
                    }
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit GroupChatsPage$lambda$20$lambda$19(MutableState $showNew$delegate) {
                    GroupChatsPage$lambda$9($showNew$delegate, false);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit GroupChatsPage$lambda$22$lambda$21(GroupChatStore $store, Function1 $onOpen, MutableState $showNew$delegate, String title, List ids, int rounds) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(ids, "ids");
                    GroupChat g = GroupChatStore.create$default($store, title, ids, 0L, 4, null);
                    if (rounds != g.getMaxRounds()) {
                        $store.updateGroup(g.copy((111 & 1) != 0 ? g.id : null, (111 & 2) != 0 ? g.title : null, (111 & 4) != 0 ? g.memberBotIds : null, (111 & 8) != 0 ? g.createdAt : 0L, (111 & 16) != 0 ? g.updatedAt : 0L, (111 & 32) != 0 ? g.maxRounds : rounds, (111 & 64) != 0 ? g.tokenBudget : 0));
                    }
                    GroupChatsPage$lambda$9($showNew$delegate, false);
                    $onOpen.invoke(g.getId());
                    return Unit.INSTANCE;
                }

                public static final void NewGroupSheet(final List<SubAgentDefinition> list, Function0<Unit> function0, Function3<? super String, ? super List<String>, ? super Integer, Unit> function3, Composer $composer, int $changed) {
                    Composer $composer2;
                    final Function3<? super String, ? super List<String>, ? super Integer, Unit> function4;
                    final int i;
                    final Function0<Unit> function1;
                    Intrinsics.checkNotNullParameter(list, "roster");
                    Intrinsics.checkNotNullParameter(function0, "onDismiss");
                    Intrinsics.checkNotNullParameter(function3, "onCreate");
                    Composer $composer3 = $composer.startRestartGroup(-823428117);
                    ComposerKt.sourceInformation($composer3, "C(NewGroupSheet)P(2,1)171@8291L7,172@8316L41,173@8375L31,174@8425L60,175@8502L59,176@8633L3608,176@8566L3675:GroupChatsPage.kt#2girbn");
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer3.changedInstance(list) ? 4 : 2;
                    }
                    if (($changed & 48) == 0) {
                        $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
                    }
                    if (($changed & 384) == 0) {
                        $dirty |= $composer3.changedInstance(function3) ? 256 : 128;
                    }
                    int $dirty2 = $dirty;
                    if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-823428117, $dirty2, -1, "com.openminis.app.mibot.groups.NewGroupSheet (GroupChatsPage.kt:170)");
                        }
                        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume = $composer3.consume(this_$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        Context ctx = (Context) objConsume;
                        $composer3.startReplaceGroup(-354603864);
                        ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatsPage.kt#9igjgp");
                        Object it$iv = $composer3.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = SnapshotStateKt.mutableStateListOf();
                            $composer3.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        SnapshotStateList picked = (SnapshotStateList) it$iv;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-354601986);
                        ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatsPage.kt#9igjgp");
                        Object it$iv2 = $composer3.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer3.updateRememberedValue(value$iv2);
                            it$iv2 = value$iv2;
                        }
                        MutableState title$delegate = (MutableState) it$iv2;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-354600357);
                        ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatsPage.kt#9igjgp");
                        Object it$iv3 = $composer3.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv3 = SnapshotIntStateKt.mutableIntStateOf(3);
                            $composer3.updateRememberedValue(value$iv3);
                            it$iv3 = value$iv3;
                        }
                        MutableIntState rounds$delegate = (MutableIntState) it$iv3;
                        $composer3.endReplaceGroup();
                        SheetState sheet = ModalBottomSheetKt.rememberModalBottomSheetState(true, (Function1) null, $composer3, 6, 2);
                        $composer2 = $composer3;
                        function4 = function3;
                        i = $changed;
                        function1 = function0;
                        ModalBottomSheetKt.ModalBottomSheet-dYc4hso(function0, (Modifier) null, sheet, 0.0f, (Shape) null, 0L, 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(804203080, true, new AnonymousClass1(picked, title$delegate, list, ctx, rounds$delegate, function0, function3), $composer3, 54), $composer2, ($dirty2 >> 3) & 14, 384, 4090);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        $composer3.skipToGroupEnd();
                        function1 = function0;
                        $composer2 = $composer3;
                        function4 = function3;
                        i = $changed;
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.groups.GroupChatsPageKt$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj, Object obj2) {
                                return GroupChatsPageKt.NewGroupSheet$lambda$31(list, function1, function4, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final String NewGroupSheet$lambda$26(MutableState<String> mutableState) {
                    State $this$getValue$iv = (State) mutableState;
                    return (String) $this$getValue$iv.getValue();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void NewGroupSheet$lambda$27(MutableState<String> mutableState, String str) {
                    mutableState.setValue(str);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final int NewGroupSheet$lambda$29(MutableIntState $rounds$delegate) {
                    IntState $this$getValue$iv = (IntState) $rounds$delegate;
                    return $this$getValue$iv.getIntValue();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void NewGroupSheet$lambda$30(MutableIntState $rounds$delegate, int i) {
                    $rounds$delegate.setIntValue(i);
                }

                /* JADX INFO: renamed from: com.openminis.app.mibot.groups.GroupChatsPageKt$NewGroupSheet$1, reason: invalid class name */
                /* JADX INFO: compiled from: GroupChatsPage.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $ctx;
                    final /* synthetic */ Function3<String, List<String>, Integer, Unit> $onCreate;
                    final /* synthetic */ Function0<Unit> $onDismiss;
                    final /* synthetic */ SnapshotStateList<String> $picked;
                    final /* synthetic */ List<SubAgentDefinition> $roster;
                    final /* synthetic */ MutableIntState $rounds$delegate;
                    final /* synthetic */ MutableState<String> $title$delegate;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(SnapshotStateList<String> snapshotStateList, MutableState<String> mutableState, List<SubAgentDefinition> list, Context context, MutableIntState mutableIntState, Function0<Unit> function0, Function3<? super String, ? super List<String>, ? super Integer, Unit> function3) {
                        this.$picked = snapshotStateList;
                        this.$title$delegate = mutableState;
                        this.$roster = list;
                        this.$ctx = context;
                        this.$rounds$delegate = mutableIntState;
                        this.$onDismiss = function0;
                        this.$onCreate = function3;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:114:0x083e  */
                    /* JADX WARN: Code duplicated, block: B:115:0x0841  */
                    /* JADX WARN: Code duplicated, block: B:126:0x08f9  */
                    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
                    public final void invoke(ColumnScope $this$ModalBottomSheet, Composer $composer, int $changed) {
                        Function0 factory$iv$iv$iv;
                        Function0 factory$iv$iv$iv2;
                        Function0 factory$iv$iv$iv3;
                        Function0 factory$iv$iv$iv4;
                        CompositionLocalMap localMap$iv$iv;
                        boolean z;
                        boolean invalid$iv;
                        Object it$iv;
                        int $i$f$mapNotNull;
                        Object element$iv;
                        Intrinsics.checkNotNullParameter($this$ModalBottomSheet, "$this$ModalBottomSheet");
                        ComposerKt.sourceInformation($composer, "C177@8713L21,177@8643L3592:GroupChatsPage.kt#2girbn");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(804203080, $changed, -1, "com.openminis.app.mibot.groups.NewGroupSheet.<anonymous> (GroupChatsPage.kt:177)");
                        }
                        Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(ScrollKt.verticalScroll$default(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null)), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(16), 7, (Object) null);
                        final Iterable iterable = this.$picked;
                        final MutableState<String> mutableState = this.$title$delegate;
                        final List<SubAgentDefinition> list = this.$roster;
                        final Context context = this.$ctx;
                        final MutableIntState mutableIntState = this.$rounds$delegate;
                        Function0<Unit> function0 = this.$onDismiss;
                        final Function3<String, List<String>, Integer, Unit> function3 = this.$onCreate;
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                        Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
                        ComposerKt.sourceInformationMarkerStart($composer, 1215420172, "C179@8797L27,178@8775L235,184@9023L454,193@9509L44,193@9490L86,194@9599L1153,194@9589L1163,212@10784L35,212@10765L55,213@10833L344,221@11204L294,221@11190L309,225@11512L713:GroupChatsPage.kt#2girbn");
                        TextKt.Text--4IGK_g(LangKt.t("新建群聊", "New group chat", $composer, 54), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(20), Dp.constructor-impl(8)), 0L, MibotType.INSTANCE.getTitle-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199728, 0, 131028);
                        Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16), 0.0f, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv2 = (6 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                        Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                        ComposerKt.sourceInformationMarkerStart($composer, -610603477, "C187@9166L23,188@9219L16,185@9083L380:GroupChatsPage.kt#2girbn");
                        String strNewGroupSheet$lambda$26 = GroupChatsPageKt.NewGroupSheet$lambda$26(mutableState);
                        $composer.startReplaceGroup(-1682262573);
                        ComposerKt.sourceInformation($composer, "CC(remember):GroupChatsPage.kt#9igjgp");
                        Object value$iv = $composer.rememberedValue();
                        if (value$iv == Composer.Companion.getEmpty()) {
                            value$iv = new Function1() { // from class: com.openminis.app.mibot.groups.GroupChatsPageKt$NewGroupSheet$1$$ExternalSyntheticLambda0
                                public final Object invoke(Object obj) {
                                    return GroupChatsPageKt.AnonymousClass1.invoke$lambda$16$lambda$5$lambda$1$lambda$0(mutableState, (String) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        }
                        Function1 function1 = (Function1) value$iv;
                        $composer.endReplaceGroup();
                        String strT = LangKt.t("群名", "Title", $composer, 54);
                        $composer.startReplaceGroup(-1682255219);
                        ComposerKt.sourceInformation($composer, "*190@9405L37");
                        Iterable $this$mapNotNull$iv = iterable;
                        int $i$f$mapNotNull2 = 0;
                        Collection destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                            String id = (String) element$iv$iv$iv;
                            List<SubAgentDefinition> $this$firstOrNull$iv = list;
                            Iterator it = $this$firstOrNull$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    $i$f$mapNotNull = $i$f$mapNotNull2;
                                    element$iv = null;
                                    break;
                                }
                                element$iv = it.next();
                                SubAgentDefinition it2 = (SubAgentDefinition) element$iv;
                                $i$f$mapNotNull = $i$f$mapNotNull2;
                                if (Intrinsics.areEqual(it2.getId(), id)) {
                                    break;
                                } else {
                                    $i$f$mapNotNull2 = $i$f$mapNotNull;
                                }
                            }
                            SubAgentDefinition subAgentDefinition = (SubAgentDefinition) element$iv;
                            String strDisplayName = subAgentDefinition != null ? subAgentDefinition.displayName(context) : null;
                            if (strDisplayName != null) {
                                destination$iv$iv.add(strDisplayName);
                            }
                            $this$mapNotNull$iv = $this$mapNotNull$iv2;
                            $i$f$mapNotNull2 = $i$f$mapNotNull;
                        }
                        String strJoinToString$default = CollectionsKt.joinToString$default((List) destination$iv$iv, "、", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                        if (StringsKt.isBlank(strJoinToString$default)) {
                            strJoinToString$default = LangKt.t("例如：产品评审小组", "e.g. Product review", $composer, 54);
                        }
                        $composer.endReplaceGroup();
                        MibotControlsKt.GlassField-llUQ5bY(strNewGroupSheet$lambda$26, function1, strT, (Modifier) null, strJoinToString$default, false, false, 0, 0, (String) null, $composer, 48, 1000);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        MibotUiKt.MibotSectionHeader(LangKt.t("选择 Bot（至少 2 个）", "Pick bots (2 or more)", $composer, 54) + ScheduledTaskDetailModel.CARD_SEPARATOR + iterable.size(), (String) null, (Function0) null, $composer, 0, 6);
                        MibotUiKt.MibotCard((Modifier) null, (Function0) null, (PaddingValues) null, ComposableLambdaKt.rememberComposableLambda(2003196661, true, new GroupChatsPageKt$NewGroupSheet$1$1$2(list, iterable, context), $composer, 54), $composer, 3072, 7);
                        MibotUiKt.MibotSectionHeader(LangKt.t("每轮最多回复", "Max replies per turn", $composer, 54), (String) null, (Function0) null, $composer, 0, 6);
                        Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv3 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                        Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i6 = ((54 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u2416_u24lambda_u249 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, -608701813, "C:GroupChatsPage.kt#2girbn");
                        $composer.startReplaceGroup(-1682203311);
                        ComposerKt.sourceInformation($composer, "*218@11077L14,218@11049L96");
                        Iterable $this$forEach$iv = new IntRange(1, 5);
                        int $i$f$forEach = 0;
                        IntIterator it3 = $this$forEach$iv.iterator();
                        while (it3.hasNext()) {
                            final int element$iv2 = it3.nextInt();
                            String strValueOf = String.valueOf(element$iv2);
                            Iterable $this$forEach$iv2 = $this$forEach$iv;
                            int $i$f$forEach2 = $i$f$forEach;
                            boolean z2 = GroupChatsPageKt.NewGroupSheet$lambda$29(mutableIntState) != element$iv2;
                            Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u2416_u24lambda_u249, Modifier.Companion, 1.0f, false, 2, (Object) null);
                            $composer.startReplaceGroup(471780521);
                            ComposerKt.sourceInformation($composer, "CC(remember):GroupChatsPage.kt#9igjgp");
                            boolean invalid$iv2 = $composer.changed(element$iv2);
                            Modifier materialized$iv$iv4 = materialized$iv$iv3;
                            Object it$iv2 = $composer.rememberedValue();
                            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.groups.GroupChatsPageKt$NewGroupSheet$1$$ExternalSyntheticLambda1
                                    public final Object invoke() {
                                        return GroupChatsPageKt.AnonymousClass1.invoke$lambda$16$lambda$9$lambda$8$lambda$7$lambda$6(element$iv2, mutableIntState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer.endReplaceGroup();
                            MibotUiKt.MibotButton(strValueOf, (Function0) it$iv2, modifierWeight$default, false, z2, false, $composer, 0, 40);
                            materialized$iv$iv3 = materialized$iv$iv4;
                            $this$forEach$iv = $this$forEach$iv2;
                            $i$f$forEach = $i$f$forEach2;
                        }
                        $composer.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        MibotUiKt.MibotFootnote(LangKt.t("你发一条消息后，被 @ 的 Bot 先回答；没人被 @ 时按相关度挑选发言者。每轮有回复条数和 token 预算上限，随时可以停止。", "After you send, @-mentioned bots answer first; otherwise speakers are picked by relevance. Each turn is capped by reply count and a token budget, and you can stop any time.", $composer, 54), $composer, 0);
                        Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(8));
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv4 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
                        Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            factory$iv$iv$iv4 = factory$iv$iv$iv8;
                            $composer.createNode(factory$iv$iv$iv4);
                        } else {
                            factory$iv$iv$iv4 = factory$iv$iv$iv8;
                            $composer.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                            localMap$iv$iv = localMap$iv$iv5;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                            int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i8 = ((54 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u2416_u24lambda_u2415 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, -608044675, "C226@11669L17,226@11657L97,228@11804L17,231@11953L239,227@11771L440:GroupChatsPage.kt#2girbn");
                            MibotUiKt.MibotButton(LangKt.t("取消", "Cancel", $composer, 54), function0, RowScope.weight$default($this$invoke_u24lambda_u2416_u24lambda_u2415, Modifier.Companion, 1.0f, false, 2, (Object) null), false, true, false, $composer, 24576, 40);
                            String strT2 = LangKt.t("创建", "Create", $composer, 54);
                            if (iterable.size() >= 2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            Modifier modifierWeight$default2 = RowScope.weight$default($this$invoke_u24lambda_u2416_u24lambda_u2415, Modifier.Companion, 1.0f, false, 2, (Object) null);
                            $composer.startReplaceGroup(-1682173173);
                            ComposerKt.sourceInformation($composer, "CC(remember):GroupChatsPage.kt#9igjgp");
                            invalid$iv = $composer.changedInstance(list) | $composer.changedInstance(context) | $composer.changed(function3);
                            it$iv = $composer.rememberedValue();
                            if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv3 = new Function0() { // from class: com.openminis.app.mibot.groups.GroupChatsPageKt$NewGroupSheet$1$$ExternalSyntheticLambda2
                                    public final Object invoke() {
                                        return GroupChatsPageKt.AnonymousClass1.invoke$lambda$16$lambda$15$lambda$14$lambda$13(iterable, function3, list, context, mutableState, mutableIntState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv3);
                                it$iv = value$iv3;
                            }
                            $composer.endReplaceGroup();
                            MibotUiKt.MibotButton(strT2, (Function0) it$iv, modifierWeight$default2, z, false, false, $composer, 0, 48);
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
                        localMap$iv$iv = localMap$iv$iv5;
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv4);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                        int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i10 = ((54 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u2416_u24lambda_u2416 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, -608044675, "C226@11669L17,226@11657L97,228@11804L17,231@11953L239,227@11771L440:GroupChatsPage.kt#2girbn");
                        MibotUiKt.MibotButton(LangKt.t("取消", "Cancel", $composer, 54), function0, RowScope.weight$default($this$invoke_u24lambda_u2416_u24lambda_u2416, Modifier.Companion, 1.0f, false, 2, (Object) null), false, true, false, $composer, 24576, 40);
                        String strT3 = LangKt.t("创建", "Create", $composer, 54);
                        if (iterable.size() >= 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Modifier modifierWeight$default3 = RowScope.weight$default($this$invoke_u24lambda_u2416_u24lambda_u2416, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        $composer.startReplaceGroup(-1682173173);
                        ComposerKt.sourceInformation($composer, "CC(remember):GroupChatsPage.kt#9igjgp");
                        invalid$iv = $composer.changedInstance(list) | $composer.changedInstance(context) | $composer.changed(function3);
                        it$iv = $composer.rememberedValue();
                        if (!invalid$iv) {
                        }
                        Object value$iv4 = new Function0() { // from class: com.openminis.app.mibot.groups.GroupChatsPageKt$NewGroupSheet$1$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return GroupChatsPageKt.AnonymousClass1.invoke$lambda$16$lambda$15$lambda$14$lambda$13(iterable, function3, list, context, mutableState, mutableIntState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv4);
                        it$iv = value$iv4;
                        $composer.endReplaceGroup();
                        MibotUiKt.MibotButton(strT3, (Function0) it$iv, modifierWeight$default3, z, false, false, $composer, 0, 48);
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
                    public static final Unit invoke$lambda$16$lambda$5$lambda$1$lambda$0(MutableState $title$delegate, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        GroupChatsPageKt.NewGroupSheet$lambda$27($title$delegate, StringsKt.take(it, 60));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$16$lambda$9$lambda$8$lambda$7$lambda$6(int $n, MutableIntState $rounds$delegate) {
                        GroupChatsPageKt.NewGroupSheet$lambda$30($rounds$delegate, $n);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$16$lambda$15$lambda$14$lambda$13(SnapshotStateList $picked, Function3 $onCreate, List $roster, Context $ctx, MutableState $title$delegate, MutableIntState $rounds$delegate) {
                        String strDisplayName;
                        Iterable $this$mapNotNull$iv;
                        Object element$iv;
                        Iterable $this$mapNotNull$iv2 = (Iterable) $picked;
                        Collection destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv$iv : $this$mapNotNull$iv2) {
                            String id = (String) element$iv$iv$iv;
                            List $this$firstOrNull$iv = $roster;
                            Iterator it = $this$firstOrNull$iv.iterator();
                            while (true) {
                                strDisplayName = null;
                                if (!it.hasNext()) {
                                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                                    element$iv = null;
                                    break;
                                }
                                element$iv = it.next();
                                SubAgentDefinition it2 = (SubAgentDefinition) element$iv;
                                $this$mapNotNull$iv = $this$mapNotNull$iv2;
                                if (Intrinsics.areEqual(it2.getId(), id)) {
                                    break;
                                }
                                $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                            }
                            SubAgentDefinition subAgentDefinition = (SubAgentDefinition) element$iv;
                            if (subAgentDefinition != null) {
                                strDisplayName = subAgentDefinition.displayName($ctx);
                            }
                            if (strDisplayName != null) {
                                destination$iv$iv.add(strDisplayName);
                            }
                            $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                        }
                        String auto = CollectionsKt.joinToString$default((List) destination$iv$iv, "、", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                        String strNewGroupSheet$lambda$26 = GroupChatsPageKt.NewGroupSheet$lambda$26($title$delegate);
                        if (StringsKt.isBlank(strNewGroupSheet$lambda$26)) {
                            strNewGroupSheet$lambda$26 = auto;
                        }
                        $onCreate.invoke(strNewGroupSheet$lambda$26, $picked.toList(), Integer.valueOf(GroupChatsPageKt.NewGroupSheet$lambda$29($rounds$delegate)));
                        return Unit.INSTANCE;
                    }
                }
            }
