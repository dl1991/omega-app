package com.openminis.app.ui.browser;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.automirrored.filled.ArrowForwardKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.ComputerKt;
import androidx.compose.material.icons.filled.DownloadKt;
import androidx.compose.material.icons.filled.EditKt;
import androidx.compose.material.icons.filled.LanguageKt;
import androidx.compose.material.icons.filled.PhoneAndroidKt;
import androidx.compose.material.icons.filled.RefreshKt;
import androidx.compose.material3.BadgeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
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
import com.openminis.app.R;
import com.openminis.app.browser.BrowserHistoryStore;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.browser.BrowserUseManager;
import com.openminis.app.browser.UserAgentProfile;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import com.openminis.app.ui.chat.StandardChatSheetKt;
import com.openminis.app.ui.components.DecorativeAnimationKt;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: BrowserSheet.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes29.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001aK\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001aA\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000eH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a%\u0010\u001f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u0010\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\tH\u0002¨\u0006%²\u0006\u0010\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'X\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020*X\u008a\u0084\u0002²\u0006\n\u0010+\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\u0010\u0010/\u001a\b\u0012\u0004\u0012\u0002000'X\u008a\u0084\u0002²\u0006\f\u00101\u001a\u0004\u0018\u000102X\u008a\u0084\u0002"}, d2 = {"BrowserSheet", "", "tabPool", "Lcom/openminis/app/browser/BrowserTabPool;", "onDismiss", "Lkotlin/Function0;", "(Lcom/openminis/app/browser/BrowserTabPool;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TabChip", "title", "", "isSelected", "", "showClose", "accent", "Landroidx/compose/ui/graphics/Color;", "onClick", "onClose", "TabChip-uDo3WH8", "(Ljava/lang/String;ZZJLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ToolbarIcon", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "contentDesc", "enabled", "tint", "ToolbarIcon-M8YrEPQ", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/Color;Landroidx/compose/runtime/Composer;II)V", "BrowserAddressBarIcon", "isLoading", "BrowserAddressBarIcon-RPmYEkk", "(ZJLandroidx/compose/runtime/Composer;I)V", "AgentBrowsingOverlay", "onTakeover", "AgentBrowsingOverlay-Iv8Zu3U", "(JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "normalizeURLInput", "input", "app_githubDebug", "tabs", "", "Lcom/openminis/app/browser/BrowserTabPool$Tab;", "selectedTabId", "", "urlInput", "showHistory", "showSettings", "showDownloads", "downloadEntries", "Lcom/openminis/app/browser/BrowserTabPool$DownloadEntry;", "activeDownload", "Lcom/openminis/app/browser/BrowserTabPool$DownloadUiState;"}, k = 2, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
public final class BrowserSheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AgentBrowsingOverlay_Iv8Zu3U$lambda$39(long j, Function0 function0, int i, Composer composer, int i2) {
        m55AgentBrowsingOverlayIv8Zu3U(j, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserAddressBarIcon_RPmYEkk$lambda$32(boolean z, long j, int i, Composer composer, int i2) {
        m56BrowserAddressBarIconRPmYEkk(z, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserSheet$lambda$27(BrowserTabPool browserTabPool, Function0 function0, int i, Composer composer, int i2) {
        BrowserSheet(browserTabPool, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabChip_uDo3WH8$lambda$29(String str, boolean z, boolean z2, long j, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        m57TabChipuDo3WH8(str, z, z2, j, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolbarIcon_M8YrEPQ$lambda$30(ImageVector imageVector, String str, boolean z, Function0 function0, Color color, int i, int i2, Composer composer, int i3) {
        m58ToolbarIconM8YrEPQ(imageVector, str, z, function0, color, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void BrowserSheet(BrowserTabPool tabPool, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object next;
        String str;
        UserAgentProfile userAgentProfile;
        MutableState mutableState;
        Composer $composer2;
        final BrowserTabPool browserTabPool;
        String str2;
        final MutableState showHistory$delegate;
        BrowserUseManager manager;
        BrowserUseManager manager2;
        BrowserUseManager manager3;
        BrowserUseManager manager4;
        String str3;
        BrowserUseManager manager5;
        BrowserUseManager manager6;
        BrowserTabPool.Tab it;
        Intrinsics.checkNotNullParameter(tabPool, "tabPool");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer3 = $composer.startRestartGroup(-947728673);
        ComposerKt.sourceInformation($composer3, "C(BrowserSheet)P(1)97@4577L16,98@4641L16,99@4674L24,100@4730L7,101@4799L7,102@4848L7,113@5591L16,116@5739L51,117@5814L34,118@5873L34,120@6003L34,121@6083L16,123@6132L11,124@6188L11,125@6252L11,131@6573L60,131@6552L81,139@6923L172,148@7253L734,163@7995L13723,145@7101L14617,482@22723L24,480@22646L112:BrowserSheet.kt#3hn1to");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(tabPool) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            browserTabPool = tabPool;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-947728673, $dirty2, -1, "com.openminis.app.ui.browser.BrowserSheet (BrowserSheet.kt:96)");
            }
            State tabs$delegate = SnapshotStateKt.collectAsState(tabPool.getTabs(), (CoroutineContext) null, $composer3, 0, 1);
            State selectedTabId$delegate = SnapshotStateKt.collectAsState(tabPool.getSelectedTabId(), (CoroutineContext) null, $composer3, 0, 1);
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
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalSoftwareKeyboardController();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SoftwareKeyboardController keyboardController = (SoftwareKeyboardController) objConsume2;
            CompositionLocal this_$iv3 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer3.consume(this_$iv3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            FocusManager focusManager = (FocusManager) objConsume3;
            Iterator<T> it2 = BrowserSheet$lambda$0(tabs$delegate).iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    it = (BrowserTabPool.Tab) next;
                }
            } while (!(it.getId() == BrowserSheet$lambda$1(selectedTabId$delegate)));
            final BrowserTabPool.Tab selectedTab = (BrowserTabPool.Tab) next;
            StateFlow currentURL = (selectedTab == null || (manager6 = selectedTab.getManager()) == null) ? null : manager6.getCurrentURL();
            $composer3.startReplaceGroup(-510386159);
            ComposerKt.sourceInformation($composer3, "105@4971L16");
            State stateCollectAsState = currentURL == null ? null : SnapshotStateKt.collectAsState(currentURL, (CoroutineContext) null, $composer3, 0, 1);
            $composer3.endReplaceGroup();
            String str4 = "";
            if (stateCollectAsState == null || (str = (String) stateCollectAsState.getValue()) == null) {
                str = "";
            }
            String currentURL2 = str;
            StateFlow pageTitle = (selectedTab == null || (manager5 = selectedTab.getManager()) == null) ? null : manager5.getPageTitle();
            $composer3.startReplaceGroup(-510383503);
            ComposerKt.sourceInformation($composer3, "106@5054L16");
            State stateCollectAsState2 = pageTitle == null ? null : SnapshotStateKt.collectAsState(pageTitle, (CoroutineContext) null, $composer3, 0, 1);
            $composer3.endReplaceGroup();
            if (stateCollectAsState2 != null && (str3 = (String) stateCollectAsState2.getValue()) != null) {
                str4 = str3;
            }
            String pageTitle2 = str4;
            StateFlow stateFlowIsLoading = (selectedTab == null || (manager4 = selectedTab.getManager()) == null) ? null : manager4.isLoading();
            $composer3.startReplaceGroup(-510380847);
            ComposerKt.sourceInformation($composer3, "107@5137L16");
            State stateCollectAsState3 = stateFlowIsLoading == null ? null : SnapshotStateKt.collectAsState(stateFlowIsLoading, (CoroutineContext) null, $composer3, 0, 1);
            $composer3.endReplaceGroup();
            boolean isLoading = stateCollectAsState3 != null ? ((Boolean) stateCollectAsState3.getValue()).booleanValue() : false;
            StateFlow canGoBack = (selectedTab == null || (manager3 = selectedTab.getManager()) == null) ? null : manager3.getCanGoBack();
            $composer3.startReplaceGroup(-510378095);
            ComposerKt.sourceInformation($composer3, "108@5223L16");
            State stateCollectAsState4 = canGoBack == null ? null : SnapshotStateKt.collectAsState(canGoBack, (CoroutineContext) null, $composer3, 0, 1);
            $composer3.endReplaceGroup();
            boolean canGoBack2 = stateCollectAsState4 != null ? ((Boolean) stateCollectAsState4.getValue()).booleanValue() : false;
            StateFlow canGoForward = (selectedTab == null || (manager2 = selectedTab.getManager()) == null) ? null : manager2.getCanGoForward();
            $composer3.startReplaceGroup(-510375151);
            ComposerKt.sourceInformation($composer3, "109@5315L16");
            State stateCollectAsState5 = canGoForward == null ? null : SnapshotStateKt.collectAsState(canGoForward, (CoroutineContext) null, $composer3, 0, 1);
            $composer3.endReplaceGroup();
            boolean canGoForward2 = stateCollectAsState5 != null ? ((Boolean) stateCollectAsState5.getValue()).booleanValue() : false;
            boolean isAgentBusy = tabPool.isAgentBusy();
            UserAgentProfile defaultProfile = (UserAgentProfile) SnapshotStateKt.collectAsState(tabPool.getCurrentUserAgentProfile(), (CoroutineContext) null, $composer3, 0, 1).getValue();
            StateFlow profileFlow = (selectedTab == null || (manager = selectedTab.getManager()) == null) ? null : manager.getProfileFlow();
            $composer3.startReplaceGroup(-510363599);
            ComposerKt.sourceInformation($composer3, "114@5676L16");
            State stateCollectAsState6 = profileFlow == null ? null : SnapshotStateKt.collectAsState(profileFlow, (CoroutineContext) null, $composer3, 0, 1);
            $composer3.endReplaceGroup();
            if (stateCollectAsState6 == null || (userAgentProfile = (UserAgentProfile) stateCollectAsState6.getValue()) == null) {
                userAgentProfile = defaultProfile;
            }
            UserAgentProfile userAgentProfile2 = userAgentProfile;
            $composer3.startReplaceGroup(-510361548);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSheet.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(currentURL2);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(currentURL2, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv = mutableStateMutableStateOf$default;
            }
            MutableState urlInput$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-510359165);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSheet.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            MutableState showHistory$delegate2 = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-510357277);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSheet.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            final MutableState showSettings$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-510353117);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSheet.kt#9igjgp");
            Object value$iv3 = $composer3.rememberedValue();
            if (value$iv3 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
            }
            final MutableState showDownloads$delegate = (MutableState) value$iv3;
            $composer3.endReplaceGroup();
            State downloadEntries$delegate = SnapshotStateKt.collectAsState(tabPool.getDownloads(), (CoroutineContext) null, $composer3, 0, 1);
            long accent = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU();
            long secondaryBg = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU();
            long tertiaryBg = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainerHigh-0d7_KjU();
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-510334851);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSheet.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(tabs$delegate) | $composer3.changedInstance(tabPool);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (Function2) new BrowserSheetKt$BrowserSheet$1$1(tabPool, tabs$delegate, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) it$iv4, $composer3, 6);
            $composer3.startReplaceGroup(-510323539);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSheet.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new NestedScrollConnection() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$webViewScrollGuard$1$1
                    /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
                    public long m71onPreScrollOzD1aCk(long available, int source) {
                        return available;
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            BrowserSheetKt$BrowserSheet$webViewScrollGuard$1$1 webViewScrollGuard = (BrowserSheetKt$BrowserSheet$webViewScrollGuard$1$1) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-510316525);
            ComposerKt.sourceInformation($composer3, "*146@7156L38");
            String strStringResource = pageTitle2;
            if (strStringResource.length() == 0) {
                mutableState = null;
                strStringResource = StringResources_androidKt.stringResource(R.string.browser_title, $composer3, 0);
            } else {
                mutableState = null;
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            StandardChatSheetKt.StandardChatSheet(strStringResource, function0, ComposableLambdaKt.rememberComposableLambda(-588225342, true, new AnonymousClass3(showSettings$delegate, userAgentProfile2), $composer3, 54), 0.0f, (Function0) null, ComposableLambdaKt.rememberComposableLambda(499363397, true, new AnonymousClass4(tertiaryBg, secondaryBg, isLoading, webViewScrollGuard, tabPool, isAgentBusy, scope, tabs$delegate, selectedTabId$delegate, accent, showHistory$delegate2, selectedTab, urlInput$delegate, keyboardController, focusManager, currentURL2, canGoBack2, canGoForward2, downloadEntries$delegate, showDownloads$delegate), $composer2, 54), $composer2, ($dirty2 & 112) | 196992, 24);
            $composer2.startReplaceGroup(-509849930);
            ComposerKt.sourceInformation($composer2, "457@21831L25,455@21753L114");
            if (BrowserSheet$lambda$13(showDownloads$delegate)) {
                $composer2.startReplaceGroup(-509846630);
                str2 = "CC(remember):BrowserSheet.kt#9igjgp";
                ComposerKt.sourceInformation($composer2, str2);
                Object it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return BrowserSheetKt.BrowserSheet$lambda$20$lambda$19(showDownloads$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    it$iv6 = value$iv6;
                }
                $composer2.endReplaceGroup();
                browserTabPool = tabPool;
                BrowserDownloadsSheetKt.BrowserDownloadsSheet(browserTabPool, (Function0) it$iv6, $composer2, ($dirty2 & 14) | 48);
            } else {
                browserTabPool = tabPool;
                str2 = "CC(remember):BrowserSheet.kt#9igjgp";
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-509844386);
            ComposerKt.sourceInformation($composer2, "468@22320L226,475@22572L23,462@21906L700");
            if (BrowserSheet$lambda$7(showHistory$delegate2)) {
                BrowserHistoryStore companion = BrowserHistoryStore.Companion.getInstance(context);
                $composer2.startReplaceGroup(-509830781);
                ComposerKt.sourceInformation($composer2, str2);
                boolean invalid$iv3 = $composer2.changedInstance(scope) | $composer2.changedInstance(selectedTab) | $composer2.changedInstance(browserTabPool);
                Object it$iv7 = $composer2.rememberedValue();
                if (invalid$iv3 || it$iv7 == Composer.Companion.getEmpty()) {
                    showHistory$delegate = showHistory$delegate2;
                    Object value$iv7 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj) {
                            return BrowserSheetKt.BrowserSheet$lambda$22$lambda$21(scope, selectedTab, browserTabPool, showHistory$delegate, (String) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                    it$iv7 = value$iv7;
                } else {
                    showHistory$delegate = showHistory$delegate2;
                }
                Function1 function1 = (Function1) it$iv7;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-509822920);
                ComposerKt.sourceInformation($composer2, str2);
                Object it$iv8 = $composer2.rememberedValue();
                if (it$iv8 == Composer.Companion.getEmpty()) {
                    Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return BrowserSheetKt.BrowserSheet$lambda$24$lambda$23(showHistory$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv8);
                    it$iv8 = value$iv8;
                }
                $composer2.endReplaceGroup();
                BrowserHistorySheetKt.BrowserHistorySheet(companion, function1, (Function0) it$iv8, $composer2, 384);
            }
            $composer2.endReplaceGroup();
            if (BrowserSheet$lambda$10(showSettings$delegate)) {
                $composer2.startReplaceGroup(-509818087);
                ComposerKt.sourceInformation($composer2, str2);
                Object it$iv9 = $composer2.rememberedValue();
                if (it$iv9 == Composer.Companion.getEmpty()) {
                    Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return BrowserSheetKt.BrowserSheet$lambda$26$lambda$25(showSettings$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv9);
                    it$iv9 = value$iv9;
                }
                $composer2.endReplaceGroup();
                BrowserSettingsSheetKt.BrowserSettingsSheet(browserTabPool, (Function0) it$iv9, $composer2, ($dirty2 & 14) | 48);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return BrowserSheetKt.BrowserSheet$lambda$27(browserTabPool, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<BrowserTabPool.Tab> BrowserSheet$lambda$0(State<? extends List<BrowserTabPool.Tab>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int BrowserSheet$lambda$1(State<Integer> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BrowserSheet$lambda$4(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserSheet$lambda$5(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    private static final boolean BrowserSheet$lambda$7(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserSheet$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean BrowserSheet$lambda$10(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserSheet$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean BrowserSheet$lambda$13(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserSheet$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<BrowserTabPool.DownloadEntry> BrowserSheet$lambda$15(State<? extends List<BrowserTabPool.DownloadEntry>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$3, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserSheet.kt */
    @Metadata(k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showSettings$delegate;
        final /* synthetic */ UserAgentProfile $userAgentProfile;

        AnonymousClass3(MutableState<Boolean> mutableState, UserAgentProfile userAgentProfile) {
            this.$showSettings$delegate = mutableState;
            this.$userAgentProfile = userAgentProfile;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showSettings$delegate) {
            BrowserSheetKt.BrowserSheet$lambda$11($showSettings$delegate, true);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C151@7430L23,151@7455L522,151@7409L568:BrowserSheet.kt#3hn1to");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-588225342, $changed, -1, "com.openminis.app.ui.browser.BrowserSheet.<anonymous> (BrowserSheet.kt:151)");
            }
            $composer.startReplaceGroup(-1863668745);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showSettings$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$3$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return BrowserSheetKt.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            final UserAgentProfile userAgentProfile = this.$userAgentProfile;
            IconButtonKt.IconButton((Function0) it$iv, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(608139615, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.BrowserSheetKt.BrowserSheet.3.2

                /* JADX INFO: renamed from: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$3$2$WhenMappings */
                /* JADX INFO: compiled from: BrowserSheet.kt */
                @Metadata(k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[UserAgentProfile.values().length];
                        try {
                            iArr[UserAgentProfile.MOBILE_CHROME.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                        }
                        try {
                            iArr[UserAgentProfile.DESKTOP_CHROME.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                        }
                        try {
                            iArr[UserAgentProfile.CUSTOM.ordinal()] = 3;
                        } catch (NoSuchFieldError e3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void invoke(Composer $composer2, int $changed2) throws NoWhenBranchMatchedException {
                    ImageVector phoneAndroid;
                    ComposerKt.sourceInformation($composer2, "C158@7826L47,159@7916L11,152@7473L490:BrowserSheet.kt#3hn1to");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(608139615, $changed2, -1, "com.openminis.app.ui.browser.BrowserSheet.<anonymous>.<anonymous> (BrowserSheet.kt:152)");
                        }
                        switch (WhenMappings.$EnumSwitchMapping$0[userAgentProfile.ordinal()]) {
                            case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                                phoneAndroid = PhoneAndroidKt.getPhoneAndroid(Icons.INSTANCE.getDefault());
                                break;
                            case 2:
                                phoneAndroid = ComputerKt.getComputer(Icons.INSTANCE.getDefault());
                                break;
                            case 3:
                                phoneAndroid = EditKt.getEdit(Icons.INSTANCE.getDefault());
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        IconKt.Icon-ww6aTOc(phoneAndroid, StringResources_androidKt.stringResource(R.string.browser_settings_title, $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer2, 0, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 196614, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserSheet.kt */
    @Metadata(k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ long $accent;
        final /* synthetic */ boolean $canGoBack;
        final /* synthetic */ boolean $canGoForward;
        final /* synthetic */ String $currentURL;
        final /* synthetic */ State<List<BrowserTabPool.DownloadEntry>> $downloadEntries$delegate;
        final /* synthetic */ FocusManager $focusManager;
        final /* synthetic */ boolean $isAgentBusy;
        final /* synthetic */ boolean $isLoading;
        final /* synthetic */ SoftwareKeyboardController $keyboardController;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ long $secondaryBg;
        final /* synthetic */ BrowserTabPool.Tab $selectedTab;
        final /* synthetic */ State<Integer> $selectedTabId$delegate;
        final /* synthetic */ MutableState<Boolean> $showDownloads$delegate;
        final /* synthetic */ MutableState<Boolean> $showHistory$delegate;
        final /* synthetic */ BrowserTabPool $tabPool;
        final /* synthetic */ State<List<BrowserTabPool.Tab>> $tabs$delegate;
        final /* synthetic */ long $tertiaryBg;
        final /* synthetic */ MutableState<String> $urlInput$delegate;
        final /* synthetic */ BrowserSheetKt$BrowserSheet$webViewScrollGuard$1$1 $webViewScrollGuard;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(long j, long j2, boolean z, BrowserSheetKt$BrowserSheet$webViewScrollGuard$1$1 browserSheetKt$BrowserSheet$webViewScrollGuard$1$1, BrowserTabPool browserTabPool, boolean z2, CoroutineScope coroutineScope, State<? extends List<BrowserTabPool.Tab>> state, State<Integer> state2, long j3, MutableState<Boolean> mutableState, BrowserTabPool.Tab tab, MutableState<String> mutableState2, SoftwareKeyboardController softwareKeyboardController, FocusManager focusManager, String str, boolean z3, boolean z4, State<? extends List<BrowserTabPool.DownloadEntry>> state3, MutableState<Boolean> mutableState3) {
            this.$tertiaryBg = j;
            this.$secondaryBg = j2;
            this.$isLoading = z;
            this.$webViewScrollGuard = browserSheetKt$BrowserSheet$webViewScrollGuard$1$1;
            this.$tabPool = browserTabPool;
            this.$isAgentBusy = z2;
            this.$scope = coroutineScope;
            this.$tabs$delegate = state;
            this.$selectedTabId$delegate = state2;
            this.$accent = j3;
            this.$showHistory$delegate = mutableState;
            this.$selectedTab = tab;
            this.$urlInput$delegate = mutableState2;
            this.$keyboardController = softwareKeyboardController;
            this.$focusManager = focusManager;
            this.$currentURL = str;
            this.$canGoBack = z3;
            this.$canGoForward = z4;
            this.$downloadEntries$delegate = state3;
            this.$showDownloads$delegate = mutableState3;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0835  */
        /* JADX WARN: Code duplicated, block: B:103:0x0841  */
        /* JADX WARN: Code duplicated, block: B:104:0x0847  */
        /* JADX WARN: Code duplicated, block: B:131:0x0a84  */
        /* JADX WARN: Code duplicated, block: B:132:0x0a86  */
        /* JADX WARN: Code duplicated, block: B:134:0x0a89  */
        /* JADX WARN: Code duplicated, block: B:137:0x0afc  */
        /* JADX WARN: Code duplicated, block: B:143:0x0b2f  */
        /* JADX WARN: Code duplicated, block: B:147:0x0ba8  */
        /* JADX WARN: Code duplicated, block: B:150:0x0c56  */
        /* JADX WARN: Code duplicated, block: B:153:0x0c62  */
        /* JADX WARN: Code duplicated, block: B:154:0x0c68  */
        /* JADX WARN: Code duplicated, block: B:165:0x0d05  */
        /* JADX WARN: Code duplicated, block: B:167:0x0d0f  */
        /* JADX WARN: Code duplicated, block: B:168:0x0d11  */
        /* JADX WARN: Code duplicated, block: B:170:0x0d14  */
        /* JADX WARN: Code duplicated, block: B:171:0x0d47  */
        /* JADX WARN: Code duplicated, block: B:173:0x0dc6  */
        /* JADX WARN: Code duplicated, block: B:176:0x0dd2  */
        /* JADX WARN: Code duplicated, block: B:177:0x0dd8  */
        /* JADX WARN: Code duplicated, block: B:180:0x0e0b  */
        /* JADX WARN: Code duplicated, block: B:184:0x0e21 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:188:0x0e75  */
        /* JADX WARN: Code duplicated, block: B:189:0x0e8d  */
        /* JADX WARN: Code duplicated, block: B:193:0x0f0f  */
        /* JADX WARN: Code duplicated, block: B:199:0x0f31  */
        /* JADX WARN: Code duplicated, block: B:201:0x0f49  */
        /* JADX WARN: Code duplicated, block: B:204:0x0f83  */
        /* JADX WARN: Code duplicated, block: B:205:0x0f8e  */
        /* JADX WARN: Code duplicated, block: B:207:0x103d  */
        /* JADX WARN: Code duplicated, block: B:210:0x1049  */
        /* JADX WARN: Code duplicated, block: B:211:0x104f  */
        /* JADX WARN: Code duplicated, block: B:222:0x115e  */
        /* JADX WARN: Code duplicated, block: B:231:0x11de  */
        /* JADX WARN: Code duplicated, block: B:235:0x12e4  */
        /* JADX WARN: Code duplicated, block: B:238:0x12f0  */
        /* JADX WARN: Code duplicated, block: B:239:0x12f6  */
        /* JADX WARN: Code duplicated, block: B:252:0x139f  */
        /* JADX WARN: Code duplicated, block: B:265:0x1408  */
        /* JADX WARN: Code duplicated, block: B:276:0x146a  */
        /* JADX WARN: Code duplicated, block: B:279:0x14ab  */
        /* JADX WARN: Code duplicated, block: B:288:0x1516  */
        /* JADX WARN: Code duplicated, block: B:299:0x15b4  */
        /* JADX WARN: Code duplicated, block: B:302:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:66:0x0481  */
        /* JADX WARN: Code duplicated, block: B:70:0x056d  */
        /* JADX WARN: Code duplicated, block: B:73:0x0579  */
        /* JADX WARN: Code duplicated, block: B:74:0x057f  */
        /* JADX WARN: Code duplicated, block: B:85:0x06f3  */
        /* JADX WARN: Code duplicated, block: B:88:0x06ff  */
        /* JADX WARN: Code duplicated, block: B:89:0x0705  */
        public final void invoke(Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Function0 factory$iv$iv$iv2;
            boolean z;
            boolean invalid$iv;
            Object value$iv;
            boolean invalid$iv2;
            Object it$iv;
            Object it$iv2;
            int compositeKeyHash$iv$iv;
            Function0 factory$iv$iv$iv3;
            Function0 factory$iv$iv$iv4;
            Composer $this$Layout_u24lambda_u240$iv$iv;
            int compositeKeyHash$iv$iv2;
            Function0 factory$iv$iv$iv5;
            Function0 factory$iv$iv$iv6;
            Composer $this$Layout_u24lambda_u240$iv$iv2;
            int compositeKeyHash$iv$iv3;
            Function0 factory$iv$iv$iv7;
            Function0 factory$iv$iv$iv8;
            Composer $this$Layout_u24lambda_u240$iv$iv3;
            boolean invalid$iv3;
            boolean z2;
            Object value$iv2;
            boolean invalid$iv4;
            Object it$iv3;
            boolean z3;
            int compositeKeyHash$iv$iv4;
            Function0 factory$iv$iv$iv9;
            String str;
            Function0 factory$iv$iv$iv10;
            Composer $this$Layout_u24lambda_u240$iv$iv4;
            int compositeKeyHash$iv$iv5;
            Function0 factory$iv$iv$iv11;
            Function0 factory$iv$iv$iv12;
            Composer $this$Layout_u24lambda_u240$iv$iv5;
            String str2;
            final BrowserTabPool browserTabPool;
            long j;
            final BrowserTabPool.DownloadUiState dl;
            String str3;
            int compositeKeyHash$iv$iv6;
            Function0 factory$iv$iv$iv13;
            Function0 factory$iv$iv$iv14;
            Composer $this$Layout_u24lambda_u240$iv$iv6;
            String str4;
            RowScope $this$invoke_u24lambda_u2440_u24lambda_u2430_u24lambda_u2429;
            String str5;
            boolean invalid$iv5;
            Object it$iv4;
            int compositeKeyHash$iv$iv7;
            Function0 factory$iv$iv$iv15;
            Function0 factory$iv$iv$iv16;
            Composer $this$Layout_u24lambda_u240$iv$iv7;
            boolean z4;
            boolean invalid$iv6;
            Object value$iv3;
            boolean z5;
            boolean invalid$iv7;
            Object it$iv5;
            boolean invalid$iv8;
            Object it$iv6;
            boolean invalid$iv9;
            Object it$iv7;
            boolean invalid$iv10;
            Object it$iv8;
            boolean z6;
            boolean invalid$iv11;
            Object it$iv9;
            ComposerKt.sourceInformation($composer, "C164@8005L13707:BrowserSheet.kt#3hn1to");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(499363397, $changed, -1, "com.openminis.app.ui.browser.BrowserSheet.<anonymous> (BrowserSheet.kt:164)");
            }
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            long j2 = this.$tertiaryBg;
            long j3 = this.$secondaryBg;
            boolean z7 = this.$isLoading;
            BrowserSheetKt$BrowserSheet$webViewScrollGuard$1$1 browserSheetKt$BrowserSheet$webViewScrollGuard$1$1 = this.$webViewScrollGuard;
            final BrowserTabPool browserTabPool2 = this.$tabPool;
            boolean z8 = this.$isAgentBusy;
            final CoroutineScope coroutineScope = this.$scope;
            final State<List<BrowserTabPool.Tab>> state = this.$tabs$delegate;
            final State<Integer> state2 = this.$selectedTabId$delegate;
            final long j4 = this.$accent;
            final MutableState<Boolean> mutableState = this.$showHistory$delegate;
            final BrowserTabPool.Tab tab = this.$selectedTab;
            final MutableState<String> mutableState2 = this.$urlInput$delegate;
            final SoftwareKeyboardController softwareKeyboardController = this.$keyboardController;
            final FocusManager focusManager = this.$focusManager;
            String str6 = this.$currentURL;
            boolean z9 = this.$canGoBack;
            boolean z10 = this.$canGoForward;
            State<List<BrowserTabPool.DownloadEntry>> state3 = this.$downloadEntries$delegate;
            MutableState<Boolean> mutableState3 = this.$showDownloads$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv17 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv17;
                $composer.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv17;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i2 = ((6 >> 6) & 112) | 6;
            ColumnScope $this$invoke_u24lambda_u2440 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 2040444182, "C168@8280L2826,229@11317L3589,310@15182L2037,354@17324L16,390@18785L19,391@18817L2885:BrowserSheet.kt#3hn1to");
            Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), j2, (Shape) null, 2, (Object) null), Dp.constructor-impl(4), Dp.constructor-impl(4));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
            Function0 factory$iv$iv$iv18 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv18;
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv18;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i4 = ((384 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2440_u24lambda_u2412 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -481576188, "C176@8605L43,175@8563L378,188@9254L1470,182@8958L1766,218@10783L22,217@10741L351:BrowserSheet.kt#3hn1to");
            if (BrowserSheetKt.BrowserSheet$lambda$0(state).size() < 3) {
                z = z8;
                boolean z11 = z ? false : true;
                Modifier modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36));
                $composer.startReplaceGroup(-1262461847);
                ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
                invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changedInstance(browserTabPool2);
                Object it$iv10 = $composer.rememberedValue();
                if (!invalid$iv || it$iv10 == Composer.Companion.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$12$lambda$1$lambda$0(coroutineScope, browserTabPool2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv10;
                }
                $composer.endReplaceGroup();
                IconButtonKt.IconButton((Function0) value$iv, modifier, z11, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$BrowserSheetKt.INSTANCE.m97getLambda1$app_githubDebug(), $composer, 196656, 24);
                Modifier modifier2 = PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$invoke_u24lambda_u2440_u24lambda_u2412, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(4), 0.0f, 2, (Object) null);
                Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                $composer.startReplaceGroup(-1262439652);
                ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
                invalid$iv2 = $composer.changed(state) | $composer.changed(state2) | $composer.changed(z) | $composer.changed(j4) | $composer.changedInstance(browserTabPool2) | $composer.changedInstance(coroutineScope);
                it$iv = $composer.rememberedValue();
                if (!invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                    final boolean z12 = z;
                    Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj) {
                            return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$12$lambda$9$lambda$8(state, z12, j4, browserTabPool2, coroutineScope, state2, (LazyListScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                    it$iv = value$iv4;
                }
                $composer.endReplaceGroup();
                LazyDslKt.LazyRow(modifier2, (LazyListState) null, (PaddingValues) null, false, horizontal, centerVertically, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv, $composer, 221184, 462);
                boolean z13 = !z;
                Modifier modifier3 = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36));
                $composer.startReplaceGroup(-1262392172);
                ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
                it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda7
                        public final Object invoke() {
                            return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$12$lambda$11$lambda$10(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv5);
                    it$iv2 = value$iv5;
                }
                $composer.endReplaceGroup();
                IconButtonKt.IconButton((Function0) it$iv2, modifier3, z13, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$BrowserSheetKt.INSTANCE.m98getLambda2$app_githubDebug(), $composer, 196662, 24);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), j3, (Shape) null, 2, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(6));
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv3 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer.createNode(factory$iv$iv$iv4);
                } else {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i6 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -478537909, "C243@11912L11,236@11602L3290:BrowserSheet.kt#3hn1to");
                Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4$default(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(36)), j2, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10))), Dp.constructor-impl((float) 0.5d), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10))), Dp.constructor-impl(10), 0.0f, 2, (Object) null);
                Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv4 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer.createNode(factory$iv$iv$iv6);
                } else {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv4);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i8 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2440_u24lambda_u2421_u24lambda_u2420 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 1126167811, "C249@12183L61,250@12265L39,251@12325L1922:BrowserSheet.kt#3hn1to");
                BrowserSheetKt.m56BrowserAddressBarIconRPmYEkk(z7, j4, $composer, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                Modifier modifier$iv4 = RowScope.weight$default($this$invoke_u24lambda_u2440_u24lambda_u2421_u24lambda_u2420, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv5 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
                factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv8 = factory$iv$iv$iv7;
                    $composer.createNode(factory$iv$iv$iv8);
                } else {
                    factory$iv$iv$iv8 = factory$iv$iv$iv7;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv5);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i10 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -793660007, "C257@12699L7,260@12884L11,264@13187L520,254@12526L17,252@12420L1379:BrowserSheet.kt#3hn1to");
                String strBrowserSheet$lambda$4 = BrowserSheetKt.BrowserSheet$lambda$4(mutableState2);
                boolean z14 = !z;
                CompositionLocal this_$iv = TextKt.getLocalTextStyle();
                ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = $composer.consume(this_$iv);
                ComposerKt.sourceInformationMarkerEnd($composer);
                TextStyle textStyle = TextStyle.copy-p1EtxEg$default((TextStyle) objConsume, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), TextUnitKt.getSp(13), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (Object) null);
                Brush solidColor = new SolidColor(j4, (DefaultConstructorMarker) null);
                KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.Companion.getGo-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
                $composer.startReplaceGroup(1914084996);
                ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
                invalid$iv3 = $composer.changed(mutableState2) | $composer.changedInstance(tab) | $composer.changed(softwareKeyboardController) | $composer.changedInstance(focusManager);
                z2 = z;
                value$iv2 = $composer.rememberedValue();
                if (!invalid$iv3 || value$iv2 == Composer.Companion.getEmpty()) {
                    value$iv2 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda8
                        public final Object invoke(Object obj) {
                            return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$21$lambda$20$lambda$17$lambda$14$lambda$13(tab, softwareKeyboardController, focusManager, mutableState2, (KeyboardActionScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                }
                $composer.endReplaceGroup();
                KeyboardActions keyboardActions = new KeyboardActions((Function1) null, (Function1) value$iv2, (Function1) null, (Function1) null, (Function1) null, (Function1) null, 61, (DefaultConstructorMarker) null);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                $composer.startReplaceGroup(1914063341);
                ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
                invalid$iv4 = $composer.changed(mutableState2);
                it$iv3 = $composer.rememberedValue();
                if (!invalid$iv4 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda9
                        public final Object invoke(Object obj) {
                            return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$21$lambda$20$lambda$17$lambda$16$lambda$15(mutableState2, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv6);
                    it$iv3 = value$iv6;
                }
                $composer.endReplaceGroup();
                BasicTextFieldKt.BasicTextField(strBrowserSheet$lambda$4, (Function1) it$iv3, modifierFillMaxWidth$default, z14, false, textStyle, keyboardOptions, keyboardActions, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, solidColor, (Function3) null, $composer, 102236544, 0, 48656);
                $composer.startReplaceGroup(1914105261);
                ComposerKt.sourceInformation($composer, "278@13916L51,281@14140L11,277@13878L321");
                if (BrowserSheetKt.BrowserSheet$lambda$4(mutableState2).length() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.browser_search_placeholder, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, FontFamily.Companion.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 130994);
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.startReplaceGroup(-1903270021);
                ComposerKt.sourceInformation($composer, "286@14309L39,288@14423L39,287@14373L479");
                if (z7) {
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer, 6);
                    $composer.startReplaceGroup(-1903265628);
                    ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
                    invalid$iv11 = $composer.changedInstance(tab);
                    it$iv9 = $composer.rememberedValue();
                    if (invalid$iv11 || it$iv9 == Composer.Companion.getEmpty()) {
                        Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda10
                            public final Object invoke() {
                                return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$21$lambda$20$lambda$19$lambda$18(tab);
                            }
                        };
                        $composer.updateRememberedValue(value$iv7);
                        it$iv9 = value$iv7;
                    }
                    $composer.endReplaceGroup();
                    IconButtonKt.IconButton((Function0) it$iv9, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$BrowserSheetKt.INSTANCE.m99getLambda3$app_githubDebug(), $composer, 196656, 28);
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
                $composer.startReplaceGroup(1174398703);
                ComposerKt.sourceInformation($composer, "302@14953L161");
                if (z7) {
                    ProgressIndicatorKt.LinearProgressIndicator-rIrjwxo(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(2)), 0L, 0L, 0, 0.0f, $composer, 6, 30);
                }
                $composer.endReplaceGroup();
                Modifier modifier$iv5 = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$invoke_u24lambda_u2440, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null), browserSheetKt$BrowserSheet$webViewScrollGuard$1$1, (NestedScrollDispatcher) null, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv6 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
                factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv10 = factory$iv$iv$iv9;
                    $composer.createNode(factory$iv$iv$iv10);
                } else {
                    factory$iv$iv$iv10 = factory$iv$iv$iv9;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv6);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                int i11 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                int i12 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -474837470, "C:BrowserSheet.kt#3hn1to");
                if (tab == null) {
                    $composer.startReplaceGroup(-474103794);
                    ComposerKt.sourceInformation($composer, "329@16178L558");
                    Modifier modifier$iv6 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                    int $changed$iv$iv7 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv7 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer, modifier$iv6);
                    factory$iv$iv$iv11 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        factory$iv$iv$iv12 = factory$iv$iv$iv11;
                        $composer.createNode(factory$iv$iv$iv12);
                    } else {
                        factory$iv$iv$iv12 = factory$iv$iv$iv11;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv7);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                    int i13 = ($changed$iv$iv$iv7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                    int i14 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 1130230299, "C336@16587L10,337@16659L11,333@16351L363:BrowserSheet.kt#3hn1to");
                    if (tab == null) {
                        $composer.startReplaceGroup(-1903202039);
                        ComposerKt.sourceInformation($composer, "334@16410L44");
                        String strStringResource = StringResources_androidKt.stringResource(R.string.browser_no_tab_open, $composer, 0);
                        $composer.endReplaceGroup();
                        str2 = strStringResource;
                    } else {
                        $composer.startReplaceGroup(-1903199540);
                        ComposerKt.sourceInformation($composer, "335@16488L47");
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.browser_enter_url_hint, $composer, 0);
                        $composer.endReplaceGroup();
                        str2 = strStringResource2;
                    }
                    TextKt.Text--4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge(), $composer, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endReplaceGroup();
                } else {
                    if (str6.length() > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        $composer.startReplaceGroup(-474820204);
                        ComposerKt.sourceInformation($composer, "324@15973L159");
                        BrowserWebViewKt.BrowserWebView(tab.getManager().getWebView(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), $composer, 48, 0);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(-474103794);
                        ComposerKt.sourceInformation($composer, "329@16178L558");
                        Modifier modifier$iv7 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                        int $changed$iv$iv8 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv8 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer, modifier$iv7);
                        factory$iv$iv$iv11 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            factory$iv$iv$iv12 = factory$iv$iv$iv11;
                            $composer.createNode(factory$iv$iv$iv12);
                        } else {
                            factory$iv$iv$iv12 = factory$iv$iv$iv11;
                            $composer.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv8);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                        int i15 = ($changed$iv$iv$iv8 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                        int i16 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 1130230299, "C336@16587L10,337@16659L11,333@16351L363:BrowserSheet.kt#3hn1to");
                        if (tab == null) {
                            $composer.startReplaceGroup(-1903202039);
                            ComposerKt.sourceInformation($composer, "334@16410L44");
                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.browser_no_tab_open, $composer, 0);
                            $composer.endReplaceGroup();
                            str2 = strStringResource3;
                        } else {
                            $composer.startReplaceGroup(-1903199540);
                            ComposerKt.sourceInformation($composer, "335@16488L47");
                            String strStringResource4 = StringResources_androidKt.stringResource(R.string.browser_enter_url_hint, $composer, 0);
                            $composer.endReplaceGroup();
                            str2 = strStringResource4;
                        }
                        TextKt.Text--4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge(), $composer, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endReplaceGroup();
                    }
                }
                $composer.startReplaceGroup(-1262200113);
                ComposerKt.sourceInformation($composer, "348@17130L34,343@16811L376");
                if (z2) {
                    $composer.startReplaceGroup(-1262189056);
                    ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
                    browserTabPool = browserTabPool2;
                    invalid$iv10 = $composer.changedInstance(browserTabPool);
                    it$iv8 = $composer.rememberedValue();
                    if (invalid$iv10 || it$iv8 == Composer.Companion.getEmpty()) {
                        Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda11
                            public final Object invoke() {
                                return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$25$lambda$24$lambda$23(browserTabPool);
                            }
                        };
                        $composer.updateRememberedValue(value$iv8);
                        it$iv8 = value$iv8;
                    }
                    $composer.endReplaceGroup();
                    j = j4;
                    BrowserSheetKt.m55AgentBrowsingOverlayIv8Zu3U(j, (Function0) it$iv8, $composer, 0);
                } else {
                    browserTabPool = browserTabPool2;
                    j = j4;
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                State activeDownload$delegate = SnapshotStateKt.collectAsState(browserTabPool.getActiveDownload(), (CoroutineContext) null, $composer, 0, 1);
                dl = invoke$lambda$40$lambda$26(activeDownload$delegate);
                $composer.startReplaceGroup(1174478229);
                ComposerKt.sourceInformation($composer, "*356@17397L1324");
                if (dl == null) {
                    str5 = "CC(remember):BrowserSheet.kt#9igjgp";
                    str3 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                    str4 = "C101@5233L9:Row.kt#2w3rfo";
                } else {
                    Modifier modifier$iv$iv2 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), j3, (Shape) null, 2, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(8));
                    Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                    str3 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, str3);
                    MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontal2, centerVertically2, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv9 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv9 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv2);
                    factory$iv$iv$iv13 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        factory$iv$iv$iv14 = factory$iv$iv$iv13;
                        $composer.createNode(factory$iv$iv$iv14);
                    } else {
                        factory$iv$iv$iv14 = factory$iv$iv$iv13;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer);
                    str = str;
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                        $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                        $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv9);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                    int i17 = ($changed$iv$iv$iv9 >> 6) & 14;
                    str4 = "C101@5233L9:Row.kt#2w3rfo";
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, str4);
                    int i18 = ((432 >> 6) & 112) | 6;
                    $this$invoke_u24lambda_u2440_u24lambda_u2430_u24lambda_u2429 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, 1131667149, "C364@17782L222,372@18114L10,370@18025L230:BrowserSheet.kt#3hn1to");
                    IconKt.Icon-ww6aTOc(DownloadKt.getDownload(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), j, $composer, 432, 0);
                    TextKt.Text--4IGK_g(dl.getFilename(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 3120, 55294);
                    if (dl.getProgress() >= 0.0f) {
                        $composer.startReplaceGroup(1132158498);
                        ComposerKt.sourceInformation($composer, "378@18389L15,377@18325L179");
                        $composer.startReplaceGroup(-1903138740);
                        str5 = "CC(remember):BrowserSheet.kt#9igjgp";
                        ComposerKt.sourceInformation($composer, str5);
                        invalid$iv5 = $composer.changed(dl);
                        it$iv4 = $composer.rememberedValue();
                        if (!invalid$iv5 || it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda12
                                public final Object invoke() {
                                    return Float.valueOf(dl.getProgress());
                                }
                            };
                            $composer.updateRememberedValue(value$iv9);
                            it$iv4 = value$iv9;
                        }
                        $composer.endReplaceGroup();
                        ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U((Function0) it$iv4, SizeKt.height-3ABfNKs(RowScope.weight$default($this$invoke_u24lambda_u2440_u24lambda_u2430_u24lambda_u2429, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(3)), 0L, 0L, 0, 0.0f, (Function1) null, $composer, 0, 124);
                        $composer.endReplaceGroup();
                    } else {
                        str5 = "CC(remember):BrowserSheet.kt#9igjgp";
                        $composer.startReplaceGroup(1132387898);
                        ComposerKt.sourceInformation($composer, "382@18558L123");
                        ProgressIndicatorKt.LinearProgressIndicator-rIrjwxo(SizeKt.height-3ABfNKs(RowScope.weight$default($this$invoke_u24lambda_u2440_u24lambda_u2430_u24lambda_u2429, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(3)), 0L, 0L, 0, 0.0f, $composer, 0, 30);
                        $composer.endReplaceGroup();
                    }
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
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, $composer, 0, 7);
                String str7 = str4;
                Modifier modifier$iv8 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), j3, (Shape) null, 2, (Object) null), 0.0f, Dp.constructor-impl(10), 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getSpaceEvenly();
                Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, str3);
                MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv10 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv10 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer, modifier$iv8);
                factory$iv$iv$iv15 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv16 = factory$iv$iv$iv15;
                    $composer.createNode(factory$iv$iv$iv16);
                } else {
                    factory$iv$iv$iv16 = factory$iv$iv$iv15;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                    $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                    $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), block$iv$iv$iv10);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                int i19 = ($changed$iv$iv$iv10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, str7);
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                int i20 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -471075527, "C401@19259L41,403@19389L34,399@19148L294,407@19573L44,409@19709L37,405@19459L306:BrowserSheet.kt#3hn1to");
                ImageVector arrowBack = ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE);
                String strStringResource5 = StringResources_androidKt.stringResource(R.string.browser_nav_back, $composer, 0);
                if (z9 || z2) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                $composer.startReplaceGroup(-1262116768);
                ComposerKt.sourceInformation($composer, str5);
                invalid$iv6 = $composer.changedInstance(tab);
                Object it$iv11 = $composer.rememberedValue();
                if (!invalid$iv6 || it$iv11 == Composer.Companion.getEmpty()) {
                    value$iv3 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$39$lambda$32$lambda$31(tab);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv11;
                }
                $composer.endReplaceGroup();
                BrowserSheetKt.m58ToolbarIconM8YrEPQ(arrowBack, strStringResource5, z4, (Function0) value$iv3, null, $composer, 0, 16);
                ImageVector arrowForward = ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE);
                String strStringResource6 = StringResources_androidKt.stringResource(R.string.browser_nav_forward, $composer, 0);
                if (z10 || z2) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                $composer.startReplaceGroup(-1262106525);
                ComposerKt.sourceInformation($composer, str5);
                invalid$iv7 = $composer.changedInstance(tab);
                it$iv5 = $composer.rememberedValue();
                if (!invalid$iv7 || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$39$lambda$34$lambda$33(tab);
                        }
                    };
                    $composer.updateRememberedValue(value$iv10);
                    it$iv5 = value$iv10;
                }
                $composer.endReplaceGroup();
                BrowserSheetKt.m58ToolbarIconM8YrEPQ(arrowForward, strStringResource6, z5, (Function0) it$iv5, null, $composer, 0, 16);
                $composer.startReplaceGroup(-1262093601);
                ComposerKt.sourceInformation($composer, "418@20295L196,423@20515L388,417@20252L651");
                if (!BrowserSheetKt.BrowserSheet$lambda$15(state3).isEmpty()) {
                    final int badgeCount = browserTabPool.downloadBadgeCount(BrowserSheetKt.BrowserSheet$lambda$15(state3));
                    BadgeKt.BadgedBox(ComposableLambdaKt.rememberComposableLambda(29675450, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$1$5$3
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((BoxScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(BoxScope $this$BadgedBox, Composer $composer2, int $changed2) {
                            Intrinsics.checkNotNullParameter($this$BadgedBox, "$this$BadgedBox");
                            ComposerKt.sourceInformation($composer2, "C420@20412L23,420@20406L29:BrowserSheet.kt#3hn1to");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(29675450, $changed2, -1, "com.openminis.app.ui.browser.BrowserSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BrowserSheet.kt:419)");
                                }
                                if (badgeCount > 0) {
                                    final int i21 = badgeCount;
                                    BadgeKt.Badge-eopBjH0((Modifier) null, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-782255870, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$1$5$3.1
                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                            invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope $this$Badge, Composer $composer3, int $changed3) {
                                            Intrinsics.checkNotNullParameter($this$Badge, "$this$Badge");
                                            ComposerKt.sourceInformation($composer3, "C420@20414L19:BrowserSheet.kt#3hn1to");
                                            if (($changed3 & 17) == 16 && $composer3.getSkipping()) {
                                                $composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-782255870, $changed3, -1, "com.openminis.app.ui.browser.BrowserSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BrowserSheet.kt:420)");
                                            }
                                            TextKt.Text--4IGK_g(String.valueOf(i21), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 0, 0, 131070);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, $composer2, 54), $composer2, 3072, 7);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-2069068552, true, new BrowserSheetKt$BrowserSheet$4$1$5$4(j, mutableState3), $composer, 54), $composer, 390, 2);
                }
                $composer.endReplaceGroup();
                if (z7) {
                    $composer.startReplaceGroup(-469352393);
                    ComposerKt.sourceInformation($composer, "436@21078L37,439@21238L39,434@20975L325");
                    ImageVector close = CloseKt.getClose(Icons.INSTANCE.getDefault());
                    String strStringResource7 = StringResources_androidKt.stringResource(R.string.browser_stop, $composer, 0);
                    boolean z15 = !z2;
                    $composer.startReplaceGroup(-1262057595);
                    ComposerKt.sourceInformation($composer, str5);
                    invalid$iv9 = $composer.changedInstance(tab);
                    it$iv7 = $composer.rememberedValue();
                    if (!invalid$iv9 || it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$39$lambda$36$lambda$35(tab);
                            }
                        };
                        $composer.updateRememberedValue(value$iv11);
                        it$iv7 = value$iv11;
                    }
                    $composer.endReplaceGroup();
                    BrowserSheetKt.m58ToolbarIconM8YrEPQ(close, strStringResource7, z15, (Function0) it$iv7, Color.box-impl(j), $composer, 0, 0);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-468984392);
                    ComposerKt.sourceInformation($composer, "444@21451L39,447@21613L34,442@21346L324");
                    ImageVector refresh = RefreshKt.getRefresh(Icons.INSTANCE.getDefault());
                    String strStringResource8 = StringResources_androidKt.stringResource(R.string.browser_reload, $composer, 0);
                    boolean z16 = !z2;
                    $composer.startReplaceGroup(-1262045600);
                    ComposerKt.sourceInformation($composer, str5);
                    invalid$iv8 = $composer.changedInstance(tab);
                    it$iv6 = $composer.rememberedValue();
                    if (!invalid$iv8 || it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$39$lambda$38$lambda$37(tab);
                            }
                        };
                        $composer.updateRememberedValue(value$iv12);
                        it$iv6 = value$iv12;
                    }
                    $composer.endReplaceGroup();
                    BrowserSheetKt.m58ToolbarIconM8YrEPQ(refresh, strStringResource8, z16, (Function0) it$iv6, Color.box-impl(j), $composer, 0, 0);
                    $composer.endReplaceGroup();
                }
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
            z = z8;
            Modifier modifier4 = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36));
            $composer.startReplaceGroup(-1262461847);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
            invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changedInstance(browserTabPool2);
            Object it$iv12 = $composer.rememberedValue();
            if (invalid$iv) {
            }
            value$iv = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$12$lambda$1$lambda$0(coroutineScope, browserTabPool2);
                }
            };
            $composer.updateRememberedValue(value$iv);
            $composer.endReplaceGroup();
            IconButtonKt.IconButton((Function0) value$iv, modifier4, z11, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$BrowserSheetKt.INSTANCE.m97getLambda1$app_githubDebug(), $composer, 196656, 24);
            Modifier modifier5 = PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$invoke_u24lambda_u2440_u24lambda_u2412, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(4), 0.0f, 2, (Object) null);
            Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
            Alignment.Vertical centerVertically3 = Alignment.Companion.getCenterVertically();
            $composer.startReplaceGroup(-1262439652);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
            invalid$iv2 = $composer.changed(state) | $composer.changed(state2) | $composer.changed(z) | $composer.changed(j4) | $composer.changedInstance(browserTabPool2) | $composer.changedInstance(coroutineScope);
            it$iv = $composer.rememberedValue();
            if (!invalid$iv2) {
            }
            final boolean z17 = z;
            Object value$iv13 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda6
                public final Object invoke(Object obj) {
                    return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$12$lambda$9$lambda$8(state, z17, j4, browserTabPool2, coroutineScope, state2, (LazyListScope) obj);
                }
            };
            $composer.updateRememberedValue(value$iv13);
            it$iv = value$iv13;
            $composer.endReplaceGroup();
            LazyDslKt.LazyRow(modifier5, (LazyListState) null, (PaddingValues) null, false, horizontal3, centerVertically3, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv, $composer, 221184, 462);
            boolean z18 = !z;
            Modifier modifier6 = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36));
            $composer.startReplaceGroup(-1262392172);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
            it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv14 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda7
                    public final Object invoke() {
                        return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$12$lambda$11$lambda$10(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv14);
                it$iv2 = value$iv14;
            }
            $composer.endReplaceGroup();
            IconButtonKt.IconButton((Function0) it$iv2, modifier6, z18, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$BrowserSheetKt.INSTANCE.m98getLambda2$app_githubDebug(), $composer, 196662, 24);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier modifier$iv9 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), j3, (Shape) null, 2, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(6));
            Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv11 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv11 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer, modifier$iv9);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer.createNode(factory$iv$iv$iv4);
            } else {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv11);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
            int i21 = ($changed$iv$iv$iv11 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope3 = RowScopeInstance.INSTANCE;
            int i22 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -478537909, "C243@11912L11,236@11602L3290:BrowserSheet.kt#3hn1to");
            Modifier modifier$iv10 = PaddingKt.padding-VpY3zN4$default(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(36)), j2, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10))), Dp.constructor-impl((float) 0.5d), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10))), Dp.constructor-impl(10), 0.0f, 2, (Object) null);
            Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv12 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv12 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer, modifier$iv10);
            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                $composer.createNode(factory$iv$iv$iv6);
            } else {
                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv12 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv12);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
            int i23 = ($changed$iv$iv$iv12 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i24 = ((384 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2440_u24lambda_u2421_u24lambda_u2421 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 1126167811, "C249@12183L61,250@12265L39,251@12325L1922:BrowserSheet.kt#3hn1to");
            BrowserSheetKt.m56BrowserAddressBarIconRPmYEkk(z7, j4, $composer, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
            Modifier modifier$iv11 = RowScope.weight$default($this$invoke_u24lambda_u2440_u24lambda_u2421_u24lambda_u2421, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv5 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv13 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
            int $changed$iv$iv13 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv13 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer, modifier$iv11);
            factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv8 = factory$iv$iv$iv7;
                $composer.createNode(factory$iv$iv$iv8);
            } else {
                factory$iv$iv$iv8 = factory$iv$iv$iv7;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv13 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv13);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
            int i25 = ($changed$iv$iv$iv13 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
            int i110 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -793660007, "C257@12699L7,260@12884L11,264@13187L520,254@12526L17,252@12420L1379:BrowserSheet.kt#3hn1to");
            String strBrowserSheet$lambda$5 = BrowserSheetKt.BrowserSheet$lambda$4(mutableState2);
            boolean z19 = !z;
            CompositionLocal this_$iv2 = TextKt.getLocalTextStyle();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer);
            TextStyle textStyle2 = TextStyle.copy-p1EtxEg$default((TextStyle) objConsume2, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), TextUnitKt.getSp(13), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (Object) null);
            Brush solidColor2 = new SolidColor(j4, (DefaultConstructorMarker) null);
            KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.Companion.getGo-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
            $composer.startReplaceGroup(1914084996);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
            invalid$iv3 = $composer.changed(mutableState2) | $composer.changedInstance(tab) | $composer.changed(softwareKeyboardController) | $composer.changedInstance(focusManager);
            z2 = z;
            value$iv2 = $composer.rememberedValue();
            if (!invalid$iv3) {
            }
            value$iv2 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda8
                public final Object invoke(Object obj) {
                    return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$21$lambda$20$lambda$17$lambda$14$lambda$13(tab, softwareKeyboardController, focusManager, mutableState2, (KeyboardActionScope) obj);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            $composer.endReplaceGroup();
            KeyboardActions keyboardActions2 = new KeyboardActions((Function1) null, (Function1) value$iv2, (Function1) null, (Function1) null, (Function1) null, (Function1) null, 61, (DefaultConstructorMarker) null);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            $composer.startReplaceGroup(1914063341);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
            invalid$iv4 = $composer.changed(mutableState2);
            it$iv3 = $composer.rememberedValue();
            if (!invalid$iv4) {
            }
            Object value$iv15 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda9
                public final Object invoke(Object obj) {
                    return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$21$lambda$20$lambda$17$lambda$16$lambda$15(mutableState2, (String) obj);
                }
            };
            $composer.updateRememberedValue(value$iv15);
            it$iv3 = value$iv15;
            $composer.endReplaceGroup();
            BasicTextFieldKt.BasicTextField(strBrowserSheet$lambda$5, (Function1) it$iv3, modifierFillMaxWidth$default2, z19, false, textStyle2, keyboardOptions2, keyboardActions2, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, solidColor2, (Function3) null, $composer, 102236544, 0, 48656);
            $composer.startReplaceGroup(1914105261);
            ComposerKt.sourceInformation($composer, "278@13916L51,281@14140L11,277@13878L321");
            if (BrowserSheetKt.BrowserSheet$lambda$4(mutableState2).length() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.browser_search_placeholder, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, FontFamily.Companion.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 130994);
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.startReplaceGroup(-1903270021);
            ComposerKt.sourceInformation($composer, "286@14309L39,288@14423L39,287@14373L479");
            if (z7) {
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer, 6);
                $composer.startReplaceGroup(-1903265628);
                ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
                invalid$iv11 = $composer.changedInstance(tab);
                it$iv9 = $composer.rememberedValue();
                if (invalid$iv11) {
                    Object value$iv16 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda10
                        public final Object invoke() {
                            return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$21$lambda$20$lambda$19$lambda$18(tab);
                        }
                    };
                    $composer.updateRememberedValue(value$iv16);
                    it$iv9 = value$iv16;
                } else {
                    Object value$iv17 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda10
                        public final Object invoke() {
                            return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$21$lambda$20$lambda$19$lambda$18(tab);
                        }
                    };
                    $composer.updateRememberedValue(value$iv17);
                    it$iv9 = value$iv17;
                }
                $composer.endReplaceGroup();
                IconButtonKt.IconButton((Function0) it$iv9, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$BrowserSheetKt.INSTANCE.m99getLambda3$app_githubDebug(), $composer, 196656, 28);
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
            $composer.startReplaceGroup(1174398703);
            ComposerKt.sourceInformation($composer, "302@14953L161");
            if (z7) {
                ProgressIndicatorKt.LinearProgressIndicator-rIrjwxo(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(2)), 0L, 0L, 0, 0.0f, $composer, 6, 30);
            }
            $composer.endReplaceGroup();
            Modifier modifier$iv12 = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$invoke_u24lambda_u2440, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null), browserSheetKt$BrowserSheet$webViewScrollGuard$1$1, (NestedScrollDispatcher) null, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv6 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv14 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
            int $changed$iv$iv14 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv14 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer, modifier$iv12);
            factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
            str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv10 = factory$iv$iv$iv9;
                $composer.createNode(factory$iv$iv$iv10);
            } else {
                factory$iv$iv$iv10 = factory$iv$iv$iv9;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv14 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv14);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
            int i111 = ($changed$iv$iv$iv14 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
            int i112 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -474837470, "C:BrowserSheet.kt#3hn1to");
            if (tab == null) {
                $composer.startReplaceGroup(-474103794);
                ComposerKt.sourceInformation($composer, "329@16178L558");
                Modifier modifier$iv13 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Alignment contentAlignment$iv7 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv15 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                int $changed$iv$iv15 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv15 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer, modifier$iv13);
                factory$iv$iv$iv11 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv12 = factory$iv$iv$iv11;
                    $composer.createNode(factory$iv$iv$iv12);
                } else {
                    factory$iv$iv$iv12 = factory$iv$iv$iv11;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv15 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv15);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                int i113 = ($changed$iv$iv$iv15 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
                int i114 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1130230299, "C336@16587L10,337@16659L11,333@16351L363:BrowserSheet.kt#3hn1to");
                if (tab == null) {
                    $composer.startReplaceGroup(-1903202039);
                    ComposerKt.sourceInformation($composer, "334@16410L44");
                    String strStringResource9 = StringResources_androidKt.stringResource(R.string.browser_no_tab_open, $composer, 0);
                    $composer.endReplaceGroup();
                    str2 = strStringResource9;
                } else {
                    $composer.startReplaceGroup(-1903199540);
                    ComposerKt.sourceInformation($composer, "335@16488L47");
                    String strStringResource10 = StringResources_androidKt.stringResource(R.string.browser_enter_url_hint, $composer, 0);
                    $composer.endReplaceGroup();
                    str2 = strStringResource10;
                }
                TextKt.Text--4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge(), $composer, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endReplaceGroup();
            } else {
                if (str6.length() > 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    $composer.startReplaceGroup(-474820204);
                    ComposerKt.sourceInformation($composer, "324@15973L159");
                    BrowserWebViewKt.BrowserWebView(tab.getManager().getWebView(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), $composer, 48, 0);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-474103794);
                    ComposerKt.sourceInformation($composer, "329@16178L558");
                    Modifier modifier$iv14 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Alignment contentAlignment$iv8 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv16 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                    int $changed$iv$iv16 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv16 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer, modifier$iv14);
                    factory$iv$iv$iv11 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv16 = (($changed$iv$iv16 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        factory$iv$iv$iv12 = factory$iv$iv$iv11;
                        $composer.createNode(factory$iv$iv$iv12);
                    } else {
                        factory$iv$iv$iv12 = factory$iv$iv$iv11;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv16 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv16);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                    int i115 = ($changed$iv$iv$iv16 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope8 = BoxScopeInstance.INSTANCE;
                    int i116 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 1130230299, "C336@16587L10,337@16659L11,333@16351L363:BrowserSheet.kt#3hn1to");
                    if (tab == null) {
                        $composer.startReplaceGroup(-1903202039);
                        ComposerKt.sourceInformation($composer, "334@16410L44");
                        String strStringResource11 = StringResources_androidKt.stringResource(R.string.browser_no_tab_open, $composer, 0);
                        $composer.endReplaceGroup();
                        str2 = strStringResource11;
                    } else {
                        $composer.startReplaceGroup(-1903199540);
                        ComposerKt.sourceInformation($composer, "335@16488L47");
                        String strStringResource12 = StringResources_androidKt.stringResource(R.string.browser_enter_url_hint, $composer, 0);
                        $composer.endReplaceGroup();
                        str2 = strStringResource12;
                    }
                    TextKt.Text--4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge(), $composer, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endReplaceGroup();
                }
            }
            $composer.startReplaceGroup(-1262200113);
            ComposerKt.sourceInformation($composer, "348@17130L34,343@16811L376");
            if (z2) {
                $composer.startReplaceGroup(-1262189056);
                ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
                browserTabPool = browserTabPool2;
                invalid$iv10 = $composer.changedInstance(browserTabPool);
                it$iv8 = $composer.rememberedValue();
                if (invalid$iv10) {
                    Object value$iv18 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda11
                        public final Object invoke() {
                            return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$25$lambda$24$lambda$23(browserTabPool);
                        }
                    };
                    $composer.updateRememberedValue(value$iv18);
                    it$iv8 = value$iv18;
                } else {
                    Object value$iv19 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda11
                        public final Object invoke() {
                            return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$25$lambda$24$lambda$23(browserTabPool);
                        }
                    };
                    $composer.updateRememberedValue(value$iv19);
                    it$iv8 = value$iv19;
                }
                $composer.endReplaceGroup();
                j = j4;
                BrowserSheetKt.m55AgentBrowsingOverlayIv8Zu3U(j, (Function0) it$iv8, $composer, 0);
            } else {
                browserTabPool = browserTabPool2;
                j = j4;
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            State activeDownload$delegate2 = SnapshotStateKt.collectAsState(browserTabPool.getActiveDownload(), (CoroutineContext) null, $composer, 0, 1);
            dl = invoke$lambda$40$lambda$26(activeDownload$delegate2);
            $composer.startReplaceGroup(1174478229);
            ComposerKt.sourceInformation($composer, "*356@17397L1324");
            if (dl == null) {
                str5 = "CC(remember):BrowserSheet.kt#9igjgp";
                str3 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                str4 = "C101@5233L9:Row.kt#2w3rfo";
            } else {
                Modifier modifier$iv$iv3 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), j3, (Shape) null, 2, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(8));
                Alignment.Vertical centerVertically4 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontal4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                str3 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, str3);
                MeasurePolicy measurePolicy$iv17 = RowKt.rowMeasurePolicy(horizontal4, centerVertically4, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv17 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv17 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv3);
                factory$iv$iv$iv13 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv17 = (($changed$iv$iv17 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv14 = factory$iv$iv$iv13;
                    $composer.createNode(factory$iv$iv$iv14);
                } else {
                    factory$iv$iv$iv14 = factory$iv$iv$iv13;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer);
                str = str;
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv17, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv17 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv17);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv17, ComposeUiNode.Companion.getSetModifier());
                int i117 = ($changed$iv$iv$iv17 >> 6) & 14;
                str4 = "C101@5233L9:Row.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, str4);
                int i118 = ((432 >> 6) & 112) | 6;
                $this$invoke_u24lambda_u2440_u24lambda_u2430_u24lambda_u2429 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 1131667149, "C364@17782L222,372@18114L10,370@18025L230:BrowserSheet.kt#3hn1to");
                IconKt.Icon-ww6aTOc(DownloadKt.getDownload(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), j, $composer, 432, 0);
                TextKt.Text--4IGK_g(dl.getFilename(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 3120, 55294);
                if (dl.getProgress() >= 0.0f) {
                    $composer.startReplaceGroup(1132158498);
                    ComposerKt.sourceInformation($composer, "378@18389L15,377@18325L179");
                    $composer.startReplaceGroup(-1903138740);
                    str5 = "CC(remember):BrowserSheet.kt#9igjgp";
                    ComposerKt.sourceInformation($composer, str5);
                    invalid$iv5 = $composer.changed(dl);
                    it$iv4 = $composer.rememberedValue();
                    if (!invalid$iv5) {
                    }
                    Object value$iv20 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda12
                        public final Object invoke() {
                            return Float.valueOf(dl.getProgress());
                        }
                    };
                    $composer.updateRememberedValue(value$iv20);
                    it$iv4 = value$iv20;
                    $composer.endReplaceGroup();
                    ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U((Function0) it$iv4, SizeKt.height-3ABfNKs(RowScope.weight$default($this$invoke_u24lambda_u2440_u24lambda_u2430_u24lambda_u2429, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(3)), 0L, 0L, 0, 0.0f, (Function1) null, $composer, 0, 124);
                    $composer.endReplaceGroup();
                } else {
                    str5 = "CC(remember):BrowserSheet.kt#9igjgp";
                    $composer.startReplaceGroup(1132387898);
                    ComposerKt.sourceInformation($composer, "382@18558L123");
                    ProgressIndicatorKt.LinearProgressIndicator-rIrjwxo(SizeKt.height-3ABfNKs(RowScope.weight$default($this$invoke_u24lambda_u2440_u24lambda_u2430_u24lambda_u2429, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(3)), 0L, 0L, 0, 0.0f, $composer, 0, 30);
                    $composer.endReplaceGroup();
                }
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
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, $composer, 0, 7);
            String str8 = str4;
            Modifier modifier$iv15 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), j3, (Shape) null, 2, (Object) null), 0.0f, Dp.constructor-impl(10), 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.getSpaceEvenly();
            Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, str3);
            MeasurePolicy measurePolicy$iv18 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv18 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv18 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer, modifier$iv15);
            factory$iv$iv$iv15 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv18 = (($changed$iv$iv18 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv16 = factory$iv$iv$iv15;
                $composer.createNode(factory$iv$iv$iv16);
            } else {
                factory$iv$iv$iv16 = factory$iv$iv$iv15;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv18, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv18 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
            $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), block$iv$iv$iv18);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv18, ComposeUiNode.Companion.getSetModifier());
            int i119 = ($changed$iv$iv$iv18 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, str8);
            RowScope rowScope4 = RowScopeInstance.INSTANCE;
            int i26 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -471075527, "C401@19259L41,403@19389L34,399@19148L294,407@19573L44,409@19709L37,405@19459L306:BrowserSheet.kt#3hn1to");
            ImageVector arrowBack2 = ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE);
            String strStringResource13 = StringResources_androidKt.stringResource(R.string.browser_nav_back, $composer, 0);
            if (z9) {
                z4 = false;
            } else {
                z4 = false;
            }
            $composer.startReplaceGroup(-1262116768);
            ComposerKt.sourceInformation($composer, str5);
            invalid$iv6 = $composer.changedInstance(tab);
            Object it$iv13 = $composer.rememberedValue();
            if (invalid$iv6) {
            }
            value$iv3 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$39$lambda$32$lambda$31(tab);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            $composer.endReplaceGroup();
            BrowserSheetKt.m58ToolbarIconM8YrEPQ(arrowBack2, strStringResource13, z4, (Function0) value$iv3, null, $composer, 0, 16);
            ImageVector arrowForward2 = ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE);
            String strStringResource14 = StringResources_androidKt.stringResource(R.string.browser_nav_forward, $composer, 0);
            if (z10) {
                z5 = false;
            } else {
                z5 = false;
            }
            $composer.startReplaceGroup(-1262106525);
            ComposerKt.sourceInformation($composer, str5);
            invalid$iv7 = $composer.changedInstance(tab);
            it$iv5 = $composer.rememberedValue();
            if (!invalid$iv7) {
            }
            Object value$iv110 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$39$lambda$34$lambda$33(tab);
                }
            };
            $composer.updateRememberedValue(value$iv110);
            it$iv5 = value$iv110;
            $composer.endReplaceGroup();
            BrowserSheetKt.m58ToolbarIconM8YrEPQ(arrowForward2, strStringResource14, z5, (Function0) it$iv5, null, $composer, 0, 16);
            $composer.startReplaceGroup(-1262093601);
            ComposerKt.sourceInformation($composer, "418@20295L196,423@20515L388,417@20252L651");
            if (!BrowserSheetKt.BrowserSheet$lambda$15(state3).isEmpty()) {
                final int badgeCount2 = browserTabPool.downloadBadgeCount(BrowserSheetKt.BrowserSheet$lambda$15(state3));
                BadgeKt.BadgedBox(ComposableLambdaKt.rememberComposableLambda(29675450, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$1$5$3
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((BoxScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(BoxScope $this$BadgedBox, Composer $composer2, int $changed2) {
                        Intrinsics.checkNotNullParameter($this$BadgedBox, "$this$BadgedBox");
                        ComposerKt.sourceInformation($composer2, "C420@20412L23,420@20406L29:BrowserSheet.kt#3hn1to");
                        if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(29675450, $changed2, -1, "com.openminis.app.ui.browser.BrowserSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BrowserSheet.kt:419)");
                            }
                            if (badgeCount2 > 0) {
                                final int i27 = badgeCount2;
                                BadgeKt.Badge-eopBjH0((Modifier) null, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-782255870, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$1$5$3.1
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                        invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope $this$Badge, Composer $composer3, int $changed3) {
                                        Intrinsics.checkNotNullParameter($this$Badge, "$this$Badge");
                                        ComposerKt.sourceInformation($composer3, "C420@20414L19:BrowserSheet.kt#3hn1to");
                                        if (($changed3 & 17) == 16 && $composer3.getSkipping()) {
                                            $composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-782255870, $changed3, -1, "com.openminis.app.ui.browser.BrowserSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BrowserSheet.kt:420)");
                                        }
                                        TextKt.Text--4IGK_g(String.valueOf(i27), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 0, 0, 131070);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer2, 54), $composer2, 3072, 7);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-2069068552, true, new BrowserSheetKt$BrowserSheet$4$1$5$4(j, mutableState3), $composer, 54), $composer, 390, 2);
            }
            $composer.endReplaceGroup();
            if (z7) {
                $composer.startReplaceGroup(-469352393);
                ComposerKt.sourceInformation($composer, "436@21078L37,439@21238L39,434@20975L325");
                ImageVector close2 = CloseKt.getClose(Icons.INSTANCE.getDefault());
                String strStringResource15 = StringResources_androidKt.stringResource(R.string.browser_stop, $composer, 0);
                boolean z110 = !z2;
                $composer.startReplaceGroup(-1262057595);
                ComposerKt.sourceInformation($composer, str5);
                invalid$iv9 = $composer.changedInstance(tab);
                it$iv7 = $composer.rememberedValue();
                if (!invalid$iv9) {
                }
                Object value$iv111 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$39$lambda$36$lambda$35(tab);
                    }
                };
                $composer.updateRememberedValue(value$iv111);
                it$iv7 = value$iv111;
                $composer.endReplaceGroup();
                BrowserSheetKt.m58ToolbarIconM8YrEPQ(close2, strStringResource15, z110, (Function0) it$iv7, Color.box-impl(j), $composer, 0, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-468984392);
                ComposerKt.sourceInformation($composer, "444@21451L39,447@21613L34,442@21346L324");
                ImageVector refresh2 = RefreshKt.getRefresh(Icons.INSTANCE.getDefault());
                String strStringResource16 = StringResources_androidKt.stringResource(R.string.browser_reload, $composer, 0);
                boolean z111 = !z2;
                $composer.startReplaceGroup(-1262045600);
                ComposerKt.sourceInformation($composer, str5);
                invalid$iv8 = $composer.changedInstance(tab);
                it$iv6 = $composer.rememberedValue();
                if (!invalid$iv8) {
                }
                Object value$iv112 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$39$lambda$38$lambda$37(tab);
                    }
                };
                $composer.updateRememberedValue(value$iv112);
                it$iv6 = value$iv112;
                $composer.endReplaceGroup();
                BrowserSheetKt.m58ToolbarIconM8YrEPQ(refresh2, strStringResource16, z111, (Function0) it$iv6, Color.box-impl(j), $composer, 0, 0);
                $composer.endReplaceGroup();
            }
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
        public static final Unit invoke$lambda$40$lambda$12$lambda$1$lambda$0(CoroutineScope $scope, BrowserTabPool $tabPool) {
            BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new BrowserSheetKt$BrowserSheet$4$1$1$1$1$1($tabPool, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$40$lambda$12$lambda$9$lambda$8(final State $tabs$delegate, final boolean $isAgentBusy, final long $accent, final BrowserTabPool $tabPool, final CoroutineScope $scope, final State $selectedTabId$delegate, LazyListScope $this$LazyRow) {
            Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
            final List items$iv = BrowserSheetKt.BrowserSheet$lambda$0($tabs$delegate);
            final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$$ExternalSyntheticLambda3
                public final Object invoke(Object obj) {
                    return BrowserSheetKt.AnonymousClass4.invoke$lambda$40$lambda$12$lambda$9$lambda$8$lambda$2((BrowserTabPool.Tab) obj);
                }
            };
            final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$invoke$lambda$40$lambda$12$lambda$9$lambda$8$$inlined$items$default$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return m70invoke((BrowserTabPool.Tab) p1);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final Void m70invoke(BrowserTabPool.Tab tab) {
                    return null;
                }
            };
            $this$LazyRow.items(items$iv.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$invoke$lambda$40$lambda$12$lambda$9$lambda$8$$inlined$items$default$2
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    return key$iv.invoke(items$iv.get(index));
                }
            }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$invoke$lambda$40$lambda$12$lambda$9$lambda$8$$inlined$items$default$3
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    return contentType$iv.invoke(items$iv.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$invoke$lambda$40$lambda$12$lambda$9$lambda$8$$inlined$items$default$4
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                    invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                    Object value$iv;
                    ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed($this$items) ? 4 : 2;
                    }
                    if (($changed & 48) == 0) {
                        $dirty |= $composer.changed(it) ? 32 : 16;
                    }
                    int $dirty2 = $dirty;
                    if (!$composer.shouldExecute(($dirty2 & 147) != 146, $dirty2 & 1)) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, $dirty2, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                    }
                    int i = $dirty2 & 14;
                    final BrowserTabPool.Tab tab = (BrowserTabPool.Tab) items$iv.get(it);
                    $composer.startReplaceGroup(-1834606672);
                    ComposerKt.sourceInformation($composer, "C*190@9372L16,191@9455L16,202@10047L29,203@10116L51,197@9798L396:BrowserSheet.kt#3hn1to");
                    String host = null;
                    String title = (String) SnapshotStateKt.collectAsState(tab.getManager().getPageTitle(), (CoroutineContext) null, $composer, 0, 1).getValue();
                    String url = (String) SnapshotStateKt.collectAsState(tab.getManager().getCurrentURL(), (CoroutineContext) null, $composer, 0, 1).getValue();
                    try {
                        host = new URI(url).getHost();
                    } catch (Exception e) {
                    }
                    String domain = host;
                    String str = title;
                    if (str.length() == 0) {
                        if (domain == null) {
                            str = "Tab " + tab.getId();
                        } else {
                            str = domain;
                        }
                    }
                    String displayTitle = StringsKt.take(str, 20);
                    boolean isSelected = tab.getId() == BrowserSheetKt.BrowserSheet$lambda$1($selectedTabId$delegate);
                    boolean z = !$isAgentBusy;
                    long j = $accent;
                    $composer.startReplaceGroup(-613348328);
                    ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance($tabPool) | $composer.changedInstance(tab);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        final BrowserTabPool browserTabPool = $tabPool;
                        value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$1$1$2$1$2$1$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m68invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m68invoke() {
                                browserTabPool.selectTab(tab.getId());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    Function0 function0 = (Function0) value$iv;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-613346098);
                    ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance($scope) | $composer.changedInstance($tabPool) | $composer.changedInstance(tab);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        final CoroutineScope coroutineScope = $scope;
                        final BrowserTabPool browserTabPool2 = $tabPool;
                        Object value$iv2 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$1$1$2$1$2$2$1

                            /* JADX INFO: renamed from: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$1$1$2$1$2$2$1$1, reason: invalid class name */
                            /* JADX INFO: compiled from: BrowserSheet.kt */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
                            @DebugMetadata(c = "com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$1$1$2$1$2$2$1$1", f = "BrowserSheet.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {})
                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                final /* synthetic */ BrowserTabPool.Tab $tab;
                                final /* synthetic */ BrowserTabPool $tabPool;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                AnonymousClass1(BrowserTabPool browserTabPool, BrowserTabPool.Tab tab, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.$tabPool = browserTabPool;
                                    this.$tab = tab;
                                }

                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                    return new AnonymousClass1(this.$tabPool, this.$tab, continuation);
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
                                            if (this.$tabPool.closeTabFromUI(this.$tab.getId(), (Continuation) this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            break;
                                        case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                                            ResultKt.throwOnFailure($result);
                                            break;
                                        default:
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    return Unit.INSTANCE;
                                }
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m69invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m69invoke() {
                                BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(browserTabPool2, tab, null), 3, (Object) null);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    BrowserSheetKt.m57TabChipuDo3WH8(displayTitle, isSelected, z, j, function0, (Function0) it$iv2, $composer, 0);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            LazyListScope.item$default($this$LazyRow, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1917405852, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$1$1$2$1$3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                    Intrinsics.checkNotNullParameter($this$item, "$this$item");
                    ComposerKt.sourceInformation($composer, "C212@10539L11,207@10268L416:BrowserSheet.kt#3hn1to");
                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1917405852, $changed, -1, "com.openminis.app.ui.browser.BrowserSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BrowserSheet.kt:207)");
                        }
                        TextKt.Text--4IGK_g(BrowserSheetKt.BrowserSheet$lambda$0($tabs$delegate).size() + "/3", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(4), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getMedium(), FontFamily.Companion.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199728, 0, 130960);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer.skipToGroupEnd();
                }
            }), 3, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$40$lambda$12$lambda$9$lambda$8$lambda$2(BrowserTabPool.Tab it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Integer.valueOf(it.getId());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$40$lambda$12$lambda$11$lambda$10(MutableState $showHistory$delegate) {
            BrowserSheetKt.BrowserSheet$lambda$8($showHistory$delegate, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$40$lambda$21$lambda$20$lambda$17$lambda$16$lambda$15(MutableState $urlInput$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            BrowserSheetKt.BrowserSheet$lambda$5($urlInput$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$40$lambda$21$lambda$20$lambda$17$lambda$14$lambda$13(BrowserTabPool.Tab $selectedTab, SoftwareKeyboardController $keyboardController, FocusManager $focusManager, MutableState $urlInput$delegate, KeyboardActionScope $this$KeyboardActions) throws UnsupportedEncodingException {
            BrowserUseManager manager;
            Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
            String trimmed = StringsKt.trim(BrowserSheetKt.BrowserSheet$lambda$4($urlInput$delegate)).toString();
            if (trimmed.length() > 0) {
                String normalized = BrowserSheetKt.normalizeURLInput(trimmed);
                if ($selectedTab != null && (manager = $selectedTab.getManager()) != null) {
                    manager.loadURL(normalized);
                }
                BrowserSheetKt.BrowserSheet$lambda$5($urlInput$delegate, normalized);
            }
            if ($keyboardController != null) {
                $keyboardController.hide();
            }
            FocusManager.clearFocus$default($focusManager, false, 1, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$40$lambda$21$lambda$20$lambda$19$lambda$18(BrowserTabPool.Tab $selectedTab) {
            BrowserUseManager manager;
            if ($selectedTab != null && (manager = $selectedTab.getManager()) != null) {
                manager.stopLoading();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$40$lambda$25$lambda$24$lambda$23(BrowserTabPool $tabPool) {
            $tabPool.releaseAllTabsToUser();
            return Unit.INSTANCE;
        }

        private static final BrowserTabPool.DownloadUiState invoke$lambda$40$lambda$26(State<BrowserTabPool.DownloadUiState> state) {
            Object thisObj$iv = state.getValue();
            return (BrowserTabPool.DownloadUiState) thisObj$iv;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$40$lambda$39$lambda$32$lambda$31(BrowserTabPool.Tab $selectedTab) {
            BrowserUseManager manager;
            if ($selectedTab != null && (manager = $selectedTab.getManager()) != null) {
                manager.goBack();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$40$lambda$39$lambda$34$lambda$33(BrowserTabPool.Tab $selectedTab) {
            BrowserUseManager manager;
            if ($selectedTab != null && (manager = $selectedTab.getManager()) != null) {
                manager.goForward();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$40$lambda$39$lambda$36$lambda$35(BrowserTabPool.Tab $selectedTab) {
            BrowserUseManager manager;
            if ($selectedTab != null && (manager = $selectedTab.getManager()) != null) {
                manager.stopLoading();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$40$lambda$39$lambda$38$lambda$37(BrowserTabPool.Tab $selectedTab) {
            BrowserUseManager manager;
            if ($selectedTab != null && (manager = $selectedTab.getManager()) != null) {
                manager.reload();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserSheet$lambda$20$lambda$19(MutableState $showDownloads$delegate) {
        BrowserSheet$lambda$14($showDownloads$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserSheet$lambda$22$lambda$21(CoroutineScope $scope, BrowserTabPool.Tab $selectedTab, BrowserTabPool $tabPool, MutableState $showHistory$delegate, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new BrowserSheetKt$BrowserSheet$6$1$1($selectedTab, $tabPool, url, $showHistory$delegate, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserSheet$lambda$24$lambda$23(MutableState $showHistory$delegate) {
        BrowserSheet$lambda$8($showHistory$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserSheet$lambda$26$lambda$25(MutableState $showSettings$delegate) {
        BrowserSheet$lambda$11($showSettings$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: TabChip-uDo3WH8, reason: not valid java name */
    public static final void m57TabChipuDo3WH8(final String title, final boolean isSelected, final boolean showClose, final long accent, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        long j;
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(92140778);
        ComposerKt.sourceInformation($composer2, "C(TabChip)P(5,1,4,0:c#ui.graphics.Color)500@23229L1111:BrowserSheet.kt#3hn1to");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isSelected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(showClose) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            j = accent;
            $dirty |= $composer2.changed(j) ? 2048 : 1024;
        } else {
            j = accent;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(92140778, $dirty2, -1, "com.openminis.app.ui.browser.TabChip (BrowserSheet.kt:495)");
            }
            $composer2.startReplaceGroup(875857784);
            ComposerKt.sourceInformation($composer2, "496@23017L11");
            long bg = isSelected ? Color.copy-wmQWz5c$default(accent, 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerHighest-0d7_KjU();
            $composer2.endReplaceGroup();
            long borderColor = isSelected ? Color.copy-wmQWz5c$default(accent, 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : Color.Companion.getTransparent-0d7_KjU();
            $composer2.startReplaceGroup(875864310);
            ComposerKt.sourceInformation($composer2, "498@23202L11");
            long textColor = isSelected ? j : MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU();
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0(ClickableKt.clickable-oSLSa3U$default(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU(Modifier.Companion, bg, RoundedCornerShapeKt.getCircleShape()), Dp.constructor-impl(1), borderColor, RoundedCornerShapeKt.getCircleShape()), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(10), Dp.constructor-impl(5), showClose ? Dp.constructor-impl(6) : Dp.constructor-impl(10), Dp.constructor-impl(5));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $i$f$Row = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Row & 896) | 6;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i2 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1854827630, "C508@23571L259:BrowserSheet.kt#3hn1to");
            long sp = TextUnitKt.getSp(12);
            FontWeight.Companion companion = FontWeight.Companion;
            int $changed$iv = $dirty2 & 14;
            TextKt.Text--4IGK_g(title, (Modifier) null, textColor, sp, (FontStyle) null, isSelected ? companion.getSemiBold() : companion.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, $changed$iv | 3072, 3120, 120786);
            $composer2.startReplaceGroup(-1722392827);
            ComposerKt.sourceInformation($composer2, "517@23868L28,518@23909L415");
            if (showClose) {
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer2, 6);
                IconButtonKt.IconButton(function1, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$BrowserSheetKt.INSTANCE.m100getLambda4$app_githubDebug(), $composer2, (($dirty2 >> 15) & 14) | 196656, 28);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return BrowserSheetKt.TabChip_uDo3WH8$lambda$29(title, isSelected, showClose, accent, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ToolbarIcon-M8YrEPQ, reason: not valid java name */
    public static final void m58ToolbarIconM8YrEPQ(final ImageVector icon, final String contentDesc, final boolean enabled, final Function0<Unit> function0, Color tint, Composer $composer, final int $changed, final int i) {
        Color color;
        Color tint2;
        Composer $composer2 = $composer.startRestartGroup(310565207);
        ComposerKt.sourceInformation($composer2, "C(ToolbarIcon)P(2!,4:c#ui.graphics.Color)541@24594L294,541@24545L343:BrowserSheet.kt#3hn1to");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(contentDesc) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(enabled) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty |= 24576;
            color = tint;
        } else if (($changed & 24576) == 0) {
            color = tint;
            $dirty |= $composer2.changed(color) ? 16384 : 8192;
        } else {
            color = tint;
        }
        if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            tint2 = color;
        } else {
            final Color tint3 = i2 != 0 ? null : color;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(310565207, $dirty, -1, "com.openminis.app.ui.browser.ToolbarIcon (BrowserSheet.kt:540)");
            }
            IconButtonKt.IconButton(function0, (Modifier) null, enabled, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-779672268, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$ToolbarIcon$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    long j;
                    ComposerKt.sourceInformation($composer3, "C542@24604L278:BrowserSheet.kt#3hn1to");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-779672268, $changed2, -1, "com.openminis.app.ui.browser.ToolbarIcon.<anonymous> (BrowserSheet.kt:542)");
                        }
                        ImageVector imageVector = icon;
                        String str = contentDesc;
                        Modifier modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22));
                        if (enabled) {
                            $composer3.startReplaceGroup(1155192014);
                            ComposerKt.sourceInformation($composer3, "547@24850L11");
                            Color color2 = tint3;
                            j = color2 == null ? MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU() : color2.unbox-impl();
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(1699830939);
                            ComposerKt.sourceInformation($composer3, "546@24766L11");
                            j = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            $composer3.endReplaceGroup();
                        }
                        IconKt.Icon-ww6aTOc(imageVector, str, modifier, j, $composer3, 384, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, (($dirty >> 9) & 14) | 196608 | ($dirty & 896), 26);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            tint2 = tint3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Color color2 = tint2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2) {
                    return BrowserSheetKt.ToolbarIcon_M8YrEPQ$lambda$30(icon, contentDesc, enabled, function0, color2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: BrowserAddressBarIcon-RPmYEkk, reason: not valid java name */
    public static final void m56BrowserAddressBarIconRPmYEkk(final boolean isLoading, final long accent, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1534868430);
        ComposerKt.sourceInformation($composer3, "C(BrowserAddressBarIcon)P(1,0:c#ui.graphics.Color)559@25324L948:BrowserSheet.kt#3hn1to");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(isLoading) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(accent) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1534868430, $dirty2, -1, "com.openminis.app.ui.browser.BrowserAddressBarIcon (BrowserSheet.kt:554)");
            }
            Modifier modifier$iv = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24));
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (54 << 3) & 112;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1776031733, "C563@25431L225:BrowserSheet.kt#3hn1to");
            ImageVector language = LanguageKt.getLanguage(Icons.INSTANCE.getDefault());
            Modifier modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14));
            $composer3.startReplaceGroup(-1858402790);
            ComposerKt.sourceInformation($composer3, "567@25617L11");
            long j = isLoading ? accent : MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
            $composer3.endReplaceGroup();
            IconKt.Icon-ww6aTOc(language, (String) null, modifier, j, $composer3, 432, 0);
            $composer3.startReplaceGroup(-1858399410);
            ComposerKt.sourceInformation($composer3, "575@26072L184");
            if (isLoading) {
                $composer2 = $composer3;
                DecorativeAnimationKt.DecorativeSpinner-eYu-_1M(accent, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22)), Dp.constructor-impl((float) 1.5d), 0.0f, 1000, $composer2, (($dirty2 >> 3) & 14) | 25008, 8);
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return BrowserSheetKt.BrowserAddressBarIcon_RPmYEkk$lambda$32(isLoading, accent, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x0278  */
    /* JADX WARN: Code duplicated, block: B:49:0x0284  */
    /* JADX WARN: Code duplicated, block: B:50:0x028a  */
    /* JADX WARN: Code duplicated, block: B:69:0x04fd  */
    /* JADX INFO: renamed from: AgentBrowsingOverlay-Iv8Zu3U, reason: not valid java name */
    public static final void m55AgentBrowsingOverlayIv8Zu3U(final long accent, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        boolean invalid$iv;
        Object it$iv;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1558644062);
        ComposerKt.sourceInformation($composer3, "C(AgentBrowsingOverlay)P(0:c#ui.graphics.Color)592@26704L24,598@26891L2,594@26734L1632:BrowserSheet.kt#3hn1to");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(accent) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1558644062, $dirty2, -1, "com.openminis.app.ui.browser.AgentBrowsingOverlay (BrowserSheet.kt:587)");
            }
            final State tick = DecorativeAnimationKt.rememberDecorativeTick($composer3, 0);
            Modifier modifier = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            $composer3.startReplaceGroup(1246582640);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSheet.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$$ExternalSyntheticLambda9
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv = ClickableKt.clickable-oSLSa3U$default(modifier, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv2, 14, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -650100966, "C601@26956L1404:BrowserSheet.kt#3hn1to");
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(Modifier.Companion, Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), Dp.constructor-impl(20), Dp.constructor-impl(12));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i4 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1864712249, "C610@27322L123,607@27214L299,615@27526L29,617@27590L47,616@27568L222,622@27803L29,623@27845L187,629@28045L29,631@28109L41,630@28087L263:BrowserSheet.kt#3hn1to");
                Modifier modifier2 = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8));
                $composer3.startReplaceGroup(78397767);
                ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSheet.kt#9igjgp");
                invalid$iv = $composer3.changed(tick);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$$ExternalSyntheticLambda10
                        public final Object invoke(Object obj) {
                            return BrowserSheetKt.AgentBrowsingOverlay_Iv8Zu3U$lambda$38$lambda$37$lambda$36$lambda$35(tick, (GraphicsLayerScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer3.endReplaceGroup();
                BoxKt.Box(BackgroundKt.background-bw27NRU(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) it$iv), accent, RoundedCornerShapeKt.getCircleShape()), $composer3, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.browser_minis_browsing, $composer3, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200064, 0, 131026);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(1)), Dp.constructor-impl(14)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer3, 6);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                $composer2 = $composer3;
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.browser_takeover, $composer3, 0), ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), accent, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 << 6) & 896) | 199680, 0, 131024);
                ComposerKt.sourceInformationMarkerEnd($composer3);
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
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -650100966, "C601@26956L1404:BrowserSheet.kt#3hn1to");
            Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(Modifier.Companion, Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), Dp.constructor-impl(20), Dp.constructor-impl(12));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv3 = (384 << 3) & 112;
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
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            int i8 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1864712249, "C610@27322L123,607@27214L299,615@27526L29,617@27590L47,616@27568L222,622@27803L29,623@27845L187,629@28045L29,631@28109L41,630@28087L263:BrowserSheet.kt#3hn1to");
            Modifier modifier3 = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8));
            $composer3.startReplaceGroup(78397767);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSheet.kt#9igjgp");
            invalid$iv = $composer3.changed(tick);
            it$iv = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj) {
                    return BrowserSheetKt.AgentBrowsingOverlay_Iv8Zu3U$lambda$38$lambda$37$lambda$36$lambda$35(tick, (GraphicsLayerScope) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv3);
            it$iv = value$iv3;
            $composer3.endReplaceGroup();
            BoxKt.Box(BackgroundKt.background-bw27NRU(GraphicsLayerModifierKt.graphicsLayer(modifier3, (Function1) it$iv), accent, RoundedCornerShapeKt.getCircleShape()), $composer3, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.browser_minis_browsing, $composer3, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200064, 0, 131026);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(1)), Dp.constructor-impl(14)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer3, 6);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.browser_takeover, $composer3, 0), ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), accent, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 << 6) & 896) | 199680, 0, 131024);
            ComposerKt.sourceInformationMarkerEnd($composer3);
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
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return BrowserSheetKt.AgentBrowsingOverlay_Iv8Zu3U$lambda$39(accent, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AgentBrowsingOverlay_Iv8Zu3U$lambda$38$lambda$37$lambda$36$lambda$35(State $tick, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha((DecorativeAnimationKt.decorativePingPong(DecorativeAnimationKt.decorativePhase$default(((Number) $tick.getValue()).longValue(), 3000, 0, 4, (Object) null)) * 0.7f) + 0.3f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String normalizeURLInput(String input) throws UnsupportedEncodingException {
        String trimmed = StringsKt.trim(input).toString();
        if (StringsKt.contains$default(trimmed, "://", false, 2, (Object) null)) {
            return trimmed;
        }
        if (StringsKt.contains$default(trimmed, ' ', false, 2, (Object) null) || !StringsKt.contains$default(trimmed, '.', false, 2, (Object) null)) {
            return "https://www.google.com/search?q=" + URLEncoder.encode(trimmed, "UTF-8");
        }
        return "https://" + trimmed;
    }
}
