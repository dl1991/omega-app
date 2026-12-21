package com.openminis.app.ui.settings;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.ExtensionKt;
import androidx.compose.material.icons.outlined.LanguageKt;
import androidx.compose.material.icons.outlined.TerminalKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ModalBottomSheetProperties;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TabRowKt;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.core.content.FileProvider;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.browser.BrowserTabPoolRegistry;
import com.openminis.app.data.model.SubAgentLimits;
import com.openminis.app.data.repository.EnvVarRepository;
import com.openminis.app.data.repository.MCPRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.diagnostics.ResourceWatermark;
import com.openminis.app.mcp.oauth.MCPOAuthConfig;
import com.openminis.app.mcp.oauth.MCPOAuthController;
import com.openminis.app.mcp.oauth.MCPOAuthSignInLogic;
import com.openminis.app.mcp.oauth.MCPOAuthStore;
import com.openminis.app.mcp.oauth.McpDcrCache;
import com.openminis.app.mcp.oauth.McpDiscoveryException;
import com.openminis.app.mcp.oauth.McpOAuthSecrets;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.network.NetworkScope;
import com.openminis.app.ui.components.DialogTextFieldKt;
import com.openminis.app.ui.components.MinisButtonKt;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a/\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001aE\u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u000e\u001aE\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u000e\u001a\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0000\u001aM\u0010\u0017\u001a\u00020\u00012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u00192\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u001d2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u001e\u001a$\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u00192\u0006\u0010 \u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u001bH\u0000\u001a\u001b\u0010!\u001a\u00020\u00012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u0019H\u0003¢\u0006\u0002\u0010#\u001a#\u0010$\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010%\u001a\u0015\u0010&\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010'\u001a \u0010(\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u0012H\u0002\u001a&\u0010+\u001a\u00020\u00122\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010-2\u0006\u0010.\u001a\u00020\u0012H\u0002\u001a$\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120-2\u0006\u0010 \u001a\u00020\u00122\u0006\u00100\u001a\u000201H\u0002\"\u001b\u00102\u001a\u0002038@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b4\u00105¨\u00068²\u0006\u0010\u00109\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0019X\u008a\u0084\u0002²\u0006\n\u0010:\u001a\u00020;X\u008a\u008e\u0002²\u0006\f\u0010\n\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\f\u0010<\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\n\u0010=\u001a\u00020>X\u008a\u008e\u0002²\u0006\u0010\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\u0019X\u008a\u0084\u0002²\u0006\n\u0010A\u001a\u00020;X\u008a\u008e\u0002²\u0006\n\u0010B\u001a\u00020;X\u008a\u008e\u0002²\u0006\n\u0010C\u001a\u00020;X\u008a\u008e\u0002²\u0006\n\u0010D\u001a\u00020>X\u008a\u008e\u0002²\u0006\n\u0010E\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010F\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010G\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010H\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010I\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010J\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010K\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010L\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\f\u0010M\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\n\u0010N\u001a\u00020OX\u008a\u008e\u0002²\u0006\n\u0010P\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010Q\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010R\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010S\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010T\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010U\u001a\u00020;X\u008a\u008e\u0002²\u0006\n\u0010V\u001a\u00020;X\u008a\u008e\u0002²\u0006\f\u0010W\u001a\u0004\u0018\u00010XX\u008a\u008e\u0002²\u0006\f\u0010Y\u001a\u0004\u0018\u00010ZX\u008a\u008e\u0002²\u0006\n\u0010[\u001a\u00020;X\u008a\u008e\u0002²\u0006\n\u0010\\\u001a\u00020;X\u008a\u008e\u0002²\u0006\f\u0010]\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010^\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\n\u0010_\u001a\u00020;X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\f\u0010M\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002"}, d2 = {"MCPIntegrationsScreen", "", "mcpRepository", "Lcom/openminis/app/data/repository/MCPRepository;", "onBack", "Lkotlin/Function0;", "envVarRepository", "Lcom/openminis/app/data/repository/EnvVarRepository;", "(Lcom/openminis/app/data/repository/MCPRepository;Lkotlin/jvm/functions/Function0;Lcom/openminis/app/data/repository/EnvVarRepository;Landroidx/compose/runtime/Composer;II)V", "MCPAddSheet", "editServer", "Lcom/openminis/app/data/repository/MCPRepository$MCPServerConfig;", "onDismiss", "onRequestDelete", "(Lcom/openminis/app/data/repository/MCPRepository;Lcom/openminis/app/data/repository/EnvVarRepository;Lcom/openminis/app/data/repository/MCPRepository$MCPServerConfig;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "MCPFormTab", "onDone", "mcpDiscoveryMessage", "", "context", "Landroid/content/Context;", "e", "Lcom/openminis/app/mcp/oauth/McpDiscoveryException;", "MCPEnvVarPickerSheet", "keys", "", "disabledKeys", "", "onPick", "Lkotlin/Function1;", "(Ljava/util/List;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "disabledEnvRefs", "text", "DisabledEnvRefWarning", "names", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "MCPImportTab", "(Lcom/openminis/app/data/repository/MCPRepository;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FieldLabel", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "shareMcpServerJson", "serverId", "json", "mapToLines", "map", "", "joiner", "parseKeyValueLines", "sep", "", "mcpOAuthHttp", "Lokhttp3/OkHttpClient;", "getMcpOAuthHttp", "()Lokhttp3/OkHttpClient;", "mcpOAuthHttp$delegate", "Lkotlin/Lazy;", "app_githubDebug", "servers", "showAddSheet", "", "deleteId", "selectedTab", "", "appEnvEntries", "Lcom/openminis/app/data/repository/EnvVarRepository$EnvVarEntry;", "showEnvVarPicker", "showHeaderVarPicker", "showUrlVarPicker", "transport", "name", "note", "url", "headers", "command", "args", "env", "startupTimeout", "errorText", "authKind", "Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$AuthKind;", "oauthClientId", "oauthClientSecret", "oauthAuthEndpoint", "oauthTokenEndpoint", "oauthScopes", "oauthAuthorized", "oauthBusy", "browserOAuth", "Lcom/openminis/app/mcp/oauth/MCPOAuthConfig;", "signInPhase", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$SignInPhase;", "needsSignInAgain", "confirmResetSignIn", "discoveryNote", "manualFallbackNote", "showClearEnvConfirm"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class MCPIntegrationsScreenKt {
    private static final Lazy mcpOAuthHttp$delegate = LazyKt.lazy(new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda48
        public final Object invoke() {
            return MCPIntegrationsScreenKt.mcpOAuthHttp_delegate$lambda$249();
        }
    });

    /* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[MCPOAuthSignInLogic.AuthKind.values().length];
            try {
                iArr[MCPOAuthSignInLogic.AuthKind.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[MCPOAuthSignInLogic.AuthKind.BROWSER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[MCPOAuthSignInLogic.AuthKind.MANUAL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[MCPOAuthController.SignInPhase.values().length];
            try {
                iArr2[MCPOAuthController.SignInPhase.DISCOVERING.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[MCPOAuthController.SignInPhase.REGISTERING_AGAIN.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[MCPOAuthController.SignInPhase.WAITING_FOR_BROWSER.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[MCPOAuthController.SignInPhase.FINISHING.ordinal()] = 4;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[McpDiscoveryException.Kind.values().length];
            try {
                iArr3[McpDiscoveryException.Kind.DCR_UNSUPPORTED.ordinal()] = 1;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr3[McpDiscoveryException.Kind.NOT_PROTECTED.ordinal()] = 2;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr3[McpDiscoveryException.Kind.BAD_SERVER_URL.ordinal()] = 3;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr3[McpDiscoveryException.Kind.NO_AUTHORIZATION_SERVER.ordinal()] = 4;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr3[McpDiscoveryException.Kind.BAD_AUTHORIZATION_SERVER_URL.ordinal()] = 5;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr3[McpDiscoveryException.Kind.METADATA_INCOMPLETE.ordinal()] = 6;
            } catch (NoSuchFieldError e13) {
            }
            try {
                iArr3[McpDiscoveryException.Kind.METADATA_UNREADABLE.ordinal()] = 7;
            } catch (NoSuchFieldError e14) {
            }
            try {
                iArr3[McpDiscoveryException.Kind.NO_PKCE.ordinal()] = 8;
            } catch (NoSuchFieldError e15) {
            }
            try {
                iArr3[McpDiscoveryException.Kind.BAD_REGISTRATION_ENDPOINT.ordinal()] = 9;
            } catch (NoSuchFieldError e16) {
            }
            try {
                iArr3[McpDiscoveryException.Kind.REGISTRATION_REJECTED.ordinal()] = 10;
            } catch (NoSuchFieldError e17) {
            }
            try {
                iArr3[McpDiscoveryException.Kind.REGISTRATION_UNREADABLE.ordinal()] = 11;
            } catch (NoSuchFieldError e18) {
            }
            try {
                iArr3[McpDiscoveryException.Kind.HTTP_STATUS.ordinal()] = 12;
            } catch (NoSuchFieldError e19) {
            }
            try {
                iArr3[McpDiscoveryException.Kind.UNREADABLE.ordinal()] = 13;
            } catch (NoSuchFieldError e20) {
            }
            try {
                iArr3[McpDiscoveryException.Kind.NETWORK.ordinal()] = 14;
            } catch (NoSuchFieldError e21) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisabledEnvRefWarning$lambda$223(List list, int i, Composer composer, int i2) {
        DisabledEnvRefWarning(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisabledEnvRefWarning$lambda$226(List list, int i, Composer composer, int i2) {
        DisabledEnvRefWarning(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FieldLabel$lambda$241(String str, int i, Composer composer, int i2) {
        FieldLabel(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPAddSheet$lambda$26(MCPRepository mCPRepository, EnvVarRepository envVarRepository, MCPRepository.MCPServerConfig mCPServerConfig, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        MCPAddSheet(mCPRepository, envVarRepository, mCPServerConfig, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPEnvVarPickerSheet$lambda$220(List list, Set set, Function1 function1, Function0 function0, int i, int i2, Composer composer, int i3) {
        MCPEnvVarPickerSheet(list, set, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MCPFormTab$lambda$219(MCPRepository mCPRepository, EnvVarRepository envVarRepository, MCPRepository.MCPServerConfig mCPServerConfig, Function0 function0, Function0 function1, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        MCPFormTab(mCPRepository, envVarRepository, mCPServerConfig, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPImportTab$lambda$240(MCPRepository mCPRepository, Function0 function0, int i, Composer composer, int i2) {
        MCPImportTab(mCPRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPIntegrationsScreen$lambda$22(MCPRepository mCPRepository, Function0 function0, EnvVarRepository envVarRepository, int i, int i2, Composer composer, int i3) {
        MCPIntegrationsScreen(mCPRepository, function0, envVarRepository, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MCPIntegrationsScreen(final MCPRepository mcpRepository, final Function0<Unit> function0, EnvVarRepository envVarRepository, Composer $composer, final int $changed, final int i) {
        EnvVarRepository envVarRepository2;
        EnvVarRepository envVarRepository3;
        Composer $composer2;
        Composer $composer3;
        Intrinsics.checkNotNullParameter(mcpRepository, "mcpRepository");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer4 = $composer.startRestartGroup(-1726487257);
        ComposerKt.sourceInformation($composer4, "C(MCPIntegrationsScreen)P(1,2)77@3671L16,78@3725L7,85@4159L46,85@4138L67,89@4231L34,92@4440L65,93@4526L42,96@4608L34,98@4687L180,103@4875L2992,95@4574L3293,193@8682L19,196@8882L503,205@9415L120,194@8723L55,192@8638L908:MCPIntegrationsScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer4.changedInstance(mcpRepository) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer4.changedInstance(function0) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            envVarRepository2 = envVarRepository;
        } else if (($changed & 384) == 0) {
            envVarRepository2 = envVarRepository;
            $dirty |= $composer4.changedInstance(envVarRepository2) ? 256 : 128;
        } else {
            envVarRepository2 = envVarRepository;
        }
        if (($dirty & 147) == 146 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            $composer3 = $composer4;
            envVarRepository3 = envVarRepository2;
        } else {
            envVarRepository3 = i2 != 0 ? null : envVarRepository2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1726487257, $dirty, -1, "com.openminis.app.ui.settings.MCPIntegrationsScreen (MCPIntegrationsScreen.kt:76)");
            }
            final State servers$delegate = SnapshotStateKt.collectAsState(mcpRepository.getServers(), (CoroutineContext) null, $composer4, 0, 1);
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer4.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            Context screenContext = (Context) objConsume;
            Unit unit = Unit.INSTANCE;
            $composer4.startReplaceGroup(-1957518292);
            ComposerKt.sourceInformation($composer4, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            boolean invalid$iv = $composer4.changedInstance(mcpRepository);
            Object it$iv = $composer4.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new MCPIntegrationsScreenKt$MCPIntegrationsScreen$1$1(mcpRepository, null);
                $composer4.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer4.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) it$iv, $composer4, 6);
            $composer4.startReplaceGroup(-1957516000);
            ComposerKt.sourceInformation($composer4, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            Object it$iv2 = $composer4.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState showAddSheet$delegate = (MutableState) it$iv2;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-1957509281);
            ComposerKt.sourceInformation($composer4, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            Object it$iv3 = $composer4.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState editServer$delegate = (MutableState) it$iv3;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-1957506552);
            ComposerKt.sourceInformation($composer4, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            Object it$iv4 = $composer4.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableState mutableState = (MutableState) it$iv4;
            $composer4.endReplaceGroup();
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.mcp_title, $composer4, 0), function0, ComposableLambdaKt.rememberComposableLambda(990334063, true, new AnonymousClass2(showAddSheet$delegate), $composer4, 54), null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(934896005, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt.MCPIntegrationsScreen.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope $this$SettingsScaffold, Composer $composer5, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$SettingsScaffold, "$this$SettingsScaffold");
                    ComposerKt.sourceInformation($composer5, "C105@4923L44,106@4990L43,107@5045L2777,104@4885L2937,163@7831L30:MCPIntegrationsScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer5.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(934896005, $changed2, -1, "com.openminis.app.ui.settings.MCPIntegrationsScreen.<anonymous> (MCPIntegrationsScreen.kt:104)");
                        }
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.mcp_section_servers, $composer5, 0), StringResources_androidKt.stringResource(R.string.mcp_section_footer, $composer5, 0), null, ComposableLambdaKt.rememberComposableLambda(-1863743767, true, new AnonymousClass1(servers$delegate, editServer$delegate, mcpRepository), $composer5, 54), $composer5, 3072, 4);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), $composer5, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer5.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPIntegrationsScreen$3$1, reason: invalid class name */
                /* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<MCPRepository.MCPServerConfig> $editServer$delegate;
                    final /* synthetic */ MCPRepository $mcpRepository;
                    final /* synthetic */ State<List<MCPRepository.MCPServerConfig>> $servers$delegate;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(State<? extends List<MCPRepository.MCPServerConfig>> state, MutableState<MCPRepository.MCPServerConfig> mutableState, MCPRepository mCPRepository) {
                        this.$servers$delegate = state;
                        this.$editServer$delegate = mutableState;
                        this.$mcpRepository = mCPRepository;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r12v0 */
                    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r12v3 */
                    /* JADX WARN: Type inference failed for: r26v0 */
                    /* JADX WARN: Type inference failed for: r26v1 */
                    /* JADX WARN: Type inference failed for: r26v2 */
                    /* JADX WARN: Type inference failed for: r28v1 */
                    /* JADX WARN: Type inference failed for: r28v2 */
                    /* JADX WARN: Type inference failed for: r5v0 */
                    /* JADX WARN: Type inference failed for: r5v1 */
                    /* JADX WARN: Type inference failed for: r5v5 */
                    /* JADX WARN: Type inference failed for: r8v1, types: [boolean] */
                    public final void invoke(ColumnScope columnScope, Composer composer, int i) {
                        Composer composer2 = composer;
                        Intrinsics.checkNotNullParameter(columnScope, "$this$SettingsSection");
                        ComposerKt.sourceInformation(composer2, "C:MCPIntegrationsScreen.kt#jsbuih");
                        if ((i & 17) != 16 || !composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1863743767, i, -1, "com.openminis.app.ui.settings.MCPIntegrationsScreen.<anonymous>.<anonymous> (MCPIntegrationsScreen.kt:108)");
                            }
                            String str = null;
                            ?? r12 = 1;
                            if (MCPIntegrationsScreenKt.MCPIntegrationsScreen$lambda$0(this.$servers$delegate).isEmpty()) {
                                composer2.startReplaceGroup(1429163976);
                                ComposerKt.sourceInformation(composer2, "109@5100L1150");
                                Modifier modifier = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(24));
                                Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                                Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, centerHorizontally, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifier);
                                Function0 constructor = ComposeUiNode.Companion.getConstructor();
                                int i2 = ((((438 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(composer.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer.startReusableNode();
                                if (composer.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer.useNode();
                                }
                                Composer composer3 = Updater.constructor-impl(composer);
                                Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl(composer3, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode))) {
                                    composer3.updateRememberedValue(Integer.valueOf(iHashCode));
                                    composer3.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
                                }
                                Updater.set-impl(composer3, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                                int i3 = (i2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                                int i4 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer, -838804686, "C120@5651L11,116@5442L279,123@5772L40,124@5860L10,125@5929L11,122@5742L231,128@6024L41,129@6113L10,130@6181L11,127@5994L238:MCPIntegrationsScreen.kt#jsbuih");
                                IconKt.Icon-ww6aTOc(ExtensionKt.getExtension(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null), composer, 432, 0);
                                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_empty_title, composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), composer, 0, 0, 65530);
                                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_empty_action, composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                composer.endReplaceGroup();
                            } else {
                                ?? r5 = false;
                                composer2.startReplaceGroup(1430353632);
                                ComposerKt.sourceInformation(composer2, "*143@6912L23,144@6972L785,136@6463L1317");
                                List listMCPIntegrationsScreen$lambda$0 = MCPIntegrationsScreenKt.MCPIntegrationsScreen$lambda$0(this.$servers$delegate);
                                State<List<MCPRepository.MCPServerConfig>> state = this.$servers$delegate;
                                final MutableState<MCPRepository.MCPServerConfig> mutableState = this.$editServer$delegate;
                                MCPRepository mCPRepository = this.$mcpRepository;
                                int i5 = 0;
                                for (Object obj : listMCPIntegrationsScreen$lambda$0) {
                                    int i6 = i5 + 1;
                                    if (i5 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    final MCPRepository.MCPServerConfig mCPServerConfig = (MCPRepository.MCPServerConfig) obj;
                                    int i7 = i5;
                                    ImageVector terminal = mCPServerConfig.isStdio() ? TerminalKt.getTerminal(Icons.Outlined.INSTANCE) : LanguageKt.getLanguage(Icons.Outlined.INSTANCE);
                                    String id = mCPServerConfig.getId();
                                    String transportSummary = mCPServerConfig.getTransportSummary();
                                    String str2 = !StringsKt.isBlank(transportSummary) ? transportSummary : str;
                                    ?? r26 = i7 < MCPIntegrationsScreenKt.MCPIntegrationsScreen$lambda$0(state).size() - r12 ? r12 : r5;
                                    composer2.startReplaceGroup(804272050);
                                    ComposerKt.sourceInformation(composer2, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
                                    boolean zChangedInstance = composer2.changedInstance(mCPServerConfig);
                                    Object objRememberedValue = composer.rememberedValue();
                                    if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                                        Function0 function0 = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPIntegrationsScreen$3$1$$ExternalSyntheticLambda0
                                            public final Object invoke() {
                                                return MCPIntegrationsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$4$lambda$3$lambda$2(mCPServerConfig, mutableState);
                                            }
                                        };
                                        composer.updateRememberedValue(function0);
                                        objRememberedValue = function0;
                                    }
                                    Function0 function1 = (Function0) objRememberedValue;
                                    composer.endReplaceGroup();
                                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(117840193, (boolean) r12, new MCPIntegrationsScreenKt$MCPIntegrationsScreen$3$1$2$3(terminal, mCPServerConfig, mCPRepository), composer2, 54);
                                    composer2 = composer;
                                    SettingsComponentsKt.m682SettingsRowGQfvpZY(id, str2, null, 0L, function1, true, r26, 0L, function2RememberComposableLambda, 0.0f, null, composer2, 100859904, 0, 1676);
                                    i5 = i6;
                                    state = state;
                                    r12 = r12 == true ? 1 : 0;
                                    mCPRepository = mCPRepository;
                                    r5 = false;
                                    str = null;
                                    mutableState = mutableState;
                                }
                                composer.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3$lambda$2(MCPRepository.MCPServerConfig $server, MutableState $editServer$delegate) {
                        MCPIntegrationsScreenKt.MCPIntegrationsScreen$lambda$7($editServer$delegate, $server);
                        return Unit.INSTANCE;
                    }
                }
            }, $composer4, 54), $composer4, ($dirty & 112) | 100663680, 248);
            $composer4.startReplaceGroup(-1957399227);
            ComposerKt.sourceInformation($composer4, "171@8061L24,172@8117L2,167@7901L229");
            if (MCPIntegrationsScreen$lambda$3(showAddSheet$delegate)) {
                $composer4.startReplaceGroup(-1957393450);
                ComposerKt.sourceInformation($composer4, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
                Object it$iv5 = $composer4.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return MCPIntegrationsScreenKt.MCPIntegrationsScreen$lambda$12$lambda$11(showAddSheet$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv5);
                    it$iv5 = value$iv5;
                }
                Function0 function1 = (Function0) it$iv5;
                $composer4.endReplaceGroup();
                $composer4.startReplaceGroup(-1957391680);
                ComposerKt.sourceInformation($composer4, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
                Object it$iv6 = $composer4.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda11
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer4.updateRememberedValue(value$iv6);
                    it$iv6 = value$iv6;
                }
                $composer4.endReplaceGroup();
                $composer2 = $composer4;
                MCPAddSheet(mcpRepository, envVarRepository3, null, function1, (Function0) it$iv6, $composer2, ($dirty & 14) | 28032 | (($dirty >> 3) & 112));
            } else {
                $composer2 = $composer4;
            }
            $composer2.endReplaceGroup();
            final MCPRepository.MCPServerConfig server = MCPIntegrationsScreen$lambda$6(editServer$delegate);
            $composer2.startReplaceGroup(-1957387724);
            ComposerKt.sourceInformation($composer2, "*182@8416L21,183@8469L86,178@8254L312");
            if (server != null) {
                $composer2.startReplaceGroup(1150205234);
                ComposerKt.sourceInformation($composer2, (String) r2);
                Composer $this$cache$iv = $composer2;
                Object it$iv7 = $this$cache$iv.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda22
                        public final Object invoke() {
                            return MCPIntegrationsScreenKt.MCPIntegrationsScreen$lambda$19$lambda$16$lambda$15(editServer$delegate);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv7);
                    it$iv7 = value$iv7;
                }
                Function0 function2 = (Function0) it$iv7;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1150206995);
                ComposerKt.sourceInformation($composer2, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer2.changedInstance(server);
                Composer $this$cache$iv2 = $composer2;
                Object it$iv8 = $this$cache$iv2.rememberedValue();
                if (invalid$iv2 || it$iv8 == Composer.Companion.getEmpty()) {
                    Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda33
                        public final Object invoke() {
                            return MCPIntegrationsScreenKt.MCPIntegrationsScreen$lambda$19$lambda$18$lambda$17(server, editServer$delegate, mutableState);
                        }
                    };
                    $this$cache$iv2.updateRememberedValue(value$iv8);
                    it$iv8 = value$iv8;
                }
                $composer2.endReplaceGroup();
                MCPAddSheet(mcpRepository, envVarRepository3, server, function2, (Function0) it$iv8, $composer2, ($dirty & 14) | 3072 | (($dirty >> 3) & 112));
                Unit unit2 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            if (MCPIntegrationsScreen$lambda$9(mutableState) != null) {
                final String id = MCPIntegrationsScreen$lambda$9(mutableState);
                Intrinsics.checkNotNull(id);
                $composer2.startReplaceGroup(-1957373583);
                ComposerKt.sourceInformation($composer2, (String) r2);
                Composer $this$cache$iv3 = $composer2;
                Object it$iv9 = $this$cache$iv3.rememberedValue();
                if (it$iv9 == Composer.Companion.getEmpty()) {
                    Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda44
                        public final Object invoke() {
                            return MCPIntegrationsScreenKt.MCPIntegrationsScreen$lambda$21$lambda$20(mutableState);
                        }
                    };
                    $this$cache$iv3.updateRememberedValue(value$iv9);
                    it$iv9 = value$iv9;
                }
                $composer2.endReplaceGroup();
                $composer3 = $composer2;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv9, ComposableLambdaKt.rememberComposableLambda(529387825, true, new AnonymousClass8(mcpRepository, id, screenContext, mutableState), $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1038166639, true, new AnonymousClass9(mutableState), $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(1546945453, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt.MCPIntegrationsScreen.10
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer5, int $changed2) {
                        ComposerKt.sourceInformation($composer5, "C194@8730L45,194@8725L51:MCPIntegrationsScreen.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer5.getSkipping()) {
                            $composer5.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1546945453, $changed2, -1, "com.openminis.app.ui.settings.MCPIntegrationsScreen.<anonymous> (MCPIntegrationsScreen.kt:194)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_delete_title, new Object[]{id}, $composer5, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), ComposableSingletons$MCPIntegrationsScreenKt.INSTANCE.m247getLambda4$app_githubDebug(), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer3, 1772598, 0, 16276);
            } else {
                $composer3 = $composer2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final EnvVarRepository envVarRepository4 = envVarRepository3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda49
                public final Object invoke(Object obj, Object obj2) {
                    return MCPIntegrationsScreenKt.MCPIntegrationsScreen$lambda$22(mcpRepository, function0, envVarRepository4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<MCPRepository.MCPServerConfig> MCPIntegrationsScreen$lambda$0(State<? extends List<MCPRepository.MCPServerConfig>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final boolean MCPIntegrationsScreen$lambda$3(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MCPIntegrationsScreen$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final MCPRepository.MCPServerConfig MCPIntegrationsScreen$lambda$6(MutableState<MCPRepository.MCPServerConfig> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (MCPRepository.MCPServerConfig) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MCPIntegrationsScreen$lambda$7(MutableState<MCPRepository.MCPServerConfig> mutableState, MCPRepository.MCPServerConfig mCPServerConfig) {
        mutableState.setValue(mCPServerConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MCPIntegrationsScreen$lambda$10(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    private static final String MCPIntegrationsScreen$lambda$9(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPIntegrationsScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showAddSheet$delegate;

        AnonymousClass2(MutableState<Boolean> mutableState) {
            this.$showAddSheet$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showAddSheet$delegate) {
            MCPIntegrationsScreenKt.MCPIntegrationsScreen$lambda$4($showAddSheet$delegate, true);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C99@4722L23,99@4701L156:MCPIntegrationsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(990334063, $changed, -1, "com.openminis.app.ui.settings.MCPIntegrationsScreen.<anonymous> (MCPIntegrationsScreen.kt:99)");
            }
            $composer.startReplaceGroup(1150087028);
            ComposerKt.sourceInformation($composer, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showAddSheet$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPIntegrationsScreen$2$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return MCPIntegrationsScreenKt.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            IconButtonKt.IconButton((Function0) it$iv, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$MCPIntegrationsScreenKt.INSTANCE.m223getLambda1$app_githubDebug(), $composer, 196614, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPIntegrationsScreen$lambda$12$lambda$11(MutableState $showAddSheet$delegate) {
        MCPIntegrationsScreen$lambda$4($showAddSheet$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPIntegrationsScreen$lambda$19$lambda$16$lambda$15(MutableState $editServer$delegate) {
        $editServer$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPIntegrationsScreen$lambda$19$lambda$18$lambda$17(MCPRepository.MCPServerConfig $server, MutableState $editServer$delegate, MutableState $deleteId$delegate) {
        $editServer$delegate.setValue(null);
        $deleteId$delegate.setValue($server.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPIntegrationsScreen$lambda$21$lambda$20(MutableState $deleteId$delegate) {
        $deleteId$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPIntegrationsScreen$8, reason: invalid class name */
    /* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $deleteId$delegate;
        final /* synthetic */ String $id;
        final /* synthetic */ MCPRepository $mcpRepository;
        final /* synthetic */ Context $screenContext;

        AnonymousClass8(MCPRepository mCPRepository, String str, Context context, MutableState<String> mutableState) {
            this.$mcpRepository = mCPRepository;
            this.$id = str;
            this.$screenContext = context;
            this.$deleteId$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C197@8926L361,197@8900L471:MCPIntegrationsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(529387825, $changed, -1, "com.openminis.app.ui.settings.MCPIntegrationsScreen.<anonymous> (MCPIntegrationsScreen.kt:197)");
            }
            $composer.startReplaceGroup(1150221894);
            ComposerKt.sourceInformation($composer, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$mcpRepository) | $composer.changed(this.$id) | $composer.changedInstance(this.$screenContext);
            final MCPRepository mCPRepository = this.$mcpRepository;
            final String str = this.$id;
            final Context context = this.$screenContext;
            final MutableState<String> mutableState = this.$deleteId$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPIntegrationsScreen$8$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return MCPIntegrationsScreenKt.AnonymousClass8.invoke$lambda$1$lambda$0(mCPRepository, str, context, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$MCPIntegrationsScreenKt.INSTANCE.m234getLambda2$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MCPRepository $mcpRepository, String $id, Context $screenContext, MutableState $deleteId$delegate) {
            $mcpRepository.delete($id);
            new MCPOAuthController($screenContext, (McpOAuthSecrets) null, (McpDcrCache) null, MCPIntegrationsScreenKt.getMcpOAuthHttp(), (File) null, (Function1) null, (Function1) null, 0L, (Function1) null, 502, (DefaultConstructorMarker) null).purge($id);
            MCPIntegrationsScreenKt.MCPIntegrationsScreen$lambda$10($deleteId$delegate, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPIntegrationsScreen$9, reason: invalid class name */
    /* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass9 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $deleteId$delegate;

        AnonymousClass9(MutableState<String> mutableState) {
            this.$deleteId$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $deleteId$delegate) {
            MCPIntegrationsScreenKt.MCPIntegrationsScreen$lambda$10($deleteId$delegate, null);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C206@9459L19,206@9433L88:MCPIntegrationsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1038166639, $changed, -1, "com.openminis.app.ui.settings.MCPIntegrationsScreen.<anonymous> (MCPIntegrationsScreen.kt:206)");
            }
            $composer.startReplaceGroup(1150238608);
            ComposerKt.sourceInformation($composer, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            final MutableState<String> mutableState = this.$deleteId$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPIntegrationsScreen$9$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return MCPIntegrationsScreenKt.AnonymousClass9.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$MCPIntegrationsScreenKt.INSTANCE.m245getLambda3$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final void MCPAddSheet(final MCPRepository mcpRepository, final EnvVarRepository envVarRepository, final MCPRepository.MCPServerConfig editServer, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-592746077);
        ComposerKt.sourceInformation($composer3, "C(MCPAddSheet)P(2,1)231@10385L59,232@10468L33,235@10615L1900,235@10543L1972:MCPIntegrationsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(mcpRepository) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(envVarRepository) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(editServer) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 16384 : ResourceWatermark.TASK_SCAN_CAP;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) != 9362 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-592746077, $dirty2, -1, "com.openminis.app.ui.settings.MCPAddSheet (MCPIntegrationsScreen.kt:227)");
            }
            SheetState sheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, (Function1) null, $composer3, 6, 2);
            $composer3.startReplaceGroup(-529365358);
            ComposerKt.sourceInformation($composer3, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableIntState selectedTab$delegate = (MutableIntState) it$iv;
            $composer3.endReplaceGroup();
            final boolean isEdit = editServer != null;
            $composer2 = $composer3;
            ModalBottomSheetKt.ModalBottomSheet-dYc4hso(function0, (Modifier) null, sheetState, 0.0f, (Shape) null, 0L, 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(-1546748608, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt.MCPAddSheet.1
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void invoke(ColumnScope $this$ModalBottomSheet, Composer $composer4, int $changed2) throws NoWhenBranchMatchedException {
                    Function0 factory$iv$iv$iv;
                    Composer $composer5;
                    Intrinsics.checkNotNullParameter($this$ModalBottomSheet, "$this$ModalBottomSheet");
                    ComposerKt.sourceInformation($composer4, "C243@11049L21,240@10945L1564:MCPIntegrationsScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1546748608, $changed2, -1, "com.openminis.app.ui.settings.MCPAddSheet.<anonymous> (MCPIntegrationsScreen.kt:240)");
                        }
                        Modifier modifier$iv = WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.imePadding(PaddingKt.padding-qDBjuR0$default(PaddingKt.padding-VpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer4, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(8)), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(32), 7, (Object) null)));
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
                        boolean z = isEdit;
                        MCPRepository mCPRepository = mcpRepository;
                        EnvVarRepository envVarRepository2 = envVarRepository;
                        MCPRepository.MCPServerConfig mCPServerConfig = editServer;
                        Function0<Unit> function2 = function0;
                        Function0<Unit> function3 = function1;
                        MutableIntState mutableIntState = selectedTab$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                        Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            factory$iv$iv$iv = factory$iv$iv$iv2;
                            $composer4.createNode(factory$iv$iv$iv);
                        } else {
                            factory$iv$iv$iv = factory$iv$iv$iv2;
                            $composer4.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i2 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1168197063, "C251@11356L67,252@11463L10,250@11334L166:MCPIntegrationsScreen.kt#jsbuih");
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(z ? R.string.mcp_edit : R.string.mcp_add, $composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getTitleMedium(), $composer4, 0, 0, 65534);
                        $composer4.startReplaceGroup(-100858432);
                        ComposerKt.sourceInformation($composer4, "256@11584L445,256@11545L484");
                        if (!z) {
                            TabRowKt.TabRow-pAZo6Ak(MCPIntegrationsScreenKt.MCPAddSheet$lambda$24(mutableIntState), (Modifier) null, 0L, 0L, (Function3) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(-1693608585, true, new MCPIntegrationsScreenKt$MCPAddSheet$1$1$1(mutableIntState), $composer4, 54), $composer4, 1572864, 62);
                        }
                        $composer4.endReplaceGroup();
                        if (z || MCPIntegrationsScreenKt.MCPAddSheet$lambda$24(mutableIntState) == 0) {
                            $composer4.startReplaceGroup(1168919486);
                            ComposerKt.sourceInformation($composer4, "267@12107L277");
                            $composer5 = $composer4;
                            MCPIntegrationsScreenKt.MCPFormTab(mCPRepository, envVarRepository2, mCPServerConfig, function2, function3, $composer4, 0);
                            $composer5.endReplaceGroup();
                        } else {
                            $composer4.startReplaceGroup(1169225332);
                            ComposerKt.sourceInformation($composer4, "275@12422L63");
                            MCPIntegrationsScreenKt.MCPImportTab(mCPRepository, function2, $composer4, 0);
                            $composer4.endReplaceGroup();
                            $composer5 = $composer4;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer5);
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
            }, $composer3, 54), $composer2, ($dirty2 >> 9) & 14, 384, 4090);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda39
                public final Object invoke(Object obj, Object obj2) {
                    return MCPIntegrationsScreenKt.MCPAddSheet$lambda$26(mcpRepository, envVarRepository, editServer, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MCPAddSheet$lambda$24(MutableIntState $selectedTab$delegate) {
        IntState $this$getValue$iv = (IntState) $selectedTab$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Failed to apply debug info
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v3 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyDebugInfo(TypeUpdate.java:77)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:137)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:133)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.searchAndApplyVarDebugInfo(DebugInfoApplyVisitor.java:79)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.lambda$applyDebugInfo$0(DebugInfoApplyVisitor.java:68)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:68)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.visit(DebugInfoApplyVisitor.java:55)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v9 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v27 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void MCPFormTab(com.openminis.app.data.repository.MCPRepository r191, com.openminis.app.data.repository.EnvVarRepository r192, com.openminis.app.data.repository.MCPRepository.MCPServerConfig r193, kotlin.jvm.functions.Function0<kotlin.Unit> r194, kotlin.jvm.functions.Function0<kotlin.Unit> r195, androidx.compose.runtime.Composer r196, int r197) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 12992
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.settings.MCPIntegrationsScreenKt.MCPFormTab(com.openminis.app.data.repository.MCPRepository, com.openminis.app.data.repository.EnvVarRepository, com.openminis.app.data.repository.MCPRepository$MCPServerConfig, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    private static final List<EnvVarRepository.EnvVarEntry> MCPFormTab$lambda$28(State<? extends List<EnvVarRepository.EnvVarEntry>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final boolean MCPFormTab$lambda$35(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void MCPFormTab$lambda$36(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean MCPFormTab$lambda$38(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void MCPFormTab$lambda$39(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean MCPFormTab$lambda$41(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void MCPFormTab$lambda$42(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MCPFormTab$lambda$44(MutableIntState $transport$delegate) {
        IntState $this$getValue$iv = (IntState) $transport$delegate;
        return $this$getValue$iv.getIntValue();
    }

    private static final String MCPFormTab$lambda$47(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String MCPFormTab$lambda$50(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MCPFormTab$lambda$53(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String MCPFormTab$lambda$56(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String MCPFormTab$lambda$59(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String MCPFormTab$lambda$62(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MCPFormTab$lambda$65(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MCPFormTab$lambda$66(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    private static final String MCPFormTab$lambda$68(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String MCPFormTab$lambda$71(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final MCPOAuthSignInLogic.AuthKind MCPFormTab$lambda$75(MutableState<MCPOAuthSignInLogic.AuthKind> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (MCPOAuthSignInLogic.AuthKind) $this$getValue$iv.getValue();
    }

    private static final String MCPFormTab$lambda$79(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String MCPFormTab$lambda$84(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String MCPFormTab$lambda$87(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String MCPFormTab$lambda$90(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String MCPFormTab$lambda$93(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MCPFormTab$lambda$97(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MCPFormTab$lambda$98(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean MCPFormTab$lambda$100(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MCPFormTab$lambda$101(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final MCPOAuthConfig MCPFormTab$lambda$104(MutableState<MCPOAuthConfig> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (MCPOAuthConfig) $this$getValue$iv.getValue();
    }

    private static final MCPOAuthController.SignInPhase MCPFormTab$lambda$107(MutableState<MCPOAuthController.SignInPhase> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (MCPOAuthController.SignInPhase) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MCPFormTab$lambda$110(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MCPFormTab$lambda$111(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean MCPFormTab$lambda$113(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MCPFormTab$lambda$114(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final String MCPFormTab$lambda$116(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String MCPFormTab$lambda$119(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final MCPOAuthConfig MCPFormTab$currentOAuthConfig(MCPOAuthConfig manualOAuth, MutableState<MCPOAuthSignInLogic.AuthKind> mutableState, MutableState<MCPOAuthConfig> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[MCPFormTab$lambda$75(mutableState).ordinal()]) {
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                return null;
            case 2:
                return MCPOAuthSignInLogic.INSTANCE.browserBlock(MCPFormTab$lambda$104(mutableState2));
            case LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD /* 3 */:
                String string = StringsKt.trim(MCPFormTab$lambda$79(mutableState3)).toString();
                String string2 = StringsKt.trim(MCPFormTab$lambda$87(mutableState4)).toString();
                String string3 = StringsKt.trim(MCPFormTab$lambda$90(mutableState5)).toString();
                String string4 = StringsKt.trim(MCPFormTab$lambda$93(mutableState6)).toString();
                if (StringsKt.isBlank(string4)) {
                    string4 = null;
                }
                MCPOAuthConfig it = new MCPOAuthConfig((String) null, string, string2, string3, string4, manualOAuth != null ? manualOAuth.getRedirectUri() : null, 1, (DefaultConstructorMarker) null);
                if (it.isConfigured()) {
                    return it;
                }
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MCPFormTab$persistUrlEntry(MCPRepository $mcpRepository, MCPRepository.MCPServerConfig $editServer, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MCPOAuthConfig oauth) {
        String string = StringsKt.trim(MCPFormTab$lambda$47(mutableState)).toString();
        String string2 = StringsKt.trim(MCPFormTab$lambda$50(mutableState2)).toString();
        if (StringsKt.isBlank(string2)) {
            string2 = null;
        }
        $mcpRepository.add(new MCPRepository.MCPServerConfig(string, string2, $editServer != null ? $editServer.getEnabled() : true, StringsKt.trim(MCPFormTab$lambda$53(mutableState3)).toString(), parseKeyValueLines(MCPFormTab$lambda$56(mutableState4), ':'), (String) null, (List) null, (Map) null, (Integer) null, oauth, $editServer != null ? $editServer.getCreatedAt() : System.currentTimeMillis(), 480, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void MCPFormTab$showNotSignedIn(Context context, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MCPOAuthController.Result result, boolean browser) throws NoWhenBranchMatchedException {
        if (!Intrinsics.areEqual(result, MCPOAuthController.Result.Success.INSTANCE)) {
            if (!Intrinsics.areEqual(result, MCPOAuthController.Result.Cancelled.INSTANCE)) {
                if (!Intrinsics.areEqual(result, MCPOAuthController.Result.Denied.INSTANCE)) {
                    if (!Intrinsics.areEqual(result, MCPOAuthController.Result.TimedOut.INSTANCE)) {
                        if (Intrinsics.areEqual(result, MCPOAuthController.Result.GrantRejected.INSTANCE)) {
                            MCPFormTab$lambda$111(mutableState2, true);
                            mutableState3.setValue(context.getString(R.string.mcp_signin_grant_rejected));
                            return;
                        } else {
                            if (!Intrinsics.areEqual(result, MCPOAuthController.Result.ClientRejected.INSTANCE)) {
                                if (!(result instanceof MCPOAuthController.Result.Failed)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                mutableState3.setValue(((MCPOAuthController.Result.Failed) result).getMessage());
                                return;
                            }
                            mutableState3.setValue(context.getString(browser ? R.string.mcp_signin_registration_rejected : R.string.mcp_signin_client_rejected));
                            return;
                        }
                    }
                    mutableState.setValue(context.getString(R.string.mcp_signin_timed_out));
                    return;
                }
                mutableState.setValue(context.getString(R.string.mcp_signin_denied));
                return;
            }
            mutableState.setValue(context.getString(R.string.mcp_signin_not_completed));
        }
    }

    private static final void MCPFormTab$runBrowserSignIn(Context context, CoroutineScope oauthScope, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, MCPOAuthController oauthController, MutableState<MCPOAuthConfig> mutableState7, MCPRepository $mcpRepository, MCPRepository.MCPServerConfig $editServer, MutableState<String> mutableState8, MutableState<String> mutableState9, MutableState<MCPOAuthController.SignInPhase> mutableState10, MutableState<Boolean> mutableState11, MutableState<MCPOAuthSignInLogic.AuthKind> mutableState12, MutableState<Boolean> mutableState13) {
        mutableState.setValue(null);
        mutableState2.setValue(null);
        mutableState3.setValue(null);
        String sid = StringsKt.trim(MCPFormTab$lambda$47(mutableState4)).toString();
        String serverUrl = StringsKt.trim(MCPFormTab$lambda$53(mutableState5)).toString();
        if (!(sid.length() == 0)) {
            if (!(serverUrl.length() == 0)) {
                MCPFormTab$lambda$101(mutableState6, true);
                BuildersKt.launch$default(oauthScope, (CoroutineContext) null, (CoroutineStart) null, new MCPIntegrationsScreenKt$MCPFormTab$runBrowserSignIn$1(oauthController, sid, serverUrl, context, mutableState7, $mcpRepository, $editServer, mutableState4, mutableState8, mutableState5, mutableState9, oauthScope, mutableState10, mutableState11, mutableState12, mutableState3, mutableState, mutableState2, mutableState6, mutableState13, null), 3, (Object) null);
                return;
            }
        }
        mutableState.setValue(context.getString(R.string.mcp_signin_need_name_url));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MCPFormTab$resetBrowserSignIn(MCPOAuthController oauthController, Context context, boolean isEdit, MCPRepository $mcpRepository, MutableState<String> mutableState, MutableState<MCPOAuthConfig> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, MCPRepository.MCPServerConfig $editServer, MutableState<String> mutableState7, MutableState<String> mutableState8, MutableState<String> mutableState9) {
        String clientId;
        String sid = StringsKt.trim(MCPFormTab$lambda$47(mutableState)).toString();
        MCPOAuthConfig mCPOAuthConfigMCPFormTab$lambda$104 = MCPFormTab$lambda$104(mutableState2);
        if (mCPOAuthConfigMCPFormTab$lambda$104 == null || (clientId = mCPOAuthConfigMCPFormTab$lambda$104.getClientId()) == null) {
            clientId = "";
        }
        oauthController.resetSignIn(sid, clientId);
        mutableState2.setValue(null);
        boolean z = false;
        MCPFormTab$lambda$98(mutableState3, false);
        MCPFormTab$lambda$111(mutableState4, false);
        mutableState5.setValue(null);
        mutableState6.setValue(context.getString(R.string.mcp_signin_reset_done));
        if (!isEdit) {
            Iterable $this$any$iv = (Iterable) $mcpRepository.getServers().getValue();
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        MCPRepository.MCPServerConfig it2 = (MCPRepository.MCPServerConfig) element$iv;
                        if (Intrinsics.areEqual(it2.getId(), sid)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            }
            if (!z) {
                return;
            }
        }
        MCPFormTab$persistUrlEntry($mcpRepository, $editServer, mutableState, mutableState7, mutableState8, mutableState9, MCPOAuthSignInLogic.INSTANCE.browserBlock((MCPOAuthConfig) null));
    }

    private static final boolean MCPFormTab$lambda$127(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MCPFormTab$lambda$128(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$130$lambda$129(MutableState $name$delegate, MutableState $errorText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $name$delegate.setValue(it);
        $errorText$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$133$lambda$132$lambda$131(MutableState $showUrlVarPicker$delegate) {
        MCPFormTab$lambda$42($showUrlVarPicker$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$135$lambda$134(MutableState $url$delegate, MutableState $errorText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $url$delegate.setValue(it);
        $errorText$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$138$lambda$137$lambda$136(MutableState $showHeaderVarPicker$delegate) {
        MCPFormTab$lambda$39($showHeaderVarPicker$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$140$lambda$139(MutableState $headers$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $headers$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$142$lambda$141(MCPOAuthSignInLogic.AuthKind $kind, MutableState $authKind$delegate, MutableState $errorText$delegate, MutableState $discoveryNote$delegate) {
        $authKind$delegate.setValue($kind);
        $errorText$delegate.setValue(null);
        $discoveryNote$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$146$lambda$145$lambda$144(Context $context, CoroutineScope $oauthScope, MutableState $errorText$delegate, MutableState $discoveryNote$delegate, MutableState $manualFallbackNote$delegate, MutableState $name$delegate, MutableState $url$delegate, MutableState $oauthBusy$delegate, MCPOAuthController $oauthController, MutableState $browserOAuth$delegate, MCPRepository $mcpRepository, MCPRepository.MCPServerConfig $editServer, MutableState $note$delegate, MutableState $headers$delegate, MutableState $signInPhase$delegate, MutableState $needsSignInAgain$delegate, MutableState $authKind$delegate, MutableState $oauthAuthorized$delegate) {
        MCPFormTab$runBrowserSignIn($context, $oauthScope, $errorText$delegate, $discoveryNote$delegate, $manualFallbackNote$delegate, $name$delegate, $url$delegate, $oauthBusy$delegate, $oauthController, $browserOAuth$delegate, $mcpRepository, $editServer, $note$delegate, $headers$delegate, $signInPhase$delegate, $needsSignInAgain$delegate, $authKind$delegate, $oauthAuthorized$delegate);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$152$lambda$149$lambda$148(MCPOAuthController $oauthController, MutableState $name$delegate, MutableState $oauthAuthorized$delegate, MutableState $discoveryNote$delegate) {
        $oauthController.signOut(StringsKt.trim(MCPFormTab$lambda$47($name$delegate)).toString());
        MCPFormTab$lambda$98($oauthAuthorized$delegate, false);
        $discoveryNote$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$152$lambda$151$lambda$150(MutableState $confirmResetSignIn$delegate) {
        MCPFormTab$lambda$114($confirmResetSignIn$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$155$lambda$154(MutableState $oauthClientId$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $oauthClientId$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$157$lambda$156(MutableState $oauthClientSecret$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $oauthClientSecret$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$159$lambda$158(MutableState $oauthAuthEndpoint$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $oauthAuthEndpoint$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$161$lambda$160(MutableState $oauthTokenEndpoint$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $oauthTokenEndpoint$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$163$lambda$162(MutableState $oauthScopes$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $oauthScopes$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$169$lambda$165$lambda$164(MCPOAuthController $oauthController, MutableState $name$delegate, MutableState $oauthAuthorized$delegate) {
        String sid = StringsKt.trim(MCPFormTab$lambda$47($name$delegate)).toString();
        if (sid.length() > 0) {
            $oauthController.signOut(sid);
            MCPFormTab$lambda$98($oauthAuthorized$delegate, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MCPFormTab$lambda$202$lambda$169$lambda$168$lambda$167(Context $context, CoroutineScope $oauthScope, MutableState $name$delegate, MCPOAuthConfig $manualOAuth, MutableState $authKind$delegate, MutableState $browserOAuth$delegate, MutableState $oauthClientId$delegate, MutableState $oauthAuthEndpoint$delegate, MutableState $oauthTokenEndpoint$delegate, MutableState $oauthScopes$delegate, MutableState $discoveryNote$delegate, MutableState $errorText$delegate, MutableState $url$delegate, MutableState $oauthClientSecret$delegate, MCPRepository $mcpRepository, MCPRepository.MCPServerConfig $editServer, MutableState $note$delegate, MutableState $headers$delegate, MutableState $oauthBusy$delegate, MCPOAuthController $oauthController, MutableState $needsSignInAgain$delegate, MutableState $oauthAuthorized$delegate) throws NoWhenBranchMatchedException {
        String sid = StringsKt.trim(MCPFormTab$lambda$47($name$delegate)).toString();
        MCPOAuthConfig cfg = MCPFormTab$currentOAuthConfig($manualOAuth, $authKind$delegate, $browserOAuth$delegate, $oauthClientId$delegate, $oauthAuthEndpoint$delegate, $oauthTokenEndpoint$delegate, $oauthScopes$delegate);
        String str = null;
        $discoveryNote$delegate.setValue(null);
        if (!(sid.length() == 0)) {
            if (!StringsKt.isBlank(MCPFormTab$lambda$53($url$delegate))) {
                if (cfg == null) {
                    $errorText$delegate.setValue($context.getString(R.string.mcp_form_oauth_incomplete));
                } else {
                    $errorText$delegate.setValue(null);
                    MCPOAuthStore mCPOAuthStore = MCPOAuthStore.INSTANCE;
                    String string = StringsKt.trim(MCPFormTab$lambda$84($oauthClientSecret$delegate)).toString();
                    if (!StringsKt.isBlank(string)) {
                        str = string;
                    }
                    mCPOAuthStore.setClientSecret($context, sid, str);
                    MCPFormTab$persistUrlEntry($mcpRepository, $editServer, $name$delegate, $note$delegate, $url$delegate, $headers$delegate, cfg);
                    MCPFormTab$lambda$101($oauthBusy$delegate, true);
                    BuildersKt.launch$default($oauthScope, (CoroutineContext) null, (CoroutineStart) null, new MCPIntegrationsScreenKt$MCPFormTab$2$18$2$1$2($oauthController, sid, cfg, $context, $url$delegate, $oauthBusy$delegate, $needsSignInAgain$delegate, $discoveryNote$delegate, $errorText$delegate, $oauthAuthorized$delegate, null), 3, (Object) null);
                }
            } else {
                $errorText$delegate.setValue($context.getString(R.string.mcp_form_error_no_transport));
            }
        } else {
            $errorText$delegate.setValue($context.getString(R.string.mcp_form_error_no_name));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$172$lambda$171(MutableState $command$delegate, MutableState $errorText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $command$delegate.setValue(it);
        $errorText$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$174$lambda$173(MutableState $args$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $args$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$179$lambda$176$lambda$175(MutableState $showEnvVarPicker$delegate) {
        MCPFormTab$lambda$36($showEnvVarPicker$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$179$lambda$178$lambda$177(MutableState $env$delegate, MutableState $showClearEnvConfirm$delegate) {
        if (StringsKt.isBlank(MCPFormTab$lambda$65($env$delegate))) {
            $env$delegate.setValue("");
        } else {
            MCPFormTab$lambda$128($showClearEnvConfirm$delegate, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$181$lambda$180(MutableState $env$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $env$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$184$lambda$183(MutableState $startupTimeout$delegate, String it) throws IOException {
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
        $startupTimeout$delegate.setValue($this$filter$iv);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$186$lambda$185(MutableState $note$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $note$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    private static final MCPRepository.MCPServerConfig MCPFormTab$lambda$202$buildServerFromForm(Context context, boolean isUrlTransport, MCPRepository.MCPServerConfig $editServer, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MCPOAuthConfig manualOAuth, MutableState<MCPOAuthSignInLogic.AuthKind> mutableState6, MutableState<MCPOAuthConfig> mutableState7, MutableState<String> mutableState8, MutableState<String> mutableState9, MutableState<String> mutableState10, MutableState<String> mutableState11, MutableState<String> mutableState12, MutableState<String> mutableState13, MutableState<String> mutableState14, MutableState<String> mutableState15) {
        String str = null;
        if (StringsKt.isBlank(MCPFormTab$lambda$47(mutableState))) {
            mutableState2.setValue(context.getString(R.string.mcp_form_error_no_name));
            return null;
        }
        if (isUrlTransport) {
            if (StringsKt.isBlank(MCPFormTab$lambda$53(mutableState3))) {
                mutableState2.setValue(context.getString(R.string.mcp_form_error_no_transport));
                return null;
            }
            String string = StringsKt.trim(MCPFormTab$lambda$47(mutableState)).toString();
            String string2 = StringsKt.trim(MCPFormTab$lambda$50(mutableState4)).toString();
            if (!StringsKt.isBlank(string2)) {
                str = string2;
            }
            return new MCPRepository.MCPServerConfig(string, str, $editServer != null ? $editServer.getEnabled() : true, StringsKt.trim(MCPFormTab$lambda$53(mutableState3)).toString(), parseKeyValueLines(MCPFormTab$lambda$56(mutableState5), ':'), (String) null, (List) null, (Map) null, (Integer) null, MCPFormTab$currentOAuthConfig(manualOAuth, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, mutableState11), $editServer != null ? $editServer.getCreatedAt() : System.currentTimeMillis(), 480, (DefaultConstructorMarker) null);
        }
        if (StringsKt.isBlank(MCPFormTab$lambda$59(mutableState12))) {
            mutableState2.setValue(context.getString(R.string.mcp_form_error_no_transport));
            return null;
        }
        String string3 = StringsKt.trim(MCPFormTab$lambda$47(mutableState)).toString();
        String string4 = StringsKt.trim(MCPFormTab$lambda$50(mutableState4)).toString();
        if (!StringsKt.isBlank(string4)) {
            str = string4;
        }
        String str2 = str;
        boolean enabled = $editServer != null ? $editServer.getEnabled() : true;
        String string5 = StringsKt.trim(MCPFormTab$lambda$59(mutableState12)).toString();
        Iterable $this$filter$iv = new Regex("\\s+").split(StringsKt.trim(MCPFormTab$lambda$62(mutableState13)).toString(), 0);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return new MCPRepository.MCPServerConfig(string3, str2, enabled, (String) null, (Map) null, string5, (List) destination$iv$iv, parseKeyValueLines(MCPFormTab$lambda$65(mutableState14), '='), StringsKt.toIntOrNull(StringsKt.trim(MCPFormTab$lambda$68(mutableState15)).toString()), (MCPOAuthConfig) null, $editServer != null ? $editServer.getCreatedAt() : System.currentTimeMillis(), 536, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$194$lambda$191$lambda$190(ClipboardManager $clipboard, MCPRepository $mcpRepository, Context $context, boolean $isUrlTransport, MCPRepository.MCPServerConfig $editServer, MutableState $name$delegate, MutableState $errorText$delegate, MutableState $url$delegate, MutableState $note$delegate, MutableState $headers$delegate, MCPOAuthConfig $manualOAuth, MutableState $authKind$delegate, MutableState $browserOAuth$delegate, MutableState $oauthClientId$delegate, MutableState $oauthAuthEndpoint$delegate, MutableState $oauthTokenEndpoint$delegate, MutableState $oauthScopes$delegate, MutableState $command$delegate, MutableState $args$delegate, MutableState $env$delegate, MutableState $startupTimeout$delegate) {
        MCPRepository.MCPServerConfig server = MCPFormTab$lambda$202$buildServerFromForm($context, $isUrlTransport, $editServer, $name$delegate, $errorText$delegate, $url$delegate, $note$delegate, $headers$delegate, $manualOAuth, $authKind$delegate, $browserOAuth$delegate, $oauthClientId$delegate, $oauthAuthEndpoint$delegate, $oauthTokenEndpoint$delegate, $oauthScopes$delegate, $command$delegate, $args$delegate, $env$delegate, $startupTimeout$delegate);
        if (server == null) {
            return Unit.INSTANCE;
        }
        $clipboard.setText(new AnnotatedString($mcpRepository.exportServerJSON(server), (List) null, 2, (DefaultConstructorMarker) null));
        Toast.makeText($context, $context.getString(R.string.mcp_export_copied), 0).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$202$lambda$194$lambda$193$lambda$192(Context $context, MCPRepository $mcpRepository, boolean $isUrlTransport, MCPRepository.MCPServerConfig $editServer, MutableState $name$delegate, MutableState $errorText$delegate, MutableState $url$delegate, MutableState $note$delegate, MutableState $headers$delegate, MCPOAuthConfig $manualOAuth, MutableState $authKind$delegate, MutableState $browserOAuth$delegate, MutableState $oauthClientId$delegate, MutableState $oauthAuthEndpoint$delegate, MutableState $oauthTokenEndpoint$delegate, MutableState $oauthScopes$delegate, MutableState $command$delegate, MutableState $args$delegate, MutableState $env$delegate, MutableState $startupTimeout$delegate) {
        MCPRepository.MCPServerConfig server = MCPFormTab$lambda$202$buildServerFromForm($context, $isUrlTransport, $editServer, $name$delegate, $errorText$delegate, $url$delegate, $note$delegate, $headers$delegate, $manualOAuth, $authKind$delegate, $browserOAuth$delegate, $oauthClientId$delegate, $oauthAuthEndpoint$delegate, $oauthTokenEndpoint$delegate, $oauthScopes$delegate, $command$delegate, $args$delegate, $env$delegate, $startupTimeout$delegate);
        if (server == null) {
            return Unit.INSTANCE;
        }
        shareMcpServerJson($context, server.getId(), $mcpRepository.exportServerJSON(server));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MCPFormTab$lambda$202$lambda$201$lambda$200$lambda$199(boolean $isUrlTransport, Context $context, boolean $isEdit, MCPRepository $mcpRepository, Function0 $onDone, MCPRepository.MCPServerConfig $editServer, MutableState $name$delegate, MutableState $errorText$delegate, MutableState $url$delegate, MutableState $note$delegate, MutableState $headers$delegate, MCPOAuthConfig $manualOAuth, MutableState $authKind$delegate, MutableState $browserOAuth$delegate, MutableState $oauthClientId$delegate, MutableState $oauthAuthEndpoint$delegate, MutableState $oauthTokenEndpoint$delegate, MutableState $oauthScopes$delegate, MutableState $command$delegate, MutableState $args$delegate, MutableState $env$delegate, MutableState $startupTimeout$delegate, MutableState $oauthClientSecret$delegate, MCPOAuthController $oauthController) throws NoWhenBranchMatchedException {
        MCPRepository.MCPServerConfig server = MCPFormTab$lambda$202$buildServerFromForm($context, $isUrlTransport, $editServer, $name$delegate, $errorText$delegate, $url$delegate, $note$delegate, $headers$delegate, $manualOAuth, $authKind$delegate, $browserOAuth$delegate, $oauthClientId$delegate, $oauthAuthEndpoint$delegate, $oauthTokenEndpoint$delegate, $oauthScopes$delegate, $command$delegate, $args$delegate, $env$delegate, $startupTimeout$delegate);
        if (server == null) {
            return Unit.INSTANCE;
        }
        if ($isUrlTransport) {
            String str = null;
            switch (WhenMappings.$EnumSwitchMapping$0[MCPFormTab$lambda$75($authKind$delegate).ordinal()]) {
                case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                    MCPOAuthStore.INSTANCE.setClientSecret($context, server.getId(), (String) null);
                    break;
                case 2:
                    String oauth = server.getOauth();
                    if (oauth != null) {
                        str = oauth.getClientId().length() > 0 ? oauth : null;
                        if (str != null) {
                            $oauthController.refreshBridgeIfAuthorized(server.getId(), str, server.getUrl());
                        }
                    }
                    break;
                case LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD /* 3 */:
                    MCPOAuthStore mCPOAuthStore = MCPOAuthStore.INSTANCE;
                    String id = server.getId();
                    if (server.getOauth() != null) {
                        String string = StringsKt.trim(MCPFormTab$lambda$84($oauthClientSecret$delegate)).toString();
                        if (!StringsKt.isBlank(string)) {
                            str = string;
                        }
                        str = str;
                    }
                    mCPOAuthStore.setClientSecret($context, id, str);
                    MCPOAuthConfig it = server.getOauth();
                    if (it != null) {
                        $oauthController.refreshBridgeIfAuthorized(server.getId(), it, server.getUrl());
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if ($isEdit) {
            $mcpRepository.update(server);
        } else {
            $mcpRepository.add(server);
        }
        $onDone.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$204$lambda$203(MutableState $confirmResetSignIn$delegate) {
        MCPFormTab$lambda$114($confirmResetSignIn$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPFormTab$4, reason: invalid class name */
    /* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<MCPOAuthConfig> $browserOAuth$delegate;
        final /* synthetic */ MutableState<Boolean> $confirmResetSignIn$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $discoveryNote$delegate;
        final /* synthetic */ MCPRepository.MCPServerConfig $editServer;
        final /* synthetic */ MutableState<String> $errorText$delegate;
        final /* synthetic */ MutableState<String> $headers$delegate;
        final /* synthetic */ boolean $isEdit;
        final /* synthetic */ MCPRepository $mcpRepository;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ MutableState<Boolean> $needsSignInAgain$delegate;
        final /* synthetic */ MutableState<String> $note$delegate;
        final /* synthetic */ MutableState<Boolean> $oauthAuthorized$delegate;
        final /* synthetic */ MCPOAuthController $oauthController;
        final /* synthetic */ MutableState<String> $url$delegate;

        AnonymousClass4(MCPOAuthController mCPOAuthController, Context context, boolean z, MCPRepository mCPRepository, MCPRepository.MCPServerConfig mCPServerConfig, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<MCPOAuthConfig> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8, MutableState<String> mutableState9, MutableState<String> mutableState10) {
            this.$oauthController = mCPOAuthController;
            this.$context = context;
            this.$isEdit = z;
            this.$mcpRepository = mCPRepository;
            this.$editServer = mCPServerConfig;
            this.$confirmResetSignIn$delegate = mutableState;
            this.$name$delegate = mutableState2;
            this.$browserOAuth$delegate = mutableState3;
            this.$oauthAuthorized$delegate = mutableState4;
            this.$needsSignInAgain$delegate = mutableState5;
            this.$errorText$delegate = mutableState6;
            this.$discoveryNote$delegate = mutableState7;
            this.$note$delegate = mutableState8;
            this.$url$delegate = mutableState9;
            this.$headers$delegate = mutableState10;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C982@49893L107,982@49867L235:MCPIntegrationsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1867489995, $changed, -1, "com.openminis.app.ui.settings.MCPFormTab.<anonymous> (MCPIntegrationsScreen.kt:982)");
            }
            $composer.startReplaceGroup(972696424);
            ComposerKt.sourceInformation($composer, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$oauthController) | $composer.changedInstance(this.$context) | $composer.changed(this.$isEdit) | $composer.changedInstance(this.$mcpRepository) | $composer.changedInstance(this.$editServer);
            final MutableState<Boolean> mutableState = this.$confirmResetSignIn$delegate;
            final MCPOAuthController mCPOAuthController = this.$oauthController;
            final Context context = this.$context;
            final boolean z = this.$isEdit;
            final MCPRepository mCPRepository = this.$mcpRepository;
            final MutableState<String> mutableState2 = this.$name$delegate;
            final MutableState<MCPOAuthConfig> mutableState3 = this.$browserOAuth$delegate;
            final MutableState<Boolean> mutableState4 = this.$oauthAuthorized$delegate;
            final MutableState<Boolean> mutableState5 = this.$needsSignInAgain$delegate;
            final MutableState<String> mutableState6 = this.$errorText$delegate;
            final MutableState<String> mutableState7 = this.$discoveryNote$delegate;
            final MCPRepository.MCPServerConfig mCPServerConfig = this.$editServer;
            final MutableState<String> mutableState8 = this.$note$delegate;
            final MutableState<String> mutableState9 = this.$url$delegate;
            final MutableState<String> mutableState10 = this.$headers$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPFormTab$4$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return MCPIntegrationsScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState, mCPOAuthController, context, z, mCPRepository, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mCPServerConfig, mutableState8, mutableState9, mutableState10);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$MCPIntegrationsScreenKt.INSTANCE.m236getLambda21$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmResetSignIn$delegate, MCPOAuthController $oauthController, Context $context, boolean $isEdit, MCPRepository $mcpRepository, MutableState $name$delegate, MutableState $browserOAuth$delegate, MutableState $oauthAuthorized$delegate, MutableState $needsSignInAgain$delegate, MutableState $errorText$delegate, MutableState $discoveryNote$delegate, MCPRepository.MCPServerConfig $editServer, MutableState $note$delegate, MutableState $url$delegate, MutableState $headers$delegate) {
            MCPIntegrationsScreenKt.MCPFormTab$lambda$114($confirmResetSignIn$delegate, false);
            MCPIntegrationsScreenKt.MCPFormTab$resetBrowserSignIn($oauthController, $context, $isEdit, $mcpRepository, $name$delegate, $browserOAuth$delegate, $oauthAuthorized$delegate, $needsSignInAgain$delegate, $errorText$delegate, $discoveryNote$delegate, $editServer, $note$delegate, $url$delegate, $headers$delegate);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPFormTab$5, reason: invalid class name */
    /* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmResetSignIn$delegate;

        AnonymousClass5(MutableState<Boolean> mutableState) {
            this.$confirmResetSignIn$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmResetSignIn$delegate) {
            MCPIntegrationsScreenKt.MCPFormTab$lambda$114($confirmResetSignIn$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C988@50190L30,988@50164L99:MCPIntegrationsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1051442765, $changed, -1, "com.openminis.app.ui.settings.MCPFormTab.<anonymous> (MCPIntegrationsScreen.kt:988)");
            }
            $composer.startReplaceGroup(972705851);
            ComposerKt.sourceInformation($composer, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$confirmResetSignIn$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPFormTab$5$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return MCPIntegrationsScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$MCPIntegrationsScreenKt.INSTANCE.m237getLambda22$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$206$lambda$205(MutableState $env$delegate, MutableState $showEnvVarPicker$delegate, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String line = key + "=$$" + key;
        $env$delegate.setValue(StringsKt.isBlank(MCPFormTab$lambda$65($env$delegate)) ? line : StringsKt.trimEnd(MCPFormTab$lambda$65($env$delegate), new char[]{'\n'}) + "\n" + line);
        MCPFormTab$lambda$36($showEnvVarPicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$208$lambda$207(MutableState $showEnvVarPicker$delegate) {
        MCPFormTab$lambda$36($showEnvVarPicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$210$lambda$209(MutableState $headers$delegate, MutableState $showHeaderVarPicker$delegate, String key) {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        String ref = "$$" + key;
        if ((MCPFormTab$lambda$56($headers$delegate).length() == 0) || CharsKt.isWhitespace(StringsKt.last(MCPFormTab$lambda$56($headers$delegate)))) {
            str = MCPFormTab$lambda$56($headers$delegate) + ref;
        } else {
            str = MCPFormTab$lambda$56($headers$delegate) + " " + ref;
        }
        $headers$delegate.setValue(str);
        MCPFormTab$lambda$39($showHeaderVarPicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$212$lambda$211(MutableState $showHeaderVarPicker$delegate) {
        MCPFormTab$lambda$39($showHeaderVarPicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$214$lambda$213(MutableState $url$delegate, MutableState $errorText$delegate, MutableState $showUrlVarPicker$delegate, String key) {
        String strMCPFormTab$lambda$53;
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(key, "key");
        String ref = "$$" + key;
        if ((MCPFormTab$lambda$53($url$delegate).length() == 0) || CharsKt.isWhitespace(StringsKt.last(MCPFormTab$lambda$53($url$delegate)))) {
            strMCPFormTab$lambda$53 = MCPFormTab$lambda$53($url$delegate);
            sb = new StringBuilder();
        } else {
            strMCPFormTab$lambda$53 = MCPFormTab$lambda$53($url$delegate);
            sb = new StringBuilder();
        }
        $url$delegate.setValue(sb.append(strMCPFormTab$lambda$53).append(ref).toString());
        $errorText$delegate.setValue(null);
        MCPFormTab$lambda$42($showUrlVarPicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$216$lambda$215(MutableState $showUrlVarPicker$delegate) {
        MCPFormTab$lambda$42($showUrlVarPicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPFormTab$lambda$218$lambda$217(MutableState $showClearEnvConfirm$delegate) {
        MCPFormTab$lambda$128($showClearEnvConfirm$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPFormTab$13, reason: invalid class name */
    /* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass13 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $env$delegate;
        final /* synthetic */ MutableState<Boolean> $showClearEnvConfirm$delegate;

        AnonymousClass13(MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
            this.$env$delegate = mutableState;
            this.$showClearEnvConfirm$delegate = mutableState2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1059@53388L96,1059@53362L206:MCPIntegrationsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(205069009, $changed, -1, "com.openminis.app.ui.settings.MCPFormTab.<anonymous> (MCPIntegrationsScreen.kt:1059)");
            }
            $composer.startReplaceGroup(972808253);
            ComposerKt.sourceInformation($composer, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            final MutableState<String> mutableState = this.$env$delegate;
            final MutableState<Boolean> mutableState2 = this.$showClearEnvConfirm$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPFormTab$13$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return MCPIntegrationsScreenKt.AnonymousClass13.invoke$lambda$1$lambda$0(mutableState, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$MCPIntegrationsScreenKt.INSTANCE.m240getLambda25$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $env$delegate, MutableState $showClearEnvConfirm$delegate) {
            MCPIntegrationsScreenKt.MCPFormTab$lambda$66($env$delegate, "");
            MCPIntegrationsScreenKt.MCPFormTab$lambda$128($showClearEnvConfirm$delegate, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPFormTab$14, reason: invalid class name */
    /* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass14 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showClearEnvConfirm$delegate;

        AnonymousClass14(MutableState<Boolean> mutableState) {
            this.$showClearEnvConfirm$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showClearEnvConfirm$delegate) {
            MCPIntegrationsScreenKt.MCPFormTab$lambda$128($showClearEnvConfirm$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1065@53656L31,1065@53630L136:MCPIntegrationsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1962696147, $changed, -1, "com.openminis.app.ui.settings.MCPFormTab.<anonymous> (MCPIntegrationsScreen.kt:1065)");
            }
            $composer.startReplaceGroup(972816764);
            ComposerKt.sourceInformation($composer, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showClearEnvConfirm$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPFormTab$14$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return MCPIntegrationsScreenKt.AnonymousClass14.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$MCPIntegrationsScreenKt.INSTANCE.m241getLambda26$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String mcpDiscoveryMessage(Context context, McpDiscoveryException e) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(e, "e");
        switch (WhenMappings.$EnumSwitchMapping$2[e.getKind().ordinal()]) {
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                String string = context.getString(R.string.mcp_signin_manual_fallback);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            case 2:
                String string2 = context.getString(R.string.mcp_dcr_not_protected);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            case LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD /* 3 */:
                String string3 = context.getString(R.string.mcp_dcr_bad_server_url);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            case 4:
                String string4 = context.getString(R.string.mcp_dcr_no_auth_server);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return string4;
            case 5:
                String string5 = context.getString(R.string.mcp_dcr_bad_auth_server_url);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                return string5;
            case BrowserTabPool.MAX_TABS_WITH_AGENTS /* 6 */:
                String string6 = context.getString(R.string.mcp_dcr_metadata_incomplete);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                return string6;
            case 7:
                String string7 = context.getString(R.string.mcp_dcr_metadata_unreadable);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                return string7;
            case BrowserTabPoolRegistry.GLOBAL_TAB_CAP /* 8 */:
                String string8 = context.getString(R.string.mcp_dcr_no_pkce);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                return string8;
            case 9:
                String string9 = context.getString(R.string.mcp_dcr_bad_registration_endpoint);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                return string9;
            case SubAgentLimits.MAX_COUNT /* 10 */:
                String detail = e.getDetail();
                if (detail == null) {
                    String string10 = context.getString(R.string.mcp_dcr_registration_refused, Integer.valueOf(e.getStatus()));
                    Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                    return string10;
                }
                return detail;
            case 11:
                String string11 = context.getString(R.string.mcp_dcr_registration_unreadable);
                Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                return string11;
            case 12:
                int i = R.string.mcp_dcr_http_status;
                String detail2 = e.getDetail();
                String string12 = context.getString(i, detail2 != null ? detail2 : "", Integer.valueOf(e.getStatus()));
                Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                return string12;
            case 13:
                int i2 = R.string.mcp_dcr_unreadable;
                String detail3 = e.getDetail();
                String string13 = context.getString(i2, detail3 != null ? detail3 : "");
                Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                return string13;
            case 14:
                String detail4 = e.getDetail();
                return detail4 == null ? e.getKind().name() : detail4;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPEnvVarPickerSheet$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class C01171 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Set<String> $disabledKeys;
        final /* synthetic */ List<String> $keys;
        final /* synthetic */ Function1<String, Unit> $onPick;

        /* JADX WARN: Multi-variable type inference failed */
        C01171(List<String> list, Function1<? super String, Unit> function1, Set<String> set) {
            this.$keys = list;
            this.$onPick = function1;
            this.$disabledKeys = set;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$ModalBottomSheet, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Function0 factory$iv$iv$iv2;
            long j;
            Intrinsics.checkNotNullParameter($this$ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C1117@56523L21,1112@56262L2226:MCPIntegrationsScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(291116209, $changed, -1, "com.openminis.app.ui.settings.MCPEnvVarPickerSheet.<anonymous> (MCPIntegrationsScreen.kt:1112)");
                }
                Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(PaddingKt.padding-VpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(8)), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(32), 7, (Object) null);
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                List<String> list = this.$keys;
                final Function1<String, Unit> function1 = this.$onPick;
                Set<String> set = this.$disabledKeys;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv = (48 << 3) & 112;
                String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
                int i = ($changed$iv$iv$iv >> 6) & 14;
                int i2 = 0;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int $changed2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1174270925, "C1123@56758L45,1124@56843L10,1122@56736L144:MCPIntegrationsScreen.kt#jsbuih");
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_env_picker_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 0, 0, 65534);
                if (list.isEmpty()) {
                    $composer.startReplaceGroup(-1174139269);
                    ComposerKt.sourceInformation($composer, "1128@56957L45,1129@57046L10,1130@57110L11,1127@56931L293");
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_env_picker_empty, $composer, 0), PaddingKt.padding-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(16), 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 48, 0, 65528);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1173782738);
                    ComposerKt.sourceInformation($composer, "*1138@57434L15,1135@57302L1144");
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        final String key = it.next();
                        Iterator<String> it2 = it;
                        int i3 = i2;
                        int $changed3 = $changed2;
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        $composer.startReplaceGroup(-730595759);
                        ComposerKt.sourceInformation($composer, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(function1) | $composer.changed(key);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPEnvVarPickerSheet$1$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return MCPIntegrationsScreenKt.C01171.invoke$lambda$3$lambda$1$lambda$0(function1, key);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        Modifier modifier$iv2 = modifier$iv;
                        Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null), 0.0f, Dp.constructor-impl(12), 1, (Object) null);
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv2 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, str);
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                        Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        String str3 = str;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, str2);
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
                        String str4 = str2;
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
                        RowScope rowScope = RowScopeInstance.INSTANCE;
                        int i5 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -707910780, "C1145@57780L10,1143@57685L359:MCPIntegrationsScreen.kt#jsbuih");
                        boolean disabled = set.contains(key);
                        String str5 = "$$" + key;
                        TextStyle textStyle = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null);
                        if (disabled) {
                            $composer.startReplaceGroup(-1408300236);
                            ComposerKt.sourceInformation($composer, "1146@57907L11");
                            long j2 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            $composer.endReplaceGroup();
                            j = j2;
                        } else {
                            $composer.startReplaceGroup(-1408297718);
                            ComposerKt.sourceInformation($composer, "1147@57996L11");
                            long j3 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU();
                            $composer.endReplaceGroup();
                            j = j3;
                        }
                        TextKt.Text--4IGK_g(str5, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, textStyle, $composer, 0, 0, 65530);
                        $composer.startReplaceGroup(-1408295420);
                        ComposerKt.sourceInformation($composer, "1151@58158L48,1152@58262L10,1153@58339L11,1150@58113L285");
                        if (disabled) {
                            TextKt.Text--4IGK_g("  " + StringResources_androidKt.stringResource(R.string.env_var_status_disabled, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65530);
                        }
                        $composer.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        modifier$iv = modifier$iv2;
                        it = it2;
                        i2 = i3;
                        $changed2 = $changed3;
                        str2 = str4;
                        str = str3;
                    }
                    $composer.endReplaceGroup();
                }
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
        public static final Unit invoke$lambda$3$lambda$1$lambda$0(Function1 $onPick, String $key) {
            $onPick.invoke($key);
            return Unit.INSTANCE;
        }
    }

    private static final void MCPEnvVarPickerSheet(final List<String> list, Set<String> set, final Function1<? super String, Unit> function1, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Set<String> set2;
        Set<String> set3;
        Composer $composer2 = $composer.startRestartGroup(458022254);
        ComposerKt.sourceInformation($composer2, "C(MCPEnvVarPickerSheet)P(1!1,3)1111@56252L2242,1111@56205L2289:MCPIntegrationsScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            set2 = set;
        } else if (($changed & 48) == 0) {
            set2 = set;
            $dirty |= $composer2.changedInstance(set2) ? 32 : 16;
        } else {
            set2 = set;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            set3 = set2;
        } else {
            Set<String> setEmptySet = i2 != 0 ? SetsKt.emptySet() : set2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(458022254, $dirty2, -1, "com.openminis.app.ui.settings.MCPEnvVarPickerSheet (MCPIntegrationsScreen.kt:1110)");
            }
            ModalBottomSheetKt.ModalBottomSheet-dYc4hso(function0, (Modifier) null, (SheetState) null, 0.0f, (Shape) null, 0L, 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(291116209, true, new C01171(list, function1, setEmptySet), $composer2, 54), $composer2, ($dirty2 >> 9) & 14, 384, 4094);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            set3 = setEmptySet;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Set<String> set4 = set3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda35
                public final Object invoke(Object obj, Object obj2) {
                    return MCPIntegrationsScreenKt.MCPEnvVarPickerSheet$lambda$220(list, set4, function1, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final List<String> disabledEnvRefs(String text, final Set<String> set) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(set, "disabledKeys");
        return set.isEmpty() ? CollectionsKt.emptyList() : SequencesKt.toList(SequencesKt.distinct(SequencesKt.filter(SequencesKt.map(Regex.findAll$default(new Regex("\\$\\$?\\{?([A-Za-z_][A-Za-z0-9_]*)\\}?"), text, 0, 2, (Object) null), new Function1() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda41
            public final Object invoke(Object obj) {
                return MCPIntegrationsScreenKt.disabledEnvRefs$lambda$221((MatchResult) obj);
            }
        }), new Function1() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda42
            public final Object invoke(Object obj) {
                return Boolean.valueOf(MCPIntegrationsScreenKt.disabledEnvRefs$lambda$222(set, (String) obj));
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String disabledEnvRefs$lambda$221(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (String) it.getGroupValues().get(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean disabledEnvRefs$lambda$222(Set $disabledKeys, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $disabledKeys.contains(it);
    }

    private static final void DisabledEnvRefWarning(final List<String> list, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-28537282);
        ComposerKt.sourceInformation($composer3, "C(DisabledEnvRefWarning)1181@59260L12,1181@59180L93,1182@59305L10,1183@59358L11,1180@59166L216:MCPIntegrationsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(list) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-28537282, $dirty2, -1, "com.openminis.app.ui.settings.DisabledEnvRefWarning (MCPIntegrationsScreen.kt:1178)");
            }
            if (list.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda36
                        public final Object invoke(Object obj, Object obj2) {
                            return MCPIntegrationsScreenKt.DisabledEnvRefWarning$lambda$223(list, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            int i = R.string.mcp_form_env_disabled_warning;
            List<String> list2 = list;
            $composer3.startReplaceGroup(-643873793);
            ComposerKt.sourceInformation($composer3, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda37
                    public final Object invoke(Object obj) {
                        return MCPIntegrationsScreenKt.DisabledEnvRefWarning$lambda$225$lambda$224((String) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(i, new Object[]{CollectionsKt.joinToString$default(list2, str, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) it$iv, 30, (Object) null)}, $composer3, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer2, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda38
                public final Object invoke(Object obj, Object obj2) {
                    return MCPIntegrationsScreenKt.DisabledEnvRefWarning$lambda$226(list, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence DisabledEnvRefWarning$lambda$225$lambda$224(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "$$" + it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MCPImportTab(final MCPRepository mcpRepository, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1742360300);
        ComposerKt.sourceInformation($composer2, "C(MCPImportTab)1192@59517L7,1193@59541L31,1194@59594L42,1195@59660L79,1197@59745L1657:MCPIntegrationsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(mcpRepository) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1742360300, $dirty2, -1, "com.openminis.app.ui.settings.MCPImportTab (MCPIntegrationsScreen.kt:1191)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            $composer2.startReplaceGroup(-460467556);
            ComposerKt.sourceInformation($composer2, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState text$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-460465849);
            ComposerKt.sourceInformation($composer2, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState errorText$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            String strMCPImportTab$lambda$228 = MCPImportTab$lambda$228(text$delegate);
            $composer2.startReplaceGroup(-460463700);
            ComposerKt.sourceInformation($composer2, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(strMCPImportTab$lambda$228);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = Integer.valueOf(StringsKt.isBlank(MCPImportTab$lambda$228(text$delegate)) ? 0 : mcpRepository.previewImport(MCPImportTab$lambda$228(text$delegate)));
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            int previewCount = ((Number) it$iv3).intValue();
            $composer2.endReplaceGroup();
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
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
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1573008328, "C1199@59831L47,1200@59914L10,1201@59970L11,1198@59813L196,1206@60148L47,1209@60315L10,1205@60089L31,1203@60018L368,1221@60829L567:MCPIntegrationsScreen.kt#jsbuih");
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_import_instruction, $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
            String strMCPImportTab$lambda$229 = MCPImportTab$lambda$228(text$delegate);
            String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_import_placeholder, $composer2, 0);
            Modifier modifier = SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(SubAgentLimits.DESCRIPTION_MAX_LENGTH));
            TextStyle textStyle = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null);
            $composer2.startReplaceGroup(-882018917);
            ComposerKt.sourceInformation($composer2, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            Object value$iv4 = $composer2.rememberedValue();
            if (value$iv4 == Composer.Companion.getEmpty()) {
                value$iv4 = new Function1() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda45
                    public final Object invoke(Object obj) {
                        return MCPIntegrationsScreenKt.MCPImportTab$lambda$239$lambda$235$lambda$234(text$delegate, errorText$delegate, (String) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
            }
            $composer2.endReplaceGroup();
            DialogTextFieldKt.DialogTextField(strMCPImportTab$lambda$229, (Function1) value$iv4, modifier, strStringResource, false, false, false, false, 0, (KeyboardOptions) null, (KeyboardActions) null, (VisualTransformation) null, (Function2) null, textStyle, (Modifier) null, $composer2, 197040, 0, 24528);
            $composer2.startReplaceGroup(-882008889);
            ComposerKt.sourceInformation($composer2, "1213@60454L55,1214@60549L10,1215@60609L11,1212@60432L220");
            if (!StringsKt.isBlank(MCPImportTab$lambda$228(text$delegate))) {
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_import_found, new Object[]{Integer.valueOf(previewCount)}, $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-882000175);
            ComposerKt.sourceInformation($composer2, "1219@60748L11,1219@60789L10,1219@60708L102");
            if (MCPImportTab$lambda$231(errorText$delegate) != null) {
                String strMCPImportTab$lambda$231 = MCPImportTab$lambda$231(errorText$delegate);
                Intrinsics.checkNotNull(strMCPImportTab$lambda$231);
                TextKt.Text--4IGK_g(strMCPImportTab$lambda$231, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getEnd();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv2 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i4 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1696694918, "C1222@60924L75,1224@61055L219,1223@61012L374:MCPIntegrationsScreen.kt#jsbuih");
            MinisButtonKt.MinisTextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$MCPIntegrationsScreenKt.INSTANCE.m244getLambda29$app_githubDebug(), $composer2, (($dirty2 >> 3) & 14) | 805306368, 510);
            $composer2.startReplaceGroup(-886012138);
            ComposerKt.sourceInformation($composer2, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(mcpRepository) | $composer2.changedInstance(context) | (($dirty2 & 112) == 32);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda46
                    public final Object invoke() {
                        return MCPIntegrationsScreenKt.MCPImportTab$lambda$239$lambda$238$lambda$237$lambda$236(mcpRepository, context, function0, text$delegate, errorText$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv4 = value$iv5;
            }
            Function0 function1 = (Function0) it$iv4;
            r4.endReplaceGroup();
            MinisButtonKt.MinisTextButton(function1, (Modifier) null, previewCount > 0, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$MCPIntegrationsScreenKt.INSTANCE.m246getLambda30$app_githubDebug(), (Composer) r4, 805306368, 506);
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
            $composer2 = $composer2;
            $changed = $changed;
            function0 = function0;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda47
                public final Object invoke(Object obj, Object obj2) {
                    return MCPIntegrationsScreenKt.MCPImportTab$lambda$240(mcpRepository, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String MCPImportTab$lambda$228(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String MCPImportTab$lambda$231(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPImportTab$lambda$239$lambda$235$lambda$234(MutableState $text$delegate, MutableState $errorText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $text$delegate.setValue(it);
        $errorText$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MCPImportTab$lambda$239$lambda$238$lambda$237$lambda$236(MCPRepository $mcpRepository, Context $context, Function0 $onDone, MutableState $text$delegate, MutableState $errorText$delegate) {
        List imported = $mcpRepository.importJSON(MCPImportTab$lambda$228($text$delegate));
        if (!imported.isEmpty()) {
            $onDone.invoke();
        } else {
            $errorText$delegate.setValue($context.getString(R.string.mcp_import_none));
        }
        return Unit.INSTANCE;
    }

    private static final void FieldLabel(final String text, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(868947367);
        ComposerKt.sourceInformation($composer3, "C(FieldLabel)1239@61511L10,1240@61565L11,1237@61461L139:MCPIntegrationsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(868947367, $dirty2, -1, "com.openminis.app.ui.settings.FieldLabel (MCPIntegrationsScreen.kt:1236)");
            }
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(text, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium(), $composer2, $dirty2 & 14, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda43
                public final Object invoke(Object obj, Object obj2) {
                    return MCPIntegrationsScreenKt.FieldLabel$lambda$241(text, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void shareMcpServerJson(Context context, String serverId, String json) {
        Object obj;
        String str = serverId;
        if (StringsKt.isBlank(str)) {
            str = "mcp-server";
        }
        String safeName = new Regex("[^A-Za-z0-9._-]").replace(str, "_");
        File $this$shareMcpServerJson_u24lambda_u24243 = new File(context.getCacheDir(), "shared");
        $this$shareMcpServerJson_u24lambda_u24243.mkdirs();
        File file = new File($this$shareMcpServerJson_u24lambda_u24243, safeName + "-mcp.json");
        try {
            Result.Companion companion = Result.Companion;
            FilesKt.writeText$default(file, json, (Charset) null, 2, (Object) null);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            return;
        }
        try {
            Uri uri = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file);
            Intent $this$shareMcpServerJson_u24lambda_u24246 = new Intent("android.intent.action.SEND");
            $this$shareMcpServerJson_u24lambda_u24246.setType("application/json");
            $this$shareMcpServerJson_u24lambda_u24246.putExtra("android.intent.extra.STREAM", uri);
            $this$shareMcpServerJson_u24lambda_u24246.putExtra("android.intent.extra.SUBJECT", safeName + "-mcp.json");
            $this$shareMcpServerJson_u24lambda_u24246.addFlags(1);
            Intent chooser = Intent.createChooser($this$shareMcpServerJson_u24lambda_u24246, "Export MCP server");
            chooser.addFlags(268435456);
            context.startActivity(chooser);
        } catch (Throwable th2) {
        }
    }

    private static final String mapToLines(Map<String, String> map, final String joiner) {
        return map == null || map.isEmpty() ? "" : CollectionsKt.joinToString$default(map.entrySet(), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$$ExternalSyntheticLambda40
            public final Object invoke(Object obj) {
                return MCPIntegrationsScreenKt.mapToLines$lambda$248(joiner, (Map.Entry) obj);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence mapToLines$lambda$248(String $joiner, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + $joiner + it.getValue();
    }

    private static final Map<String, String> parseKeyValueLines(String text, char sep) {
        int idx;
        LinkedHashMap out = new LinkedHashMap();
        for (String line : StringsKt.lines(text)) {
            String trimmed = StringsKt.trim(line).toString();
            if (!(trimmed.length() == 0) && (idx = StringsKt.indexOf$default(trimmed, sep, 0, false, 6, (Object) null)) > 0) {
                String strSubstring = trimmed.substring(0, idx);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String key = StringsKt.trim(strSubstring).toString();
                String strSubstring2 = trimmed.substring(idx + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                String value = StringsKt.trim(strSubstring2).toString();
                if (key.length() > 0) {
                    out.put(key, value);
                }
            }
        }
        return out;
    }

    public static final OkHttpClient getMcpOAuthHttp() {
        return (OkHttpClient) mcpOAuthHttp$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient mcpOAuthHttp_delegate$lambda$249() {
        return NetworkHttp.INSTANCE.following(NetworkScope.MCP.getTag(), new OkHttpClient.Builder().connectTimeout(30L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).build());
    }
}
