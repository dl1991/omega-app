package com.openminis.app.ui.glass;

import android.content.Context;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.DrawerState;
import androidx.compose.material3.DrawerValue;
import androidx.compose.material3.NavigationDrawerKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.PopUpToBuilder;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.mibot.groups.GroupChat;
import com.openminis.app.mibot.groups.GroupChatStore;
import com.openminis.app.mibot.groups.GroupChats;
import com.openminis.app.mibot.groups.GroupRoutes;
import com.openminis.app.ui.navigation.Routes;
import dev.chrisbanes.haze.HazeKt;
import dev.chrisbanes.haze.HazeState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: GlassNavigation.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes19.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u001aK\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2,\u0010\f\u001a(\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00040\r¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0002\u0010\u0013¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\u0010\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u008a\u0084\u0002²\u0006\u0010\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0018X\u008a\u0084\u0002"}, d2 = {"glassEnabled", "", "(Landroidx/compose/runtime/Composer;I)Z", "navigateToGlassTab", "", "Landroidx/navigation/NavHostController;", "tab", "Lcom/openminis/app/ui/glass/GlassTab;", "GlassDrawerHost", "navController", "chatRepository", "Lcom/openminis/app/data/repository/ChatRepository;", "content", "Lkotlin/Function1;", "Lkotlin/Function0;", "Lkotlin/ParameterName;", "name", "openDrawer", "Landroidx/compose/runtime/Composable;", "(Landroidx/navigation/NavHostController;Lcom/openminis/app/data/repository/ChatRepository;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "s", "Lcom/openminis/app/ui/glass/GlassSettings;", "sessions", "", "Lcom/openminis/app/data/db/ChatSessionEntity;", "groups", "Lcom/openminis/app/mibot/groups/GroupChat;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GlassNavigationKt {

    /* JADX INFO: compiled from: GlassNavigation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GlassTab.values().length];
            try {
                iArr[GlassTab.CHATS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[GlassTab.FEED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[GlassTab.IDEAS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[GlassTab.GROUPS.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[GlassTab.SETTINGS.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassDrawerHost$lambda$14(NavHostController navHostController, ChatRepository chatRepository, Function3 function3, int i, Composer composer, int i2) {
        GlassDrawerHost(navHostController, chatRepository, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final boolean glassEnabled(Composer $composer, int $changed) {
        $composer.startReplaceGroup(-778435523);
        ComposerKt.sourceInformation($composer, "C(glassEnabled)36@1417L7,37@1438L46,37@1485L16:GlassNavigation.kt#ffyv6g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-778435523, $changed, -1, "com.openminis.app.ui.glass.glassEnabled (GlassNavigation.kt:35)");
        }
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context context = (Context) objConsume;
        $composer.startReplaceGroup(2060195369);
        ComposerKt.sourceInformation($composer, "CC(remember):GlassNavigation.kt#9igjgp");
        boolean invalid$iv = $composer.changed(context);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = GlassPrefs.INSTANCE.flow(context);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        State s$delegate = SnapshotStateKt.collectAsState((StateFlow) it$iv, (CoroutineContext) null, $composer, 0, 1);
        boolean enabled = glassEnabled$lambda$1(s$delegate).getEnabled();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return enabled;
    }

    private static final GlassSettings glassEnabled$lambda$1(State<GlassSettings> state) {
        Object thisObj$iv = state.getValue();
        return (GlassSettings) thisObj$iv;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void navigateToGlassTab(NavHostController $this$navigateToGlassTab, GlassTab tab) throws NoWhenBranchMatchedException {
        String route;
        Intrinsics.checkNotNullParameter($this$navigateToGlassTab, "<this>");
        Intrinsics.checkNotNullParameter(tab, "tab");
        switch (WhenMappings.$EnumSwitchMapping$0[tab.ordinal()]) {
            case 1:
                route = "sessions";
                break;
            case 2:
                route = GlassRoutes.FEED;
                break;
            case 3:
                route = GlassRoutes.IDEAS;
                break;
            case 4:
                route = GlassRoutes.GROUPS;
                break;
            case 5:
                route = "settings";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        NavDestination currentDestination = $this$navigateToGlassTab.getCurrentDestination();
        if (Intrinsics.areEqual(currentDestination != null ? currentDestination.getRoute() : null, route)) {
            return;
        }
        if (tab == GlassTab.CHATS) {
            NavDestination currentDestination2 = $this$navigateToGlassTab.getCurrentDestination();
            if (Intrinsics.areEqual(currentDestination2 != null ? currentDestination2.getRoute() : null, "chat/{sessionId}")) {
                return;
            }
            BuildersKt.launch$default(GlassChatTarget.INSTANCE.getScope$app_githubDebug(), (CoroutineContext) null, (CoroutineStart) null, new C00061($this$navigateToGlassTab, null), 3, (Object) null);
            return;
        }
        $this$navigateToGlassTab.navigate(route, new Function1() { // from class: com.openminis.app.ui.glass.GlassNavigationKt$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return GlassNavigationKt.navigateToGlassTab$lambda$3((NavOptionsBuilder) obj);
            }
        });
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.glass.GlassNavigationKt$navigateToGlassTab$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GlassNavigation.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.glass.GlassNavigationKt$navigateToGlassTab$1", f = "GlassNavigation.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
    static final class C00061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ NavHostController $nav;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00061(NavHostController navHostController, Continuation<? super C00061> continuation) {
            super(2, continuation);
            this.$nav = navHostController;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00061(this.$nav, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objResolve = GlassChatTarget.INSTANCE.resolve(this.$nav.getContext(), (Continuation) this);
                    if (objResolve == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objResolve;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String target = (String) $result;
            if (target == null) {
                if (!NavController.popBackStack$default(this.$nav, "sessions", false, false, 4, (Object) null)) {
                    this.$nav.navigate("sessions", new Function1() { // from class: com.openminis.app.ui.glass.GlassNavigationKt$navigateToGlassTab$1$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return GlassNavigationKt.C00061.invokeSuspend$lambda$0((NavOptionsBuilder) obj);
                        }
                    });
                }
            } else {
                this.$nav.navigate(Routes.INSTANCE.chat(target), new Function1() { // from class: com.openminis.app.ui.glass.GlassNavigationKt$navigateToGlassTab$1$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return GlassNavigationKt.C00061.invokeSuspend$lambda$2((NavOptionsBuilder) obj);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(NavOptionsBuilder $this$navigate) {
            $this$navigate.setLaunchSingleTop(true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(NavOptionsBuilder $this$navigate) {
            $this$navigate.popUpTo("omega_home", new Function1() { // from class: com.openminis.app.ui.glass.GlassNavigationKt$navigateToGlassTab$1$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return GlassNavigationKt.C00061.invokeSuspend$lambda$2$lambda$1((PopUpToBuilder) obj);
                }
            });
            $this$navigate.setLaunchSingleTop(true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2$lambda$1(PopUpToBuilder $this$popUpTo) {
            $this$popUpTo.setInclusive(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateToGlassTab$lambda$3(NavOptionsBuilder $this$navigate) {
        Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
        $this$navigate.popUpTo("omega_home", new Function1() { // from class: com.openminis.app.ui.glass.GlassNavigationKt$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return GlassNavigationKt.navigateToGlassTab$lambda$3$lambda$2((PopUpToBuilder) obj);
            }
        });
        $this$navigate.setLaunchSingleTop(true);
        $this$navigate.setRestoreState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateToGlassTab$lambda$3$lambda$2(PopUpToBuilder $this$popUpTo) {
        Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
        $this$popUpTo.setSaveState(true);
        return Unit.INSTANCE;
    }

    public static final void GlassDrawerHost(final NavHostController navController, final ChatRepository chatRepository, final Function3<? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed) {
        List groupRows;
        Collection destination$iv$iv;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(chatRepository, "chatRepository");
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer $composer3 = $composer.startRestartGroup(1829240812);
        ComposerKt.sourceInformation($composer3, "C(GlassDrawerHost)P(2)135@5556L39,136@5612L24,137@5652L19,138@5692L61,139@5763L37,141@5908L7,142@5937L78,143@6052L16,144@6085L472,157@6744L1212,185@7964L132,153@6562L1534,190@8143L40,190@8101L82:GlassNavigation.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(navController) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer3.changed(chatRepository) : $composer3.changedInstance(chatRepository) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1829240812, $dirty2, -1, "com.openminis.app.ui.glass.GlassDrawerHost (GlassNavigation.kt:134)");
            }
            final DrawerState drawerState = NavigationDrawerKt.rememberDrawerState(DrawerValue.Closed, (Function1) null, $composer3, 6, 2);
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            final CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final HazeState haze = HazeKt.rememberHazeState(false, $composer3, 0, 1);
            $composer3.startReplaceGroup(-917194212);
            ComposerKt.sourceInformation($composer3, "CC(remember):GlassNavigation.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 112) == 32 || (($dirty2 & 64) != 0 && $composer3.changed(chatRepository));
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = chatRepository.observeSessions();
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            String str = "CC(remember):GlassNavigation.kt#9igjgp";
            State sessions$delegate = SnapshotStateKt.collectAsState((Flow) it$iv, CollectionsKt.emptyList(), (CoroutineContext) null, $composer3, 48, 2);
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            $composer3.startReplaceGroup(-917186355);
            ComposerKt.sourceInformation($composer3, str);
            boolean invalid$iv2 = $composer3.changed(context);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = GroupChats.INSTANCE.store(context);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            GroupChatStore groupStore = (GroupChatStore) it$iv2;
            $composer3.endReplaceGroup();
            State groups$delegate = SnapshotStateKt.collectAsState(groupStore.getGroups(), (CoroutineContext) null, $composer3, 0, 1);
            List<ChatSessionEntity> listGlassDrawerHost$lambda$5 = GlassDrawerHost$lambda$5(sessions$delegate);
            List<GroupChat> listGlassDrawerHost$lambda$7 = GlassDrawerHost$lambda$7(groups$delegate);
            $composer3.startReplaceGroup(-917181225);
            ComposerKt.sourceInformation($composer3, str);
            boolean invalid$iv3 = $composer3.changed(listGlassDrawerHost$lambda$5) | $composer3.changed(listGlassDrawerHost$lambda$7);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                if (GlassDemo.INSTANCE.getEnabled()) {
                    groupRows = GlassDemo.items$default(GlassDemo.INSTANCE, 0L, 1, null);
                } else {
                    Iterable $this$associate$iv = GroupChats.INSTANCE.roster(context);
                    int $i$f$associate = 0;
                    int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
                    Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
                    for (Object element$iv$iv : $this$associate$iv) {
                        SubAgentDefinition it = (SubAgentDefinition) element$iv$iv;
                        Iterable $this$associate$iv2 = $this$associate$iv;
                        Pair pair = TuplesKt.to(it.getId(), it.displayName(context));
                        destination$iv$iv2.put(pair.getFirst(), pair.getSecond());
                        $this$associate$iv = $this$associate$iv2;
                        $i$f$associate = $i$f$associate;
                    }
                    Map names = destination$iv$iv2;
                    Iterable $this$map$iv = GlassDrawerHost$lambda$7(groups$delegate);
                    Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        GroupChat g = (GroupChat) item$iv$iv;
                        String id = g.getId();
                        String title = g.getTitle();
                        long updatedAt = g.getUpdatedAt();
                        Iterable $this$mapNotNull$iv = g.getMemberBotIds();
                        Collection destination$iv$iv4 = new ArrayList();
                        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                            Iterable $this$map$iv2 = $this$map$iv;
                            String str2 = (String) names.get((String) element$iv$iv$iv);
                            if (str2 != null) {
                                destination$iv$iv = destination$iv$iv4;
                                destination$iv$iv.add(str2);
                            } else {
                                destination$iv$iv = destination$iv$iv4;
                            }
                            destination$iv$iv4 = destination$iv$iv;
                            $this$map$iv = $this$map$iv2;
                            names = names;
                        }
                        destination$iv$iv3.add(new RecentItem.Group(id, title, updatedAt, (List) destination$iv$iv4));
                        $this$map$iv = $this$map$iv;
                        names = names;
                    }
                    List groupRows2 = (List) destination$iv$iv3;
                    groupRows = RecentItems.INSTANCE.merge(RecentItems.INSTANCE.fromSessions(GlassDrawerHost$lambda$5(sessions$delegate)), groupRows2, "");
                }
                $composer3.updateRememberedValue(groupRows);
                it$iv3 = groupRows;
            } else {
                str = str;
            }
            final List items = (List) it$iv3;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            NavigationDrawerKt.ModalNavigationDrawer-FHprtrg(ComposableLambdaKt.rememberComposableLambda(1270694277, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.glass.GlassNavigationKt.GlassDrawerHost.1

                /* JADX INFO: renamed from: com.openminis.app.ui.glass.GlassNavigationKt$GlassDrawerHost$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: GlassNavigation.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C00021 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ DrawerState $drawerState;
                    final /* synthetic */ HazeState $haze;
                    final /* synthetic */ List<RecentItem> $items;
                    final /* synthetic */ NavHostController $navController;
                    final /* synthetic */ CoroutineScope $scope;

                    /* JADX WARN: Multi-variable type inference failed */
                    C00021(List<? extends RecentItem> list, HazeState hazeState, CoroutineScope coroutineScope, DrawerState drawerState, NavHostController navHostController) {
                        this.$items = list;
                        this.$haze = hazeState;
                        this.$scope = coroutineScope;
                        this.$drawerState = drawerState;
                        this.$navController = navHostController;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer, int $changed) {
                        ComposerKt.sourceInformation($composer, "C162@6885L719,176@7634L285,159@6786L1148:GlassNavigation.kt#ffyv6g");
                        if (($changed & 3) != 2 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1453877746, $changed, -1, "com.openminis.app.ui.glass.GlassDrawerHost.<anonymous>.<anonymous> (GlassNavigation.kt:159)");
                            }
                            List<RecentItem> list = this.$items;
                            HazeState hazeState = this.$haze;
                            $composer.startReplaceGroup(-326606260);
                            ComposerKt.sourceInformation($composer, "CC(remember):GlassNavigation.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changed(this.$drawerState) | $composer.changedInstance(this.$navController);
                            final CoroutineScope coroutineScope = this.$scope;
                            final NavHostController navHostController = this.$navController;
                            final DrawerState drawerState = this.$drawerState;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.glass.GlassNavigationKt$GlassDrawerHost$1$1$$ExternalSyntheticLambda1
                                    public final Object invoke(Object obj) {
                                        return GlassNavigationKt.AnonymousClass1.C00021.invoke$lambda$4$lambda$3(coroutineScope, navHostController, drawerState, (RecentItem) obj);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            Function1 function1 = (Function1) it$iv;
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(-326582726);
                            ComposerKt.sourceInformation($composer, "CC(remember):GlassNavigation.kt#9igjgp");
                            boolean invalid$iv2 = $composer.changedInstance(this.$scope) | $composer.changed(this.$drawerState) | $composer.changedInstance(this.$navController);
                            final CoroutineScope coroutineScope2 = this.$scope;
                            final NavHostController navHostController2 = this.$navController;
                            final DrawerState drawerState2 = this.$drawerState;
                            Object it$iv2 = $composer.rememberedValue();
                            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.glass.GlassNavigationKt$GlassDrawerHost$1$1$$ExternalSyntheticLambda2
                                    public final Object invoke() {
                                        return GlassNavigationKt.AnonymousClass1.C00021.invoke$lambda$8$lambda$7(coroutineScope2, navHostController2, drawerState2);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer.endReplaceGroup();
                            GlassSidebarKt.GlassSidebar(list, hazeState, function1, (Function0) it$iv2, null, $composer, 0, 16);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3(CoroutineScope $scope, NavHostController $navController, DrawerState $drawerState, RecentItem item) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new GlassNavigationKt$GlassDrawerHost$1$1$1$1$1($drawerState, null), 3, (Object) null);
                        if ((item instanceof RecentItem.Chat) && !StringsKt.startsWith$default(((RecentItem.Chat) item).getId(), "demo-", false, 2, (Object) null)) {
                            $navController.navigate(Routes.INSTANCE.chat(((RecentItem.Chat) item).getId()), new Function1() { // from class: com.openminis.app.ui.glass.GlassNavigationKt$GlassDrawerHost$1$1$$ExternalSyntheticLambda5
                                public final Object invoke(Object obj) {
                                    return GlassNavigationKt.AnonymousClass1.C00021.invoke$lambda$4$lambda$3$lambda$1((NavOptionsBuilder) obj);
                                }
                            });
                        }
                        if ((item instanceof RecentItem.Group) && !StringsKt.startsWith$default(((RecentItem.Group) item).getId(), "demo-", false, 2, (Object) null)) {
                            $navController.navigate(GroupRoutes.INSTANCE.chat(((RecentItem.Group) item).getId()), new Function1() { // from class: com.openminis.app.ui.glass.GlassNavigationKt$GlassDrawerHost$1$1$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj) {
                                    return GlassNavigationKt.AnonymousClass1.C00021.invoke$lambda$4$lambda$3$lambda$2((NavOptionsBuilder) obj);
                                }
                            });
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3$lambda$1(NavOptionsBuilder $this$navigate) {
                        Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
                        $this$navigate.popUpTo("omega_home", new Function1() { // from class: com.openminis.app.ui.glass.GlassNavigationKt$GlassDrawerHost$1$1$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return GlassNavigationKt.AnonymousClass1.C00021.invoke$lambda$4$lambda$3$lambda$1$lambda$0((PopUpToBuilder) obj);
                            }
                        });
                        $this$navigate.setLaunchSingleTop(true);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3$lambda$1$lambda$0(PopUpToBuilder $this$popUpTo) {
                        Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
                        $this$popUpTo.setInclusive(false);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3$lambda$2(NavOptionsBuilder $this$navigate) {
                        Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
                        $this$navigate.setLaunchSingleTop(true);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$8$lambda$7(CoroutineScope $scope, NavHostController $navController, DrawerState $drawerState) {
                        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new GlassNavigationKt$GlassDrawerHost$1$1$2$1$1($drawerState, null), 3, (Object) null);
                        $navController.navigate(Routes.INSTANCE.chat("__new__" + UUID.randomUUID()), new Function1() { // from class: com.openminis.app.ui.glass.GlassNavigationKt$GlassDrawerHost$1$1$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj) {
                                return GlassNavigationKt.AnonymousClass1.C00021.invoke$lambda$8$lambda$7$lambda$6((NavOptionsBuilder) obj);
                            }
                        });
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$8$lambda$7$lambda$6(NavOptionsBuilder $this$navigate) {
                        Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
                        $this$navigate.popUpTo("omega_home", new Function1() { // from class: com.openminis.app.ui.glass.GlassNavigationKt$GlassDrawerHost$1$1$$ExternalSyntheticLambda4
                            public final Object invoke(Object obj) {
                                return GlassNavigationKt.AnonymousClass1.C00021.invoke$lambda$8$lambda$7$lambda$6$lambda$5((PopUpToBuilder) obj);
                            }
                        });
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$8$lambda$7$lambda$6$lambda$5(PopUpToBuilder $this$popUpTo) {
                        Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
                        $this$popUpTo.setInclusive(false);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void invoke(Composer $composer4, int $changed2) throws NoWhenBranchMatchedException {
                    ComposerKt.sourceInformation($composer4, "C158@6772L1174,158@6756L1190:GlassNavigation.kt#ffyv6g");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1270694277, $changed2, -1, "com.openminis.app.ui.glass.GlassDrawerHost.<anonymous> (GlassNavigation.kt:158)");
                        }
                        GlassThemeKt.GlassStyleTheme(ComposableLambdaKt.rememberComposableLambda(-1453877746, true, new C00021(items, haze, scope, drawerState, navController), $composer4, 54), $composer4, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer2, 54), (Modifier) null, drawerState, drawerState.isOpen(), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), ComposableLambdaKt.rememberComposableLambda(485399946, true, new AnonymousClass2(haze, function3, scope, drawerState), $composer2, 54), $composer2, 221190, 2);
            boolean zIsOpen = drawerState.isOpen();
            $composer2.startReplaceGroup(-917115801);
            ComposerKt.sourceInformation($composer2, str);
            boolean invalid$iv4 = $composer2.changedInstance(scope) | $composer2.changed(drawerState);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.glass.GlassNavigationKt$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return GlassNavigationKt.GlassDrawerHost$lambda$13$lambda$12(scope, drawerState);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            $composer2.endReplaceGroup();
            BackHandlerKt.BackHandler(zIsOpen, (Function0) it$iv4, $composer2, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassNavigationKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return GlassNavigationKt.GlassDrawerHost$lambda$14(navController, chatRepository, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<ChatSessionEntity> GlassDrawerHost$lambda$5(State<? extends List<ChatSessionEntity>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final List<GroupChat> GlassDrawerHost$lambda$7(State<? extends List<GroupChat>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.glass.GlassNavigationKt$GlassDrawerHost$2, reason: invalid class name */
    /* JADX INFO: compiled from: GlassNavigation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function3<Function0<Unit>, Composer, Integer, Unit> $content;
        final /* synthetic */ DrawerState $drawerState;
        final /* synthetic */ HazeState $haze;
        final /* synthetic */ CoroutineScope $scope;

        AnonymousClass2(HazeState hazeState, Function3<? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function3, CoroutineScope coroutineScope, DrawerState drawerState) {
            this.$haze = hazeState;
            this.$content = function3;
            this.$scope = coroutineScope;
            this.$drawerState = drawerState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            ComposerKt.sourceInformation($composer, "C186@7974L116:GlassNavigation.kt#ffyv6g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(485399946, $changed, -1, "com.openminis.app.ui.glass.GlassDrawerHost.<anonymous> (GlassNavigation.kt:186)");
                }
                Modifier modifier$iv = HazeKt.hazeSource$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), this.$haze, 0.0f, (Object) null, 6, (Object) null);
                Function3<Function0<Unit>, Composer, Integer, Unit> function3 = this.$content;
                final CoroutineScope coroutineScope = this.$scope;
                final DrawerState drawerState = this.$drawerState;
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv2;
                    $composer.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv2;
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
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1533741481, "C187@8041L39,187@8033L47:GlassNavigation.kt#ffyv6g");
                $composer.startReplaceGroup(-326569948);
                ComposerKt.sourceInformation($composer, "CC(remember):GlassNavigation.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changed(drawerState);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.glass.GlassNavigationKt$GlassDrawerHost$2$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return GlassNavigationKt.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(coroutineScope, drawerState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                function3.invoke((Function0) it$iv, $composer, 0);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(CoroutineScope $scope, DrawerState $drawerState) {
            BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new GlassNavigationKt$GlassDrawerHost$2$1$1$1$1($drawerState, null), 3, (Object) null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassDrawerHost$lambda$13$lambda$12(CoroutineScope $scope, DrawerState $drawerState) {
        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new GlassNavigationKt$GlassDrawerHost$3$1$1($drawerState, null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
