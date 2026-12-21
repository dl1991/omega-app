package com.openminis.app.ui.settings;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.InsertDriveFileKt;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.filled.AddPhotoAlternateKt;
import androidx.compose.material.icons.filled.ExpandMoreKt;
import androidx.compose.material.icons.filled.ImageKt;
import androidx.compose.material.icons.filled.MicKt;
import androidx.compose.material.icons.filled.MovieCreationKt;
import androidx.compose.material.icons.filled.VideocamKt;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material.icons.filled.VisibilityOffKt;
import androidx.compose.material.icons.filled.VolumeUpKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SegmentedButtonColors;
import androidx.compose.material3.SegmentedButtonDefaults;
import androidx.compose.material3.SegmentedButtonKt;
import androidx.compose.material3.SingleChoiceSegmentedButtonRowScope;
import androidx.compose.material3.TextFieldColors;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.PopupProperties;
import androidx.core.content.FileProvider;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.auth.KimiDeviceFlow;
import com.openminis.app.auth.OAuthForegroundGate;
import com.openminis.app.auth.OAuthManager;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.browser.HeadlessRenderHost;
import com.openminis.app.data.model.ImageEndpointMode;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderCredential;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.HangDetector;
import com.openminis.app.diagnostics.LargeAllocProbe;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.diagnostics.ResourceWatermark;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.gateway.GatewayHealth;
import com.openminis.app.mibot.gateway.GatewayKt;
import com.openminis.app.mibot.providers.FreeModels;
import com.openminis.app.mibot.providers.ModelTester;
import com.openminis.app.provider.ResponseIdleTimeoutSetting;
import com.openminis.app.ui.components.MinisAlertDialogKt;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.SectionTextFieldKt;
import com.openminis.app.ui.quota.ProviderQuotaSectionKt;
import com.openminis.app.ui.util.BringIntoViewOnFocusKt;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: ProviderDetailScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ag\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\nH\u0007¢\u0006\u0002\u0010\r\u001a%\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0003¢\u0006\u0002\u0010\u0013\u001a)\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0003¢\u0006\u0002\u0010\u001a\u001ay\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00162\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u00012\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\n2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0003¢\u0006\u0002\u0010$\u001a\u0010\u0010%\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u0001H\u0002\u001a \u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0002\u001a\u001d\u0010*\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010(\u001a\u00020)H\u0003¢\u0006\u0002\u0010+\u001a)\u0010/\u001a\u00020\u00032\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u0001012\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000101H\u0003¢\u0006\u0002\u00103\u001a\u0015\u00104\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0003¢\u0006\u0002\u00105\u001a\u0019\u00106\u001a\u0004\u0018\u00010\u00012\b\u00107\u001a\u0004\u0018\u000108H\u0000¢\u0006\u0002\u00109\u001a+\u0010:\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u00012\u0006\u0010<\u001a\u00020\u00162\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0001¢\u0006\u0002\u0010>\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010-X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00010-X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?²\u0006\n\u0010@\u001a\u00020AX\u008a\u0084\u0002²\u0006\n\u0010B\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\f\u0010C\u001a\u0004\u0018\u00010DX\u008a\u008e\u0002²\u0006\f\u0010E\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\n\u0010F\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010;\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010G\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010H\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010I\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010J\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010K\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010L\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010M\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u0016\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020P0OX\u008a\u0084\u0002²\u0006\u0010\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00010-X\u008a\u008e\u0002²\u0006\n\u0010R\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010S\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010T\u001a\u00020UX\u008a\u0084\u0002²\u0006\n\u0010V\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010W\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010X\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\f\u0010Y\u001a\u0004\u0018\u00010ZX\u008a\u008e\u0002²\u0006\n\u0010[\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\f\u0010\\\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\f\u0010]\u001a\u0004\u0018\u00010\u0018X\u008a\u0084\u0002²\u0006\f\u0010^\u001a\u0004\u0018\u00010_X\u008a\u008e\u0002²\u0006\f\u0010`\u001a\u0004\u0018\u00010aX\u008a\u008e\u0002²\u0006\n\u0010b\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010c\u001a\u000208X\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010d\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010e\u001a\u000208X\u008a\u008e\u0002²\u0006\n\u0010f\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010g\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010h\u001a\u00020\u0001X\u008a\u008e\u0002"}, d2 = {"TAG", "", "ProviderDetailScreen", "", "instanceId", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "onBack", "Lkotlin/Function0;", "onModelEntryClick", "Lkotlin/Function1;", "onAddCustomModel", "onVoiceServiceClick", "(Ljava/lang/String;Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "OAUTH_CONNECTED_PLACEHOLDER", "OAuthCredentialBlock", "instance", "Lcom/openminis/app/data/model/ProviderInstance;", "storedKey", "(Lcom/openminis/app/data/model/ProviderInstance;Ljava/lang/String;Lcom/openminis/app/data/repository/ProviderRepository;Landroidx/compose/runtime/Composer;I)V", "OAuthProgressLine", "isAuthenticating", "", "phase", "Lcom/openminis/app/auth/OAuthForegroundGate$Phase;", "error", "(ZLcom/openminis/app/auth/OAuthForegroundGate$Phase;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "ApiKeyCredentialBlock", "keyVisible", "onToggleVisibility", "isEditing", "editValue", "onEditValueChange", "onBeginEdit", "onCancelEdit", "onSave", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "maskedKey", "key", "exportProviderInstance", "context", "Landroid/content/Context;", "ManualBearerTokenSection", "(Lcom/openminis/app/data/model/ProviderInstance;Landroid/content/Context;Landroidx/compose/runtime/Composer;I)V", "modalityIconKeys", "", "modalityOutputIconKeys", "ModalityIconsRow", "inputModalities", "", "outputModalities", "(Ljava/util/List;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "ResponseIdleTimeoutSection", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "compactTokens", "n", "", "(Ljava/lang/Integer;)Ljava/lang/String;", "ModelTestPill", "label", "enabled", "onClick", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "showDeleteDialog", "entryToDelete", "Lcom/openminis/app/data/model/ModelEntry;", "menuEntryId", "deleted", "isEditingKey", "editKeyValue", "isEnabled", "customBaseURL", "appendV1Suffix", "customUserAgent", "showPaid", "testResults", "", "Lcom/openminis/app/mibot/providers/ModelTester$Result;", "testingIds", "testingAll", "connTesting", "gatewayVersion", "", "hiddenExpanded", "isRefreshing", "refreshAuthError", "refreshOutcome", "Lcom/openminis/app/data/repository/ProviderRepository$ModelRefreshOutcome;", "displayedKey", "authError", "oauthPhase", "kimiDeviceAuth", "Lcom/openminis/app/auth/KimiDeviceFlow$DeviceAuthorization;", "kimiLoginJob", "Lkotlinx/coroutines/Job;", "needsReauth", "reloadTick", "draft", "seconds", "menuOpen", "customOpen", "text"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class ProviderDetailScreenKt {
    private static final String OAUTH_CONNECTED_PLACEHOLDER = "oauth";
    private static final String TAG = "ProviderDetail";
    private static final Set<String> modalityIconKeys = SetsKt.setOf(new String[]{"image", "pdf", "audio", "video"});
    private static final Set<String> modalityOutputIconKeys = SetsKt.setOf(new String[]{"image", "audio", "video"});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApiKeyCredentialBlock$lambda$125(String str, boolean z, Function0 function0, boolean z2, String str2, Function1 function1, Function0 function2, Function0 function3, Function0 function4, int i, Composer composer, int i2) {
        ApiKeyCredentialBlock(str, z, function0, z2, str2, function1, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualBearerTokenSection$lambda$150(ProviderInstance providerInstance, Context context, int i, Composer composer, int i2) {
        ManualBearerTokenSection(providerInstance, context, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualBearerTokenSection$lambda$159(ProviderInstance providerInstance, Context context, int i, Composer composer, int i2) {
        ManualBearerTokenSection(providerInstance, context, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModalityIconsRow$lambda$161(List list, List list2, int i, Composer composer, int i2) {
        ModalityIconsRow(list, list2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelTestPill$lambda$177(String str, boolean z, Function0 function0, int i, Composer composer, int i2) {
        ModelTestPill(str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OAuthCredentialBlock$lambda$120(ProviderInstance providerInstance, String str, ProviderRepository providerRepository, int i, Composer composer, int i2) {
        OAuthCredentialBlock(providerInstance, str, providerRepository, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OAuthProgressLine$lambda$122(boolean z, OAuthForegroundGate.Phase phase, String str, int i, Composer composer, int i2) {
        OAuthProgressLine(z, phase, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailScreen$lambda$20(String str, ProviderRepository providerRepository, Function0 function0, Function1 function1, Function0 function2, Function1 function3, int i, int i2, Composer composer, int i3) {
        ProviderDetailScreen(str, providerRepository, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailScreen$lambda$21(String str, ProviderRepository providerRepository, Function0 function0, Function1 function1, Function0 function2, Function1 function3, int i, int i2, Composer composer, int i3) {
        ProviderDetailScreen(str, providerRepository, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailScreen$lambda$94(String str, ProviderRepository providerRepository, Function0 function0, Function1 function1, Function0 function2, Function1 function3, int i, int i2, Composer composer, int i3) {
        ProviderDetailScreen(str, providerRepository, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ResponseIdleTimeoutSection$lambda$176(String str, int i, Composer composer, int i2) {
        ResponseIdleTimeoutSection(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailScreen$lambda$5$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x03e1  */
    public static final void ProviderDetailScreen(final String str, final ProviderRepository providerRepository, final Function0<Unit> function0, Function1<? super String, Unit> function1, Function0<Unit> function2, Function1<? super String, Unit> function3, Composer composer, final int i, final int i2) {
        Function1<? super String, Unit> function4;
        Function0<Unit> function5;
        Function1<? super String, Unit> function6;
        Function1<? super String, Unit> function7;
        Function0<Unit> function8;
        Function1<? super String, Unit> function9;
        Object next;
        boolean z;
        ArrayList arrayListEmptyList;
        FreeModels.Rule rule;
        List list;
        final ProviderInstance providerInstance;
        Composer composer2;
        int i3;
        String str2;
        int i4;
        final ProviderRepository providerRepository2;
        final MutableState mutableState;
        final MutableState mutableState2;
        final MutableState mutableState3;
        Intrinsics.checkNotNullParameter(str, "instanceId");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(325843103);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ProviderDetailScreen)P(!1,5,2,3)93@4464L2,94@4503L2,95@4551L2,97@4603L16,99@4713L34,104@5043L75,109@5440L42,110@5502L34,111@5553L24,116@5689L43,145@7680L7,153@8210L192,159@8427L34,160@8486L31,161@8540L34,163@8597L47,164@8670L57,165@8754L52,168@8995L59,179@9736L121,182@10232L16,183@10271L56,184@10350L46,185@10420L46,186@10517L257,186@10496L278,192@10884L16,193@10937L344,202@11308L46,203@11379L34,208@11719L34,211@11947L108,213@12123L7,218@12229L366,226@12603L42378,215@12136L42845,*1035@57110L53,1040@57494L216,1045@57738L38,1034@57064L24,1047@57836L197,1033@57015L1029:ProviderDetailScreen.kt#jsbuih");
        int i5 = i;
        if ((i2 & 1) != 0) {
            i5 |= 6;
        } else if ((i & 6) == 0) {
            i5 |= composerStartRestartGroup.changed(str) ? 4 : 2;
        }
        if ((i2 & 2) != 0) {
            i5 |= 48;
        } else if ((i & 48) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(providerRepository) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i5 |= 384;
        } else if ((i & 384) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i5 |= 3072;
            function4 = function1;
        } else if ((i & 3072) == 0) {
            function4 = function1;
            i5 |= composerStartRestartGroup.changedInstance(function4) ? 2048 : 1024;
        } else {
            function4 = function1;
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            i5 |= 24576;
            function5 = function2;
        } else if ((i & 24576) == 0) {
            function5 = function2;
            i5 |= composerStartRestartGroup.changedInstance(function5) ? 16384 : ResourceWatermark.TASK_SCAN_CAP;
        } else {
            function5 = function2;
        }
        int i8 = i2 & 32;
        if (i8 != 0) {
            i5 |= 196608;
            function6 = function3;
        } else if ((196608 & i) == 0) {
            function6 = function3;
            i5 |= composerStartRestartGroup.changedInstance(function6) ? 131072 : 65536;
        } else {
            function6 = function3;
        }
        if ((i5 & 74899) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            i3 = i5;
            function7 = function4;
            function8 = function5;
            function9 = function6;
            composer2 = composerStartRestartGroup;
        } else {
            if (i6 != 0) {
                composerStartRestartGroup.startReplaceGroup(340898903);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Function1 function10 = new Function1() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return ProviderDetailScreenKt.ProviderDetailScreen$lambda$1$lambda$0((String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function10);
                    objRememberedValue = function10;
                }
                composerStartRestartGroup.endReplaceGroup();
                function7 = (Function1) objRememberedValue;
            } else {
                function7 = function4;
            }
            if (i7 != 0) {
                composerStartRestartGroup.startReplaceGroup(340900151);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    Function0 function11 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function11);
                    objRememberedValue2 = function11;
                }
                composerStartRestartGroup.endReplaceGroup();
                function8 = (Function0) objRememberedValue2;
            } else {
                function8 = function5;
            }
            if (i8 != 0) {
                composerStartRestartGroup.startReplaceGroup(340901687);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    Function1 function12 = new Function1() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj) {
                            return ProviderDetailScreenKt.ProviderDetailScreen$lambda$5$lambda$4((String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function12);
                    objRememberedValue3 = function12;
                }
                composerStartRestartGroup.endReplaceGroup();
                function9 = (Function1) objRememberedValue3;
            } else {
                function9 = function6;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(325843103, i5, -1, "com.openminis.app.ui.settings.ProviderDetailScreen (ProviderDetailScreen.kt:96)");
            }
            Iterator<T> it = ProviderDetailScreen$lambda$6(SnapshotStateKt.collectAsState(providerRepository.getConfig(), (CoroutineContext) null, composerStartRestartGroup, 0, 1)).getInstances().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ProviderInstance) next).getId(), str));
            ProviderInstance providerInstance2 = (ProviderInstance) next;
            composerStartRestartGroup.startReplaceGroup(340906903);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue4 = mutableStateMutableStateOf$default;
            }
            MutableState mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(340917504);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                objRememberedValue5 = mutableStateMutableStateOf$default2;
            }
            MutableState mutableState5 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(340930175);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                objRememberedValue6 = mutableStateMutableStateOf$default3;
            }
            MutableState mutableState6 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(340932151);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                objRememberedValue7 = mutableStateMutableStateOf$default4;
            }
            final MutableState mutableState7 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.Companion.getEmpty()) {
                CoroutineScope coroutineScopeCreateCompositionCoroutineScope = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(coroutineScopeCreateCompositionCoroutineScope);
                objRememberedValue8 = coroutineScopeCreateCompositionCoroutineScope;
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (providerInstance2 == null && !ProviderDetailScreen$lambda$18(mutableState7)) {
                function0.invoke();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function1<? super String, Unit> function13 = function7;
                    final Function0<Unit> function14 = function8;
                    final Function1<? super String, Unit> function15 = function9;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda7
                        public final Object invoke(Object obj, Object obj2) {
                            return ProviderDetailScreenKt.ProviderDetailScreen$lambda$20(str, providerRepository, function0, function13, function14, function15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            int i9 = i5;
            if (providerInstance2 == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    final Function1<? super String, Unit> function16 = function7;
                    final Function0<Unit> function17 = function8;
                    final Function1<? super String, Unit> function18 = function9;
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda8
                        public final Object invoke(Object obj, Object obj2) {
                            return ProviderDetailScreenKt.ProviderDetailScreen$lambda$21(str, providerRepository, function0, function16, function17, function18, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.startReplaceGroup(340938144);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default5 = SnapshotStateKt.mutableStateOf$default(providerInstance2.getLabel(), (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default5);
                objRememberedValue9 = mutableStateMutableStateOf$default5;
            }
            MutableState mutableState8 = (MutableState) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            boolean z2 = !Intrinsics.areEqual(ProviderDetailScreen$lambda$23(mutableState8), providerInstance2.getLabel());
            CompositionLocal localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            if (providerInstance2.getCredentialType() != ProviderCredential.oauth) {
                z = false;
            } else {
                OAuthManager oAuthManagerForInstance = OAuthManager.Companion.forInstance(context, providerInstance2);
                if (oAuthManagerForInstance != null && oAuthManagerForInstance.isAuthenticated()) {
                    z = true;
                } else {
                    z = false;
                }
            }
            boolean z3 = z;
            composerStartRestartGroup.startReplaceGroup(341018965);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean z4 = (i9 & 14) == 4;
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (z4 || objRememberedValue10 == Composer.Companion.getEmpty()) {
                String strLoadApiKey = providerRepository.loadApiKey(str);
                MutableState mutableStateMutableStateOf$default6 = SnapshotStateKt.mutableStateOf$default(strLoadApiKey == null ? z3 ? OAUTH_CONNECTED_PLACEHOLDER : "" : strLoadApiKey, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default6);
                objRememberedValue10 = mutableStateMutableStateOf$default6;
            }
            MutableState mutableState9 = (MutableState) objRememberedValue10;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(341025751);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default7 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default7);
                objRememberedValue11 = mutableStateMutableStateOf$default7;
            }
            MutableState mutableState10 = (MutableState) objRememberedValue11;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(341027636);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue12 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default8 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default8);
                objRememberedValue12 = mutableStateMutableStateOf$default8;
            }
            MutableState mutableState11 = (MutableState) objRememberedValue12;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(341029367);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue13 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default9 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default9);
                objRememberedValue13 = mutableStateMutableStateOf$default9;
            }
            MutableState mutableState12 = (MutableState) objRememberedValue13;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(341031204);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue14 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default10 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(providerInstance2.isEnabled()), (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default10);
                objRememberedValue14 = mutableStateMutableStateOf$default10;
            }
            MutableState mutableState13 = (MutableState) objRememberedValue14;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(341033550);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue15 == Composer.Companion.getEmpty()) {
                String customBaseURL = providerInstance2.getCustomBaseURL();
                MutableState mutableStateMutableStateOf$default11 = SnapshotStateKt.mutableStateOf$default(customBaseURL == null ? "" : customBaseURL, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default11);
                objRememberedValue15 = mutableStateMutableStateOf$default11;
            }
            MutableState mutableState14 = (MutableState) objRememberedValue15;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(341036233);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue16 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default12 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(providerInstance2.getAppendV1Suffix()), (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default12);
                objRememberedValue16 = mutableStateMutableStateOf$default12;
            }
            MutableState mutableState15 = (MutableState) objRememberedValue16;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(341043952);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue17 == Composer.Companion.getEmpty()) {
                String customUserAgent = providerInstance2.getCustomUserAgent();
                MutableState mutableStateMutableStateOf$default13 = SnapshotStateKt.mutableStateOf$default(customUserAgent != null ? customUserAgent : "", (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default13);
                objRememberedValue17 = mutableStateMutableStateOf$default13;
            }
            MutableState mutableState16 = (MutableState) objRememberedValue17;
            composerStartRestartGroup.endReplaceGroup();
            List listEntriesFor = providerRepository.entriesFor(str);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listEntriesFor) {
                if (((ModelEntry) obj).isHidden()) {
                    arrayList2.add(obj);
                } else {
                    arrayList.add(obj);
                }
            }
            Pair pair = new Pair(arrayList, arrayList2);
            List list2 = (List) pair.component1();
            List list3 = (List) pair.component2();
            FreeModels.Rule ruleRuleFor = FreeModels.INSTANCE.ruleFor(providerInstance2);
            composerStartRestartGroup.startReplaceGroup(341067726);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean z5 = (i9 & 14) == 4;
            Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
            if (z5 || objRememberedValue18 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default14 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(FreeModels.INSTANCE.showPaid(context, str)), (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default14);
                objRememberedValue18 = mutableStateMutableStateOf$default14;
            }
            MutableState mutableState17 = (MutableState) objRememberedValue18;
            composerStartRestartGroup.endReplaceGroup();
            if (ruleRuleFor != null) {
                List list4 = list2;
                int i10 = 0;
                ArrayList arrayList3 = new ArrayList();
                List list5 = list4;
                for (Object obj2 : list5) {
                    List list6 = list4;
                    int i11 = i10;
                    List list7 = list5;
                    if (!FreeModels.INSTANCE.isFree(ruleRuleFor, ((ModelEntry) obj2).getModel().getId())) {
                        arrayList3.add(obj2);
                    }
                    list4 = list6;
                    i10 = i11;
                    list5 = list7;
                }
                arrayListEmptyList = arrayList3;
            } else {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            List list8 = arrayListEmptyList;
            if (ruleRuleFor == null || ProviderDetailScreen$lambda$51(mutableState17)) {
                rule = ruleRuleFor;
                list = list2;
            } else {
                List list9 = list2;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : list9) {
                    List list10 = list9;
                    FreeModels.Rule rule2 = ruleRuleFor;
                    if (!list8.contains((ModelEntry) obj3)) {
                        arrayList4.add(obj3);
                    }
                    list9 = list10;
                    ruleRuleFor = rule2;
                }
                rule = ruleRuleFor;
                list = arrayList4;
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(ModelTester.INSTANCE.getResults(), (CoroutineContext) null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(341084781);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean z6 = (i9 & 14) == 4;
            Object objRememberedValue19 = composerStartRestartGroup.rememberedValue();
            if (z6 || objRememberedValue19 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default15 = SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default15);
                objRememberedValue19 = mutableStateMutableStateOf$default15;
            }
            final MutableState mutableState18 = (MutableState) objRememberedValue19;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(341087299);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean z7 = (i9 & 14) == 4;
            Object objRememberedValue20 = composerStartRestartGroup.rememberedValue();
            if (z7 || objRememberedValue20 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default16 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default16);
                objRememberedValue20 = mutableStateMutableStateOf$default16;
            }
            MutableState mutableState19 = (MutableState) objRememberedValue20;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(341089539);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean z8 = (i9 & 14) == 4;
            Object objRememberedValue21 = composerStartRestartGroup.rememberedValue();
            if (z8 || objRememberedValue21 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default17 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default17);
                objRememberedValue21 = mutableStateMutableStateOf$default17;
            }
            MutableState mutableState20 = (MutableState) objRememberedValue21;
            composerStartRestartGroup.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(341092854);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue22 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue22 == Composer.Companion.getEmpty()) {
                ProviderDetailScreenKt$ProviderDetailScreen$7$1 providerDetailScreenKt$ProviderDetailScreen$7$1 = new ProviderDetailScreenKt$ProviderDetailScreen$7$1(context, null);
                composerStartRestartGroup.updateRememberedValue(providerDetailScreenKt$ProviderDetailScreen$7$1);
                objRememberedValue22 = providerDetailScreenKt$ProviderDetailScreen$7$1;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) objRememberedValue22, composerStartRestartGroup, 6);
            SnapshotStateKt.collectAsState(GatewayHealth.INSTANCE.getVersion(), (CoroutineContext) null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(341106381);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(mutableState18) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(providerRepository) | composerStartRestartGroup.changedInstance(providerInstance2);
            Object objRememberedValue23 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue23 == Composer.Companion.getEmpty()) {
                providerInstance = providerInstance2;
                objRememberedValue23 = new Function1() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda9
                    public final Object invoke(Object obj4) {
                        return ProviderDetailScreenKt.ProviderDetailScreen$lambda$68$lambda$67(coroutineScope, mutableState18, context, providerRepository, providerInstance, (String) obj4);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue23);
            } else {
                providerInstance = providerInstance2;
            }
            Function1 function19 = (Function1) objRememberedValue23;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(341117955);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean z9 = (i9 & 14) == 4;
            Object objRememberedValue24 = composerStartRestartGroup.rememberedValue();
            if (z9 || objRememberedValue24 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default18 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default18);
                objRememberedValue24 = mutableStateMutableStateOf$default18;
            }
            MutableState mutableState21 = (MutableState) objRememberedValue24;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(341120215);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            Object objRememberedValue25 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue25 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default19 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default19);
                objRememberedValue25 = mutableStateMutableStateOf$default19;
            }
            MutableState mutableState22 = (MutableState) objRememberedValue25;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(341131095);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            Object objRememberedValue26 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue26 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default20 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default20);
                objRememberedValue26 = mutableStateMutableStateOf$default20;
            }
            MutableState mutableState23 = (MutableState) objRememberedValue26;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(341138465);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            Object objRememberedValue27 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue27 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default21 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default21);
                objRememberedValue27 = mutableStateMutableStateOf$default21;
            }
            composerStartRestartGroup.endReplaceGroup();
            CompositionLocal localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localContext2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String label = providerInstance.getLabel();
            final ProviderInstance providerInstance3 = providerInstance;
            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(898162775, true, new AnonymousClass8(providerInstance3, (Context) objConsume2, providerRepository), composerStartRestartGroup, 54);
            AnonymousClass9 anonymousClass9 = new AnonymousClass9(providerInstance3, providerRepository, listEntriesFor, function8, z2, mutableState8, mutableState9, str, mutableState12, mutableState10, mutableState11, mutableState14, mutableState15, mutableState16, mutableState13, function9, coroutineScope, list, list3, mutableState21, mutableState22, (MutableState) objRememberedValue27, mutableState23, context, mutableState19, mutableState18, rule, list8, mutableState20, stateCollectAsState, mutableState17, function7, mutableState6, function19, mutableState5, r17);
            composer2 = composerStartRestartGroup;
            i3 = i9;
            SettingsComponentsKt.SettingsScaffold(label, function0, function2RememberComposableLambda, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(-646876543, true, anonymousClass9, composer2, 54), composer2, ((i3 >> 3) & 112) | 100663680, 248);
            composer2.startReplaceGroup(342523261);
            ComposerKt.sourceInformation(composer2, "999@55330L59,1000@55410L58,1006@55876L27,1007@55931L37,998@55280L28,1008@55994L28,997@55231L802");
            if (ProviderDetailScreen$lambda$76(mutableState23)) {
                i4 = 0;
                String strStringResource = StringResources_androidKt.stringResource(R.string.provider_refresh_auth_failed_title, composer2, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.provider_refresh_auth_failed_body, composer2, 0);
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.ok, composer2, 0);
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.common_close, composer2, 0);
                composer2.startReplaceGroup(342525041);
                str2 = "CC(remember):ProviderDetailScreen.kt#9igjgp";
                ComposerKt.sourceInformation(composer2, str2);
                Object objRememberedValue28 = composer2.rememberedValue();
                if (objRememberedValue28 == Composer.Companion.getEmpty()) {
                    mutableState3 = mutableState23;
                    Function0 function20 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda10
                        public final Object invoke() {
                            return ProviderDetailScreenKt.ProviderDetailScreen$lambda$82$lambda$81(mutableState3);
                        }
                    };
                    composer2.updateRememberedValue(function20);
                    objRememberedValue28 = function20;
                } else {
                    mutableState3 = mutableState23;
                }
                Function0 function21 = (Function0) objRememberedValue28;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(342547889);
                ComposerKt.sourceInformation(composer2, str2);
                Object objRememberedValue29 = composer2.rememberedValue();
                if (objRememberedValue29 == Composer.Companion.getEmpty()) {
                    Function0 function22 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda12
                        public final Object invoke() {
                            return ProviderDetailScreenKt.ProviderDetailScreen$lambda$84$lambda$83(mutableState3);
                        }
                    };
                    composer2.updateRememberedValue(function22);
                    objRememberedValue29 = function22;
                }
                composer2.endReplaceGroup();
                MinisAlertDialogKt.MinisAlertDialog-dbPd8LY(function21, strStringResource, strStringResource3, (Function0) objRememberedValue29, strStringResource2, strStringResource4, false, (Function0) null, (String) null, (Function0) null, (Color) null, composer2, 3078, 0, 1984);
            } else {
                str2 = "CC(remember):ProviderDetailScreen.kt#9igjgp";
                i4 = 0;
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(342550198);
            ComposerKt.sourceInformation(composer2, "1015@56176L56,1016@56253L80,1017@56361L38,1014@56126L28,1019@56459L274,1013@56077L667");
            if (ProviderDetailScreen$lambda$9(r17)) {
                String strStringResource5 = StringResources_androidKt.stringResource(R.string.provider_detail_delete_provider, composer2, i4);
                String strStringResource6 = StringResources_androidKt.stringResource(R.string.provider_detail_delete_provider_confirm, new Object[]{providerInstance3.getLabel()}, composer2, i4);
                String strStringResource7 = StringResources_androidKt.stringResource(R.string.common_delete, composer2, i4);
                composer2.startReplaceGroup(342552113);
                ComposerKt.sourceInformation(composer2, str2);
                Object objRememberedValue30 = composer2.rememberedValue();
                if (objRememberedValue30 == Composer.Companion.getEmpty()) {
                    mutableState2 = mutableState4;
                    Function0 function23 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda13
                        public final Object invoke() {
                            return ProviderDetailScreenKt.ProviderDetailScreen$lambda$86$lambda$85(mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(function23);
                    objRememberedValue30 = function23;
                } else {
                    mutableState2 = r17;
                }
                Function0 function24 = (Function0) objRememberedValue30;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(342563015);
                ComposerKt.sourceInformation(composer2, str2);
                providerRepository2 = providerRepository;
                int i12 = ((i3 & 896) != 256 ? i4 : 1) | ((((composer2.changedInstance(providerRepository2) ? 1 : 0) | ((i3 & 14) == 4 ? 1 : i4)) | (composer2.changedInstance(providerInstance3) ? 1 : 0)) == true ? 1 : 0);
                Object objRememberedValue31 = composer2.rememberedValue();
                if (i12 != 0 || objRememberedValue31 == Composer.Companion.getEmpty()) {
                    final MutableState mutableState24 = mutableState2;
                    objRememberedValue31 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda14
                        public final Object invoke() {
                            return ProviderDetailScreenKt.ProviderDetailScreen$lambda$88$lambda$87(providerRepository, str, providerInstance3, function0, mutableState7, mutableState24);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue31);
                }
                composer2.endReplaceGroup();
                MinisAlertDialogKt.MinisAlertDialog-dbPd8LY(function24, strStringResource5, strStringResource7, (Function0) objRememberedValue31, strStringResource6, (String) null, true, (Function0) null, (String) null, (Function0) null, (Color) null, composer2, 1572870, 0, 1952);
            } else {
                providerRepository2 = providerRepository;
            }
            composer2.endReplaceGroup();
            final ModelEntry modelEntryProviderDetailScreen$lambda$12 = ProviderDetailScreen$lambda$12(mutableState5);
            if (modelEntryProviderDetailScreen$lambda$12 == null) {
                i3 = i3;
            } else {
                String strStringResource8 = StringResources_androidKt.stringResource(R.string.provider_detail_delete_model, composer2, 0);
                String strStringResource9 = StringResources_androidKt.stringResource(modelEntryProviderDetailScreen$lambda$12.isCustom() ? R.string.provider_detail_delete_model_confirm : R.string.provider_detail_delete_api_model_confirm, new Object[]{modelEntryProviderDetailScreen$lambda$12.getModel().getDisplayName()}, composer2, 0);
                String strStringResource10 = StringResources_androidKt.stringResource(R.string.common_delete, composer2, 0);
                composer2.startReplaceGroup(1119669740);
                ComposerKt.sourceInformation(composer2, str2);
                Object objRememberedValue32 = composer2.rememberedValue();
                if (objRememberedValue32 == Composer.Companion.getEmpty()) {
                    mutableState = mutableState5;
                    Function0 function25 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return ProviderDetailScreenKt.ProviderDetailScreen$lambda$93$lambda$90$lambda$89(mutableState);
                        }
                    };
                    composer2.updateRememberedValue(function25);
                    objRememberedValue32 = function25;
                } else {
                    mutableState = mutableState5;
                }
                Function0 function26 = (Function0) objRememberedValue32;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1119694617);
                ComposerKt.sourceInformation(composer2, str2);
                boolean zChangedInstance2 = composer2.changedInstance(providerRepository2) | composer2.changedInstance(modelEntryProviderDetailScreen$lambda$12);
                Object objRememberedValue33 = composer2.rememberedValue();
                if (zChangedInstance2 || objRememberedValue33 == Composer.Companion.getEmpty()) {
                    Function0 function27 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return ProviderDetailScreenKt.ProviderDetailScreen$lambda$93$lambda$92$lambda$91(providerRepository2, modelEntryProviderDetailScreen$lambda$12, mutableState);
                        }
                    };
                    composer2.updateRememberedValue(function27);
                    objRememberedValue33 = function27;
                }
                composer2.endReplaceGroup();
                MinisAlertDialogKt.MinisAlertDialog-dbPd8LY(function26, strStringResource8, strStringResource10, (Function0) objRememberedValue33, strStringResource9, (String) null, true, (Function0) null, (String) null, (Function0) null, (Color) null, composer2, 1572870, 0, 1952);
                Unit unit2 = Unit.INSTANCE;
                Unit unit3 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            final Function1<? super String, Unit> function28 = function7;
            final Function0<Unit> function29 = function8;
            final Function1<? super String, Unit> function30 = function9;
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj4, Object obj5) {
                    return ProviderDetailScreenKt.ProviderDetailScreen$lambda$94(str, providerRepository, function0, function28, function29, function30, i, i2, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    private static final ProviderConfig ProviderDetailScreen$lambda$6(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailScreen$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean ProviderDetailScreen$lambda$9(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final ModelEntry ProviderDetailScreen$lambda$12(MutableState<ModelEntry> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ModelEntry) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProviderDetailScreen$lambda$15(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final boolean ProviderDetailScreen$lambda$18(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void ProviderDetailScreen$lambda$19(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProviderDetailScreen$lambda$23(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailScreen$lambda$24(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProviderDetailScreen$lambda$26(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailScreen$lambda$27(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProviderDetailScreen$lambda$29(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailScreen$lambda$30(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProviderDetailScreen$lambda$32(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailScreen$lambda$33(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProviderDetailScreen$lambda$35(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailScreen$lambda$36(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProviderDetailScreen$lambda$38(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailScreen$lambda$39(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProviderDetailScreen$lambda$41(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailScreen$lambda$42(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProviderDetailScreen$lambda$44(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailScreen$lambda$45(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProviderDetailScreen$lambda$47(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailScreen$lambda$48(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProviderDetailScreen$lambda$51(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailScreen$lambda$52(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, ModelTester.Result> ProviderDetailScreen$lambda$55(State<? extends Map<String, ModelTester.Result>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> ProviderDetailScreen$lambda$57(MutableState<Set<String>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Set) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProviderDetailScreen$lambda$60(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailScreen$lambda$61(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProviderDetailScreen$lambda$63(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailScreen$lambda$64(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final long ProviderDetailScreen$lambda$66(State<Long> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailScreen$lambda$68$lambda$67(CoroutineScope $scope, MutableState $testingIds$delegate, Context $detailContext, ProviderRepository $providerRepository, ProviderInstance $instance, String modelId) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        if (!ProviderDetailScreen$lambda$57($testingIds$delegate).contains(modelId)) {
            $testingIds$delegate.setValue(SetsKt.plus(ProviderDetailScreen$lambda$57($testingIds$delegate), modelId));
            BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new ProviderDetailScreenKt$ProviderDetailScreen$testOne$1$1$1($detailContext, $providerRepository, $instance, modelId, $testingIds$delegate, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProviderDetailScreen$lambda$70(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailScreen$lambda$71(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProviderDetailScreen$lambda$73(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailScreen$lambda$74(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean ProviderDetailScreen$lambda$76(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailScreen$lambda$77(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderRepository.ModelRefreshOutcome ProviderDetailScreen$lambda$79(MutableState<ProviderRepository.ModelRefreshOutcome> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ProviderRepository.ModelRefreshOutcome) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailScreen$lambda$80(MutableState<ProviderRepository.ModelRefreshOutcome> mutableState, ProviderRepository.ModelRefreshOutcome modelRefreshOutcome) {
        mutableState.setValue(modelRefreshOutcome);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$8, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderDetailScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $exportContext;
        final /* synthetic */ ProviderInstance $instance;
        final /* synthetic */ ProviderRepository $providerRepository;

        AnonymousClass8(ProviderInstance providerInstance, Context context, ProviderRepository providerRepository) {
            this.$instance = providerInstance;
            this.$exportContext = context;
            this.$providerRepository = providerRepository;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C219@12264L189,219@12243L342:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(898162775, $changed, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous> (ProviderDetailScreen.kt:219)");
            }
            $composer.startReplaceGroup(1118236305);
            ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$instance) | $composer.changedInstance(this.$exportContext) | $composer.changedInstance(this.$providerRepository);
            final ProviderInstance providerInstance = this.$instance;
            final Context context = this.$exportContext;
            final ProviderRepository providerRepository = this.$providerRepository;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$8$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ProviderDetailScreenKt.AnonymousClass8.invoke$lambda$1$lambda$0(providerInstance, context, providerRepository);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            IconButtonKt.IconButton((Function0) it$iv, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m363getLambda1$app_githubDebug(), $composer, 196608, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ProviderInstance $instance, Context $exportContext, ProviderRepository $providerRepository) {
            AppLogger.INSTANCE.info(ProviderDetailScreenKt.TAG, "Export instance " + $instance.getId() + " (" + $instance.getLabel() + ")");
            ProviderDetailScreenKt.exportProviderInstance($exportContext, $providerRepository, $instance);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderDetailScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass9 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $appendV1Suffix$delegate;
        final /* synthetic */ MutableState<Boolean> $connTesting$delegate;
        final /* synthetic */ MutableState<String> $customBaseURL$delegate;
        final /* synthetic */ MutableState<String> $customUserAgent$delegate;
        final /* synthetic */ Context $detailContext;
        final /* synthetic */ MutableState<String> $editKeyValue$delegate;
        final /* synthetic */ List<ModelEntry> $entries;
        final /* synthetic */ MutableState<ModelEntry> $entryToDelete$delegate;
        final /* synthetic */ FreeModels.Rule $freeRule;
        final /* synthetic */ List<ModelEntry> $hiddenEntries;
        final /* synthetic */ MutableState<Boolean> $hiddenExpanded$delegate;
        final /* synthetic */ ProviderInstance $instance;
        final /* synthetic */ String $instanceId;
        final /* synthetic */ MutableState<Boolean> $isEditingKey$delegate;
        final /* synthetic */ MutableState<Boolean> $isEnabled$delegate;
        final /* synthetic */ MutableState<Boolean> $isRefreshing$delegate;
        final /* synthetic */ MutableState<Boolean> $keyVisible$delegate;
        final /* synthetic */ MutableState<String> $label$delegate;
        final /* synthetic */ boolean $labelChanged;
        final /* synthetic */ MutableState<String> $menuEntryId$delegate;
        final /* synthetic */ Function0<Unit> $onAddCustomModel;
        final /* synthetic */ Function1<String, Unit> $onModelEntryClick;
        final /* synthetic */ Function1<String, Unit> $onVoiceServiceClick;
        final /* synthetic */ List<ModelEntry> $paidEntries;
        final /* synthetic */ ProviderRepository $providerRepository;
        final /* synthetic */ MutableState<Boolean> $refreshAuthError$delegate;
        final /* synthetic */ MutableState<ProviderRepository.ModelRefreshOutcome> $refreshOutcome$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Boolean> $showDeleteDialog$delegate;
        final /* synthetic */ MutableState<Boolean> $showPaid$delegate;
        final /* synthetic */ MutableState<String> $storedKey$delegate;
        final /* synthetic */ Function1<String, Unit> $testOne;
        final /* synthetic */ State<Map<String, ModelTester.Result>> $testResults$delegate;
        final /* synthetic */ MutableState<Boolean> $testingAll$delegate;
        final /* synthetic */ MutableState<Set<String>> $testingIds$delegate;
        final /* synthetic */ List<ModelEntry> $visibleEntries;

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$WhenMappings */
        /* JADX INFO: compiled from: ProviderDetailScreen.kt */
        @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ImageEndpointMode.values().length];
                try {
                    iArr[ImageEndpointMode.auto.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[ImageEndpointMode.imagesGenerations.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[ImageEndpointMode.chatCompletions.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass9(ProviderInstance providerInstance, ProviderRepository providerRepository, List<ModelEntry> list, Function0<Unit> function0, boolean z, MutableState<String> mutableState, MutableState<String> mutableState2, String str, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, MutableState<Boolean> mutableState7, MutableState<String> mutableState8, MutableState<Boolean> mutableState9, Function1<? super String, Unit> function1, CoroutineScope coroutineScope, List<ModelEntry> list2, List<ModelEntry> list3, MutableState<Boolean> mutableState10, MutableState<Boolean> mutableState11, MutableState<ProviderRepository.ModelRefreshOutcome> mutableState12, MutableState<Boolean> mutableState13, Context context, MutableState<Boolean> mutableState14, MutableState<Set<String>> mutableState15, FreeModels.Rule rule, List<ModelEntry> list4, MutableState<Boolean> mutableState16, State<? extends Map<String, ModelTester.Result>> state, MutableState<Boolean> mutableState17, Function1<? super String, Unit> function2, MutableState<String> mutableState18, Function1<? super String, Unit> function3, MutableState<ModelEntry> mutableState19, MutableState<Boolean> mutableState20) {
            this.$instance = providerInstance;
            this.$providerRepository = providerRepository;
            this.$entries = list;
            this.$onAddCustomModel = function0;
            this.$labelChanged = z;
            this.$label$delegate = mutableState;
            this.$storedKey$delegate = mutableState2;
            this.$instanceId = str;
            this.$keyVisible$delegate = mutableState3;
            this.$isEditingKey$delegate = mutableState4;
            this.$editKeyValue$delegate = mutableState5;
            this.$customBaseURL$delegate = mutableState6;
            this.$appendV1Suffix$delegate = mutableState7;
            this.$customUserAgent$delegate = mutableState8;
            this.$isEnabled$delegate = mutableState9;
            this.$onVoiceServiceClick = function1;
            this.$scope = coroutineScope;
            this.$visibleEntries = list2;
            this.$hiddenEntries = list3;
            this.$hiddenExpanded$delegate = mutableState10;
            this.$isRefreshing$delegate = mutableState11;
            this.$refreshOutcome$delegate = mutableState12;
            this.$refreshAuthError$delegate = mutableState13;
            this.$detailContext = context;
            this.$testingAll$delegate = mutableState14;
            this.$testingIds$delegate = mutableState15;
            this.$freeRule = rule;
            this.$paidEntries = list4;
            this.$connTesting$delegate = mutableState16;
            this.$testResults$delegate = state;
            this.$showPaid$delegate = mutableState17;
            this.$onModelEntryClick = function2;
            this.$menuEntryId$delegate = mutableState18;
            this.$testOne = function3;
            this.$entryToDelete$delegate = mutableState19;
            this.$showDeleteDialog$delegate = mutableState20;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(ColumnScope $this$SettingsScaffold, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
            int i;
            String str;
            String str2;
            String strStringResource;
            Intrinsics.checkNotNullParameter($this$SettingsScaffold, "$this$SettingsScaffold");
            ComposerKt.sourceInformation($composer, "C228@12710L46,228@12758L963,228@12685L1036,261@14271L1816,254@13926L2161,434@23453L40,581@31845L47,581@31894L457,581@31820L531,598@32654L41,628@34101L82,632@34303L74,633@34389L19105,631@34265L19229,962@53823L306,978@54520L27,984@54794L11,983@54733L93,977@54485L439,990@54934L41:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-646876543, $changed, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous> (ProviderDetailScreen.kt:228)");
                }
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.provider_detail_label, $composer, 0);
                final boolean z = this.$labelChanged;
                final ProviderRepository providerRepository = this.$providerRepository;
                final ProviderInstance providerInstance = this.$instance;
                final MutableState<String> mutableState = this.$label$delegate;
                SettingsComponentsKt.SettingsSection(strStringResource2, null, null, ComposableLambdaKt.rememberComposableLambda(-729580387, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt.ProviderDetailScreen.9.1

                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: ProviderDetailScreen.kt */
                    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                    static final class C00351 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ ProviderInstance $instance;
                        final /* synthetic */ MutableState<String> $label$delegate;
                        final /* synthetic */ boolean $labelChanged;
                        final /* synthetic */ ProviderRepository $providerRepository;

                        C00351(boolean z, ProviderRepository providerRepository, ProviderInstance providerInstance, MutableState<String> mutableState) {
                            this.$labelChanged = z;
                            this.$providerRepository = providerRepository;
                            this.$instance = providerInstance;
                            this.$label$delegate = mutableState;
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$SettingsCardBlock, Composer $composer, int $changed) {
                            Function0 factory$iv$iv$iv;
                            Intrinsics.checkNotNullParameter($this$SettingsCardBlock, "$this$SettingsCardBlock");
                            ComposerKt.sourceInformation($composer, "C230@12808L889:ProviderDetailScreen.kt#jsbuih");
                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1797509445, $changed, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:230)");
                                }
                                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                                boolean z = this.$labelChanged;
                                final ProviderRepository providerRepository = this.$providerRepository;
                                final ProviderInstance providerInstance = this.$instance;
                                final MutableState<String> mutableState = this.$label$delegate;
                                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Modifier modifier$iv = Modifier.Companion;
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                int $changed$iv$iv = (384 << 3) & 112;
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
                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                int i2 = ((384 >> 6) & 112) | 6;
                                RowScope $this$invoke_u24lambda_u244 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer, -1254031595, "C233@12979L14,231@12882L306:ProviderDetailScreen.kt#jsbuih");
                                String strProviderDetailScreen$lambda$23 = ProviderDetailScreenKt.ProviderDetailScreen$lambda$23(mutableState);
                                $composer.startReplaceGroup(-1980112961);
                                ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                                Object value$iv = $composer.rememberedValue();
                                if (value$iv == Composer.Companion.getEmpty()) {
                                    value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$1$1$$ExternalSyntheticLambda0
                                        public final Object invoke(Object obj) {
                                            return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass1.C00351.invoke$lambda$4$lambda$1$lambda$0(mutableState, (String) obj);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                }
                                $composer.endReplaceGroup();
                                SectionTextFieldKt.SectionTextField-izyzRew(strProviderDetailScreen$lambda$23, (Function1) value$iv, RowScope.weight$default($this$invoke_u24lambda_u244, Modifier.Companion, 1.0f, false, 2, (Object) null), (String) null, false, true, false, false, 0, (KeyboardOptions) null, (KeyboardActions) null, (VisualTransformation) null, (Function2) null, (TextStyle) null, BringIntoViewOnFocusKt.bringIntoViewOnFocus(Modifier.Companion), (Color) null, 0.0f, $composer, 196656, 0, 114648);
                                $composer.startReplaceGroup(-1980105145);
                                ComposerKt.sourceInformation($composer, "239@13253L39,240@13344L213,240@13317L340");
                                if (z) {
                                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                                    $composer.startReplaceGroup(-1980101082);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                                    boolean invalid$iv = $composer.changedInstance(providerRepository) | $composer.changedInstance(providerInstance);
                                    Object it$iv = $composer.rememberedValue();
                                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$1$1$$ExternalSyntheticLambda1
                                            public final Object invoke() {
                                                return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass1.C00351.invoke$lambda$4$lambda$3$lambda$2(providerRepository, providerInstance, mutableState);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv2);
                                        it$iv = value$iv2;
                                    }
                                    $composer.endReplaceGroup();
                                    MinisButtonKt.MinisSmallButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m374getLambda2$app_githubDebug(), $composer, 805306368, 510);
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
                        public static final Unit invoke$lambda$4$lambda$1$lambda$0(MutableState $label$delegate, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            ProviderDetailScreenKt.ProviderDetailScreen$lambda$24($label$delegate, it);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$4$lambda$3$lambda$2(ProviderRepository $providerRepository, ProviderInstance $instance, MutableState $label$delegate) {
                            $providerRepository.updateInstance($instance.copy((8189 & 1) != 0 ? $instance.id : null, (8189 & 2) != 0 ? $instance.label : ProviderDetailScreenKt.ProviderDetailScreen$lambda$23($label$delegate), (8189 & 4) != 0 ? $instance.providerType : null, (8189 & 8) != 0 ? $instance.credentialType : null, (8189 & 16) != 0 ? $instance.isEnabled : false, (8189 & 32) != 0 ? $instance.createdAt : 0L, (8189 & 64) != 0 ? $instance.customBaseURL : null, (8189 & 128) != 0 ? $instance.appendV1Suffix : false, (8189 & 256) != 0 ? $instance.customUserAgent : null, (8189 & 512) != 0 ? $instance.useResponsesAPI : false, (8189 & 1024) != 0 ? $instance.imageEndpointMode : null, (8189 & 2048) != 0 ? $instance.imageEndpointResolved : null, (8189 & HeadlessRenderHost.MAX_EDGE_PX) != 0 ? $instance.azureMode : false));
                            AppLogger.INSTANCE.info(ProviderDetailScreenKt.TAG, "Updated label for " + $instance.getId() + ": '" + ProviderDetailScreenKt.ProviderDetailScreen$lambda$23($label$delegate) + "'");
                            return Unit.INSTANCE;
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer2, int $changed2) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer2, "C229@12790L921,229@12772L939:ProviderDetailScreen.kt#jsbuih");
                        if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-729580387, $changed2, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous> (ProviderDetailScreen.kt:229)");
                            }
                            SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(-1797509445, true, new C00351(z, providerRepository, providerInstance, mutableState), $composer2, 54), $composer2, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, 3072, 6);
                final boolean isOAuthProvider = this.$instance.getCredentialType() == ProviderCredential.oauth;
                if (isOAuthProvider) {
                    $composer.startReplaceGroup(1118291236);
                    ComposerKt.sourceInformation($composer, "255@13985L48");
                    i = R.string.add_provider_credential;
                } else {
                    $composer.startReplaceGroup(1118292962);
                    ComposerKt.sourceInformation($composer, "255@14039L46");
                    i = R.string.provider_list_api_key;
                }
                String strStringResource3 = StringResources_androidKt.stringResource(i, $composer, 0);
                $composer.endReplaceGroup();
                if (isOAuthProvider) {
                    str = "OAuth tokens are stored securely in encrypted storage.";
                } else {
                    str = null;
                }
                final ProviderInstance providerInstance2 = this.$instance;
                final ProviderRepository providerRepository2 = this.$providerRepository;
                final MutableState<String> mutableState2 = this.$storedKey$delegate;
                final String str3 = this.$instanceId;
                final MutableState<Boolean> mutableState3 = this.$keyVisible$delegate;
                final MutableState<Boolean> mutableState4 = this.$isEditingKey$delegate;
                final MutableState<String> mutableState5 = this.$editKeyValue$delegate;
                SettingsComponentsKt.SettingsSection(strStringResource3, str, null, ComposableLambdaKt.rememberComposableLambda(-1589217914, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt.ProviderDetailScreen.9.2

                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: ProviderDetailScreen.kt */
                    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ MutableState<String> $editKeyValue$delegate;
                        final /* synthetic */ ProviderInstance $instance;
                        final /* synthetic */ String $instanceId;
                        final /* synthetic */ MutableState<Boolean> $isEditingKey$delegate;
                        final /* synthetic */ boolean $isOAuthProvider;
                        final /* synthetic */ MutableState<Boolean> $keyVisible$delegate;
                        final /* synthetic */ ProviderRepository $providerRepository;
                        final /* synthetic */ MutableState<String> $storedKey$delegate;

                        AnonymousClass1(boolean z, ProviderInstance providerInstance, ProviderRepository providerRepository, MutableState<String> mutableState, String str, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4) {
                            this.$isOAuthProvider = z;
                            this.$instance = providerInstance;
                            this.$providerRepository = providerRepository;
                            this.$storedKey$delegate = mutableState;
                            this.$instanceId = str;
                            this.$keyVisible$delegate = mutableState2;
                            this.$isEditingKey$delegate = mutableState3;
                            this.$editKeyValue$delegate = mutableState4;
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$SettingsCardBlock, Composer $composer, int $changed) {
                            Intrinsics.checkNotNullParameter($this$SettingsCardBlock, "$this$SettingsCardBlock");
                            ComposerKt.sourceInformation($composer, "C:ProviderDetailScreen.kt#jsbuih");
                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1371858908, $changed, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:263)");
                                }
                                if (this.$isOAuthProvider) {
                                    $composer.startReplaceGroup(405949504);
                                    ComposerKt.sourceInformation($composer, "264@14364L200");
                                    ProviderDetailScreenKt.OAuthCredentialBlock(this.$instance, ProviderDetailScreenKt.ProviderDetailScreen$lambda$26(this.$storedKey$delegate), this.$providerRepository, $composer, 0);
                                    $composer.endReplaceGroup();
                                } else {
                                    $composer.startReplaceGroup(406231821);
                                    ComposerKt.sourceInformation($composer, "273@14774L28,276@14948L21,277@15009L128,281@15178L169,286@15382L640,270@14610L1435");
                                    String strProviderDetailScreen$lambda$26 = ProviderDetailScreenKt.ProviderDetailScreen$lambda$26(this.$storedKey$delegate);
                                    boolean zProviderDetailScreen$lambda$35 = ProviderDetailScreenKt.ProviderDetailScreen$lambda$35(this.$keyVisible$delegate);
                                    $composer.startReplaceGroup(844392750);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                                    final MutableState<Boolean> mutableState = this.$keyVisible$delegate;
                                    Object it$iv = $composer.rememberedValue();
                                    if (it$iv == Composer.Companion.getEmpty()) {
                                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$2$1$$ExternalSyntheticLambda0
                                            public final Object invoke() {
                                                return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass2.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv);
                                        it$iv = value$iv;
                                    }
                                    Function0 function0 = (Function0) it$iv;
                                    $composer.endReplaceGroup();
                                    boolean zProviderDetailScreen$lambda$29 = ProviderDetailScreenKt.ProviderDetailScreen$lambda$29(this.$isEditingKey$delegate);
                                    String strProviderDetailScreen$lambda$32 = ProviderDetailScreenKt.ProviderDetailScreen$lambda$32(this.$editKeyValue$delegate);
                                    $composer.startReplaceGroup(844398311);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                                    final MutableState<String> mutableState2 = this.$editKeyValue$delegate;
                                    Object it$iv2 = $composer.rememberedValue();
                                    if (it$iv2 == Composer.Companion.getEmpty()) {
                                        Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$2$1$$ExternalSyntheticLambda1
                                            public final Object invoke(Object obj) {
                                                return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass2.AnonymousClass1.invoke$lambda$3$lambda$2(mutableState2, (String) obj);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv2);
                                        it$iv2 = value$iv2;
                                    }
                                    Function1 function1 = (Function1) it$iv2;
                                    $composer.endReplaceGroup();
                                    $composer.startReplaceGroup(844400370);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                                    boolean invalid$iv = $composer.changed(this.$storedKey$delegate);
                                    final MutableState<Boolean> mutableState3 = this.$isEditingKey$delegate;
                                    final MutableState<String> mutableState4 = this.$storedKey$delegate;
                                    final MutableState<String> mutableState5 = this.$editKeyValue$delegate;
                                    Object it$iv3 = $composer.rememberedValue();
                                    if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                                        Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$2$1$$ExternalSyntheticLambda2
                                            public final Object invoke() {
                                                return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass2.AnonymousClass1.invoke$lambda$5$lambda$4(mutableState3, mutableState4, mutableState5);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv3);
                                        it$iv3 = value$iv3;
                                    }
                                    Function0 function2 = (Function0) it$iv3;
                                    $composer.endReplaceGroup();
                                    $composer.startReplaceGroup(844405819);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                                    final MutableState<Boolean> mutableState6 = this.$isEditingKey$delegate;
                                    final MutableState<String> mutableState7 = this.$editKeyValue$delegate;
                                    final MutableState<Boolean> mutableState8 = this.$keyVisible$delegate;
                                    Object value$iv4 = $composer.rememberedValue();
                                    if (value$iv4 == Composer.Companion.getEmpty()) {
                                        value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$2$1$$ExternalSyntheticLambda3
                                            public final Object invoke() {
                                                return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass2.AnonymousClass1.invoke$lambda$7$lambda$6(mutableState6, mutableState7, mutableState8);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv4);
                                    }
                                    Function0 function3 = (Function0) value$iv4;
                                    $composer.endReplaceGroup();
                                    $composer.startReplaceGroup(844412818);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                                    boolean invalid$iv2 = $composer.changedInstance(this.$providerRepository) | $composer.changed(this.$instanceId) | $composer.changed(this.$storedKey$delegate) | $composer.changedInstance(this.$instance);
                                    final ProviderRepository providerRepository = this.$providerRepository;
                                    final String str = this.$instanceId;
                                    final ProviderInstance providerInstance = this.$instance;
                                    final MutableState<String> mutableState9 = this.$editKeyValue$delegate;
                                    final MutableState<String> mutableState10 = this.$storedKey$delegate;
                                    final MutableState<Boolean> mutableState11 = this.$isEditingKey$delegate;
                                    final MutableState<Boolean> mutableState12 = this.$keyVisible$delegate;
                                    Object it$iv4 = $composer.rememberedValue();
                                    if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                                        Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$2$1$$ExternalSyntheticLambda4
                                            public final Object invoke() {
                                                return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass2.AnonymousClass1.invoke$lambda$9$lambda$8(providerRepository, str, providerInstance, mutableState9, mutableState10, mutableState11, mutableState12);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv5);
                                        it$iv4 = value$iv5;
                                    }
                                    $composer.endReplaceGroup();
                                    ProviderDetailScreenKt.ApiKeyCredentialBlock(strProviderDetailScreen$lambda$26, zProviderDetailScreen$lambda$35, function0, zProviderDetailScreen$lambda$29, strProviderDetailScreen$lambda$32, function1, function2, function3, (Function0) it$iv4, $composer, 12779904);
                                    $composer.endReplaceGroup();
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
                        public static final Unit invoke$lambda$1$lambda$0(MutableState $keyVisible$delegate) {
                            ProviderDetailScreenKt.ProviderDetailScreen$lambda$36($keyVisible$delegate, !ProviderDetailScreenKt.ProviderDetailScreen$lambda$35($keyVisible$delegate));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(MutableState $editKeyValue$delegate, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            ProviderDetailScreenKt.ProviderDetailScreen$lambda$33($editKeyValue$delegate, it);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(MutableState $isEditingKey$delegate, MutableState $storedKey$delegate, MutableState $editKeyValue$delegate) {
                            ProviderDetailScreenKt.ProviderDetailScreen$lambda$30($isEditingKey$delegate, true);
                            ProviderDetailScreenKt.ProviderDetailScreen$lambda$33($editKeyValue$delegate, ProviderDetailScreenKt.ProviderDetailScreen$lambda$26($storedKey$delegate));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$7$lambda$6(MutableState $isEditingKey$delegate, MutableState $editKeyValue$delegate, MutableState $keyVisible$delegate) {
                            ProviderDetailScreenKt.ProviderDetailScreen$lambda$30($isEditingKey$delegate, false);
                            ProviderDetailScreenKt.ProviderDetailScreen$lambda$33($editKeyValue$delegate, "");
                            ProviderDetailScreenKt.ProviderDetailScreen$lambda$36($keyVisible$delegate, false);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$9$lambda$8(ProviderRepository $providerRepository, String $instanceId, ProviderInstance $instance, MutableState $editKeyValue$delegate, MutableState $storedKey$delegate, MutableState $isEditingKey$delegate, MutableState $keyVisible$delegate) {
                            $providerRepository.saveApiKey($instanceId, ProviderDetailScreenKt.ProviderDetailScreen$lambda$32($editKeyValue$delegate));
                            ProviderDetailScreenKt.ProviderDetailScreen$lambda$27($storedKey$delegate, ProviderDetailScreenKt.ProviderDetailScreen$lambda$32($editKeyValue$delegate));
                            AppLogger.INSTANCE.info(ProviderDetailScreenKt.TAG, "Saved API key for " + $instance.getId());
                            ProviderDetailScreenKt.ProviderDetailScreen$lambda$30($isEditingKey$delegate, false);
                            ProviderDetailScreenKt.ProviderDetailScreen$lambda$33($editKeyValue$delegate, "");
                            ProviderDetailScreenKt.ProviderDetailScreen$lambda$36($keyVisible$delegate, false);
                            return Unit.INSTANCE;
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer2, int $changed2) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer2, "C262@14303L1774,262@14285L1792:ProviderDetailScreen.kt#jsbuih");
                        if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1589217914, $changed2, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous> (ProviderDetailScreen.kt:262)");
                            }
                            SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(-1371858908, true, new AnonymousClass1(isOAuthProvider, providerInstance2, providerRepository2, mutableState2, str3, mutableState3, mutableState4, mutableState5), $composer2, 54), $composer2, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, 3072, 4);
                $composer.startReplaceGroup(1118374401);
                ComposerKt.sourceInformation($composer, "311@16697L60,312@16784L81,314@16941L267,310@16655L553");
                if (isOAuthProvider && this.$instance.getProviderType() != ProviderType.githubCopilot) {
                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.provider_detail_manual_bearer_token, $composer, 0);
                    String str4 = StringResources_androidKt.stringResource(R.string.provider_detail_use_a_static_bearer_token_instead_of_the, $composer, 0) + "Useful with custom proxy endpoints.";
                    final ProviderInstance providerInstance3 = this.$instance;
                    SettingsComponentsKt.SettingsSection(strStringResource4, str4, null, ComposableLambdaKt.rememberComposableLambda(1658446050, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt.ProviderDetailScreen.9.3
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer2, int $changed2) {
                            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                            ComposerKt.sourceInformation($composer2, "C315@16977L217,315@16959L235:ProviderDetailScreen.kt#jsbuih");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1658446050, $changed2, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous> (ProviderDetailScreen.kt:315)");
                                }
                                final ProviderInstance providerInstance4 = providerInstance3;
                                SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(206112128, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt.ProviderDetailScreen.9.3.1
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(ColumnScope $this$SettingsCardBlock, Composer $composer3, int $changed3) {
                                        Intrinsics.checkNotNullParameter($this$SettingsCardBlock, "$this$SettingsCardBlock");
                                        ComposerKt.sourceInformation($composer3, "C318@17146L7,316@16999L177:ProviderDetailScreen.kt#jsbuih");
                                        if (($changed3 & 17) != 16 || !$composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(206112128, $changed3, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:316)");
                                            }
                                            ProviderInstance providerInstance5 = providerInstance4;
                                            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
                                            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                            Object objConsume = $composer3.consume(this_$iv);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ProviderDetailScreenKt.ManualBearerTokenSection(providerInstance5, (Context) objConsume, $composer3, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer3.skipToGroupEnd();
                                    }
                                }, $composer2, 54), $composer2, 48, 1);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, 3072, 4);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(1118403200);
                ComposerKt.sourceInformation($composer, "326@17393L56,326@17451L5771,326@17368L5854");
                if (this.$instance.getProviderType() != ProviderType.openRouter) {
                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.provider_detail_custom_api_base, $composer, 0), null, null, ComposableLambdaKt.rememberComposableLambda(-208348021, true, new AnonymousClass4(this.$instance, this.$providerRepository, this.$customBaseURL$delegate, this.$appendV1Suffix$delegate, this.$customUserAgent$delegate), $composer, 54), $composer, 3072, 6);
                }
                $composer.endReplaceGroup();
                NetworkSettingsScreenKt.ProviderNetworkRouteSection(this.$instance.getId(), $composer, 0);
                $composer.startReplaceGroup(1118599952);
                ComposerKt.sourceInformation($composer, "441@23786L51,447@24127L1322,440@23744L1705");
                if (this.$instance.getProviderType() == ProviderType.openAI && this.$instance.getCredentialType() != ProviderCredential.oauth) {
                    String strStringResource5 = StringResources_androidKt.stringResource(R.string.provider_detail_api_format, $composer, 0);
                    if (this.$instance.getUseResponsesAPI()) {
                        $composer.startReplaceGroup(317121538);
                        ComposerKt.sourceInformation($composer, "443@23916L68");
                        strStringResource = StringResources_androidKt.stringResource(R.string.provider_detail_api_format_footer_responses, $composer, 0);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(317234471);
                        ComposerKt.sourceInformation($composer, "445@24030L63");
                        strStringResource = StringResources_androidKt.stringResource(R.string.provider_detail_api_format_footer_chat, $composer, 0);
                        $composer.endReplaceGroup();
                    }
                    final ProviderInstance providerInstance4 = this.$instance;
                    final ProviderRepository providerRepository3 = this.$providerRepository;
                    SettingsComponentsKt.SettingsSection(strStringResource5, strStringResource, null, ComposableLambdaKt.rememberComposableLambda(1086070826, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt.ProviderDetailScreen.9.5
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer2, int $changed2) {
                            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                            ComposerKt.sourceInformation($composer2, "C448@24163L1272,448@24145L1290:ProviderDetailScreen.kt#jsbuih");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1086070826, $changed2, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous> (ProviderDetailScreen.kt:448)");
                                }
                                final ProviderInstance providerInstance5 = providerInstance4;
                                final ProviderRepository providerRepository4 = providerRepository3;
                                SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(1257542984, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt.ProviderDetailScreen.9.5.1

                                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$5$1$1, reason: invalid class name and collision with other inner class name */
                                    /* JADX INFO: compiled from: ProviderDetailScreen.kt */
                                    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                                    static final class C00361 implements Function3<SingleChoiceSegmentedButtonRowScope, Composer, Integer, Unit> {
                                        final /* synthetic */ ProviderInstance $instance;
                                        final /* synthetic */ ProviderRepository $providerRepository;

                                        C00361(ProviderInstance providerInstance, ProviderRepository providerRepository) {
                                            this.$instance = providerInstance;
                                            this.$providerRepository = providerRepository;
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                            invoke((SingleChoiceSegmentedButtonRowScope) p1, (Composer) p2, ((Number) p3).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(SingleChoiceSegmentedButtonRowScope $this$SingleChoiceSegmentedButtonRow, Composer $composer, int $changed) {
                                            Intrinsics.checkNotNullParameter($this$SingleChoiceSegmentedButtonRow, "$this$SingleChoiceSegmentedButtonRow");
                                            ComposerKt.sourceInformation($composer, "C452@24399L239,457@24700L31,450@24278L548,461@24971L239,466@25272L31,459@24851L544:ProviderDetailScreen.kt#jsbuih");
                                            int $dirty = $changed;
                                            if (($changed & 6) == 0) {
                                                $dirty |= $composer.changed($this$SingleChoiceSegmentedButtonRow) ? 4 : 2;
                                            }
                                            int $dirty2 = $dirty;
                                            if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-759666989, $dirty2, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:450)");
                                                }
                                                boolean z = !this.$instance.getUseResponsesAPI();
                                                $composer.startReplaceGroup(-1979747296);
                                                ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                                                boolean invalid$iv = $composer.changedInstance(this.$instance) | $composer.changedInstance(this.$providerRepository);
                                                final ProviderInstance providerInstance = this.$instance;
                                                final ProviderRepository providerRepository = this.$providerRepository;
                                                Object it$iv = $composer.rememberedValue();
                                                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$5$1$1$$ExternalSyntheticLambda0
                                                        public final Object invoke() {
                                                            return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass5.AnonymousClass1.C00361.invoke$lambda$1$lambda$0(providerInstance, providerRepository);
                                                        }
                                                    };
                                                    $composer.updateRememberedValue(value$iv);
                                                    it$iv = value$iv;
                                                }
                                                $composer.endReplaceGroup();
                                                SegmentedButtonKt.SegmentedButton($this$SingleChoiceSegmentedButtonRow, z, (Function0) it$iv, SegmentedButtonDefaults.INSTANCE.itemShape(0, 2, (CornerBasedShape) null, $composer, 3126, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, (Function2) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m388getLambda4$app_githubDebug(), $composer, $dirty2 & 14, 6, 504);
                                                boolean useResponsesAPI = this.$instance.getUseResponsesAPI();
                                                $composer.startReplaceGroup(-1979728992);
                                                ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                                                boolean invalid$iv2 = $composer.changedInstance(this.$instance) | $composer.changedInstance(this.$providerRepository);
                                                final ProviderInstance providerInstance2 = this.$instance;
                                                final ProviderRepository providerRepository2 = this.$providerRepository;
                                                Object it$iv2 = $composer.rememberedValue();
                                                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                                                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$5$1$1$$ExternalSyntheticLambda1
                                                        public final Object invoke() {
                                                            return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass5.AnonymousClass1.C00361.invoke$lambda$3$lambda$2(providerInstance2, providerRepository2);
                                                        }
                                                    };
                                                    $composer.updateRememberedValue(value$iv2);
                                                    it$iv2 = value$iv2;
                                                }
                                                $composer.endReplaceGroup();
                                                SegmentedButtonKt.SegmentedButton($this$SingleChoiceSegmentedButtonRow, useResponsesAPI, (Function0) it$iv2, SegmentedButtonDefaults.INSTANCE.itemShape(1, 2, (CornerBasedShape) null, $composer, 3126, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, (Function2) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m389getLambda5$app_githubDebug(), $composer, $dirty2 & 14, 6, 504);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer.skipToGroupEnd();
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final Unit invoke$lambda$1$lambda$0(ProviderInstance $instance, ProviderRepository $providerRepository) {
                                            if ($instance.getUseResponsesAPI()) {
                                                $providerRepository.updateInstance($instance.copy((8189 & 1) != 0 ? $instance.id : null, (8189 & 2) != 0 ? $instance.label : null, (8189 & 4) != 0 ? $instance.providerType : null, (8189 & 8) != 0 ? $instance.credentialType : null, (8189 & 16) != 0 ? $instance.isEnabled : false, (8189 & 32) != 0 ? $instance.createdAt : 0L, (8189 & 64) != 0 ? $instance.customBaseURL : null, (8189 & 128) != 0 ? $instance.appendV1Suffix : false, (8189 & 256) != 0 ? $instance.customUserAgent : null, (8189 & 512) != 0 ? $instance.useResponsesAPI : false, (8189 & 1024) != 0 ? $instance.imageEndpointMode : null, (8189 & 2048) != 0 ? $instance.imageEndpointResolved : null, (8189 & HeadlessRenderHost.MAX_EDGE_PX) != 0 ? $instance.azureMode : false));
                                            }
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final Unit invoke$lambda$3$lambda$2(ProviderInstance $instance, ProviderRepository $providerRepository) {
                                            if (!$instance.getUseResponsesAPI()) {
                                                $providerRepository.updateInstance($instance.copy((8189 & 1) != 0 ? $instance.id : null, (8189 & 2) != 0 ? $instance.label : null, (8189 & 4) != 0 ? $instance.providerType : null, (8189 & 8) != 0 ? $instance.credentialType : null, (8189 & 16) != 0 ? $instance.isEnabled : false, (8189 & 32) != 0 ? $instance.createdAt : 0L, (8189 & 64) != 0 ? $instance.customBaseURL : null, (8189 & 128) != 0 ? $instance.appendV1Suffix : false, (8189 & 256) != 0 ? $instance.customUserAgent : null, (8189 & 512) != 0 ? $instance.useResponsesAPI : true, (8189 & 1024) != 0 ? $instance.imageEndpointMode : null, (8189 & 2048) != 0 ? $instance.imageEndpointResolved : null, (8189 & HeadlessRenderHost.MAX_EDGE_PX) != 0 ? $instance.azureMode : false));
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(ColumnScope $this$SettingsCardBlock, Composer $composer3, int $changed3) {
                                        Intrinsics.checkNotNullParameter($this$SettingsCardBlock, "$this$SettingsCardBlock");
                                        ComposerKt.sourceInformation($composer3, "C449@24252L1165,449@24185L1232:ProviderDetailScreen.kt#jsbuih");
                                        if (($changed3 & 17) != 16 || !$composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1257542984, $changed3, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:449)");
                                            }
                                            SegmentedButtonKt.SingleChoiceSegmentedButtonRow-uFdPcIQ(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, ComposableLambdaKt.rememberComposableLambda(-759666989, true, new C00361(providerInstance5, providerRepository4), $composer3, 54), $composer3, 390, 2);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer3.skipToGroupEnd();
                                    }
                                }, $composer2, 54), $composer2, 48, 1);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, 3072, 4);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(1118668302);
                ComposerKt.sourceInformation($composer, "480@25932L39");
                if (this.$instance.getProviderType() == ProviderType.openAI && this.$instance.getCredentialType() != ProviderCredential.oauth) {
                    ProviderDetailScreenKt.ResponseIdleTimeoutSection(this.$instance.getId(), $composer, 0);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(1118688566);
                ComposerKt.sourceInformation($composer, "490@26468L53,491@26548L60,492@26624L484,489@26426L682");
                if (this.$instance.getSupportsAzureMode()) {
                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.provider_detail_azure_openai, $composer, 0), StringResources_androidKt.stringResource(R.string.provider_detail_azure_openai_footer, $composer, 0), null, ComposableLambdaKt.rememberComposableLambda(-620058776, true, new AnonymousClass6(this.$instance, this.$providerRepository), $composer, 54), $composer, 3072, 4);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(1118727410);
                ComposerKt.sourceInformation($composer, "530@28807L2921,513@27591L4137");
                if (this.$instance.getSupportsImageEndpointSetting()) {
                    final ImageEndpointMode mode = this.$instance.getImageEndpointMode();
                    switch (WhenMappings.$EnumSwitchMapping$0[mode.ordinal()]) {
                        case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                            if (this.$instance.getImageEndpointResolved() != null) {
                                String resolved = this.$instance.getImageEndpointResolved() == ImageEndpointMode.imagesGenerations ? "/v1/images/generations" : "/v1/chat/completions";
                                str2 = "Auto: tries /v1/images/generations first, falls back to /v1/chat/completions. Last successful endpoint: " + resolved + ".";
                            } else {
                                str2 = "Auto: tries /v1/images/generations first, falls back to /v1/chat/completions. Caches the working endpoint after the first call.";
                            }
                            break;
                        case 2:
                            str2 = "Always use /v1/images/generations.";
                            break;
                        case LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD /* 3 */:
                            str2 = "Always use /v1/chat/completions (multimodal output).";
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    final ProviderRepository providerRepository4 = this.$providerRepository;
                    final ProviderInstance providerInstance5 = this.$instance;
                    SettingsComponentsKt.SettingsSection("Image Generation", str2, null, ComposableLambdaKt.rememberComposableLambda(674360071, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt.ProviderDetailScreen.9.7
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer2, int $changed2) {
                            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                            ComposerKt.sourceInformation($composer2, "C531@28843L2871,531@28825L2889:ProviderDetailScreen.kt#jsbuih");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(674360071, $changed2, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous> (ProviderDetailScreen.kt:531)");
                                }
                                final ImageEndpointMode imageEndpointMode = mode;
                                final ProviderRepository providerRepository5 = providerRepository4;
                                final ProviderInstance providerInstance6 = providerInstance5;
                                SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(845832229, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt.ProviderDetailScreen.9.7.1

                                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$7$1$1, reason: invalid class name and collision with other inner class name */
                                    /* JADX INFO: compiled from: ProviderDetailScreen.kt */
                                    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                                    static final class C00371 implements Function3<SingleChoiceSegmentedButtonRowScope, Composer, Integer, Unit> {
                                        final /* synthetic */ ProviderInstance $instance;
                                        final /* synthetic */ ImageEndpointMode $mode;
                                        final /* synthetic */ ProviderRepository $providerRepository;

                                        C00371(ImageEndpointMode imageEndpointMode, ProviderRepository providerRepository, ProviderInstance providerInstance) {
                                            this.$mode = imageEndpointMode;
                                            this.$providerRepository = providerRepository;
                                            this.$instance = providerInstance;
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                            invoke((SingleChoiceSegmentedButtonRowScope) p1, (Composer) p2, ((Number) p3).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(SingleChoiceSegmentedButtonRowScope $this$SingleChoiceSegmentedButtonRow, Composer $composer, int $changed) {
                                            Intrinsics.checkNotNullParameter($this$SingleChoiceSegmentedButtonRow, "$this$SingleChoiceSegmentedButtonRow");
                                            ComposerKt.sourceInformation($composer, "C535@29113L488,544@29663L31,533@28958L780,548@29931L688,559@30681L31,546@29763L999,563@30953L584,573@31599L31,561@30787L887:ProviderDetailScreen.kt#jsbuih");
                                            int $dirty = $changed;
                                            if (($changed & 6) == 0) {
                                                $dirty |= $composer.changed($this$SingleChoiceSegmentedButtonRow) ? 4 : 2;
                                            }
                                            int $dirty2 = $dirty;
                                            if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1171377744, $dirty2, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:533)");
                                                }
                                                boolean z = this.$mode == ImageEndpointMode.auto;
                                                $composer.startReplaceGroup(-1979596199);
                                                ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                                                boolean invalid$iv = $composer.changed(this.$mode) | $composer.changedInstance(this.$providerRepository) | $composer.changedInstance(this.$instance);
                                                final ImageEndpointMode imageEndpointMode = this.$mode;
                                                final ProviderRepository providerRepository = this.$providerRepository;
                                                final ProviderInstance providerInstance = this.$instance;
                                                Object it$iv = $composer.rememberedValue();
                                                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$7$1$1$$ExternalSyntheticLambda0
                                                        public final Object invoke() {
                                                            return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass7.AnonymousClass1.C00371.invoke$lambda$1$lambda$0(imageEndpointMode, providerRepository, providerInstance);
                                                        }
                                                    };
                                                    $composer.updateRememberedValue(value$iv);
                                                    it$iv = value$iv;
                                                }
                                                $composer.endReplaceGroup();
                                                SegmentedButtonKt.SegmentedButton($this$SingleChoiceSegmentedButtonRow, z, (Function0) it$iv, SegmentedButtonDefaults.INSTANCE.itemShape(0, 3, (CornerBasedShape) null, $composer, 3126, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, (Function2) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m390getLambda6$app_githubDebug(), $composer, $dirty2 & 14, 6, 504);
                                                boolean z2 = this.$mode == ImageEndpointMode.imagesGenerations;
                                                $composer.startReplaceGroup(-1979569823);
                                                ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                                                boolean invalid$iv2 = $composer.changed(this.$mode) | $composer.changedInstance(this.$providerRepository) | $composer.changedInstance(this.$instance);
                                                final ImageEndpointMode imageEndpointMode2 = this.$mode;
                                                final ProviderRepository providerRepository2 = this.$providerRepository;
                                                final ProviderInstance providerInstance2 = this.$instance;
                                                Object it$iv2 = $composer.rememberedValue();
                                                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                                                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$7$1$1$$ExternalSyntheticLambda1
                                                        public final Object invoke() {
                                                            return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass7.AnonymousClass1.C00371.invoke$lambda$3$lambda$2(imageEndpointMode2, providerRepository2, providerInstance2);
                                                        }
                                                    };
                                                    $composer.updateRememberedValue(value$iv2);
                                                    it$iv2 = value$iv2;
                                                }
                                                $composer.endReplaceGroup();
                                                SegmentedButtonKt.SegmentedButton($this$SingleChoiceSegmentedButtonRow, z2, (Function0) it$iv2, SegmentedButtonDefaults.INSTANCE.itemShape(1, 3, (CornerBasedShape) null, $composer, 3126, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, (Function2) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m391getLambda7$app_githubDebug(), $composer, $dirty2 & 14, 6, 504);
                                                boolean z3 = this.$mode == ImageEndpointMode.chatCompletions;
                                                $composer.startReplaceGroup(-1979537223);
                                                ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                                                boolean invalid$iv3 = $composer.changed(this.$mode) | $composer.changedInstance(this.$providerRepository) | $composer.changedInstance(this.$instance);
                                                final ImageEndpointMode imageEndpointMode3 = this.$mode;
                                                final ProviderRepository providerRepository3 = this.$providerRepository;
                                                final ProviderInstance providerInstance3 = this.$instance;
                                                Object it$iv3 = $composer.rememberedValue();
                                                if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                                                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$7$1$1$$ExternalSyntheticLambda2
                                                        public final Object invoke() {
                                                            return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass7.AnonymousClass1.C00371.invoke$lambda$5$lambda$4(imageEndpointMode3, providerRepository3, providerInstance3);
                                                        }
                                                    };
                                                    $composer.updateRememberedValue(value$iv3);
                                                    it$iv3 = value$iv3;
                                                }
                                                $composer.endReplaceGroup();
                                                SegmentedButtonKt.SegmentedButton($this$SingleChoiceSegmentedButtonRow, z3, (Function0) it$iv3, SegmentedButtonDefaults.INSTANCE.itemShape(2, 3, (CornerBasedShape) null, $composer, 3126, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, (Function2) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m392getLambda8$app_githubDebug(), $composer, $dirty2 & 14, 6, 504);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer.skipToGroupEnd();
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final Unit invoke$lambda$1$lambda$0(ImageEndpointMode $mode, ProviderRepository $providerRepository, ProviderInstance $instance) {
                                            if ($mode != ImageEndpointMode.auto) {
                                                $providerRepository.updateInstance($instance.copy((8189 & 1) != 0 ? $instance.id : null, (8189 & 2) != 0 ? $instance.label : null, (8189 & 4) != 0 ? $instance.providerType : null, (8189 & 8) != 0 ? $instance.credentialType : null, (8189 & 16) != 0 ? $instance.isEnabled : false, (8189 & 32) != 0 ? $instance.createdAt : 0L, (8189 & 64) != 0 ? $instance.customBaseURL : null, (8189 & 128) != 0 ? $instance.appendV1Suffix : false, (8189 & 256) != 0 ? $instance.customUserAgent : null, (8189 & 512) != 0 ? $instance.useResponsesAPI : false, (8189 & 1024) != 0 ? $instance.imageEndpointMode : ImageEndpointMode.auto, (8189 & 2048) != 0 ? $instance.imageEndpointResolved : null, (8189 & HeadlessRenderHost.MAX_EDGE_PX) != 0 ? $instance.azureMode : false));
                                            }
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final Unit invoke$lambda$3$lambda$2(ImageEndpointMode $mode, ProviderRepository $providerRepository, ProviderInstance $instance) {
                                            if ($mode != ImageEndpointMode.imagesGenerations) {
                                                $providerRepository.updateInstance($instance.copy((8189 & 1) != 0 ? $instance.id : null, (8189 & 2) != 0 ? $instance.label : null, (8189 & 4) != 0 ? $instance.providerType : null, (8189 & 8) != 0 ? $instance.credentialType : null, (8189 & 16) != 0 ? $instance.isEnabled : false, (8189 & 32) != 0 ? $instance.createdAt : 0L, (8189 & 64) != 0 ? $instance.customBaseURL : null, (8189 & 128) != 0 ? $instance.appendV1Suffix : false, (8189 & 256) != 0 ? $instance.customUserAgent : null, (8189 & 512) != 0 ? $instance.useResponsesAPI : false, (8189 & 1024) != 0 ? $instance.imageEndpointMode : ImageEndpointMode.imagesGenerations, (8189 & 2048) != 0 ? $instance.imageEndpointResolved : null, (8189 & HeadlessRenderHost.MAX_EDGE_PX) != 0 ? $instance.azureMode : false));
                                            }
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final Unit invoke$lambda$5$lambda$4(ImageEndpointMode $mode, ProviderRepository $providerRepository, ProviderInstance $instance) {
                                            if ($mode != ImageEndpointMode.chatCompletions) {
                                                $providerRepository.updateInstance($instance.copy((8189 & 1) != 0 ? $instance.id : null, (8189 & 2) != 0 ? $instance.label : null, (8189 & 4) != 0 ? $instance.providerType : null, (8189 & 8) != 0 ? $instance.credentialType : null, (8189 & 16) != 0 ? $instance.isEnabled : false, (8189 & 32) != 0 ? $instance.createdAt : 0L, (8189 & 64) != 0 ? $instance.customBaseURL : null, (8189 & 128) != 0 ? $instance.appendV1Suffix : false, (8189 & 256) != 0 ? $instance.customUserAgent : null, (8189 & 512) != 0 ? $instance.useResponsesAPI : false, (8189 & 1024) != 0 ? $instance.imageEndpointMode : ImageEndpointMode.chatCompletions, (8189 & 2048) != 0 ? $instance.imageEndpointResolved : null, (8189 & HeadlessRenderHost.MAX_EDGE_PX) != 0 ? $instance.azureMode : false));
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(ColumnScope $this$SettingsCardBlock, Composer $composer3, int $changed3) {
                                        Intrinsics.checkNotNullParameter($this$SettingsCardBlock, "$this$SettingsCardBlock");
                                        ComposerKt.sourceInformation($composer3, "C532@28932L2764,532@28865L2831:ProviderDetailScreen.kt#jsbuih");
                                        if (($changed3 & 17) != 16 || !$composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(845832229, $changed3, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:532)");
                                            }
                                            SegmentedButtonKt.SingleChoiceSegmentedButtonRow-uFdPcIQ(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, ComposableLambdaKt.rememberComposableLambda(-1171377744, true, new C00371(imageEndpointMode, providerRepository5, providerInstance6), $composer3, 54), $composer3, 390, 2);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer3.skipToGroupEnd();
                                    }
                                }, $composer2, 54), $composer2, 48, 1);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, 3078, 4);
                }
                $composer.endReplaceGroup();
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.provider_detail_status, $composer, 0), null, null, ComposableLambdaKt.rememberComposableLambda(-294799067, true, new AnonymousClass8(this.$providerRepository, this.$instance, this.$isEnabled$delegate), $composer, 54), $composer, 3072, 6);
                ProviderQuotaSectionKt.ProviderQuotaSection(this.$instance, $composer, 0);
                $composer.startReplaceGroup(1118904437);
                ComposerKt.sourceInformation($composer, "607@33218L790,607@33187L821");
                if (this.$providerRepository.hasVoiceModels(this.$instance.getId())) {
                    SettingsComponentsKt.SettingsSection(null, null, null, ComposableLambdaKt.rememberComposableLambda(1968778918, true, new C00389(this.$onVoiceServiceClick, this.$instance, this.$providerRepository), $composer, 54), $composer, 3078, 6);
                }
                $composer.endReplaceGroup();
                ThinkingRulesSectionKt.ThinkingRulesSection(this.$instance, this.$providerRepository, $composer, 0);
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.provider_detail_models_count_header, new Object[]{Integer.valueOf(this.$entries.size())}, $composer, 0), null, null, ComposableLambdaKt.rememberComposableLambda(999619780, true, new AnonymousClass10(this.$scope, this.$providerRepository, this.$instance, this.$entries, this.$visibleEntries, this.$hiddenEntries, this.$hiddenExpanded$delegate, this.$isRefreshing$delegate, this.$refreshOutcome$delegate, this.$refreshAuthError$delegate, this.$detailContext, this.$testingAll$delegate, this.$testingIds$delegate, this.$freeRule, this.$paidEntries, this.$connTesting$delegate, this.$testResults$delegate, this.$showPaid$delegate, this.$onModelEntryClick, this.$menuEntryId$delegate, this.$testOne, this.$entryToDelete$delegate), $composer, 54), $composer, 3072, 6);
                MinisButtonKt.MinisOutlinedButton(this.$onAddCustomModel, PaddingKt.padding-qDBjuR0$default(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null), 0.0f, Dp.constructor-impl(20), 0.0f, 0.0f, 13, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m368getLambda14$app_githubDebug(), $composer, 805306416, 508);
                $composer.startReplaceGroup(1119588335);
                ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                final MutableState<Boolean> mutableState6 = this.$showDeleteDialog$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ProviderDetailScreenKt.AnonymousClass9.invoke$lambda$1$lambda$0(mutableState6);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisButton((Function0) it$iv, PaddingKt.padding-qDBjuR0$default(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null), 0.0f, Dp.constructor-impl(20), 0.0f, 0.0f, 13, (Object) null), false, (Shape) null, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError-0d7_KjU(), 0L, 0L, 0L, $composer, ButtonDefaults.$stable << 12, 14), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m369getLambda15$app_githubDebug(), $composer, 805306422, 492);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32)), $composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$4, reason: invalid class name */
        /* JADX INFO: compiled from: ProviderDetailScreen.kt */
        @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $appendV1Suffix$delegate;
            final /* synthetic */ MutableState<String> $customBaseURL$delegate;
            final /* synthetic */ MutableState<String> $customUserAgent$delegate;
            final /* synthetic */ ProviderInstance $instance;
            final /* synthetic */ ProviderRepository $providerRepository;

            AnonymousClass4(ProviderInstance providerInstance, ProviderRepository providerRepository, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3) {
                this.$instance = providerInstance;
                this.$providerRepository = providerRepository;
                this.$customBaseURL$delegate = mutableState;
                this.$appendV1Suffix$delegate = mutableState2;
                this.$customUserAgent$delegate = mutableState3;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                Function0 factory$iv$iv$iv;
                Function0 factory$iv$iv$iv2;
                Function0 factory$iv$iv$iv3;
                Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                ComposerKt.sourceInformation($composer, "C329@17604L489,341@18280L11,338@18110L234,349@18770L726,369@19683L11,366@19513L234,405@21933L1095,404@21881L1327:ProviderDetailScreen.kt#jsbuih");
                if (($changed & 17) == 16 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-208348021, $changed, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous> (ProviderDetailScreen.kt:329)");
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(8));
                final MutableState<String> mutableState = this.$customBaseURL$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $i$f$Column = $changed$iv$iv << 6;
                int $changed$iv$iv$iv = ($i$f$Column & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv4;
                    $composer.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv4;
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
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 409283865, "C334@17909L70,332@17804L22,330@17699L376:ProviderDetailScreen.kt#jsbuih");
                String strProviderDetailScreen$lambda$41 = ProviderDetailScreenKt.ProviderDetailScreen$lambda$41(mutableState);
                String strStringResource = StringResources_androidKt.stringResource(R.string.provider_detail_https_api_example_placeholder, $composer, 0);
                Modifier modifierBringIntoViewOnFocus = BringIntoViewOnFocusKt.bringIntoViewOnFocus(Modifier.Companion);
                $composer.startReplaceGroup(844489704);
                ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                Object value$iv = $composer.rememberedValue();
                if (value$iv == Composer.Companion.getEmpty()) {
                    value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$4$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass4.invoke$lambda$2$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                $composer.endReplaceGroup();
                SectionTextFieldKt.SectionTextField-izyzRew(strProviderDetailScreen$lambda$41, (Function1) value$iv, (Modifier) null, strStringResource, false, true, false, false, 0, (KeyboardOptions) null, (KeyboardActions) null, (VisualTransformation) null, (Function2) null, (TextStyle) null, modifierBringIntoViewOnFocus, (Color) null, 0.0f, $composer, 196656, 0, 114644);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16), 0.0f, 2, (Object) null), Dp.constructor-impl((float) 0.5d), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 54, 0);
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44), 0.0f, 2, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                final MutableState<Boolean> mutableState2 = this.$appendV1Suffix$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv2 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv5;
                    $composer.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv5;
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
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((390 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u245 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 410639123, "C357@19101L55,358@19204L10,356@19064L239,363@19432L23,361@19324L154:ProviderDetailScreen.kt#jsbuih");
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.provider_detail_auto_append_v1, $composer, 0), RowScope.weight$default($this$invoke_u24lambda_u245, Modifier.Companion, 1.0f, false, 2, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge(), $composer, 0, 0, 65532);
                boolean zProviderDetailScreen$lambda$44 = ProviderDetailScreenKt.ProviderDetailScreen$lambda$44(mutableState2);
                $composer.startReplaceGroup(844541801);
                ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                Object value$iv2 = $composer.rememberedValue();
                if (value$iv2 == Composer.Companion.getEmpty()) {
                    value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$4$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass4.invoke$lambda$5$lambda$4$lambda$3(mutableState2, ((Boolean) obj).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                }
                $composer.endReplaceGroup();
                SettingsComponentsKt.SettingsSwitch(zProviderDetailScreen$lambda$44, (Function1) value$iv2, null, false, null, $composer, 48, 28);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16), 0.0f, 2, (Object) null), Dp.constructor-impl((float) 0.5d), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 54, 0);
                boolean showUserAgentField = this.$instance.getProviderType() == ProviderType.openAI || this.$instance.getProviderType() == ProviderType.anthropic;
                $composer.startReplaceGroup(321760046);
                ComposerKt.sourceInformation($composer, "383@20671L748,399@21622L11,396@21440L250");
                if (showUserAgentField) {
                    Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(8));
                    final MutableState<String> mutableState3 = this.$customUserAgent$delegate;
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv3 = (6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                    Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        factory$iv$iv$iv3 = factory$iv$iv$iv6;
                        $composer.createNode(factory$iv$iv$iv3);
                    } else {
                        factory$iv$iv$iv3 = factory$iv$iv$iv6;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    int i6 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 412338078, "C385@20811L58,386@20921L10,384@20770L198,392@21223L70,390@21108L24,388@20993L404:ProviderDetailScreen.kt#jsbuih");
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.provider_detail_custom_user_agent, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge(), $composer, 0, 0, 65534);
                    String strProviderDetailScreen$lambda$47 = ProviderDetailScreenKt.ProviderDetailScreen$lambda$47(mutableState3);
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.provider_detail_custom_user_agent_placeholder, $composer, 0);
                    Modifier modifierBringIntoViewOnFocus2 = BringIntoViewOnFocusKt.bringIntoViewOnFocus(Modifier.Companion);
                    $composer.startReplaceGroup(844595434);
                    ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                    Object value$iv3 = $composer.rememberedValue();
                    if (value$iv3 == Composer.Companion.getEmpty()) {
                        value$iv3 = new Function1() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$4$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass4.invoke$lambda$8$lambda$7$lambda$6(mutableState3, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                    }
                    $composer.endReplaceGroup();
                    SectionTextFieldKt.SectionTextField-izyzRew(strProviderDetailScreen$lambda$47, (Function1) value$iv3, (Modifier) null, strStringResource2, false, true, false, false, 0, (KeyboardOptions) null, (KeyboardActions) null, (VisualTransformation) null, (Function2) null, (TextStyle) null, modifierBringIntoViewOnFocus2, (Color) null, 0.0f, $composer, 196656, 0, 114644);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16), 0.0f, 2, (Object) null), Dp.constructor-impl((float) 0.5d), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 54, 0);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(321801914);
                ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$providerRepository) | $composer.changedInstance(this.$instance);
                final ProviderRepository providerRepository = this.$providerRepository;
                final ProviderInstance providerInstance = this.$instance;
                final MutableState<String> mutableState4 = this.$customBaseURL$delegate;
                final MutableState<Boolean> mutableState5 = this.$appendV1Suffix$delegate;
                final MutableState<String> mutableState6 = this.$customUserAgent$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$4$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass4.invoke$lambda$14$lambda$13(providerRepository, providerInstance, mutableState4, mutableState5, mutableState6);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                    it$iv = value$iv4;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisSmallTextButton((Function0) it$iv, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m385getLambda3$app_githubDebug(), $composer, 805306416, 508);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $customBaseURL$delegate, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ProviderDetailScreenKt.ProviderDetailScreen$lambda$42($customBaseURL$delegate, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$4$lambda$3(MutableState $appendV1Suffix$delegate, boolean it) {
                ProviderDetailScreenKt.ProviderDetailScreen$lambda$45($appendV1Suffix$delegate, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$8$lambda$7$lambda$6(MutableState $customUserAgent$delegate, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ProviderDetailScreenKt.ProviderDetailScreen$lambda$48($customUserAgent$delegate, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$14$lambda$13(ProviderRepository $providerRepository, ProviderInstance $instance, MutableState $customBaseURL$delegate, MutableState $appendV1Suffix$delegate, MutableState $customUserAgent$delegate) {
                String strProviderDetailScreen$lambda$41 = ProviderDetailScreenKt.ProviderDetailScreen$lambda$41($customBaseURL$delegate);
                String str = null;
                if (StringsKt.isBlank(strProviderDetailScreen$lambda$41)) {
                    strProviderDetailScreen$lambda$41 = null;
                }
                String str2 = strProviderDetailScreen$lambda$41;
                boolean zProviderDetailScreen$lambda$44 = ProviderDetailScreenKt.ProviderDetailScreen$lambda$44($appendV1Suffix$delegate);
                String strProviderDetailScreen$lambda$47 = ProviderDetailScreenKt.ProviderDetailScreen$lambda$47($customUserAgent$delegate);
                if (!StringsKt.isBlank(strProviderDetailScreen$lambda$47)) {
                    str = strProviderDetailScreen$lambda$47;
                }
                $providerRepository.updateInstance($instance.copy((8189 & 1) != 0 ? $instance.id : null, (8189 & 2) != 0 ? $instance.label : null, (8189 & 4) != 0 ? $instance.providerType : null, (8189 & 8) != 0 ? $instance.credentialType : null, (8189 & 16) != 0 ? $instance.isEnabled : false, (8189 & 32) != 0 ? $instance.createdAt : 0L, (8189 & 64) != 0 ? $instance.customBaseURL : str2, (8189 & 128) != 0 ? $instance.appendV1Suffix : zProviderDetailScreen$lambda$44, (8189 & 256) != 0 ? $instance.customUserAgent : str, (8189 & 512) != 0 ? $instance.useResponsesAPI : false, (8189 & 1024) != 0 ? $instance.imageEndpointMode : null, (8189 & 2048) != 0 ? $instance.imageEndpointResolved : null, (8189 & HeadlessRenderHost.MAX_EDGE_PX) != 0 ? $instance.azureMode : false));
                AppLogger appLogger = AppLogger.INSTANCE;
                String id = $instance.getId();
                String strProviderDetailScreen$lambda$42 = ProviderDetailScreenKt.ProviderDetailScreen$lambda$41($customBaseURL$delegate);
                String str3 = "<default>";
                if (StringsKt.isBlank(strProviderDetailScreen$lambda$42)) {
                    strProviderDetailScreen$lambda$42 = "<default>";
                }
                boolean zProviderDetailScreen$lambda$45 = ProviderDetailScreenKt.ProviderDetailScreen$lambda$44($appendV1Suffix$delegate);
                String strProviderDetailScreen$lambda$48 = ProviderDetailScreenKt.ProviderDetailScreen$lambda$47($customUserAgent$delegate);
                if (!StringsKt.isBlank(strProviderDetailScreen$lambda$48)) {
                    str3 = strProviderDetailScreen$lambda$48;
                }
                appLogger.info(ProviderDetailScreenKt.TAG, "Saved base URL for " + id + ": url='" + ((Object) strProviderDetailScreen$lambda$42) + "', appendV1=" + zProviderDetailScreen$lambda$45 + ", ua='" + ((Object) str3) + "'");
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$6, reason: invalid class name */
        /* JADX INFO: compiled from: ProviderDetailScreen.kt */
        @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
        static final class AnonymousClass6 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ ProviderInstance $instance;
            final /* synthetic */ ProviderRepository $providerRepository;

            AnonymousClass6(ProviderInstance providerInstance, ProviderRepository providerRepository) {
                this.$instance = providerInstance;
                this.$providerRepository = providerRepository;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                ComposerKt.sourceInformation($composer, "C494@26689L53,496@26832L202,493@26642L452:ProviderDetailScreen.kt#jsbuih");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-620058776, $changed, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous> (ProviderDetailScreen.kt:493)");
                    }
                    String strStringResource = StringResources_androidKt.stringResource(R.string.provider_detail_azure_openai, $composer, 0);
                    boolean azureMode = this.$instance.getAzureMode();
                    $composer.startReplaceGroup(321957789);
                    ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(this.$providerRepository) | $composer.changedInstance(this.$instance);
                    final ProviderRepository providerRepository = this.$providerRepository;
                    final ProviderInstance providerInstance = this.$instance;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$6$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass6.invoke$lambda$1$lambda$0(providerRepository, providerInstance, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource, null, azureMode, (Function1) it$iv, null, 0L, false, false, $composer, 12582912, 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(ProviderRepository $providerRepository, ProviderInstance $instance, boolean on) {
                $providerRepository.updateInstance($instance.copy((8189 & 1) != 0 ? $instance.id : null, (8189 & 2) != 0 ? $instance.label : null, (8189 & 4) != 0 ? $instance.providerType : null, (8189 & 8) != 0 ? $instance.credentialType : null, (8189 & 16) != 0 ? $instance.isEnabled : false, (8189 & 32) != 0 ? $instance.createdAt : 0L, (8189 & 64) != 0 ? $instance.customBaseURL : null, (8189 & 128) != 0 ? $instance.appendV1Suffix : false, (8189 & 256) != 0 ? $instance.customUserAgent : null, (8189 & 512) != 0 ? $instance.useResponsesAPI : false, (8189 & 1024) != 0 ? $instance.imageEndpointMode : null, (8189 & 2048) != 0 ? $instance.imageEndpointResolved : null, (8189 & HeadlessRenderHost.MAX_EDGE_PX) != 0 ? $instance.azureMode : on));
                AppLogger.INSTANCE.info(ProviderDetailScreenKt.TAG, "Set azureMode=" + on + " for " + $instance.getId());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$8, reason: invalid class name */
        /* JADX INFO: compiled from: ProviderDetailScreen.kt */
        @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
        static final class AnonymousClass8 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ ProviderInstance $instance;
            final /* synthetic */ MutableState<Boolean> $isEnabled$delegate;
            final /* synthetic */ ProviderRepository $providerRepository;

            AnonymousClass8(ProviderRepository providerRepository, ProviderInstance providerInstance, MutableState<Boolean> mutableState) {
                this.$providerRepository = providerRepository;
                this.$instance = providerInstance;
                this.$isEnabled$delegate = mutableState;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                ComposerKt.sourceInformation($composer, "C583@31951L48,585@32072L217,582@31908L433:ProviderDetailScreen.kt#jsbuih");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-294799067, $changed, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous> (ProviderDetailScreen.kt:582)");
                    }
                    String strStringResource = StringResources_androidKt.stringResource(R.string.provider_detail_enabled, $composer, 0);
                    boolean zProviderDetailScreen$lambda$38 = ProviderDetailScreenKt.ProviderDetailScreen$lambda$38(this.$isEnabled$delegate);
                    $composer.startReplaceGroup(322125484);
                    ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(this.$providerRepository) | $composer.changedInstance(this.$instance);
                    final ProviderRepository providerRepository = this.$providerRepository;
                    final ProviderInstance providerInstance = this.$instance;
                    final MutableState<Boolean> mutableState = this.$isEnabled$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$8$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass8.invoke$lambda$1$lambda$0(providerRepository, providerInstance, mutableState, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource, null, zProviderDetailScreen$lambda$38, (Function1) it$iv, null, 0L, false, false, $composer, 12582912, 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(ProviderRepository $providerRepository, ProviderInstance $instance, MutableState $isEnabled$delegate, boolean it) {
                ProviderDetailScreenKt.ProviderDetailScreen$lambda$39($isEnabled$delegate, it);
                $providerRepository.updateInstance($instance.copy((8189 & 1) != 0 ? $instance.id : null, (8189 & 2) != 0 ? $instance.label : null, (8189 & 4) != 0 ? $instance.providerType : null, (8189 & 8) != 0 ? $instance.credentialType : null, (8189 & 16) != 0 ? $instance.isEnabled : it, (8189 & 32) != 0 ? $instance.createdAt : 0L, (8189 & 64) != 0 ? $instance.customBaseURL : null, (8189 & 128) != 0 ? $instance.appendV1Suffix : false, (8189 & 256) != 0 ? $instance.customUserAgent : null, (8189 & 512) != 0 ? $instance.useResponsesAPI : false, (8189 & 1024) != 0 ? $instance.imageEndpointMode : null, (8189 & 2048) != 0 ? $instance.imageEndpointResolved : null, (8189 & HeadlessRenderHost.MAX_EDGE_PX) != 0 ? $instance.azureMode : false));
                AppLogger.INSTANCE.info(ProviderDetailScreenKt.TAG, "Set enabled=" + it + " for " + $instance.getId());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$9, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ProviderDetailScreen.kt */
        @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
        static final class C00389 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ ProviderInstance $instance;
            final /* synthetic */ Function1<String, Unit> $onVoiceServiceClick;
            final /* synthetic */ ProviderRepository $providerRepository;

            /* JADX WARN: Multi-variable type inference failed */
            C00389(Function1<? super String, Unit> function1, ProviderInstance providerInstance, ProviderRepository providerRepository) {
                this.$onVoiceServiceClick = function1;
                this.$instance = providerInstance;
                this.$providerRepository = providerRepository;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                ComposerKt.sourceInformation($composer, "C609@33277L47,610@33356L36,608@33236L758:ProviderDetailScreen.kt#jsbuih");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1968778918, $changed, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous> (ProviderDetailScreen.kt:608)");
                    }
                    String strStringResource = StringResources_androidKt.stringResource(R.string.voice_services_section, $composer, 0);
                    $composer.startReplaceGroup(322166391);
                    ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(this.$onVoiceServiceClick) | $composer.changedInstance(this.$instance);
                    final Function1<String, Unit> function1 = this.$onVoiceServiceClick;
                    final ProviderInstance providerInstance = this.$instance;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$9$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return ProviderDetailScreenKt.AnonymousClass9.C00389.invoke$lambda$1$lambda$0(function1, providerInstance);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    Function0 function0 = (Function0) it$iv;
                    $composer.endReplaceGroup();
                    SettingsComponentsKt.m682SettingsRowGQfvpZY(strStringResource, null, null, 0L, function0, false, false, 0L, this.$providerRepository.isVoiceShadowDisabled(this.$instance.getId()) ? ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m393getLambda9$app_githubDebug() : null, 0.0f, null, $composer, 1572864, 0, 1710);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(Function1 $onVoiceServiceClick, ProviderInstance $instance) {
                $onVoiceServiceClick.invoke($instance.getId());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10, reason: invalid class name */
        /* JADX INFO: compiled from: ProviderDetailScreen.kt */
        @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
        static final class AnonymousClass10 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $connTesting$delegate;
            final /* synthetic */ Context $detailContext;
            final /* synthetic */ List<ModelEntry> $entries;
            final /* synthetic */ MutableState<ModelEntry> $entryToDelete$delegate;
            final /* synthetic */ FreeModels.Rule $freeRule;
            final /* synthetic */ List<ModelEntry> $hiddenEntries;
            final /* synthetic */ MutableState<Boolean> $hiddenExpanded$delegate;
            final /* synthetic */ ProviderInstance $instance;
            final /* synthetic */ MutableState<Boolean> $isRefreshing$delegate;
            final /* synthetic */ MutableState<String> $menuEntryId$delegate;
            final /* synthetic */ Function1<String, Unit> $onModelEntryClick;
            final /* synthetic */ List<ModelEntry> $paidEntries;
            final /* synthetic */ ProviderRepository $providerRepository;
            final /* synthetic */ MutableState<Boolean> $refreshAuthError$delegate;
            final /* synthetic */ MutableState<ProviderRepository.ModelRefreshOutcome> $refreshOutcome$delegate;
            final /* synthetic */ CoroutineScope $scope;
            final /* synthetic */ MutableState<Boolean> $showPaid$delegate;
            final /* synthetic */ Function1<String, Unit> $testOne;
            final /* synthetic */ State<Map<String, ModelTester.Result>> $testResults$delegate;
            final /* synthetic */ MutableState<Boolean> $testingAll$delegate;
            final /* synthetic */ MutableState<Set<String>> $testingIds$delegate;
            final /* synthetic */ List<ModelEntry> $visibleEntries;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass10(CoroutineScope coroutineScope, ProviderRepository providerRepository, ProviderInstance providerInstance, List<ModelEntry> list, List<ModelEntry> list2, List<ModelEntry> list3, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<ProviderRepository.ModelRefreshOutcome> mutableState3, MutableState<Boolean> mutableState4, Context context, MutableState<Boolean> mutableState5, MutableState<Set<String>> mutableState6, FreeModels.Rule rule, List<ModelEntry> list4, MutableState<Boolean> mutableState7, State<? extends Map<String, ModelTester.Result>> state, MutableState<Boolean> mutableState8, Function1<? super String, Unit> function1, MutableState<String> mutableState9, Function1<? super String, Unit> function2, MutableState<ModelEntry> mutableState10) {
                this.$scope = coroutineScope;
                this.$providerRepository = providerRepository;
                this.$instance = providerInstance;
                this.$entries = list;
                this.$visibleEntries = list2;
                this.$hiddenEntries = list3;
                this.$hiddenExpanded$delegate = mutableState;
                this.$isRefreshing$delegate = mutableState2;
                this.$refreshOutcome$delegate = mutableState3;
                this.$refreshAuthError$delegate = mutableState4;
                this.$detailContext = context;
                this.$testingAll$delegate = mutableState5;
                this.$testingIds$delegate = mutableState6;
                this.$freeRule = rule;
                this.$paidEntries = list4;
                this.$connTesting$delegate = mutableState7;
                this.$testResults$delegate = state;
                this.$showPaid$delegate = mutableState8;
                this.$onModelEntryClick = function1;
                this.$menuEntryId$delegate = mutableState9;
                this.$testOne = function2;
                this.$entryToDelete$delegate = mutableState10;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                String strStringResource;
                String str;
                Function0 function0;
                int i;
                int i2;
                String str2;
                String str3;
                Function0 function1;
                Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                ComposerKt.sourceInformation($composer, "C637@34580L111,636@34543L2831,761@42140L9996,937@52581L80,938@52693L36,941@52853L365,936@52540L697:ProviderDetailScreen.kt#jsbuih");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$SettingsSection) ? 4 : 2;
                }
                int $dirty2 = $dirty;
                if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(999619780, $dirty2, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous> (ProviderDetailScreen.kt:636)");
                }
                String strStringResource2 = StringResources_androidKt.stringResource(ProviderDetailScreenKt.ProviderDetailScreen$lambda$73(this.$isRefreshing$delegate) ? R.string.provider_refreshing_models : R.string.provider_refresh_model_list, $composer, 0);
                ProviderRepository.ModelRefreshOutcome o = ProviderDetailScreenKt.ProviderDetailScreen$lambda$79(this.$refreshOutcome$delegate);
                $composer.startReplaceGroup(322211435);
                ComposerKt.sourceInformation($composer, "");
                if (o == null) {
                    str = null;
                } else {
                    String error = o.getVendorError();
                    if (error == null) {
                        $composer.startReplaceGroup(845035575);
                        ComposerKt.sourceInformation($composer, "641@34861L69");
                        strStringResource = StringResources_androidKt.stringResource(R.string.provider_refresh_result_ok, new Object[]{Integer.valueOf(o.getTotal()), Integer.valueOf(o.getAdded())}, $composer, 0);
                        $composer.endReplaceGroup();
                    } else if (o.getSource() == ProviderRepository.ModelRefreshSource.KEPT && o.getAdded() > 0) {
                        $composer.startReplaceGroup(845047482);
                        ComposerKt.sourceInformation($composer, "645@35233L72");
                        strStringResource = StringResources_androidKt.stringResource(R.string.provider_refresh_result_builtin, new Object[]{error, Integer.valueOf(o.getAdded())}, $composer, 0);
                        $composer.endReplaceGroup();
                    } else if (o.getSource() == ProviderRepository.ModelRefreshSource.KEPT) {
                        $composer.startReplaceGroup(845054414);
                        ComposerKt.sourceInformation($composer, "647@35450L60");
                        strStringResource = StringResources_androidKt.stringResource(R.string.provider_refresh_result_kept, new Object[]{error}, $composer, 0);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(845057403);
                        ComposerKt.sourceInformation($composer, "648@35543L73");
                        strStringResource = StringResources_androidKt.stringResource(R.string.provider_refresh_result_fallback, new Object[]{error, Integer.valueOf(o.getTotal())}, $composer, 0);
                        $composer.endReplaceGroup();
                    }
                    str = strStringResource;
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(322242118);
                ComposerKt.sourceInformation($composer, "654@35774L1159");
                if (ProviderDetailScreenKt.ProviderDetailScreen$lambda$73(this.$isRefreshing$delegate)) {
                    function0 = null;
                } else {
                    $composer.startReplaceGroup(322244890);
                    ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$providerRepository) | $composer.changedInstance(this.$instance);
                    final CoroutineScope coroutineScope = this.$scope;
                    final MutableState<Boolean> mutableState = this.$isRefreshing$delegate;
                    final MutableState<Boolean> mutableState2 = this.$refreshAuthError$delegate;
                    final MutableState<ProviderRepository.ModelRefreshOutcome> mutableState3 = this.$refreshOutcome$delegate;
                    final ProviderRepository providerRepository = this.$providerRepository;
                    final ProviderInstance providerInstance = this.$instance;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass10.invoke$lambda$2$lambda$1(coroutineScope, mutableState, mutableState2, mutableState3, providerRepository, providerInstance);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    function0 = (Function0) it$iv;
                }
                $composer.endReplaceGroup();
                this.$entries.isEmpty();
                String str4 = "CC(remember):ProviderDetailScreen.kt#9igjgp";
                SettingsComponentsKt.m682SettingsRowGQfvpZY(strStringResource2, str, null, 0L, function0, false, true, 0L, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m364getLambda10$app_githubDebug(), 0.0f, null, $composer, 100859904, 0, 1676);
                $composer.startReplaceGroup(322302211);
                ComposerKt.sourceInformation($composer, "*691@37794L21,695@38043L885,690@37722L1225,716@39437L15,716@39492L25,717@39582L27,714@39206L1885");
                ProviderInstance providerInstance2 = this.$instance;
                Context context = this.$detailContext;
                final List<ModelEntry> list = this.$visibleEntries;
                final MutableState<Boolean> mutableState4 = this.$testingAll$delegate;
                final CoroutineScope coroutineScope2 = this.$scope;
                final MutableState<Set<String>> mutableState5 = this.$testingIds$delegate;
                final ProviderRepository providerRepository2 = this.$providerRepository;
                FreeModels.Rule rule = this.$freeRule;
                List<ModelEntry> list2 = this.$paidEntries;
                MutableState<Boolean> mutableState6 = this.$connTesting$delegate;
                State<Map<String, ModelTester.Result>> state = this.$testResults$delegate;
                MutableState<Boolean> mutableState7 = this.$showPaid$delegate;
                GatewayHealth.State gh = GatewayHealth.INSTANCE.state(providerInstance2.getId());
                Pair pairGatewayStatus = GatewayKt.gatewayStatus(context, providerInstance2, gh, System.currentTimeMillis());
                String connLabel = (String) pairGatewayStatus.component1();
                ChipKind connKind = (ChipKind) pairGatewayStatus.component2();
                String strT = LangKt.t("连接", "Connection", $composer, 54);
                String lastCheck = gh.getLastCheck();
                $composer.startReplaceGroup(322310205);
                ComposerKt.sourceInformation($composer, "692@37896L27");
                if (lastCheck == null) {
                    lastCheck = LangKt.t("尚未测试", "Not tested yet", $composer, 54);
                }
                $composer.endReplaceGroup();
                final Context context2 = context;
                final ProviderInstance providerInstance3 = providerInstance2;
                SettingsComponentsKt.m682SettingsRowGQfvpZY(strT, StringsKt.take(lastCheck, 90), null, 0L, null, false, false, 0L, ComposableLambdaKt.rememberComposableLambda(-1591016272, true, new ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$1(connLabel, connKind, mutableState6, coroutineScope2, context, providerRepository2, providerInstance2), $composer, 54), 0.0f, null, $composer, 100884480, 0, 1740);
                List<ModelEntry> $this$mapNotNull$iv = list;
                int $i$f$mapNotNull = 0;
                Collection destination$iv$iv = new ArrayList();
                Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
                int $i$f$mapNotNullTo = 0;
                for (Object element$iv$iv$iv : $this$mapNotNullTo$iv$iv) {
                    ModelEntry it = (ModelEntry) element$iv$iv$iv;
                    Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                    int $i$f$mapNotNull2 = $i$f$mapNotNull;
                    Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
                    int $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
                    ModelTester.Result result = (ModelTester.Result) ProviderDetailScreenKt.ProviderDetailScreen$lambda$55(state).get(ModelTester.INSTANCE.key(providerInstance3.getId(), it.getModel().getId()));
                    if (result != null) {
                        destination$iv$iv.add(result);
                    }
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    $i$f$mapNotNull = $i$f$mapNotNull2;
                    $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                    $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
                }
                List tested = (List) destination$iv$iv;
                List $this$count$iv = tested;
                if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                    i = 0;
                } else {
                    int count$iv = 0;
                    for (Object element$iv : $this$count$iv) {
                        ModelTester.Result it2 = (ModelTester.Result) element$iv;
                        if (it2.getOk() && (count$iv = count$iv + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                    i = count$iv;
                }
                int okN = i;
                int badN = tested.size() - okN;
                if (ProviderDetailScreenKt.ProviderDetailScreen$lambda$60(mutableState4)) {
                    $composer.startReplaceGroup(845177383);
                    ComposerKt.sourceInformation($composer, "715@39294L21");
                    str2 = "测试中…";
                    str3 = "Testing…";
                    i2 = 54;
                } else {
                    i2 = 54;
                    $composer.startReplaceGroup(845179239);
                    ComposerKt.sourceInformation($composer, "715@39352L21");
                    str2 = "全部测试";
                    str3 = "Test all";
                }
                String strT2 = LangKt.t(str2, str3, $composer, i2);
                $composer.endReplaceGroup();
                String str5 = LangKt.t("可用 ", "OK ", $composer, i2) + okN + LangKt.t(" · 失败 ", " · failed ", $composer, i2) + badN + LangKt.t(" · 未测 ", " · untested ", $composer, i2) + (list.size() - tested.size());
                $composer.startReplaceGroup(322369866);
                ComposerKt.sourceInformation($composer, "719@39759L1073");
                if (ProviderDetailScreenKt.ProviderDetailScreen$lambda$60(mutableState4) || list.isEmpty()) {
                    function1 = null;
                } else {
                    $composer.startReplaceGroup(845193315);
                    str4 = str4;
                    ComposerKt.sourceInformation($composer, str4);
                    boolean zChanged = $composer.changed(mutableState4) | $composer.changedInstance(coroutineScope2) | $composer.changedInstance(list) | $composer.changed(mutableState5);
                    context2 = context2;
                    boolean zChangedInstance = zChanged | $composer.changedInstance(context2) | $composer.changedInstance(providerRepository2);
                    providerInstance3 = providerInstance3;
                    boolean invalid$iv2 = zChangedInstance | $composer.changedInstance(providerInstance3);
                    Object value$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || value$iv2 == Composer.Companion.getEmpty()) {
                        value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass10.invoke$lambda$7$lambda$6$lambda$5(coroutineScope2, mutableState4, list, mutableState5, context2, providerRepository2, providerInstance3);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                    }
                    $composer.endReplaceGroup();
                    function1 = (Function0) value$iv2;
                }
                $composer.endReplaceGroup();
                Context context3 = context2;
                String str6 = str4;
                SettingsComponentsKt.m682SettingsRowGQfvpZY(strT2, str5, null, 0L, function1, false, false, 0L, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m365getLambda11$app_githubDebug(), 0.0f, null, $composer, 100859904, 0, 1740);
                $composer.startReplaceGroup(322415192);
                ComposerKt.sourceInformation($composer, "745@41228L31,746@41327L72,749@41540L300,744@41152L711");
                if (rule != null) {
                    SettingsComponentsKt.m682SettingsRowGQfvpZY(LangKt.t("显示付费模型", "Show paid models", $composer, 54), LangKt.t("免费预设默认只列免费模型 · 已隐藏 ", "Free presets list free models only · hidden ", $composer, 54) + list2.size(), null, 0L, null, false, false, 0L, ComposableLambdaKt.rememberComposableLambda(489712373, true, new ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$3(mutableState7, context3, providerInstance3), $composer, 54), 0.0f, null, $composer, 100884480, 0, 1740);
                }
                $composer.endReplaceGroup();
                Unit unit = Unit.INSTANCE;
                $composer.endReplaceGroup();
                Function4 modelRow = ComposableLambdaKt.rememberComposableLambda(-2025375884, true, new ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1(this.$onModelEntryClick, this.$menuEntryId$delegate, this.$instance, this.$testResults$delegate, this.$testOne, this.$testingIds$delegate, this.$providerRepository, this.$entryToDelete$delegate), $composer, 54);
                $composer.startReplaceGroup(322768400);
                ComposerKt.sourceInformation($composer, "");
                Iterable $this$forEachIndexed$iv = this.$visibleEntries;
                List<ModelEntry> list3 = this.$visibleEntries;
                List<ModelEntry> list4 = this.$hiddenEntries;
                int idx = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv = idx + 1;
                    if (idx < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    ModelEntry entry = (ModelEntry) item$iv;
                    $composer.startMovableGroup(845590834, entry.getId());
                    ComposerKt.sourceInformation($composer, "930@52228L78");
                    modelRow.invoke(entry, Boolean.valueOf((idx == CollectionsKt.getLastIndex(list3) && list4.isEmpty()) ? false : true), $composer, 384);
                    $composer.endMovableGroup();
                    idx = index$iv;
                }
                $composer.endReplaceGroup();
                if (!this.$hiddenEntries.isEmpty()) {
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.provider_detail_hidden_models_group, new Object[]{Integer.valueOf(this.$hiddenEntries.size())}, $composer, 0);
                    $composer.startReplaceGroup(322785175);
                    ComposerKt.sourceInformation($composer, str6);
                    boolean invalid$iv3 = $composer.changed(this.$hiddenExpanded$delegate);
                    final MutableState<Boolean> mutableState8 = this.$hiddenExpanded$delegate;
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return ProviderDetailScreenKt.AnonymousClass9.AnonymousClass10.invoke$lambda$10$lambda$9(mutableState8);
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                        it$iv2 = value$iv3;
                    }
                    $composer.endReplaceGroup();
                    boolean zProviderDetailScreen$lambda$70 = ProviderDetailScreenKt.ProviderDetailScreen$lambda$70(this.$hiddenExpanded$delegate);
                    final MutableState<Boolean> mutableState9 = this.$hiddenExpanded$delegate;
                    SettingsComponentsKt.m682SettingsRowGQfvpZY(strStringResource3, null, null, 0L, (Function0) it$iv2, false, zProviderDetailScreen$lambda$70, 0L, ComposableLambdaKt.rememberComposableLambda(-1999136669, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt.ProviderDetailScreen.9.10.6
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                            invoke((Composer) p1, ((Number) p2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            ComposerKt.sourceInformation($composer2, "C946@53141L11,942@52879L317:ProviderDetailScreen.kt#jsbuih");
                            if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1999136669, $changed2, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:942)");
                                }
                                IconKt.Icon-ww6aTOc(ProviderDetailScreenKt.ProviderDetailScreen$lambda$70(mutableState9) ? ExpandMoreKt.getExpandMore(Icons.INSTANCE.getDefault()) : KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer2, 48, 4);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), 0.0f, null, $composer, 100859904, 0, 1678);
                    if (ProviderDetailScreenKt.ProviderDetailScreen$lambda$70(this.$hiddenExpanded$delegate)) {
                        Iterable $this$forEachIndexed$iv2 = this.$hiddenEntries;
                        List<ModelEntry> list5 = this.$hiddenEntries;
                        int idx2 = 0;
                        for (Object item$iv2 : $this$forEachIndexed$iv2) {
                            int index$iv2 = idx2 + 1;
                            if (idx2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            ModelEntry entry2 = (ModelEntry) item$iv2;
                            $composer.startMovableGroup(845627699, entry2.getId());
                            ComposerKt.sourceInformation($composer, "952@53381L47");
                            modelRow.invoke(entry2, Boolean.valueOf(idx2 != CollectionsKt.getLastIndex(list5)), $composer, 384);
                            $composer.endMovableGroup();
                            idx2 = index$iv2;
                        }
                    }
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1(CoroutineScope $scope, MutableState $isRefreshing$delegate, MutableState $refreshAuthError$delegate, MutableState $refreshOutcome$delegate, ProviderRepository $providerRepository, ProviderInstance $instance) {
                ProviderDetailScreenKt.ProviderDetailScreen$lambda$74($isRefreshing$delegate, true);
                ProviderDetailScreenKt.ProviderDetailScreen$lambda$77($refreshAuthError$delegate, false);
                ProviderDetailScreenKt.ProviderDetailScreen$lambda$80($refreshOutcome$delegate, null);
                BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new ProviderDetailScreenKt$ProviderDetailScreen$9$10$2$1$1($providerRepository, $instance, $refreshOutcome$delegate, $refreshAuthError$delegate, $isRefreshing$delegate, null), 3, (Object) null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$6$lambda$5(CoroutineScope $scope, MutableState $testingAll$delegate, List $visibleEntries, MutableState $testingIds$delegate, Context $detailContext, ProviderRepository $providerRepository, ProviderInstance $instance) {
                ProviderDetailScreenKt.ProviderDetailScreen$lambda$61($testingAll$delegate, true);
                BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$2$1$1($visibleEntries, $testingIds$delegate, $detailContext, $providerRepository, $instance, $testingAll$delegate, null), 3, (Object) null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$10$lambda$9(MutableState $hiddenExpanded$delegate) {
                ProviderDetailScreenKt.ProviderDetailScreen$lambda$71($hiddenExpanded$delegate, !ProviderDetailScreenKt.ProviderDetailScreen$lambda$70($hiddenExpanded$delegate));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showDeleteDialog$delegate) {
            ProviderDetailScreenKt.ProviderDetailScreen$lambda$10($showDeleteDialog$delegate, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailScreen$lambda$82$lambda$81(MutableState $refreshAuthError$delegate) {
        ProviderDetailScreen$lambda$77($refreshAuthError$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailScreen$lambda$84$lambda$83(MutableState $refreshAuthError$delegate) {
        ProviderDetailScreen$lambda$77($refreshAuthError$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailScreen$lambda$86$lambda$85(MutableState $showDeleteDialog$delegate) {
        ProviderDetailScreen$lambda$10($showDeleteDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailScreen$lambda$88$lambda$87(ProviderRepository $providerRepository, String $instanceId, ProviderInstance $instance, Function0 $onBack, MutableState $deleted$delegate, MutableState $showDeleteDialog$delegate) {
        ProviderDetailScreen$lambda$19($deleted$delegate, true);
        $providerRepository.removeInstance($instanceId);
        AppLogger.INSTANCE.info(TAG, "Deleted provider instance " + $instance.getId() + " (" + $instance.getLabel() + ")");
        ProviderDetailScreen$lambda$10($showDeleteDialog$delegate, false);
        $onBack.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailScreen$lambda$93$lambda$90$lambda$89(MutableState $entryToDelete$delegate) {
        $entryToDelete$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailScreen$lambda$93$lambda$92$lambda$91(ProviderRepository $providerRepository, ModelEntry $e, MutableState $entryToDelete$delegate) {
        $providerRepository.removeEntry($e.getId());
        AppLogger.INSTANCE.info(TAG, "Deleted model entry " + $e.getId() + " (" + $e.getModel().getDisplayName() + ")");
        $entryToDelete$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OAuthCredentialBlock(final ProviderInstance instance, final String storedKey, final ProviderRepository providerRepository, Composer $composer, final int $changed) {
        MutableState kimiDeviceAuth$delegate;
        MutableState authError$delegate;
        Function0 factory$iv$iv$iv;
        int i;
        long j;
        Composer $composer2;
        final ProviderInstance providerInstance = instance;
        Composer $composer3 = $composer.startRestartGroup(-679640978);
        ComposerKt.sourceInformation($composer3, "C(OAuthCredentialBlock)P(!1,2)1072@58719L7,1073@58743L24,1084@59502L51,1085@59582L47,1090@59968L55,1091@60095L16,1094@60271L118,1097@60414L71,1111@60937L123,1184@64709L1354,1217@66068L40,1219@66229L1405:ProviderDetailScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(providerInstance) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(storedKey) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(providerRepository) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-679640978, $dirty2, -1, "com.openminis.app.ui.settings.OAuthCredentialBlock (ProviderDetailScreen.kt:1071)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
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
            String id = instance.getId();
            $composer3.startReplaceGroup(-1239879143);
            ComposerKt.sourceInformation($composer3, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(id);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(storedKey, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv = mutableStateMutableStateOf$default;
            }
            final MutableState displayedKey$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            String id2 = instance.getId();
            $composer3.startReplaceGroup(-1239876587);
            ComposerKt.sourceInformation($composer3, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(id2);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            final MutableState isAuthenticating$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            String id3 = instance.getId();
            $composer3.startReplaceGroup(-1239864227);
            ComposerKt.sourceInformation($composer3, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(id3);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv3 = mutableStateMutableStateOf$default2;
            }
            MutableState authError$delegate2 = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            State oauthPhase$delegate = SnapshotStateKt.collectAsState(OAuthForegroundGate.INSTANCE.getPhase(), (CoroutineContext) null, $composer3, 0, 1);
            String id4 = instance.getId();
            $composer3.startReplaceGroup(-1239854468);
            ComposerKt.sourceInformation($composer3, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changed(id4);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default3);
                it$iv4 = mutableStateMutableStateOf$default3;
            }
            final MutableState kimiDeviceAuth$delegate2 = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            String id5 = instance.getId();
            $composer3.startReplaceGroup(-1239849939);
            ComposerKt.sourceInformation($composer3, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv5 = $composer3.changed(id5);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default4);
                it$iv5 = mutableStateMutableStateOf$default4;
            }
            final MutableState kimiLoginJob$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            KimiDeviceFlow.DeviceAuthorization auth = OAuthCredentialBlock$lambda$106(kimiDeviceAuth$delegate2);
            $composer3.startReplaceGroup(-1239846807);
            ComposerKt.sourceInformation($composer3, "*1102@60656L92,1099@60528L231");
            if (auth == null) {
                kimiDeviceAuth$delegate = kimiDeviceAuth$delegate2;
                authError$delegate = authError$delegate2;
            } else {
                String userCode = auth.getUserCode();
                String openUrl = auth.getOpenUrl();
                $composer3.startReplaceGroup(348109697);
                ComposerKt.sourceInformation($composer3, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                boolean invalid$iv6 = $composer3.changed(kimiLoginJob$delegate) | $composer3.changed(kimiDeviceAuth$delegate2);
                Object value$iv2 = $composer3.rememberedValue();
                if (invalid$iv6 || value$iv2 == Composer.Companion.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda16
                        public final Object invoke() {
                            return ProviderDetailScreenKt.OAuthCredentialBlock$lambda$113$lambda$112$lambda$111(kimiLoginJob$delegate, kimiDeviceAuth$delegate2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                }
                $composer3.endReplaceGroup();
                kimiDeviceAuth$delegate = kimiDeviceAuth$delegate2;
                authError$delegate = authError$delegate2;
                KimiDeviceLoginDialogKt.KimiDeviceLoginDialog(userCode, openUrl, (Function0) value$iv2, null, null, null, $composer3, 0, 56);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer3.endReplaceGroup();
            String id6 = instance.getId();
            $composer3.startReplaceGroup(-1239833151);
            ComposerKt.sourceInformation($composer3, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv7 = $composer3.changed(id6);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv7 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(OAuthManager.Companion.needsReauth(context, instance.getId())), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv6 = value$iv3;
            }
            final MutableState needsReauth$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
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
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i3 = ((384 >> 6) & 112) | 6;
            RowScope $this$OAuthCredentialBlock_u24lambda_u24117 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -2089382184, "C1187@64832L10,1185@64771L136,1190@64916L39:ProviderDetailScreen.kt#jsbuih");
            TextKt.Text--4IGK_g("OAuth", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, 196614, 0, 65502);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
            if (OAuthCredentialBlock$lambda$96(displayedKey$delegate).length() > 0) {
                $composer3.startReplaceGroup(-2089179693);
                ComposerKt.sourceInformation($composer3, "1194@65094L10,1195@65194L11,1192@65009L276,1198@65298L337");
                TextKt.Text--4IGK_g(maskedKey(OAuthCredentialBlock$lambda$96(displayedKey$delegate)), RowScope.weight$default($this$OAuthCredentialBlock_u24lambda_u24117, Modifier.Companion, 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), $composer3, 0, 0, 65528);
                Modifier modifier = SizeKt.size-3ABfNKs(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 2, (Object) null), Dp.constructor-impl(8));
                $composer3.startReplaceGroup(348263929);
                ComposerKt.sourceInformation($composer3, "1203@65507L11");
                long j2 = OAuthCredentialBlock$lambda$115(needsReauth$delegate) ? MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getError-0d7_KjU() : OmegaTokens.INSTANCE.getOk-0d7_KjU();
                $composer3.endReplaceGroup();
                BoxKt.Box(BackgroundKt.background-bw27NRU(modifier, j2, RoundedCornerShapeKt.getCircleShape()), $composer3, 0);
                $composer3.endReplaceGroup();
                i = 0;
            } else {
                $composer3.startReplaceGroup(-2088536505);
                ComposerKt.sourceInformation($composer3, "1208@65665L38,1213@66012L10,1209@65716L331");
                i = 0;
                SpacerKt.Spacer(RowScope.weight$default($this$OAuthCredentialBlock_u24lambda_u24117, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
                $composer3.startReplaceGroup(348272320);
                ComposerKt.sourceInformation($composer3, "1210@65760L48");
                String strStringResource = OAuthCredentialBlock$lambda$99(isAuthenticating$delegate) ? StringResources_androidKt.stringResource(R.string.oauth_status_signing_in, $composer3, 0) : "Not connected";
                $composer3.endReplaceGroup();
                if (OAuthCredentialBlock$lambda$99(isAuthenticating$delegate)) {
                    $composer3.startReplaceGroup(348277525);
                    ComposerKt.sourceInformation($composer3, "1211@65891L11");
                    long j3 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                    $composer3.endReplaceGroup();
                    j = j3;
                } else {
                    $composer3.startReplaceGroup(348279562);
                    ComposerKt.sourceInformation($composer3, "1212@65955L11");
                    long j4 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getError-0d7_KjU();
                    $composer3.endReplaceGroup();
                    j = j4;
                }
                TextKt.Text--4IGK_g(strStringResource, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
                $composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
            int i4 = i;
            Function2 signOutButton = ComposableLambdaKt.rememberComposableLambda(667828569, true, new ProviderDetailScreenKt$OAuthCredentialBlock$signOutButton$1(context, instance, providerRepository, displayedKey$delegate, needsReauth$delegate), $composer3, 54);
            if ((OAuthCredentialBlock$lambda$96(displayedKey$delegate).length() > 0 ? 1 : i4) == 0 || !OAuthCredentialBlock$lambda$115(needsReauth$delegate)) {
                if (OAuthCredentialBlock$lambda$96(displayedKey$delegate).length() > 0) {
                    $composer3.startReplaceGroup(227694077);
                    ComposerKt.sourceInformation($composer3, "1270@68829L15");
                    signOutButton.invoke($composer3, 6);
                    $composer3.endReplaceGroup();
                    $composer2 = $composer3;
                    providerInstance = instance;
                } else {
                    $composer3.startReplaceGroup(227741848);
                    ComposerKt.sourceInformation($composer3, "1275@69029L17,1272@68866L270,1279@69145L93");
                    boolean z = !OAuthCredentialBlock$lambda$99(isAuthenticating$delegate);
                    $composer3.startReplaceGroup(-1239574313);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                    final MutableState authError$delegate3 = authError$delegate;
                    providerInstance = instance;
                    final MutableState kimiDeviceAuth$delegate3 = kimiDeviceAuth$delegate;
                    boolean invalid$iv8 = $composer3.changed(isAuthenticating$delegate) | $composer3.changed(authError$delegate3) | $composer3.changed(kimiLoginJob$delegate) | $composer3.changedInstance(scope) | $composer3.changedInstance(providerInstance) | $composer3.changedInstance(context) | $composer3.changedInstance(providerRepository) | $composer3.changed(kimiDeviceAuth$delegate3) | $composer3.changed(displayedKey$delegate) | $composer3.changed(needsReauth$delegate);
                    Object value$iv4 = $composer3.rememberedValue();
                    if (invalid$iv8 || value$iv4 == Composer.Companion.getEmpty()) {
                        value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda17
                            public final Object invoke() {
                                return ProviderDetailScreenKt.OAuthCredentialBlock$lambda$119$lambda$118(scope, isAuthenticating$delegate, authError$delegate3, instance, context, providerRepository, kimiDeviceAuth$delegate3, displayedKey$delegate, needsReauth$delegate, kimiLoginJob$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv4);
                    }
                    r9.endReplaceGroup();
                    MinisButtonKt.MinisSmallButton((Function0) value$iv4, (Modifier) null, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m372getLambda18$app_githubDebug(), (Composer) r9, 805306368, 506);
                    $composer2 = $composer3;
                    OAuthProgressLine(OAuthCredentialBlock$lambda$99(isAuthenticating$delegate), OAuthCredentialBlock$lambda$104(oauthPhase$delegate), OAuthCredentialBlock$lambda$102(authError$delegate3), $composer2, 0);
                    $composer2.endReplaceGroup();
                }
            } else {
                $composer3.startReplaceGroup(226602195);
                ComposerKt.sourceInformation($composer3, "1247@67713L62,1248@67811L11,1249@67864L10,1246@67695L200,1251@67904L40,1259@68409L265,1256@68264L410,1268@68683L93");
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.provider_oauth_sign_in_expired_detail, $composer3, i4), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                FlowLayoutKt.FlowRow((Modifier) null, Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8)), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8)), (Alignment.Vertical) null, 0, 0, ComposableLambdaKt.rememberComposableLambda(-64016658, true, new AnonymousClass3(isAuthenticating$delegate, authError$delegate, kimiLoginJob$delegate, scope, instance, context, providerRepository, kimiDeviceAuth$delegate, displayedKey$delegate, needsReauth$delegate, signOutButton), $composer3, 54), $composer3, 1573296, 57);
                OAuthProgressLine(OAuthCredentialBlock$lambda$99(isAuthenticating$delegate), OAuthCredentialBlock$lambda$104(oauthPhase$delegate), OAuthCredentialBlock$lambda$102(authError$delegate), $composer3, 0);
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                providerInstance = instance;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda18
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderDetailScreenKt.OAuthCredentialBlock$lambda$120(providerInstance, storedKey, providerRepository, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String OAuthCredentialBlock$lambda$96(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OAuthCredentialBlock$lambda$100(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OAuthCredentialBlock$lambda$99(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final String OAuthCredentialBlock$lambda$102(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final OAuthForegroundGate.Phase OAuthCredentialBlock$lambda$104(State<? extends OAuthForegroundGate.Phase> state) {
        Object thisObj$iv = state.getValue();
        return (OAuthForegroundGate.Phase) thisObj$iv;
    }

    private static final KimiDeviceFlow.DeviceAuthorization OAuthCredentialBlock$lambda$106(MutableState<KimiDeviceFlow.DeviceAuthorization> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (KimiDeviceFlow.DeviceAuthorization) $this$getValue$iv.getValue();
    }

    private static final Job OAuthCredentialBlock$lambda$109(MutableState<Job> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Job) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OAuthCredentialBlock$lambda$113$lambda$112$lambda$111(MutableState $kimiLoginJob$delegate, MutableState $kimiDeviceAuth$delegate) {
        Job jobOAuthCredentialBlock$lambda$109 = OAuthCredentialBlock$lambda$109($kimiLoginJob$delegate);
        if (jobOAuthCredentialBlock$lambda$109 != null) {
            Job.DefaultImpls.cancel$default(jobOAuthCredentialBlock$lambda$109, (CancellationException) null, 1, (Object) null);
        }
        $kimiDeviceAuth$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    private static final boolean OAuthCredentialBlock$lambda$115(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OAuthCredentialBlock$lambda$116(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OAuthCredentialBlock$startSignIn(CoroutineScope scope, MutableState<Boolean> mutableState, MutableState<String> mutableState2, ProviderInstance $instance, Context context, ProviderRepository $providerRepository, MutableState<KimiDeviceFlow.DeviceAuthorization> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, MutableState<Job> mutableState6) {
        if (OAuthCredentialBlock$lambda$99(mutableState)) {
            return;
        }
        OAuthCredentialBlock$lambda$100(mutableState, true);
        mutableState2.setValue(null);
        OAuthForegroundGate.INSTANCE.begin();
        mutableState6.setValue(BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new ProviderDetailScreenKt$OAuthCredentialBlock$startSignIn$1($instance, context, $providerRepository, mutableState3, mutableState4, mutableState5, mutableState2, mutableState, null), 3, (Object) null));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderDetailScreenKt$OAuthCredentialBlock$3, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderDetailScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<FlowRowScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $authError$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $displayedKey$delegate;
        final /* synthetic */ ProviderInstance $instance;
        final /* synthetic */ MutableState<Boolean> $isAuthenticating$delegate;
        final /* synthetic */ MutableState<KimiDeviceFlow.DeviceAuthorization> $kimiDeviceAuth$delegate;
        final /* synthetic */ MutableState<Job> $kimiLoginJob$delegate;
        final /* synthetic */ MutableState<Boolean> $needsReauth$delegate;
        final /* synthetic */ ProviderRepository $providerRepository;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ Function2<Composer, Integer, Unit> $signOutButton;

        AnonymousClass3(MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Job> mutableState3, CoroutineScope coroutineScope, ProviderInstance providerInstance, Context context, ProviderRepository providerRepository, MutableState<KimiDeviceFlow.DeviceAuthorization> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.$isAuthenticating$delegate = mutableState;
            this.$authError$delegate = mutableState2;
            this.$kimiLoginJob$delegate = mutableState3;
            this.$scope = coroutineScope;
            this.$instance = providerInstance;
            this.$context = context;
            this.$providerRepository = providerRepository;
            this.$kimiDeviceAuth$delegate = mutableState4;
            this.$displayedKey$delegate = mutableState5;
            this.$needsReauth$delegate = mutableState6;
            this.$signOutButton = function2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((FlowRowScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(FlowRowScope $this$FlowRow, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$FlowRow, "$this$FlowRow");
            ComposerKt.sourceInformation($composer, "C1262@68512L17,1260@68423L213,1266@68649L15:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-64016658, $changed, -1, "com.openminis.app.ui.settings.OAuthCredentialBlock.<anonymous> (ProviderDetailScreen.kt:1260)");
                }
                boolean z = !ProviderDetailScreenKt.OAuthCredentialBlock$lambda$99(this.$isAuthenticating$delegate);
                $composer.startReplaceGroup(348361014);
                ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$isAuthenticating$delegate) | $composer.changed(this.$authError$delegate) | $composer.changed(this.$kimiLoginJob$delegate) | $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$instance) | $composer.changedInstance(this.$context) | $composer.changedInstance(this.$providerRepository) | $composer.changed(this.$kimiDeviceAuth$delegate) | $composer.changed(this.$displayedKey$delegate) | $composer.changed(this.$needsReauth$delegate);
                final CoroutineScope coroutineScope = this.$scope;
                final MutableState<Boolean> mutableState = this.$isAuthenticating$delegate;
                final MutableState<String> mutableState2 = this.$authError$delegate;
                final ProviderInstance providerInstance = this.$instance;
                final Context context = this.$context;
                final ProviderRepository providerRepository = this.$providerRepository;
                final MutableState<KimiDeviceFlow.DeviceAuthorization> mutableState3 = this.$kimiDeviceAuth$delegate;
                final MutableState<String> mutableState4 = this.$displayedKey$delegate;
                final MutableState<Boolean> mutableState5 = this.$needsReauth$delegate;
                final MutableState<Job> mutableState6 = this.$kimiLoginJob$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$OAuthCredentialBlock$3$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ProviderDetailScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(coroutineScope, mutableState, mutableState2, providerInstance, context, providerRepository, mutableState3, mutableState4, mutableState5, mutableState6);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisSmallButton((Function0) it$iv, (Modifier) null, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m371getLambda17$app_githubDebug(), $composer, 805306368, 506);
                this.$signOutButton.invoke($composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, MutableState $isAuthenticating$delegate, MutableState $authError$delegate, ProviderInstance $instance, Context $context, ProviderRepository $providerRepository, MutableState $kimiDeviceAuth$delegate, MutableState $displayedKey$delegate, MutableState $needsReauth$delegate, MutableState $kimiLoginJob$delegate) {
            ProviderDetailScreenKt.OAuthCredentialBlock$startSignIn($scope, $isAuthenticating$delegate, $authError$delegate, $instance, $context, $providerRepository, $kimiDeviceAuth$delegate, $displayedKey$delegate, $needsReauth$delegate, $kimiLoginJob$delegate);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OAuthCredentialBlock$lambda$119$lambda$118(CoroutineScope $scope, MutableState $isAuthenticating$delegate, MutableState $authError$delegate, ProviderInstance $instance, Context $context, ProviderRepository $providerRepository, MutableState $kimiDeviceAuth$delegate, MutableState $displayedKey$delegate, MutableState $needsReauth$delegate, MutableState $kimiLoginJob$delegate) {
        OAuthCredentialBlock$startSignIn($scope, $isAuthenticating$delegate, $authError$delegate, $instance, $context, $providerRepository, $kimiDeviceAuth$delegate, $displayedKey$delegate, $needsReauth$delegate, $kimiLoginJob$delegate);
        return Unit.INSTANCE;
    }

    private static final void OAuthProgressLine(final boolean isAuthenticating, final OAuthForegroundGate.Phase phase, final String error, Composer $composer, final int $changed) {
        Composer $composer2;
        Function0 factory$iv$iv$iv;
        int i;
        Composer $composer3 = $composer.startRestartGroup(-1348270809);
        ComposerKt.sourceInformation($composer3, "C(OAuthProgressLine)P(1,2):ProviderDetailScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(isAuthenticating) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(phase) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(error) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1348270809, $dirty2, -1, "com.openminis.app.ui.settings.OAuthProgressLine (ProviderDetailScreen.kt:1293)");
            }
            if (isAuthenticating) {
                $composer3.startReplaceGroup(1983792187);
                ComposerKt.sourceInformation($composer3, "1295@69666L838");
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv$iv = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv2;
                    $composer3.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv2;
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
                int i2 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i3 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1932213317, "C1299@69835L125,1303@69973L39,1305@70047L304,1312@70391L10,1313@70451L11,1304@70025L469:ProviderDetailScreen.kt#jsbuih");
                ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), 0L, Dp.constructor-impl(2), 0L, 0, $composer3, 390, 26);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                if (phase == OAuthForegroundGate.Phase.COMPLETING) {
                    i = R.string.oauth_completing_sign_in;
                } else {
                    i = R.string.oauth_waiting_for_authorization;
                }
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(i, $composer3, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
            } else if (error != null) {
                $composer3.startReplaceGroup(1984644253);
                ComposerKt.sourceInformation($composer3, "1319@70604L10,1320@70660L11,1317@70545L196");
                TextKt.Text--4IGK_g(error, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, (($dirty2 >> 6) & 14) | 48, 0, 65528);
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
            } else {
                $composer2 = $composer3;
                $composer2.startReplaceGroup(1984847985);
                $composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda19
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderDetailScreenKt.OAuthProgressLine$lambda$122(isAuthenticating, phase, error, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:118:0x0477  */
    /* JADX WARN: Code duplicated, block: B:119:0x047a  */
    public static final void ApiKeyCredentialBlock(final String storedKey, final boolean keyVisible, final Function0<Unit> function0, final boolean isEditing, final String editValue, final Function1<? super String, Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, final Function0<Unit> function4, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        String strMaskedKey;
        Composer $composer2;
        boolean z;
        VisualTransformation passwordVisualTransformation;
        Function0 factory$iv$iv$iv2;
        Composer $composer3 = $composer.startRestartGroup(-1269953321);
        ComposerKt.sourceInformation($composer3, "C(ApiKeyCredentialBlock)P(8,2,7,1!1,5):ProviderDetailScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(storedKey) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(keyVisible) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(isEditing) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changed(editValue) ? 16384 : ResourceWatermark.TASK_SCAN_CAP;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 1048576 : LargeAllocProbe.NOTABLE_BYTES;
        }
        if ((12582912 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 8388608 : 4194304;
        }
        if ((100663296 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function4) ? 67108864 : 33554432;
        }
        if ((38347923 & $dirty) != 38347922 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1269953321, $dirty, -1, "com.openminis.app.ui.settings.ApiKeyCredentialBlock (ProviderDetailScreen.kt:1337)");
            }
            if (isEditing) {
                $composer3.startReplaceGroup(-1774942801);
                ComposerKt.sourceInformation($composer3, "1348@71418L320,1339@71086L724,1358@71819L1020");
                if (keyVisible) {
                    passwordVisualTransformation = VisualTransformation.Companion.getNone();
                    z = true;
                } else {
                    z = true;
                    passwordVisualTransformation = new PasswordVisualTransformation((char) 0, 1, (DefaultConstructorMarker) null);
                }
                SectionTextFieldKt.SectionTextField-izyzRew(editValue, function1, (Modifier) null, (String) null, false, true, false, false, 0, (KeyboardOptions) null, (KeyboardActions) null, passwordVisualTransformation, ComposableLambdaKt.rememberComposableLambda(1779832768, z, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt.ApiKeyCredentialBlock.1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C1349@71477L247,1349@71436L288:ProviderDetailScreen.kt#jsbuih");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1779832768, $changed2, -1, "com.openminis.app.ui.settings.ApiKeyCredentialBlock.<anonymous> (ProviderDetailScreen.kt:1349)");
                            }
                            Function0<Unit> function5 = function0;
                            final boolean z2 = keyVisible;
                            IconButtonKt.IconButton(function5, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-43817981, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt.ApiKeyCredentialBlock.1.1
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer5, int $changed3) {
                                    ComposerKt.sourceInformation($composer5, "C1350@71499L207:ProviderDetailScreen.kt#jsbuih");
                                    if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-43817981, $changed3, -1, "com.openminis.app.ui.settings.ApiKeyCredentialBlock.<anonymous>.<anonymous> (ProviderDetailScreen.kt:1350)");
                                        }
                                        IconKt.Icon-ww6aTOc(z2 ? VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()) : VisibilityKt.getVisibility(Icons.INSTANCE.getDefault()), z2 ? "Hide" : "Show", (Modifier) null, 0L, $composer5, 0, 12);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer5.skipToGroupEnd();
                                }
                            }, $composer4, 54), $composer4, 196608, 30);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer3, 54), (TextStyle) null, BringIntoViewOnFocusKt.bringIntoViewOnFocus(Modifier.Companion), (Color) null, 0.0f, $composer3, (($dirty >> 12) & 14) | 196608 | (($dirty >> 12) & 112), 384, 108508);
                Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv3;
                    $composer3.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv3;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 390588689, "C1366@72389L11,1365@72318L118,1368@72496L11,1363@72212L396,1372@72621L39,1373@72673L156:ProviderDetailScreen.kt#jsbuih");
                MinisButtonKt.MinisSmallOutlinedButton(function3, (Modifier) null, false, (Shape) null, ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, 0L, $composer3, ButtonDefaults.$stable << 12, 13), (ButtonElevation) null, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutline-0d7_KjU()), (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m373getLambda19$app_githubDebug(), $composer3, (($dirty >> 21) & 14) | 805306368, 430);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                MinisButtonKt.MinisSmallButton(function4, (Modifier) null, !StringsKt.isBlank(editValue), (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m375getLambda20$app_githubDebug(), $composer3, (($dirty >> 24) & 14) | 805306368, 506);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
            } else {
                $composer3.startReplaceGroup(-1773213652);
                ComposerKt.sourceInformation($composer3, "1378@72861L732");
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.Companion;
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(factory$iv$iv$iv4);
                } else {
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv4;
                    localMap$iv$iv = localMap$iv$iv3;
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv4;
                    localMap$iv$iv = localMap$iv$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i4 = ((384 >> 6) & 112) | 6;
                    RowScope $this$ApiKeyCredentialBlock_u24lambda_u24124 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 391299178, "C1381@73047L10,1379@72927L244,1384@73225L227,1384@73184L268,1390@73465L118:ProviderDetailScreen.kt#jsbuih");
                    if (keyVisible) {
                        strMaskedKey = storedKey;
                    } else {
                        strMaskedKey = maskedKey(storedKey);
                    }
                    TextKt.Text--4IGK_g(strMaskedKey, RowScope.weight$default($this$ApiKeyCredentialBlock_u24lambda_u24124, Modifier.Companion, 1.0f, false, 2, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), $composer3, 0, 0, 65532);
                    $composer2 = $composer3;
                    IconButtonKt.IconButton(function0, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1550411524, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ApiKeyCredentialBlock$3$1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                            invoke((Composer) p1, ((Number) p2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C1385@73243L195:ProviderDetailScreen.kt#jsbuih");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1550411524, $changed2, -1, "com.openminis.app.ui.settings.ApiKeyCredentialBlock.<anonymous>.<anonymous> (ProviderDetailScreen.kt:1385)");
                                }
                                IconKt.Icon-ww6aTOc(keyVisible ? VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()) : VisibilityKt.getVisibility(Icons.INSTANCE.getDefault()), keyVisible ? "Hide" : "Show", (Modifier) null, 0L, $composer4, 0, 12);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54), $composer3, (($dirty >> 6) & 14) | 196608, 30);
                    MinisButtonKt.MinisSmallTextButton(function2, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m376getLambda21$app_githubDebug(), $composer3, (($dirty >> 18) & 14) | 805306368, 510);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceGroup();
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i6 = ((384 >> 6) & 112) | 6;
                RowScope $this$ApiKeyCredentialBlock_u24lambda_u24125 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 391299178, "C1381@73047L10,1379@72927L244,1384@73225L227,1384@73184L268,1390@73465L118:ProviderDetailScreen.kt#jsbuih");
                if (keyVisible) {
                    strMaskedKey = storedKey;
                } else {
                    strMaskedKey = maskedKey(storedKey);
                }
                TextKt.Text--4IGK_g(strMaskedKey, RowScope.weight$default($this$ApiKeyCredentialBlock_u24lambda_u24125, Modifier.Companion, 1.0f, false, 2, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), $composer3, 0, 0, 65532);
                $composer2 = $composer3;
                IconButtonKt.IconButton(function0, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1550411524, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ApiKeyCredentialBlock$3$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C1385@73243L195:ProviderDetailScreen.kt#jsbuih");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1550411524, $changed2, -1, "com.openminis.app.ui.settings.ApiKeyCredentialBlock.<anonymous>.<anonymous> (ProviderDetailScreen.kt:1385)");
                            }
                            IconKt.Icon-ww6aTOc(keyVisible ? VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()) : VisibilityKt.getVisibility(Icons.INSTANCE.getDefault()), keyVisible ? "Hide" : "Show", (Modifier) null, 0L, $composer4, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer3, 54), $composer3, (($dirty >> 6) & 14) | 196608, 30);
                MinisButtonKt.MinisSmallTextButton(function2, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m376getLambda21$app_githubDebug(), $composer3, (($dirty >> 18) & 14) | 805306368, 510);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda28
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderDetailScreenKt.ApiKeyCredentialBlock$lambda$125(storedKey, keyVisible, function0, isEditing, editValue, function1, function2, function3, function4, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String maskedKey(String key) {
        if (key.length() <= 10) {
            return new Regex(".").replace(key, "•");
        }
        return StringsKt.take(key, 6) + "..." + StringsKt.takeLast(key, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void exportProviderInstance(Context context, ProviderRepository providerRepository, ProviderInstance instance) {
        Object obj;
        String json = providerRepository.exportInstanceJSON(instance.getId());
        if (json == null) {
            return;
        }
        String label = instance.getLabel();
        if (StringsKt.isBlank(label)) {
            label = "provider";
        }
        String safeLabel = new Regex("[^A-Za-z0-9._-]").replace(label, "_");
        File $this$exportProviderInstance_u24lambda_u24127 = new File(context.getCacheDir(), "shared");
        $this$exportProviderInstance_u24lambda_u24127.mkdirs();
        File file = new File($this$exportProviderInstance_u24lambda_u24127, safeLabel + ".json");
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
            Intent $this$exportProviderInstance_u24lambda_u24130 = new Intent("android.intent.action.SEND");
            $this$exportProviderInstance_u24lambda_u24130.setType("application/json");
            $this$exportProviderInstance_u24lambda_u24130.putExtra("android.intent.extra.STREAM", uri);
            $this$exportProviderInstance_u24lambda_u24130.putExtra("android.intent.extra.SUBJECT", safeLabel + ".json");
            $this$exportProviderInstance_u24lambda_u24130.addFlags(1);
            Intent chooser = Intent.createChooser($this$exportProviderInstance_u24lambda_u24130, "Export provider");
            chooser.addFlags(268435456);
            context.startActivity(chooser);
        } catch (Throwable th2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:110:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:113:0x052e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0537  */
    /* JADX WARN: Code duplicated, block: B:117:0x0542  */
    /* JADX WARN: Code duplicated, block: B:83:0x0322  */
    /* JADX WARN: Code duplicated, block: B:86:0x032e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0334  */
    public static final void ManualBearerTokenSection(final ProviderInstance instance, final Context context, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Object value$iv;
        String str;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        boolean invalid$iv;
        Object it$iv;
        boolean invalid$iv2;
        Object it$iv2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer $composer2 = $composer.startRestartGroup(-1763209645);
        ComposerKt.sourceInformation($composer2, "C(ManualBearerTokenSection)P(1)1451@75713L104,1454@75840L43,1455@75901L70,1458@76037L47,1459@76102L44:ProviderDetailScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(instance) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(context) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1763209645, $dirty2, -1, "com.openminis.app.ui.settings.ManualBearerTokenSection (ProviderDetailScreen.kt:1450)");
            }
            String id = instance.getId();
            $composer2.startReplaceGroup(1188479106);
            ComposerKt.sourceInformation($composer2, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(id);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv2 = OAuthManager.Companion.forInstance(context, instance);
                $composer2.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            final OAuthManager manager = (OAuthManager) it$iv3;
            $composer2.endReplaceGroup();
            String id2 = instance.getId();
            $composer2.startReplaceGroup(1188483109);
            ComposerKt.sourceInformation($composer2, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changed(id2);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(0, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            final MutableState reloadTick$delegate = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            String id3 = instance.getId();
            int iManualBearerTokenSection$lambda$134 = ManualBearerTokenSection$lambda$134(reloadTick$delegate);
            $composer2.startReplaceGroup(1188485088);
            ComposerKt.sourceInformation($composer2, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv5 = $composer2.changed(id3) | $composer2.changed(iManualBearerTokenSection$lambda$134);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv4 = manager != null ? manager.loadManualBearerToken() : null;
                $composer2.updateRememberedValue(value$iv4);
                it$iv5 = value$iv4;
            }
            String stored = (String) it$iv5;
            $composer2.endReplaceGroup();
            String str2 = stored;
            boolean hasToken = !(str2 == null || str2.length() == 0);
            String id4 = instance.getId();
            $composer2.startReplaceGroup(1188489417);
            ComposerKt.sourceInformation($composer2, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv6 = $composer2.changed(id4);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv5);
                it$iv6 = value$iv5;
            }
            final MutableState isEditing$delegate = (MutableState) it$iv6;
            $composer2.endReplaceGroup();
            String id5 = instance.getId();
            $composer2.startReplaceGroup(1188491494);
            ComposerKt.sourceInformation($composer2, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv7 = $composer2.changed(id5);
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv6);
                it$iv7 = value$iv6;
            }
            final MutableState draft$delegate = (MutableState) it$iv7;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1188494880);
            ComposerKt.sourceInformation($composer2, "1466@76324L59,1467@76423L10,1464@76250L14,1462@76177L378,1470@76564L1397");
            if (ManualBearerTokenSection$lambda$138(isEditing$delegate)) {
                String strManualBearerTokenSection$lambda$141 = ManualBearerTokenSection$lambda$141(draft$delegate);
                String strStringResource = StringResources_androidKt.stringResource(R.string.provider_detail_paste_bearer_token, $composer2, 0);
                TextStyle textStyle = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null);
                Modifier modifierBringIntoViewOnFocus = BringIntoViewOnFocusKt.bringIntoViewOnFocus(Modifier.Companion);
                $composer2.startReplaceGroup(1188496200);
                ComposerKt.sourceInformation($composer2, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                boolean invalid$iv8 = $composer2.changed(draft$delegate);
                Object it$iv8 = $composer2.rememberedValue();
                if (!invalid$iv8) {
                    str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    if (it$iv8 == Composer.Companion.getEmpty()) {
                    }
                    $composer2.endReplaceGroup();
                    SectionTextFieldKt.SectionTextField-izyzRew(strManualBearerTokenSection$lambda$141, (Function1) it$iv8, (Modifier) null, strStringResource, false, false, false, false, 0, (KeyboardOptions) null, (KeyboardActions) null, (VisualTransformation) null, (Function2) null, textStyle, modifierBringIntoViewOnFocus, (Color) null, 0.0f, $composer2, 196608, 0, 106452);
                    Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv = (6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str);
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv4 = factory$iv$iv$iv3;
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        factory$iv$iv$iv4 = factory$iv$iv$iv3;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    int i2 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 923414836, "C1474@76829L88,1479@77030L11,1478@76959L118,1481@77137L11,1473@76777L472,1485@77262L39,1487@77358L442,1486@77314L637:ProviderDetailScreen.kt#jsbuih");
                    $composer2.startReplaceGroup(-247306511);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                    invalid$iv = $composer2.changed(isEditing$delegate) | $composer2.changed(draft$delegate);
                    it$iv = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda11
                            public final Object invoke() {
                                return ProviderDetailScreenKt.ManualBearerTokenSection$lambda$149$lambda$146$lambda$145(isEditing$delegate, draft$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv7);
                        it$iv = value$iv7;
                    }
                    $composer2.endReplaceGroup();
                    MinisButtonKt.MinisSmallOutlinedButton((Function0) it$iv, (Modifier) null, false, (Shape) null, ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, 0L, $composer2, ButtonDefaults.$stable << 12, 13), (ButtonElevation) null, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutline-0d7_KjU()), (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m377getLambda22$app_githubDebug(), $composer2, 805306368, 430);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
                    $composer2.startReplaceGroup(-247289229);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                    invalid$iv2 = $composer2.changed(draft$delegate) | $composer2.changedInstance(manager) | $composer2.changedInstance(instance) | $composer2.changed(isEditing$delegate) | $composer2.changed(reloadTick$delegate);
                    it$iv2 = $composer2.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda22
                            public final Object invoke() {
                                return ProviderDetailScreenKt.ManualBearerTokenSection$lambda$149$lambda$148$lambda$147(manager, instance, draft$delegate, isEditing$delegate, reloadTick$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv8);
                        it$iv2 = value$iv8;
                    }
                    $composer2.endReplaceGroup();
                    MinisButtonKt.MinisSmallButton((Function0) it$iv2, (Modifier) null, !StringsKt.isBlank(ManualBearerTokenSection$lambda$141(draft$delegate)), (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m378getLambda23$app_githubDebug(), $composer2, 805306368, 506);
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
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda23
                            public final Object invoke(Object obj, Object obj2) {
                                return ProviderDetailScreenKt.ManualBearerTokenSection$lambda$150(instance, context, $changed, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                Object value$iv9 = new Function1() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ProviderDetailScreenKt.ManualBearerTokenSection$lambda$144$lambda$143(draft$delegate, (String) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv9);
                it$iv8 = value$iv9;
                $composer2.endReplaceGroup();
                SectionTextFieldKt.SectionTextField-izyzRew(strManualBearerTokenSection$lambda$141, (Function1) it$iv8, (Modifier) null, strStringResource, false, false, false, false, 0, (KeyboardOptions) null, (KeyboardActions) null, (VisualTransformation) null, (Function2) null, textStyle, modifierBringIntoViewOnFocus, (Color) null, 0.0f, $composer2, 196608, 0, 106452);
                Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv2 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str);
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                int i4 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 923414836, "C1474@76829L88,1479@77030L11,1478@76959L118,1481@77137L11,1473@76777L472,1485@77262L39,1487@77358L442,1486@77314L637:ProviderDetailScreen.kt#jsbuih");
                $composer2.startReplaceGroup(-247306511);
                ComposerKt.sourceInformation($composer2, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                invalid$iv = $composer2.changed(isEditing$delegate) | $composer2.changed(draft$delegate);
                it$iv = $composer2.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda11
                    public final Object invoke() {
                        return ProviderDetailScreenKt.ManualBearerTokenSection$lambda$149$lambda$146$lambda$145(isEditing$delegate, draft$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv10);
                it$iv = value$iv10;
                $composer2.endReplaceGroup();
                MinisButtonKt.MinisSmallOutlinedButton((Function0) it$iv, (Modifier) null, false, (Shape) null, ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, 0L, $composer2, ButtonDefaults.$stable << 12, 13), (ButtonElevation) null, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutline-0d7_KjU()), (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m377getLambda22$app_githubDebug(), $composer2, 805306368, 430);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
                $composer2.startReplaceGroup(-247289229);
                ComposerKt.sourceInformation($composer2, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                invalid$iv2 = $composer2.changed(draft$delegate) | $composer2.changedInstance(manager) | $composer2.changedInstance(instance) | $composer2.changed(isEditing$delegate) | $composer2.changed(reloadTick$delegate);
                it$iv2 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda22
                        public final Object invoke() {
                            return ProviderDetailScreenKt.ManualBearerTokenSection$lambda$149$lambda$148$lambda$147(manager, instance, draft$delegate, isEditing$delegate, reloadTick$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv11);
                    it$iv2 = value$iv11;
                } else {
                    Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda22
                        public final Object invoke() {
                            return ProviderDetailScreenKt.ManualBearerTokenSection$lambda$149$lambda$148$lambda$147(manager, instance, draft$delegate, isEditing$delegate, reloadTick$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv12);
                    it$iv2 = value$iv12;
                }
                $composer2.endReplaceGroup();
                MinisButtonKt.MinisSmallButton((Function0) it$iv2, (Modifier) null, !StringsKt.isBlank(ManualBearerTokenSection$lambda$141(draft$delegate)), (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m378getLambda23$app_githubDebug(), $composer2, 805306368, 506);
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
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda23
                        public final Object invoke(Object obj, Object obj2) {
                            return ProviderDetailScreenKt.ManualBearerTokenSection$lambda$150(instance, context, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            if (hasToken) {
                $composer2.startReplaceGroup(-1809543845);
                ComposerKt.sourceInformation($composer2, "1506@78012L520,1520@78541L812");
                Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv3 = Modifier.Companion;
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv3 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    $composer2 = $composer2;
                    ComposablesKt.invalidApplier();
                }
                $composer2 = $composer2;
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv5;
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv5;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i6 = ((384 >> 6) & 112) | 6;
                RowScope $this$ManualBearerTokenSection_u24lambda_u24151 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 924682798, "C1509@78152L10,1510@78213L11,1507@78078L219,1513@78310L212:ProviderDetailScreen.kt#jsbuih");
                TextKt.Text--4IGK_g("Configured", RowScope.weight$default($this$ManualBearerTokenSection_u24lambda_u24151, Modifier.Companion, 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 6, 0, 65528);
                BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 2, (Object) null), Dp.constructor-impl(8)), OmegaTokens.INSTANCE.getOk-0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifier$iv4 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv4 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv6;
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv6;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv4);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                int i8 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 925209891, "C1521@78635L75,1521@78600L188,1527@78801L39,1529@78905L197,1535@79215L11,1534@79144L107,1528@78853L490:ProviderDetailScreen.kt#jsbuih");
                $composer2.startReplaceGroup(-247248732);
                ComposerKt.sourceInformation($composer2, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                boolean invalid$iv9 = $composer2.changed(draft$delegate) | $composer2.changed(isEditing$delegate);
                Object it$iv9 = $composer2.rememberedValue();
                if (invalid$iv9 || it$iv9 == Composer.Companion.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda24
                        public final Object invoke() {
                            return ProviderDetailScreenKt.ManualBearerTokenSection$lambda$156$lambda$153$lambda$152(draft$delegate, isEditing$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv9;
                }
                $composer2.endReplaceGroup();
                MinisButtonKt.MinisSmallOutlinedButton((Function0) value$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m379getLambda24$app_githubDebug(), $composer2, 805306368, 510);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
                $composer2.startReplaceGroup(-247239970);
                ComposerKt.sourceInformation($composer2, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                boolean invalid$iv10 = $composer2.changedInstance(manager) | $composer2.changedInstance(instance) | $composer2.changed(reloadTick$delegate);
                Object it$iv10 = $composer2.rememberedValue();
                if (invalid$iv10 || it$iv10 == Composer.Companion.getEmpty()) {
                    Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda25
                        public final Object invoke() {
                            return ProviderDetailScreenKt.ManualBearerTokenSection$lambda$156$lambda$155$lambda$154(manager, instance, reloadTick$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv13);
                    it$iv10 = value$iv13;
                }
                $composer2.endReplaceGroup();
                MinisButtonKt.MinisSmallOutlinedButton((Function0) it$iv10, (Modifier) null, false, (Shape) null, ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError-0d7_KjU(), 0L, 0L, $composer2, ButtonDefaults.$stable << 12, 13), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m380getLambda25$app_githubDebug(), $composer2, 805306368, 494);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1808227306);
                ComposerKt.sourceInformation($composer2, "1542@79410L63,1542@79375L194");
                $composer2.startReplaceGroup(1188597369);
                ComposerKt.sourceInformation($composer2, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                boolean invalid$iv11 = $composer2.changed(draft$delegate) | $composer2.changed(isEditing$delegate);
                Object it$iv11 = $composer2.rememberedValue();
                if (invalid$iv11 || it$iv11 == Composer.Companion.getEmpty()) {
                    $composer2 = $composer2;
                    $composer2 = $composer2;
                    Object value$iv14 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda26
                        public final Object invoke() {
                            return ProviderDetailScreenKt.ManualBearerTokenSection$lambda$158$lambda$157(draft$delegate, isEditing$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv14);
                    it$iv11 = value$iv14;
                }
                $composer2 = $composer2;
                $composer2.endReplaceGroup();
                MinisButtonKt.MinisSmallOutlinedButton((Function0) it$iv11, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m381getLambda26$app_githubDebug(), $composer2, 805306368, 510);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda27
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderDetailScreenKt.ManualBearerTokenSection$lambda$159(instance, context, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int ManualBearerTokenSection$lambda$134(MutableState<Integer> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    private static final void ManualBearerTokenSection$lambda$135(MutableState<Integer> mutableState, int i) {
        Object value$iv = Integer.valueOf(i);
        mutableState.setValue(value$iv);
    }

    private static final boolean ManualBearerTokenSection$lambda$138(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void ManualBearerTokenSection$lambda$139(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final String ManualBearerTokenSection$lambda$141(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualBearerTokenSection$lambda$144$lambda$143(MutableState $draft$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $draft$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualBearerTokenSection$lambda$149$lambda$146$lambda$145(MutableState $isEditing$delegate, MutableState $draft$delegate) {
        ManualBearerTokenSection$lambda$139($isEditing$delegate, false);
        $draft$delegate.setValue("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualBearerTokenSection$lambda$149$lambda$148$lambda$147(OAuthManager $manager, ProviderInstance $instance, MutableState $draft$delegate, MutableState $isEditing$delegate, MutableState $reloadTick$delegate) {
        String cleaned = new Regex("\\s+").replace(ManualBearerTokenSection$lambda$141($draft$delegate), "");
        if ((cleaned.length() > 0) && $manager != null) {
            $manager.saveManualBearerToken(cleaned);
            AppLogger.INSTANCE.info(TAG, "Manual bearer token set for " + $instance.getId());
            $draft$delegate.setValue("");
            ManualBearerTokenSection$lambda$139($isEditing$delegate, false);
            ManualBearerTokenSection$lambda$135($reloadTick$delegate, ManualBearerTokenSection$lambda$134($reloadTick$delegate) + 1);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualBearerTokenSection$lambda$156$lambda$153$lambda$152(MutableState $draft$delegate, MutableState $isEditing$delegate) {
        $draft$delegate.setValue("");
        ManualBearerTokenSection$lambda$139($isEditing$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualBearerTokenSection$lambda$156$lambda$155$lambda$154(OAuthManager $manager, ProviderInstance $instance, MutableState $reloadTick$delegate) {
        if ($manager != null) {
            $manager.deleteManualBearerToken();
        }
        AppLogger.INSTANCE.info(TAG, "Manual bearer token removed for " + $instance.getId());
        ManualBearerTokenSection$lambda$135($reloadTick$delegate, ManualBearerTokenSection$lambda$134($reloadTick$delegate) + 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualBearerTokenSection$lambda$158$lambda$157(MutableState $draft$delegate, MutableState $isEditing$delegate) {
        $draft$delegate.setValue("");
        ManualBearerTokenSection$lambda$139($isEditing$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModalityIconsRow(final List<String> list, final List<String> list2, Composer $composer, final int $changed) {
        Composer $composer2;
        int i;
        Composer $composer3 = $composer.startRestartGroup(-671752778);
        ComposerKt.sourceInformation($composer3, "C(ModalityIconsRow)1569@80451L11,1570@80515L11,1572@80575L1480:ProviderDetailScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(list2) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-671752778, $dirty, -1, "com.openminis.app.ui.settings.ModalityIconsRow (ProviderDetailScreen.kt:1568)");
            }
            long inputTint = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
            long outputTint = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU();
            Modifier size = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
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
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i3 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1280856860, "C:ProviderDetailScreen.kt#jsbuih");
            $composer3.startReplaceGroup(-1842434422);
            ComposerKt.sourceInformation($composer3, "1577@80824L48,1577@80777L131");
            if (list.contains("image")) {
                $composer2 = $composer3;
                IconKt.Icon-ww6aTOc(ImageKt.getImage(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.modeldetail_image_input, $composer3, 0), size, inputTint, $composer2, 384, 0);
            } else {
                $composer2 = $composer3;
            }
            $composer2.endReplaceGroup();
            Composer $composer4 = $composer2;
            $composer4.startReplaceGroup(-1842428900);
            ComposerKt.sourceInformation($composer4, "1578@81016L46,1578@80947L151");
            if (list.contains("pdf")) {
                i = 0;
                IconKt.Icon-ww6aTOc(InsertDriveFileKt.getInsertDriveFile(Icons.AutoMirrored.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.modeldetail_pdf_input, $composer4, 0), size, inputTint, $composer4, 384, 0);
            } else {
                i = 0;
            }
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-1842422840);
            ComposerKt.sourceInformation($composer4, "1579@81184L48,1579@81139L129");
            if (list.contains("audio")) {
                IconKt.Icon-ww6aTOc(MicKt.getMic(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.modeldetail_audio_input, $composer4, i), size, inputTint, $composer4, 384, 0);
            }
            r13.endReplaceGroup();
            $composer4.startReplaceGroup(-1842417395);
            ComposerKt.sourceInformation($composer4, "1580@81359L48,1580@81309L134");
            if (list.contains("video")) {
                IconKt.Icon-ww6aTOc(VideocamKt.getVideocam(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.modeldetail_video_input, $composer4, i), size, inputTint, $composer4, 384, 0);
            }
            r13.endReplaceGroup();
            $composer4.startReplaceGroup(-1842409927);
            ComposerKt.sourceInformation($composer4, "1582@81602L49,1582@81543L145");
            if (list2.contains("image")) {
                IconKt.Icon-ww6aTOc(AddPhotoAlternateKt.getAddPhotoAlternate(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.modeldetail_image_output, $composer4, i), size, outputTint, $composer4, 384, 0);
            }
            r13.endReplaceGroup();
            $composer4.startReplaceGroup(-1842403952);
            ComposerKt.sourceInformation($composer4, "1583@81780L49,1583@81730L136");
            if (list2.contains("audio")) {
                IconKt.Icon-ww6aTOc(VolumeUpKt.getVolumeUp(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.modeldetail_audio_output, $composer4, i), size, outputTint, $composer4, 384, 0);
            }
            r13.endReplaceGroup();
            $composer4.startReplaceGroup(-1842398251);
            ComposerKt.sourceInformation($composer4, "1584@81963L49,1584@81908L141");
            if (list2.contains("video")) {
                IconKt.Icon-ww6aTOc(MovieCreationKt.getMovieCreation(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.modeldetail_video_output, $composer4, i), size, outputTint, $composer4, 384, 0);
            }
            r13.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer4);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda29
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderDetailScreenKt.ModalityIconsRow$lambda$161(list, list2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ResponseIdleTimeoutSection(final String instanceId, Composer $composer, final int $changed) {
        Composer $composer2;
        final MutableState customOpen$delegate;
        Composer $composer3 = $composer.startRestartGroup(1530994709);
        ComposerKt.sourceInformation($composer3, "C(ResponseIdleTimeoutSection)1591@82270L7,1593@82369L77,1594@82467L34,1595@82524L34,1610@83298L62,1611@83379L69,1612@83456L957,1609@83264L1149,1636@84456L47,1640@84719L22,1654@85481L246,1660@85757L181,1642@84856L595,1639@84675L1274:ProviderDetailScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(instanceId) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1530994709, $dirty2, -1, "com.openminis.app.ui.settings.ResponseIdleTimeoutSection (ProviderDetailScreen.kt:1590)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            ResponseIdleTimeoutSetting setting = ResponseIdleTimeoutSetting.INSTANCE;
            $composer3.startReplaceGroup(330145645);
            ComposerKt.sourceInformation($composer3, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 14) == 4;
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(Integer.valueOf(setting.seconds(context, instanceId)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState seconds$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(330148738);
            ComposerKt.sourceInformation($composer3, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState menuOpen$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(330150562);
            ComposerKt.sourceInformation($composer3, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState customOpen$delegate2 = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.provider_detail_response_idle_timeout, $composer3, 0), StringResources_androidKt.stringResource(R.string.provider_detail_response_idle_timeout_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-1070881927, true, new C01301(menuOpen$delegate, seconds$delegate, context, setting, instanceId, customOpen$delegate2), $composer3, 54), $composer3, 3072, 4);
            if (ResponseIdleTimeoutSection$lambda$169(customOpen$delegate2)) {
                $composer3.startReplaceGroup(330212399);
                ComposerKt.sourceInformation($composer3, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                Object it$iv4 = $composer3.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = SnapshotStateKt.mutableStateOf$default(String.valueOf(ResponseIdleTimeoutSection$lambda$163(seconds$delegate)), (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                MutableState text$delegate = (MutableState) it$iv4;
                $composer3.endReplaceGroup();
                Integer parsed = StringsKt.toIntOrNull(StringsKt.trim(ResponseIdleTimeoutSection$lambda$172(text$delegate)).toString());
                boolean valid = parsed != null && new IntRange(30, 3600).contains(parsed.intValue());
                $composer3.startReplaceGroup(330220790);
                ComposerKt.sourceInformation($composer3, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                Object it$iv5 = $composer3.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    customOpen$delegate = customOpen$delegate2;
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda20
                        public final Object invoke() {
                            return ProviderDetailScreenKt.ResponseIdleTimeoutSection$lambda$175$lambda$174(customOpen$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv5);
                    it$iv5 = value$iv5;
                } else {
                    customOpen$delegate = customOpen$delegate2;
                }
                $composer3.endReplaceGroup();
                boolean valid2 = valid;
                $composer2 = $composer3;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv5, ComposableLambdaKt.rememberComposableLambda(-1544015960, true, new C01313(parsed, setting, context, instanceId, seconds$delegate, valid, customOpen$delegate), $composer3, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1133510886, true, new AnonymousClass4(customOpen$delegate), $composer3, 54), (Function2) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m386getLambda30$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(854833859, true, new AnonymousClass5(valid2, text$delegate), $composer3, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
            } else {
                $composer2 = $composer3;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda21
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderDetailScreenKt.ResponseIdleTimeoutSection$lambda$176(instanceId, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ResponseIdleTimeoutSection$lambda$163(MutableState<Integer> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    private static final void ResponseIdleTimeoutSection$lambda$164(MutableState<Integer> mutableState, int i) {
        Object value$iv = Integer.valueOf(i);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ResponseIdleTimeoutSection$lambda$166(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ResponseIdleTimeoutSection$lambda$167(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean ResponseIdleTimeoutSection$lambda$169(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ResponseIdleTimeoutSection$lambda$170(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ResponseIdleTimeoutSection$label(Context context, int s) {
        switch (s) {
            case HangDetector.STALL_STACK_DEPTH /* 120 */:
                String string = context.getString(R.string.response_idle_timeout_2min_default);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            case 300:
                String string2 = context.getString(R.string.response_idle_timeout_5min);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            case 600:
                String string3 = context.getString(R.string.response_idle_timeout_10min);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            case 1800:
                String string4 = context.getString(R.string.response_idle_timeout_30min);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return string4;
            case 3600:
                String string5 = context.getString(R.string.response_idle_timeout_60min);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                return string5;
            default:
                String string6 = context.getString(R.string.response_idle_timeout_seconds, Integer.valueOf(s));
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                return string6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ResponseIdleTimeoutSection$apply(ResponseIdleTimeoutSetting setting, Context context, String $instanceId, MutableState<Integer> mutableState, int s) {
        setting.set(context, $instanceId, Integer.valueOf(s));
        ResponseIdleTimeoutSection$lambda$164(mutableState, setting.seconds(context, $instanceId));
        AppLogger.INSTANCE.info(TAG, "Set responseIdleTimeout=" + ResponseIdleTimeoutSection$lambda$163(mutableState) + "s for " + $instanceId);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderDetailScreenKt$ResponseIdleTimeoutSection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderDetailScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class C01301 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<Boolean> $customOpen$delegate;
        final /* synthetic */ String $instanceId;
        final /* synthetic */ MutableState<Boolean> $menuOpen$delegate;
        final /* synthetic */ MutableState<Integer> $seconds$delegate;
        final /* synthetic */ ResponseIdleTimeoutSetting $setting;

        C01301(MutableState<Boolean> mutableState, MutableState<Integer> mutableState2, Context context, ResponseIdleTimeoutSetting responseIdleTimeoutSetting, String str, MutableState<Boolean> mutableState3) {
            this.$menuOpen$delegate = mutableState;
            this.$seconds$delegate = mutableState2;
            this.$context = context;
            this.$setting = responseIdleTimeoutSetting;
            this.$instanceId = str;
            this.$customOpen$delegate = mutableState3;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C1613@83466L941:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1070881927, $changed, -1, "com.openminis.app.ui.settings.ResponseIdleTimeoutSection.<anonymous> (ProviderDetailScreen.kt:1613)");
                }
                final MutableState<Boolean> mutableState = this.$menuOpen$delegate;
                final MutableState<Integer> mutableState2 = this.$seconds$delegate;
                final Context context = this.$context;
                ResponseIdleTimeoutSetting responseIdleTimeoutSetting = this.$setting;
                String str = this.$instanceId;
                MutableState<Boolean> mutableState3 = this.$customOpen$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Modifier modifier$iv = Modifier.Companion;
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
                ComposerKt.sourceInformationMarkerStart($composer, -779106732, "C1615@83521L62,1616@83611L19,1619@83733L76,1614@83484L340,1621@83890L20,1621@83912L485,1621@83837L560:ProviderDetailScreen.kt#jsbuih");
                String strStringResource = StringResources_androidKt.stringResource(R.string.provider_detail_response_idle_timeout, $composer, 0);
                $composer.startReplaceGroup(-1826244623);
                ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                Object value$iv = $composer.rememberedValue();
                if (value$iv == Composer.Companion.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ResponseIdleTimeoutSection$1$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ProviderDetailScreenKt.C01301.invoke$lambda$4$lambda$1$lambda$0(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                $composer.endReplaceGroup();
                SettingsComponentsKt.m682SettingsRowGQfvpZY(strStringResource, null, null, 0L, (Function0) value$iv, false, false, 0L, ComposableLambdaKt.rememberComposableLambda(-1795571665, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ResponseIdleTimeoutSection$1$1$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C1619@83778L11,1619@83735L72:ProviderDetailScreen.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1795571665, $changed2, -1, "com.openminis.app.ui.settings.ResponseIdleTimeoutSection.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:1619)");
                        }
                        TextKt.Text--4IGK_g(ProviderDetailScreenKt.ResponseIdleTimeoutSection$label(context, ProviderDetailScreenKt.ResponseIdleTimeoutSection$lambda$163(mutableState2)), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), 0.0f, null, $composer, 102457344, 0, 1678);
                boolean zResponseIdleTimeoutSection$lambda$166 = ProviderDetailScreenKt.ResponseIdleTimeoutSection$lambda$166(mutableState);
                $composer.startReplaceGroup(-1826235694);
                ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ResponseIdleTimeoutSection$1$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return ProviderDetailScreenKt.C01301.invoke$lambda$4$lambda$3$lambda$2(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenu-IlH_yew(zResponseIdleTimeoutSection$lambda$166, (Function0) it$iv, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1128271342, true, new ProviderDetailScreenKt$ResponseIdleTimeoutSection$1$1$4(responseIdleTimeoutSetting, context, str, mutableState2, mutableState, mutableState3), $composer, 54), $composer, 48, 48, 2044);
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
        public static final Unit invoke$lambda$4$lambda$1$lambda$0(MutableState $menuOpen$delegate) {
            ProviderDetailScreenKt.ResponseIdleTimeoutSection$lambda$167($menuOpen$delegate, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState $menuOpen$delegate) {
            ProviderDetailScreenKt.ResponseIdleTimeoutSection$lambda$167($menuOpen$delegate, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ResponseIdleTimeoutSection$lambda$172(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ResponseIdleTimeoutSection$lambda$173(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ResponseIdleTimeoutSection$lambda$175$lambda$174(MutableState $customOpen$delegate) {
        ResponseIdleTimeoutSection$lambda$170($customOpen$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderDetailScreenKt$ResponseIdleTimeoutSection$5, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderDetailScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $text$delegate;
        final /* synthetic */ boolean $valid;

        AnonymousClass5(boolean z, MutableState<String> mutableState) {
            this.$valid = z;
            this.$text$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1645@84990L49,1643@84901L536:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(854833859, $changed, -1, "com.openminis.app.ui.settings.ResponseIdleTimeoutSection.<anonymous> (ProviderDetailScreen.kt:1643)");
                }
                String strResponseIdleTimeoutSection$lambda$172 = ProviderDetailScreenKt.ResponseIdleTimeoutSection$lambda$172(this.$text$delegate);
                boolean z = !this.$valid;
                KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getNumber-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                $composer.startReplaceGroup(297117936);
                ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                final MutableState<String> mutableState = this.$text$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ResponseIdleTimeoutSection$5$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return ProviderDetailScreenKt.AnonymousClass5.invoke$lambda$2$lambda$1(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strResponseIdleTimeoutSection$lambda$172, (Function1) it$iv, (Modifier) null, false, false, (TextStyle) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m387getLambda31$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, z, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1572912, 12779520, 0, 8216508);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(MutableState $text$delegate, String v) throws IOException {
            Intrinsics.checkNotNullParameter(v, "v");
            String $this$filterTo$iv$iv = v;
            Appendable destination$iv$iv = new StringBuilder();
            int length = $this$filterTo$iv$iv.length();
            for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
                char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
                if (Character.isDigit(element$iv$iv)) {
                    destination$iv$iv.append(element$iv$iv);
                }
            }
            String $this$filter$iv = ((StringBuilder) destination$iv$iv).toString();
            ProviderDetailScreenKt.ResponseIdleTimeoutSection$lambda$173($text$delegate, StringsKt.take($this$filter$iv, 4));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderDetailScreenKt$ResponseIdleTimeoutSection$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderDetailScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class C01313 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<Boolean> $customOpen$delegate;
        final /* synthetic */ String $instanceId;
        final /* synthetic */ Integer $parsed;
        final /* synthetic */ MutableState<Integer> $seconds$delegate;
        final /* synthetic */ ResponseIdleTimeoutSetting $setting;
        final /* synthetic */ boolean $valid;

        C01313(Integer num, ResponseIdleTimeoutSetting responseIdleTimeoutSetting, Context context, String str, MutableState<Integer> mutableState, boolean z, MutableState<Boolean> mutableState2) {
            this.$parsed = num;
            this.$setting = responseIdleTimeoutSetting;
            this.$context = context;
            this.$instanceId = str;
            this.$seconds$delegate = mutableState;
            this.$valid = z;
            this.$customOpen$delegate = mutableState2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1657@85605L49,1655@85526L187:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1544015960, $changed, -1, "com.openminis.app.ui.settings.ResponseIdleTimeoutSection.<anonymous> (ProviderDetailScreen.kt:1655)");
                }
                $composer.startReplaceGroup(297137616);
                ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$parsed) | $composer.changedInstance(this.$setting) | $composer.changedInstance(this.$context) | $composer.changed(this.$instanceId) | $composer.changed(this.$seconds$delegate);
                final Integer num = this.$parsed;
                final MutableState<Boolean> mutableState = this.$customOpen$delegate;
                final ResponseIdleTimeoutSetting responseIdleTimeoutSetting = this.$setting;
                final Context context = this.$context;
                final String str = this.$instanceId;
                final MutableState<Integer> mutableState2 = this.$seconds$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ResponseIdleTimeoutSection$3$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ProviderDetailScreenKt.C01313.invoke$lambda$2$lambda$1(num, mutableState, responseIdleTimeoutSetting, context, str, mutableState2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) it$iv, (Modifier) null, this.$valid, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m383getLambda28$app_githubDebug(), $composer, 805306368, 506);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(Integer $parsed, MutableState $customOpen$delegate, ResponseIdleTimeoutSetting $setting, Context $context, String $instanceId, MutableState $seconds$delegate) {
            ProviderDetailScreenKt.ResponseIdleTimeoutSection$lambda$170($customOpen$delegate, false);
            if ($parsed != null) {
                int it = $parsed.intValue();
                ProviderDetailScreenKt.ResponseIdleTimeoutSection$apply($setting, $context, $instanceId, $seconds$delegate, it);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderDetailScreenKt$ResponseIdleTimeoutSection$4, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderDetailScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $customOpen$delegate;

        AnonymousClass4(MutableState<Boolean> mutableState) {
            this.$customOpen$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $customOpen$delegate) {
            ProviderDetailScreenKt.ResponseIdleTimeoutSection$lambda$170($customOpen$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1661@85823L22,1661@85802L122:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1133510886, $changed, -1, "com.openminis.app.ui.settings.ResponseIdleTimeoutSection.<anonymous> (ProviderDetailScreen.kt:1661)");
            }
            $composer.startReplaceGroup(297144565);
            ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$customOpen$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ResponseIdleTimeoutSection$4$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ProviderDetailScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m384getLambda29$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final String compactTokens(Integer n) {
        int iIntValue;
        StringBuilder sb;
        String strValueOf;
        if (n == null || n.intValue() <= 0) {
            return null;
        }
        if (n.intValue() >= 1000000) {
            if (n.intValue() % 1000000 == 0) {
                strValueOf = String.valueOf(n.intValue() / 1000000);
            } else {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                strValueOf = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(((double) n.intValue()) / 1000000.0d)}, 1));
                Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
            }
            return strValueOf + "M";
        }
        if (n.intValue() < 1000) {
            return n.toString();
        }
        if (n.intValue() % 1024 == 0) {
            iIntValue = n.intValue() / 1024;
            sb = new StringBuilder();
        } else {
            iIntValue = n.intValue() / 1000;
            sb = new StringBuilder();
        }
        return sb.append(iIntValue).append("K").toString();
    }

    public static final void ModelTestPill(final String label, final boolean enabled, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer3 = $composer.startRestartGroup(-1877976290);
        ComposerKt.sourceInformation($composer3, "C(ModelTestPill)P(1)1681@86536L11,1684@86611L10,1682@86560L431:ProviderDetailScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(enabled) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1877976290, $dirty2, -1, "com.openminis.app.ui.settings.ModelTestPill (ProviderDetailScreen.kt:1680)");
            }
            long accent = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU();
            TextStyle labelMedium = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium();
            $composer3.startReplaceGroup(1065749136);
            ComposerKt.sourceInformation($composer3, "1685@86690L11");
            long j = enabled ? accent : MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(label, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(accent, enabled ? 0.14f : 0.06f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), enabled, (String) null, (Role) null, (MutableInteractionSource) null, function0, 14, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(6)), j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, labelMedium, $composer2, $dirty2 & 14, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$$ExternalSyntheticLambda15
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderDetailScreenKt.ModelTestPill$lambda$177(label, enabled, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
