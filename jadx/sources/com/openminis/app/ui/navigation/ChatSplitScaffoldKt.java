package com.openminis.app.ui.navigation;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.view.PointerIcon;
import androidx.activity.compose.BackHandlerKt;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.autofill.HintConstants;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.gestures.Orientation;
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
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.MenuKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.adaptive.WindowAdaptiveInfoKt;
import androidx.compose.material3.adaptive.layout.AnimatedPaneScope;
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole;
import androidx.compose.material3.adaptive.layout.PaneKt;
import androidx.compose.material3.adaptive.layout.PaneScaffoldDirective;
import androidx.compose.material3.adaptive.layout.PaneScaffoldDirectiveKt;
import androidx.compose.material3.adaptive.layout.ThreePaneScaffoldDestinationItem;
import androidx.compose.material3.adaptive.layout.ThreePaneScaffoldPaneScope;
import androidx.compose.material3.adaptive.navigation.AndroidThreePaneScaffold_androidKt;
import androidx.compose.material3.adaptive.navigation.ThreePaneScaffoldNavigator;
import androidx.compose.material3.adaptive.navigation.ThreePaneScaffoldNavigatorKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerIcon_androidKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.PopUpToBuilder;
import androidx.profileinstaller.ProfileVerifier;
import androidx.window.core.layout.WindowSizeClass;
import com.omegabot.ui.OmegaNavKt;
import com.omegabot.ui.OmegaRoutes;
import com.openminis.app.R;
import com.openminis.app.agent.SoulIcon;
import com.openminis.app.agent.SoulMetadata;
import com.openminis.app.agent.SoulStore;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.repository.MCPRepository;
import com.openminis.app.data.repository.MemoryRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.data.repository.SkillRepository;
import com.openminis.app.share.ShareCoordinator;
import com.openminis.app.ui.chat.ChatScreenKt;
import com.openminis.app.ui.chat.ChatViewModelStore;
import com.openminis.app.ui.glass.GlassChatTarget;
import com.openminis.app.ui.glass.GlassNavigationKt;
import com.openminis.app.ui.glass.GlassTab;
import com.openminis.app.ui.glass.GlassTabBarKt;
import com.openminis.app.ui.sandbox.FileItem;
import com.openminis.app.ui.sessions.SessionListScreenKt;
import com.openminis.app.ui.settings.SoulSettingsScreenKt;
import com.openminis.app.ui.settings.SubAgentsScreenKt;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: ChatSplitScaffold.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\r\u0010\r\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010\u000f\u001a\u001f\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001aÀ\u0002\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\n2`\u0010\u0019\u001a\\\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001e\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00170\u001f¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00170\u001a¢\u0006\u0002\b!2°\u0001\u0010\"\u001a«\u0001\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b($\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00170%¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(&\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00170%¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b('\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00170\u001f¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b((\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0017\u0018\u00010%¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b()\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(*\u0012\u0004\u0012\u00020\u00170#¢\u0006\u0002\b!2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00170\u001fH\u0007¢\u0006\u0002\u0010,\u001a)\u0010-\u001a\u00020\u00172\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010%2\b\b\u0002\u0010*\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010.\u001a\u0006\u0010/\u001a\u00020\n\u001a\u0010\u00100\u001a\u00020\u000e2\b\u00101\u001a\u0004\u0018\u00010\n\u001aM\u00102\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010<2\b\u0010=\u001a\u0004\u0018\u00010>H\u0007¢\u0006\u0002\u0010?\u001a]\u0010B\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010<2\b\u0010=\u001a\u0004\u0018\u00010>2\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010%H\u0003¢\u0006\u0002\u0010D\u001a0\u0010E\u001a\u00020\u00172\u0006\u0010F\u001a\u00020\u000e2\u0006\u00103\u001a\u0002042\u0011\u0010G\u001a\r\u0012\u0004\u0012\u00020\u00170%¢\u0006\u0002\b!H\u0003¢\u0006\u0002\u0010H\u001a0\u0010I\u001a\u00020\u00172\u0006\u0010J\u001a\u00020\u000e2\u0006\u00103\u001a\u0002042\u0011\u0010G\u001a\r\u0012\u0004\u0012\u00020\u00170%¢\u0006\u0002\b!H\u0003¢\u0006\u0002\u0010H\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010@\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010A\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006K²\u0006\n\u0010\u0013\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\f\u0010\u001d\u001a\u0004\u0018\u00010\nX\u008a\u008e\u0002²\u0006\n\u0010L\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010M\u001a\u00020\u0003X\u008a\u0084\u0002²\u0006\n\u0010N\u001a\u00020OX\u008a\u0084\u0002²\u0006\n\u0010P\u001a\u00020QX\u008a\u0084\u0002²\u0006\n\u0010R\u001a\u00020\nX\u008a\u0084\u0002"}, d2 = {"LIST_PANE_DEFAULT_FRACTION", "", "LIST_PANE_WIDTH", "Landroidx/compose/ui/unit/Dp;", "F", "EMPTY_STATE_ICON_SIZE", "LIST_PANE_MIN_WIDTH", "LIST_PANE_MAX_WIDTH", "DIVIDER_TOUCH_WIDTH", "UI_PREFS", "", "KEY_LIST_PANE_WIDTH", "KEY_LIST_COLLAPSED", "shouldUseTwoPane", "", "(Landroidx/compose/runtime/Composer;I)Z", "chatPaneScaffoldDirective", "Landroidx/compose/material3/adaptive/layout/PaneScaffoldDirective;", "twoPane", "listPaneWidth", "chatPaneScaffoldDirective-ziNgDLE", "(ZFLandroidx/compose/runtime/Composer;I)Landroidx/compose/material3/adaptive/layout/PaneScaffoldDirective;", "ChatSplitScaffold", "", "initialSessionId", "listPane", "Lkotlin/Function3;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "selectedSessionId", "draftPlaceholderId", "Lkotlin/Function1;", "onSessionSelected", "Landroidx/compose/runtime/Composable;", "detailPane", "Lkotlin/Function6;", "sessionId", "Lkotlin/Function0;", "onBack", "onNewChatInPane", "onMoveToInPane", "onToggleSidebar", "sidebarCollapsed", "onOpenSharedDraft", "(Ljava/lang/String;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function8;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "NoConversationSelected", "(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "newDraftSessionId", "isDraftSessionId", "id", "ChatSplitScaffoldRoute", "navController", "Landroidx/navigation/NavHostController;", "chatRepository", "Lcom/openminis/app/data/repository/ChatRepository;", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "memoryRepository", "Lcom/openminis/app/data/repository/MemoryRepository;", "skillRepository", "Lcom/openminis/app/data/repository/SkillRepository;", "mcpRepository", "Lcom/openminis/app/data/repository/MCPRepository;", "(Ljava/lang/String;Landroidx/navigation/NavHostController;Lcom/openminis/app/data/repository/ChatRepository;Lcom/openminis/app/data/repository/ProviderRepository;Lcom/openminis/app/data/repository/MemoryRepository;Lcom/openminis/app/data/repository/SkillRepository;Lcom/openminis/app/data/repository/MCPRepository;Landroidx/compose/runtime/Composer;I)V", "GLASS_TARGET_PENDING", "GLASS_TARGET_LIST", "ChatSplitScaffoldRouteContent", "openDrawer", "(Ljava/lang/String;Landroidx/navigation/NavHostController;Lcom/openminis/app/data/repository/ChatRepository;Lcom/openminis/app/data/repository/ProviderRepository;Lcom/openminis/app/data/repository/MemoryRepository;Lcom/openminis/app/data/repository/SkillRepository;Lcom/openminis/app/data/repository/MCPRepository;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "GlassChatPaneFrame", "enabled", "content", "(ZLandroidx/navigation/NavHostController;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "GlassListPaneFrame", "glass", "app_githubDebug", "listCollapsed", "effectiveListWidth", "shareVersion", "", "soulMeta", "Lcom/openminis/app/agent/SoulMetadata;", "resolved"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatSplitScaffoldKt {
    private static final String GLASS_TARGET_LIST = "\u0000list";
    private static final String GLASS_TARGET_PENDING = "\u0000pending";
    private static final String KEY_LIST_COLLAPSED = "tablet_list_pane_collapsed";
    private static final String KEY_LIST_PANE_WIDTH = "tablet_list_pane_width_dp";
    private static final float LIST_PANE_DEFAULT_FRACTION = 0.28f;
    private static final String UI_PREFS = "ui_prefs";
    private static final float LIST_PANE_WIDTH = Dp.m7946constructorimpl(340);
    private static final float EMPTY_STATE_ICON_SIZE = Dp.m7946constructorimpl(64);
    private static final float LIST_PANE_MIN_WIDTH = Dp.m7946constructorimpl(340);
    private static final float LIST_PANE_MAX_WIDTH = Dp.m7946constructorimpl(500);
    private static final float DIVIDER_TOUCH_WIDTH = Dp.m7946constructorimpl(24);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSplitScaffold$lambda$26(String str, Function5 function5, Function8 function8, Function1 function1, int i, Composer composer, int i2) {
        ChatSplitScaffold(str, function5, function8, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSplitScaffoldRoute$lambda$30(String str, NavHostController navHostController, ChatRepository chatRepository, ProviderRepository providerRepository, MemoryRepository memoryRepository, SkillRepository skillRepository, MCPRepository mCPRepository, int i, Composer composer, int i2) {
        ChatSplitScaffoldRoute(str, navHostController, chatRepository, providerRepository, memoryRepository, skillRepository, mCPRepository, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSplitScaffoldRoute$lambda$32(String str, NavHostController navHostController, ChatRepository chatRepository, ProviderRepository providerRepository, MemoryRepository memoryRepository, SkillRepository skillRepository, MCPRepository mCPRepository, int i, Composer composer, int i2) {
        ChatSplitScaffoldRoute(str, navHostController, chatRepository, providerRepository, memoryRepository, skillRepository, mCPRepository, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSplitScaffoldRouteContent$lambda$37(String str, NavHostController navHostController, ChatRepository chatRepository, ProviderRepository providerRepository, MemoryRepository memoryRepository, SkillRepository skillRepository, MCPRepository mCPRepository, Function0 function0, int i, Composer composer, int i2) {
        ChatSplitScaffoldRouteContent(str, navHostController, chatRepository, providerRepository, memoryRepository, skillRepository, mCPRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassChatPaneFrame$lambda$38(boolean z, NavHostController navHostController, Function2 function2, int i, Composer composer, int i2) {
        GlassChatPaneFrame(z, navHostController, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassChatPaneFrame$lambda$43(boolean z, NavHostController navHostController, Function2 function2, int i, Composer composer, int i2) {
        GlassChatPaneFrame(z, navHostController, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassListPaneFrame$lambda$44(boolean z, NavHostController navHostController, Function2 function2, int i, Composer composer, int i2) {
        GlassListPaneFrame(z, navHostController, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassListPaneFrame$lambda$47(boolean z, NavHostController navHostController, Function2 function2, int i, Composer composer, int i2) {
        GlassListPaneFrame(z, navHostController, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NoConversationSelected$lambda$27(Function0 function0, boolean z, int i, int i2, Composer composer, int i3) {
        NoConversationSelected(function0, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldUseTwoPane(Composer $composer, int $changed) {
        $composer.startReplaceGroup(-319962366);
        ComposerKt.sourceInformation($composer, "C(shouldUseTwoPane)182@8695L27:ChatSplitScaffold.kt#j3vj9k");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-319962366, $changed, -1, "com.openminis.app.ui.navigation.shouldUseTwoPane (ChatSplitScaffold.kt:181)");
        }
        boolean z = false;
        WindowSizeClass windowSizeClass = WindowAdaptiveInfoKt.currentWindowAdaptiveInfo(false, $composer, 0, 1).getWindowSizeClass();
        boolean expandedWidth = windowSizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_EXPANDED_LOWER_BOUND);
        boolean nonCompactHeight = windowSizeClass.isHeightAtLeastBreakpoint(WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
        if (expandedWidth && nonCompactHeight) {
            z = true;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return z;
    }

    /* JADX INFO: renamed from: chatPaneScaffoldDirective-ziNgDLE, reason: not valid java name */
    private static final PaneScaffoldDirective m11412chatPaneScaffoldDirectiveziNgDLE(boolean twoPane, float listPaneWidth, Composer $composer, int $changed) {
        $composer.startReplaceGroup(535537726);
        ComposerKt.sourceInformation($composer, "C(chatPaneScaffoldDirective)P(1,0:c#ui.unit.Dp)226@11110L27:ChatSplitScaffold.kt#j3vj9k");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(535537726, $changed, -1, "com.openminis.app.ui.navigation.chatPaneScaffoldDirective (ChatSplitScaffold.kt:225)");
        }
        PaneScaffoldDirective base = PaneScaffoldDirective.m3542copyNKeE31w$default(PaneScaffoldDirectiveKt.m3553calculatePaneScaffoldDirectiveAymEG0$default(WindowAdaptiveInfoKt.currentWindowAdaptiveInfo(false, $composer, 0, 1), 0, 2, null), 0, Dp.m7946constructorimpl(0), 0, 0.0f, listPaneWidth, null, 0.0f, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, null);
        PaneScaffoldDirective paneScaffoldDirectiveM3542copyNKeE31w$default = twoPane ? base : PaneScaffoldDirective.m3542copyNKeE31w$default(base, 1, 0.0f, 0, 0.0f, 0.0f, null, 0.0f, 126, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return paneScaffoldDirectiveM3542copyNKeE31w$default;
    }

    /* JADX WARN: Code duplicated, block: B:97:0x032c  */
    public static final void ChatSplitScaffold(final String initialSessionId, final Function5<? super String, ? super String, ? super Function1<? super String, Unit>, ? super Composer, ? super Integer, Unit> listPane, final Function8<? super String, ? super Function0<Unit>, ? super Function0<Unit>, ? super Function1<? super String, Unit>, ? super Function0<Unit>, ? super Boolean, ? super Composer, ? super Integer, Unit> detailPane, final Function1<? super String, Unit> onOpenSharedDraft, Composer $composer, final int $changed) {
        int $dirty;
        Object obj;
        final String currentSessionId;
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(listPane, "listPane");
        Intrinsics.checkNotNullParameter(detailPane, "detailPane");
        Intrinsics.checkNotNullParameter(onOpenSharedDraft, "onOpenSharedDraft");
        Composer $composer2 = $composer.startRestartGroup(1583428947);
        ComposerKt.sourceInformation($composer2, "C(ChatSplitScaffold)P(1,2)317@15691L18,323@16046L7,324@16072L110,335@16720L294,347@17256L36,347@17239L53,373@18808L298,389@19609L122,394@19753L54:ChatSplitScaffold.kt#j3vj9k");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changed(initialSessionId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(listPane) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changedInstance(detailPane) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer2.changedInstance(onOpenSharedDraft) ? 2048 : 1024;
        }
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            $dirty = $dirty2;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1583428947, $dirty2, -1, "com.openminis.app.ui.navigation.ChatSplitScaffold (ChatSplitScaffold.kt:316)");
            }
            final boolean twoPane = shouldUseTwoPane($composer2, 0);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            $composer2.startReplaceGroup(-1996395824);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSplitScaffold.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(context);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = context.getSharedPreferences(UI_PREFS, 0);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final SharedPreferences uiPrefs = (SharedPreferences) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1996377983);
            ComposerKt.sourceInformation($composer2, "*334@16649L7,334@16660L19");
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Density $this$ChatSplitScaffold_u24lambda_u241 = (Density) objConsume2;
            long arg0$iv = WindowAdaptiveInfoKt.currentWindowSize($composer2, 0);
            $dirty = $dirty2;
            float windowWidth = $this$ChatSplitScaffold_u24lambda_u241.mo419toDpu2uoSUM((int) (arg0$iv >> 32));
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1996374904);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSplitScaffold.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(windowWidth);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                float other$iv = Dp.m7946constructorimpl(windowWidth * LIST_PANE_DEFAULT_FRACTION);
                float $this$dp$iv = RangesKt.coerceIn(uiPrefs.getFloat(KEY_LIST_PANE_WIDTH, other$iv), LIST_PANE_MIN_WIDTH, LIST_PANE_MAX_WIDTH);
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m7944boximpl(Dp.m7946constructorimpl($this$dp$iv)), null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState listPaneWidth$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            Object[] objArr = new Object[0];
            $composer2.startReplaceGroup(-1996358010);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSplitScaffold.kt#9igjgp");
            boolean invalid$iv3 = ($dirty & 14) == 4;
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatSplitScaffoldKt.ChatSplitScaffold$lambda$6$lambda$5(initialSessionId);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            final MutableState selectedSessionId$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv3, $composer2, 0);
            $composer2.startReplaceGroup(-1996308084);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSplitScaffold.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                boolean stored = uiPrefs.getBoolean(KEY_LIST_COLLAPSED, false);
                boolean corrected = stored && initialSessionId != null;
                if (stored != corrected) {
                    uiPrefs.edit().putBoolean(KEY_LIST_COLLAPSED, corrected).apply();
                }
                obj = null;
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(corrected), null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            } else {
                obj = null;
            }
            final MutableState listCollapsed$delegate = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            final State<Dp> stateM143animateDpAsStateAjpBEmI = AnimateAsStateKt.m143animateDpAsStateAjpBEmI(ChatSplitScaffold$lambda$10(listCollapsed$delegate) ? Dp.m7946constructorimpl(0) : ChatSplitScaffold$lambda$3(listPaneWidth$delegate), null, "listPaneWidth", null, $composer2, 384, 10);
            PaneScaffoldDirective directive = m11412chatPaneScaffoldDirectiveziNgDLE(twoPane, ChatSplitScaffold$lambda$12(stateM143animateDpAsStateAjpBEmI), $composer2, 0);
            $composer2.startMovableGroup(-1996217807, Integer.valueOf(directive.getMaxHorizontalPartitions()));
            ComposerKt.sourceInformation($composer2, "417@21147L1028,441@22196L24,450@22656L403,478@24252L16,479@24345L7,480@24400L836,480@24371L865,535@27539L423,532@27459L11424");
            List $this$ChatSplitScaffold_u24lambda_u2414 = CollectionsKt.createListBuilder();
            $this$ChatSplitScaffold_u24lambda_u2414.add(new ThreePaneScaffoldDestinationItem(ListDetailPaneScaffoldRole.INSTANCE.getList(), obj));
            String it = ChatSplitScaffold$lambda$7(selectedSessionId$delegate);
            if (it != null) {
                $this$ChatSplitScaffold_u24lambda_u2414.add(new ThreePaneScaffoldDestinationItem(ListDetailPaneScaffoldRole.INSTANCE.getDetail(), it));
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            Unit unit3 = Unit.INSTANCE;
            final ThreePaneScaffoldNavigator navigator = ThreePaneScaffoldNavigatorKt.rememberListDetailPaneScaffoldNavigator(directive, null, false, CollectionsKt.build($this$ChatSplitScaffold_u24lambda_u2414), $composer2, 0, 6);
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
            ThreePaneScaffoldDestinationItem it2 = navigator.getCurrentDestination();
            if (it2 == null) {
                currentSessionId = null;
            } else {
                if (!(it2.getPane() == ListDetailPaneScaffoldRole.INSTANCE.getDetail())) {
                    it2 = null;
                }
                if (it2 != null) {
                    currentSessionId = (String) it2.getContentKey();
                } else {
                    currentSessionId = null;
                }
            }
            $composer2.startReplaceGroup(-1996184843);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSplitScaffold.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changed(selectedSessionId$delegate) | $composer2.changedInstance(scope) | $composer2.changed(navigator);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatSplitScaffoldKt.ChatSplitScaffold$lambda$17$lambda$16(scope, selectedSessionId$delegate, navigator);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            final Function0 openNewDraft = (Function0) it$iv5;
            $composer2.endReplaceGroup();
            State shareVersion$delegate = SnapshotStateKt.collectAsState(ShareCoordinator.INSTANCE.getBufferVersion(), null, $composer2, 0, 1);
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer2.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Lifecycle shareLifecycle = ((LifecycleOwner) objConsume3).getLifecycle();
            Integer numValueOf = Integer.valueOf(ChatSplitScaffold$lambda$18(shareVersion$delegate));
            $composer2.startReplaceGroup(-1996128602);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSplitScaffold.kt#9igjgp");
            boolean invalid$iv5 = (($dirty & 7168) == 2048) | $composer2.changedInstance(shareLifecycle) | $composer2.changed(navigator);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = (Function2) new ChatSplitScaffoldKt$ChatSplitScaffold$1$1(shareLifecycle, navigator, onOpenSharedDraft, null);
                $composer2.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv6, $composer2, 0);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer2.startReplaceGroup(-1996028567);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSplitScaffold.kt#9igjgp");
            boolean invalid$iv6 = $composer2.changed(openNewDraft);
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffold$2$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                        return m11413invokeZmokQxo(keyEvent.m6338unboximpl());
                    }

                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    public final Boolean m11413invokeZmokQxo(android.view.KeyEvent event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        boolean z = false;
                        if (!KeyEventType.m6342equalsimpl0(KeyEvent_androidKt.m6350getTypeZmokQxo(event), KeyEventType.INSTANCE.m6346getKeyDownCS__XNY())) {
                            return false;
                        }
                        if (!KeyEvent_androidKt.m6353isCtrlPressedZmokQxo(event) && !KeyEvent_androidKt.m6354isMetaPressedZmokQxo(event)) {
                            return false;
                        }
                        long jM6349getKeyZmokQxo = KeyEvent_androidKt.m6349getKeyZmokQxo(event);
                        if (Key.m6041equalsimpl0(jM6349getKeyZmokQxo, Key.INSTANCE.m6197getNEK5gGoQ())) {
                            openNewDraft.invoke();
                            z = true;
                        } else if (Key.m6041equalsimpl0(jM6349getKeyZmokQxo, Key.INSTANCE.m6131getFEK5gGoQ())) {
                            SessionSearchRequest.INSTANCE.focusSearch();
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }
                };
                $composer2.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = KeyInputModifierKt.onPreviewKeyEvent(modifierFillMaxSize$default, (Function1) it$iv7);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 2961966, "C547@28059L2435,590@30517L5621,545@27976L8173:ChatSplitScaffold.kt#j3vj9k");
            AndroidThreePaneScaffold_androidKt.m3619NavigableListDetailPaneScaffoldE_5xQPI(navigator, ComposableLambdaKt.rememberComposableLambda(230104290, true, new Function3<ThreePaneScaffoldPaneScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffold$3$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ThreePaneScaffoldPaneScope threePaneScaffoldPaneScope, Composer composer, Integer num) {
                    invoke(threePaneScaffoldPaneScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ThreePaneScaffoldPaneScope NavigableListDetailPaneScaffold, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter(NavigableListDetailPaneScaffold, "$this$NavigableListDetailPaneScaffold");
                    ComposerKt.sourceInformation($composer3, "C550@28191L2293,548@28073L2411:ChatSplitScaffold.kt#j3vj9k");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(230104290, $changed2, -1, "com.openminis.app.ui.navigation.ChatSplitScaffold.<anonymous>.<anonymous>.<anonymous> (ChatSplitScaffold.kt:548)");
                    }
                    PaneKt.AnimatedPane(NavigableListDetailPaneScaffold, twoPane ? SizeKt.m892width3ABfNKs(Modifier.INSTANCE, ChatSplitScaffoldKt.ChatSplitScaffold$lambda$12(stateM143animateDpAsStateAjpBEmI)) : Modifier.INSTANCE, null, null, null, ComposableLambdaKt.rememberComposableLambda(2115580523, true, new AnonymousClass1(listPane, twoPane, currentSessionId, selectedSessionId$delegate, scope, navigator), $composer3, 54), $composer3, ($changed2 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 14);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffold$3$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: ChatSplitScaffold.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<AnimatedPaneScope, Composer, Integer, Unit> {
                    final /* synthetic */ String $currentSessionId;
                    final /* synthetic */ Function5<String, String, Function1<? super String, Unit>, Composer, Integer, Unit> $listPane;
                    final /* synthetic */ ThreePaneScaffoldNavigator<String> $navigator;
                    final /* synthetic */ CoroutineScope $scope;
                    final /* synthetic */ MutableState<String> $selectedSessionId$delegate;
                    final /* synthetic */ boolean $twoPane;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(Function5<? super String, ? super String, ? super Function1<? super String, Unit>, ? super Composer, ? super Integer, Unit> function5, boolean z, String str, MutableState<String> mutableState, CoroutineScope coroutineScope, ThreePaneScaffoldNavigator<String> threePaneScaffoldNavigator) {
                        this.$listPane = function5;
                        this.$twoPane = z;
                        this.$currentSessionId = str;
                        this.$selectedSessionId$delegate = mutableState;
                        this.$scope = coroutineScope;
                        this.$navigator = threePaneScaffoldNavigator;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(AnimatedPaneScope animatedPaneScope, Composer composer, Integer num) {
                        invoke(animatedPaneScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(AnimatedPaneScope AnimatedPane, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(AnimatedPane, "$this$AnimatedPane");
                        ComposerKt.sourceInformation($composer, "C582@30240L230,551@28209L2261:ChatSplitScaffold.kt#j3vj9k");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2115580523, $changed, -1, "com.openminis.app.ui.navigation.ChatSplitScaffold.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatSplitScaffold.kt:551)");
                        }
                        Function5<String, String, Function1<? super String, Unit>, Composer, Integer, Unit> function5 = this.$listPane;
                        $composer.startReplaceGroup(642170320);
                        ComposerKt.sourceInformation($composer, "570@29506L37");
                        String strRememberPersistedId = (!this.$twoPane || this.$currentSessionId == null) ? null : ChatViewModelStore.INSTANCE.rememberPersistedId(this.$currentSessionId, $composer, 0);
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(642188121);
                        ComposerKt.sourceInformation($composer, "579@30107L37");
                        boolean z = this.$twoPane && this.$currentSessionId != null && ChatSplitScaffoldKt.isDraftSessionId(ChatViewModelStore.INSTANCE.rememberPersistedId(this.$currentSessionId, $composer, 0));
                        $composer.endReplaceGroup();
                        String str = z ? this.$currentSessionId : null;
                        $composer.startReplaceGroup(642198340);
                        ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(this.$selectedSessionId$delegate) | $composer.changedInstance(this.$scope) | $composer.changed(this.$navigator);
                        final CoroutineScope coroutineScope = this.$scope;
                        final MutableState<String> mutableState = this.$selectedSessionId$delegate;
                        final ThreePaneScaffoldNavigator<String> threePaneScaffoldNavigator = this.$navigator;
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00b1: CONSTRUCTOR (r0v1 'value$iv' java.lang.Object) = 
                                  (r6v4 'coroutineScope' kotlinx.coroutines.CoroutineScope A[DONT_INLINE])
                                  (r10v0 'mutableState' androidx.compose.runtime.MutableState<java.lang.String> A[DONT_INLINE])
                                  (r11v0 'threePaneScaffoldNavigator' androidx.compose.material3.adaptive.navigation.ThreePaneScaffoldNavigator<java.lang.String> A[DONT_INLINE])
                                 A[DECLARE_VAR, MD:(kotlinx.coroutines.CoroutineScope, androidx.compose.runtime.MutableState, androidx.compose.material3.adaptive.navigation.ThreePaneScaffoldNavigator):void (m)] (LINE:583) call: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffold$3$1$1$$ExternalSyntheticLambda0.<init>(kotlinx.coroutines.CoroutineScope, androidx.compose.runtime.MutableState, androidx.compose.material3.adaptive.navigation.ThreePaneScaffoldNavigator):void type: CONSTRUCTOR in method: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffold$3$1.1.invoke(androidx.compose.material3.adaptive.layout.AnimatedPaneScope, androidx.compose.runtime.Composer, int):void, file: classes22.dex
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
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffold$3$1$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 21 more
                                */
                            /*
                                Method dump skipped, instruction units count: 212
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffold$3$1.AnonymousClass1.invoke(androidx.compose.material3.adaptive.layout.AnimatedPaneScope, androidx.compose.runtime.Composer, int):void");
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, MutableState $selectedSessionId$delegate, ThreePaneScaffoldNavigator $navigator, String sessionId) {
                            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                            $selectedSessionId$delegate.setValue(sessionId);
                            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new ChatSplitScaffoldKt$ChatSplitScaffold$3$1$1$1$1$1($navigator, sessionId, null), 3, null);
                            return Unit.INSTANCE;
                        }
                    }
                }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-280907869, true, new Function3<ThreePaneScaffoldPaneScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffold$3$2

                    /* JADX INFO: renamed from: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffold$3$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: ChatSplitScaffold.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<AnimatedPaneScope, Composer, Integer, Unit> {
                        final /* synthetic */ Function8<String, Function0<Unit>, Function0<Unit>, Function1<? super String, Unit>, Function0<Unit>, Boolean, Composer, Integer, Unit> $detailPane;
                        final /* synthetic */ MutableState<Boolean> $listCollapsed$delegate;
                        final /* synthetic */ ThreePaneScaffoldNavigator<String> $navigator;
                        final /* synthetic */ Function0<Unit> $openNewDraft;
                        final /* synthetic */ CoroutineScope $scope;
                        final /* synthetic */ MutableState<String> $selectedSessionId$delegate;
                        final /* synthetic */ boolean $twoPane;
                        final /* synthetic */ SharedPreferences $uiPrefs;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(ThreePaneScaffoldNavigator<String> threePaneScaffoldNavigator, boolean z, MutableState<Boolean> mutableState, SharedPreferences sharedPreferences, Function8<? super String, ? super Function0<Unit>, ? super Function0<Unit>, ? super Function1<? super String, Unit>, ? super Function0<Unit>, ? super Boolean, ? super Composer, ? super Integer, Unit> function8, MutableState<String> mutableState2, CoroutineScope coroutineScope, Function0<Unit> function0) {
                            this.$navigator = threePaneScaffoldNavigator;
                            this.$twoPane = z;
                            this.$listCollapsed$delegate = mutableState;
                            this.$uiPrefs = sharedPreferences;
                            this.$detailPane = function8;
                            this.$selectedSessionId$delegate = mutableState2;
                            this.$scope = coroutineScope;
                            this.$openNewDraft = function0;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(AnimatedPaneScope animatedPaneScope, Composer composer, Integer num) {
                            invoke(animatedPaneScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Code duplicated, block: B:17:0x0050  */
                        public final void invoke(AnimatedPaneScope AnimatedPane, Composer $composer, int $changed) {
                            String sessionId;
                            Function0<ComposeUiNode> function0;
                            Function0<ComposeUiNode> function1;
                            Function0<Unit> function2;
                            Composer $composer2;
                            Function0 function3;
                            Intrinsics.checkNotNullParameter(AnimatedPane, "$this$AnimatedPane");
                            ComposerKt.sourceInformation($composer, "C601@31172L4942:ChatSplitScaffold.kt#j3vj9k");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1604568364, $changed, -1, "com.openminis.app.ui.navigation.ChatSplitScaffold.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatSplitScaffold.kt:598)");
                            }
                            ThreePaneScaffoldDestinationItem<String> currentDestination = this.$navigator.getCurrentDestination();
                            if (currentDestination == null) {
                                sessionId = null;
                            } else {
                                if (!(currentDestination.getPane() == ListDetailPaneScaffoldRole.INSTANCE.getDetail())) {
                                    currentDestination = null;
                                }
                                if (currentDestination != null) {
                                    sessionId = currentDestination.getContentKey();
                                } else {
                                    sessionId = null;
                                }
                            }
                            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                            boolean z = this.$twoPane;
                            final MutableState<Boolean> mutableState = this.$listCollapsed$delegate;
                            final SharedPreferences sharedPreferences = this.$uiPrefs;
                            Function8<String, Function0<Unit>, Function0<Unit>, Function1<? super String, Unit>, Function0<Unit>, Boolean, Composer, Integer, Unit> function8 = this.$detailPane;
                            final MutableState<String> mutableState2 = this.$selectedSessionId$delegate;
                            final CoroutineScope coroutineScope = this.$scope;
                            final ThreePaneScaffoldNavigator<String> threePaneScaffoldNavigator = this.$navigator;
                            Function0<Unit> function4 = this.$openNewDraft;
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
                            int i = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i2 = ((6 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u2410 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, 1537920172, "C631@33181L2915:ChatSplitScaffold.kt#j3vj9k");
                            $composer.startReplaceGroup(-1058772171);
                            ComposerKt.sourceInformation($composer, "616@32179L11,614@32066L166");
                            if (z && !ChatSplitScaffoldKt.ChatSplitScaffold$lambda$10(mutableState)) {
                                DividerKt.m2605VerticalDivider9IZ8Weo(null, Dp.m7946constructorimpl(1), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutlineVariant(), $composer, 48, 1);
                            }
                            $composer.endReplaceGroup();
                            Modifier modifier$iv2 = FocusableKt.focusable$default(RowScope.weight$default($this$invoke_u24lambda_u2410, Modifier.INSTANCE, 1.0f, false, 2, null), false, null, 3, null);
                            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                            int $changed$iv$iv2 = (0 << 3) & 112;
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
                            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            int i4 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -272728367, "C:ChatSplitScaffold.kt#j3vj9k");
                            if (sessionId == null) {
                                $composer.startReplaceGroup(-272762778);
                                ComposerKt.sourceInformation($composer, "638@33682L551");
                                $composer.startReplaceGroup(-701520400);
                                ComposerKt.sourceInformation($composer, "640@33791L269");
                                if (z) {
                                    $composer.startReplaceGroup(-701519159);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                    boolean invalid$iv = $composer.changedInstance(sharedPreferences);
                                    Object it$iv = $composer.rememberedValue();
                                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv = 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0324: CONSTRUCTOR (r1v16 'value$iv' java.lang.Object) = 
                                              (r10v0 'sharedPreferences' android.content.SharedPreferences A[DONT_INLINE])
                                              (r9v1 'mutableState' androidx.compose.runtime.MutableState<java.lang.Boolean> A[DONT_INLINE])
                                             A[DECLARE_VAR, MD:(android.content.SharedPreferences, androidx.compose.runtime.MutableState):void (m)] call: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffold$3$2$1$$ExternalSyntheticLambda0.<init>(android.content.SharedPreferences, androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffold$3$2.1.invoke(androidx.compose.material3.adaptive.layout.AnimatedPaneScope, androidx.compose.runtime.Composer, int):void, file: classes22.dex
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
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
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
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffold$3$2$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 33 more
                                            */
                                        /*
                                            Method dump skipped, instruction units count: 1168
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffold$3$2.AnonymousClass1.invoke(androidx.compose.material3.adaptive.layout.AnimatedPaneScope, androidx.compose.runtime.Composer, int):void");
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$10$lambda$9$lambda$2$lambda$1(SharedPreferences $uiPrefs, MutableState $listCollapsed$delegate) {
                                        ChatSplitScaffoldKt.ChatSplitScaffold$lambda$11($listCollapsed$delegate, !ChatSplitScaffoldKt.ChatSplitScaffold$lambda$10($listCollapsed$delegate));
                                        $uiPrefs.edit().putBoolean("tablet_list_pane_collapsed", ChatSplitScaffoldKt.ChatSplitScaffold$lambda$10($listCollapsed$delegate)).apply();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$10$lambda$9$lambda$4$lambda$3(CoroutineScope $scope, MutableState $selectedSessionId$delegate, ThreePaneScaffoldNavigator $navigator) {
                                        $selectedSessionId$delegate.setValue(null);
                                        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new ChatSplitScaffoldKt$ChatSplitScaffold$3$2$1$1$1$2$1$1($navigator, null), 3, null);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$10$lambda$9$lambda$6$lambda$5(CoroutineScope $scope, MutableState $selectedSessionId$delegate, ThreePaneScaffoldNavigator $navigator, String targetId) {
                                        Intrinsics.checkNotNullParameter(targetId, "targetId");
                                        $selectedSessionId$delegate.setValue(targetId);
                                        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new ChatSplitScaffoldKt$ChatSplitScaffold$3$2$1$1$1$3$1$1($navigator, targetId, null), 3, null);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$10$lambda$9$lambda$8$lambda$7(SharedPreferences $uiPrefs, MutableState $listCollapsed$delegate) {
                                        ChatSplitScaffoldKt.ChatSplitScaffold$lambda$11($listCollapsed$delegate, !ChatSplitScaffoldKt.ChatSplitScaffold$lambda$10($listCollapsed$delegate));
                                        $uiPrefs.edit().putBoolean("tablet_list_pane_collapsed", ChatSplitScaffoldKt.ChatSplitScaffold$lambda$10($listCollapsed$delegate)).apply();
                                        return Unit.INSTANCE;
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ThreePaneScaffoldPaneScope threePaneScaffoldPaneScope, Composer composer, Integer num) {
                                    invoke(threePaneScaffoldPaneScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ThreePaneScaffoldPaneScope NavigableListDetailPaneScaffold, Composer $composer3, int $changed2) {
                                    Intrinsics.checkNotNullParameter(NavigableListDetailPaneScaffold, "$this$NavigableListDetailPaneScaffold");
                                    ComposerKt.sourceInformation($composer3, "C591@30544L5584,591@30531L5597:ChatSplitScaffold.kt#j3vj9k");
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-280907869, $changed2, -1, "com.openminis.app.ui.navigation.ChatSplitScaffold.<anonymous>.<anonymous>.<anonymous> (ChatSplitScaffold.kt:591)");
                                    }
                                    PaneKt.AnimatedPane(NavigableListDetailPaneScaffold, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1604568364, true, new AnonymousClass1(navigator, twoPane, listCollapsed$delegate, uiPrefs, detailPane, selectedSessionId$delegate, scope, openNewDraft), $composer3, 54), $composer3, ($changed2 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 15);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer2, 54), null, null, null, null, null, $composer2, 432, 248);
                            $composer2.startReplaceGroup(1940032578);
                            ComposerKt.sourceInformation($composer2, "707@36899L7,725@37779L617,725@37756L640,738@38634L195,708@36919L1948");
                            if (twoPane && !ChatSplitScaffold$lambda$10(listCollapsed$delegate)) {
                                ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object objConsume4 = $composer2.consume(localDensity2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                final Density density = (Density) objConsume4;
                                Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null);
                                float arg0$iv2 = ChatSplitScaffold$lambda$12(stateM143animateDpAsStateAjpBEmI);
                                float arg0$iv3 = DIVIDER_TOUCH_WIDTH;
                                Modifier modifierM892width3ABfNKs = SizeKt.m892width3ABfNKs(OffsetKt.m790offsetVpY3zN4$default(modifierFillMaxHeight$default, Dp.m7946constructorimpl(arg0$iv2 - Dp.m7946constructorimpl(arg0$iv3 / 2)), 0.0f, 2, null), DIVIDER_TOUCH_WIDTH);
                                PointerIcon systemIcon = PointerIcon.getSystemIcon(context, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW);
                                Intrinsics.checkNotNullExpressionValue(systemIcon, "getSystemIcon(...)");
                                Modifier modifierPointerHoverIcon$default = PointerIconKt.pointerHoverIcon$default(modifierM892width3ABfNKs, PointerIcon_androidKt.PointerIcon(systemIcon), false, 2, null);
                                Orientation orientation = Orientation.Horizontal;
                                $composer2.startReplaceGroup(1940061609);
                                ComposerKt.sourceInformation($composer2, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                boolean invalid$iv7 = $composer2.changed(listPaneWidth$delegate) | $composer2.changed(density);
                                Object it$iv8 = $composer2.rememberedValue();
                                if (invalid$iv7 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv8 = new Function1() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda14
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return ChatSplitScaffoldKt.ChatSplitScaffold$lambda$25$lambda$23$lambda$22(density, listPaneWidth$delegate, ((Float) obj2).floatValue());
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv8);
                                    it$iv8 = value$iv8;
                                }
                                $composer2.endReplaceGroup();
                                DraggableState draggableStateRememberDraggableState = DraggableKt.rememberDraggableState((Function1) it$iv8, $composer2, 0);
                                $composer2.startReplaceGroup(1940088547);
                                ComposerKt.sourceInformation($composer2, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                boolean invalid$iv8 = $composer2.changedInstance(uiPrefs) | $composer2.changed(listPaneWidth$delegate);
                                Object it$iv9 = $composer2.rememberedValue();
                                if (invalid$iv8 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv9 = (Function3) new ChatSplitScaffoldKt$ChatSplitScaffold$3$4$1(uiPrefs, listPaneWidth$delegate, null);
                                    $composer2.updateRememberedValue(value$iv9);
                                    it$iv9 = value$iv9;
                                }
                                $composer2.endReplaceGroup();
                                BoxKt.Box(DraggableKt.draggable(modifierPointerHoverIcon$default, draggableStateRememberDraggableState, orientation, (188 & 4) != 0, (188 & 8) != 0 ? null : null, (188 & 16) != 0 ? false : false, (188 & 32) != 0 ? DraggableKt.NoOpOnDragStarted : null, (188 & 64) != 0 ? DraggableKt.NoOpOnDragStopped : (Function3) it$iv9, (188 & 128) != 0 ? false : false), $composer2, 0);
                            }
                            $composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endMovableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda15
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return ChatSplitScaffoldKt.ChatSplitScaffold$lambda$26(initialSessionId, listPane, detailPane, onOpenSharedDraft, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            });
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final float ChatSplitScaffold$lambda$3(MutableState<Dp> mutableState) {
                        MutableState<Dp> $this$getValue$iv = mutableState;
                        return $this$getValue$iv.getValue().m7960unboximpl();
                    }

                    private static final void ChatSplitScaffold$lambda$4(MutableState<Dp> mutableState, float f) {
                        mutableState.setValue(Dp.m7944boximpl(f));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final MutableState ChatSplitScaffold$lambda$6$lambda$5(String $initialSessionId) {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default($initialSessionId, null, 2, null);
                    }

                    private static final String ChatSplitScaffold$lambda$7(MutableState<String> mutableState) {
                        MutableState<String> $this$getValue$iv = mutableState;
                        return $this$getValue$iv.getValue();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final boolean ChatSplitScaffold$lambda$10(MutableState<Boolean> mutableState) {
                        MutableState<Boolean> $this$getValue$iv = mutableState;
                        return $this$getValue$iv.getValue().booleanValue();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void ChatSplitScaffold$lambda$11(MutableState<Boolean> mutableState, boolean z) {
                        mutableState.setValue(Boolean.valueOf(z));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final float ChatSplitScaffold$lambda$12(State<Dp> state) {
                        Object thisObj$iv = state.getValue();
                        return ((Dp) thisObj$iv).m7960unboximpl();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit ChatSplitScaffold$lambda$17$lambda$16(CoroutineScope $scope, MutableState $selectedSessionId$delegate, ThreePaneScaffoldNavigator $navigator) {
                        String draft = ChatViewModelStore.newChatDraftId$default(ChatViewModelStore.INSTANCE, null, null, 3, null);
                        $selectedSessionId$delegate.setValue(draft);
                        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new ChatSplitScaffoldKt$ChatSplitScaffold$openNewDraft$1$1$1($navigator, draft, null), 3, null);
                        return Unit.INSTANCE;
                    }

                    private static final int ChatSplitScaffold$lambda$18(State<Integer> state) {
                        Object thisObj$iv = state.getValue();
                        return ((Number) thisObj$iv).intValue();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit ChatSplitScaffold$lambda$25$lambda$23$lambda$22(Density $density, MutableState $listPaneWidth$delegate, float deltaPx) {
                        float arg0$iv = ChatSplitScaffold$lambda$3($listPaneWidth$delegate);
                        float other$iv = $density.mo418toDpu2uoSUM(deltaPx);
                        ChatSplitScaffold$lambda$4($listPaneWidth$delegate, ((Dp) RangesKt.coerceIn(Dp.m7944boximpl(Dp.m7946constructorimpl(arg0$iv + other$iv)), Dp.m7944boximpl(LIST_PANE_MIN_WIDTH), Dp.m7944boximpl(LIST_PANE_MAX_WIDTH))).m7960unboximpl());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void NoConversationSelected(Function0<Unit> function0, boolean sidebarCollapsed, Composer $composer, final int $changed, final int i) {
                        Function0<Unit> function1;
                        final boolean sidebarCollapsed2;
                        final Function0<Unit> function2;
                        Composer $composer2 = $composer.startRestartGroup(1490600701);
                        ComposerKt.sourceInformation($composer2, "C(NoConversationSelected)764@39528L5569,764@39485L5612:ChatSplitScaffold.kt#j3vj9k");
                        int $dirty = $changed;
                        int i2 = i & 1;
                        if (i2 != 0) {
                            $dirty |= 6;
                            function1 = function0;
                        } else if (($changed & 6) == 0) {
                            function1 = function0;
                            $dirty |= $composer2.changedInstance(function1) ? 4 : 2;
                        } else {
                            function1 = function0;
                        }
                        int i3 = i & 2;
                        if (i3 != 0) {
                            $dirty |= 48;
                            sidebarCollapsed2 = sidebarCollapsed;
                        } else if (($changed & 48) == 0) {
                            sidebarCollapsed2 = sidebarCollapsed;
                            $dirty |= $composer2.changed(sidebarCollapsed2) ? 32 : 16;
                        } else {
                            sidebarCollapsed2 = sidebarCollapsed;
                        }
                        int $dirty2 = $dirty;
                        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            function2 = function1;
                        } else {
                            final Function0<Unit> function3 = i2 != 0 ? null : function1;
                            final boolean sidebarCollapsed3 = i3 != 0 ? false : sidebarCollapsed2;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1490600701, $dirty2, -1, "com.openminis.app.ui.navigation.NoConversationSelected (ChatSplitScaffold.kt:763)");
                            }
                            boolean sidebarCollapsed4 = sidebarCollapsed3;
                            function2 = function3;
                            SurfaceKt.m3075SurfaceT9BRK9s(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, 0L, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1564407256, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt.NoConversationSelected.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer3, int $changed2) {
                                    Function0<ComposeUiNode> function4;
                                    Composer $composer4;
                                    Function0<ComposeUiNode> function5;
                                    Object value$iv;
                                    float fM7960unboximpl;
                                    Function0<ComposeUiNode> function6;
                                    CompositionLocalMap localMap$iv$iv;
                                    ComposerKt.sourceInformation($composer3, "C768@39772L5319:ChatSplitScaffold.kt#j3vj9k");
                                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1564407256, $changed2, -1, "com.openminis.app.ui.navigation.NoConversationSelected.<anonymous> (ChatSplitScaffold.kt:768)");
                                        }
                                        Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        Function0<Unit> function7 = function3;
                                        final boolean z = sidebarCollapsed3;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                        Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                                        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                        int $changed$iv$iv = (6 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                        CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer3.startReusableNode();
                                        if ($composer3.getInserting()) {
                                            function4 = constructor;
                                            $composer3.createNode(function4);
                                        } else {
                                            function4 = constructor;
                                            $composer3.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                        }
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i4 = ($changed$iv$iv$iv >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                        int i5 = ((6 >> 6) & 112) | 6;
                                        BoxScope $this$invoke_u24lambda_u248 = BoxScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -2073043335, "C813@42069L3012:ChatSplitScaffold.kt#j3vj9k");
                                        $composer3.startReplaceGroup(-343970051);
                                        ComposerKt.sourceInformation($composer3, "782@40732L1318");
                                        if (function7 != null) {
                                            Modifier modifier$iv2 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.m873height3ABfNKs($this$invoke_u24lambda_u248.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopStart()), Dp.m7946constructorimpl(64)), Dp.m7946constructorimpl(4), 0.0f, 2, null);
                                            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                                            int $changed$iv$iv2 = (48 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer3.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer3.startReusableNode();
                                            if ($composer3.getInserting()) {
                                                function6 = constructor2;
                                                $composer3.createNode(function6);
                                            } else {
                                                function6 = constructor2;
                                                $composer3.useNode();
                                            }
                                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                                localMap$iv$iv = localMap$iv$iv3;
                                            } else {
                                                localMap$iv$iv = localMap$iv$iv3;
                                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                                }
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                int i7 = ((48 >> 6) & 112) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer3, 1000106742, "C791@41054L982,789@40985L1051:ChatSplitScaffold.kt#j3vj9k");
                                                $composer4 = $composer3;
                                                IconButtonKt.IconButton(function7, null, false, null, null, ComposableLambdaKt.rememberComposableLambda(1783274004, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$NoConversationSelected$1$1$1$1
                                                    @Override // kotlin.jvm.functions.Function2
                                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                        invoke(composer, num.intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(Composer $composer5, int $changed3) {
                                                        int i8;
                                                        ComposerKt.sourceInformation($composer5, "C796@41313L255,792@41072L950:ChatSplitScaffold.kt#j3vj9k");
                                                        if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(1783274004, $changed3, -1, "com.openminis.app.ui.navigation.NoConversationSelected.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatSplitScaffold.kt:792)");
                                                            }
                                                            ImageVector menu = MenuKt.getMenu(Icons.Filled.INSTANCE);
                                                            if (z) {
                                                                i8 = R.string.chat_show_sidebar;
                                                            } else {
                                                                i8 = R.string.chat_hide_sidebar;
                                                            }
                                                            IconKt.m2682Iconww6aTOc(menu, StringResources_androidKt.stringResource(i8, $composer5, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28)), 0L, $composer5, 384, 8);
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventEnd();
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        $composer5.skipToGroupEnd();
                                                    }
                                                }, $composer3, 54), $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                $composer4.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                            int i9 = ((48 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1000106742, "C791@41054L982,789@40985L1051:ChatSplitScaffold.kt#j3vj9k");
                                            $composer4 = $composer3;
                                            IconButtonKt.IconButton(function7, null, false, null, null, ComposableLambdaKt.rememberComposableLambda(1783274004, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$NoConversationSelected$1$1$1$1
                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                    invoke(composer, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer $composer5, int $changed3) {
                                                    int i10;
                                                    ComposerKt.sourceInformation($composer5, "C796@41313L255,792@41072L950:ChatSplitScaffold.kt#j3vj9k");
                                                    if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(1783274004, $changed3, -1, "com.openminis.app.ui.navigation.NoConversationSelected.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatSplitScaffold.kt:792)");
                                                        }
                                                        ImageVector menu = MenuKt.getMenu(Icons.Filled.INSTANCE);
                                                        if (z) {
                                                            i10 = R.string.chat_show_sidebar;
                                                        } else {
                                                            i10 = R.string.chat_hide_sidebar;
                                                        }
                                                        IconKt.m2682Iconww6aTOc(menu, StringResources_androidKt.stringResource(i10, $composer5, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28)), 0L, $composer5, 384, 8);
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventEnd();
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    $composer5.skipToGroupEnd();
                                                }
                                            }, $composer3, 54), $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            $composer4.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer4);
                                            ComposerKt.sourceInformationMarkerEnd($composer4);
                                            ComposerKt.sourceInformationMarkerEnd($composer4);
                                        } else {
                                            $composer4 = $composer3;
                                        }
                                        $composer4.endReplaceGroup();
                                        Modifier modifier$iv3 = PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(32));
                                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getCenter();
                                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
                                        Composer $composer5 = $composer4;
                                        ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer5, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                        int $changed$iv$iv3 = (438 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                                        CompositionLocalMap localMap$iv$iv4 = $composer5.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer5, modifier$iv3);
                                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer5.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer5.startReusableNode();
                                        if ($composer5.getInserting()) {
                                            function5 = constructor3;
                                            $composer5.createNode(function5);
                                        } else {
                                            function5 = constructor3;
                                            $composer5.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer5);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                                        }
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i10 = ($changed$iv$iv$iv3 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                        int i11 = ((438 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer5, 1002065167, "C829@42990L16,836@43511L7,837@43548L110,840@43686L236,846@43965L444,857@44422L30,862@44645L10,858@44465L262,866@44769L55,867@44864L10,868@44925L11,865@44740L331:ChatSplitScaffold.kt#j3vj9k");
                                        State soulMeta$delegate = SnapshotStateKt.collectAsState(SoulStore.INSTANCE.getCachedMetadata(), null, $composer5, 0, 1);
                                        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                        ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume = $composer5.consume(localDensity);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        Density density = (Density) objConsume;
                                        String icon = invoke$lambda$8$lambda$7$lambda$1(soulMeta$delegate).getIcon();
                                        $composer5.startReplaceGroup(1417815904);
                                        ComposerKt.sourceInformation($composer5, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                        boolean invalid$iv = $composer5.changed(icon);
                                        Object it$iv = $composer5.rememberedValue();
                                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                            value$iv = SoulIcon.INSTANCE.decode(invoke$lambda$8$lambda$7$lambda$1(soulMeta$delegate).getIcon());
                                            $composer5.updateRememberedValue(value$iv);
                                        } else {
                                            value$iv = it$iv;
                                        }
                                        Bitmap iconBitmap = (Bitmap) value$iv;
                                        $composer5.endReplaceGroup();
                                        $composer5.startReplaceGroup(1417820446);
                                        ComposerKt.sourceInformation($composer5, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                        boolean invalid$iv2 = $composer5.changed(iconBitmap) | $composer5.changed(density);
                                        Object it$iv2 = $composer5.rememberedValue();
                                        if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                            if (iconBitmap == null) {
                                                fM7960unboximpl = ChatSplitScaffoldKt.EMPTY_STATE_ICON_SIZE;
                                            } else {
                                                fM7960unboximpl = ((Dp) ComparisonsKt.minOf(Dp.m7944boximpl(ChatSplitScaffoldKt.EMPTY_STATE_ICON_SIZE), Dp.m7944boximpl(density.mo419toDpu2uoSUM(iconBitmap.getWidth())))).m7960unboximpl();
                                            }
                                            Object value$iv2 = Dp.m7944boximpl(fM7960unboximpl);
                                            $composer5.updateRememberedValue(value$iv2);
                                            it$iv2 = value$iv2;
                                        }
                                        float iconSize = ((Dp) it$iv2).m7960unboximpl();
                                        $composer5.endReplaceGroup();
                                        String icon2 = invoke$lambda$8$lambda$7$lambda$1(soulMeta$delegate).getIcon();
                                        long arg0$iv = density.mo424toSp0xMU5do(ChatSplitScaffoldKt.EMPTY_STATE_ICON_SIZE);
                                        TextUnitKt.m8153checkArithmeticR2X_6o(arg0$iv);
                                        SoulSettingsScreenKt.m12425SoulIconGlyph53ZIcWk(icon2, iconSize, TextUnitKt.pack(TextUnit.m8138getRawTypeimpl(arg0$iv), TextUnit.m8140getValueimpl(arg0$iv) * 0.82f), Brush.INSTANCE.m5164linearGradientmHitzGk((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(ChatScreenKt.getSparkleColor1()), Color.m5193boximpl(ChatScreenKt.getSparkleColor2())}), (14 & 2) != 0 ? Offset.INSTANCE.m4975getZeroF1C5BW0() : 0L, (14 & 4) != 0 ? Offset.INSTANCE.m4973getInfiniteF1C5BW0() : 0L, (14 & 8) != 0 ? TileMode.INSTANCE.m5593getClamp3opZhB0() : 0), $composer5, 3072, 0);
                                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer5, 6);
                                        String name = invoke$lambda$8$lambda$7$lambda$1(soulMeta$delegate).getName();
                                        if (StringsKt.isBlank(name)) {
                                            name = SoulMetadata.INSTANCE.getDEFAULT().getName();
                                        }
                                        TextKt.m3225Text4IGK_g(name, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getTitleLarge(), $composer5, 0, 0, 65022);
                                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.split_no_conversation_subtitle, $composer5, 0), PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(8), 0.0f, 0.0f, 13, null), MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getBodyMedium(), $composer5, 48, 0, 65016);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        $composer5.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        $composer3.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer3.skipToGroupEnd();
                                }

                                private static final SoulMetadata invoke$lambda$8$lambda$7$lambda$1(State<SoulMetadata> state) {
                                    Object thisObj$iv = state.getValue();
                                    return (SoulMetadata) thisObj$iv;
                                }
                            }, $composer2, 54), $composer2, 12582918, 126);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            sidebarCollapsed2 = sidebarCollapsed4;
                        }
                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ChatSplitScaffoldKt.NoConversationSelected$lambda$27(function2, sidebarCollapsed2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }

                    public static final String newDraftSessionId() {
                        return SubAgentsScreenKt.DRAFT_AGENT_ID + UUID.randomUUID();
                    }

                    public static final boolean isDraftSessionId(String id) {
                        return id != null && StringsKt.startsWith$default(id, SubAgentsScreenKt.DRAFT_AGENT_ID, false, 2, (Object) null);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static final void ChatSplitScaffoldRoute(final String str, final NavHostController navController, final ChatRepository chatRepository, final ProviderRepository providerRepository, final MemoryRepository memoryRepository, final SkillRepository skillRepository, final MCPRepository mcpRepository, Composer $composer, final int $changed) {
                        Ref.ObjectRef effectiveId;
                        boolean z;
                        Intrinsics.checkNotNullParameter(navController, "navController");
                        Intrinsics.checkNotNullParameter(chatRepository, "chatRepository");
                        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
                        Composer $composer2 = $composer.startRestartGroup(2056295750);
                        ComposerKt.sourceInformation($composer2, "C(ChatSplitScaffoldRoute)P(1,4!1,5,3,6)916@46957L14:ChatSplitScaffold.kt#j3vj9k");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer2.changed(str) ? 4 : 2;
                        }
                        if (($changed & 48) == 0) {
                            $dirty |= $composer2.changedInstance(navController) ? 32 : 16;
                        }
                        if (($changed & 384) == 0) {
                            $dirty |= ($changed & 512) == 0 ? $composer2.changed(chatRepository) : $composer2.changedInstance(chatRepository) ? 256 : 128;
                        }
                        if (($changed & 3072) == 0) {
                            $dirty |= $composer2.changedInstance(providerRepository) ? 2048 : 1024;
                        }
                        if (($changed & CpioConstants.C_ISBLK) == 0) {
                            $dirty |= $composer2.changedInstance(memoryRepository) ? 16384 : 8192;
                        }
                        if ((196608 & $changed) == 0) {
                            $dirty |= $composer2.changedInstance(skillRepository) ? 131072 : 65536;
                        }
                        if ((1572864 & $changed) == 0) {
                            $dirty |= $composer2.changedInstance(mcpRepository) ? 1048576 : 524288;
                        }
                        int $dirty2 = $dirty;
                        if ((599187 & $dirty2) != 599186 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2056295750, $dirty2, -1, "com.openminis.app.ui.navigation.ChatSplitScaffoldRoute (ChatSplitScaffold.kt:913)");
                            }
                            boolean z2 = false;
                            if (GlassNavigationKt.glassEnabled($composer2, 0)) {
                                $composer2.startReplaceGroup(-656488265);
                                ComposerKt.sourceInformation($composer2, "");
                                Ref.ObjectRef effectiveId2 = new Ref.ObjectRef();
                                effectiveId2.element = str;
                                $composer2.startReplaceGroup(-159713448);
                                ComposerKt.sourceInformation($composer2, "923@47428L7,924@47504L116,924@47464L156,928@47689L27");
                                $composer2.startReplaceGroup(-159713866);
                                ComposerKt.sourceInformation($composer2, "922@47371L18");
                                if (str == 0 && !shouldUseTwoPane($composer2, 0)) {
                                    z2 = true;
                                }
                                $composer2.endReplaceGroup();
                                if (!z2) {
                                    effectiveId = effectiveId2;
                                    z = true;
                                } else {
                                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object objConsume = $composer2.consume(localContext);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    Context ctx = (Context) objConsume;
                                    $composer2.startReplaceGroup(-159708613);
                                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                    boolean invalid$iv = $composer2.changedInstance(ctx);
                                    Object it$iv = $composer2.rememberedValue();
                                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv = (Function2) new ChatSplitScaffoldKt$ChatSplitScaffoldRoute$resolved$2$1(ctx, null);
                                        $composer2.updateRememberedValue(value$iv);
                                        it$iv = value$iv;
                                    }
                                    $composer2.endReplaceGroup();
                                    State resolved$delegate = SnapshotStateKt.produceState(GLASS_TARGET_PENDING, ctx, (Function2<? super ProduceStateScope<String>, ? super Continuation<? super Unit>, ? extends Object>) it$iv, $composer2, 6);
                                    if (Intrinsics.areEqual(ChatSplitScaffoldRoute$lambda$29(resolved$delegate), GLASS_TARGET_PENDING)) {
                                        BoxKt.Box(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), $composer2, 6);
                                        $composer2.endReplaceGroup();
                                        $composer2.endReplaceGroup();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                        if (scopeUpdateScopeEndRestartGroup != null) {
                                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda7
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return ChatSplitScaffoldKt.ChatSplitScaffoldRoute$lambda$30(str, navController, chatRepository, providerRepository, memoryRepository, skillRepository, mcpRepository, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                                }
                                            });
                                            return;
                                        }
                                        return;
                                    }
                                    effectiveId = effectiveId2;
                                    z = true;
                                    GlassChatTarget.INSTANCE.setListIsHome(Intrinsics.areEqual(ChatSplitScaffoldRoute$lambda$29(resolved$delegate), GLASS_TARGET_LIST));
                                    String it = ChatSplitScaffoldRoute$lambda$29(resolved$delegate);
                                    effectiveId.element = !Intrinsics.areEqual(it, GLASS_TARGET_LIST) ? it : 0;
                                }
                                $composer2.endReplaceGroup();
                                $composer2.startMovableGroup(-159694402, effectiveId.element);
                                ComposerKt.sourceInformation($composer2, "935@48045L260,935@47998L307");
                                final Ref.ObjectRef objectRef = effectiveId;
                                GlassNavigationKt.GlassDrawerHost(navController, chatRepository, ComposableLambdaKt.rememberComposableLambda(175608842, z, new Function3<Function0<? extends Unit>, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt.ChatSplitScaffoldRoute.3
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0, Composer composer, Integer num) {
                                        invoke((Function0<Unit>) function0, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Function0<Unit> openDrawer, Composer $composer3, int $changed2) {
                                        Intrinsics.checkNotNullParameter(openDrawer, "openDrawer");
                                        ComposerKt.sourceInformation($composer3, "C936@48077L214:ChatSplitScaffold.kt#j3vj9k");
                                        int $dirty3 = $changed2;
                                        if (($changed2 & 6) == 0) {
                                            $dirty3 |= $composer3.changedInstance(openDrawer) ? 4 : 2;
                                        }
                                        if (($dirty3 & 19) != 18 || !$composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(175608842, $dirty3, -1, "com.openminis.app.ui.navigation.ChatSplitScaffoldRoute.<anonymous>.<anonymous> (ChatSplitScaffold.kt:936)");
                                            }
                                            ChatSplitScaffoldKt.ChatSplitScaffoldRouteContent(objectRef.element, navController, chatRepository, providerRepository, memoryRepository, skillRepository, mcpRepository, openDrawer, $composer3, ($dirty3 << 21) & 29360128);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer3.skipToGroupEnd();
                                    }
                                }, $composer2, 54), $composer2, (($dirty2 >> 3) & 14) | 384 | (($dirty2 >> 3) & 112));
                                $composer2.endMovableGroup();
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(-655180530);
                                ComposerKt.sourceInformation($composer2, "943@48337L189");
                                ChatSplitScaffoldRouteContent(str, navController, chatRepository, providerRepository, memoryRepository, skillRepository, mcpRepository, null, $composer2, ($dirty2 & 14) | 12582912 | ($dirty2 & 112) | ($dirty2 & 896) | ($dirty2 & 7168) | (57344 & $dirty2) | (458752 & $dirty2) | (3670016 & $dirty2));
                                $composer2.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ChatSplitScaffoldKt.ChatSplitScaffoldRoute$lambda$32(str, navController, chatRepository, providerRepository, memoryRepository, skillRepository, mcpRepository, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }

                    private static final String ChatSplitScaffoldRoute$lambda$29(State<String> state) {
                        Object thisObj$iv = state.getValue();
                        return (String) thisObj$iv;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void ChatSplitScaffoldRouteContent(final String initialSessionId, final NavHostController navController, final ChatRepository chatRepository, final ProviderRepository providerRepository, final MemoryRepository memoryRepository, final SkillRepository skillRepository, final MCPRepository mcpRepository, final Function0<Unit> function0, Composer $composer, final int $changed) {
                        Composer $composer2 = $composer.startRestartGroup(-968291169);
                        ComposerKt.sourceInformation($composer2, "C(ChatSplitScaffoldRouteContent)P(1,4!1,6,3,7)971@49477L1946,1002@51446L4463,966@49285L171,964@49193L6723:ChatSplitScaffold.kt#j3vj9k");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer2.changed(initialSessionId) ? 4 : 2;
                        }
                        if (($changed & 48) == 0) {
                            $dirty |= $composer2.changedInstance(navController) ? 32 : 16;
                        }
                        if (($changed & 384) == 0) {
                            $dirty |= ($changed & 512) == 0 ? $composer2.changed(chatRepository) : $composer2.changedInstance(chatRepository) ? 256 : 128;
                        }
                        if (($changed & 3072) == 0) {
                            $dirty |= $composer2.changedInstance(providerRepository) ? 2048 : 1024;
                        }
                        if (($changed & CpioConstants.C_ISBLK) == 0) {
                            $dirty |= $composer2.changedInstance(memoryRepository) ? 16384 : 8192;
                        }
                        if ((196608 & $changed) == 0) {
                            $dirty |= $composer2.changedInstance(skillRepository) ? 131072 : 65536;
                        }
                        if ((1572864 & $changed) == 0) {
                            $dirty |= $composer2.changedInstance(mcpRepository) ? 1048576 : 524288;
                        }
                        if ((12582912 & $changed) == 0) {
                            $dirty |= $composer2.changedInstance(function0) ? 8388608 : 4194304;
                        }
                        int $dirty2 = $dirty;
                        if ((4793491 & $dirty2) != 4793490 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-968291169, $dirty2, -1, "com.openminis.app.ui.navigation.ChatSplitScaffoldRouteContent (ChatSplitScaffold.kt:963)");
                            }
                            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(766798032, true, new Function5<String, String, Function1<? super String, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt.ChatSplitScaffoldRouteContent.1

                                /* JADX INFO: renamed from: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$1$1, reason: invalid class name and collision with other inner class name */
                                /* JADX INFO: compiled from: ChatSplitScaffold.kt */
                                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                static final class C02571 implements Function2<Composer, Integer, Unit> {
                                    final /* synthetic */ ChatRepository $chatRepository;
                                    final /* synthetic */ String $draftPlaceholderId;
                                    final /* synthetic */ NavHostController $navController;
                                    final /* synthetic */ Function1<String, Unit> $onSessionSelected;
                                    final /* synthetic */ Function0<Unit> $openDrawer;
                                    final /* synthetic */ ProviderRepository $providerRepository;
                                    final /* synthetic */ String $selectedSessionId;

                                    /* JADX WARN: Multi-variable type inference failed */
                                    C02571(ChatRepository chatRepository, ProviderRepository providerRepository, Function1<? super String, Unit> function1, NavHostController navHostController, String str, String str2, Function0<Unit> function0) {
                                        this.$chatRepository = chatRepository;
                                        this.$providerRepository = providerRepository;
                                        this.$onSessionSelected = function1;
                                        this.$navController = navHostController;
                                        this.$selectedSessionId = str;
                                        this.$draftPlaceholderId = str2;
                                        this.$openDrawer = function0;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                        invoke(composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer, int $changed) {
                                        ComposerKt.sourceInformation($composer, "C983@50262L47,984@50348L51,985@50439L56,986@50536L194,990@50766L49,991@50849L56,992@50947L54,993@51040L46,973@49647L1754:ChatSplitScaffold.kt#j3vj9k");
                                        if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(785518134, $changed, -1, "com.openminis.app.ui.navigation.ChatSplitScaffoldRouteContent.<anonymous>.<anonymous> (ChatSplitScaffold.kt:973)");
                                            }
                                            ChatRepository chatRepository = this.$chatRepository;
                                            ProviderRepository providerRepository = this.$providerRepository;
                                            Function1<String, Unit> function1 = this.$onSessionSelected;
                                            Function1<String, Unit> function2 = this.$onSessionSelected;
                                            $composer.startReplaceGroup(1974441695);
                                            ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                            boolean invalid$iv = $composer.changedInstance(this.$navController);
                                            final NavHostController navHostController = this.$navController;
                                            Object it$iv = $composer.rememberedValue();
                                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$1$1$$ExternalSyntheticLambda0
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return ChatSplitScaffoldKt.AnonymousClass1.C02571.invoke$lambda$1$lambda$0(navHostController);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv);
                                                it$iv = value$iv;
                                            }
                                            Function0 function0 = (Function0) it$iv;
                                            $composer.endReplaceGroup();
                                            $composer.startReplaceGroup(1974444451);
                                            ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                            boolean invalid$iv2 = $composer.changedInstance(this.$navController);
                                            final NavHostController navHostController2 = this.$navController;
                                            Object it$iv2 = $composer.rememberedValue();
                                            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$1$1$$ExternalSyntheticLambda1
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return ChatSplitScaffoldKt.AnonymousClass1.C02571.invoke$lambda$3$lambda$2(navHostController2);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv2);
                                                it$iv2 = value$iv2;
                                            }
                                            Function0 function3 = (Function0) it$iv2;
                                            $composer.endReplaceGroup();
                                            $composer.startReplaceGroup(1974447368);
                                            ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                            boolean invalid$iv3 = $composer.changedInstance(this.$navController);
                                            final NavHostController navHostController3 = this.$navController;
                                            Object it$iv3 = $composer.rememberedValue();
                                            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$1$1$$ExternalSyntheticLambda2
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return ChatSplitScaffoldKt.AnonymousClass1.C02571.invoke$lambda$5$lambda$4(navHostController3);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv3);
                                                it$iv3 = value$iv3;
                                            }
                                            Function0 function4 = (Function0) it$iv3;
                                            $composer.endReplaceGroup();
                                            $composer.startReplaceGroup(1974450610);
                                            ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                            boolean invalid$iv4 = $composer.changedInstance(this.$navController);
                                            final NavHostController navHostController4 = this.$navController;
                                            Object it$iv4 = $composer.rememberedValue();
                                            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                                                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$1$1$$ExternalSyntheticLambda3
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return ChatSplitScaffoldKt.AnonymousClass1.C02571.invoke$lambda$7$lambda$6(navHostController4);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv4);
                                                it$iv4 = value$iv4;
                                            }
                                            Function0 function5 = (Function0) it$iv4;
                                            $composer.endReplaceGroup();
                                            $composer.startReplaceGroup(1974457825);
                                            ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                            boolean invalid$iv5 = $composer.changedInstance(this.$navController);
                                            final NavHostController navHostController5 = this.$navController;
                                            Object value$iv5 = $composer.rememberedValue();
                                            if (invalid$iv5 || value$iv5 == Composer.INSTANCE.getEmpty()) {
                                                value$iv5 = new Function0() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$1$1$$ExternalSyntheticLambda4
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return ChatSplitScaffoldKt.AnonymousClass1.C02571.invoke$lambda$9$lambda$8(navHostController5);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv5);
                                            }
                                            Function0 function6 = (Function0) value$iv5;
                                            $composer.endReplaceGroup();
                                            $composer.startReplaceGroup(1974460488);
                                            ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                            boolean invalid$iv6 = $composer.changedInstance(this.$navController);
                                            final NavHostController navHostController6 = this.$navController;
                                            Object it$iv5 = $composer.rememberedValue();
                                            if (invalid$iv6 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                                                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$1$1$$ExternalSyntheticLambda5
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return ChatSplitScaffoldKt.AnonymousClass1.C02571.invoke$lambda$11$lambda$10(navHostController6);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv6);
                                                it$iv5 = value$iv6;
                                            }
                                            Function0 function7 = (Function0) it$iv5;
                                            $composer.endReplaceGroup();
                                            $composer.startReplaceGroup(1974463622);
                                            ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                            boolean invalid$iv7 = $composer.changedInstance(this.$navController);
                                            final NavHostController navHostController7 = this.$navController;
                                            Object it$iv6 = $composer.rememberedValue();
                                            if (invalid$iv7 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                                                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$1$1$$ExternalSyntheticLambda6
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return ChatSplitScaffoldKt.AnonymousClass1.C02571.invoke$lambda$13$lambda$12(navHostController7);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv7);
                                                it$iv6 = value$iv7;
                                            }
                                            Function0 function8 = (Function0) it$iv6;
                                            $composer.endReplaceGroup();
                                            $composer.startReplaceGroup(1974466590);
                                            ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                            boolean invalid$iv8 = $composer.changedInstance(this.$navController);
                                            final NavHostController navHostController8 = this.$navController;
                                            Object it$iv7 = $composer.rememberedValue();
                                            if (invalid$iv8 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                                                Object value$iv8 = new Function1() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$1$1$$ExternalSyntheticLambda7
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return ChatSplitScaffoldKt.AnonymousClass1.C02571.invoke$lambda$15$lambda$14(navHostController8, (String) obj);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv8);
                                                it$iv7 = value$iv8;
                                            }
                                            $composer.endReplaceGroup();
                                            SessionListScreenKt.SessionListScreen(chatRepository, providerRepository, function1, function2, function0, function3, function4, function5, function6, function7, function8, (Function1) it$iv7, this.$selectedSessionId, this.$draftPlaceholderId, this.$openDrawer, $composer, 0, 0, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer.skipToGroupEnd();
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$1$lambda$0(NavHostController $navController) {
                                        SafeNavigateKt.safeNavigate$default($navController, Routes.SETTINGS, null, 2, null);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$3$lambda$2(NavHostController $navController) {
                                        SafeNavigateKt.safeNavigate$default($navController, Routes.ADD_PROVIDER, null, 2, null);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$5$lambda$4(NavHostController $navController) {
                                        SafeNavigateKt.safeNavigate$default($navController, Routes.ONBOARDING_MODELS, null, 2, null);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$7$lambda$6(NavHostController $navController) {
                                        SavedStateHandle savedStateHandle;
                                        NavBackStackEntry currentBackStackEntry = $navController.getCurrentBackStackEntry();
                                        if (currentBackStackEntry != null && (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) != null) {
                                            savedStateHandle.set(Routes.BACKUP_INITIAL_TAB_KEY, 1);
                                        }
                                        SafeNavigateKt.safeNavigate$default($navController, "backup", null, 2, null);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$9$lambda$8(NavHostController $navController) {
                                        SafeNavigateKt.safeNavigate$default($navController, Routes.terminal$default(Routes.INSTANCE, null, null, 3, null), null, 2, null);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$11$lambda$10(NavHostController $navController) {
                                        SafeNavigateKt.safeNavigate$default($navController, Routes.ROOTFS_MANAGEMENT, null, 2, null);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$13$lambda$12(NavHostController $navController) {
                                        SafeNavigateKt.safeNavigate$default($navController, Routes.SCHEDULED_TASKS, null, 2, null);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$15$lambda$14(NavHostController $navController, String route) {
                                        Intrinsics.checkNotNullParameter(route, "route");
                                        SafeNavigateKt.safeNavigate$default($navController, route, null, 2, null);
                                        return Unit.INSTANCE;
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function5
                                public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Function1<? super String, ? extends Unit> function1, Composer composer, Integer num) {
                                    invoke(str, str2, (Function1<? super String, Unit>) function1, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(String selectedSessionId, String draftPlaceholderId, Function1<? super String, Unit> onSessionSelected, Composer $composer3, int $changed2) {
                                    Intrinsics.checkNotNullParameter(onSessionSelected, "onSessionSelected");
                                    ComposerKt.sourceInformation($composer3, "CP(2)972@49603L1810,972@49549L1864:ChatSplitScaffold.kt#j3vj9k");
                                    int $dirty3 = $changed2;
                                    if (($changed2 & 6) == 0) {
                                        $dirty3 |= $composer3.changed(selectedSessionId) ? 4 : 2;
                                    }
                                    if (($changed2 & 48) == 0) {
                                        $dirty3 |= $composer3.changed(draftPlaceholderId) ? 32 : 16;
                                    }
                                    if (($changed2 & 384) == 0) {
                                        $dirty3 |= $composer3.changedInstance(onSessionSelected) ? 256 : 128;
                                    }
                                    int $dirty4 = $dirty3;
                                    if (($dirty4 & 1171) != 1170 || !$composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(766798032, $dirty4, -1, "com.openminis.app.ui.navigation.ChatSplitScaffoldRouteContent.<anonymous> (ChatSplitScaffold.kt:972)");
                                        }
                                        ChatSplitScaffoldKt.GlassListPaneFrame(function0 != null, navController, ComposableLambdaKt.rememberComposableLambda(785518134, true, new C02571(chatRepository, providerRepository, onSessionSelected, navController, selectedSessionId, draftPlaceholderId, function0), $composer3, 54), $composer3, 384);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer3.skipToGroupEnd();
                                }
                            }, $composer2, 54);
                            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1806318006, true, new AnonymousClass2(function0, navController, chatRepository, providerRepository, memoryRepository, skillRepository, mcpRepository), $composer2, 54);
                            $composer2.startReplaceGroup(-532916803);
                            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                            boolean invalid$iv = $composer2.changedInstance(navController);
                            Object it$iv = $composer2.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda16
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatSplitScaffoldKt.ChatSplitScaffoldRouteContent$lambda$36$lambda$35(navController, (String) obj);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer2.endReplaceGroup();
                            ChatSplitScaffold(initialSessionId, composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, (Function1) it$iv, $composer2, ($dirty2 & 14) | 432);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda17
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ChatSplitScaffoldKt.ChatSplitScaffoldRouteContent$lambda$37(initialSessionId, navController, chatRepository, providerRepository, memoryRepository, skillRepository, mcpRepository, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit ChatSplitScaffoldRouteContent$lambda$36$lambda$35(NavHostController $navController, String draft) {
                        Intrinsics.checkNotNullParameter(draft, "draft");
                        $navController.navigate(Routes.INSTANCE.chat(draft), new Function1() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatSplitScaffoldKt.ChatSplitScaffoldRouteContent$lambda$36$lambda$35$lambda$34((NavOptionsBuilder) obj);
                            }
                        });
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit ChatSplitScaffoldRouteContent$lambda$36$lambda$35$lambda$34(NavOptionsBuilder navigate) {
                        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
                        navigate.popUpTo(OmegaRoutes.HOME, new Function1() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatSplitScaffoldKt.ChatSplitScaffoldRouteContent$lambda$36$lambda$35$lambda$34$lambda$33((PopUpToBuilder) obj);
                            }
                        });
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit ChatSplitScaffoldRouteContent$lambda$36$lambda$35$lambda$34$lambda$33(PopUpToBuilder popUpTo) {
                        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
                        popUpTo.setInclusive(false);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$2, reason: invalid class name */
                    /* JADX INFO: compiled from: ChatSplitScaffold.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function8<String, Function0<? extends Unit>, Function0<? extends Unit>, Function1<? super String, ? extends Unit>, Function0<? extends Unit>, Boolean, Composer, Integer, Unit> {
                        final /* synthetic */ ChatRepository $chatRepository;
                        final /* synthetic */ MCPRepository $mcpRepository;
                        final /* synthetic */ MemoryRepository $memoryRepository;
                        final /* synthetic */ NavHostController $navController;
                        final /* synthetic */ Function0<Unit> $openDrawer;
                        final /* synthetic */ ProviderRepository $providerRepository;
                        final /* synthetic */ SkillRepository $skillRepository;

                        AnonymousClass2(Function0<Unit> function0, NavHostController navHostController, ChatRepository chatRepository, ProviderRepository providerRepository, MemoryRepository memoryRepository, SkillRepository skillRepository, MCPRepository mCPRepository) {
                            this.$openDrawer = function0;
                            this.$navController = navHostController;
                            this.$chatRepository = chatRepository;
                            this.$providerRepository = providerRepository;
                            this.$memoryRepository = memoryRepository;
                            this.$skillRepository = skillRepository;
                            this.$mcpRepository = mCPRepository;
                        }

                        @Override // kotlin.jvm.functions.Function8
                        public /* bridge */ /* synthetic */ Unit invoke(String str, Function0<? extends Unit> function0, Function0<? extends Unit> function1, Function1<? super String, ? extends Unit> function2, Function0<? extends Unit> function3, Boolean bool, Composer composer, Integer num) {
                            invoke(str, (Function0<Unit>) function0, (Function0<Unit>) function1, (Function1<? super String, Unit>) function2, (Function0<Unit>) function3, bool.booleanValue(), composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(final String sessionId, Function0<Unit> onBackInPane, Function0<Unit> onNewChatInPane, Function1<? super String, Unit> onMoveToInPane, Function0<Unit> function0, boolean sidebarCollapsed, Composer $composer, int $changed) {
                            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                            Intrinsics.checkNotNullParameter(onBackInPane, "onBackInPane");
                            Intrinsics.checkNotNullParameter(onNewChatInPane, "onNewChatInPane");
                            Intrinsics.checkNotNullParameter(onMoveToInPane, "onMoveToInPane");
                            ComposerKt.sourceInformation($composer, "CP(4!1,2)1011@51958L3941,1011@51908L3991:ChatSplitScaffold.kt#j3vj9k");
                            int $dirty = $changed;
                            if (($changed & 6) == 0) {
                                $dirty |= $composer.changed(sessionId) ? 4 : 2;
                            }
                            if (($changed & 48) == 0) {
                                $dirty |= $composer.changedInstance(onBackInPane) ? 32 : 16;
                            }
                            if (($changed & 384) == 0) {
                                $dirty |= $composer.changedInstance(onNewChatInPane) ? 256 : 128;
                            }
                            if (($changed & 3072) == 0) {
                                $dirty |= $composer.changedInstance(onMoveToInPane) ? 2048 : 1024;
                            }
                            if (($changed & CpioConstants.C_ISBLK) == 0) {
                                $dirty |= $composer.changedInstance(function0) ? 16384 : 8192;
                            }
                            if ((196608 & $changed) == 0) {
                                $dirty |= $composer.changed(sidebarCollapsed) ? 131072 : 65536;
                            }
                            int $dirty2 = $dirty;
                            if ((599187 & $dirty2) != 599186 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1806318006, $dirty2, -1, "com.openminis.app.ui.navigation.ChatSplitScaffoldRouteContent.<anonymous> (ChatSplitScaffold.kt:1005)");
                                }
                                $composer.startReplaceGroup(876192954);
                                ComposerKt.sourceInformation($composer, "1005@51680L18");
                                boolean z = (this.$openDrawer == null || ChatSplitScaffoldKt.shouldUseTwoPane($composer, 0)) ? false : true;
                                $composer.endReplaceGroup();
                                boolean glassPhoneChat = z;
                                $composer.startReplaceGroup(876194765);
                                ComposerKt.sourceInformation($composer, "1007@51785L100,1007@51774L111");
                                if (this.$openDrawer != null) {
                                    $composer.startReplaceGroup(876197109);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                    boolean invalid$iv = ($dirty2 & 14) == 4;
                                    Object it$iv = $composer.rememberedValue();
                                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return ChatSplitScaffoldKt.AnonymousClass2.invoke$lambda$1$lambda$0(sessionId);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv);
                                        it$iv = value$iv;
                                    }
                                    $composer.endReplaceGroup();
                                    EffectsKt.SideEffect((Function0) it$iv, $composer, 0);
                                }
                                $composer.endReplaceGroup();
                                ChatSplitScaffoldKt.GlassChatPaneFrame(glassPhoneChat, this.$navController, ComposableLambdaKt.rememberComposableLambda(-1985053546, true, new C02582(glassPhoneChat, this.$openDrawer, sessionId, this.$chatRepository, this.$providerRepository, this.$memoryRepository, this.$skillRepository, this.$mcpRepository, onBackInPane, function0, sidebarCollapsed, onNewChatInPane, this.$navController, onMoveToInPane), $composer, 54), $composer, 384);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer.skipToGroupEnd();
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(String $sessionId) {
                            GlassChatTarget.INSTANCE.setLastShown($sessionId);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$2$2, reason: invalid class name and collision with other inner class name */
                        /* JADX INFO: compiled from: ChatSplitScaffold.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class C02582 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ ChatRepository $chatRepository;
                            final /* synthetic */ boolean $glassPhoneChat;
                            final /* synthetic */ MCPRepository $mcpRepository;
                            final /* synthetic */ MemoryRepository $memoryRepository;
                            final /* synthetic */ NavHostController $navController;
                            final /* synthetic */ Function0<Unit> $onBackInPane;
                            final /* synthetic */ Function1<String, Unit> $onMoveToInPane;
                            final /* synthetic */ Function0<Unit> $onNewChatInPane;
                            final /* synthetic */ Function0<Unit> $onToggleSidebar;
                            final /* synthetic */ Function0<Unit> $openDrawer;
                            final /* synthetic */ ProviderRepository $providerRepository;
                            final /* synthetic */ String $sessionId;
                            final /* synthetic */ boolean $sidebarCollapsed;
                            final /* synthetic */ SkillRepository $skillRepository;

                            /* JADX WARN: Multi-variable type inference failed */
                            C02582(boolean z, Function0<Unit> function0, String str, ChatRepository chatRepository, ProviderRepository providerRepository, MemoryRepository memoryRepository, SkillRepository skillRepository, MCPRepository mCPRepository, Function0<Unit> function1, Function0<Unit> function2, boolean z2, Function0<Unit> function3, NavHostController navHostController, Function1<? super String, Unit> function4) {
                                this.$glassPhoneChat = z;
                                this.$openDrawer = function0;
                                this.$sessionId = str;
                                this.$chatRepository = chatRepository;
                                this.$providerRepository = providerRepository;
                                this.$memoryRepository = memoryRepository;
                                this.$skillRepository = skillRepository;
                                this.$mcpRepository = mCPRepository;
                                this.$onBackInPane = function1;
                                this.$onToggleSidebar = function2;
                                this.$sidebarCollapsed = z2;
                                this.$onNewChatInPane = function3;
                                this.$navController = navHostController;
                                this.$onMoveToInPane = function4;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer, int $changed) {
                                ComposerKt.sourceInformation($composer, "C1029@53021L18,1042@53899L106,1045@54051L187,1052@54434L110,1062@55098L40,1063@55176L59,1064@55274L73,1065@55387L219,1070@55645L51,1071@55736L63,1012@51998L3889:ChatSplitScaffold.kt#j3vj9k");
                                if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1985053546, $changed, -1, "com.openminis.app.ui.navigation.ChatSplitScaffoldRouteContent.<anonymous>.<anonymous> (ChatSplitScaffold.kt:1012)");
                                    }
                                    boolean zShouldUseTwoPane = ChatSplitScaffoldKt.shouldUseTwoPane($composer, 0);
                                    Function0<Unit> function0 = this.$glassPhoneChat ? this.$openDrawer : null;
                                    String str = this.$sessionId;
                                    ChatRepository chatRepository = this.$chatRepository;
                                    ProviderRepository providerRepository = this.$providerRepository;
                                    MemoryRepository memoryRepository = this.$memoryRepository;
                                    SkillRepository skillRepository = this.$skillRepository;
                                    MCPRepository mCPRepository = this.$mcpRepository;
                                    Function0<Unit> function1 = this.$onBackInPane;
                                    Function0<Unit> function2 = this.$onToggleSidebar;
                                    boolean z = this.$sidebarCollapsed;
                                    Function0<Unit> function3 = this.$onNewChatInPane;
                                    $composer.startReplaceGroup(1974558138);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                    boolean invalid$iv = $composer.changed(this.$sessionId) | $composer.changedInstance(this.$navController);
                                    final NavHostController navHostController = this.$navController;
                                    final String str2 = this.$sessionId;
                                    Object value$iv = $composer.rememberedValue();
                                    if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                                        value$iv = new Function0() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$2$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return ChatSplitScaffoldKt.AnonymousClass2.C02582.invoke$lambda$1$lambda$0(navHostController, str2);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv);
                                    }
                                    Function0 function4 = (Function0) value$iv;
                                    $composer.endReplaceGroup();
                                    $composer.startReplaceGroup(1974563083);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                    boolean invalid$iv2 = $composer.changedInstance(this.$navController) | $composer.changed(this.$sessionId);
                                    final NavHostController navHostController2 = this.$navController;
                                    final String str3 = this.$sessionId;
                                    Object it$iv = $composer.rememberedValue();
                                    if (invalid$iv2 || it$iv == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$2$2$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return ChatSplitScaffoldKt.AnonymousClass2.C02582.invoke$lambda$3$lambda$2(navHostController2, str3, (String) obj);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv2);
                                        it$iv = value$iv2;
                                    }
                                    Function1 function5 = (Function1) it$iv;
                                    $composer.endReplaceGroup();
                                    $composer.startReplaceGroup(1974575262);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                    boolean invalid$iv3 = $composer.changedInstance(this.$navController);
                                    final NavHostController navHostController3 = this.$navController;
                                    Object it$iv2 = $composer.rememberedValue();
                                    if (invalid$iv3 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$2$2$$ExternalSyntheticLambda2
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return ChatSplitScaffoldKt.AnonymousClass2.C02582.invoke$lambda$5$lambda$4(navHostController3, (String) obj);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv3);
                                        it$iv2 = value$iv3;
                                    }
                                    Function1 function6 = (Function1) it$iv2;
                                    $composer.endReplaceGroup();
                                    $composer.startReplaceGroup(1974596440);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                    boolean invalid$iv4 = $composer.changed(this.$onMoveToInPane);
                                    final Function1<String, Unit> function7 = this.$onMoveToInPane;
                                    Object it$iv3 = $composer.rememberedValue();
                                    if (invalid$iv4 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$2$2$$ExternalSyntheticLambda3
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return ChatSplitScaffoldKt.AnonymousClass2.C02582.invoke$lambda$7$lambda$6(function7, (String) obj);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv4);
                                        it$iv3 = value$iv4;
                                    }
                                    Function1 function8 = (Function1) it$iv3;
                                    $composer.endReplaceGroup();
                                    $composer.startReplaceGroup(1974598955);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                    boolean invalid$iv5 = $composer.changedInstance(this.$navController) | $composer.changed(this.$sessionId);
                                    final NavHostController navHostController4 = this.$navController;
                                    final String str4 = this.$sessionId;
                                    Object value$iv5 = $composer.rememberedValue();
                                    if (invalid$iv5 || value$iv5 == Composer.INSTANCE.getEmpty()) {
                                        value$iv5 = new Function0() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$2$2$$ExternalSyntheticLambda4
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return ChatSplitScaffoldKt.AnonymousClass2.C02582.invoke$lambda$9$lambda$8(navHostController4, str4);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv5);
                                    }
                                    Function0 function9 = (Function0) value$iv5;
                                    $composer.endReplaceGroup();
                                    $composer.startReplaceGroup(1974602105);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                    boolean invalid$iv6 = $composer.changedInstance(this.$navController) | $composer.changed(this.$sessionId);
                                    final NavHostController navHostController5 = this.$navController;
                                    final String str5 = this.$sessionId;
                                    Object it$iv4 = $composer.rememberedValue();
                                    if (invalid$iv6 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$2$2$$ExternalSyntheticLambda5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return ChatSplitScaffoldKt.AnonymousClass2.C02582.invoke$lambda$11$lambda$10(navHostController5, str5, (String) obj);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv6);
                                        it$iv4 = value$iv6;
                                    }
                                    Function1 function10 = (Function1) it$iv4;
                                    $composer.endReplaceGroup();
                                    $composer.startReplaceGroup(1974605867);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                    boolean invalid$iv7 = $composer.changed(this.$sessionId) | $composer.changedInstance(this.$navController);
                                    final String str6 = this.$sessionId;
                                    final NavHostController navHostController6 = this.$navController;
                                    Object it$iv5 = $composer.rememberedValue();
                                    if (invalid$iv7 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv7 = new Function1() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$2$2$$ExternalSyntheticLambda6
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return ChatSplitScaffoldKt.AnonymousClass2.C02582.invoke$lambda$13$lambda$12(str6, navHostController6, (FileItem) obj);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv7);
                                        it$iv5 = value$iv7;
                                    }
                                    Function1 function11 = (Function1) it$iv5;
                                    $composer.endReplaceGroup();
                                    $composer.startReplaceGroup(1974613955);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                    boolean invalid$iv8 = $composer.changedInstance(this.$navController);
                                    final NavHostController navHostController7 = this.$navController;
                                    Object it$iv6 = $composer.rememberedValue();
                                    if (invalid$iv8 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$2$2$$ExternalSyntheticLambda7
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return ChatSplitScaffoldKt.AnonymousClass2.C02582.invoke$lambda$15$lambda$14(navHostController7);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv8);
                                        it$iv6 = value$iv8;
                                    }
                                    Function0 function12 = (Function0) it$iv6;
                                    $composer.endReplaceGroup();
                                    $composer.startReplaceGroup(1974616879);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                                    boolean invalid$iv9 = $composer.changedInstance(this.$navController);
                                    final NavHostController navHostController8 = this.$navController;
                                    Object it$iv7 = $composer.rememberedValue();
                                    if (invalid$iv9 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv9 = new Function1() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRouteContent$2$2$$ExternalSyntheticLambda8
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return ChatSplitScaffoldKt.AnonymousClass2.C02582.invoke$lambda$17$lambda$16(navHostController8, (String) obj);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv9);
                                        it$iv7 = value$iv9;
                                    }
                                    $composer.endReplaceGroup();
                                    ChatScreenKt.ChatScreen(str, chatRepository, providerRepository, memoryRepository, skillRepository, mCPRepository, function1, zShouldUseTwoPane, function0, function2, z, function3, function4, function5, function6, function8, function9, function10, function11, function12, (Function1) it$iv7, null, $composer, 0, 0, 0, 2097152);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer.skipToGroupEnd();
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(NavHostController $navController, String $sessionId) {
                                SafeNavigateKt.safeNavigate$default($navController, Routes.terminal$default(Routes.INSTANCE, null, $sessionId, 1, null), null, 2, null);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$3$lambda$2(NavHostController $navController, String $sessionId, String command) {
                                Intrinsics.checkNotNullParameter(command, "command");
                                SafeNavigateKt.safeNavigate$default($navController, Routes.INSTANCE.terminal(command, $sessionId), null, 2, null);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$5$lambda$4(NavHostController $navController, String childId) {
                                Intrinsics.checkNotNullParameter(childId, "childId");
                                SafeNavigateKt.safeNavigate$default($navController, Routes.INSTANCE.agentTranscript(childId), null, 2, null);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$7$lambda$6(Function1 $onMoveToInPane, String targetId) {
                                Intrinsics.checkNotNullParameter(targetId, "targetId");
                                $onMoveToInPane.invoke(targetId);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$9$lambda$8(NavHostController $navController, String $sessionId) {
                                SafeNavigateKt.safeNavigate$default($navController, Routes.chatFiles$default(Routes.INSTANCE, $sessionId, null, 2, null), null, 2, null);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$11$lambda$10(NavHostController $navController, String $sessionId, String path) {
                                Intrinsics.checkNotNullParameter(path, "path");
                                SafeNavigateKt.safeNavigate$default($navController, Routes.INSTANCE.chatFiles($sessionId, path), null, 2, null);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$13$lambda$12(String $sessionId, NavHostController $navController, FileItem item) {
                                Intrinsics.checkNotNullParameter(item, "item");
                                FilePreviewHolder.INSTANCE.setCurrentItem(item);
                                FilePreviewHolder.INSTANCE.setCurrentSessionId($sessionId);
                                SafeNavigateKt.safeNavigate$default($navController, Routes.FILE_PREVIEW, null, 2, null);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$15$lambda$14(NavHostController $navController) {
                                SafeNavigateKt.safeNavigate$default($navController, Routes.MODEL_GROUPS, null, 2, null);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$17$lambda$16(NavHostController $navController, String id) {
                                Intrinsics.checkNotNullParameter(id, "id");
                                SafeNavigateKt.safeNavigate$default($navController, Routes.INSTANCE.providerDetail(id), null, 2, null);
                                return Unit.INSTANCE;
                            }
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void GlassChatPaneFrame(final boolean enabled, final NavHostController navController, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
                        Composer $composer2 = $composer.startRestartGroup(600052157);
                        ComposerKt.sourceInformation($composer2, "C(GlassChatPaneFrame)P(1,2)1097@56603L412,1097@56591L424,1107@57085L48,1108@57141L13,1106@57047L107:ChatSplitScaffold.kt#j3vj9k");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer2.changed(enabled) ? 4 : 2;
                        }
                        if (($changed & 48) == 0) {
                            $dirty |= $composer2.changedInstance(navController) ? 32 : 16;
                        }
                        if (($changed & 384) == 0) {
                            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
                        }
                        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(600052157, $dirty, -1, "com.openminis.app.ui.navigation.GlassChatPaneFrame (ChatSplitScaffold.kt:1090)");
                            }
                            $composer2.startReplaceGroup(1712259549);
                            ComposerKt.sourceInformation($composer2, "1092@56368L9");
                            if (!enabled) {
                                function2.invoke($composer2, Integer.valueOf(($dirty >> 6) & 14));
                                $composer2.endReplaceGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return ChatSplitScaffoldKt.GlassChatPaneFrame$lambda$38(enabled, navController, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            $composer2.endReplaceGroup();
                            $composer2.startReplaceGroup(1712268195);
                            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                            boolean invalid$iv = $composer2.changedInstance(navController);
                            Object it$iv = $composer2.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda9
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ChatSplitScaffoldKt.GlassChatPaneFrame$lambda$40$lambda$39(navController);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer2.endReplaceGroup();
                            BackHandlerKt.BackHandler(false, (Function0) it$iv, $composer2, 0, 1);
                            $composer2.startReplaceGroup(1712283255);
                            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                            boolean invalid$iv2 = $composer2.changedInstance(navController);
                            Object it$iv2 = $composer2.rememberedValue();
                            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda10
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatSplitScaffoldKt.GlassChatPaneFrame$lambda$42$lambda$41(navController, (GlassTab) obj);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer2.endReplaceGroup();
                            GlassTabBarKt.GlassChatTabFrame((Function1) it$iv2, ComposableLambdaKt.rememberComposableLambda(2042601565, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt.GlassChatPaneFrame.4
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer3, int $changed2) {
                                    ComposerKt.sourceInformation($composer3, "C1108@57143L9:ChatSplitScaffold.kt#j3vj9k");
                                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                        $composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2042601565, $changed2, -1, "com.openminis.app.ui.navigation.GlassChatPaneFrame.<anonymous> (ChatSplitScaffold.kt:1108)");
                                    }
                                    function2.invoke($composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer2, 54), $composer2, 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ChatSplitScaffoldKt.GlassChatPaneFrame$lambda$43(enabled, navController, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit GlassChatPaneFrame$lambda$40$lambda$39(NavHostController $navController) {
                        NavDestination destination;
                        NavBackStackEntry previousBackStackEntry = $navController.getPreviousBackStackEntry();
                        String prev = (previousBackStackEntry == null || (destination = previousBackStackEntry.getDestination()) == null) ? null : destination.getRoute();
                        boolean listBelow = Intrinsics.areEqual(prev, Routes.SESSION_LIST) && GlassChatTarget.INSTANCE.getListIsHome();
                        if (prev == null || (Intrinsics.areEqual(prev, Routes.SESSION_LIST) && !listBelow)) {
                            OmegaNavKt.navigateToOmegaTab($navController, 0);
                        } else {
                            $navController.popBackStack();
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit GlassChatPaneFrame$lambda$42$lambda$41(NavHostController $navController, GlassTab tab) {
                        Intrinsics.checkNotNullParameter(tab, "tab");
                        GlassNavigationKt.navigateToGlassTab($navController, tab);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void GlassListPaneFrame(final boolean glass, final NavHostController navController, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
                        Composer $composer2 = $composer.startRestartGroup(394181507);
                        ComposerKt.sourceInformation($composer2, "C(GlassListPaneFrame)P(1,2)1124@57593L48,1126@57678L13,1122@57498L193:ChatSplitScaffold.kt#j3vj9k");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer2.changed(glass) ? 4 : 2;
                        }
                        if (($changed & 48) == 0) {
                            $dirty |= $composer2.changedInstance(navController) ? 32 : 16;
                        }
                        if (($changed & 384) == 0) {
                            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
                        }
                        int $dirty2 = $dirty;
                        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(394181507, $dirty2, -1, "com.openminis.app.ui.navigation.GlassListPaneFrame (ChatSplitScaffold.kt:1117)");
                            }
                            $composer2.startReplaceGroup(903512725);
                            ComposerKt.sourceInformation($composer2, "1119@57436L9");
                            if (!glass) {
                                function2.invoke($composer2, Integer.valueOf(($dirty2 >> 6) & 14));
                                $composer2.endReplaceGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return ChatSplitScaffoldKt.GlassListPaneFrame$lambda$44(glass, navController, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            $composer2.endReplaceGroup();
                            GlassTab glassTab = GlassTab.CHATS;
                            $composer2.startReplaceGroup(903518449);
                            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSplitScaffold.kt#9igjgp");
                            boolean invalid$iv = $composer2.changedInstance(navController);
                            Object it$iv = $composer2.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatSplitScaffoldKt.GlassListPaneFrame$lambda$46$lambda$45(navController, (GlassTab) obj);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer2.endReplaceGroup();
                            GlassTabBarKt.GlassTabShell(glassTab, (Function1) it$iv, false, false, ComposableLambdaKt.rememberComposableLambda(-971707820, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt.GlassListPaneFrame.3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
                                    invoke(boxScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(BoxScope GlassTabShell, Composer $composer3, int $changed2) {
                                    Intrinsics.checkNotNullParameter(GlassTabShell, "$this$GlassTabShell");
                                    ComposerKt.sourceInformation($composer3, "C1126@57680L9:ChatSplitScaffold.kt#j3vj9k");
                                    if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                                        $composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-971707820, $changed2, -1, "com.openminis.app.ui.navigation.GlassListPaneFrame.<anonymous> (ChatSplitScaffold.kt:1126)");
                                    }
                                    function2.invoke($composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer2, 54), $composer2, 24966, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.navigation.ChatSplitScaffoldKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ChatSplitScaffoldKt.GlassListPaneFrame$lambda$47(glass, navController, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit GlassListPaneFrame$lambda$46$lambda$45(NavHostController $navController, GlassTab tab) {
                        Intrinsics.checkNotNullParameter(tab, "tab");
                        GlassNavigationKt.navigateToGlassTab($navController, tab);
                        return Unit.INSTANCE;
                    }
                }
