package com.openminis.app.ui.settings;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.autofill.HintConstants;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.AddKt;
import androidx.compose.material.icons.outlined.ContentCopyKt;
import androidx.compose.material.icons.outlined.KeyKt;
import androidx.compose.material.icons.outlined.OpenInBrowserKt;
import androidx.compose.material.icons.outlined.RestoreKt;
import androidx.compose.material.icons.outlined.TroubleshootKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.remote.RemoteStatus;
import com.mibot.core.uistate.UiStates;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.auth.OAuthTabLauncher;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.network.NetworkAlertCenter;
import com.openminis.app.network.NetworkAlertEvent;
import com.openminis.app.network.NetworkDiagnostics;
import com.openminis.app.network.NetworkHub;
import com.openminis.app.network.NetworkRoute;
import com.openminis.app.network.NetworkScope;
import com.openminis.app.network.NetworkSettings;
import com.openminis.app.network.ProxyServer;
import com.openminis.app.network.TailscaleLoginFlow;
import com.openminis.app.network.TailscalePeer;
import com.openminis.app.network.TailscaleStatus;
import com.openminis.app.network.WebViewNetworkProxy;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.components.DialogTextFieldKt;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.navigation.Routes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: NetworkSettingsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u001a5\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0002\u0010\t\u001a\u0015\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\u0010\r\u001a\u0015\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001a\u001d\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0001¢\u0006\u0002\u0010\u0017\u001aU\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00142\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00072\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0001¢\u0006\u0002\u0010\"\u001aW\u0010#\u001a\u00020\u00012\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00072\u001e\u0010%\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0'\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010&2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010(\u001a%\u0010)\u001a\u00020\u00012\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020\u001bH\u0003¢\u0006\u0002\u0010.\u001a\r\u0010/\u001a\u00020\u0001H\u0003¢\u0006\u0002\u00100\u001a+\u00101\u001a\u00020\u00012\u0006\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\u001b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u00104\u001a\u001b\u00105\u001a\u00020\u00012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u00106\u001a\u0018\u00107\u001a\u00020\u001b2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\fH\u0002¨\u0006;²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\n\u0010*\u001a\u00020+X\u008a\u0084\u0002²\u0006\n\u0010,\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\f\u0010<\u001a\u0004\u0018\u00010\fX\u008a\u0084\u0002²\u0006\f\u0010=\u001a\u0004\u0018\u00010>X\u008a\u008e\u0002²\u0006\f\u0010?\u001a\u0004\u0018\u00010\u001eX\u008a\u008e\u0002²\u0006\n\u0010@\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010A\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010B\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010C\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010D\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010E\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\u0016\u0010F\u001a\u000e\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020I0GX\u008a\u0084\u0002²\u0006\f\u0010J\u001a\u0004\u0018\u00010\fX\u008a\u0084\u0002²\u0006\n\u0010K\u001a\u00020LX\u008a\u0084\u0002²\u0006\n\u0010M\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\n\u0010N\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u0010\u0010O\u001a\b\u0012\u0004\u0012\u00020\f0'X\u008a\u008e\u0002²\u0006\n\u0010P\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\f\u0010Q\u001a\u0004\u0018\u00010RX\u008a\u008e\u0002²\u0006\n\u0010S\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010T\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010U\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010V\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010W\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010X\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010Y\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010Z\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010[\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\u0018\u0010\\\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f\u0018\u00010]X\u008a\u008e\u0002²\u0006\n\u0010^\u001a\u00020\fX\u008a\u008e\u0002"}, d2 = {"NetworkSettingsScreen", "", "onBack", "Lkotlin/Function0;", "page", "Lcom/openminis/app/ui/settings/NetworkPage;", Routes.PROVIDER_LIST, "", "Lcom/openminis/app/ui/settings/NetworkProviderRow;", "(Lkotlin/jvm/functions/Function0;Lcom/openminis/app/ui/settings/NetworkPage;Ljava/util/List;Landroidx/compose/runtime/Composer;II)V", "ProviderNetworkRouteSection", "instanceId", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "scopeTitle", "scope", "Lcom/openminis/app/network/NetworkScope;", "(Lcom/openminis/app/network/NetworkScope;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "routeLabel", "route", "Lcom/openminis/app/network/NetworkRoute;", Routes.SETTINGS, "Lcom/openminis/app/network/NetworkSettings;", "(Lcom/openminis/app/network/NetworkRoute;Lcom/openminis/app/network/NetworkSettings;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "RoutePickerDialog", ChatSearchUnits.TITLE, "includeFollowDefault", "", "current", "proxies", "Lcom/openminis/app/network/ProxyServer;", "onPick", "Lkotlin/Function1;", "onDismiss", "(Ljava/lang/String;ZLcom/openminis/app/network/NetworkRoute;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AddProviderRoutesSheet", "candidates", "onAdd", "Lkotlin/Function2;", "", "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "StatusRow", "ts", "Lcom/openminis/app/network/TailscaleStatus;", "applying", RemoteStatus.PAUSED, "(Lcom/openminis/app/network/TailscaleStatus;ZZLandroidx/compose/runtime/Composer;I)V", "DiagnosticsSection", "(Landroidx/compose/runtime/Composer;I)V", "ProxyEditorDialog", "proxy", "isNew", "(Lcom/openminis/app/network/ProxyServer;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AuthKeyDialog", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "openSignInPage", "context", "Landroid/content/Context;", ImagesContract.URL, "app_githubDebug", "lastError", "routePicker", "Lcom/openminis/app/ui/settings/RoutePickerTarget;", "editingProxy", "showAuthKey", "showHostname", "showExitNode", "showDevices", "confirmClear", "addingProviderRoutes", "failing", "", "Lcom/openminis/app/network/NetworkAlertEvent$Subject;", "Lcom/openminis/app/network/NetworkAlertEvent;", "pendingProxy", "login", "Lcom/openminis/app/network/TailscaleLoginFlow$State;", "draft", "picking", UiStates.SELECTED, "running", "report", "Lcom/openminis/app/network/NetworkDiagnostics$Report;", "copied", HintConstants.AUTOFILL_HINT_NAME, "kind", "host", "portText", HintConstants.AUTOFILL_HINT_USERNAME, HintConstants.AUTOFILL_HINT_PASSWORD, "bypassText", "testing", "testResult", "Lkotlin/Pair;", "key"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NetworkSettingsScreenKt {

    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[NetworkPage.values().length];
            try {
                iArr2[NetworkPage.ROUTING.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr2[NetworkPage.TAILSCALE.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[NetworkPage.PROXIES.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[NetworkScope.values().length];
            try {
                iArr3[NetworkScope.SHELL.ordinal()] = 1;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr3[NetworkScope.BROWSER.ordinal()] = 2;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr3[NetworkScope.MCP.ordinal()] = 3;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr3[NetworkScope.BACKUP.ordinal()] = 4;
            } catch (NoSuchFieldError e9) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddProviderRoutesSheet$lambda$95(List list, List list2, Function2 function2, Function0 function0, int i, Composer composer, int i2) {
        AddProviderRoutesSheet(list, list2, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthKeyDialog$lambda$144(Function0 function0, int i, Composer composer, int i2) {
        AuthKeyDialog(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiagnosticsSection$lambda$109(int i, Composer composer, int i2) {
        DiagnosticsSection(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkSettingsScreen$lambda$73(Function0 function0, NetworkPage networkPage, List list, int i, int i2, Composer composer, int i3) {
        NetworkSettingsScreen(function0, networkPage, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderNetworkRouteSection$lambda$82(String str, int i, Composer composer, int i2) {
        ProviderNetworkRouteSection(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProxyEditorDialog$lambda$140(ProxyServer proxyServer, boolean z, Function0 function0, int i, Composer composer, int i2) {
        ProxyEditorDialog(proxyServer, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoutePickerDialog$lambda$86(String str, boolean z, NetworkRoute networkRoute, List list, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        RoutePickerDialog(str, z, networkRoute, list, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatusRow$lambda$99(TailscaleStatus tailscaleStatus, boolean z, boolean z2, int i, Composer composer, int i2) {
        StatusRow(tailscaleStatus, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void NetworkSettingsScreen(final Function0<Unit> onBack, NetworkPage page, List<NetworkProviderRow> list, Composer $composer, final int $changed, final int i) {
        NetworkPage networkPage;
        List<NetworkProviderRow> list2;
        List<NetworkProviderRow> listEmptyList;
        int i2;
        NetworkPage page2;
        NetworkRoute current;
        String label;
        Object value$iv;
        final MutableState routePicker$delegate;
        Composer $composer2;
        final MutableState confirmClear$delegate;
        final MutableState showDevices$delegate;
        final MutableState editingProxy$delegate;
        final MutableState showHostname$delegate;
        boolean z;
        final MutableState addingProviderRoutes$delegate;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(-1881712122);
        ComposerKt.sourceInformation($composer3, "C(NetworkSettingsScreen)103@4856L16,104@4908L16,105@4965L16,106@5024L16,107@5072L7,109@5104L53,110@5182L47,111@5253L34,112@5312L34,113@5371L34,114@5429L34,115@5488L34,116@5555L34,124@6093L7,125@6137L707,125@6105L739,143@6999L16,144@7070L16,145@7126L256,145@7091L291,154@7593L16,155@7635L164,155@7614L185,160@7872L7,161@7917L489,161@7884L522,173@8424L244,180@8722L12988,180@8673L13037,566@28056L24,569@28281L247,574@28558L133,565@28012L690:NetworkSettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 4 : 2;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty |= 48;
            networkPage = page;
        } else if (($changed & 48) == 0) {
            networkPage = page;
            $dirty |= $composer3.changed(networkPage) ? 32 : 16;
        } else {
            networkPage = page;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty |= 384;
            list2 = list;
        } else if (($changed & 384) == 0) {
            list2 = list;
            $dirty |= $composer3.changedInstance(list2) ? 256 : 128;
        } else {
            list2 = list;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            page2 = networkPage;
            listEmptyList = list2;
            $composer2 = $composer3;
        } else {
            NetworkPage page3 = i3 != 0 ? NetworkPage.ROUTING : networkPage;
            listEmptyList = i4 != 0 ? CollectionsKt.emptyList() : list2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1881712122, $dirty2, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen (NetworkSettingsScreen.kt:102)");
            }
            final State settings$delegate = SnapshotStateKt.collectAsState(NetworkHub.INSTANCE.getSettings(), null, $composer3, 0, 1);
            final State ts$delegate = SnapshotStateKt.collectAsState(NetworkHub.INSTANCE.getTailscale(), null, $composer3, 0, 1);
            final State applying$delegate = SnapshotStateKt.collectAsState(NetworkHub.INSTANCE.getApplying(), null, $composer3, 0, 1);
            final State lastError$delegate = SnapshotStateKt.collectAsState(NetworkHub.INSTANCE.getLastError(), null, $composer3, 0, 1);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            $composer3.startReplaceGroup(-1855599893);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            final MutableState routePicker$delegate2 = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1855597403);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv2 = mutableStateMutableStateOf$default;
            }
            final MutableState editingProxy$delegate2 = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1855595144);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState showAuthKey$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1855593256);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object value$iv4 = $composer3.rememberedValue();
            if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
            }
            final MutableState showHostname$delegate2 = (MutableState) value$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1855591368);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object value$iv5 = $composer3.rememberedValue();
            if (value$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
            }
            final MutableState mutableState = (MutableState) value$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1855589512);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object value$iv6 = $composer3.rememberedValue();
            if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
            }
            final MutableState mutableState2 = (MutableState) value$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1855587624);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object value$iv7 = $composer3.rememberedValue();
            if (value$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv7);
            }
            final MutableState mutableState3 = (MutableState) value$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1855585480);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object value$iv8 = $composer3.rememberedValue();
            if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv8);
            }
            final MutableState addingProviderRoutes$delegate2 = (MutableState) value$iv8;
            $composer3.endReplaceGroup();
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final LifecycleOwner pollLifecycle = (LifecycleOwner) objConsume2;
            $composer3.startReplaceGroup(-1855566183);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(pollLifecycle);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$31$lambda$30(pollLifecycle, (DisposableEffectScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv9);
                it$iv4 = value$iv9;
            }
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(pollLifecycle, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv4, $composer3, 0);
            final State failing$delegate = SnapshotStateKt.collectAsState(NetworkAlertCenter.INSTANCE.getFailing(), null, $composer3, 0, 1);
            State pendingProxy$delegate = SnapshotStateKt.collectAsState(NetworkHub.INSTANCE.getPendingProxyEditor(), null, $composer3, 0, 1);
            String strNetworkSettingsScreen$lambda$33 = NetworkSettingsScreen$lambda$33(pendingProxy$delegate);
            $composer3.startReplaceGroup(-1855534986);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(pendingProxy$delegate) | (($dirty2 & 112) == 32) | $composer3.changed(settings$delegate);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv10 = (Function2) new NetworkSettingsScreenKt$NetworkSettingsScreen$2$1(page3, pendingProxy$delegate, settings$delegate, editingProxy$delegate2, null);
                $composer3.updateRememberedValue(value$iv10);
                it$iv5 = value$iv10;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(page3, strNetworkSettingsScreen$lambda$33, (Function2) it$iv5, $composer3, ($dirty2 >> 3) & 14);
            final State login$delegate = SnapshotStateKt.collectAsState(NetworkHub.INSTANCE.getBrowserLogin().getState(), null, $composer3, 0, 1);
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-1855518790);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changedInstance(context);
            NetworkSettingsScreenKt$NetworkSettingsScreen$3$1 value$iv11 = $composer3.rememberedValue();
            if (invalid$iv3 || value$iv11 == Composer.INSTANCE.getEmpty()) {
                value$iv11 = new NetworkSettingsScreenKt$NetworkSettingsScreen$3$1(context, null);
                $composer3.updateRememberedValue(value$iv11);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv11, $composer3, 6);
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner2 = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer3.consume(localLifecycleOwner2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final LifecycleOwner lifecycleOwner = (LifecycleOwner) objConsume3;
            $composer3.startReplaceGroup(-1855509441);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changedInstance(lifecycleOwner);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv12 = new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$40$lambda$39(lifecycleOwner, (DisposableEffectScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv12);
                it$iv6 = value$iv12;
            }
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(lifecycleOwner, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv6, $composer3, 0);
            switch (WhenMappings.$EnumSwitchMapping$1[page3.ordinal()]) {
                case 1:
                    i2 = R.string.network_routing_title;
                    break;
                case 2:
                    i2 = R.string.network_tailscale;
                    break;
                case 3:
                    i2 = R.string.network_proxies;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            String title = StringResources_androidKt.stringResource(i2, $composer3, 0);
            final NetworkPage networkPage2 = page3;
            final List<NetworkProviderRow> list3 = listEmptyList;
            page2 = page3;
            SettingsComponentsKt.SettingsScaffold(title, onBack, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(2121052900, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt.NetworkSettingsScreen.5
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope SettingsScaffold, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
                    ComposerKt.sourceInformation($composer4, "C414@21103L54,414@21169L43,414@21214L490,414@21078L626:NetworkSettingsScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2121052900, $changed2, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous> (NetworkSettingsScreen.kt:182)");
                        }
                        $composer4.startReplaceGroup(1910865319);
                        ComposerKt.sourceInformation($composer4, "183@8876L47,183@8851L608");
                        if (NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(settings$delegate).getForceDirect()) {
                            SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.network_paused_message, $composer4, 0), null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12047getLambda3$app_githubDebug(), $composer4, 3072, 5);
                        }
                        $composer4.endReplaceGroup();
                        $composer4.startReplaceGroup(1910890306);
                        ComposerKt.sourceInformation($composer4, "201@9667L53,201@9732L53,202@9797L324,200@9629L492");
                        if (networkPage2 == NetworkPage.ROUTING) {
                            SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.network_default_route_footer, $composer4, 0) + "\n\n" + StringResources_androidKt.stringResource(R.string.network_default_route_covers, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(-1485176166, true, new AnonymousClass1(settings$delegate, routePicker$delegate2), $composer4, 54), $composer4, 3072, 5);
                        }
                        $composer4.endReplaceGroup();
                        $composer4.startReplaceGroup(1910912628);
                        ComposerKt.sourceInformation($composer4, "213@10225L42,214@10290L49,215@10351L4856,212@10187L5020");
                        if (networkPage2 == NetworkPage.TAILSCALE) {
                            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.network_tailscale, $composer4, 0), StringResources_androidKt.stringResource(R.string.network_tailscale_footer, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(658307995, true, new AnonymousClass2(settings$delegate, ts$delegate, applying$delegate, login$delegate, showAuthKey$delegate, showHostname$delegate2, mutableState, mutableState2, mutableState3), $composer4, 54), $composer4, 3072, 4);
                        }
                        $composer4.endReplaceGroup();
                        $composer4.startReplaceGroup(1911075371);
                        ComposerKt.sourceInformation($composer4, "300@15520L57,300@15579L634,300@15495L718");
                        if (networkPage2 == NetworkPage.TAILSCALE && NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(settings$delegate).getTailscaleEnabled() && NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$1(ts$delegate).isLoggedIn() && NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(settings$delegate).getExitNodeIP() != null) {
                            SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.network_exit_node_privacy_footer, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(-1493175140, true, new AnonymousClass3(settings$delegate), $composer4, 54), $composer4, 3072, 5);
                        }
                        $composer4.endReplaceGroup();
                        final NetworkAlertEvent tsFailure = (NetworkAlertEvent) NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$32(failing$delegate).get(NetworkAlertEvent.Subject.Tailscale.INSTANCE);
                        $composer4.startReplaceGroup(1911109516);
                        ComposerKt.sourceInformation($composer4, "319@16578L57,319@16637L86,319@16553L170");
                        if (networkPage2 == NetworkPage.TAILSCALE && NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(settings$delegate).getTailscaleEnabled() && tsFailure != null) {
                            SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.network_tailscale_failing_footer, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(650309021, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt.NetworkSettingsScreen.5.4
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                    invoke(columnScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope SettingsSection, Composer $composer5, int $changed3) {
                                    Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                                    ComposerKt.sourceInformation($composer5, "C320@16655L54:NetworkSettingsScreen.kt#jsbuih");
                                    if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(650309021, $changed3, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous>.<anonymous> (NetworkSettingsScreen.kt:320)");
                                        }
                                        NetworkAlertBannerKt.NetworkFailureNote(tsFailure, PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer5, 48, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer5.skipToGroupEnd();
                                }
                            }, $composer4, 54), $composer4, 3072, 5);
                        }
                        $composer4.endReplaceGroup();
                        $composer4.startReplaceGroup(1911120355);
                        ComposerKt.sourceInformation($composer4, "326@16833L40,327@16896L47,328@16955L1069,325@16795L1229");
                        if (networkPage2 == NetworkPage.PROXIES) {
                            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.network_proxies, $composer4, 0), StringResources_androidKt.stringResource(R.string.network_proxies_footer, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(-1501174114, true, new C03095(settings$delegate, failing$delegate, editingProxy$delegate2), $composer4, 54), $composer4, 3072, 4);
                        }
                        $composer4.endReplaceGroup();
                        $composer4.startReplaceGroup(1911161280);
                        ComposerKt.sourceInformation($composer4, "355@18124L40,357@18281L47,357@18338L45,359@18520L408,354@18086L842");
                        if (networkPage2 == NetworkPage.ROUTING) {
                            String strStringResource = StringResources_androidKt.stringResource(R.string.network_used_by, $composer4, 0);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.network_used_by_footer, $composer4, 0);
                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.network_shell_limits, $composer4, 0);
                            $composer4.startReplaceGroup(1911171709);
                            ComposerKt.sourceInformation($composer4, "358@18450L49");
                            String str = WebViewNetworkProxy.INSTANCE.isSupported() ? "" : StringUtils.LF + StringResources_androidKt.stringResource(R.string.network_browser_no_proxy, $composer4, 0);
                            $composer4.endReplaceGroup();
                            SettingsComponentsKt.SettingsSection(strStringResource, strStringResource2 + StringUtils.LF + strStringResource3 + str, null, ComposableLambdaKt.rememberComposableLambda(642310047, true, new AnonymousClass6(settings$delegate, routePicker$delegate2), $composer4, 54), $composer4, 3072, 4);
                        }
                        $composer4.endReplaceGroup();
                        Iterable $this$filter$iv = list3;
                        State<NetworkSettings> state = settings$delegate;
                        Collection destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$filter$iv) {
                            NetworkProviderRow it = (NetworkProviderRow) element$iv$iv;
                            Iterable $this$filter$iv2 = $this$filter$iv;
                            if (NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(state).getProviderRoutes().containsKey(it.getId())) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                            $this$filter$iv = $this$filter$iv2;
                        }
                        List routed = (List) destination$iv$iv;
                        Iterable $this$filter$iv3 = list3;
                        State<NetworkSettings> state2 = settings$delegate;
                        Collection destination$iv$iv2 = new ArrayList();
                        for (Object element$iv$iv2 : $this$filter$iv3) {
                            NetworkProviderRow it2 = (NetworkProviderRow) element$iv$iv2;
                            Iterable $this$filter$iv4 = $this$filter$iv3;
                            if (!NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(state2).getProviderRoutes().containsKey(it2.getId())) {
                                destination$iv$iv2.add(element$iv$iv2);
                            }
                            $this$filter$iv3 = $this$filter$iv4;
                        }
                        List unrouted = (List) destination$iv$iv2;
                        $composer4.startReplaceGroup(1911213117);
                        ComposerKt.sourceInformation($composer4, "381@19767L55,382@19845L58,383@19915L723,380@19729L909");
                        if (networkPage2 == NetworkPage.ROUTING && !list3.isEmpty()) {
                            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.settings_section_llm_providers, $composer4, 0), StringResources_androidKt.stringResource(R.string.network_providers_unlisted_footer, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(-1509173088, true, new AnonymousClass7(routed, unrouted, settings$delegate, routePicker$delegate2, addingProviderRoutes$delegate2), $composer4, 54), $composer4, 3072, 4);
                        }
                        $composer4.endReplaceGroup();
                        final String err = NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$3(lastError$delegate);
                        $composer4.startReplaceGroup(1911244110);
                        ComposerKt.sourceInformation($composer4, "*402@20700L262,402@20684L278");
                        if (err != null) {
                            SettingsComponentsKt.SettingsSection(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1748048766, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$8$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                    invoke(columnScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope SettingsSection, Composer $composer5, int $changed3) {
                                    Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                                    ComposerKt.sourceInformation($composer5, "C406@20853L10,403@20718L230:NetworkSettingsScreen.kt#jsbuih");
                                    if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1748048766, $changed3, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous>.<anonymous>.<anonymous> (NetworkSettingsScreen.kt:403)");
                                        }
                                        TextKt.m3225Text4IGK_g(err, PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getBodySmall(), $composer5, 48, 0, 65528);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer5.skipToGroupEnd();
                                }
                            }, $composer4, 54), $composer4, 3072, 7);
                            Unit unit2 = Unit.INSTANCE;
                        }
                        $composer4.endReplaceGroup();
                        $composer4.startReplaceGroup(1911254186);
                        ComposerKt.sourceInformation($composer4, "412@21015L20");
                        if (networkPage2 == NetworkPage.ROUTING) {
                            NetworkSettingsScreenKt.DiagnosticsSection($composer4, 0);
                        }
                        $composer4.endReplaceGroup();
                        if (networkPage2 == NetworkPage.ROUTING) {
                            SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.network_restore_direct_footer, $composer4, 0) + "\n\n" + StringResources_androidKt.stringResource(R.string.network_entry_note, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(-1517172062, true, new AnonymousClass9(settings$delegate), $composer4, 54), $composer4, 3072, 5);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$1, reason: invalid class name */
                /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<RoutePickerTarget> $routePicker$delegate;
                    final /* synthetic */ State<NetworkSettings> $settings$delegate;

                    AnonymousClass1(State<NetworkSettings> state, MutableState<RoutePickerTarget> mutableState) {
                        this.$settings$delegate = state;
                        this.$routePicker$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C204@9853L46,205@9925L63,206@10016L43,203@9811L300:NetworkSettingsScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1485176166, $changed, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous>.<anonymous> (NetworkSettingsScreen.kt:203)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.network_default_route, $composer, 0);
                            String strRouteLabel = NetworkSettingsScreenKt.routeLabel(NetworkRoute.INSTANCE.parse(NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(this.$settings$delegate).getDefaultRoute()), NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(this.$settings$delegate), $composer, 0);
                            $composer.startReplaceGroup(-1189647265);
                            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                            final MutableState<RoutePickerTarget> mutableState = this.$routePicker$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m12363SettingsValueRowbogVsAg(strStringResource, strRouteLabel, null, null, 0L, 0L, (Function0) it$iv, false, $composer, 14155776, 60);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState $routePicker$delegate) {
                        NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$6($routePicker$delegate, RoutePickerTarget.Default.INSTANCE);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$2, reason: invalid class name */
                /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ State<Boolean> $applying$delegate;
                    final /* synthetic */ MutableState<Boolean> $confirmClear$delegate;
                    final /* synthetic */ State<TailscaleLoginFlow.State> $login$delegate;
                    final /* synthetic */ State<NetworkSettings> $settings$delegate;
                    final /* synthetic */ MutableState<Boolean> $showAuthKey$delegate;
                    final /* synthetic */ MutableState<Boolean> $showDevices$delegate;
                    final /* synthetic */ MutableState<Boolean> $showExitNode$delegate;
                    final /* synthetic */ MutableState<Boolean> $showHostname$delegate;
                    final /* synthetic */ State<TailscaleStatus> $ts$delegate;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass2(State<NetworkSettings> state, State<TailscaleStatus> state2, State<Boolean> state3, State<? extends TailscaleLoginFlow.State> state4, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5) {
                        this.$settings$delegate = state;
                        this.$ts$delegate = state2;
                        this.$applying$delegate = state3;
                        this.$login$delegate = state4;
                        this.$showAuthKey$delegate = mutableState;
                        this.$showHostname$delegate = mutableState2;
                        this.$showExitNode$delegate = mutableState3;
                        this.$showDevices$delegate = mutableState4;
                        this.$confirmClear$delegate = mutableState5;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Composer composer;
                        String str;
                        String str2;
                        Object element$iv;
                        int count$iv;
                        TailscalePeer p;
                        String str3;
                        String str4;
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C217@10408L42,219@10539L62,216@10365L308,223@10735L45,264@13488L44,266@13678L23,263@13442L278,269@13784L50,271@13927L58,268@13737L267,288@14905L56,289@15010L11,290@15059L23,287@14864L319:NetworkSettingsScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(658307995, $changed, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous>.<anonymous> (NetworkSettingsScreen.kt:216)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.network_tailscale, $composer, 0);
                            boolean tailscaleEnabled = NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(this.$settings$delegate).getTailscaleEnabled();
                            $composer.startReplaceGroup(-1189630510);
                            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$2$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass2.invoke$lambda$2$lambda$1(((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m12362SettingsSwitchRow1YH7lEI(strStringResource, null, tailscaleEnabled, (Function1) it$iv, null, 0L, false, NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(this.$settings$delegate).getTailscaleEnabled(), $composer, 3072, 114);
                            if (NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(this.$settings$delegate).getTailscaleEnabled()) {
                                NetworkSettingsScreenKt.StatusRow(NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$1(this.$ts$delegate), NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$2(this.$applying$delegate), NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(this.$settings$delegate).getForceDirect(), $composer, 0);
                                $composer.startReplaceGroup(-1189619688);
                                ComposerKt.sourceInformation($composer, "230@11215L46,241@12120L35,229@11170L1200,258@13228L47,260@13362L22,257@13183L224");
                                if (NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$1(this.$ts$delegate).getNeedsLogin()) {
                                    boolean opening = Intrinsics.areEqual(NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$35(this.$login$delegate), TailscaleLoginFlow.State.OpeningPage.INSTANCE);
                                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.network_login_browser, $composer, 0);
                                    TailscaleLoginFlow.State l = NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$35(this.$login$delegate);
                                    if (Intrinsics.areEqual(l, TailscaleLoginFlow.State.OpeningPage.INSTANCE)) {
                                        $composer.startReplaceGroup(-1189602494);
                                        ComposerKt.sourceInformation($composer, "232@11415L46");
                                        String strStringResource3 = StringResources_androidKt.stringResource(R.string.network_login_opening, $composer, 0);
                                        $composer.endReplaceGroup();
                                        str3 = strStringResource3;
                                    } else if (Intrinsics.areEqual(l, TailscaleLoginFlow.State.InBrowser.INSTANCE)) {
                                        $composer.startReplaceGroup(-1189598043);
                                        ComposerKt.sourceInformation($composer, "233@11554L49");
                                        String strStringResource4 = StringResources_androidKt.stringResource(R.string.network_login_in_browser, $composer, 0);
                                        $composer.endReplaceGroup();
                                        str3 = strStringResource4;
                                    } else if (l instanceof TailscaleLoginFlow.State.Failed) {
                                        $composer.startReplaceGroup(-1189593288);
                                        ComposerKt.sourceInformation($composer, "234@11696L260");
                                        String strStringResource5 = StringResources_androidKt.stringResource(((TailscaleLoginFlow.State.Failed) l).getReason() == TailscaleLoginFlow.Reason.NO_BROWSER ? R.string.network_login_no_browser : R.string.network_login_no_page, $composer, 0);
                                        $composer.endReplaceGroup();
                                        str3 = strStringResource5;
                                    } else {
                                        $composer.startReplaceGroup(1777600425);
                                        $composer.endReplaceGroup();
                                        str3 = null;
                                    }
                                    ImageVector openInBrowser = OpenInBrowserKt.getOpenInBrowser(Icons.Outlined.INSTANCE);
                                    $composer.startReplaceGroup(-1189579945);
                                    ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                                    Object it$iv2 = $composer.rememberedValue();
                                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$2$$ExternalSyntheticLambda4
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass2.invoke$lambda$4$lambda$3();
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv2);
                                        it$iv2 = value$iv2;
                                    }
                                    Function0 function0 = (Function0) it$iv2;
                                    $composer.endReplaceGroup();
                                    SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource2, str3, openInBrowser, 0L, function0, !opening, false, 0L, opening ? ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12048getLambda4$app_githubDebug() : null, 0.0f, null, $composer, CpioConstants.C_ISBLK, 0, 1736);
                                    final String url = NetworkHub.INSTANCE.getBrowserLogin().getLastUrl();
                                    TailscaleLoginFlow.State stateNetworkSettingsScreen$lambda$35 = NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$35(this.$login$delegate);
                                    TailscaleLoginFlow.State.Failed failed = stateNetworkSettingsScreen$lambda$35 instanceof TailscaleLoginFlow.State.Failed ? (TailscaleLoginFlow.State.Failed) stateNetworkSettingsScreen$lambda$35 : null;
                                    boolean noBrowser = (failed != null ? failed.getReason() : null) == TailscaleLoginFlow.Reason.NO_BROWSER;
                                    $composer.startReplaceGroup(-1189559594);
                                    ComposerKt.sourceInformation($composer, "250@12838L7,252@12919L48,254@13070L43,251@12870L270");
                                    if (!noBrowser || url == null) {
                                        str4 = "CC(remember):NetworkSettingsScreen.kt#9igjgp";
                                    } else {
                                        ProvidableCompositionLocal<ClipboardManager> localClipboardManager = CompositionLocalsKt.getLocalClipboardManager();
                                        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume = $composer.consume(localClipboardManager);
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        final ClipboardManager clipboard = (ClipboardManager) objConsume;
                                        String url2 = StringResources_androidKt.stringResource(R.string.network_copy_login_link, $composer, 0);
                                        ImageVector contentCopy = ContentCopyKt.getContentCopy(Icons.Outlined.INSTANCE);
                                        $composer.startReplaceGroup(-1189549537);
                                        ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                                        boolean invalid$iv = $composer.changedInstance(clipboard) | $composer.changed(url);
                                        Object it$iv3 = $composer.rememberedValue();
                                        if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                            Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$2$$ExternalSyntheticLambda5
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass2.invoke$lambda$6$lambda$5(clipboard, url);
                                                }
                                            };
                                            $composer.updateRememberedValue(value$iv3);
                                            it$iv3 = value$iv3;
                                        }
                                        $composer.endReplaceGroup();
                                        str4 = "CC(remember):NetworkSettingsScreen.kt#9igjgp";
                                        SettingsComponentsKt.m12361SettingsRowGQfvpZY(url2, null, contentCopy, 0L, (Function0) it$iv3, false, false, 0L, null, 0.0f, null, $composer, 0, 0, 2026);
                                    }
                                    $composer.endReplaceGroup();
                                    String strStringResource6 = StringResources_androidKt.stringResource(R.string.network_login_auth_key, $composer, 0);
                                    ImageVector key = KeyKt.getKey(Icons.Outlined.INSTANCE);
                                    $composer.startReplaceGroup(-1189540214);
                                    String str5 = str4;
                                    ComposerKt.sourceInformation($composer, str5);
                                    final MutableState<Boolean> mutableState = this.$showAuthKey$delegate;
                                    Object it$iv4 = $composer.rememberedValue();
                                    if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$2$$ExternalSyntheticLambda6
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass2.invoke$lambda$8$lambda$7(mutableState);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv4);
                                        it$iv4 = value$iv4;
                                    }
                                    $composer.endReplaceGroup();
                                    str = str5;
                                    composer = $composer;
                                    SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource6, null, key, 0L, (Function0) it$iv4, false, false, 0L, null, 0.0f, null, $composer, CpioConstants.C_ISBLK, 0, 2026);
                                } else {
                                    composer = $composer;
                                    str = "CC(remember):NetworkSettingsScreen.kt#9igjgp";
                                }
                                $composer.endReplaceGroup();
                                String strStringResource7 = StringResources_androidKt.stringResource(R.string.network_device_name, composer, 0);
                                composer.startReplaceGroup(-1189533194);
                                ComposerKt.sourceInformation(composer, "*265@13590L54");
                                Composer composer2 = composer;
                                String hostname = NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(this.$settings$delegate).getHostname();
                                if (hostname.length() == 0) {
                                    hostname = StringResources_androidKt.stringResource(R.string.network_device_name_automatic, composer2, 0);
                                }
                                String str6 = hostname;
                                $composer.endReplaceGroup();
                                composer2.startReplaceGroup(-1189530101);
                                String str7 = str;
                                ComposerKt.sourceInformation(composer2, str7);
                                final MutableState<Boolean> mutableState2 = this.$showHostname$delegate;
                                Object it$iv5 = $composer.rememberedValue();
                                if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$2$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass2.invoke$lambda$11$lambda$10(mutableState2);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv5);
                                    it$iv5 = value$iv5;
                                }
                                $composer.endReplaceGroup();
                                SettingsComponentsKt.m12363SettingsValueRowbogVsAg(strStringResource7, str6, null, null, 0L, 0L, (Function0) it$iv5, false, $composer, 1572864, 188);
                                String strStringResource8 = StringResources_androidKt.stringResource(R.string.network_use_subnet_routes, composer2, 0);
                                boolean acceptRoutes = NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(this.$settings$delegate).getAcceptRoutes();
                                composer2.startReplaceGroup(-1189522098);
                                ComposerKt.sourceInformation(composer2, str7);
                                Object it$iv6 = $composer.rememberedValue();
                                if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$2$$ExternalSyntheticLambda8
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass2.invoke$lambda$14$lambda$13(((Boolean) obj).booleanValue());
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv6);
                                    it$iv6 = value$iv6;
                                }
                                $composer.endReplaceGroup();
                                SettingsComponentsKt.m12362SettingsSwitchRow1YH7lEI(strStringResource8, null, acceptRoutes, (Function1) it$iv6, null, 0L, false, false, $composer, 3072, 242);
                                composer2.startReplaceGroup(-1189518322);
                                ComposerKt.sourceInformation(composer2, "276@14209L42,278@14389L23,275@14159L276,281@14506L40,283@14666L22,280@14456L255,285@14752L41,285@14805L23,285@14732L97");
                                if (NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$1(this.$ts$delegate).isLoggedIn()) {
                                    Iterable $this$firstOrNull$iv = NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$1(this.$ts$delegate).getPeers();
                                    State<NetworkSettings> state = this.$settings$delegate;
                                    Iterator it = $this$firstOrNull$iv.iterator();
                                    do {
                                        if (!it.hasNext()) {
                                            element$iv = null;
                                            break;
                                        } else {
                                            element$iv = it.next();
                                            p = (TailscalePeer) element$iv;
                                        }
                                    } while (!CollectionsKt.contains(p.getIps(), NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(state).getExitNodeIP()));
                                    TailscalePeer exit = (TailscalePeer) element$iv;
                                    String strStringResource9 = StringResources_androidKt.stringResource(R.string.network_exit_node, composer2, 0);
                                    String displayName = exit != null ? exit.getDisplayName() : null;
                                    composer2.startReplaceGroup(-1189510632);
                                    ComposerKt.sourceInformation(composer2, "277@14306L47");
                                    String strStringResource10 = displayName == null ? StringResources_androidKt.stringResource(R.string.network_exit_node_none, composer2, 0) : displayName;
                                    $composer.endReplaceGroup();
                                    composer2.startReplaceGroup(-1189507349);
                                    ComposerKt.sourceInformation(composer2, str7);
                                    final MutableState<Boolean> mutableState3 = this.$showExitNode$delegate;
                                    Object it$iv7 = $composer.rememberedValue();
                                    if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$2$$ExternalSyntheticLambda9
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass2.invoke$lambda$17$lambda$16(mutableState3);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv7);
                                        it$iv7 = value$iv7;
                                    }
                                    $composer.endReplaceGroup();
                                    SettingsComponentsKt.m12363SettingsValueRowbogVsAg(strStringResource9, strStringResource10, null, null, 0L, 0L, (Function0) it$iv7, false, $composer, 1572864, 188);
                                    String strStringResource11 = StringResources_androidKt.stringResource(R.string.network_devices, composer2, 0);
                                    Iterable $this$count$iv = NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$1(this.$ts$delegate).getPeers();
                                    if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                                        count$iv = 0;
                                    } else {
                                        count$iv = 0;
                                        for (Object element$iv2 : $this$count$iv) {
                                            TailscalePeer it2 = (TailscalePeer) element$iv2;
                                            if (it2.getOnline() && (count$iv = count$iv + 1) < 0) {
                                                CollectionsKt.throwCountOverflow();
                                            }
                                        }
                                    }
                                    String str8 = count$iv + "/" + NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$1(this.$ts$delegate).getPeers().size();
                                    composer2.startReplaceGroup(-1189498486);
                                    ComposerKt.sourceInformation(composer2, str7);
                                    final MutableState<Boolean> mutableState4 = this.$showDevices$delegate;
                                    Object it$iv8 = $composer.rememberedValue();
                                    if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$2$$ExternalSyntheticLambda10
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass2.invoke$lambda$20$lambda$19(mutableState4);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv8);
                                        it$iv8 = value$iv8;
                                    }
                                    $composer.endReplaceGroup();
                                    SettingsComponentsKt.m12363SettingsValueRowbogVsAg(strStringResource11, str8, null, null, 0L, 0L, (Function0) it$iv8, false, $composer, 1572864, 188);
                                    String strStringResource12 = StringResources_androidKt.stringResource(R.string.network_sign_out, composer2, 0);
                                    composer2.startReplaceGroup(-1189494037);
                                    ComposerKt.sourceInformation(composer2, str7);
                                    Object it$iv9 = $composer.rememberedValue();
                                    if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$2$$ExternalSyntheticLambda11
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass2.invoke$lambda$22$lambda$21();
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv9);
                                        it$iv9 = value$iv9;
                                    }
                                    $composer.endReplaceGroup();
                                    str2 = str7;
                                    SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource12, null, null, 0L, (Function0) it$iv9, false, false, 0L, null, 0.0f, null, $composer, CpioConstants.C_ISBLK, 0, 2030);
                                } else {
                                    str2 = str7;
                                }
                                $composer.endReplaceGroup();
                                String strStringResource13 = StringResources_androidKt.stringResource(R.string.network_sign_out_clear_ellipsis, $composer, r14);
                                long error = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError();
                                $composer.startReplaceGroup(-1189485909);
                                ComposerKt.sourceInformation($composer, str2);
                                final MutableState<Boolean> mutableState5 = this.$confirmClear$delegate;
                                Object it$iv10 = $composer.rememberedValue();
                                if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$2$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass2.invoke$lambda$24$lambda$23(mutableState5);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv10);
                                    it$iv10 = value$iv10;
                                }
                                $composer.endReplaceGroup();
                                SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource13, null, null, 0L, (Function0) it$iv10, false, false, error, null, 0.0f, null, $composer, 1794048, 0, 1806);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1(final boolean on) {
                        NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$2$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(on, (NetworkSettings) obj);
                            }
                        });
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final NetworkSettings invoke$lambda$2$lambda$1$lambda$0(boolean $on, NetworkSettings it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return NetworkSettings.copy$default(it, $on, null, false, null, null, null, null, null, false, false, false, 2046, null);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3() {
                        NetworkHub.INSTANCE.getBrowserLogin().begin();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$6$lambda$5(ClipboardManager $clipboard, String $url) {
                        $clipboard.setText(new AnnotatedString($url, null, 2, null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$8$lambda$7(MutableState $showAuthKey$delegate) {
                        NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$12($showAuthKey$delegate, true);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$11$lambda$10(MutableState $showHostname$delegate) {
                        NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$15($showHostname$delegate, true);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$14$lambda$13(final boolean on) {
                        NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass2.invoke$lambda$14$lambda$13$lambda$12(on, (NetworkSettings) obj);
                            }
                        });
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final NetworkSettings invoke$lambda$14$lambda$13$lambda$12(boolean $on, NetworkSettings it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return NetworkSettings.copy$default(it, false, null, $on, null, null, null, null, null, false, false, false, 2043, null);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$17$lambda$16(MutableState $showExitNode$delegate) {
                        NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$18($showExitNode$delegate, true);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$20$lambda$19(MutableState $showDevices$delegate) {
                        NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$21($showDevices$delegate, true);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$22$lambda$21() {
                        NetworkHub.INSTANCE.logout();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$24$lambda$23(MutableState $confirmClear$delegate) {
                        NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$24($confirmClear$delegate, true);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$3, reason: invalid class name */
                /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ State<NetworkSettings> $settings$delegate;

                    AnonymousClass3(State<NetworkSettings> state) {
                        this.$settings$delegate = state;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C302@15644L46,304@15782L57,301@15597L261,307@15922L54,309@16075L64,306@15875L324:NetworkSettingsScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1493175140, $changed, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous>.<anonymous> (NetworkSettingsScreen.kt:301)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.network_exit_node_dns, $composer, 0);
                            boolean exitNodeDNS = NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(this.$settings$delegate).getExitNodeDNS();
                            $composer.startReplaceGroup(-1189462739);
                            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$3$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass3.invoke$lambda$2$lambda$1(((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m12362SettingsSwitchRow1YH7lEI(strStringResource, null, exitNodeDNS, (Function1) it$iv, null, 0L, false, false, $composer, 3072, 242);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.network_exit_node_fail_closed, $composer, 0);
                            boolean exitNodeFailClosed = NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(this.$settings$delegate).getExitNodeFailClosed();
                            $composer.startReplaceGroup(-1189453356);
                            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                            Object it$iv2 = $composer.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$3$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass3.invoke$lambda$5$lambda$4(((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m12362SettingsSwitchRow1YH7lEI(strStringResource2, null, exitNodeFailClosed, (Function1) it$iv2, null, 0L, false, false, $composer, 12585984, 114);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1(final boolean on) {
                        NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$3$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass3.invoke$lambda$2$lambda$1$lambda$0(on, (NetworkSettings) obj);
                            }
                        });
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final NetworkSettings invoke$lambda$2$lambda$1$lambda$0(boolean $on, NetworkSettings it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return NetworkSettings.copy$default(it, false, null, false, null, null, null, null, null, false, false, $on, 1023, null);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4(final boolean on) {
                        NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass3.invoke$lambda$5$lambda$4$lambda$3(on, (NetworkSettings) obj);
                            }
                        });
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final NetworkSettings invoke$lambda$5$lambda$4$lambda$3(boolean $on, NetworkSettings it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return NetworkSettings.copy$default(it, false, null, false, null, null, null, null, null, false, $on, false, 1535, null);
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$5, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C03095 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<ProxyServer> $editingProxy$delegate;
                    final /* synthetic */ State<Map<NetworkAlertEvent.Subject, NetworkAlertEvent>> $failing$delegate;
                    final /* synthetic */ State<NetworkSettings> $settings$delegate;

                    /* JADX WARN: Multi-variable type inference failed */
                    C03095(State<NetworkSettings> state, State<? extends Map<NetworkAlertEvent.Subject, NetworkAlertEvent>> state2, MutableState<ProxyServer> mutableState) {
                        this.$settings$delegate = state;
                        this.$failing$delegate = state2;
                        this.$editingProxy$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        C03095 c03095 = this;
                        Composer composer = $composer;
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation(composer, "C345@17780L42,347@17893L32,344@17743L271:NetworkSettingsScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1501174114, $changed, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous>.<anonymous> (NetworkSettingsScreen.kt:329)");
                            }
                            composer.startReplaceGroup(-1189424051);
                            ComposerKt.sourceInformation(composer, "*334@17310L20,331@17135L581");
                            for (final ProxyServer p : NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(c03095.$settings$delegate).getProxies()) {
                                boolean keepsFailing = NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$32(c03095.$failing$delegate).containsKey(new NetworkAlertEvent.Subject.Proxy(p.getId()));
                                String displayName = p.getDisplayName();
                                String str = ProxyServer.INSTANCE.kindLabel(p.getKind()) + ScheduledTaskDetailModel.CARD_SEPARATOR + p.getHost() + ":" + p.getPort();
                                composer.startReplaceGroup(-1189413880);
                                ComposerKt.sourceInformation(composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                                boolean invalid$iv = composer.changedInstance(p);
                                final MutableState<ProxyServer> mutableState = c03095.$editingProxy$delegate;
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$5$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return NetworkSettingsScreenKt.AnonymousClass5.C03095.invoke$lambda$1$lambda$0(p, mutableState);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                Function0 function0 = (Function0) it$iv;
                                $composer.endReplaceGroup();
                                SettingsComponentsKt.m12361SettingsRowGQfvpZY(displayName, str, null, 0L, function0, false, false, 0L, keepsFailing ? ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12049getLambda5$app_githubDebug() : null, 0.0f, null, $composer, 0, 0, 1772);
                                composer = composer;
                                c03095 = this;
                            }
                            Composer composer2 = composer;
                            $composer.endReplaceGroup();
                            String strStringResource = StringResources_androidKt.stringResource(R.string.network_add_proxy, composer2, 0);
                            ImageVector add = AddKt.getAdd(Icons.Outlined.INSTANCE);
                            composer2.startReplaceGroup(-1189395212);
                            ComposerKt.sourceInformation(composer2, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                            final MutableState<ProxyServer> mutableState2 = this.$editingProxy$delegate;
                            Object it$iv2 = $composer.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$5$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return NetworkSettingsScreenKt.AnonymousClass5.C03095.invoke$lambda$3$lambda$2(mutableState2);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, null, add, 0L, (Function0) it$iv2, false, false, 0L, null, 0.0f, null, $composer, 1794048, 0, 1930);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(ProxyServer $p, MutableState $editingProxy$delegate) {
                        NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$9($editingProxy$delegate, $p);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(MutableState $editingProxy$delegate) {
                        NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$9($editingProxy$delegate, new ProxyServer((String) null, (String) null, (String) null, (String) null, 0, (String) null, (List) null, 127, (DefaultConstructorMarker) null));
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$6, reason: invalid class name */
                /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass6 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<RoutePickerTarget> $routePicker$delegate;
                    final /* synthetic */ State<NetworkSettings> $settings$delegate;

                    AnonymousClass6(State<NetworkSettings> state, MutableState<RoutePickerTarget> mutableState) {
                        this.$settings$delegate = state;
                        this.$routePicker$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C*362@18646L17,363@18693L43,364@18768L48,361@18600L304:NetworkSettingsScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(642310047, $changed, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous>.<anonymous> (NetworkSettingsScreen.kt:360)");
                            }
                            Iterable $this$forEachIndexed$iv = NetworkScope.getEntries();
                            State<NetworkSettings> state = this.$settings$delegate;
                            final MutableState<RoutePickerTarget> mutableState = this.$routePicker$delegate;
                            int index$iv = 0;
                            for (Object item$iv : $this$forEachIndexed$iv) {
                                int index$iv2 = index$iv + 1;
                                if (index$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final NetworkScope scope = (NetworkScope) item$iv;
                                int i = index$iv;
                                String strScopeTitle = NetworkSettingsScreenKt.scopeTitle(scope, $composer, 0);
                                String strRouteLabel = NetworkSettingsScreenKt.routeLabel(NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(state).route(scope), NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(state), $composer, 0);
                                $composer.startReplaceGroup(571885155);
                                ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changed(scope);
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$6$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass6.invoke$lambda$2$lambda$1$lambda$0(scope, mutableState);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                Function0 function0 = (Function0) it$iv;
                                $composer.endReplaceGroup();
                                SettingsComponentsKt.m12363SettingsValueRowbogVsAg(strScopeTitle, strRouteLabel, null, null, 0L, 0L, function0, i < NetworkScope.getEntries().size() - 1, $composer, 0, 60);
                                index$iv = index$iv2;
                                mutableState = mutableState;
                                state = state;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(NetworkScope $scope, MutableState $routePicker$delegate) {
                        NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$6($routePicker$delegate, new RoutePickerTarget.Scope($scope));
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$7, reason: invalid class name */
                /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass7 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $addingProviderRoutes$delegate;
                    final /* synthetic */ MutableState<RoutePickerTarget> $routePicker$delegate;
                    final /* synthetic */ List<NetworkProviderRow> $routed;
                    final /* synthetic */ State<NetworkSettings> $settings$delegate;
                    final /* synthetic */ List<NetworkProviderRow> $unrouted;

                    AnonymousClass7(List<NetworkProviderRow> list, List<NetworkProviderRow> list2, State<NetworkSettings> state, MutableState<RoutePickerTarget> mutableState, MutableState<Boolean> mutableState2) {
                        this.$routed = list;
                        this.$unrouted = list2;
                        this.$settings$delegate = state;
                        this.$routePicker$delegate = mutableState;
                        this.$addingProviderRoutes$delegate = mutableState2;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C393@20391L46,395@20508L31,392@20354L274:NetworkSettingsScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1509173088, $changed, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous>.<anonymous> (NetworkSettingsScreen.kt:384)");
                            }
                            $composer.startReplaceGroup(-1189329490);
                            ComposerKt.sourceInformation($composer, "*387@20060L50,388@20142L59,385@19977L323");
                            Iterable $this$forEachIndexed$iv = this.$routed;
                            List<NetworkProviderRow> list = this.$routed;
                            List<NetworkProviderRow> list2 = this.$unrouted;
                            State<NetworkSettings> state = this.$settings$delegate;
                            final MutableState<RoutePickerTarget> mutableState = this.$routePicker$delegate;
                            int index$iv = 0;
                            for (Object item$iv : $this$forEachIndexed$iv) {
                                int index$iv2 = index$iv + 1;
                                if (index$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final NetworkProviderRow p = (NetworkProviderRow) item$iv;
                                int i = index$iv;
                                String label = p.getLabel();
                                String strRouteLabel = NetworkSettingsScreenKt.routeLabel(NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(state).providerRoute(p.getId()), NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(state), $composer, 0);
                                $composer.startReplaceGroup(571929134);
                                ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changed(p);
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$7$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass7.invoke$lambda$2$lambda$1$lambda$0(p, mutableState);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                Function0 function0 = (Function0) it$iv;
                                $composer.endReplaceGroup();
                                SettingsComponentsKt.m12363SettingsValueRowbogVsAg(label, strRouteLabel, null, null, 0L, 0L, function0, i < list.size() - 1 || !list2.isEmpty(), $composer, 0, 60);
                                index$iv = index$iv2;
                                state = state;
                                mutableState = mutableState;
                                list2 = list2;
                                list = list;
                            }
                            $composer.endReplaceGroup();
                            if (!this.$unrouted.isEmpty()) {
                                String strStringResource = StringResources_androidKt.stringResource(R.string.network_add_providers, $composer, 0);
                                ImageVector add = AddKt.getAdd(Icons.Outlined.INSTANCE);
                                $composer.startReplaceGroup(-1189311533);
                                ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                                final MutableState<Boolean> mutableState2 = this.$addingProviderRoutes$delegate;
                                Object it$iv2 = $composer.rememberedValue();
                                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$7$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass7.invoke$lambda$4$lambda$3(mutableState2);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                    it$iv2 = value$iv2;
                                }
                                $composer.endReplaceGroup();
                                SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, null, add, 0L, (Function0) it$iv2, false, false, 0L, null, 0.0f, null, $composer, 1794048, 0, 1930);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(NetworkProviderRow $p, MutableState $routePicker$delegate) {
                        NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$6($routePicker$delegate, new RoutePickerTarget.Provider($p.getId(), $p.getLabel()));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3(MutableState $addingProviderRoutes$delegate) {
                        NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$27($addingProviderRoutes$delegate, true);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$9, reason: invalid class name */
                /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass9 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ State<NetworkSettings> $settings$delegate;

                    AnonymousClass9(State<NetworkSettings> state) {
                        this.$settings$delegate = state;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Function0 function0;
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C416@21265L47,418@21403L11,419@21465L11,415@21228L466:NetworkSettingsScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1517172062, $changed, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous>.<anonymous> (NetworkSettingsScreen.kt:415)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.network_restore_direct, $composer, 0);
                            ImageVector restore = RestoreKt.getRestore(Icons.Outlined.INSTANCE);
                            long error = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError();
                            long error2 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError();
                            $composer.startReplaceGroup(-1189279405);
                            ComposerKt.sourceInformation($composer, "420@21574L30");
                            if (NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(this.$settings$delegate).getForceDirect() || NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(this.$settings$delegate).isUnconfigured()) {
                                function0 = null;
                            } else {
                                $composer.startReplaceGroup(-1189277422);
                                ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                                Object it$iv = $composer.rememberedValue();
                                if (it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$5$9$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return NetworkSettingsScreenKt.AnonymousClass5.AnonymousClass9.invoke$lambda$1$lambda$0();
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                $composer.endReplaceGroup();
                                function0 = (Function0) it$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, null, restore, error, function0, false, false, error2, null, 0.0f, null, $composer, 1769472, 0, 1794);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0() {
                        NetworkHub.INSTANCE.restoreDirect();
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54), $composer3, (($dirty2 << 3) & 112) | 100663296, 252);
            final RoutePickerTarget target = NetworkSettingsScreen$lambda$5(routePicker$delegate2);
            $composer3.startReplaceGroup(-1855066685);
            ComposerKt.sourceInformation($composer3, "*442@22494L431,450@22951L22,433@22034L950");
            if (target != null) {
                if (Intrinsics.areEqual(target, RoutePickerTarget.Default.INSTANCE)) {
                    current = NetworkRoute.INSTANCE.parse(NetworkSettingsScreen$lambda$0(settings$delegate).getDefaultRoute());
                } else if (target instanceof RoutePickerTarget.Scope) {
                    current = NetworkSettingsScreen$lambda$0(settings$delegate).route(((RoutePickerTarget.Scope) target).getScope());
                } else {
                    if (!(target instanceof RoutePickerTarget.Provider)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    current = NetworkSettingsScreen$lambda$0(settings$delegate).providerRoute(((RoutePickerTarget.Provider) target).getId());
                }
                if (Intrinsics.areEqual(target, RoutePickerTarget.Default.INSTANCE)) {
                    $composer3.startReplaceGroup(1911291043);
                    ComposerKt.sourceInformation($composer3, "435@22134L46");
                    label = StringResources_androidKt.stringResource(R.string.network_default_route, $composer3, 0);
                    $composer3.endReplaceGroup();
                } else if (target instanceof RoutePickerTarget.Scope) {
                    $composer3.startReplaceGroup(1911293997);
                    ComposerKt.sourceInformation($composer3, "436@22227L24");
                    label = scopeTitle(((RoutePickerTarget.Scope) target).getScope(), $composer3, 0);
                    $composer3.endReplaceGroup();
                } else {
                    if (!(target instanceof RoutePickerTarget.Provider)) {
                        $composer3.startReplaceGroup(1911289299);
                        $composer3.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    $composer3.startReplaceGroup(1911296570);
                    $composer3.endReplaceGroup();
                    label = ((RoutePickerTarget.Provider) target).getLabel();
                }
                boolean z2 = !(target instanceof RoutePickerTarget.Default);
                List<ProxyServer> proxies = NetworkSettingsScreen$lambda$0(settings$delegate).getProxies();
                $composer3.startReplaceGroup(1911302948);
                ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                boolean invalid$iv5 = $composer3.changed(target);
                Object it$iv7 = $composer3.rememberedValue();
                if (invalid$iv5 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                    routePicker$delegate = routePicker$delegate2;
                    value$iv = new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$47$lambda$44$lambda$43(target, routePicker$delegate, (NetworkRoute) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv7;
                    routePicker$delegate = routePicker$delegate2;
                }
                Function1 function1 = (Function1) value$iv;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1911317163);
                ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                Object it$iv8 = $composer3.rememberedValue();
                if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$47$lambda$46$lambda$45(routePicker$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv13);
                    it$iv8 = value$iv13;
                }
                $composer3.endReplaceGroup();
                RoutePickerDialog(label, z2, current, proxies, function1, (Function0) it$iv8, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
                Unit unit2 = Unit.INSTANCE;
                Unit unit3 = Unit.INSTANCE;
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1855026931);
            ComposerKt.sourceInformation($composer3, "458@23207L185,462@23418L32,455@23032L429");
            if (NetworkSettingsScreen$lambda$26(addingProviderRoutes$delegate2)) {
                Iterable $this$filter$iv = listEmptyList;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    NetworkProviderRow it = (NetworkProviderRow) element$iv$iv;
                    if (!NetworkSettingsScreen$lambda$0(settings$delegate).getProviderRoutes().containsKey(it.getId())) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                ArrayList arrayList = (List) destination$iv$iv;
                List<ProxyServer> proxies2 = NetworkSettingsScreen$lambda$0(settings$delegate).getProxies();
                $composer3.startReplaceGroup(-1855020465);
                ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                Object it$iv9 = $composer3.rememberedValue();
                if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                    addingProviderRoutes$delegate = addingProviderRoutes$delegate2;
                    Object value$iv14 = new Function2() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$52$lambda$51(addingProviderRoutes$delegate, (Set) obj, (NetworkRoute) obj2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv14);
                    it$iv9 = value$iv14;
                } else {
                    addingProviderRoutes$delegate = addingProviderRoutes$delegate2;
                }
                Function2 function2 = (Function2) it$iv9;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1855013866);
                ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                Object it$iv10 = $composer3.rememberedValue();
                if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$54$lambda$53(addingProviderRoutes$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv15);
                    it$iv10 = value$iv15;
                }
                $composer3.endReplaceGroup();
                AddProviderRoutesSheet(arrayList, proxies2, function2, (Function0) it$iv10, $composer3, 3456);
            }
            $composer3.endReplaceGroup();
            ProxyServer p = NetworkSettingsScreen$lambda$8(editingProxy$delegate2);
            $composer3.startReplaceGroup(-1855011504);
            ComposerKt.sourceInformation($composer3, "*470@23633L23,467@23506L161");
            if (p != null) {
                Iterable $this$none$iv = NetworkSettingsScreen$lambda$0(settings$delegate).getProxies();
                if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
                    z = true;
                } else {
                    Iterator it2 = $this$none$iv.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object element$iv = it2.next();
                            ProxyServer it3 = (ProxyServer) element$iv;
                            if (Intrinsics.areEqual(it3.getId(), p.getId())) {
                                z = false;
                            }
                        } else {
                            z = true;
                        }
                    }
                }
                $composer3.startReplaceGroup(1911338988);
                ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                Object it$iv11 = $composer3.rememberedValue();
                if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv16 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$58$lambda$57$lambda$56(editingProxy$delegate2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv16);
                    it$iv11 = value$iv16;
                }
                $composer3.endReplaceGroup();
                ProxyEditorDialog(p, z, (Function0) it$iv11, $composer3, 384);
                Unit unit4 = Unit.INSTANCE;
                Unit unit5 = Unit.INSTANCE;
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1855005479);
            ComposerKt.sourceInformation($composer3, "474@23722L23,474@23696L50");
            if (NetworkSettingsScreen$lambda$11(showAuthKey$delegate)) {
                $composer3.startReplaceGroup(-1855004147);
                ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                Object it$iv12 = $composer3.rememberedValue();
                if (it$iv12 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv17 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$60$lambda$59(showAuthKey$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv17);
                    it$iv12 = value$iv17;
                }
                $composer3.endReplaceGroup();
                AuthKeyDialog((Function0) it$iv12, $composer3, 6);
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1855002372);
            ComposerKt.sourceInformation($composer3, "477@23793L46,479@23892L24,484@24168L242,490@24440L133,481@24013L125,478@23848L736");
            if (NetworkSettingsScreen$lambda$14(showHostname$delegate2)) {
                $composer3.startReplaceGroup(-1855001852);
                ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                Object it$iv13 = $composer3.rememberedValue();
                if (it$iv13 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv18 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(NetworkSettingsScreen$lambda$0(settings$delegate).getHostname(), null, 2, null);
                    $composer3.updateRememberedValue(value$iv18);
                    it$iv13 = value$iv18;
                }
                MutableState draft$delegate = (MutableState) it$iv13;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1854998706);
                ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                Object it$iv14 = $composer3.rememberedValue();
                if (it$iv14 == Composer.INSTANCE.getEmpty()) {
                    showHostname$delegate = showHostname$delegate2;
                    Object value$iv19 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$65$lambda$64(showHostname$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv19);
                    it$iv14 = value$iv19;
                } else {
                    showHostname$delegate = showHostname$delegate2;
                }
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv14, ComposableLambdaKt.rememberComposableLambda(1342833745, true, new AnonymousClass13(draft$delegate, showHostname$delegate), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(-1057799665, true, new AnonymousClass14(showHostname$delegate), $composer2, 54), null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12052getLambda8$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(1783701164, true, new AnonymousClass15(draft$delegate), $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            } else {
                $composer2 = $composer3;
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1854974821);
            ComposerKt.sourceInformation($composer2, "499@24728L24,518@25827L133,501@24847L950,498@24684L1287");
            if (NetworkSettingsScreen$lambda$17(mutableState)) {
                Iterable $this$filter$iv2 = NetworkSettingsScreen$lambda$1(ts$delegate).getPeers();
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv2 : $this$filter$iv2) {
                    TailscalePeer it4 = (TailscalePeer) element$iv$iv2;
                    if (it4.getExitNodeOption()) {
                        destination$iv$iv2.add(element$iv$iv2);
                    }
                }
                List options = (List) destination$iv$iv2;
                $composer2.startReplaceGroup(-1854971954);
                ComposerKt.sourceInformation($composer2, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                Composer $this$cache$iv = $composer2;
                Object it$iv15 = $this$cache$iv.rememberedValue();
                if (it$iv15 == Composer.INSTANCE.getEmpty()) {
                    editingProxy$delegate = mutableState;
                    Object value$iv20 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$68$lambda$67(editingProxy$delegate);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv20);
                    it$iv15 = value$iv20;
                } else {
                    editingProxy$delegate = mutableState;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv15, ComposableLambdaKt.rememberComposableLambda(1773750546, true, new AnonymousClass17(editingProxy$delegate), $composer2, 54), null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12027getLambda10$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-2080349331, true, new AnonymousClass18(options, settings$delegate, editingProxy$delegate), $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1769526, 0, 16284);
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1854929823);
            ComposerKt.sourceInformation($composer2, "526@26054L23,558@27864L97,528@26170L1664,525@26010L1962");
            if (NetworkSettingsScreen$lambda$20(mutableState2)) {
                $composer2.startReplaceGroup(-1854929523);
                ComposerKt.sourceInformation($composer2, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                Composer $this$cache$iv2 = $composer2;
                Object it$iv16 = $this$cache$iv2.rememberedValue();
                if (it$iv16 == Composer.INSTANCE.getEmpty()) {
                    showDevices$delegate = mutableState2;
                    Object value$iv21 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$70$lambda$69(showDevices$delegate);
                        }
                    };
                    $this$cache$iv2.updateRememberedValue(value$iv21);
                    it$iv16 = value$iv21;
                } else {
                    showDevices$delegate = mutableState2;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv16, ComposableLambdaKt.rememberComposableLambda(-2090299949, true, new AnonymousClass20(showDevices$delegate), $composer2, 54), null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12029getLambda12$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-1649432530, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt.NetworkSettingsScreen.21
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        Function0<ComposeUiNode> function0;
                        Function0<ComposeUiNode> function3;
                        Function0<ComposeUiNode> function4;
                        ComposerKt.sourceInformation($composer4, "C529@26219L21,529@26188L1632:NetworkSettingsScreen.kt#jsbuih");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1649432530, $changed2, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous> (NetworkSettingsScreen.kt:529)");
                            }
                            Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, $composer4, 0, 1), false, null, false, 14, null);
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
                            State<TailscaleStatus> state = ts$delegate;
                            int $changed$iv = 48;
                            int $i$f$Column = 0;
                            String str = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                            ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                            int $changed$iv$iv = (48 << 3) & 112;
                            String str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                            CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            String str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
                            int i5 = ($changed$iv$iv$iv >> 6) & 14;
                            String str4 = "C89@4557L9:Column.kt#2w3rfo";
                            ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i6 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, 1791854785, "C:NetworkSettingsScreen.kt#jsbuih");
                            $composer4.startReplaceGroup(-1189124222);
                            ComposerKt.sourceInformation($composer4, "*531@26362L1418");
                            Iterator<TailscalePeer> it5 = NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$1(state).getPeers().iterator();
                            while (it5.hasNext()) {
                                final TailscalePeer p2 = it5.next();
                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                Iterator<TailscalePeer> it6 = it5;
                                int $changed$iv2 = $changed$iv;
                                ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Modifier modifier$iv2 = Modifier.INSTANCE;
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                int $i$f$Column2 = $i$f$Column;
                                int $i$f$Column3 = ((384 >> 3) & 14) | ((384 >> 3) & 112);
                                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, $i$f$Column3);
                                int $changed$iv$iv2 = (384 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, str2);
                                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                                CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                                Modifier modifier$iv$iv = materialized$iv$iv;
                                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                Alignment.Horizontal horizontalAlignment$iv2 = horizontalAlignment$iv;
                                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, str3);
                                if (!($composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer4.startReusableNode();
                                if ($composer4.getInserting()) {
                                    function3 = constructor2;
                                    $composer4.createNode(function3);
                                } else {
                                    function3 = constructor2;
                                    $composer4.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer4);
                                MeasurePolicy measurePolicy$iv3 = measurePolicy$iv;
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                int i8 = ((384 >> 6) & 112) | 6;
                                RowScope $this$invoke_u24lambda_u242_u24lambda_u241 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer4, 556224338, "C532@26444L303,538@26776L28,539@26833L659:NetworkSettingsScreen.kt#jsbuih");
                                Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8));
                                $composer4.startReplaceGroup(572134182);
                                ComposerKt.sourceInformation($composer4, "534@26613L11");
                                long jM9415getOk0d7_KjU = p2.getOnline() ? OmegaTokens.INSTANCE.m9415getOk0d7_KjU() : MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOutline();
                                $composer4.endReplaceGroup();
                                BoxKt.Box(BackgroundKt.m259backgroundbw27NRU(modifierM887size3ABfNKs, jM9415getOk0d7_KjU, RoundedCornerShapeKt.getCircleShape()), $composer4, 0);
                                SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer4, 6);
                                ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, str);
                                Modifier modifier$iv3 = Modifier.INSTANCE;
                                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, Alignment.INSTANCE.getStart(), $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                int $changed$iv$iv3 = (0 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, str2);
                                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                                String str5 = str2;
                                CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
                                String str6 = str;
                                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
                                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, str3);
                                if (!($composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer4.startReusableNode();
                                if ($composer4.getInserting()) {
                                    function4 = constructor3;
                                    $composer4.createNode(function4);
                                } else {
                                    function4 = constructor3;
                                    $composer4.useNode();
                                }
                                String str7 = str3;
                                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, str4);
                                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                int i10 = ((0 >> 6) & 112) | 6;
                                String str8 = str4;
                                ComposerKt.sourceInformationMarkerStart($composer4, -182084475, "C540@26916L10,540@26874L64,541@26990L472,541@26971L491:NetworkSettingsScreen.kt#jsbuih");
                                TextKt.m3225Text4IGK_g(p2.getDisplayName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyMedium(), $composer4, 0, 0, 65534);
                                SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(266521849, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$21$1$1$1$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                        invoke(composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer5, int $changed3) {
                                        ComposerKt.sourceInformation($composer5, "C544@27202L10,546@27361L11,542@27028L400:NetworkSettingsScreen.kt#jsbuih");
                                        if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(266521849, $changed3, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NetworkSettingsScreen.kt:542)");
                                            }
                                            String[] strArr = new String[2];
                                            strArr[0] = p2.getIpv4();
                                            String os = p2.getOs();
                                            if (os.length() == 0) {
                                                os = null;
                                            }
                                            strArr[1] = os;
                                            TextKt.m3225Text4IGK_g(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getBodySmall(), $composer5, 0, 0, 65466);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer5.skipToGroupEnd();
                                    }
                                }, $composer4, 54), $composer4, 48, 1);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                $composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                $composer4.startReplaceGroup(572165436);
                                ComposerKt.sourceInformation($composer4, "551@27571L27,552@27636L42,552@27702L10,552@27631L93");
                                if (p2.getExitNode()) {
                                    SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u242_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null), $composer4, 0);
                                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.network_exit_node, $composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, 0, 0, 65534);
                                }
                                $composer4.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                $composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                it5 = it6;
                                $changed$iv = $changed$iv2;
                                materialized$iv$iv = modifier$iv$iv;
                                $i$f$Column = $i$f$Column2;
                                horizontalAlignment$iv = horizontalAlignment$iv2;
                                measurePolicy$iv = measurePolicy$iv3;
                                str2 = str5;
                                str = str6;
                                str3 = str7;
                                str4 = str8;
                            }
                            $composer4.endReplaceGroup();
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
                }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1769526, 0, 16284);
            }
            $composer2.endReplaceGroup();
            if (NetworkSettingsScreen$lambda$23(mutableState3)) {
                $composer2.startReplaceGroup(-1854865458);
                ComposerKt.sourceInformation($composer2, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                Composer $this$cache$iv3 = $composer2;
                Object it$iv17 = $this$cache$iv3.rememberedValue();
                if (it$iv17 == Composer.INSTANCE.getEmpty()) {
                    confirmClear$delegate = mutableState3;
                    Object value$iv22 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$72$lambda$71(confirmClear$delegate);
                        }
                    };
                    $this$cache$iv3.updateRememberedValue(value$iv22);
                    it$iv17 = value$iv22;
                } else {
                    confirmClear$delegate = mutableState3;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv17, ComposableLambdaKt.rememberComposableLambda(-1659383148, true, new AnonymousClass23(confirmClear$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(234950738, true, new AnonymousClass24(confirmClear$delegate), $composer2, 54), null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12032getLambda15$app_githubDebug(), ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12033getLambda16$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final NetworkPage networkPage3 = page2;
            final List<NetworkProviderRow> list4 = listEmptyList;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$73(onBack, networkPage3, list4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings NetworkSettingsScreen$lambda$0(State<NetworkSettings> state) {
        Object thisObj$iv = state.getValue();
        return (NetworkSettings) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TailscaleStatus NetworkSettingsScreen$lambda$1(State<TailscaleStatus> state) {
        Object thisObj$iv = state.getValue();
        return (TailscaleStatus) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean NetworkSettingsScreen$lambda$2(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String NetworkSettingsScreen$lambda$3(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    private static final RoutePickerTarget NetworkSettingsScreen$lambda$5(MutableState<RoutePickerTarget> mutableState) {
        MutableState<RoutePickerTarget> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NetworkSettingsScreen$lambda$6(MutableState<RoutePickerTarget> mutableState, RoutePickerTarget routePickerTarget) {
        mutableState.setValue(routePickerTarget);
    }

    private static final ProxyServer NetworkSettingsScreen$lambda$8(MutableState<ProxyServer> mutableState) {
        MutableState<ProxyServer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NetworkSettingsScreen$lambda$9(MutableState<ProxyServer> mutableState, ProxyServer proxyServer) {
        mutableState.setValue(proxyServer);
    }

    private static final boolean NetworkSettingsScreen$lambda$11(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NetworkSettingsScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean NetworkSettingsScreen$lambda$14(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NetworkSettingsScreen$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean NetworkSettingsScreen$lambda$17(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NetworkSettingsScreen$lambda$18(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean NetworkSettingsScreen$lambda$20(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NetworkSettingsScreen$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean NetworkSettingsScreen$lambda$23(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NetworkSettingsScreen$lambda$24(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean NetworkSettingsScreen$lambda$26(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NetworkSettingsScreen$lambda$27(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult NetworkSettingsScreen$lambda$31$lambda$30(final LifecycleOwner $pollLifecycle, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Ref.BooleanRef polling = new Ref.BooleanRef();
        final LifecycleEventObserver observer = new LifecycleEventObserver() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$31$lambda$30$lambda$28(polling, lifecycleOwner, event);
            }
        };
        $pollLifecycle.getLifecycle().addObserver(observer);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$lambda$31$lambda$30$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $pollLifecycle.getLifecycle().removeObserver(observer);
                if (polling.element) {
                    NetworkHub.INSTANCE.stopPolling();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NetworkSettingsScreen$lambda$31$lambda$30$lambda$28(Ref.BooleanRef $polling, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (WhenMappings.$EnumSwitchMapping$0[event.ordinal()]) {
            case 1:
                if (!$polling.element) {
                    $polling.element = true;
                    NetworkHub.INSTANCE.startPolling();
                }
                break;
            case 2:
                if ($polling.element) {
                    $polling.element = false;
                    NetworkHub.INSTANCE.stopPolling();
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<NetworkAlertEvent.Subject, NetworkAlertEvent> NetworkSettingsScreen$lambda$32(State<? extends Map<NetworkAlertEvent.Subject, NetworkAlertEvent>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String NetworkSettingsScreen$lambda$33(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TailscaleLoginFlow.State NetworkSettingsScreen$lambda$35(State<? extends TailscaleLoginFlow.State> state) {
        Object thisObj$iv = state.getValue();
        return (TailscaleLoginFlow.State) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult NetworkSettingsScreen$lambda$40$lambda$39(final LifecycleOwner $lifecycleOwner, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver observer = new LifecycleEventObserver() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$40$lambda$39$lambda$37(lifecycleOwner, event);
            }
        };
        $lifecycleOwner.getLifecycle().addObserver(observer);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$lambda$40$lambda$39$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $lifecycleOwner.getLifecycle().removeObserver(observer);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NetworkSettingsScreen$lambda$40$lambda$39$lambda$37(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (WhenMappings.$EnumSwitchMapping$0[event.ordinal()]) {
            case 1:
                NetworkHub.INSTANCE.getBrowserLogin().appShown();
                break;
            case 2:
                NetworkHub.INSTANCE.getBrowserLogin().appHidden();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkSettingsScreen$lambda$47$lambda$44$lambda$43(final RoutePickerTarget $target, MutableState $routePicker$delegate, final NetworkRoute r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (Intrinsics.areEqual($target, RoutePickerTarget.Default.INSTANCE)) {
            NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$47$lambda$44$lambda$43$lambda$41(r, (NetworkSettings) obj);
                }
            });
        } else if ($target instanceof RoutePickerTarget.Scope) {
            NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$47$lambda$44$lambda$43$lambda$42($target, r, (NetworkSettings) obj);
                }
            });
        } else {
            if (!($target instanceof RoutePickerTarget.Provider)) {
                throw new NoWhenBranchMatchedException();
            }
            NetworkHub.INSTANCE.setProviderRoute(r, ((RoutePickerTarget.Provider) $target).getId());
        }
        $routePicker$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings NetworkSettingsScreen$lambda$47$lambda$44$lambda$43$lambda$41(NetworkRoute $r, NetworkSettings it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return NetworkSettings.copy$default(it, false, null, false, null, $r.getRaw(), null, null, null, false, false, false, 2031, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings NetworkSettingsScreen$lambda$47$lambda$44$lambda$43$lambda$42(RoutePickerTarget $target, NetworkRoute $r, NetworkSettings it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return NetworkSettings.copy$default(it, false, null, false, null, null, MapsKt.plus(it.getScopes(), TuplesKt.to(((RoutePickerTarget.Scope) $target).getScope().getTag(), $r.getRaw())), null, null, false, false, false, 2015, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkSettingsScreen$lambda$47$lambda$46$lambda$45(MutableState $routePicker$delegate) {
        $routePicker$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkSettingsScreen$lambda$52$lambda$51(MutableState $addingProviderRoutes$delegate, final Set ids, final NetworkRoute r) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(r, "r");
        NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$52$lambda$51$lambda$50(ids, r, (NetworkSettings) obj);
            }
        });
        NetworkSettingsScreen$lambda$27($addingProviderRoutes$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings NetworkSettingsScreen$lambda$52$lambda$51$lambda$50(Set $ids, NetworkRoute $r, NetworkSettings s) {
        Intrinsics.checkNotNullParameter(s, "s");
        Map<String, String> providerRoutes = s.getProviderRoutes();
        Set $this$associateWith$iv = $ids;
        LinkedHashMap result$iv = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16));
        for (Object element$iv$iv : $this$associateWith$iv) {
            String it = $r.getRaw();
            result$iv.put(element$iv$iv, it);
        }
        return NetworkSettings.copy$default(s, false, null, false, null, null, null, null, MapsKt.plus(providerRoutes, result$iv), false, false, false, 1919, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkSettingsScreen$lambda$54$lambda$53(MutableState $addingProviderRoutes$delegate) {
        NetworkSettingsScreen$lambda$27($addingProviderRoutes$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkSettingsScreen$lambda$58$lambda$57$lambda$56(MutableState $editingProxy$delegate) {
        $editingProxy$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkSettingsScreen$lambda$60$lambda$59(MutableState $showAuthKey$delegate) {
        NetworkSettingsScreen$lambda$12($showAuthKey$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String NetworkSettingsScreen$lambda$62(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NetworkSettingsScreen$lambda$63(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkSettingsScreen$lambda$65$lambda$64(MutableState $showHostname$delegate) {
        NetworkSettingsScreen$lambda$15($showHostname$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$15, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass15 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $draft$delegate;

        AnonymousClass15(MutableState<String> mutableState) {
            this.$draft$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $draft$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$63($draft$delegate, it);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C482@24078L14,482@24031L93:NetworkSettingsScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1783701164, $changed, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous> (NetworkSettingsScreen.kt:482)");
                }
                String strNetworkSettingsScreen$lambda$62 = NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$62(this.$draft$delegate);
                $composer.startReplaceGroup(1911353219);
                ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                final MutableState<String> mutableState = this.$draft$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$15$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NetworkSettingsScreenKt.AnonymousClass15.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                DialogTextFieldKt.DialogTextField(strNetworkSettingsScreen$lambda$62, (Function1) it$iv, null, "minis-android", false, false, false, false, 0, null, null, null, null, null, null, $composer, 3120, 0, 32756);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$13, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass13 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $draft$delegate;
        final /* synthetic */ MutableState<Boolean> $showHostname$delegate;

        AnonymousClass13(MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
            this.$draft$delegate = mutableState;
            this.$showHostname$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C485@24212L135,485@24186L210:NetworkSettingsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1342833745, $changed, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous> (NetworkSettingsScreen.kt:485)");
            }
            $composer.startReplaceGroup(1911357628);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            final MutableState<String> mutableState = this.$draft$delegate;
            final MutableState<Boolean> mutableState2 = this.$showHostname$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$13$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NetworkSettingsScreenKt.AnonymousClass13.invoke$lambda$2$lambda$1(mutableState, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12050getLambda6$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(final MutableState $draft$delegate, MutableState $showHostname$delegate) {
            NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$13$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NetworkSettingsScreenKt.AnonymousClass13.invoke$lambda$2$lambda$1$lambda$0($draft$delegate, (NetworkSettings) obj);
                }
            });
            NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$15($showHostname$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final NetworkSettings invoke$lambda$2$lambda$1$lambda$0(MutableState $draft$delegate, NetworkSettings it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return NetworkSettings.copy$default(it, false, StringsKt.trim((CharSequence) NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$62($draft$delegate)).toString(), false, null, null, null, null, null, false, false, false, 2045, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$14, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass14 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showHostname$delegate;

        AnonymousClass14(MutableState<Boolean> mutableState) {
            this.$showHostname$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showHostname$delegate) {
            NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$15($showHostname$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C491@24484L24,491@24458L101:NetworkSettingsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1057799665, $changed, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous> (NetworkSettingsScreen.kt:491)");
            }
            $composer.startReplaceGroup(1911366221);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showHostname$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$14$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NetworkSettingsScreenKt.AnonymousClass14.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12051getLambda7$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkSettingsScreen$lambda$68$lambda$67(MutableState $showExitNode$delegate) {
        NetworkSettingsScreen$lambda$18($showExitNode$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$18, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass18 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ List<TailscalePeer> $options;
        final /* synthetic */ State<NetworkSettings> $settings$delegate;
        final /* synthetic */ MutableState<Boolean> $showExitNode$delegate;

        AnonymousClass18(List<TailscalePeer> list, State<NetworkSettings> state, MutableState<Boolean> mutableState) {
            this.$options = list;
            this.$settings$delegate = state;
            this.$showExitNode$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Object obj;
            ComposerKt.sourceInformation($composer, "C502@24896L21,502@24865L918:NetworkSettingsScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2080349331, $changed, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous> (NetworkSettingsScreen.kt:502)");
                }
                Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
                List<TailscalePeer> list = this.$options;
                State<NetworkSettings> state = this.$settings$delegate;
                final MutableState<Boolean> mutableState = this.$showExitNode$delegate;
                int $changed$iv = 0;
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
                int $changed2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1790471224, "C504@24993L47,506@25141L74,503@24942L296:NetworkSettingsScreen.kt#jsbuih");
                String strStringResource = StringResources_androidKt.stringResource(R.string.network_exit_node_none, $composer, 0);
                boolean z = NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(state).getExitNodeIP() == null;
                $composer.startReplaceGroup(-1189163234);
                String str = "CC(remember):NetworkSettingsScreen.kt#9igjgp";
                ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                Object value$iv = $composer.rememberedValue();
                if (value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$18$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkSettingsScreenKt.AnonymousClass18.invoke$lambda$7$lambda$2$lambda$1(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                $composer.endReplaceGroup();
                SettingsComponentsKt.SettingsChoiceRow(strStringResource, z, (Function0) value$iv, null, false, $composer, 384, 24);
                $composer.startReplaceGroup(-1189159026);
                ComposerKt.sourceInformation($composer, "");
                Iterator<TailscalePeer> it = list.iterator();
                while (it.hasNext()) {
                    TailscalePeer p = it.next();
                    $composer.startReplaceGroup(1790794119);
                    ComposerKt.sourceInformation($composer, "513@25644L72,510@25389L354");
                    Iterable $this$firstOrNull$iv = p.getIps();
                    int $i$f$firstOrNull = 0;
                    Iterator it2 = $this$firstOrNull$iv.iterator();
                    while (true) {
                        it = it;
                        obj = null;
                        if (!it2.hasNext()) {
                            $changed$iv = $changed$iv;
                            $changed2 = $changed2;
                            break;
                        }
                        Object element$iv = it2.next();
                        String it3 = (String) element$iv;
                        Iterable $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                        int $i$f$firstOrNull2 = $i$f$firstOrNull;
                        $changed$iv = $changed$iv;
                        $changed2 = $changed2;
                        if (!StringsKt.contains$default((CharSequence) it3, AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
                            obj = element$iv;
                            break;
                        }
                        $changed2 = $changed2;
                        $this$firstOrNull$iv = $this$firstOrNull$iv2;
                        $i$f$firstOrNull = $i$f$firstOrNull2;
                        it = it;
                        $changed$iv = $changed$iv;
                    }
                    final String ip = (String) obj;
                    if (ip == null) {
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(-1189153519);
                        ComposerKt.sourceInformation($composer, "511@25477L60");
                        String displayName = p.getOnline() ? p.getDisplayName() : StringResources_androidKt.stringResource(R.string.network_peer_offline, new Object[]{p.getDisplayName()}, $composer, 0);
                        $composer.endReplaceGroup();
                        boolean zAreEqual = Intrinsics.areEqual(NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$0(state).getExitNodeIP(), ip);
                        $composer.startReplaceGroup(-1189147140);
                        ComposerKt.sourceInformation($composer, str);
                        boolean invalid$iv = $composer.changed(ip);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$18$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NetworkSettingsScreenKt.AnonymousClass18.invoke$lambda$7$lambda$6$lambda$5(ip, mutableState);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv = value$iv2;
                        }
                        $composer.endReplaceGroup();
                        SettingsComponentsKt.SettingsChoiceRow(displayName, zAreEqual, (Function0) it$iv, null, false, $composer, 0, 24);
                        $composer.endReplaceGroup();
                        str = str;
                    }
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
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$2$lambda$1(MutableState $showExitNode$delegate) {
            NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$18$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NetworkSettingsScreenKt.AnonymousClass18.invoke$lambda$7$lambda$2$lambda$1$lambda$0((NetworkSettings) obj);
                }
            });
            NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$18($showExitNode$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final NetworkSettings invoke$lambda$7$lambda$2$lambda$1$lambda$0(NetworkSettings it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return NetworkSettings.copy$default(it, false, null, false, null, null, null, null, null, false, false, false, 2039, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$5(final String $ip, MutableState $showExitNode$delegate) {
            NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$18$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NetworkSettingsScreenKt.AnonymousClass18.invoke$lambda$7$lambda$6$lambda$5$lambda$4($ip, (NetworkSettings) obj);
                }
            });
            NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$18($showExitNode$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final NetworkSettings invoke$lambda$7$lambda$6$lambda$5$lambda$4(String $ip, NetworkSettings it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return NetworkSettings.copy$default(it, false, null, false, $ip, null, null, null, null, false, false, false, 2039, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$17, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass17 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showExitNode$delegate;

        AnonymousClass17(MutableState<Boolean> mutableState) {
            this.$showExitNode$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showExitNode$delegate) {
            NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$18($showExitNode$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C519@25871L24,519@25845L101:NetworkSettingsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1773750546, $changed, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous> (NetworkSettingsScreen.kt:519)");
            }
            $composer.startReplaceGroup(1911410605);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showExitNode$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$17$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NetworkSettingsScreenKt.AnonymousClass17.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12053getLambda9$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkSettingsScreen$lambda$70$lambda$69(MutableState $showDevices$delegate) {
        NetworkSettingsScreen$lambda$21($showDevices$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$20, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass20 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showDevices$delegate;

        AnonymousClass20(MutableState<Boolean> mutableState) {
            this.$showDevices$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showDevices$delegate) {
            NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$21($showDevices$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C559@27908L23,559@27882L65:NetworkSettingsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2090299949, $changed, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous> (NetworkSettingsScreen.kt:559)");
            }
            $composer.startReplaceGroup(1911475788);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showDevices$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$20$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NetworkSettingsScreenKt.AnonymousClass20.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12028getLambda11$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkSettingsScreen$lambda$72$lambda$71(MutableState $confirmClear$delegate) {
        NetworkSettingsScreen$lambda$24($confirmClear$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$23, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass23 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmClear$delegate;

        AnonymousClass23(MutableState<Boolean> mutableState) {
            this.$confirmClear$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmClear$delegate) {
            NetworkHub.INSTANCE.clearTailscale();
            NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$24($confirmClear$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C570@28325L53,570@28299L215:NetworkSettingsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1659383148, $changed, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous> (NetworkSettingsScreen.kt:570)");
            }
            $composer.startReplaceGroup(1911489162);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$confirmClear$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$23$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NetworkSettingsScreenKt.AnonymousClass23.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12030getLambda13$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$24, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass24 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmClear$delegate;

        AnonymousClass24(MutableState<Boolean> mutableState) {
            this.$confirmClear$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmClear$delegate) {
            NetworkSettingsScreenKt.NetworkSettingsScreen$lambda$24($confirmClear$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C575@28602L24,575@28576L101:NetworkSettingsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(234950738, $changed, -1, "com.openminis.app.ui.settings.NetworkSettingsScreen.<anonymous> (NetworkSettingsScreen.kt:575)");
            }
            $composer.startReplaceGroup(1911497997);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$confirmClear$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$NetworkSettingsScreen$24$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NetworkSettingsScreenKt.AnonymousClass24.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12031getLambda14$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final void ProviderNetworkRouteSection(final String instanceId, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Composer $composer2 = $composer.startRestartGroup(-399979310);
        ComposerKt.sourceInformation($composer2, "C(ProviderNetworkRouteSection)588@29052L16,589@29088L34,590@29139L47,591@29216L54,591@29272L223,591@29191L304,605@29729L111,609@29866L19,600@29523L373:NetworkSettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(instanceId) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-399979310, $dirty2, -1, "com.openminis.app.ui.settings.ProviderNetworkRouteSection (NetworkSettingsScreen.kt:587)");
            }
            State settings$delegate = SnapshotStateKt.collectAsState(NetworkHub.INSTANCE.getSettings(), null, $composer2, 0, 1);
            $composer2.startReplaceGroup(-1103032620);
            ComposerKt.sourceInformation($composer2, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState picking$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            String title = StringResources_androidKt.stringResource(R.string.network_provider_route, $composer2, 0);
            boolean z = true;
            SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.network_provider_route_footer, $composer2, 0), null, ComposableLambdaKt.rememberComposableLambda(-1132460234, true, new C19551(title, instanceId, settings$delegate, picking$delegate), $composer2, 54), $composer2, 3072, 5);
            if (ProviderNetworkRouteSection$lambda$76(picking$delegate)) {
                NetworkRoute networkRouteProviderRoute = ProviderNetworkRouteSection$lambda$74(settings$delegate).providerRoute(instanceId);
                List<ProxyServer> proxies = ProviderNetworkRouteSection$lambda$74(settings$delegate).getProxies();
                $composer2.startReplaceGroup(-1103012031);
                ComposerKt.sourceInformation($composer2, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                if (($dirty2 & 14) != 4) {
                    z = false;
                }
                boolean invalid$iv = z;
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NetworkSettingsScreenKt.ProviderNetworkRouteSection$lambda$79$lambda$78(instanceId, picking$delegate, (NetworkRoute) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                Function1 function1 = (Function1) it$iv2;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1103007739);
                ComposerKt.sourceInformation($composer2, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                Object it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkSettingsScreenKt.ProviderNetworkRouteSection$lambda$81$lambda$80(picking$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                $composer2.endReplaceGroup();
                RoutePickerDialog(title, true, networkRouteProviderRoute, proxies, function1, (Function0) it$iv3, $composer2, 196656);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NetworkSettingsScreenKt.ProviderNetworkRouteSection$lambda$82(instanceId, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings ProviderNetworkRouteSection$lambda$74(State<NetworkSettings> state) {
        Object thisObj$iv = state.getValue();
        return (NetworkSettings) thisObj$iv;
    }

    private static final boolean ProviderNetworkRouteSection$lambda$76(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderNetworkRouteSection$lambda$77(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$ProviderNetworkRouteSection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C19551 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ String $instanceId;
        final /* synthetic */ MutableState<Boolean> $picking$delegate;
        final /* synthetic */ State<NetworkSettings> $settings$delegate;
        final /* synthetic */ String $title;

        C19551(String str, String str2, State<NetworkSettings> state, MutableState<Boolean> mutableState) {
            this.$title = str;
            this.$instanceId = str2;
            this.$settings$delegate = state;
            this.$picking$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C594@29347L56,595@29427L18,592@29282L207:NetworkSettingsScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1132460234, $changed, -1, "com.openminis.app.ui.settings.ProviderNetworkRouteSection.<anonymous> (NetworkSettingsScreen.kt:592)");
                }
                String str = this.$title;
                String strRouteLabel = NetworkSettingsScreenKt.routeLabel(NetworkSettingsScreenKt.ProviderNetworkRouteSection$lambda$74(this.$settings$delegate).providerRoute(this.$instanceId), NetworkSettingsScreenKt.ProviderNetworkRouteSection$lambda$74(this.$settings$delegate), $composer, 0);
                $composer.startReplaceGroup(-741474269);
                ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                final MutableState<Boolean> mutableState = this.$picking$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$ProviderNetworkRouteSection$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkSettingsScreenKt.C19551.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                SettingsComponentsKt.m12363SettingsValueRowbogVsAg(str, strRouteLabel, null, null, 0L, 0L, (Function0) it$iv, false, $composer, 14155776, 60);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $picking$delegate) {
            NetworkSettingsScreenKt.ProviderNetworkRouteSection$lambda$77($picking$delegate, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderNetworkRouteSection$lambda$79$lambda$78(String $instanceId, MutableState $picking$delegate, NetworkRoute r) {
        Intrinsics.checkNotNullParameter(r, "r");
        NetworkHub.INSTANCE.setProviderRoute(r, $instanceId);
        ProviderNetworkRouteSection$lambda$77($picking$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderNetworkRouteSection$lambda$81$lambda$80(MutableState $picking$delegate) {
        ProviderNetworkRouteSection$lambda$77($picking$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String scopeTitle(NetworkScope scope, Composer $composer, int $changed) {
        int i;
        $composer.startReplaceGroup(201157489);
        ComposerKt.sourceInformation($composer, "C(scopeTitle)621@30206L281:NetworkSettingsScreen.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(201157489, $changed, -1, "com.openminis.app.ui.settings.scopeTitle (NetworkSettingsScreen.kt:621)");
        }
        switch (WhenMappings.$EnumSwitchMapping$2[scope.ordinal()]) {
            case 1:
                i = R.string.network_scope_shell;
                break;
            case 2:
                i = R.string.network_scope_browser;
                break;
            case 3:
                i = R.string.network_scope_mcp;
                break;
            case 4:
                i = R.string.network_scope_backup;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String strStringResource = StringResources_androidKt.stringResource(i, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }

    public static final String routeLabel(NetworkRoute route, NetworkSettings settings, Composer $composer, int $changed) {
        Object element$iv;
        String strStringResource;
        ProxyServer it;
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(settings, "settings");
        $composer.startReplaceGroup(-1273852962);
        ComposerKt.sourceInformation($composer, "C(routeLabel):NetworkSettingsScreen.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1273852962, $changed, -1, "com.openminis.app.ui.settings.routeLabel (NetworkSettingsScreen.kt:631)");
        }
        if (Intrinsics.areEqual(route, NetworkRoute.FollowDefault.INSTANCE)) {
            $composer.startReplaceGroup(-61204889);
            ComposerKt.sourceInformation($composer, "632@30632L53");
            strStringResource = StringResources_androidKt.stringResource(R.string.network_route_follow_default, $composer, 0);
            $composer.endReplaceGroup();
        } else if (Intrinsics.areEqual(route, NetworkRoute.Direct.INSTANCE)) {
            $composer.startReplaceGroup(-61202305);
            ComposerKt.sourceInformation($composer, "633@30713L45");
            strStringResource = StringResources_androidKt.stringResource(R.string.network_route_direct, $composer, 0);
            $composer.endReplaceGroup();
        } else if (Intrinsics.areEqual(route, NetworkRoute.Tailscale.INSTANCE)) {
            $composer.startReplaceGroup(-61199870);
            ComposerKt.sourceInformation($composer, "634@30789L48");
            strStringResource = StringResources_androidKt.stringResource(R.string.network_route_tailscale, $composer, 0);
            $composer.endReplaceGroup();
        } else {
            if (!(route instanceof NetworkRoute.Proxy)) {
                $composer.startReplaceGroup(-61206104);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            $composer.startReplaceGroup(-1897116360);
            ComposerKt.sourceInformation($composer, "636@30942L45");
            Iterable $this$firstOrNull$iv = settings.getProxies();
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (ProxyServer) element$iv;
            } while (!Intrinsics.areEqual(it.getId(), ((NetworkRoute.Proxy) route).getId()));
            ProxyServer proxyServer = (ProxyServer) element$iv;
            String displayName = proxyServer != null ? proxyServer.getDisplayName() : null;
            strStringResource = displayName == null ? StringResources_androidKt.stringResource(R.string.network_route_direct, $composer, 0) : displayName;
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }

    public static final void RoutePickerDialog(final String title, final boolean includeFollowDefault, final NetworkRoute current, final List<ProxyServer> proxies, final Function1<? super NetworkRoute, Unit> onPick, final Function0<Unit> onDismiss, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(proxies, "proxies");
        Intrinsics.checkNotNullParameter(onPick, "onPick");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(1201610944);
        ComposerKt.sourceInformation($composer2, "C(RoutePickerDialog)P(5,1!1,4,3)670@32052L110,657@31563L15,658@31595L431,655@31496L673:NetworkSettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(includeFollowDefault) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(current) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(proxies) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(onPick) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(onDismiss) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) != 74898 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1201610944, $dirty2, -1, "com.openminis.app.ui.settings.RoutePickerDialog (NetworkSettingsScreen.kt:647)");
            }
            List $this$RoutePickerDialog_u24lambda_u2485 = CollectionsKt.createListBuilder();
            if (includeFollowDefault) {
                $this$RoutePickerDialog_u24lambda_u2485.add(NetworkRoute.FollowDefault.INSTANCE);
            }
            $this$RoutePickerDialog_u24lambda_u2485.add(NetworkRoute.Direct.INSTANCE);
            $this$RoutePickerDialog_u24lambda_u2485.add(NetworkRoute.Tailscale.INSTANCE);
            List<ProxyServer> $this$forEach$iv = proxies;
            for (Object element$iv : $this$forEach$iv) {
                ProxyServer it = (ProxyServer) element$iv;
                $this$RoutePickerDialog_u24lambda_u2485.add(new NetworkRoute.Proxy(it.getId()));
            }
            List options = CollectionsKt.build($this$RoutePickerDialog_u24lambda_u2485);
            NetworkSettings s = new NetworkSettings(false, (String) null, false, (String) null, (String) null, (Map) null, (List) proxies, (Map) null, false, false, false, 1983, (DefaultConstructorMarker) null);
            AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0(onDismiss, ComposableLambdaKt.rememberComposableLambda(1425759096, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt.RoutePickerDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C671@32066L86:NetworkSettingsScreen.kt#jsbuih");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1425759096, $changed2, -1, "com.openminis.app.ui.settings.RoutePickerDialog.<anonymous> (NetworkSettingsScreen.kt:671)");
                    }
                    MinisButtonKt.MinisTextButton(onDismiss, null, false, null, null, null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12034getLambda17$app_githubDebug(), $composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), null, null, null, ComposableLambdaKt.rememberComposableLambda(-1728664588, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt.RoutePickerDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C657@31565L11:NetworkSettingsScreen.kt#jsbuih");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1728664588, $changed2, -1, "com.openminis.app.ui.settings.RoutePickerDialog.<anonymous> (NetworkSettingsScreen.kt:657)");
                    }
                    TextKt.m3225Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1443528685, true, new C19613(options, s, current, onPick), $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty2 >> 15) & 14) | 1769520, 0, 16284);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NetworkSettingsScreenKt.RoutePickerDialog$lambda$86(title, includeFollowDefault, current, proxies, onPick, onDismiss, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$RoutePickerDialog$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C19613 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ NetworkRoute $current;
        final /* synthetic */ Function1<NetworkRoute, Unit> $onPick;
        final /* synthetic */ List<NetworkRoute> $options;
        final /* synthetic */ NetworkSettings $s;

        /* JADX WARN: Multi-variable type inference failed */
        C19613(List<? extends NetworkRoute> list, NetworkSettings networkSettings, NetworkRoute networkRoute, Function1<? super NetworkRoute, Unit> function1) {
            this.$options = list;
            this.$s = networkSettings;
            this.$current = networkRoute;
            this.$onPick = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            ComposerKt.sourceInformation($composer, "C659@31640L21,659@31609L407:NetworkSettingsScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1443528685, $changed, -1, "com.openminis.app.ui.settings.RoutePickerDialog.<anonymous> (NetworkSettingsScreen.kt:659)");
                }
                Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
                List<NetworkRoute> list = this.$options;
                NetworkSettings networkSettings = this.$s;
                NetworkRoute networkRoute = this.$current;
                final Function1<NetworkRoute, Unit> function1 = this.$onPick;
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
                ComposerKt.sourceInformationMarkerStart($composer, -1478096147, "C:NetworkSettingsScreen.kt#jsbuih");
                $composer.startReplaceGroup(-1156058930);
                ComposerKt.sourceInformation($composer, "*662@31786L16,664@31888L13,661@31735L249");
                List<NetworkRoute> $this$forEachIndexed$iv = list;
                int $i$f$forEachIndexed = 0;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                    final NetworkRoute r = (NetworkRoute) item$iv;
                    int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                    String strRouteLabel = NetworkSettingsScreenKt.routeLabel(r, networkSettings, $composer, 0);
                    boolean zAreEqual = Intrinsics.areEqual(r, networkRoute);
                    $composer.startReplaceGroup(1510242658);
                    ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(function1) | $composer.changed(r);
                    int compositeKeyHash$iv$iv2 = compositeKeyHash$iv$iv;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$RoutePickerDialog$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NetworkSettingsScreenKt.C19613.invoke$lambda$3$lambda$2$lambda$1$lambda$0(function1, r);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    Function0 function2 = (Function0) it$iv;
                    $composer.endReplaceGroup();
                    int i3 = index$iv;
                    SettingsComponentsKt.SettingsChoiceRow(strRouteLabel, zAreEqual, function2, null, i3 < list.size() - 1, $composer, 0, 8);
                    index$iv = index$iv2;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                    compositeKeyHash$iv$iv = compositeKeyHash$iv$iv2;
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
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(Function1 $onPick, NetworkRoute $r) {
            $onPick.invoke($r);
            return Unit.INSTANCE;
        }
    }

    private static final void AddProviderRoutesSheet(final List<NetworkProviderRow> list, final List<ProxyServer> list2, final Function2<? super Set<String>, ? super NetworkRoute, Unit> function2, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(226824689);
        ComposerKt.sourceInformation($composer3, "C(AddProviderRoutesSheet)P(!1,3)694@32908L65,695@32994L47,704@33333L59,705@33433L11,717@33979L2913,702@33256L3636:NetworkSettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(list2) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(226824689, $dirty2, -1, "com.openminis.app.ui.settings.AddProviderRoutesSheet (NetworkSettingsScreen.kt:693)");
            }
            $composer3.startReplaceGroup(832031627);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(NetworkRoute.Tailscale.INSTANCE, null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState route$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(832034361);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState selected$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            List $this$AddProviderRoutesSheet_u24lambda_u2494 = CollectionsKt.createListBuilder();
            $this$AddProviderRoutesSheet_u24lambda_u2494.add(NetworkRoute.Direct.INSTANCE);
            $this$AddProviderRoutesSheet_u24lambda_u2494.add(NetworkRoute.Tailscale.INSTANCE);
            List<ProxyServer> $this$forEach$iv = list2;
            for (Object element$iv : $this$forEach$iv) {
                ProxyServer it = (ProxyServer) element$iv;
                $this$AddProviderRoutesSheet_u24lambda_u2494.add(new NetworkRoute.Proxy(it.getId()));
            }
            List routes = CollectionsKt.build($this$AddProviderRoutesSheet_u24lambda_u2494);
            $composer2 = $composer3;
            NetworkSettings s = new NetworkSettings(false, (String) null, false, (String) null, (String) null, (Map) null, (List) list2, (Map) null, false, false, false, 1983, (DefaultConstructorMarker) null);
            ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(function0, null, ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer2, 6, 2), 0.0f, null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getBackground(), 0L, 0.0f, 0L, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12035getLambda18$app_githubDebug(), null, null, ComposableLambdaKt.rememberComposableLambda(1500966862, true, new AnonymousClass1(function0, function2, selected$delegate, route$delegate, routes, s, list), $composer2, 54), $composer2, (($dirty2 >> 9) & 14) | LZMA2Options.DICT_SIZE_MAX, 384, 3546);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NetworkSettingsScreenKt.AddProviderRoutesSheet$lambda$95(list, list2, function2, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkRoute AddProviderRoutesSheet$lambda$88(MutableState<NetworkRoute> mutableState) {
        MutableState<NetworkRoute> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> AddProviderRoutesSheet$lambda$91(MutableState<Set<String>> mutableState) {
        MutableState<Set<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$AddProviderRoutesSheet$1, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ List<NetworkProviderRow> $candidates;
        final /* synthetic */ Function2<Set<String>, NetworkRoute, Unit> $onAdd;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ MutableState<NetworkRoute> $route$delegate;
        final /* synthetic */ List<NetworkRoute> $routes;
        final /* synthetic */ NetworkSettings $s;
        final /* synthetic */ MutableState<Set<String>> $selected$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function0<Unit> function0, Function2<? super Set<String>, ? super NetworkRoute, Unit> function2, MutableState<Set<String>> mutableState, MutableState<NetworkRoute> mutableState2, List<? extends NetworkRoute> list, NetworkSettings networkSettings, List<NetworkProviderRow> list2) {
            this.$onDismiss = function0;
            this.$onAdd = function2;
            this.$selected$delegate = mutableState;
            this.$route$delegate = mutableState2;
            this.$routes = list;
            this.$s = networkSettings;
            this.$candidates = list2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x0324  */
        /* JADX WARN: Code duplicated, block: B:45:0x0330  */
        /* JADX WARN: Code duplicated, block: B:46:0x0336  */
        /* JADX WARN: Code duplicated, block: B:49:0x0369  */
        /* JADX WARN: Code duplicated, block: B:52:0x037c  */
        /* JADX WARN: Code duplicated, block: B:53:0x037f  */
        /* JADX WARN: Code duplicated, block: B:57:0x0532  */
        /* JADX WARN: Code duplicated, block: B:60:0x053e  */
        /* JADX WARN: Code duplicated, block: B:61:0x0544  */
        /* JADX WARN: Code duplicated, block: B:64:0x0577  */
        /* JADX WARN: Code duplicated, block: B:68:0x058d A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:72:0x05fa  */
        /* JADX WARN: Code duplicated, block: B:76:0x060b A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:80:0x072a  */
        /* JADX WARN: Code duplicated, block: B:83:0x0736  */
        /* JADX WARN: Code duplicated, block: B:84:0x073c  */
        /* JADX WARN: Code duplicated, block: B:87:0x076d  */
        /* JADX WARN: Code duplicated, block: B:91:0x0783 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:95:0x0853  */
        /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
        public final void invoke(ColumnScope ModalBottomSheet, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            MeasurePolicy measurePolicy$iv;
            int compositeKeyHash$iv$iv;
            Function0<ComposeUiNode> constructor;
            Function0<ComposeUiNode> function1;
            Composer $this$Layout_u24lambda_u240$iv$iv;
            Function0<ComposeUiNode> function2;
            int compositeKeyHash$iv$iv2;
            Function0<ComposeUiNode> constructor2;
            Function0<ComposeUiNode> function3;
            Composer $this$Layout_u24lambda_u240$iv$iv2;
            boolean invalid$iv;
            final MutableState<Set<String>> mutableState;
            Object value$iv;
            int compositeKeyHash$iv$iv3;
            Function0<ComposeUiNode> constructor3;
            Function0<ComposeUiNode> function4;
            Composer $this$Layout_u24lambda_u240$iv$iv3;
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C718@33989L2897:NetworkSettingsScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1500966862, $changed, -1, "com.openminis.app.ui.settings.AddProviderRoutesSheet.<anonymous> (NetworkSettingsScreen.kt:718)");
                }
                Modifier modifier$iv = WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxHeight(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.9f));
                Function0<Unit> function5 = this.$onDismiss;
                final Function2<Set<String>, NetworkRoute, Unit> function6 = this.$onAdd;
                MutableState<Set<String>> mutableState2 = this.$selected$delegate;
                final MutableState<NetworkRoute> mutableState3 = this.$route$delegate;
                List<NetworkRoute> list = this.$routes;
                NetworkSettings networkSettings = this.$s;
                List<NetworkProviderRow> list2 = this.$candidates;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(constructor4);
                } else {
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 687757966, "C719@34079L1327,744@35465L21,744@35419L1457:NetworkSettingsScreen.kt#jsbuih");
                Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(4));
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv2 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor5;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor5;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    measurePolicy$iv = measurePolicy$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i4 = ((390 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u246_u24lambda_u244 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, 1327336181, "C723@34265L365,730@34673L46,731@34763L10,729@34647L211,734@34875L517:NetworkSettingsScreen.kt#jsbuih");
                    Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u246_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment contentAlignment$iv = Alignment.INSTANCE.getCenterStart();
                    ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv3 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function1 = constructor;
                        $composer.createNode(function1);
                    } else {
                        function1 = constructor;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        function2 = function1;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i6 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -823207173, "C726@34510L11,726@34464L75,724@34354L258:NetworkSettingsScreen.kt#jsbuih");
                        MinisButtonKt.MinisTextButton(function5, null, false, null, ButtonDefaults.INSTANCE.m2352textButtonColorsro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, 0L, $composer, ButtonDefaults.$stable << 12, 13), null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12036getLambda19$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 494);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.network_add_providers, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                        Modifier modifier$iv4 = RowScope.weight$default($this$invoke_u24lambda_u246_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenterEnd();
                        ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                        int $changed$iv$iv4 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $i$f$Box = $changed$iv$iv4 << 6;
                        int $changed$iv$iv$iv4 = ($i$f$Box & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function3 = constructor2;
                            $composer.createNode(function3);
                        } else {
                            function3 = constructor2;
                            $composer.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        int i8 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -822599263, "C735@34988L26,735@35049L325,735@34962L412:NetworkSettingsScreen.kt#jsbuih");
                        $composer.startReplaceGroup(-1966197664);
                        ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                        invalid$iv = $composer.changed(function6);
                        Object it$iv = $composer.rememberedValue();
                        if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            mutableState = mutableState2;
                            value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$AddProviderRoutesSheet$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NetworkSettingsScreenKt.AnonymousClass1.invoke$lambda$6$lambda$4$lambda$3$lambda$2$lambda$1(function6, mutableState, mutableState3);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                            mutableState = mutableState2;
                        }
                        $composer.endReplaceGroup();
                        MinisButtonKt.MinisTextButton((Function0) value$iv, null, !NetworkSettingsScreenKt.AddProviderRoutesSheet$lambda$91(mutableState).isEmpty(), null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(402813208, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$AddProviderRoutesSheet$1$1$1$2$2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                invoke(rowScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope MinisTextButton, Composer $composer2, int $changed2) {
                                String str;
                                Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                                ComposerKt.sourceInformation($composer2, "C736@35075L277:NetworkSettingsScreen.kt#jsbuih");
                                if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(402813208, $changed2, -1, "com.openminis.app.ui.settings.AddProviderRoutesSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NetworkSettingsScreen.kt:736)");
                                    }
                                    if (NetworkSettingsScreenKt.AddProviderRoutesSheet$lambda$91(mutableState).isEmpty()) {
                                        $composer2.startReplaceGroup(-1856925815);
                                        ComposerKt.sourceInformation($composer2, "737@35133L36");
                                        String strStringResource = StringResources_androidKt.stringResource(R.string.network_add, $composer2, 0);
                                        $composer2.endReplaceGroup();
                                        str = strStringResource;
                                    } else {
                                        $composer2.startReplaceGroup(-1856923551);
                                        ComposerKt.sourceInformation($composer2, "738@35203L36");
                                        String str2 = StringResources_androidKt.stringResource(R.string.network_add, $composer2, 0) + " (" + NetworkSettingsScreenKt.AddProviderRoutesSheet$lambda$91(mutableState).size() + ")";
                                        $composer2.endReplaceGroup();
                                        str = str2;
                                    }
                                    TextKt.m3225Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131038);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer2.skipToGroupEnd();
                            }
                        }, $composer, 54), $composer, LZMA2Options.DICT_SIZE_MAX, 506);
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
                        Modifier modifier$iv5 = PaddingKt.m839paddingqDBjuR0$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(24), 7, null);
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv5 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $i$f$Column = $changed$iv$iv5 << 6;
                        int $changed$iv$iv$iv5 = ($i$f$Column & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function4 = constructor3;
                            $composer.createNode(function4);
                        } else {
                            function4 = constructor3;
                            $composer.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash5);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i10 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 1328598377, "C745@35556L38,745@35596L384,745@35531L449,755@36022L55,755@36079L783,755@35997L865:NetworkSettingsScreen.kt#jsbuih");
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.network_route, $composer, 0), null, null, ComposableLambdaKt.rememberComposableLambda(-1042525570, true, new NetworkSettingsScreenKt$AddProviderRoutesSheet$1$1$2$1(list, networkSettings, mutableState3), $composer, 54), $composer, 3072, 6);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.settings_section_llm_providers, $composer, 0), null, null, ComposableLambdaKt.rememberComposableLambda(1312590439, true, new NetworkSettingsScreenKt$AddProviderRoutesSheet$1$1$2$2(list2, mutableState), $composer, 54), $composer, 3072, 6);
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
                            return;
                        }
                        return;
                    }
                    function2 = function1;
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    int i12 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -823207173, "C726@34510L11,726@34464L75,724@34354L258:NetworkSettingsScreen.kt#jsbuih");
                    MinisButtonKt.MinisTextButton(function5, null, false, null, ButtonDefaults.INSTANCE.m2352textButtonColorsro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, 0L, $composer, ButtonDefaults.$stable << 12, 13), null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12036getLambda19$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 494);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.network_add_providers, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                    Modifier modifier$iv6 = RowScope.weight$default($this$invoke_u24lambda_u246_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenterEnd();
                    ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                    int $changed$iv$iv6 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv6);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $i$f$Box2 = $changed$iv$iv6 << 6;
                    int $changed$iv$iv$iv6 = ($i$f$Box2 & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function3 = constructor2;
                        $composer.createNode(function3);
                    } else {
                        function3 = constructor2;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                    int i14 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -822599263, "C735@34988L26,735@35049L325,735@34962L412:NetworkSettingsScreen.kt#jsbuih");
                    $composer.startReplaceGroup(-1966197664);
                    ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                    invalid$iv = $composer.changed(function6);
                    Object it$iv2 = $composer.rememberedValue();
                    if (!invalid$iv) {
                    }
                    mutableState = mutableState2;
                    value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$AddProviderRoutesSheet$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkSettingsScreenKt.AnonymousClass1.invoke$lambda$6$lambda$4$lambda$3$lambda$2$lambda$1(function6, mutableState, mutableState3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    $composer.endReplaceGroup();
                    MinisButtonKt.MinisTextButton((Function0) value$iv, null, !NetworkSettingsScreenKt.AddProviderRoutesSheet$lambda$91(mutableState).isEmpty(), null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(402813208, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$AddProviderRoutesSheet$1$1$1$2$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                            invoke(rowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope MinisTextButton, Composer $composer2, int $changed2) {
                            String str;
                            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                            ComposerKt.sourceInformation($composer2, "C736@35075L277:NetworkSettingsScreen.kt#jsbuih");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(402813208, $changed2, -1, "com.openminis.app.ui.settings.AddProviderRoutesSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NetworkSettingsScreen.kt:736)");
                                }
                                if (NetworkSettingsScreenKt.AddProviderRoutesSheet$lambda$91(mutableState).isEmpty()) {
                                    $composer2.startReplaceGroup(-1856925815);
                                    ComposerKt.sourceInformation($composer2, "737@35133L36");
                                    String strStringResource = StringResources_androidKt.stringResource(R.string.network_add, $composer2, 0);
                                    $composer2.endReplaceGroup();
                                    str = strStringResource;
                                } else {
                                    $composer2.startReplaceGroup(-1856923551);
                                    ComposerKt.sourceInformation($composer2, "738@35203L36");
                                    String str2 = StringResources_androidKt.stringResource(R.string.network_add, $composer2, 0) + " (" + NetworkSettingsScreenKt.AddProviderRoutesSheet$lambda$91(mutableState).size() + ")";
                                    $composer2.endReplaceGroup();
                                    str = str2;
                                }
                                TextKt.m3225Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131038);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, LZMA2Options.DICT_SIZE_MAX, 506);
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
                    Modifier modifier$iv7 = PaddingKt.m839paddingqDBjuR0$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(24), 7, null);
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv7 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv7 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer, modifier$iv7);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $i$f$Column2 = $changed$iv$iv7 << 6;
                    int $changed$iv$iv$iv7 = ($i$f$Column2 & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function4 = constructor3;
                        $composer.createNode(function4);
                    } else {
                        function4 = constructor3;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash7);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                    int i15 = ($changed$iv$iv$iv7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i16 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 1328598377, "C745@35556L38,745@35596L384,745@35531L449,755@36022L55,755@36079L783,755@35997L865:NetworkSettingsScreen.kt#jsbuih");
                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.network_route, $composer, 0), null, null, ComposableLambdaKt.rememberComposableLambda(-1042525570, true, new NetworkSettingsScreenKt$AddProviderRoutesSheet$1$1$2$1(list, networkSettings, mutableState3), $composer, 54), $composer, 3072, 6);
                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.settings_section_llm_providers, $composer, 0), null, null, ComposableLambdaKt.rememberComposableLambda(1312590439, true, new NetworkSettingsScreenKt$AddProviderRoutesSheet$1$1$2$2(list2, mutableState), $composer, 54), $composer, 3072, 6);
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
                        return;
                    }
                    return;
                }
                measurePolicy$iv = measurePolicy$iv3;
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i18 = ((390 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u246_u24lambda_u245 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 1327336181, "C723@34265L365,730@34673L46,731@34763L10,729@34647L211,734@34875L517:NetworkSettingsScreen.kt#jsbuih");
                Modifier modifier$iv8 = RowScope.weight$default($this$invoke_u24lambda_u246_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null);
                Alignment contentAlignment$iv4 = Alignment.INSTANCE.getCenterStart();
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                int $changed$iv$iv8 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer, modifier$iv8);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    function2 = function1;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                    int i19 = ($changed$iv$iv$iv8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    int i110 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -823207173, "C726@34510L11,726@34464L75,724@34354L258:NetworkSettingsScreen.kt#jsbuih");
                    MinisButtonKt.MinisTextButton(function5, null, false, null, ButtonDefaults.INSTANCE.m2352textButtonColorsro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, 0L, $composer, ButtonDefaults.$stable << 12, 13), null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12036getLambda19$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 494);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.network_add_providers, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                    Modifier modifier$iv9 = RowScope.weight$default($this$invoke_u24lambda_u246_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment contentAlignment$iv5 = Alignment.INSTANCE.getCenterEnd();
                    ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                    int $changed$iv$iv9 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv9 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer, modifier$iv9);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $i$f$Box3 = $changed$iv$iv9 << 6;
                    int $changed$iv$iv$iv9 = ($i$f$Box3 & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function3 = constructor2;
                        $composer.createNode(function3);
                    } else {
                        function3 = constructor2;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash9);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111 = ($changed$iv$iv$iv9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                    int i112 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -822599263, "C735@34988L26,735@35049L325,735@34962L412:NetworkSettingsScreen.kt#jsbuih");
                    $composer.startReplaceGroup(-1966197664);
                    ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                    invalid$iv = $composer.changed(function6);
                    Object it$iv3 = $composer.rememberedValue();
                    if (!invalid$iv) {
                    }
                    mutableState = mutableState2;
                    value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$AddProviderRoutesSheet$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkSettingsScreenKt.AnonymousClass1.invoke$lambda$6$lambda$4$lambda$3$lambda$2$lambda$1(function6, mutableState, mutableState3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    $composer.endReplaceGroup();
                    MinisButtonKt.MinisTextButton((Function0) value$iv, null, !NetworkSettingsScreenKt.AddProviderRoutesSheet$lambda$91(mutableState).isEmpty(), null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(402813208, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$AddProviderRoutesSheet$1$1$1$2$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                            invoke(rowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope MinisTextButton, Composer $composer2, int $changed2) {
                            String str;
                            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                            ComposerKt.sourceInformation($composer2, "C736@35075L277:NetworkSettingsScreen.kt#jsbuih");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(402813208, $changed2, -1, "com.openminis.app.ui.settings.AddProviderRoutesSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NetworkSettingsScreen.kt:736)");
                                }
                                if (NetworkSettingsScreenKt.AddProviderRoutesSheet$lambda$91(mutableState).isEmpty()) {
                                    $composer2.startReplaceGroup(-1856925815);
                                    ComposerKt.sourceInformation($composer2, "737@35133L36");
                                    String strStringResource = StringResources_androidKt.stringResource(R.string.network_add, $composer2, 0);
                                    $composer2.endReplaceGroup();
                                    str = strStringResource;
                                } else {
                                    $composer2.startReplaceGroup(-1856923551);
                                    ComposerKt.sourceInformation($composer2, "738@35203L36");
                                    String str2 = StringResources_androidKt.stringResource(R.string.network_add, $composer2, 0) + " (" + NetworkSettingsScreenKt.AddProviderRoutesSheet$lambda$91(mutableState).size() + ")";
                                    $composer2.endReplaceGroup();
                                    str = str2;
                                }
                                TextKt.m3225Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131038);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, LZMA2Options.DICT_SIZE_MAX, 506);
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
                    Modifier modifier$iv10 = PaddingKt.m839paddingqDBjuR0$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(24), 7, null);
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv10 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv10 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer, modifier$iv10);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $i$f$Column3 = $changed$iv$iv10 << 6;
                    int $changed$iv$iv$iv10 = ($i$f$Column3 & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function4 = constructor3;
                        $composer.createNode(function4);
                    } else {
                        function4 = constructor3;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash10);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                    int i113 = ($changed$iv$iv$iv10 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    int i114 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 1328598377, "C745@35556L38,745@35596L384,745@35531L449,755@36022L55,755@36079L783,755@35997L865:NetworkSettingsScreen.kt#jsbuih");
                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.network_route, $composer, 0), null, null, ComposableLambdaKt.rememberComposableLambda(-1042525570, true, new NetworkSettingsScreenKt$AddProviderRoutesSheet$1$1$2$1(list, networkSettings, mutableState3), $composer, 54), $composer, 3072, 6);
                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.settings_section_llm_providers, $composer, 0), null, null, ComposableLambdaKt.rememberComposableLambda(1312590439, true, new NetworkSettingsScreenKt$AddProviderRoutesSheet$1$1$2$2(list2, mutableState), $composer, 54), $composer, 3072, 6);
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
                        return;
                    }
                    return;
                }
                function2 = function1;
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash8);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                int i115 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                int i116 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -823207173, "C726@34510L11,726@34464L75,724@34354L258:NetworkSettingsScreen.kt#jsbuih");
                MinisButtonKt.MinisTextButton(function5, null, false, null, ButtonDefaults.INSTANCE.m2352textButtonColorsro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, 0L, $composer, ButtonDefaults.$stable << 12, 13), null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12036getLambda19$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 494);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.network_add_providers, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                Modifier modifier$iv11 = RowScope.weight$default($this$invoke_u24lambda_u246_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null);
                Alignment contentAlignment$iv6 = Alignment.INSTANCE.getCenterEnd();
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                int $changed$iv$iv11 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv11 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer, modifier$iv11);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $i$f$Box4 = $changed$iv$iv11 << 6;
                int $changed$iv$iv$iv11 = ($i$f$Box4 & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function3 = constructor2;
                    $composer.createNode(function3);
                } else {
                    function3 = constructor2;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash11);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                int i117 = ($changed$iv$iv$iv11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                int i118 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -822599263, "C735@34988L26,735@35049L325,735@34962L412:NetworkSettingsScreen.kt#jsbuih");
                $composer.startReplaceGroup(-1966197664);
                ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                invalid$iv = $composer.changed(function6);
                Object it$iv4 = $composer.rememberedValue();
                if (!invalid$iv) {
                }
                mutableState = mutableState2;
                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$AddProviderRoutesSheet$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NetworkSettingsScreenKt.AnonymousClass1.invoke$lambda$6$lambda$4$lambda$3$lambda$2$lambda$1(function6, mutableState, mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                $composer.endReplaceGroup();
                MinisButtonKt.MinisTextButton((Function0) value$iv, null, !NetworkSettingsScreenKt.AddProviderRoutesSheet$lambda$91(mutableState).isEmpty(), null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(402813208, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$AddProviderRoutesSheet$1$1$1$2$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope MinisTextButton, Composer $composer2, int $changed2) {
                        String str;
                        Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                        ComposerKt.sourceInformation($composer2, "C736@35075L277:NetworkSettingsScreen.kt#jsbuih");
                        if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(402813208, $changed2, -1, "com.openminis.app.ui.settings.AddProviderRoutesSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NetworkSettingsScreen.kt:736)");
                            }
                            if (NetworkSettingsScreenKt.AddProviderRoutesSheet$lambda$91(mutableState).isEmpty()) {
                                $composer2.startReplaceGroup(-1856925815);
                                ComposerKt.sourceInformation($composer2, "737@35133L36");
                                String strStringResource = StringResources_androidKt.stringResource(R.string.network_add, $composer2, 0);
                                $composer2.endReplaceGroup();
                                str = strStringResource;
                            } else {
                                $composer2.startReplaceGroup(-1856923551);
                                ComposerKt.sourceInformation($composer2, "738@35203L36");
                                String str2 = StringResources_androidKt.stringResource(R.string.network_add, $composer2, 0) + " (" + NetworkSettingsScreenKt.AddProviderRoutesSheet$lambda$91(mutableState).size() + ")";
                                $composer2.endReplaceGroup();
                                str = str2;
                            }
                            TextKt.m3225Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131038);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, LZMA2Options.DICT_SIZE_MAX, 506);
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
                Modifier modifier$iv12 = PaddingKt.m839paddingqDBjuR0$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(24), 7, null);
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv12 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv12 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer, modifier$iv12);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $i$f$Column4 = $changed$iv$iv12 << 6;
                int $changed$iv$iv$iv12 = ($i$f$Column4 & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function4 = constructor3;
                    $composer.createNode(function4);
                } else {
                    function4 = constructor3;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash12);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                int i119 = ($changed$iv$iv$iv12 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                int i1110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1328598377, "C745@35556L38,745@35596L384,745@35531L449,755@36022L55,755@36079L783,755@35997L865:NetworkSettingsScreen.kt#jsbuih");
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.network_route, $composer, 0), null, null, ComposableLambdaKt.rememberComposableLambda(-1042525570, true, new NetworkSettingsScreenKt$AddProviderRoutesSheet$1$1$2$1(list, networkSettings, mutableState3), $composer, 54), $composer, 3072, 6);
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.settings_section_llm_providers, $composer, 0), null, null, ComposableLambdaKt.rememberComposableLambda(1312590439, true, new NetworkSettingsScreenKt$AddProviderRoutesSheet$1$1$2$2(list2, mutableState), $composer, 54), $composer, 3072, 6);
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
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$4$lambda$3$lambda$2$lambda$1(Function2 $onAdd, MutableState $selected$delegate, MutableState $route$delegate) {
            $onAdd.invoke(NetworkSettingsScreenKt.AddProviderRoutesSheet$lambda$91($selected$delegate), NetworkSettingsScreenKt.AddProviderRoutesSheet$lambda$88($route$delegate));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StatusRow(final TailscaleStatus ts, final boolean applying, final boolean paused, Composer $composer, final int $changed) {
        Pair pair;
        String str;
        Object element$iv;
        String strJoinToString$default;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(235576490);
        ComposerKt.sourceInformation($composer3, "C(StatusRow)P(2)789@37830L39,788@37796L350:NetworkSettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(ts) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(applying) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(paused) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(235576490, $dirty2, -1, "com.openminis.app.ui.settings.StatusRow (NetworkSettingsScreen.kt:778)");
            }
            if (paused) {
                $composer3.startReplaceGroup(2125291002);
                ComposerKt.sourceInformation($composer3, "780@37039L43,780@37100L11");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.network_status_off, $composer3, 0), Color.m5193boximpl(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant()));
                $composer3.endReplaceGroup();
            } else if (applying && !ts.getRunning()) {
                $composer3.startReplaceGroup(2125295007);
                ComposerKt.sourceInformation($composer3, "781@37164L48,781@37230L11");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.network_status_starting, $composer3, 0), Color.m5193boximpl(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant()));
                $composer3.endReplaceGroup();
            } else if (ts.isLoggedIn()) {
                $composer3.startReplaceGroup(2125298836);
                ComposerKt.sourceInformation($composer3, "782@37284L49");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.network_status_connected, $composer3, 0), Color.m5193boximpl(OmegaTokens.INSTANCE.m9415getOk0d7_KjU()));
                $composer3.endReplaceGroup();
            } else if (ts.getNeedsLogin()) {
                $composer3.startReplaceGroup(2125302330);
                ComposerKt.sourceInformation($composer3, "783@37393L53");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.network_status_not_logged_in, $composer3, 0), Color.m5193boximpl(OmegaTokens.INSTANCE.m9419getWarn0d7_KjU()));
                $composer3.endReplaceGroup();
            } else if (ts.getRunning()) {
                $composer3.startReplaceGroup(2125305921);
                ComposerKt.sourceInformation($composer3, "784@37505L50,784@37573L11");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.network_status_connecting, $composer3, 0), Color.m5193boximpl(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant()));
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(2125309530);
                ComposerKt.sourceInformation($composer3, "785@37618L43,785@37679L11");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.network_status_off, $composer3, 0), Color.m5193boximpl(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant()));
                $composer3.endReplaceGroup();
            }
            String label = (String) pair.component1();
            long color = ((Color) pair.component2()).m5213unboximpl();
            Iterable $this$firstOrNull$iv = ts.getIps();
            Iterator it = $this$firstOrNull$iv.iterator();
            while (true) {
                str = null;
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
                String it2 = (String) element$iv;
                Iterable $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                if (!StringsKt.contains$default((CharSequence) it2, AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
                    break;
                } else {
                    $this$firstOrNull$iv = $this$firstOrNull$iv2;
                }
            }
            String str2 = (String) element$iv;
            if (str2 == null) {
                str2 = (String) CollectionsKt.firstOrNull((List) ts.getIps());
            }
            String ip = str2;
            String strStringResource = StringResources_androidKt.stringResource(R.string.network_status, $composer3, 0);
            if (ts.isLoggedIn()) {
                String[] strArr = new String[2];
                String tailnet = ts.getTailnet();
                if (tailnet.length() == 0) {
                    tailnet = null;
                }
                strArr[0] = tailnet;
                if (ip != null) {
                    str = ip + (ts.getDnsName().length() == 0 ? "" : ScheduledTaskDetailModel.CARD_SEPARATOR + ts.getDnsName());
                }
                strArr[1] = str;
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.LF, null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            $composer2 = $composer3;
            SettingsComponentsKt.m12363SettingsValueRowbogVsAg(strStringResource, label, strJoinToString$default, null, 0L, color, null, false, $composer3, 0, 216);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NetworkSettingsScreenKt.StatusRow$lambda$99(ts, applying, paused, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DiagnosticsSection(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1525840417);
        ComposerKt.sourceInformation($composer2, "C(DiagnosticsSection)801@38228L7,802@38252L24,803@38319L7,804@38346L34,805@38399L61,806@38479L34,807@38543L51,807@38596L2349,807@38518L2427:NetworkSettingsScreen.kt#jsbuih");
        if ($changed == 0 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1525840417, $changed, -1, "com.openminis.app.ui.settings.DiagnosticsSection (NetworkSettingsScreen.kt:800)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ProvidableCompositionLocal<ClipboardManager> localClipboardManager = CompositionLocalsKt.getLocalClipboardManager();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localClipboardManager);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ClipboardManager clipboard = (ClipboardManager) objConsume2;
            $composer2.startReplaceGroup(815289762);
            ComposerKt.sourceInformation($composer2, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState running$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(815291485);
            ComposerKt.sourceInformation($composer2, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState report$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(815294018);
            ComposerKt.sourceInformation($composer2, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState copied$delegate = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.network_diagnostics_footer, $composer2, 0), null, ComposableLambdaKt.rememberComposableLambda(-35827717, true, new C19541(scope, context, running$delegate, copied$delegate, report$delegate, clipboard), $composer2, 54), $composer2, 3072, 5);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NetworkSettingsScreenKt.DiagnosticsSection$lambda$109($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DiagnosticsSection$lambda$101(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DiagnosticsSection$lambda$102(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkDiagnostics.Report DiagnosticsSection$lambda$104(MutableState<NetworkDiagnostics.Report> mutableState) {
        MutableState<NetworkDiagnostics.Report> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$DiagnosticsSection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C19541 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ ClipboardManager $clipboard;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<Boolean> $copied$delegate;
        final /* synthetic */ MutableState<NetworkDiagnostics.Report> $report$delegate;
        final /* synthetic */ MutableState<Boolean> $running$delegate;
        final /* synthetic */ CoroutineScope $scope;

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$DiagnosticsSection$1$WhenMappings */
        /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[NetworkDiagnostics.Result.values().length];
                try {
                    iArr[NetworkDiagnostics.Result.PASS.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[NetworkDiagnostics.Result.FAIL.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[NetworkDiagnostics.Result.WARN.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[NetworkDiagnostics.Result.SKIP.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        C19541(CoroutineScope coroutineScope, Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<NetworkDiagnostics.Report> mutableState3, ClipboardManager clipboardManager) {
            this.$scope = coroutineScope;
            this.$context = context;
            this.$running$delegate = mutableState;
            this.$copied$delegate = mutableState2;
            this.$report$delegate = mutableState3;
            this.$clipboard = clipboardManager;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
            Function0 function0;
            Function0<ComposeUiNode> function1;
            long color;
            Function0<ComposeUiNode> function2;
            Function0<ComposeUiNode> function3;
            Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C809@38639L99,808@38606L691,*824@39337L1219,844@40606L90,846@40775L65,843@40569L360:NetworkSettingsScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-35827717, $changed, -1, "com.openminis.app.ui.settings.DiagnosticsSection.<anonymous> (NetworkSettingsScreen.kt:808)");
            }
            String strStringResource = StringResources_androidKt.stringResource(NetworkSettingsScreenKt.DiagnosticsSection$lambda$101(this.$running$delegate) ? R.string.network_diagnostics_running : R.string.network_diagnostics, $composer, 0);
            ImageVector troubleshoot = TroubleshootKt.getTroubleshoot(Icons.Outlined.INSTANCE);
            $composer.startReplaceGroup(1874424471);
            ComposerKt.sourceInformation($composer, "811@38834L255");
            if (NetworkSettingsScreenKt.DiagnosticsSection$lambda$101(this.$running$delegate)) {
                function0 = null;
            } else {
                $composer.startReplaceGroup(1874425214);
                ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$context);
                final CoroutineScope coroutineScope = this.$scope;
                final MutableState<Boolean> mutableState = this.$running$delegate;
                final MutableState<Boolean> mutableState2 = this.$copied$delegate;
                final Context context = this.$context;
                final MutableState<NetworkDiagnostics.Report> mutableState3 = this.$report$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$DiagnosticsSection$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkSettingsScreenKt.C19541.invoke$lambda$1$lambda$0(coroutineScope, mutableState, mutableState2, context, mutableState3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                function0 = (Function0) it$iv;
                $composer.endReplaceGroup();
            }
            $composer.endReplaceGroup();
            SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, null, troubleshoot, 0L, function0, false, NetworkSettingsScreenKt.DiagnosticsSection$lambda$104(this.$report$delegate) != null, 0L, NetworkSettingsScreenKt.DiagnosticsSection$lambda$101(this.$running$delegate) ? ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12038getLambda20$app_githubDebug() : null, 0.0f, null, $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 1674);
            NetworkDiagnostics.Report reportDiagnosticsSection$lambda$104 = NetworkSettingsScreenKt.DiagnosticsSection$lambda$104(this.$report$delegate);
            if (reportDiagnosticsSection$lambda$104 != null) {
                ClipboardManager clipboardManager = this.$clipboard;
                final MutableState<Boolean> mutableState4 = this.$copied$delegate;
                NetworkDiagnostics.Report r = reportDiagnosticsSection$lambda$104;
                Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8));
                int $changed$iv = 6;
                String str = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
                String str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                String str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor;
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
                int i2 = 0;
                String str4 = "C89@4557L9:Column.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i3 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1528345008, "C:NetworkSettingsScreen.kt#jsbuih");
                $composer.startReplaceGroup(-1157680109);
                ComposerKt.sourceInformation($composer, "*832@39917L607");
                Iterator<NetworkDiagnostics.Check> it = r.getChecks().iterator();
                while (it.hasNext()) {
                    NetworkDiagnostics.Check c = it.next();
                    switch (WhenMappings.$EnumSwitchMapping$0[c.getResult().ordinal()]) {
                        case 1:
                            $composer.startReplaceGroup(-1157676161);
                            $composer.endReplaceGroup();
                            color = OmegaTokens.INSTANCE.m9415getOk0d7_KjU();
                            break;
                        case 2:
                            $composer.startReplaceGroup(-1157673374);
                            ComposerKt.sourceInformation($composer, "828@39665L11");
                            long error = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError();
                            $composer.endReplaceGroup();
                            color = error;
                            break;
                        case 3:
                            $composer.startReplaceGroup(-1157670431);
                            $composer.endReplaceGroup();
                            color = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                            break;
                        case 4:
                            $composer.startReplaceGroup(-1157667571);
                            ComposerKt.sourceInformation($composer, "830@39846L11");
                            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                            int $changed$iv2 = MaterialTheme.$stable;
                            long onSurfaceVariant = materialTheme.getColorScheme($composer, $changed$iv2).getOnSurfaceVariant();
                            $composer.endReplaceGroup();
                            color = onSurfaceVariant;
                            break;
                        default:
                            $composer.startReplaceGroup(-1157679081);
                            $composer.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                    }
                    int i4 = i2;
                    Alignment.Horizontal horizontalAlignment$iv2 = horizontalAlignment$iv;
                    MeasurePolicy measurePolicy$iv2 = measurePolicy$iv;
                    Modifier modifier$iv2 = PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(3), 1, null);
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                    int $i$f$Row = ((6 >> 3) & 14) | ((6 >> 3) & 112);
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, $i$f$Row);
                    int $changed$iv$iv2 = (6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, str2);
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                    NetworkDiagnostics.Report r2 = r;
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ClipboardManager clipboardManager2 = clipboardManager;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str3);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function2 = constructor2;
                        $composer.createNode(function2);
                    } else {
                        function2 = constructor2;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i6 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -423552129, "C833@40039L10,833@39982L205,835@40212L290:NetworkSettingsScreen.kt#jsbuih");
                    TextKt.m3225Text4IGK_g(c.getResult().name(), PaddingKt.m839paddingqDBjuR0$default(SizeKt.m875heightInVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), 0.0f, 2, null), 0.0f, 0.0f, Dp.m7946constructorimpl(8), 0.0f, 11, null), color, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 48, 0, 65464);
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, str);
                    Modifier modifier$iv3 = Modifier.INSTANCE;
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, Alignment.INSTANCE.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv3 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, str2);
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    String str5 = str2;
                    CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                    String str6 = str;
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str3);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function3 = constructor3;
                        $composer.createNode(function3);
                    } else {
                        function3 = constructor3;
                        $composer.useNode();
                    }
                    String str7 = str3;
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, str4);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i8 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 513981061, "C836@40284L10,836@40249L56,837@40371L10,838@40447L11,837@40334L142:NetworkSettingsScreen.kt#jsbuih");
                    TextKt.m3225Text4IGK_g(c.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                    TextKt.m3225Text4IGK_g(c.getDetail(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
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
                    horizontalAlignment$iv = horizontalAlignment$iv2;
                    it = it;
                    $changed$iv = $changed$iv;
                    measurePolicy$iv = measurePolicy$iv2;
                    i2 = i4;
                    str2 = str5;
                    str = str6;
                    str3 = str7;
                    str4 = str4;
                    r = r2;
                    clipboardManager = clipboardManager2;
                }
                final ClipboardManager clipboardManager3 = clipboardManager;
                final NetworkDiagnostics.Report r3 = r;
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                String strStringResource2 = StringResources_androidKt.stringResource(NetworkSettingsScreenKt.DiagnosticsSection$lambda$107(mutableState4) ? R.string.network_copied : R.string.network_diagnostics_copy, $composer, 0);
                ImageVector contentCopy = ContentCopyKt.getContentCopy(Icons.Outlined.INSTANCE);
                $composer.startReplaceGroup(-1139457313);
                ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer.changedInstance(clipboardManager3) | $composer.changedInstance(r3);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$DiagnosticsSection$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkSettingsScreenKt.C19541.invoke$lambda$7$lambda$6$lambda$5(clipboardManager3, r3, mutableState4);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource2, null, contentCopy, 0L, (Function0) it$iv2, false, false, 0L, null, 0.0f, null, $composer, 1769472, 0, 1930);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, MutableState $running$delegate, MutableState $copied$delegate, Context $context, MutableState $report$delegate) {
            NetworkSettingsScreenKt.DiagnosticsSection$lambda$102($running$delegate, true);
            NetworkSettingsScreenKt.DiagnosticsSection$lambda$108($copied$delegate, false);
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new NetworkSettingsScreenKt$DiagnosticsSection$1$1$1$1($context, $report$delegate, $running$delegate, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$5(ClipboardManager $clipboard, NetworkDiagnostics.Report $r, MutableState $copied$delegate) {
            $clipboard.setText(new AnnotatedString($r.toText(), null, 2, null));
            NetworkSettingsScreenKt.DiagnosticsSection$lambda$108($copied$delegate, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DiagnosticsSection$lambda$107(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DiagnosticsSection$lambda$108(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0304  */
    private static final void ProxyEditorDialog(ProxyServer proxy, final boolean isNew, final Function0<Unit> function0, Composer $composer, int $changed) {
        boolean valid;
        Composer $composer2;
        final int i;
        final Function0<Unit> function1;
        final boolean z;
        final ProxyServer proxyServer;
        Composer $composer3 = $composer.startRestartGroup(-1328235878);
        ComposerKt.sourceInformation($composer3, "C(ProxyEditorDialog)P(2)856@41068L24,857@41109L39,858@41165L39,859@41221L39,860@41281L50,861@41352L43,862@41416L82,863@41521L60,864@41601L34,865@41658L57,866@41735L46,878@42175L185,878@42154L206,961@47760L201,966@47987L110,885@42433L96,886@42546L5188,883@42366L5738:NetworkSettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(proxy) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(isNew) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            i = $changed;
            function1 = function0;
            z = isNew;
            proxyServer = proxy;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1328235878, $dirty2, -1, "com.openminis.app.ui.settings.ProxyEditorDialog (NetworkSettingsScreen.kt:855)");
            }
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
            $composer3.startReplaceGroup(95178979);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(proxy.getName(), null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState name$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(95180771);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(proxy.getKind(), null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState kind$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(95182563);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(proxy.getHost(), null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv3 = mutableStateMutableStateOf$default;
            }
            MutableState host$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(95184494);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(proxy.getPort()), null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv4 = mutableStateMutableStateOf$default2;
            }
            MutableState portText$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(95186759);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(proxy.getUsername(), null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv5 = value$iv3;
            }
            MutableState username$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(95188846);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(isNew ? "" : NetworkHub.INSTANCE.proxyPassword(proxy.getId()), null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv6 = value$iv4;
            }
            MutableState password$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(95192184);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.joinToString$default(proxy.getBypass(), ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null), null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default3);
                it$iv7 = mutableStateMutableStateOf$default3;
            }
            MutableState bypassText$delegate = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(95194718);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv8 = value$iv5;
            }
            MutableState testing$delegate = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(95196565);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default4);
                it$iv9 = mutableStateMutableStateOf$default4;
            }
            MutableState testResult$delegate = (MutableState) it$iv9;
            $composer3.endReplaceGroup();
            String okFormat = StringResources_androidKt.stringResource(R.string.network_proxy_test_ok, $composer3, 0);
            if (StringsKt.isBlank(ProxyEditorDialog$lambda$117(host$delegate))) {
                valid = false;
            } else {
                Integer intOrNull = StringsKt.toIntOrNull(ProxyEditorDialog$lambda$120(portText$delegate));
                int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
                if (1 <= iIntValue && iIntValue < 65536) {
                    valid = true;
                } else {
                    valid = false;
                }
            }
            String strProxyEditorDialog$lambda$114 = ProxyEditorDialog$lambda$114(kind$delegate);
            $composer3.startReplaceGroup(95213237);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv10 = $composer3.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = (Function2) new NetworkSettingsScreenKt$ProxyEditorDialog$1$1(portText$delegate, kind$delegate, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv10 = value$iv6;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(strProxyEditorDialog$lambda$114, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv10, $composer3, 0);
            $composer2 = $composer3;
            i = $changed;
            function1 = function0;
            z = isNew;
            proxyServer = proxy;
            AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(25571042, true, new C19562(proxy, function0, valid, name$delegate, kind$delegate, host$delegate, portText$delegate, username$delegate, bypassText$delegate, password$delegate), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(-1762298780, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt.ProxyEditorDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C967@48001L86:NetworkSettingsScreen.kt#jsbuih");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1762298780, $changed2, -1, "com.openminis.app.ui.settings.ProxyEditorDialog.<anonymous> (NetworkSettingsScreen.kt:967)");
                    }
                    MinisButtonKt.MinisTextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12040getLambda22$app_githubDebug(), $composer4, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(744798694, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt.ProxyEditorDialog.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C885@42440L86,885@42435L92:NetworkSettingsScreen.kt#jsbuih");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(744798694, $changed2, -1, "com.openminis.app.ui.settings.ProxyEditorDialog.<anonymous> (NetworkSettingsScreen.kt:885)");
                    }
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(isNew ? R.string.network_add_proxy : R.string.network_edit_proxy, $composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(-149136217, true, new C19585(proxy, isNew, function0, name$delegate, kind$delegate, host$delegate, portText$delegate, username$delegate, password$delegate, bypassText$delegate, valid, scope, okFormat, testing$delegate, testResult$delegate), $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty2 >> 6) & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NetworkSettingsScreenKt.ProxyEditorDialog$lambda$140(proxyServer, z, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProxyEditorDialog$lambda$111(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProxyEditorDialog$lambda$112(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProxyEditorDialog$lambda$114(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProxyEditorDialog$lambda$115(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProxyEditorDialog$lambda$117(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProxyEditorDialog$lambda$118(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProxyEditorDialog$lambda$120(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProxyEditorDialog$lambda$121(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProxyEditorDialog$lambda$123(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProxyEditorDialog$lambda$124(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProxyEditorDialog$lambda$126(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProxyEditorDialog$lambda$127(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProxyEditorDialog$lambda$129(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProxyEditorDialog$lambda$130(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProxyEditorDialog$lambda$132(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProxyEditorDialog$lambda$133(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<Boolean, String> ProxyEditorDialog$lambda$135(MutableState<Pair<Boolean, String>> mutableState) {
        MutableState<Pair<Boolean, String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProxyEditorDialog$lambda$136(MutableState<Pair<Boolean, String>> mutableState, Pair<Boolean, String> pair) {
        mutableState.setValue(pair);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProxyServer ProxyEditorDialog$edited(ProxyServer $proxy, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6) {
        String string = StringsKt.trim((CharSequence) ProxyEditorDialog$lambda$111(mutableState)).toString();
        String strProxyEditorDialog$lambda$114 = ProxyEditorDialog$lambda$114(mutableState2);
        String string2 = StringsKt.trim((CharSequence) ProxyEditorDialog$lambda$117(mutableState3)).toString();
        Integer intOrNull = StringsKt.toIntOrNull(ProxyEditorDialog$lambda$120(mutableState4));
        int iIntValue = intOrNull != null ? intOrNull.intValue() : $proxy.getPort();
        String strProxyEditorDialog$lambda$123 = ProxyEditorDialog$lambda$123(mutableState5);
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) ProxyEditorDialog$lambda$129(mutableState6), new char[]{AbstractJsonLexerKt.COMMA, '\n'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (it2.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return ProxyServer.copy$default($proxy, null, string, strProxyEditorDialog$lambda$114, string2, iIntValue, strProxyEditorDialog$lambda$123, (List) destination$iv$iv2, 1, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$ProxyEditorDialog$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C19585 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $bypassText$delegate;
        final /* synthetic */ MutableState<String> $host$delegate;
        final /* synthetic */ boolean $isNew;
        final /* synthetic */ MutableState<String> $kind$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ String $okFormat;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ MutableState<String> $password$delegate;
        final /* synthetic */ MutableState<String> $portText$delegate;
        final /* synthetic */ ProxyServer $proxy;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Pair<Boolean, String>> $testResult$delegate;
        final /* synthetic */ MutableState<Boolean> $testing$delegate;
        final /* synthetic */ MutableState<String> $username$delegate;
        final /* synthetic */ boolean $valid;

        C19585(ProxyServer proxyServer, boolean z, Function0<Unit> function0, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, boolean z2, CoroutineScope coroutineScope, String str, MutableState<Boolean> mutableState8, MutableState<Pair<Boolean, String>> mutableState9) {
            this.$proxy = proxyServer;
            this.$isNew = z;
            this.$onDismiss = function0;
            this.$name$delegate = mutableState;
            this.$kind$delegate = mutableState2;
            this.$host$delegate = mutableState3;
            this.$portText$delegate = mutableState4;
            this.$username$delegate = mutableState5;
            this.$password$delegate = mutableState6;
            this.$bypassText$delegate = mutableState7;
            this.$valid = z2;
            this.$scope = coroutineScope;
            this.$okFormat = str;
            this.$testing$delegate = mutableState8;
            this.$testResult$delegate = mutableState9;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Function0<ComposeUiNode> function2;
            final Function0<Unit> function3;
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C887@42591L21,887@42560L5164:NetworkSettingsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-149136217, $changed, -1, "com.openminis.app.ui.settings.ProxyEditorDialog.<anonymous> (NetworkSettingsScreen.kt:887)");
            }
            Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
            final ProxyServer proxyServer = this.$proxy;
            boolean z = this.$isNew;
            Function0<Unit> function4 = this.$onDismiss;
            final MutableState<String> mutableState = this.$name$delegate;
            final MutableState<String> mutableState2 = this.$kind$delegate;
            final MutableState<String> mutableState3 = this.$host$delegate;
            final MutableState<String> mutableState4 = this.$portText$delegate;
            final MutableState<String> mutableState5 = this.$username$delegate;
            final MutableState<String> mutableState6 = this.$password$delegate;
            final MutableState<String> mutableState7 = this.$bypassText$delegate;
            boolean z2 = this.$valid;
            final CoroutineScope coroutineScope = this.$scope;
            final String str = this.$okFormat;
            final MutableState<Boolean> mutableState8 = this.$testing$delegate;
            final MutableState<Pair<Boolean, String>> mutableState9 = this.$testResult$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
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
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1377156858, "C888@42729L13,888@42758L43,888@42683L119,889@42824L43,889@42891L10,889@42819L95,890@42931L500,900@43494L13,900@43523L45,900@43448L209,902@43724L47,903@43807L43,902@43674L268,905@43964L53,905@44041L10,905@43959L105,906@44131L17,906@44164L47,906@44081L131,907@44312L47,907@44279L17,907@44229L299,910@44550L45,910@44619L10,910@44545L97,911@44711L19,911@44659L174,913@44855L52,913@44931L10,914@44995L11,913@44850L174,915@45041L997,939@46500L16:NetworkSettingsScreen.kt#jsbuih");
            String strProxyEditorDialog$lambda$111 = NetworkSettingsScreenKt.ProxyEditorDialog$lambda$111(mutableState);
            $composer.startReplaceGroup(-182975289);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object value$iv2 = $composer.rememberedValue();
            if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$ProxyEditorDialog$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NetworkSettingsScreenKt.C19585.invoke$lambda$23$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
            }
            $composer.endReplaceGroup();
            DialogTextFieldKt.DialogTextField(strProxyEditorDialog$lambda$111, (Function1) value$iv2, null, StringResources_androidKt.stringResource(R.string.network_proxy_name, $composer, 0), false, false, false, false, 0, null, null, null, null, null, null, $composer, 48, 0, 32756);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.network_proxy_type, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 0, 65534);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
            int $changed$iv = 48;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv2 = (48 << 3) & 112;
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
            int i4 = 0;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i5 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1966492330, "C:NetworkSettingsScreen.kt#jsbuih");
            $composer.startReplaceGroup(1599132749);
            ComposerKt.sourceInformation($composer, "*892@43090L12,892@43104L287,892@43064L327");
            Iterator<String> it = ProxyServer.INSTANCE.getKINDS().iterator();
            while (it.hasNext()) {
                final String k = it.next();
                Iterator<String> it2 = it;
                $composer.startReplaceGroup(1599134949);
                ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(k);
                int $changed$iv2 = $changed$iv;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$ProxyEditorDialog$5$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkSettingsScreenKt.C19585.invoke$lambda$23$lambda$4$lambda$3$lambda$2(k, mutableState2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisTextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(190645058, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$ProxyEditorDialog$5$1$2$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope MinisTextButton, Composer $composer2, int $changed2) {
                        long onSurfaceVariant;
                        Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                        ComposerKt.sourceInformation($composer2, "C893@43134L231:NetworkSettingsScreen.kt#jsbuih");
                        if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(190645058, $changed2, -1, "com.openminis.app.ui.settings.ProxyEditorDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NetworkSettingsScreen.kt:893)");
                            }
                            String strKindLabel = ProxyServer.INSTANCE.kindLabel(k);
                            if (Intrinsics.areEqual(k, NetworkSettingsScreenKt.ProxyEditorDialog$lambda$114(mutableState2))) {
                                $composer2.startReplaceGroup(-866248449);
                                ComposerKt.sourceInformation($composer2, "895@43267L11");
                                onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
                            } else {
                                $composer2.startReplaceGroup(-866247192);
                                ComposerKt.sourceInformation($composer2, "895@43306L11");
                                onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                            }
                            $composer2.endReplaceGroup();
                            TextKt.m3225Text4IGK_g(strKindLabel, (Modifier) null, onSurfaceVariant, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                it = it2;
                $changed$iv = $changed$iv2;
                i4 = i4;
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            String strProxyEditorDialog$lambda$117 = NetworkSettingsScreenKt.ProxyEditorDialog$lambda$117(mutableState3);
            $composer.startReplaceGroup(-182950809);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$ProxyEditorDialog$5$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NetworkSettingsScreenKt.C19585.invoke$lambda$23$lambda$6$lambda$5(mutableState3, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv2 = value$iv3;
            }
            $composer.endReplaceGroup();
            DialogTextFieldKt.DialogTextField(strProxyEditorDialog$lambda$117, (Function1) it$iv2, null, StringResources_androidKt.stringResource(R.string.network_proxy_server, $composer, 0), false, false, false, false, 0, new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7625getUriPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), null, null, null, null, null, $composer, 805306416, 0, 32244);
            String strProxyEditorDialog$lambda$120 = NetworkSettingsScreenKt.ProxyEditorDialog$lambda$120(mutableState4);
            $composer.startReplaceGroup(-182943415);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv3 = $composer.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$ProxyEditorDialog$5$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NetworkSettingsScreenKt.C19585.invoke$lambda$23$lambda$8$lambda$7(mutableState4, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv3 = value$iv4;
            }
            $composer.endReplaceGroup();
            DialogTextFieldKt.DialogTextField(strProxyEditorDialog$lambda$120, (Function1) it$iv3, null, StringResources_androidKt.stringResource(R.string.network_proxy_port, $composer, 0), false, false, false, false, 0, new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7619getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), null, null, null, null, null, $composer, 805306416, 0, 32244);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.network_proxy_authentication, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 0, 65534);
            String strProxyEditorDialog$lambda$123 = NetworkSettingsScreenKt.ProxyEditorDialog$lambda$123(mutableState5);
            $composer.startReplaceGroup(-182930421);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv4 = $composer.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$ProxyEditorDialog$5$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NetworkSettingsScreenKt.C19585.invoke$lambda$23$lambda$10$lambda$9(mutableState5, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv4 = value$iv5;
            }
            $composer.endReplaceGroup();
            DialogTextFieldKt.DialogTextField(strProxyEditorDialog$lambda$123, (Function1) it$iv4, null, StringResources_androidKt.stringResource(R.string.network_proxy_username, $composer, 0), false, false, false, false, 0, null, null, null, null, null, null, $composer, 48, 0, 32756);
            String strProxyEditorDialog$lambda$126 = NetworkSettingsScreenKt.ProxyEditorDialog$lambda$126(mutableState6);
            String strStringResource = StringResources_androidKt.stringResource(R.string.network_proxy_password, $composer, 0);
            PasswordVisualTransformation passwordVisualTransformation = new PasswordVisualTransformation((char) 0, 1, null);
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7621getPasswordPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            $composer.startReplaceGroup(-182925685);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv5 = $composer.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$ProxyEditorDialog$5$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NetworkSettingsScreenKt.C19585.invoke$lambda$23$lambda$12$lambda$11(mutableState6, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv6);
                it$iv5 = value$iv6;
            }
            $composer.endReplaceGroup();
            DialogTextFieldKt.DialogTextField(strProxyEditorDialog$lambda$126, (Function1) it$iv5, null, strStringResource, false, false, false, false, 0, keyboardOptions, null, passwordVisualTransformation, null, null, null, $composer, 805306416, 0, 30196);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.network_proxy_bypass, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 0, 65534);
            String strProxyEditorDialog$lambda$129 = NetworkSettingsScreenKt.ProxyEditorDialog$lambda$129(mutableState7);
            $composer.startReplaceGroup(-182911859);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv6 = $composer.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$ProxyEditorDialog$5$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NetworkSettingsScreenKt.C19585.invoke$lambda$23$lambda$14$lambda$13(mutableState7, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv7);
                it$iv6 = value$iv7;
            }
            $composer.endReplaceGroup();
            DialogTextFieldKt.DialogTextField(strProxyEditorDialog$lambda$129, (Function1) it$iv6, null, "example.com, *.lan, 10.0.0.0/8", false, false, false, false, 4, null, null, null, null, null, null, $composer, 100863024, 0, 32468);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.network_proxy_bypass_footer, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv$iv = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor3;
                $composer.createNode(function2);
            } else {
                function2 = constructor3;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i7 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1964387647, "C916@45170L694,916@45115L804:NetworkSettingsScreen.kt#jsbuih");
            boolean z3 = z2 && !NetworkSettingsScreenKt.ProxyEditorDialog$lambda$132(mutableState8);
            $composer.startReplaceGroup(1599202191);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(proxyServer) | $composer.changedInstance(coroutineScope) | $composer.changed(str);
            Object it$iv7 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$ProxyEditorDialog$5$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NetworkSettingsScreenKt.C19585.invoke$lambda$23$lambda$17$lambda$16$lambda$15(coroutineScope, mutableState8, mutableState9, proxyServer, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState7, mutableState6, str);
                    }
                };
                $composer.updateRememberedValue(value$iv8);
                it$iv7 = value$iv8;
            }
            r13.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv7, null, z3, null, null, null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12041getLambda23$app_githubDebug(), r13, LZMA2Options.DICT_SIZE_MAX, 506);
            $composer.startReplaceGroup(1599226217);
            ComposerKt.sourceInformation($composer, "931@45953L67");
            if (NetworkSettingsScreenKt.ProxyEditorDialog$lambda$132(mutableState8)) {
                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer, 390, 26);
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Pair pairProxyEditorDialog$lambda$135 = NetworkSettingsScreenKt.ProxyEditorDialog$lambda$135(mutableState9);
            $composer.startReplaceGroup(-182868267);
            ComposerKt.sourceInformation($composer, "*934@46138L10,934@46106L162");
            if (pairProxyEditorDialog$lambda$135 != null) {
                boolean ok = ((Boolean) pairProxyEditorDialog$lambda$135.component1()).booleanValue();
                String msg = (String) pairProxyEditorDialog$lambda$135.component2();
                TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                $composer.startReplaceGroup(-182864411);
                ComposerKt.sourceInformation($composer, "935@46250L11");
                long jM9415getOk0d7_KjU = ok ? OmegaTokens.INSTANCE.m9415getOk0d7_KjU() : MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError();
                $composer.endReplaceGroup();
                TextKt.m3225Text4IGK_g(msg, (Modifier) null, jM9415getOk0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall, $composer, 0, 0, 65530);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer.endReplaceGroup();
            NetworkAlertEvent failure = (NetworkAlertEvent) ((Map) SnapshotStateKt.collectAsState(NetworkAlertCenter.INSTANCE.getFailing(), null, $composer, 0, 1).getValue()).get(new NetworkAlertEvent.Subject.Proxy(proxyServer.getId()));
            $composer.startReplaceGroup(-182851164);
            ComposerKt.sourceInformation($composer, "941@46699L16,942@46743L27,949@47133L106,950@47287L10,951@47355L11,948@47103L303");
            if (z || failure == null) {
                function3 = function4;
            } else {
                boolean inUse = NetworkHub.INSTANCE.proxyInUse(proxyServer.getId(), (NetworkSettings) SnapshotStateKt.collectAsState(NetworkHub.INSTANCE.getSettings(), null, $composer, 0, 1).getValue());
                NetworkAlertBannerKt.NetworkFailureNote(failure, null, $composer, 0, 2);
                $composer.startReplaceGroup(-182845027);
                ComposerKt.sourceInformation($composer, "944@46854L52,944@46828L232");
                if (inUse) {
                    $composer.startReplaceGroup(-182843250);
                    ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                    function3 = function4;
                    boolean invalid$iv3 = $composer.changedInstance(proxyServer) | $composer.changed(function3);
                    Object it$iv8 = $composer.rememberedValue();
                    if (invalid$iv3 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$ProxyEditorDialog$5$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NetworkSettingsScreenKt.C19585.invoke$lambda$23$lambda$20$lambda$19(proxyServer, function3);
                            }
                        };
                        $composer.updateRememberedValue(value$iv9);
                        it$iv8 = value$iv9;
                    }
                    $composer.endReplaceGroup();
                    MinisButtonKt.MinisTextButton((Function0) it$iv8, null, false, null, null, null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12042getLambda24$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                } else {
                    function3 = function4;
                }
                $composer.endReplaceGroup();
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(inUse ? R.string.network_stop_using_proxy_footer : R.string.network_proxy_not_in_use, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-182824249);
            ComposerKt.sourceInformation($composer, "955@47501L49,955@47475L217");
            if (!z) {
                $composer.startReplaceGroup(-182822549);
                ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
                boolean invalid$iv4 = $composer.changedInstance(proxyServer) | $composer.changed(function3);
                Object it$iv9 = $composer.rememberedValue();
                if (invalid$iv4 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$ProxyEditorDialog$5$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkSettingsScreenKt.C19585.invoke$lambda$23$lambda$22$lambda$21(proxyServer, function3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv10);
                    it$iv9 = value$iv10;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisTextButton((Function0) it$iv9, null, false, null, null, null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12043getLambda25$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$1$lambda$0(MutableState $name$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            NetworkSettingsScreenKt.ProxyEditorDialog$lambda$112($name$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$4$lambda$3$lambda$2(String $k, MutableState $kind$delegate) {
            NetworkSettingsScreenKt.ProxyEditorDialog$lambda$115($kind$delegate, $k);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$6$lambda$5(MutableState $host$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            NetworkSettingsScreenKt.ProxyEditorDialog$lambda$118($host$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$8$lambda$7(MutableState $portText$delegate, String it) throws IOException {
            Intrinsics.checkNotNullParameter(it, "it");
            String $this$filterTo$iv$iv = it;
            Appendable destination$iv$iv = new StringBuilder();
            int length = $this$filterTo$iv$iv.length();
            for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
                char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
                if (Character.isDigit(element$iv$iv)) {
                    destination$iv$iv.append(element$iv$iv);
                }
            }
            String $this$filter$iv = ((StringBuilder) destination$iv$iv).toString();
            NetworkSettingsScreenKt.ProxyEditorDialog$lambda$121($portText$delegate, StringsKt.take($this$filter$iv, 5));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$10$lambda$9(MutableState $username$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            NetworkSettingsScreenKt.ProxyEditorDialog$lambda$124($username$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$12$lambda$11(MutableState $password$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            NetworkSettingsScreenKt.ProxyEditorDialog$lambda$127($password$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$14$lambda$13(MutableState $bypassText$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            NetworkSettingsScreenKt.ProxyEditorDialog$lambda$130($bypassText$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$17$lambda$16$lambda$15(CoroutineScope $scope, MutableState $testing$delegate, MutableState $testResult$delegate, ProxyServer $proxy, MutableState $name$delegate, MutableState $kind$delegate, MutableState $host$delegate, MutableState $portText$delegate, MutableState $username$delegate, MutableState $bypassText$delegate, MutableState $password$delegate, String $okFormat) {
            NetworkSettingsScreenKt.ProxyEditorDialog$lambda$133($testing$delegate, true);
            NetworkSettingsScreenKt.ProxyEditorDialog$lambda$136($testResult$delegate, null);
            ProxyServer p = NetworkSettingsScreenKt.ProxyEditorDialog$edited($proxy, $name$delegate, $kind$delegate, $host$delegate, $portText$delegate, $username$delegate, $bypassText$delegate);
            String pw = NetworkSettingsScreenKt.ProxyEditorDialog$lambda$126($password$delegate);
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new NetworkSettingsScreenKt$ProxyEditorDialog$5$1$8$1$1$1(p, pw, $okFormat, $testResult$delegate, $testing$delegate, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$20$lambda$19(ProxyServer $proxy, Function0 $onDismiss) {
            NetworkHub.INSTANCE.stopUsingProxy($proxy.getId());
            $onDismiss.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$22$lambda$21(ProxyServer $proxy, Function0 $onDismiss) {
            NetworkHub.INSTANCE.deleteProxy($proxy.getId());
            $onDismiss.invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$ProxyEditorDialog$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C19562 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $bypassText$delegate;
        final /* synthetic */ MutableState<String> $host$delegate;
        final /* synthetic */ MutableState<String> $kind$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ MutableState<String> $password$delegate;
        final /* synthetic */ MutableState<String> $portText$delegate;
        final /* synthetic */ ProxyServer $proxy;
        final /* synthetic */ MutableState<String> $username$delegate;
        final /* synthetic */ boolean $valid;

        C19562(ProxyServer proxyServer, Function0<Unit> function0, boolean z, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7) {
            this.$proxy = proxyServer;
            this.$onDismiss = function0;
            this.$valid = z;
            this.$name$delegate = mutableState;
            this.$kind$delegate = mutableState2;
            this.$host$delegate = mutableState3;
            this.$portText$delegate = mutableState4;
            this.$username$delegate = mutableState5;
            this.$bypassText$delegate = mutableState6;
            this.$password$delegate = mutableState7;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 $onDismiss, ProxyServer $proxy, MutableState $name$delegate, MutableState $kind$delegate, MutableState $host$delegate, MutableState $portText$delegate, MutableState $username$delegate, MutableState $bypassText$delegate, MutableState $password$delegate) {
            NetworkHub.INSTANCE.saveProxy(NetworkSettingsScreenKt.ProxyEditorDialog$edited($proxy, $name$delegate, $kind$delegate, $host$delegate, $portText$delegate, $username$delegate, $bypassText$delegate), NetworkSettingsScreenKt.ProxyEditorDialog$lambda$126($password$delegate));
            $onDismiss.invoke();
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C962@47817L57,962@47774L177:NetworkSettingsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(25571042, $changed, -1, "com.openminis.app.ui.settings.ProxyEditorDialog.<anonymous> (NetworkSettingsScreen.kt:962)");
            }
            $composer.startReplaceGroup(-1719627916);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$proxy) | $composer.changed(this.$onDismiss);
            final Function0<Unit> function0 = this.$onDismiss;
            final ProxyServer proxyServer = this.$proxy;
            final MutableState<String> mutableState = this.$name$delegate;
            final MutableState<String> mutableState2 = this.$kind$delegate;
            final MutableState<String> mutableState3 = this.$host$delegate;
            final MutableState<String> mutableState4 = this.$portText$delegate;
            final MutableState<String> mutableState5 = this.$username$delegate;
            final MutableState<String> mutableState6 = this.$bypassText$delegate;
            final MutableState<String> mutableState7 = this.$password$delegate;
            Object value$iv = $composer.rememberedValue();
            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$ProxyEditorDialog$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NetworkSettingsScreenKt.C19562.invoke$lambda$1$lambda$0(function0, proxyServer, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) value$iv, null, this.$valid, null, null, null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12039getLambda21$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final void AuthKeyDialog(final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-732678785);
        ComposerKt.sourceInformation($composer3, "C(AuthKeyDialog)974@48186L31,986@48846L195,991@49067L110,978@48357L463,975@48222L962:NetworkSettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-732678785, $dirty2, -1, "com.openminis.app.ui.settings.AuthKeyDialog (NetworkSettingsScreen.kt:973)");
            }
            $composer3.startReplaceGroup(-1252874217);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState key$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(118751687, true, new C19531(function0, key$delegate), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(2047683913, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt.AuthKeyDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C992@49081L86:NetworkSettingsScreen.kt#jsbuih");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2047683913, $changed2, -1, "com.openminis.app.ui.settings.AuthKeyDialog.<anonymous> (NetworkSettingsScreen.kt:992)");
                    }
                    MinisButtonKt.MinisTextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12045getLambda27$app_githubDebug(), $composer4, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12046getLambda28$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-1501368692, true, new AnonymousClass3(key$delegate), $composer3, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, ($dirty2 & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NetworkSettingsScreenKt.AuthKeyDialog$lambda$144(function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AuthKeyDialog$lambda$142(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AuthKeyDialog$lambda$143(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$AuthKeyDialog$3, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $key$delegate;

        AnonymousClass3(MutableState<String> mutableState) {
            this.$key$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            ComposerKt.sourceInformation($composer, "C979@48371L439:NetworkSettingsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1501368692, $changed, -1, "com.openminis.app.ui.settings.AuthKeyDialog.<anonymous> (NetworkSettingsScreen.kt:979)");
            }
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
            final MutableState<String> mutableState = this.$key$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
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
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1957514031, "C980@48491L12,980@48446L163,982@48631L48,982@48703L10,983@48767L11,982@48626L170:NetworkSettingsScreen.kt#jsbuih");
            String strAuthKeyDialog$lambda$142 = NetworkSettingsScreenKt.AuthKeyDialog$lambda$142(mutableState);
            $composer.startReplaceGroup(-1876515934);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object value$iv = $composer.rememberedValue();
            if (value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$AuthKeyDialog$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NetworkSettingsScreenKt.AnonymousClass3.invoke$lambda$2$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            $composer.endReplaceGroup();
            DialogTextFieldKt.DialogTextField(strAuthKeyDialog$lambda$142, (Function1) value$iv, null, "tskey-auth-…", false, false, false, false, 0, null, null, new PasswordVisualTransformation((char) 0, 1, null), null, null, null, $composer, 3120, 0, 30708);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.network_auth_key_footer, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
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
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $key$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            NetworkSettingsScreenKt.AuthKeyDialog$lambda$143($key$delegate, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.NetworkSettingsScreenKt$AuthKeyDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C19531 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $key$delegate;
        final /* synthetic */ Function0<Unit> $onDismiss;

        C19531(Function0<Unit> function0, MutableState<String> mutableState) {
            this.$onDismiss = function0;
            this.$key$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 $onDismiss, MutableState $key$delegate) {
            NetworkHub.INSTANCE.login(NetworkSettingsScreenKt.AuthKeyDialog$lambda$142($key$delegate));
            $onDismiss.invoke();
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C987@48914L38,987@48860L171:NetworkSettingsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(118751687, $changed, -1, "com.openminis.app.ui.settings.AuthKeyDialog.<anonymous> (NetworkSettingsScreen.kt:987)");
            }
            boolean z = !StringsKt.isBlank(NetworkSettingsScreenKt.AuthKeyDialog$lambda$142(this.$key$delegate));
            $composer.startReplaceGroup(-373755619);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$onDismiss);
            final Function0<Unit> function0 = this.$onDismiss;
            final MutableState<String> mutableState = this.$key$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkSettingsScreenKt$AuthKeyDialog$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NetworkSettingsScreenKt.C19531.invoke$lambda$1$lambda$0(function0, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, z, null, null, null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12044getLambda26$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean openSignInPage(Context context, String url) {
        Uri uri = Uri.parse(url);
        String provider = CustomTabsClient.getPackageName(context, null);
        if (provider != null) {
            try {
                OAuthTabLauncher oAuthTabLauncher = OAuthTabLauncher.INSTANCE;
                Intrinsics.checkNotNull(uri);
                OAuthTabLauncher.launch$default(oAuthTabLauncher, context, uri, false, 4, null);
                AppLogger.INSTANCE.info(TailscaleLoginFlow.TAG, "[Net][TS] login: sign-in page opened in a Custom Tab (" + provider + ")");
                return true;
            } catch (ActivityNotFoundException e) {
            }
        }
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", uri));
            AppLogger.INSTANCE.info(TailscaleLoginFlow.TAG, "[Net][TS] login: no Custom Tabs provider, sign-in page opened with ACTION_VIEW");
            return true;
        } catch (ActivityNotFoundException e2) {
            return false;
        }
    }
}
