package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AltRouteKt;
import androidx.compose.material.icons.filled.AutoAwesomeKt;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.CloudKt;
import androidx.compose.material.icons.filled.DiamondKt;
import androidx.compose.material.icons.filled.FlashOnKt;
import androidx.compose.material.icons.filled.HubKt;
import androidx.compose.material.icons.filled.KeyKt;
import androidx.compose.material.icons.filled.PersonKt;
import androidx.compose.material.icons.filled.TerminalKt;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material.icons.filled.VisibilityOffKt;
import androidx.compose.material.icons.outlined.GraphicEqKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SegmentedButtonColors;
import androidx.compose.material3.SegmentedButtonDefaults;
import androidx.compose.material3.SegmentedButtonKt;
import androidx.compose.material3.SingleChoiceSegmentedButtonRowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import androidx.webkit.ProxyConfig;
import com.mibot.core.oauth.OpenRouterAuth;
import com.mibot.core.oauth.XaiAuth;
import com.mibot.core.shell.HelperHandoff;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.auth.CopilotDeviceFlow;
import com.openminis.app.auth.KimiDeviceFlow;
import com.openminis.app.data.model.ImageEndpointMode;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderCredential;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.model.VoiceProviderTemplate;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.providers.PresetUiKt;
import com.openminis.app.mibot.providers.ProviderPreset;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.SectionDesignKt;
import com.openminis.app.ui.components.SectionTextFieldKt;
import com.openminis.app.util.CopilotFeatureFlag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: AddProviderScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0007\u001a\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\nH\u0002\u001a\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\u0006\u0010\u000f\u001a\u00020\nH\u0002\u001a[\u0010\u0012\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00142\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u00142\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u0014H\u0003¢\u0006\u0002\u0010\u0019\u001a7\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0014H\u0003¢\u0006\u0002\u0010\u001c\u001a\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\nH\u0002\u001a\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\nH\u0002\u001aY\u0010 \u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00182\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010$\u001a{\u0010%\u001a\u00020\u0001*\u00020&2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u001e2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00010\u00142\u0006\u0010*\u001a\u00020\u001e2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00010\u00142\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010.\u001a7\u0010/\u001a\u00020\u0001*\u00020&2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u00100\u001a\u0010\u00101\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\u001eH\u0002\u001a\r\u00103\u001a\u000204H\u0003¢\u0006\u0002\u00105\"\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066²\u0006\n\u00107\u001a\u000208X\u008a\u008e\u0002²\u0006\f\u00109\u001a\u0004\u0018\u00010\nX\u008a\u008e\u0002²\u0006\f\u0010:\u001a\u0004\u0018\u00010\u0011X\u008a\u008e\u0002²\u0006\f\u0010;\u001a\u0004\u0018\u00010\u0016X\u008a\u008e\u0002²\u0006\f\u0010<\u001a\u0004\u0018\u00010\u0018X\u008a\u008e\u0002²\u0006\n\u0010=\u001a\u00020>X\u008a\u0084\u0002²\u0006\n\u0010'\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010?\u001a\u00020-X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010@\u001a\u00020-X\u008a\u008e\u0002²\u0006\n\u0010A\u001a\u00020-X\u008a\u008e\u0002²\u0006\n\u0010B\u001a\u00020-X\u008a\u008e\u0002²\u0006\n\u0010C\u001a\u00020-X\u008a\u008e\u0002²\u0006\n\u0010D\u001a\u00020-X\u008a\u008e\u0002²\u0006\f\u0010E\u001a\u0004\u0018\u00010\u001eX\u008a\u008e\u0002²\u0006\f\u0010F\u001a\u0004\u0018\u00010\u001eX\u008a\u008e\u0002²\u0006\n\u0010G\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010A\u001a\u00020-X\u008a\u008e\u0002²\u0006\f\u0010H\u001a\u0004\u0018\u00010IX\u008a\u008e\u0002²\u0006\f\u0010J\u001a\u0004\u0018\u00010KX\u008a\u008e\u0002²\u0006\f\u0010L\u001a\u0004\u0018\u00010MX\u008a\u008e\u0002²\u0006\n\u0010N\u001a\u00020-X\u008a\u008e\u0002"}, d2 = {"AddProviderScreen", "", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "onBack", "Lkotlin/Function0;", "onSaved", "(Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "providerDisplayOrder", "", "Lcom/openminis/app/data/model/ProviderType;", "providerIcon", "Lkotlin/Pair;", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Landroidx/compose/ui/graphics/Color;", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "availableCredentials", "Lcom/openminis/app/data/model/ProviderCredential;", "ChooseProviderScreen", "onSelect", "Lkotlin/Function1;", "onSelectVoiceTemplate", "Lcom/openminis/app/data/model/VoiceProviderTemplate;", "onSelectPreset", "Lcom/openminis/app/mibot/providers/ProviderPreset;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ChooseCredentialScreen", "providerType", "(Lcom/openminis/app/data/model/ProviderType;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "apiKeyDescription", "", "oauthDescription", "ConfigureProviderScreen", "credentialType", "voiceTemplate", "preset", "(Lcom/openminis/app/data/model/ProviderType;Lcom/openminis/app/data/model/ProviderCredential;Lcom/openminis/app/data/repository/ProviderRepository;Lcom/openminis/app/data/model/VoiceProviderTemplate;Lcom/openminis/app/mibot/providers/ProviderPreset;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ApiKeyConfigSection", "Landroidx/compose/foundation/layout/ColumnScope;", "label", "apiKey", "onApiKeyChange", "customBaseURL", "onCustomBaseURLChange", "initialAppendV1", "", "(Landroidx/compose/foundation/layout/ColumnScope;Lcom/openminis/app/data/model/ProviderType;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/openminis/app/data/repository/ProviderRepository;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "OAuthConfigSection", "(Landroidx/compose/foundation/layout/ColumnScope;Lcom/openminis/app/data/model/ProviderType;Ljava/lang/String;Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "maskOAuthToken", HelperHandoff.KEY_TOKEN, "rememberSaveOnce", "Lcom/openminis/app/ui/settings/SaveOnce;", "(Landroidx/compose/runtime/Composer;I)Lcom/openminis/app/ui/settings/SaveOnce;", "app_githubDebug", "step", "Lcom/openminis/app/ui/settings/AddProviderStep;", "selectedType", "selectedCredential", "selectedVoiceTemplate", "selectedPreset", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "labelEdited", "showApiKeyPlaintext", "appendV1Suffix", "useResponsesAPI", "isAuthenticating", "isAuthenticated", "maskedToken", "errorMessage", "manualToken", "kimiDeviceAuth", "Lcom/openminis/app/auth/KimiDeviceFlow$DeviceAuthorization;", "kimiLoginJob", "Lkotlinx/coroutines/Job;", "copilotDeviceAuth", "Lcom/openminis/app/auth/CopilotDeviceFlow$DeviceAuthorization;", "showCopilotDisclaimer"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AddProviderScreenKt {
    private static final List<ProviderType> providerDisplayOrder = CollectionsKt.listOf((Object[]) new ProviderType[]{ProviderType.openAI, ProviderType.anthropic, ProviderType.gemini, ProviderType.xAI, ProviderType.kimiCode, ProviderType.openRouter});

    /* JADX INFO: compiled from: AddProviderScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AddProviderStep.values().length];
            try {
                iArr[AddProviderStep.CHOOSE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[AddProviderStep.CHOOSE_CREDENTIAL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[AddProviderStep.CONFIGURE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ProviderType.values().length];
            try {
                iArr2[ProviderType.openAI.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[ProviderType.anthropic.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[ProviderType.gemini.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[ProviderType.openRouter.ordinal()] = 4;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[ProviderType.xAI.ordinal()] = 5;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[ProviderType.kimiCode.ordinal()] = 6;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr2[ProviderType.githubCopilot.ordinal()] = 7;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr2[ProviderType.openAIResponses.ordinal()] = 8;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr2[ProviderType.antigravity.ordinal()] = 9;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr2[ProviderType.unsupported.ordinal()] = 10;
            } catch (NoSuchFieldError e13) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddProviderScreen$lambda$27(ProviderRepository providerRepository, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        AddProviderScreen(providerRepository, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApiKeyConfigSection$lambda$64(ColumnScope columnScope, ProviderType providerType, String str, String str2, Function1 function1, String str3, Function1 function2, ProviderRepository providerRepository, Boolean bool, Function0 function0, int i, int i2, Composer composer, int i3) {
        ApiKeyConfigSection(columnScope, providerType, str, str2, function1, str3, function2, providerRepository, bool, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChooseCredentialScreen$lambda$33(ProviderType providerType, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        ChooseCredentialScreen(providerType, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChooseProviderScreen$lambda$32(Function0 function0, Function1 function1, Function1 function2, Function1 function3, int i, int i2, Composer composer, int i3) {
        ChooseProviderScreen(function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigureProviderScreen$lambda$50(ProviderType providerType, ProviderCredential providerCredential, ProviderRepository providerRepository, VoiceProviderTemplate voiceProviderTemplate, ProviderPreset providerPreset, Function0 function0, Function0 function1, int i, int i2, Composer composer, int i3) {
        ConfigureProviderScreen(providerType, providerCredential, providerRepository, voiceProviderTemplate, providerPreset, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OAuthConfigSection$lambda$112(ColumnScope columnScope, ProviderType providerType, String str, ProviderRepository providerRepository, Function0 function0, int i, Composer composer, int i2) {
        OAuthConfigSection(columnScope, providerType, str, providerRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AddProviderScreen(final ProviderRepository providerRepository, final Function0<Unit> onBack, final Function0<Unit> onSaved, Composer $composer, final int $changed) {
        final MutableState selectedPreset$delegate;
        final MutableState selectedType$delegate;
        final MutableState selectedVoiceTemplate$delegate;
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onSaved, "onSaved");
        Composer $composer2 = $composer.startRestartGroup(797555860);
        ComposerKt.sourceInformation($composer2, "C(AddProviderScreen)P(2)95@4268L56,96@4349L48,97@4428L54,101@4735L98,106@5011L84,110@5294L1140,141@6587L16,141@6528L75:AddProviderScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(providerRepository) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(onSaved) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(797555860, $dirty2, -1, "com.openminis.app.ui.settings.AddProviderScreen (AddProviderScreen.kt:94)");
            }
            $composer2.startReplaceGroup(-43738321);
            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(AddProviderStep.CHOOSE_TYPE, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState step$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-43735737);
            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState selectedType$delegate2 = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-43733203);
            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(objMutableStateOf$default);
                it$iv3 = objMutableStateOf$default;
            }
            final MutableState selectedCredential$delegate = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-43723335);
            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(objMutableStateOf$default2);
                it$iv4 = objMutableStateOf$default2;
            }
            final MutableState mutableState = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-43714517);
            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv5 = value$iv3;
            }
            final MutableState mutableState2 = (MutableState) it$iv5;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-43704405);
            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 112) == 32;
            Object value$iv4 = $composer2.rememberedValue();
            if (invalid$iv || value$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AddProviderScreenKt.AddProviderScreen$lambda$16$lambda$15(onBack, step$delegate, selectedType$delegate2, mutableState2, mutableState, selectedCredential$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
            }
            final Function0 handleBack = (Function0) value$iv4;
            $composer2.endReplaceGroup();
            boolean z = AddProviderScreen$lambda$1(step$delegate) != AddProviderStep.CHOOSE_TYPE;
            $composer2.startReplaceGroup(-43664153);
            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(handleBack);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AddProviderScreenKt.AddProviderScreen$lambda$18$lambda$17(handleBack);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv6 = value$iv5;
            }
            $composer2.endReplaceGroup();
            BackHandlerKt.BackHandler(z, (Function0) it$iv6, $composer2, 0, 0);
            switch (WhenMappings.$EnumSwitchMapping$0[AddProviderScreen$lambda$1(step$delegate).ordinal()]) {
                case 1:
                    $composer2.startReplaceGroup(-43660055);
                    ComposerKt.sourceInformation($composer2, "146@6740L468,173@7971L394,158@7239L694,144@6662L1714");
                    $composer2.startReplaceGroup(-43658805);
                    ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
                    Object it$iv7 = $composer2.rememberedValue();
                    if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                        selectedPreset$delegate = mutableState2;
                        selectedType$delegate = selectedType$delegate2;
                        Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AddProviderScreenKt.AddProviderScreen$lambda$20$lambda$19(selectedPreset$delegate, selectedType$delegate, selectedCredential$delegate, step$delegate, (ProviderType) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv6);
                        it$iv7 = value$iv6;
                    } else {
                        selectedPreset$delegate = mutableState2;
                        selectedType$delegate = selectedType$delegate2;
                    }
                    Function1 function1 = (Function1) it$iv7;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(-43619487);
                    ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
                    Object it$iv8 = $composer2.rememberedValue();
                    if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                        selectedVoiceTemplate$delegate = mutableState;
                        Object value$iv7 = new Function1() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AddProviderScreenKt.AddProviderScreen$lambda$22$lambda$21(selectedVoiceTemplate$delegate, selectedType$delegate, selectedCredential$delegate, step$delegate, (VoiceProviderTemplate) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv7);
                        it$iv8 = value$iv7;
                    } else {
                        selectedVoiceTemplate$delegate = mutableState;
                    }
                    Function1 function2 = (Function1) it$iv8;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(-43642611);
                    ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
                    Object it$iv9 = $composer2.rememberedValue();
                    if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                        final MutableState mutableState3 = selectedPreset$delegate;
                        final MutableState mutableState4 = selectedType$delegate;
                        final MutableState mutableState5 = selectedVoiceTemplate$delegate;
                        Object value$iv8 = new Function1() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AddProviderScreenKt.AddProviderScreen$lambda$24$lambda$23(mutableState3, mutableState4, step$delegate, mutableState5, selectedCredential$delegate, (ProviderPreset) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv8);
                        it$iv9 = value$iv8;
                    }
                    $composer2.endReplaceGroup();
                    ChooseProviderScreen(handleBack, function1, function2, (Function1) it$iv9, $composer2, 3504, 0);
                    $composer2.endReplaceGroup();
                    break;
                case 2:
                    $composer2.startReplaceGroup(-43605189);
                    ComposerKt.sourceInformation($composer2, "185@8545L126,182@8422L260");
                    ProviderType providerTypeAddProviderScreen$lambda$4 = AddProviderScreen$lambda$4(selectedType$delegate2);
                    Intrinsics.checkNotNull(providerTypeAddProviderScreen$lambda$4);
                    $composer2.startReplaceGroup(-43601387);
                    ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
                    Object it$iv10 = $composer2.rememberedValue();
                    if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv9 = new Function1() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AddProviderScreenKt.AddProviderScreen$lambda$26$lambda$25(selectedCredential$delegate, step$delegate, (ProviderCredential) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv9);
                        it$iv10 = value$iv9;
                    }
                    $composer2.endReplaceGroup();
                    ChooseCredentialScreen(providerTypeAddProviderScreen$lambda$4, handleBack, (Function1) it$iv10, $composer2, 384);
                    $composer2.endReplaceGroup();
                    break;
                case 3:
                    $composer2.startReplaceGroup(-43595580);
                    ComposerKt.sourceInformation($composer2, "190@8720L333");
                    ProviderType providerTypeAddProviderScreen$lambda$5 = AddProviderScreen$lambda$4(selectedType$delegate2);
                    Intrinsics.checkNotNull(providerTypeAddProviderScreen$lambda$5);
                    ProviderCredential providerCredentialAddProviderScreen$lambda$7 = AddProviderScreen$lambda$7(selectedCredential$delegate);
                    Intrinsics.checkNotNull(providerCredentialAddProviderScreen$lambda$7);
                    ConfigureProviderScreen(providerTypeAddProviderScreen$lambda$5, providerCredentialAddProviderScreen$lambda$7, providerRepository, AddProviderScreen$lambda$10(mutableState), AddProviderScreen$lambda$13(mutableState2), handleBack, onSaved, $composer2, (($dirty2 << 6) & 896) | (($dirty2 << 12) & 3670016), 0);
                    $composer2.endReplaceGroup();
                    break;
                default:
                    $composer2.startReplaceGroup(-43661015);
                    $composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AddProviderScreenKt.AddProviderScreen$lambda$27(providerRepository, onBack, onSaved, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final AddProviderStep AddProviderScreen$lambda$1(MutableState<AddProviderStep> mutableState) {
        MutableState<AddProviderStep> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final ProviderType AddProviderScreen$lambda$4(MutableState<ProviderType> mutableState) {
        MutableState<ProviderType> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final ProviderCredential AddProviderScreen$lambda$7(MutableState<ProviderCredential> mutableState) {
        MutableState<ProviderCredential> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final VoiceProviderTemplate AddProviderScreen$lambda$10(MutableState<VoiceProviderTemplate> mutableState) {
        MutableState<VoiceProviderTemplate> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final ProviderPreset AddProviderScreen$lambda$13(MutableState<ProviderPreset> mutableState) {
        MutableState<ProviderPreset> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddProviderScreen$lambda$16$lambda$15(Function0 $onBack, MutableState $step$delegate, MutableState $selectedType$delegate, MutableState $selectedPreset$delegate, MutableState $selectedVoiceTemplate$delegate, MutableState $selectedCredential$delegate) {
        switch (WhenMappings.$EnumSwitchMapping$0[AddProviderScreen$lambda$1($step$delegate).ordinal()]) {
            case 1:
                $onBack.invoke();
                break;
            case 2:
                $step$delegate.setValue(AddProviderStep.CHOOSE_TYPE);
                $selectedType$delegate.setValue(null);
                $selectedPreset$delegate.setValue(null);
                break;
            case 3:
                if (AddProviderScreen$lambda$10($selectedVoiceTemplate$delegate) == null) {
                    ProviderType providerTypeAddProviderScreen$lambda$4 = AddProviderScreen$lambda$4($selectedType$delegate);
                    Intrinsics.checkNotNull(providerTypeAddProviderScreen$lambda$4);
                    if (availableCredentials(providerTypeAddProviderScreen$lambda$4).size() == 1) {
                        $step$delegate.setValue(AddProviderStep.CHOOSE_TYPE);
                        $selectedType$delegate.setValue(null);
                    } else {
                        $step$delegate.setValue(AddProviderStep.CHOOSE_CREDENTIAL);
                    }
                } else {
                    $step$delegate.setValue(AddProviderStep.CHOOSE_TYPE);
                    $selectedType$delegate.setValue(null);
                    $selectedVoiceTemplate$delegate.setValue(null);
                    $selectedPreset$delegate.setValue(null);
                }
                $selectedCredential$delegate.setValue(null);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddProviderScreen$lambda$18$lambda$17(Function0 $handleBack) {
        $handleBack.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddProviderScreen$lambda$20$lambda$19(MutableState $selectedPreset$delegate, MutableState $selectedType$delegate, MutableState $selectedCredential$delegate, MutableState $step$delegate, ProviderType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        $selectedPreset$delegate.setValue(null);
        $selectedType$delegate.setValue(type);
        List<ProviderCredential> listAvailableCredentials = availableCredentials(type);
        if (listAvailableCredentials.size() != 1) {
            $step$delegate.setValue(AddProviderStep.CHOOSE_CREDENTIAL);
        } else {
            $selectedCredential$delegate.setValue((ProviderCredential) CollectionsKt.first((List) listAvailableCredentials));
            $step$delegate.setValue(AddProviderStep.CONFIGURE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddProviderScreen$lambda$24$lambda$23(MutableState $selectedPreset$delegate, MutableState $selectedType$delegate, MutableState $step$delegate, MutableState $selectedVoiceTemplate$delegate, MutableState $selectedCredential$delegate, ProviderPreset preset) {
        Intrinsics.checkNotNullParameter(preset, "preset");
        ProviderType type = preset.getProviderType();
        if (type != ProviderType.openRouter) {
            if (type != null) {
                $selectedPreset$delegate.setValue(preset);
                $selectedVoiceTemplate$delegate.setValue(preset.asTemplate());
                $selectedType$delegate.setValue(type);
                $selectedCredential$delegate.setValue(ProviderCredential.apiKey);
                $step$delegate.setValue(AddProviderStep.CONFIGURE);
            }
        } else {
            $selectedPreset$delegate.setValue(preset);
            $selectedType$delegate.setValue(type);
            $step$delegate.setValue(AddProviderStep.CHOOSE_CREDENTIAL);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddProviderScreen$lambda$22$lambda$21(MutableState $selectedVoiceTemplate$delegate, MutableState $selectedType$delegate, MutableState $selectedCredential$delegate, MutableState $step$delegate, VoiceProviderTemplate template) {
        Intrinsics.checkNotNullParameter(template, "template");
        $selectedVoiceTemplate$delegate.setValue(template);
        $selectedType$delegate.setValue(template.getProviderType());
        $selectedCredential$delegate.setValue(ProviderCredential.apiKey);
        $step$delegate.setValue(AddProviderStep.CONFIGURE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddProviderScreen$lambda$26$lambda$25(MutableState $selectedCredential$delegate, MutableState $step$delegate, ProviderCredential credential) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        $selectedCredential$delegate.setValue(credential);
        $step$delegate.setValue(AddProviderStep.CONFIGURE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<ImageVector, Color> providerIcon(ProviderType type) {
        switch (WhenMappings.$EnumSwitchMapping$1[type.ordinal()]) {
            case 1:
                return TuplesKt.to(HubKt.getHub(Icons.INSTANCE.getDefault()), Color.m5193boximpl(ColorKt.Color(4283215696L)));
            case 2:
                return TuplesKt.to(AutoAwesomeKt.getAutoAwesome(Icons.INSTANCE.getDefault()), Color.m5193boximpl(ColorKt.Color(4289415100L)));
            case 3:
                return TuplesKt.to(DiamondKt.getDiamond(Icons.INSTANCE.getDefault()), Color.m5193boximpl(ColorKt.Color(4282557941L)));
            case 4:
                return TuplesKt.to(AltRouteKt.getAltRoute(Icons.INSTANCE.getDefault()), Color.m5193boximpl(ColorKt.Color(4278238420L)));
            case 5:
                return TuplesKt.to(FlashOnKt.getFlashOn(Icons.INSTANCE.getDefault()), Color.m5193boximpl(ColorKt.Color(4294930499L)));
            case 6:
                return TuplesKt.to(TerminalKt.getTerminal(Icons.INSTANCE.getDefault()), Color.m5193boximpl(ColorKt.Color(4284246976L)));
            case 7:
                return TuplesKt.to(TerminalKt.getTerminal(Icons.INSTANCE.getDefault()), Color.m5193boximpl(ColorKt.Color(4285420692L)));
            case 8:
                return TuplesKt.to(HubKt.getHub(Icons.INSTANCE.getDefault()), Color.m5193boximpl(ColorKt.Color(4283215696L)));
            case 9:
            case 10:
                return TuplesKt.to(CloudKt.getCloud(Icons.INSTANCE.getDefault()), Color.m5193boximpl(ColorKt.Color(4288585374L)));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final List<ProviderCredential> availableCredentials(ProviderType type) {
        switch (WhenMappings.$EnumSwitchMapping$1[type.ordinal()]) {
            case 1:
            case 2:
                return CollectionsKt.listOf((Object[]) new ProviderCredential[]{ProviderCredential.apiKey, ProviderCredential.oauth});
            case 3:
                return CollectionsKt.listOf(ProviderCredential.apiKey);
            case 4:
                return CollectionsKt.listOf((Object[]) new ProviderCredential[]{ProviderCredential.apiKey, ProviderCredential.oauth});
            case 5:
                return CollectionsKt.listOf((Object[]) new ProviderCredential[]{ProviderCredential.oauth, ProviderCredential.apiKey});
            case 6:
                return CollectionsKt.listOf((Object[]) new ProviderCredential[]{ProviderCredential.oauth, ProviderCredential.apiKey});
            case 7:
                return CollectionsKt.listOf(ProviderCredential.oauth);
            case 8:
                return CollectionsKt.listOf((Object[]) new ProviderCredential[]{ProviderCredential.apiKey, ProviderCredential.oauth});
            case 9:
            case 10:
                return CollectionsKt.listOf(ProviderCredential.apiKey);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChooseProviderScreen$lambda$29$lambda$28(VoiceProviderTemplate it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChooseProviderScreen$lambda$31$lambda$30(ProviderPreset it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final void ChooseProviderScreen(final Function0<Unit> function0, final Function1<? super ProviderType, Unit> function1, Function1<? super VoiceProviderTemplate, Unit> function2, Function1<? super ProviderPreset, Unit> function3, Composer $composer, final int $changed, final int i) {
        Function1<? super VoiceProviderTemplate, Unit> function4;
        Function1<? super ProviderPreset, Unit> function5;
        final Function1<? super VoiceProviderTemplate, Unit> function6;
        final Function1<? super ProviderPreset, Unit> function7;
        Function1<? super VoiceProviderTemplate, Unit> function8;
        Function1<? super ProviderPreset, Unit> function9;
        Composer $composer2 = $composer.startRestartGroup(-171563226);
        ComposerKt.sourceInformation($composer2, "C(ChooseProviderScreen)P(!2,3)274@13072L2,275@13157L2,278@13203L51,280@13287L5689,277@13169L5807:AddProviderScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            function4 = function2;
        } else if (($changed & 384) == 0) {
            function4 = function2;
            $dirty |= $composer2.changedInstance(function4) ? 256 : 128;
        } else {
            function4 = function2;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            function5 = function3;
        } else if (($changed & 3072) == 0) {
            function5 = function3;
            $dirty |= $composer2.changedInstance(function5) ? 2048 : 1024;
        } else {
            function5 = function3;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function9 = function5;
            function8 = function4;
        } else {
            if (i2 != 0) {
                $composer2.startReplaceGroup(2026097117);
                ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AddProviderScreenKt.ChooseProviderScreen$lambda$29$lambda$28((VoiceProviderTemplate) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                function6 = (Function1) it$iv;
                $composer2.endReplaceGroup();
            } else {
                function6 = function4;
            }
            if (i3 != 0) {
                $composer2.startReplaceGroup(2026099837);
                ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
                Object it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AddProviderScreenKt.ChooseProviderScreen$lambda$31$lambda$30((ProviderPreset) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                function7 = (Function1) it$iv2;
                $composer2.endReplaceGroup();
            } else {
                function7 = function5;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-171563226, $dirty, -1, "com.openminis.app.ui.settings.ChooseProviderScreen (AddProviderScreen.kt:276)");
            }
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.provider_list_add_provider, $composer2, 0), function0, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(-1730428412, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt.ChooseProviderScreen.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope SettingsScaffold, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
                    ComposerKt.sourceInformation($composer3, "C282@13419L30,298@14478L7,301@14640L39,302@14702L78,303@14792L2520,300@14571L2741,354@17729L58,356@17835L60,358@17961L970,353@17691L1240,377@18940L30:AddProviderScreen.kt#jsbuih");
                    if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1730428412, $changed2, -1, "com.openminis.app.ui.settings.ChooseProviderScreen.<anonymous> (AddProviderScreen.kt:282)");
                    }
                    PresetUiKt.PresetSections(function7, $composer3, 0);
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer3.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    List offeredTypes = CollectionsKt.plus((Collection<? extends ProviderType>) AddProviderScreenKt.providerDisplayOrder, ProviderType.githubCopilot);
                    SettingsComponentsKt.SettingsSection(LangKt.t("自定义（按协议接入）", "Custom (by protocol)", $composer3, 54), StringResources_androidKt.stringResource(R.string.add_provider_you_can_add_multiple_instances_of_the_sa, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(215794280, true, new AnonymousClass1(offeredTypes, function1), $composer3, 54), $composer3, 3072, 4);
                    List<VoiceProviderTemplate> all = VoiceProviderTemplate.INSTANCE.getAll();
                    List<VoiceProviderTemplate> $this$mapNotNull$iv = all;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                        VoiceProviderTemplate it = (VoiceProviderTemplate) element$iv$iv$iv;
                        String note = it.getNote();
                        if (note != null) {
                            destination$iv$iv.add(note);
                        }
                    }
                    List templateNotes = (List) destination$iv$iv;
                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.add_provider_voice_chat_providers, $composer3, 0), CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf(StringResources_androidKt.stringResource(R.string.add_provider_voice_templates_footer, $composer3, 0)), (Iterable) templateNotes), StringUtils.LF, null, null, 0, null, null, 62, null), null, ComposableLambdaKt.rememberComposableLambda(1148211423, true, new AnonymousClass2(all, function6), $composer3, 54), $composer3, 3072, 4);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), $composer3, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddProviderScreenKt$ChooseProviderScreen$3$1, reason: invalid class name */
                /* JADX INFO: compiled from: AddProviderScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ List<ProviderType> $offeredTypes;
                    final /* synthetic */ Function1<ProviderType, Unit> $onSelect;

                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddProviderScreenKt$ChooseProviderScreen$3$1$WhenMappings */
                    /* JADX INFO: compiled from: AddProviderScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[ProviderType.values().length];
                            try {
                                iArr[ProviderType.openAI.ordinal()] = 1;
                            } catch (NoSuchFieldError e) {
                            }
                            try {
                                iArr[ProviderType.anthropic.ordinal()] = 2;
                            } catch (NoSuchFieldError e2) {
                            }
                            try {
                                iArr[ProviderType.gemini.ordinal()] = 3;
                            } catch (NoSuchFieldError e3) {
                            }
                            try {
                                iArr[ProviderType.openRouter.ordinal()] = 4;
                            } catch (NoSuchFieldError e4) {
                            }
                            try {
                                iArr[ProviderType.xAI.ordinal()] = 5;
                            } catch (NoSuchFieldError e5) {
                            }
                            try {
                                iArr[ProviderType.kimiCode.ordinal()] = 6;
                            } catch (NoSuchFieldError e6) {
                            }
                            try {
                                iArr[ProviderType.githubCopilot.ordinal()] = 7;
                            } catch (NoSuchFieldError e7) {
                            }
                            try {
                                iArr[ProviderType.openAIResponses.ordinal()] = 8;
                            } catch (NoSuchFieldError e8) {
                            }
                            try {
                                iArr[ProviderType.antigravity.ordinal()] = 9;
                            } catch (NoSuchFieldError e9) {
                            }
                            try {
                                iArr[ProviderType.unsupported.ordinal()] = 10;
                            } catch (NoSuchFieldError e10) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(List<? extends ProviderType> list, Function1<? super ProviderType, Unit> function1) {
                        this.$offeredTypes = list;
                        this.$onSelect = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        String displayTitle;
                        int i;
                        Composer composer = $composer;
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation(composer, "C*339@17051L27,342@17186L18,337@16965L323:AddProviderScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(215794280, $changed, -1, "com.openminis.app.ui.settings.ChooseProviderScreen.<anonymous>.<anonymous> (AddProviderScreen.kt:304)");
                            }
                            Iterable $this$forEachIndexed$iv = this.$offeredTypes;
                            final Function1<ProviderType, Unit> function1 = this.$onSelect;
                            List<ProviderType> list = this.$offeredTypes;
                            int index$iv = 0;
                            for (Object item$iv : $this$forEachIndexed$iv) {
                                int index$iv2 = index$iv + 1;
                                if (index$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final ProviderType type = (ProviderType) item$iv;
                                int index = index$iv;
                                switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                                    case 1:
                                        displayTitle = "OpenAI / Compatible API";
                                        break;
                                    case 2:
                                        displayTitle = "Anthropic / Compatible API";
                                        break;
                                    case 3:
                                        displayTitle = "Google Gemini";
                                        break;
                                    case 4:
                                        displayTitle = "OpenRouter";
                                        break;
                                    case 5:
                                        displayTitle = "xAI (Grok)";
                                        break;
                                    case 6:
                                        displayTitle = "Kimi Code";
                                        break;
                                    case 7:
                                        displayTitle = "GitHub Copilot";
                                        break;
                                    case 8:
                                    case 9:
                                    case 10:
                                        displayTitle = type.getDisplayName();
                                        break;
                                    default:
                                        throw new NoWhenBranchMatchedException();
                                }
                                switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                                    case 1:
                                        i = R.string.add_provider_subtitle_openai;
                                        break;
                                    case 2:
                                        i = R.string.add_provider_subtitle_anthropic;
                                        break;
                                    case 3:
                                        i = R.string.add_provider_subtitle_gemini;
                                        break;
                                    case 4:
                                        i = R.string.add_provider_subtitle_openrouter;
                                        break;
                                    case 5:
                                        i = R.string.add_provider_subtitle_xai;
                                        break;
                                    case 6:
                                        i = R.string.add_provider_subtitle_kimi;
                                        break;
                                    case 7:
                                        i = R.string.add_provider_subtitle_copilot;
                                        break;
                                    case 8:
                                        i = R.string.add_provider_subtitle_openai;
                                        break;
                                    case 9:
                                    case 10:
                                        i = R.string.add_provider_subtitle_openai;
                                        break;
                                    default:
                                        throw new NoWhenBranchMatchedException();
                                }
                                int subtitleRes = i;
                                Pair pairProviderIcon = AddProviderScreenKt.providerIcon(type);
                                ImageVector icon = (ImageVector) pairProviderIcon.component1();
                                long iconColor = ((Color) pairProviderIcon.component2()).m5213unboximpl();
                                String strStringResource = StringResources_androidKt.stringResource(subtitleRes, composer, 0);
                                composer.startReplaceGroup(1862249770);
                                ComposerKt.sourceInformation(composer, "CC(remember):AddProviderScreen.kt#9igjgp");
                                boolean invalid$iv = composer.changed(function1) | composer.changed(type);
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$ChooseProviderScreen$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return AddProviderScreenKt.C19413.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(function1, type);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                Function0 function0 = (Function0) it$iv;
                                $composer.endReplaceGroup();
                                composer = $composer;
                                SettingsComponentsKt.m12361SettingsRowGQfvpZY(displayTitle, strStringResource, icon, iconColor, function0, false, index < list.size() - 1, 0L, null, 0.0f, null, composer, 0, 0, 1952);
                                index$iv = index$iv2;
                                function1 = function1;
                                list = list;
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
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onSelect, ProviderType $type) {
                        $onSelect.invoke($type);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddProviderScreenKt$ChooseProviderScreen$3$2, reason: invalid class name */
                /* JADX INFO: compiled from: AddProviderScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Function1<VoiceProviderTemplate, Unit> $onSelectVoiceTemplate;
                    final /* synthetic */ List<VoiceProviderTemplate> $templates;

                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddProviderScreenKt$ChooseProviderScreen$3$2$WhenMappings */
                    /* JADX INFO: compiled from: AddProviderScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[VoiceProviderTemplate.Capability.values().length];
                            try {
                                iArr[VoiceProviderTemplate.Capability.TTS.ordinal()] = 1;
                            } catch (NoSuchFieldError e) {
                            }
                            try {
                                iArr[VoiceProviderTemplate.Capability.ASR.ordinal()] = 2;
                            } catch (NoSuchFieldError e2) {
                            }
                            try {
                                iArr[VoiceProviderTemplate.Capability.BOTH.ordinal()] = 3;
                            } catch (NoSuchFieldError e3) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass2(List<VoiceProviderTemplate> list, Function1<? super VoiceProviderTemplate, Unit> function1) {
                        this.$templates = list;
                        this.$onSelectVoiceTemplate = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        int i;
                        Composer composer = $composer;
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation(composer, "C*370@18677L29,372@18791L35,368@18590L317:AddProviderScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1148211423, $changed, -1, "com.openminis.app.ui.settings.ChooseProviderScreen.<anonymous>.<anonymous> (AddProviderScreen.kt:359)");
                            }
                            Iterable $this$forEachIndexed$iv = this.$templates;
                            final Function1<VoiceProviderTemplate, Unit> function1 = this.$onSelectVoiceTemplate;
                            List<VoiceProviderTemplate> list = this.$templates;
                            int index$iv = 0;
                            for (Object item$iv : $this$forEachIndexed$iv) {
                                int index$iv2 = index$iv + 1;
                                if (index$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final VoiceProviderTemplate template = (VoiceProviderTemplate) item$iv;
                                switch (WhenMappings.$EnumSwitchMapping$0[template.getCapability().ordinal()]) {
                                    case 1:
                                        i = R.string.add_provider_voice_capability_tts;
                                        break;
                                    case 2:
                                        i = R.string.add_provider_voice_capability_asr;
                                        break;
                                    case 3:
                                        i = R.string.add_provider_voice_capability_both;
                                        break;
                                    default:
                                        throw new NoWhenBranchMatchedException();
                                }
                                int capabilityRes = i;
                                String name = template.getName();
                                String strStringResource = StringResources_androidKt.stringResource(capabilityRes, composer, 0);
                                ImageVector graphicEq = GraphicEqKt.getGraphicEq(Icons.Outlined.INSTANCE);
                                composer.startReplaceGroup(1862301147);
                                ComposerKt.sourceInformation(composer, "CC(remember):AddProviderScreen.kt#9igjgp");
                                boolean invalid$iv = composer.changed(function1) | composer.changedInstance(template);
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$ChooseProviderScreen$3$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return AddProviderScreenKt.C19413.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(function1, template);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                Function0 function0 = (Function0) it$iv;
                                $composer.endReplaceGroup();
                                composer = $composer;
                                SettingsComponentsKt.m12361SettingsRowGQfvpZY(name, strStringResource, graphicEq, 0L, function0, false, index$iv < list.size() - 1, 0L, null, 0.0f, null, composer, 0, 0, 1960);
                                index$iv = index$iv2;
                                list = list;
                                function1 = function1;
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
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onSelectVoiceTemplate, VoiceProviderTemplate $template) {
                        $onSelectVoiceTemplate.invoke($template);
                        return Unit.INSTANCE;
                    }
                }
            }, $composer2, 54), $composer2, (($dirty << 3) & 112) | 100663296, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function8 = function6;
            function9 = function7;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1<? super VoiceProviderTemplate, Unit> function10 = function8;
            final Function1<? super ProviderPreset, Unit> function11 = function9;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AddProviderScreenKt.ChooseProviderScreen$lambda$32(function0, function1, function10, function11, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void ChooseCredentialScreen(final ProviderType providerType, final Function0<Unit> function0, final Function1<? super ProviderCredential, Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(4947515);
        ComposerKt.sourceInformation($composer3, "C(ChooseCredentialScreen)P(2)393@19309L49,395@19391L1182,392@19275L1298:AddProviderScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(providerType) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(4947515, $dirty2, -1, "com.openminis.app.ui.settings.ChooseCredentialScreen (AddProviderScreen.kt:389)");
            }
            final List<ProviderCredential> listAvailableCredentials = availableCredentials(providerType);
            $composer2 = $composer3;
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.add_provider_auth_method, $composer3, 0), function0, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(905711773, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt.ChooseCredentialScreen.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope SettingsScaffold, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
                    ComposerKt.sourceInformation($composer4, "C397@19439L59,398@19521L78,399@19611L917,396@19401L1127,422@20537L30:AddProviderScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(905711773, $changed2, -1, "com.openminis.app.ui.settings.ChooseCredentialScreen.<anonymous> (AddProviderScreen.kt:396)");
                        }
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.add_provider_choose_authentication, $composer4, 0), StringResources_androidKt.stringResource(R.string.add_provider_pick_the_auth_method_that_matches_your_a, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(1491952057, true, new C02831(listAvailableCredentials, providerType, function1), $composer4, 54), $composer4, 3072, 4);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), $composer4, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddProviderScreenKt$ChooseCredentialScreen$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: AddProviderScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C02831 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ List<ProviderCredential> $credentials;
                    final /* synthetic */ Function1<ProviderCredential, Unit> $onSelect;
                    final /* synthetic */ ProviderType $providerType;

                    /* JADX WARN: Multi-variable type inference failed */
                    C02831(List<? extends ProviderCredential> list, ProviderType providerType, Function1<? super ProviderCredential, Unit> function1) {
                        this.$credentials = list;
                        this.$providerType = providerType;
                        this.$onSelect = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Triple triple;
                        Composer composer = $composer;
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation(composer, "C*417@20397L24,413@20242L262:AddProviderScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1491952057, $changed, -1, "com.openminis.app.ui.settings.ChooseCredentialScreen.<anonymous>.<anonymous> (AddProviderScreen.kt:400)");
                            }
                            Iterable $this$forEachIndexed$iv = this.$credentials;
                            ProviderType providerType = this.$providerType;
                            final Function1<ProviderCredential, Unit> function1 = this.$onSelect;
                            List<ProviderCredential> list = this.$credentials;
                            int index$iv = 0;
                            for (Object item$iv : $this$forEachIndexed$iv) {
                                int index$iv2 = index$iv + 1;
                                if (index$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final ProviderCredential credential = (ProviderCredential) item$iv;
                                int index = index$iv;
                                composer.startReplaceGroup(1761530548);
                                ComposerKt.sourceInformation(composer, "403@19825L46");
                                if (credential == ProviderCredential.apiKey) {
                                    triple = new Triple(StringResources_androidKt.stringResource(R.string.provider_list_api_key, composer, 0), AddProviderScreenKt.apiKeyDescription(providerType), KeyKt.getKey(Icons.INSTANCE.getDefault()));
                                } else {
                                    if (credential != ProviderCredential.oauth) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    triple = new Triple("OAuth", AddProviderScreenKt.oauthDescription(providerType), PersonKt.getPerson(Icons.INSTANCE.getDefault()));
                                }
                                $composer.endReplaceGroup();
                                String title = (String) triple.component1();
                                String description = (String) triple.component2();
                                ImageVector icon = (ImageVector) triple.component3();
                                composer.startReplaceGroup(-942112650);
                                ComposerKt.sourceInformation(composer, "CC(remember):AddProviderScreen.kt#9igjgp");
                                boolean invalid$iv = composer.changed(function1) | composer.changed(credential);
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$ChooseCredentialScreen$1$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return AddProviderScreenKt.C19401.C02831.invoke$lambda$2$lambda$1$lambda$0(function1, credential);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                Function0 function0 = (Function0) it$iv;
                                $composer.endReplaceGroup();
                                composer = $composer;
                                SettingsComponentsKt.m12361SettingsRowGQfvpZY(title, description, icon, 0L, function0, false, index < list.size() - 1, 0L, null, 0.0f, null, composer, 0, 0, 1960);
                                index$iv = index$iv2;
                                list = list;
                                function1 = function1;
                                providerType = providerType;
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
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onSelect, ProviderCredential $credential) {
                        $onSelect.invoke($credential);
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54), $composer3, ($dirty2 & 112) | 100663296, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AddProviderScreenKt.ChooseCredentialScreen$lambda$33(providerType, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String apiKeyDescription(ProviderType type) {
        switch (WhenMappings.$EnumSwitchMapping$1[type.ordinal()]) {
            case 1:
                return "Supports OpenAI official API and compatible third-party endpoints";
            case 2:
                return "Use an API key from your Anthropic account";
            case 3:
                return "Use an API key from your Google Gemini account";
            case 4:
                return "Use an API key from your OpenRouter account";
            case 5:
                return "Use an API key from your xAI Console (api.x.ai)";
            case 6:
                return "Use an API key from your Moonshot account";
            case 7:
                return "GitHub Copilot requires signing in with GitHub";
            case 8:
                return "Supports the OpenAI Responses API and compatible endpoints";
            case 9:
            case 10:
                return "This provider type is not supported on Android";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String oauthDescription(ProviderType type) {
        switch (WhenMappings.$EnumSwitchMapping$1[type.ordinal()]) {
            case 1:
            case 8:
                return "Sign in with OpenAI Codex";
            case 2:
                return "Sign in with your Claude account";
            case 3:
                return "Sign in with Google for Cloud Code Assist";
            case 4:
                return "Sign in with OpenRouter";
            case 5:
                return "Sign in with xAI (requires SuperGrok or X Premium+)";
            case 6:
                return "Sign in with your Kimi account (Coding Plan)";
            case 7:
                return "Sign in with GitHub (requires a Copilot subscription)";
            case 9:
            case 10:
                return "This provider type is not supported on Android";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final void ConfigureProviderScreen(final ProviderType providerType, final ProviderCredential credentialType, final ProviderRepository providerRepository, VoiceProviderTemplate voiceTemplate, ProviderPreset preset, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed, final int i) {
        VoiceProviderTemplate voiceProviderTemplate;
        ProviderPreset preset2;
        String displayName;
        String str;
        Object value$iv;
        VoiceProviderTemplate voiceTemplate2;
        String baseURL;
        Composer $composer2 = $composer.startRestartGroup(-1652999443);
        ComposerKt.sourceInformation($composer2, "C(ConfigureProviderScreen)P(5!1,4,6,3)469@22949L16,470@22989L347,481@23355L41,494@24240L34,495@24346L54,495@24304L96,498@24419L31,499@24476L57,502@24573L82,504@24688L1731,501@24539L1880:AddProviderScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(providerType) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(credentialType) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(providerRepository) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            voiceProviderTemplate = voiceTemplate;
        } else if (($changed & 3072) == 0) {
            voiceProviderTemplate = voiceTemplate;
            $dirty |= $composer2.changedInstance(voiceProviderTemplate) ? 2048 : 1024;
        } else {
            voiceProviderTemplate = voiceTemplate;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            preset2 = preset;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            preset2 = preset;
            $dirty |= $composer2.changedInstance(preset2) ? 16384 : 8192;
        } else {
            preset2 = preset;
        }
        if ((i & 32) != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        if ((i & 64) != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 1048576 : 524288;
        }
        if ((599187 & $dirty) == 599186 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            voiceTemplate2 = voiceProviderTemplate;
        } else {
            VoiceProviderTemplate voiceTemplate3 = i2 != 0 ? null : voiceProviderTemplate;
            ProviderPreset preset3 = i3 != 0 ? null : preset2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1652999443, $dirty, -1, "com.openminis.app.ui.settings.ConfigureProviderScreen (AddProviderScreen.kt:466)");
            }
            State config$delegate = SnapshotStateKt.collectAsState(providerRepository.getConfig(), null, $composer2, 0, 1);
            Object objConfigureProviderScreen$lambda$34 = ConfigureProviderScreen$lambda$34(config$delegate);
            $composer2.startReplaceGroup(2022748663);
            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(objConfigureProviderScreen$lambda$34);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                int i4 = 0;
                if (voiceTemplate3 == null || (displayName = voiceTemplate3.getName()) == null) {
                    displayName = providerType.getDisplayName();
                }
                String baseName = displayName;
                Iterable $this$map$iv = ConfigureProviderScreen$lambda$34(config$delegate).getInstances();
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterable $this$mapTo$iv$iv = $this$map$iv;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    ProviderInstance it = (ProviderInstance) item$iv$iv;
                    destination$iv$iv.add(it.getLabel());
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                }
                Set existingLabels = CollectionsKt.toSet((List) destination$iv$iv);
                if (existingLabels.contains(baseName)) {
                    int n = 2;
                    while (true) {
                        int i5 = i4;
                        if (!existingLabels.contains(baseName + StringUtils.SPACE + n)) {
                            break;
                        }
                        n++;
                        i4 = i5;
                    }
                    str = baseName + StringUtils.SPACE + n;
                } else {
                    str = baseName;
                }
                value$iv = str;
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            String defaultLabel = (String) value$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(2022760069);
            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(defaultLabel, null, 2, null);
                $composer2.updateRememberedValue(objMutableStateOf$default);
                it$iv2 = objMutableStateOf$default;
            }
            MutableState label$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(2022788382);
            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            MutableState labelEdited$delegate = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            Boolean boolValueOf = Boolean.valueOf(ConfigureProviderScreen$lambda$41(labelEdited$delegate));
            $composer2.startReplaceGroup(2022791794);
            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(defaultLabel);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = (Function2) new AddProviderScreenKt$ConfigureProviderScreen$1$1(defaultLabel, labelEdited$delegate, label$delegate, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(defaultLabel, boolValueOf, (Function2) it$iv4, $composer2, 0);
            $composer2.startReplaceGroup(2022794107);
            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            String defaultLabel2 = "";
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer2.updateRememberedValue(objMutableStateOf$default2);
                it$iv5 = objMutableStateOf$default2;
            }
            MutableState apiKey$delegate = (MutableState) it$iv5;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(2022795957);
            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                if (voiceTemplate3 != null && (baseURL = voiceTemplate3.getBaseURL()) != null) {
                    defaultLabel2 = baseURL;
                }
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(defaultLabel2, null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv6 = value$iv4;
            }
            MutableState customBaseURL$delegate = (MutableState) it$iv6;
            $composer2.endReplaceGroup();
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.add_provider_configure_provider, new Object[]{providerType.getDisplayName()}, $composer2, 0), function0, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(1583037007, true, new C19422(preset3, credentialType, providerType, providerRepository, voiceTemplate3, function1, label$delegate, labelEdited$delegate, apiKey$delegate, customBaseURL$delegate), $composer2, 54), $composer2, (($dirty >> 12) & 112) | 100663296, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            voiceTemplate2 = voiceTemplate3;
            preset2 = preset3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final VoiceProviderTemplate voiceProviderTemplate2 = voiceTemplate2;
            final ProviderPreset providerPreset = preset2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AddProviderScreenKt.ConfigureProviderScreen$lambda$50(providerType, credentialType, providerRepository, voiceProviderTemplate2, providerPreset, function0, function1, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ProviderConfig ConfigureProviderScreen$lambda$34(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ConfigureProviderScreen$lambda$38(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ConfigureProviderScreen$lambda$39(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ConfigureProviderScreen$lambda$41(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ConfigureProviderScreen$lambda$42(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ConfigureProviderScreen$lambda$45(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ConfigureProviderScreen$lambda$46(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ConfigureProviderScreen$lambda$48(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ConfigureProviderScreen$lambda$49(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddProviderScreenKt$ConfigureProviderScreen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AddProviderScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C19422 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $apiKey$delegate;
        final /* synthetic */ ProviderCredential $credentialType;
        final /* synthetic */ MutableState<String> $customBaseURL$delegate;
        final /* synthetic */ MutableState<String> $label$delegate;
        final /* synthetic */ MutableState<Boolean> $labelEdited$delegate;
        final /* synthetic */ Function0<Unit> $onSaved;
        final /* synthetic */ ProviderPreset $preset;
        final /* synthetic */ ProviderRepository $providerRepository;
        final /* synthetic */ ProviderType $providerType;
        final /* synthetic */ VoiceProviderTemplate $voiceTemplate;

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddProviderScreenKt$ConfigureProviderScreen$2$WhenMappings */
        /* JADX INFO: compiled from: AddProviderScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ProviderCredential.values().length];
                try {
                    iArr[ProviderCredential.apiKey.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[ProviderCredential.oauth.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        C19422(ProviderPreset providerPreset, ProviderCredential providerCredential, ProviderType providerType, ProviderRepository providerRepository, VoiceProviderTemplate voiceProviderTemplate, Function0<Unit> function0, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4) {
            this.$preset = providerPreset;
            this.$credentialType = providerCredential;
            this.$providerType = providerType;
            this.$providerRepository = providerRepository;
            this.$voiceTemplate = voiceProviderTemplate;
            this.$onSaved = function0;
            this.$label$delegate = mutableState;
            this.$labelEdited$delegate = mutableState2;
            this.$apiKey$delegate = mutableState3;
            this.$customBaseURL$delegate = mutableState4;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SettingsScaffold, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
            ComposerKt.sourceInformation($composer, "C509@24970L46,510@25039L78,511@25129L462,508@24932L659,546@26383L30:AddProviderScreen.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(SettingsScaffold) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1583037007, $dirty2, -1, "com.openminis.app.ui.settings.ConfigureProviderScreen.<anonymous> (AddProviderScreen.kt:505)");
                }
                $composer.startReplaceGroup(1827942023);
                ComposerKt.sourceInformation($composer, "505@24752L22");
                if (this.$preset != null) {
                    PresetUiKt.PresetInfoCard(this.$preset, $composer, 0);
                }
                $composer.endReplaceGroup();
                String strStringResource = StringResources_androidKt.stringResource(R.string.add_provider_identity, $composer, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.add_provider_the_label_is_shown_in_the_provider_list_, $composer, 0);
                final ProviderType providerType = this.$providerType;
                final MutableState<String> mutableState = this.$label$delegate;
                final MutableState<Boolean> mutableState2 = this.$labelEdited$delegate;
                SettingsComponentsKt.SettingsSection(strStringResource, strStringResource2, null, ComposableLambdaKt.rememberComposableLambda(73982315, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt.ConfigureProviderScreen.2.1

                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddProviderScreenKt$ConfigureProviderScreen$2$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: AddProviderScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class C02841 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ MutableState<String> $label$delegate;
                        final /* synthetic */ MutableState<Boolean> $labelEdited$delegate;
                        final /* synthetic */ ProviderType $providerType;

                        C02841(ProviderType providerType, MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
                            this.$providerType = providerType;
                            this.$label$delegate = mutableState;
                            this.$labelEdited$delegate = mutableState2;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope SettingsCardBlock, Composer $composer, int $changed) {
                            Intrinsics.checkNotNullParameter(SettingsCardBlock, "$this$SettingsCardBlock");
                            ComposerKt.sourceInformation($composer, "C513@25195L46,513@25179L63,516@25348L101,514@25259L308:AddProviderScreen.kt#jsbuih");
                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(862850569, $changed, -1, "com.openminis.app.ui.settings.ConfigureProviderScreen.<anonymous>.<anonymous>.<anonymous> (AddProviderScreen.kt:513)");
                                }
                                SectionDesignKt.RowLabel(StringResources_androidKt.stringResource(R.string.provider_detail_label, $composer, 0), null, $composer, 0, 2);
                                String strConfigureProviderScreen$lambda$38 = AddProviderScreenKt.ConfigureProviderScreen$lambda$38(this.$label$delegate);
                                $composer.startReplaceGroup(-1999471522);
                                ComposerKt.sourceInformation($composer, "CC(remember):AddProviderScreen.kt#9igjgp");
                                final MutableState<String> mutableState = this.$label$delegate;
                                final MutableState<Boolean> mutableState2 = this.$labelEdited$delegate;
                                Object it$iv = $composer.rememberedValue();
                                if (it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$ConfigureProviderScreen$2$1$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return AddProviderScreenKt.C19422.AnonymousClass1.C02841.invoke$lambda$1$lambda$0(mutableState, mutableState2, (String) obj);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                $composer.endReplaceGroup();
                                SectionTextFieldKt.m11154SectionTextFieldizyzRew(strConfigureProviderScreen$lambda$38, (Function1) it$iv, null, this.$providerType.getDisplayName(), false, true, false, false, 0, null, null, null, null, null, null, null, 0.0f, $composer, 196656, 0, 131028);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer.skipToGroupEnd();
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(MutableState $label$delegate, MutableState $labelEdited$delegate, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            AddProviderScreenKt.ConfigureProviderScreen$lambda$39($label$delegate, it);
                            AddProviderScreenKt.ConfigureProviderScreen$lambda$42($labelEdited$delegate, true);
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer2, int $changed2) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer2, "C512@25161L420,512@25143L438:AddProviderScreen.kt#jsbuih");
                        if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(73982315, $changed2, -1, "com.openminis.app.ui.settings.ConfigureProviderScreen.<anonymous>.<anonymous> (AddProviderScreen.kt:512)");
                            }
                            SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(862850569, true, new C02841(providerType, mutableState, mutableState2), $composer2, 54), $composer2, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, 3072, 4);
                switch (WhenMappings.$EnumSwitchMapping$0[this.$credentialType.ordinal()]) {
                    case 1:
                        $composer.startReplaceGroup(1827973378);
                        ComposerKt.sourceInformation($composer, "531@25829L15,533@25933L22,527@25666L455");
                        ProviderType providerType2 = this.$providerType;
                        String strConfigureProviderScreen$lambda$38 = AddProviderScreenKt.ConfigureProviderScreen$lambda$38(this.$label$delegate);
                        String strConfigureProviderScreen$lambda$45 = AddProviderScreenKt.ConfigureProviderScreen$lambda$45(this.$apiKey$delegate);
                        $composer.startReplaceGroup(1827978154);
                        ComposerKt.sourceInformation($composer, "CC(remember):AddProviderScreen.kt#9igjgp");
                        final MutableState<String> mutableState3 = this.$apiKey$delegate;
                        Object it$iv = $composer.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$ConfigureProviderScreen$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return AddProviderScreenKt.C19422.invoke$lambda$1$lambda$0(mutableState3, (String) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        Function1 function1 = (Function1) it$iv;
                        $composer.endReplaceGroup();
                        String strConfigureProviderScreen$lambda$48 = AddProviderScreenKt.ConfigureProviderScreen$lambda$48(this.$customBaseURL$delegate);
                        $composer.startReplaceGroup(1827981489);
                        ComposerKt.sourceInformation($composer, "CC(remember):AddProviderScreen.kt#9igjgp");
                        final MutableState<String> mutableState4 = this.$customBaseURL$delegate;
                        Object it$iv2 = $composer.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$ConfigureProviderScreen$2$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return AddProviderScreenKt.C19422.invoke$lambda$3$lambda$2(mutableState4, (String) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv2 = value$iv2;
                        }
                        Function1 function2 = (Function1) it$iv2;
                        $composer.endReplaceGroup();
                        ProviderRepository providerRepository = this.$providerRepository;
                        VoiceProviderTemplate voiceProviderTemplate = this.$voiceTemplate;
                        AddProviderScreenKt.ApiKeyConfigSection(SettingsScaffold, providerType2, strConfigureProviderScreen$lambda$38, strConfigureProviderScreen$lambda$45, function1, strConfigureProviderScreen$lambda$48, function2, providerRepository, voiceProviderTemplate != null ? Boolean.valueOf(voiceProviderTemplate.getAppendV1()) : null, this.$onSaved, $composer, ($dirty2 & 14) | 1597440, 0);
                        $composer.endReplaceGroup();
                        break;
                    case 2:
                        $composer.startReplaceGroup(1827988996);
                        ComposerKt.sourceInformation($composer, "538@26162L201");
                        AddProviderScreenKt.OAuthConfigSection(SettingsScaffold, this.$providerType, AddProviderScreenKt.ConfigureProviderScreen$lambda$38(this.$label$delegate), this.$providerRepository, this.$onSaved, $composer, $dirty2 & 14);
                        $composer.endReplaceGroup();
                        break;
                    default:
                        $composer.startReplaceGroup(1827971615);
                        $composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                }
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), $composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $apiKey$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            AddProviderScreenKt.ConfigureProviderScreen$lambda$46($apiKey$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(MutableState $customBaseURL$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            AddProviderScreenKt.ConfigureProviderScreen$lambda$49($customBaseURL$delegate, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void ApiKeyConfigSection(final ColumnScope columnScope, final ProviderType providerType, final String str, final String str2, final Function1<? super String, Unit> function1, final String str3, final Function1<? super String, Unit> function2, final ProviderRepository providerRepository, Boolean bool, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Boolean bool2;
        Boolean bool3;
        MutableState mutableState;
        String str4;
        boolean z;
        char c;
        MutableState mutableState2;
        String str5;
        String str6;
        String strStringResource;
        boolean zBooleanValue;
        Composer composerStartRestartGroup = composer.startRestartGroup(470852186);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ApiKeyConfigSection)P(8,3!1,4!1,5,7)564@26945L24,565@27001L34,566@27062L97,570@27260L34,587@27963L48,588@28030L78,589@28116L880,586@27929L1067,689@33020L30,690@33070L18,692@33124L1441,691@33093L2207:AddProviderScreen.kt#jsbuih");
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(providerType) ? 32 : 16;
        }
        if ((i2 & 2) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i2 & 4) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(str2) ? 2048 : 1024;
        }
        if ((i2 & 8) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 16384 : 8192;
        }
        if ((i2 & 16) != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i3 |= composerStartRestartGroup.changed(str3) ? 131072 : 65536;
        }
        if ((i2 & 32) != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 1048576 : 524288;
        }
        if ((i2 & 64) != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(providerRepository) ? 8388608 : 4194304;
        }
        int i4 = i2 & 128;
        if (i4 != 0) {
            i3 |= 100663296;
            bool2 = bool;
        } else if ((i & 100663296) == 0) {
            bool2 = bool;
            i3 |= composerStartRestartGroup.changed(bool2) ? 67108864 : 33554432;
        } else {
            bool2 = bool;
        }
        if ((i2 & 256) != 0) {
            i3 |= LZMA2Options.DICT_SIZE_MAX;
        } else if ((805306368 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 536870912 : 268435456;
        }
        if ((i3 & 306783377) == 306783376 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            bool3 = bool2;
            composerStartRestartGroup = composerStartRestartGroup;
        } else {
            bool3 = i4 != 0 ? null : bool2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(470852186, i3, -1, "com.openminis.app.ui.settings.ApiKeyConfigSection (AddProviderScreen.kt:563)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            int i5 = i3;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(-1425423079);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue2 = mutableStateMutableStateOf$default;
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1425421064);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                if (bool3 != null) {
                    zBooleanValue = bool3.booleanValue();
                } else {
                    zBooleanValue = providerType != ProviderType.gemini;
                }
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(zBooleanValue), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                objRememberedValue3 = mutableStateMutableStateOf$default2;
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1425414791);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                objRememberedValue4 = mutableStateMutableStateOf$default3;
            }
            MutableState mutableState5 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            String str7 = "sk-...";
            switch (WhenMappings.$EnumSwitchMapping$1[providerType.ordinal()]) {
                case 1:
                case 6:
                case 8:
                    break;
                case 2:
                    str7 = "sk-ant-...";
                    break;
                case 3:
                    str7 = "Gemini API Key...";
                    break;
                case 4:
                    str7 = "sk-or-...";
                    break;
                case 5:
                    str7 = "xai-...";
                    break;
                case 7:
                    str7 = "";
                    break;
                case 9:
                case 10:
                    str7 = "API Key...";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            final String str8 = str7;
            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.add_provider_credential, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R.string.add_provider_your_key_is_stored_securely_in_encrypted, composerStartRestartGroup, 0), null, ComposableLambdaKt.rememberComposableLambda(-1877892418, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt.ApiKeyConfigSection.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope2, Composer composer2, Integer num) {
                    invoke(columnScope2, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                    Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                    ComposerKt.sourceInformation($composer, "C590@28144L846,590@28126L864:AddProviderScreen.kt#jsbuih");
                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1877892418, $changed, -1, "com.openminis.app.ui.settings.ApiKeyConfigSection.<anonymous> (AddProviderScreen.kt:590)");
                        }
                        final String str9 = str2;
                        final Function1<String, Unit> function3 = function1;
                        final String str10 = str8;
                        final MutableState<Boolean> mutableState6 = mutableState3;
                        SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(-198288416, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt.ApiKeyConfigSection.1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope2, Composer composer2, Integer num) {
                                invoke(columnScope2, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope SettingsCardBlock, Composer $composer2, int $changed2) {
                                Intrinsics.checkNotNullParameter(SettingsCardBlock, "$this$SettingsCardBlock");
                                ComposerKt.sourceInformation($composer2, "C591@28174L46,591@28158L63,598@28571L394,592@28234L746:AddProviderScreen.kt#jsbuih");
                                if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-198288416, $changed2, -1, "com.openminis.app.ui.settings.ApiKeyConfigSection.<anonymous>.<anonymous> (AddProviderScreen.kt:591)");
                                    }
                                    SectionDesignKt.RowLabel(StringResources_androidKt.stringResource(R.string.provider_list_api_key, $composer2, 0), null, $composer2, 0, 2);
                                    SectionTextFieldKt.m11154SectionTextFieldizyzRew(str9, function3, null, str10, false, true, false, false, 0, null, null, AddProviderScreenKt.ApiKeyConfigSection$lambda$52(mutableState6) ? VisualTransformation.INSTANCE.getNone() : new PasswordVisualTransformation((char) 0, 1, null), ComposableLambdaKt.rememberComposableLambda(-1300153234, true, new C02811(mutableState6), $composer2, 54), null, null, null, 0.0f, $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 384, 124884);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer2.skipToGroupEnd();
                            }

                            /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddProviderScreenKt$ApiKeyConfigSection$1$1$1, reason: invalid class name and collision with other inner class name */
                            /* JADX INFO: compiled from: AddProviderScreen.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class C02811 implements Function2<Composer, Integer, Unit> {
                                final /* synthetic */ MutableState<Boolean> $showApiKeyPlaintext$delegate;

                                C02811(MutableState<Boolean> mutableState) {
                                    this.$showApiKeyPlaintext$delegate = mutableState;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(MutableState $showApiKeyPlaintext$delegate) {
                                    AddProviderScreenKt.ApiKeyConfigSection$lambda$53($showApiKeyPlaintext$delegate, !AddProviderScreenKt.ApiKeyConfigSection$lambda$52($showApiKeyPlaintext$delegate));
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer, int $changed) {
                                    ComposerKt.sourceInformation($composer, "C599@28614L46,599@28662L285,599@28593L354:AddProviderScreen.kt#jsbuih");
                                    if (($changed & 3) == 2 && $composer.getSkipping()) {
                                        $composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1300153234, $changed, -1, "com.openminis.app.ui.settings.ApiKeyConfigSection.<anonymous>.<anonymous>.<anonymous> (AddProviderScreen.kt:599)");
                                    }
                                    $composer.startReplaceGroup(-2027544126);
                                    ComposerKt.sourceInformation($composer, "CC(remember):AddProviderScreen.kt#9igjgp");
                                    final MutableState<Boolean> mutableState = this.$showApiKeyPlaintext$delegate;
                                    Object it$iv = $composer.rememberedValue();
                                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$ApiKeyConfigSection$1$1$1$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return AddProviderScreenKt.AnonymousClass1.C02801.C02811.invoke$lambda$1$lambda$0(mutableState);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv);
                                        it$iv = value$iv;
                                    }
                                    $composer.endReplaceGroup();
                                    final MutableState<Boolean> mutableState2 = this.$showApiKeyPlaintext$delegate;
                                    IconButtonKt.IconButton((Function0) it$iv, null, false, null, null, ComposableLambdaKt.rememberComposableLambda(457801521, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt.ApiKeyConfigSection.1.1.1.2
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                            invoke(composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer $composer2, int $changed2) {
                                            ComposerKt.sourceInformation($composer2, "C600@28688L237:AddProviderScreen.kt#jsbuih");
                                            if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(457801521, $changed2, -1, "com.openminis.app.ui.settings.ApiKeyConfigSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddProviderScreen.kt:600)");
                                                }
                                                IconKt.m2682Iconww6aTOc(AddProviderScreenKt.ApiKeyConfigSection$lambda$52(mutableState2) ? VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()) : VisibilityKt.getVisibility(Icons.INSTANCE.getDefault()), AddProviderScreenKt.ApiKeyConfigSection$lambda$52(mutableState2) ? "Hide" : "Show", (Modifier) null, 0L, $composer2, 0, 12);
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
                        }, $composer, 54), $composer, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer.skipToGroupEnd();
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 4);
            composerStartRestartGroup.startReplaceGroup(-1425354092);
            ComposerKt.sourceInformation(composerStartRestartGroup, "637@30701L46,639@30795L834,636@30663L966");
            if (providerType != ProviderType.openRouter) {
                switch (WhenMappings.$EnumSwitchMapping$1[providerType.ordinal()]) {
                    case 1:
                        str6 = "https://api.openai.com";
                        break;
                    case 2:
                        str6 = "https://api.anthropic.com";
                        break;
                    case 3:
                        str6 = "https://generativelanguage.googleapis.com/v1beta";
                        break;
                    default:
                        str6 = "https://api.example.com";
                        break;
                }
                composerStartRestartGroup.startReplaceGroup(-1425323887);
                ComposerKt.sourceInformation(composerStartRestartGroup, "630@30310L61");
                if (providerType == ProviderType.gemini) {
                    strStringResource = "Leave empty to use the default Google endpoint. Enter the full base URL including version path.";
                } else if (providerType == ProviderType.anthropic) {
                    strStringResource = StringResources_androidKt.stringResource(R.string.add_provider_endpoint_anthropic_hint, composerStartRestartGroup, 0);
                } else {
                    strStringResource = ApiKeyConfigSection$lambda$55(mutableState4) ? "Leave empty to use the default endpoint. \"/v1\" is appended automatically — enter the base host only." : "The URL is used verbatim. Include the full path up to (but not including) the endpoint.";
                }
                composerStartRestartGroup.endReplaceGroup();
                c = 0;
                str4 = "CC(remember):AddProviderScreen.kt#9igjgp";
                mutableState = mutableState5;
                z = true;
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.add_provider_endpoint, composerStartRestartGroup, 0), strStringResource, null, ComposableLambdaKt.rememberComposableLambda(-708491175, true, new AnonymousClass2(providerType, str3, function2, str6, mutableState4), composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 4);
            } else {
                mutableState = mutableState5;
                str4 = r0;
                z = true;
                c = 0;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1425270979);
            ComposerKt.sourceInformation(composerStartRestartGroup, "664@31806L51,670@32114L819,663@31768L1165");
            if (providerType == ProviderType.openAI) {
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.provider_detail_api_format, composerStartRestartGroup, c);
                if (ApiKeyConfigSection$lambda$58(mutableState)) {
                    composerStartRestartGroup.startReplaceGroup(-1233579641);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "666@31919L68");
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.provider_detail_api_format_footer_responses, composerStartRestartGroup, c);
                    composerStartRestartGroup.endReplaceGroup();
                    str5 = strStringResource3;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1233474644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "668@32025L63");
                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.provider_detail_api_format_footer_chat, composerStartRestartGroup, c);
                    composerStartRestartGroup.endReplaceGroup();
                    str5 = strStringResource4;
                }
                final MutableState mutableState6 = mutableState;
                mutableState2 = mutableState6;
                SettingsComponentsKt.SettingsSection(strStringResource2, str5, null, ComposableLambdaKt.rememberComposableLambda(1862654992, z, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt.ApiKeyConfigSection.3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope2, Composer composer2, Integer num) {
                        invoke(columnScope2, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C671@32146L777,671@32128L795:AddProviderScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1862654992, $changed, -1, "com.openminis.app.ui.settings.ApiKeyConfigSection.<anonymous> (AddProviderScreen.kt:671)");
                            }
                            final MutableState<Boolean> mutableState7 = mutableState6;
                            SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(-432278990, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt.ApiKeyConfigSection.3.1

                                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddProviderScreenKt$ApiKeyConfigSection$3$1$1, reason: invalid class name and collision with other inner class name */
                                /* JADX INFO: compiled from: AddProviderScreen.kt */
                                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                static final class C02821 implements Function3<SingleChoiceSegmentedButtonRowScope, Composer, Integer, Unit> {
                                    final /* synthetic */ MutableState<Boolean> $useResponsesAPI$delegate;

                                    C02821(MutableState<Boolean> mutableState) {
                                        this.$useResponsesAPI$delegate = mutableState;
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceSegmentedButtonRowScope singleChoiceSegmentedButtonRowScope, Composer composer, Integer num) {
                                        invoke(singleChoiceSegmentedButtonRowScope, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(SingleChoiceSegmentedButtonRowScope SingleChoiceSegmentedButtonRow, Composer $composer, int $changed) {
                                        Intrinsics.checkNotNullParameter(SingleChoiceSegmentedButtonRow, "$this$SingleChoiceSegmentedButtonRow");
                                        ComposerKt.sourceInformation($composer, "C675@32357L27,676@32442L31,673@32253L311,680@32688L26,681@32772L31,678@32585L306:AddProviderScreen.kt#jsbuih");
                                        int $dirty = $changed;
                                        if (($changed & 6) == 0) {
                                            $dirty |= $composer.changed(SingleChoiceSegmentedButtonRow) ? 4 : 2;
                                        }
                                        int $dirty2 = $dirty;
                                        if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1041319111, $dirty2, -1, "com.openminis.app.ui.settings.ApiKeyConfigSection.<anonymous>.<anonymous>.<anonymous> (AddProviderScreen.kt:673)");
                                            }
                                            boolean z = !AddProviderScreenKt.ApiKeyConfigSection$lambda$58(this.$useResponsesAPI$delegate);
                                            $composer.startReplaceGroup(-2027424369);
                                            ComposerKt.sourceInformation($composer, "CC(remember):AddProviderScreen.kt#9igjgp");
                                            final MutableState<Boolean> mutableState = this.$useResponsesAPI$delegate;
                                            Object it$iv = $composer.rememberedValue();
                                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$ApiKeyConfigSection$3$1$1$$ExternalSyntheticLambda0
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return AddProviderScreenKt.AnonymousClass3.AnonymousClass1.C02821.invoke$lambda$1$lambda$0(mutableState);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv);
                                                it$iv = value$iv;
                                            }
                                            $composer.endReplaceGroup();
                                            SegmentedButtonKt.SegmentedButton(SingleChoiceSegmentedButtonRow, z, (Function0<Unit>) it$iv, SegmentedButtonDefaults.INSTANCE.itemShape(0, 2, null, $composer, 3126, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$AddProviderScreenKt.INSTANCE.m11857getLambda1$app_githubDebug(), $composer, ($dirty2 & 14) | 384, 6, TarConstants.SPARSELEN_GNU_SPARSE);
                                            boolean zApiKeyConfigSection$lambda$58 = AddProviderScreenKt.ApiKeyConfigSection$lambda$58(this.$useResponsesAPI$delegate);
                                            $composer.startReplaceGroup(-2027413778);
                                            ComposerKt.sourceInformation($composer, "CC(remember):AddProviderScreen.kt#9igjgp");
                                            final MutableState<Boolean> mutableState2 = this.$useResponsesAPI$delegate;
                                            Object it$iv2 = $composer.rememberedValue();
                                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$ApiKeyConfigSection$3$1$1$$ExternalSyntheticLambda1
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return AddProviderScreenKt.AnonymousClass3.AnonymousClass1.C02821.invoke$lambda$3$lambda$2(mutableState2);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv2);
                                                it$iv2 = value$iv2;
                                            }
                                            $composer.endReplaceGroup();
                                            SegmentedButtonKt.SegmentedButton(SingleChoiceSegmentedButtonRow, zApiKeyConfigSection$lambda$58, (Function0<Unit>) it$iv2, SegmentedButtonDefaults.INSTANCE.itemShape(1, 2, null, $composer, 3126, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$AddProviderScreenKt.INSTANCE.m11858getLambda2$app_githubDebug(), $composer, ($dirty2 & 14) | 384, 6, TarConstants.SPARSELEN_GNU_SPARSE);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer.skipToGroupEnd();
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$1$lambda$0(MutableState $useResponsesAPI$delegate) {
                                        AddProviderScreenKt.ApiKeyConfigSection$lambda$59($useResponsesAPI$delegate, false);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$3$lambda$2(MutableState $useResponsesAPI$delegate) {
                                        AddProviderScreenKt.ApiKeyConfigSection$lambda$59($useResponsesAPI$delegate, true);
                                        return Unit.INSTANCE;
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope2, Composer composer2, Integer num) {
                                    invoke(columnScope2, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope SettingsCardBlock, Composer $composer2, int $changed2) {
                                    Intrinsics.checkNotNullParameter(SettingsCardBlock, "$this$SettingsCardBlock");
                                    ComposerKt.sourceInformation($composer2, "C672@32231L678,672@32164L745:AddProviderScreen.kt#jsbuih");
                                    if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-432278990, $changed2, -1, "com.openminis.app.ui.settings.ApiKeyConfigSection.<anonymous>.<anonymous> (AddProviderScreen.kt:672)");
                                        }
                                        SegmentedButtonKt.m2988SingleChoiceSegmentedButtonRowuFdPcIQ(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, ComposableLambdaKt.rememberComposableLambda(1041319111, true, new C02821(mutableState7), $composer2, 54), $composer2, 390, 2);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer2.skipToGroupEnd();
                                }
                            }, $composer, 54), $composer, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 4);
            } else {
                mutableState2 = mutableState;
            }
            composerStartRestartGroup.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), composerStartRestartGroup, 6);
            final SaveOnce saveOnceRememberSaveOnce = rememberSaveOnce(composerStartRestartGroup, c);
            composerStartRestartGroup.startReplaceGroup(-1425225736);
            ComposerKt.sourceInformation(composerStartRestartGroup, str4);
            int i6 = ((((((composerStartRestartGroup.changedInstance(saveOnceRememberSaveOnce) ? 1 : 0) | ((458752 & i5) == 131072 ? (char) 1 : c)) | ((i5 & 896) == 256 ? 1 : c)) | ((i5 & 112) == 32 ? 1 : c)) | (composerStartRestartGroup.changedInstance(providerRepository) ? 1 : 0)) == true ? 1 : 0) | ((i5 & 7168) == 2048 ? (char) 1 : c) | ((1879048192 & i5) == 536870912 ? 1 : c);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (i6 != 0 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                final MutableState mutableState7 = mutableState2;
                objRememberedValue5 = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AddProviderScreenKt.ApiKeyConfigSection$lambda$63$lambda$62(saveOnceRememberSaveOnce, str3, str, providerType, providerRepository, str2, function0, mutableState4, mutableState7);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            Function0 function3 = (Function0) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            MinisButtonKt.MinisButton(function3, PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), (!StringsKt.isBlank(str2) || (!StringsKt.isBlank(str3) && (providerType == ProviderType.openAI || providerType == ProviderType.anthropic))) ? 1 : c, null, null, null, null, null, null, ComposableSingletons$AddProviderScreenKt.INSTANCE.m11859getLambda3$app_githubDebug(), composerStartRestartGroup, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Boolean bool4 = bool3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AddProviderScreenKt.ApiKeyConfigSection$lambda$64(columnScope, providerType, str, str2, function1, str3, function2, providerRepository, bool4, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ApiKeyConfigSection$lambda$52(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ApiKeyConfigSection$lambda$53(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ApiKeyConfigSection$lambda$55(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ApiKeyConfigSection$lambda$56(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ApiKeyConfigSection$lambda$58(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ApiKeyConfigSection$lambda$59(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddProviderScreenKt$ApiKeyConfigSection$2, reason: invalid class name */
    /* JADX INFO: compiled from: AddProviderScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $appendV1Suffix$delegate;
        final /* synthetic */ String $customBaseURL;
        final /* synthetic */ String $defaultUrl;
        final /* synthetic */ Function1<String, Unit> $onCustomBaseURLChange;
        final /* synthetic */ ProviderType $providerType;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(ProviderType providerType, String str, Function1<? super String, Unit> function1, String str2, MutableState<Boolean> mutableState) {
            this.$providerType = providerType;
            this.$customBaseURL = str;
            this.$onCustomBaseURLChange = function1;
            this.$defaultUrl = str2;
            this.$appendV1Suffix$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C640@30827L350,640@30809L368,652@31377L59,654@31522L23,651@31330L275:AddProviderScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-708491175, $changed, -1, "com.openminis.app.ui.settings.ApiKeyConfigSection.<anonymous> (AddProviderScreen.kt:640)");
                }
                final String str = this.$customBaseURL;
                final Function1<String, Unit> function1 = this.$onCustomBaseURLChange;
                final String str2 = this.$defaultUrl;
                SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(-764510469, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt.ApiKeyConfigSection.2.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsCardBlock, Composer $composer2, int $changed2) {
                        Intrinsics.checkNotNullParameter(SettingsCardBlock, "$this$SettingsCardBlock");
                        ComposerKt.sourceInformation($composer2, "C641@30861L62,641@30845L79,642@30941L222:AddProviderScreen.kt#jsbuih");
                        if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-764510469, $changed2, -1, "com.openminis.app.ui.settings.ApiKeyConfigSection.<anonymous>.<anonymous> (AddProviderScreen.kt:641)");
                            }
                            SectionDesignKt.RowLabel(StringResources_androidKt.stringResource(R.string.add_provider_custom_api_base_optional, $composer2, 0), null, $composer2, 0, 2);
                            SectionTextFieldKt.m11154SectionTextFieldizyzRew(str, function1, null, str2, false, true, false, false, 0, null, null, null, null, null, null, null, 0.0f, $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131028);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, 48, 1);
                if (this.$providerType != ProviderType.gemini) {
                    String strStringResource = StringResources_androidKt.stringResource(R.string.add_provider_auto_append_v1_quoted, $composer, 0);
                    boolean zApiKeyConfigSection$lambda$55 = AddProviderScreenKt.ApiKeyConfigSection$lambda$55(this.$appendV1Suffix$delegate);
                    $composer.startReplaceGroup(164114861);
                    ComposerKt.sourceInformation($composer, "CC(remember):AddProviderScreen.kt#9igjgp");
                    final MutableState<Boolean> mutableState = this.$appendV1Suffix$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$ApiKeyConfigSection$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AddProviderScreenKt.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    SettingsComponentsKt.m12362SettingsSwitchRow1YH7lEI(strStringResource, null, zApiKeyConfigSection$lambda$55, (Function1) it$iv, null, 0L, false, false, $composer, 12585984, 114);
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
        public static final Unit invoke$lambda$1$lambda$0(MutableState $appendV1Suffix$delegate, boolean it) {
            AddProviderScreenKt.ApiKeyConfigSection$lambda$56($appendV1Suffix$delegate, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApiKeyConfigSection$lambda$63$lambda$62(SaveOnce $saveOnce, String $customBaseURL, String $label, ProviderType $providerType, ProviderRepository $providerRepository, String $apiKey, Function0 $onSaved, MutableState $appendV1Suffix$delegate, MutableState $useResponsesAPI$delegate) {
        if (!$saveOnce.claim()) {
            return Unit.INSTANCE;
        }
        String trimmedBase = StringsKt.trim((CharSequence) $customBaseURL).toString();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String displayName = $label;
        if (StringsKt.isBlank(displayName)) {
            displayName = $providerType.getDisplayName();
        }
        String str = displayName;
        ProviderCredential providerCredential = ProviderCredential.apiKey;
        String str2 = trimmedBase;
        if (str2.length() == 0) {
            str2 = null;
        }
        ProviderInstance instance = new ProviderInstance(string, str, $providerType, providerCredential, false, 0L, str2, ApiKeyConfigSection$lambda$55($appendV1Suffix$delegate), (String) null, $providerType == ProviderType.openAI && ApiKeyConfigSection$lambda$58($useResponsesAPI$delegate), (ImageEndpointMode) null, (ImageEndpointMode) null, false, 7472, (DefaultConstructorMarker) null);
        $providerRepository.addInstance(instance);
        if (!StringsKt.isBlank($apiKey)) {
            $providerRepository.saveApiKey(instance.getId(), StringsKt.trim((CharSequence) $apiKey).toString());
        }
        ProviderRepository.triggerAsyncModelReconcile$default($providerRepository, instance.getId(), false, 2, null);
        $onSaved.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:165:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:166:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:169:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:170:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:173:0x070c  */
    /* JADX WARN: Code duplicated, block: B:176:0x0719  */
    /* JADX WARN: Code duplicated, block: B:180:0x0725  */
    public static final void OAuthConfigSection(final ColumnScope $this$OAuthConfigSection, final ProviderType providerType, final String label, final ProviderRepository providerRepository, final Function0<Unit> function0, Composer $composer, final int $changed) {
        final String signInLabel;
        Composer $composer2;
        final SaveOnce saveOnce;
        boolean z;
        boolean z2;
        boolean invalid$iv;
        Object value$iv;
        Composer $composer3 = $composer.startRestartGroup(-25965600);
        ComposerKt.sourceInformation($composer3, "C(OAuthConfigSection)P(3!1,2)742@35515L7,743@35539L24,744@35592L41,745@35662L34,746@35724L34,747@35782L42,748@35849L42,751@35954L31,752@36011L31,753@36069L64,772@37046L105,775@37176L58,790@37743L108,795@38036L34:AddProviderScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(providerType) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(label) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(providerRepository) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9361) == 9360 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-25965600, $dirty2, -1, "com.openminis.app.ui.settings.OAuthConfigSection (AddProviderScreen.kt:741)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            final CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-1893921572);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = UUID.randomUUID().toString();
                $composer3.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            final String pendingInstanceId = (String) it$iv;
            $composer3.endReplaceGroup();
            Intrinsics.checkNotNull(pendingInstanceId);
            $composer3.startReplaceGroup(-1893919339);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv2 = value$iv3;
            }
            final MutableState isAuthenticating$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1893917355);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv3 = value$iv4;
            }
            final MutableState isAuthenticated$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1893915491);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv4 = mutableStateMutableStateOf$default;
            }
            final MutableState maskedToken$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1893913347);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv5 = mutableStateMutableStateOf$default2;
            }
            final MutableState errorMessage$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1893909998);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default3);
                it$iv6 = mutableStateMutableStateOf$default3;
            }
            final MutableState manualToken$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1893908174);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default4);
                it$iv7 = mutableStateMutableStateOf$default4;
            }
            final MutableState customBaseURL$delegate = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1893906285);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(providerType != ProviderType.gemini), null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv8 = value$iv5;
            }
            final MutableState appendV1Suffix$delegate = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            switch (WhenMappings.$EnumSwitchMapping$1[providerType.ordinal()]) {
                case 1:
                    signInLabel = "Sign in with OpenAI";
                    break;
                case 2:
                    signInLabel = "Sign in with Claude";
                    break;
                case 3:
                    signInLabel = "Sign in with Google";
                    break;
                case 4:
                    signInLabel = "Sign in with OpenRouter";
                    break;
                case 5:
                    signInLabel = "Sign in with xAI";
                    break;
                case 6:
                    signInLabel = "Sign in with Kimi Code";
                    break;
                case 7:
                    signInLabel = "Sign in with GitHub";
                    break;
                case 8:
                    signInLabel = "Sign in with OpenAI";
                    break;
                case 9:
                case 10:
                    signInLabel = "Sign in";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            $composer3.startReplaceGroup(-1893874980);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default5);
                it$iv9 = mutableStateMutableStateOf$default5;
            }
            final MutableState kimiDeviceAuth$delegate = (MutableState) it$iv9;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1893870867);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object it$iv10 = $composer3.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default6);
                it$iv10 = mutableStateMutableStateOf$default6;
            }
            final MutableState kimiLoginJob$delegate = (MutableState) it$iv10;
            $composer3.endReplaceGroup();
            KimiDeviceFlow.DeviceAuthorization auth = OAuthConfigSection$lambda$88(kimiDeviceAuth$delegate);
            $composer3.startReplaceGroup(-1893868138);
            ComposerKt.sourceInformation($composer3, "*780@37405L92,777@37277L231");
            if (auth != null) {
                String userCode = auth.getUserCode();
                String openUrl = auth.getOpenUrl();
                $composer3.startReplaceGroup(125582638);
                ComposerKt.sourceInformation($composer3, "CC(remember):AddProviderScreen.kt#9igjgp");
                Object value$iv6 = $composer3.rememberedValue();
                if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                    value$iv6 = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AddProviderScreenKt.OAuthConfigSection$lambda$95$lambda$94$lambda$93(kimiLoginJob$delegate, kimiDeviceAuth$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv6);
                }
                $composer3.endReplaceGroup();
                KimiDeviceLoginDialogKt.KimiDeviceLoginDialog(userCode, openUrl, (Function0) value$iv6, null, null, null, $composer3, 384, 56);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1893852673);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object value$iv7 = $composer3.rememberedValue();
            if (value$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv7);
            }
            final MutableState copilotDeviceAuth$delegate = (MutableState) value$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1893843371);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddProviderScreen.kt#9igjgp");
            Object value$iv8 = $composer3.rememberedValue();
            if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv8);
            }
            final MutableState showCopilotDisclaimer$delegate = (MutableState) value$iv8;
            $composer3.endReplaceGroup();
            CopilotDeviceFlow.DeviceAuthorization auth2 = OAuthConfigSection$lambda$97(copilotDeviceAuth$delegate);
            $composer3.startReplaceGroup(-1893840723);
            ComposerKt.sourceInformation($composer3, "*801@38253L95,805@38370L44,806@38443L51,798@38117L766");
            if (auth2 != null) {
                String userCode2 = auth2.getUserCode();
                String verificationUri = auth2.getVerificationUri();
                $composer3.startReplaceGroup(125609777);
                ComposerKt.sourceInformation($composer3, "CC(remember):AddProviderScreen.kt#9igjgp");
                Object it$iv11 = $composer3.rememberedValue();
                if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AddProviderScreenKt.OAuthConfigSection$lambda$104$lambda$103$lambda$102(kimiLoginJob$delegate, copilotDeviceAuth$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv9);
                    it$iv11 = value$iv9;
                }
                $composer3.endReplaceGroup();
                KimiDeviceLoginDialogKt.KimiDeviceLoginDialog(userCode2, verificationUri, (Function0) it$iv11, StringResources_androidKt.stringResource(R.string.copilot_login_title, $composer3, 0), StringResources_androidKt.stringResource(R.string.copilot_login_instructions, $composer3, 0), null, $composer3, 384, 32);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            $composer3.endReplaceGroup();
            if (OAuthConfigSection$lambda$70(isAuthenticated$delegate)) {
                $composer3.startReplaceGroup(1421373711);
                ComposerKt.sourceInformation($composer3, "830@39761L52,831@39836L78,832@39926L1167,829@39723L1370,855@41102L30,856@41156L18,858@41218L849,857@41183L1087");
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.add_provider_authentication, $composer3, 0), StringResources_androidKt.stringResource(R.string.add_provider_sign_in_succeeded_the_token_is_stored_in, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-1293372607, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt.OAuthConfigSection.3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer4, int $changed2) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer4, "C833@39958L1125,833@39940L1143:AddProviderScreen.kt#jsbuih");
                        if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1293372607, $changed2, -1, "com.openminis.app.ui.settings.OAuthConfigSection.<anonymous> (AddProviderScreen.kt:833)");
                            }
                            final MutableState<String> mutableState = maskedToken$delegate;
                            SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(1363232223, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt.OAuthConfigSection.3.1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                    invoke(columnScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope SettingsCardBlock, Composer $composer5, int $changed3) {
                                    Function0<ComposeUiNode> function1;
                                    Intrinsics.checkNotNullParameter(SettingsCardBlock, "$this$SettingsCardBlock");
                                    ComposerKt.sourceInformation($composer5, "C834@39976L544,845@40584L29,846@40639L43,846@40706L10,846@40751L11,846@40634L146,849@40892L10,850@41000L11,847@40801L250:AddProviderScreen.kt#jsbuih");
                                    if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1363232223, $changed3, -1, "com.openminis.app.ui.settings.OAuthConfigSection.<anonymous>.<anonymous> (AddProviderScreen.kt:834)");
                                        }
                                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                        ComposerKt.sourceInformationMarkerStart($composer5, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                        Modifier modifier$iv = Modifier.INSTANCE;
                                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                        int $changed$iv$iv = (384 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                                        CompositionLocalMap localMap$iv$iv = $composer5.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer5, modifier$iv);
                                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer5.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer5.startReusableNode();
                                        if ($composer5.getInserting()) {
                                            function1 = constructor;
                                            $composer5.createNode(function1);
                                        } else {
                                            function1 = constructor;
                                            $composer5.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer5);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                        }
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i = ($changed$iv$iv$iv >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                        int i2 = ((384 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -1854667313, "C835@40050L249,841@40320L28,842@40374L51,842@40449L10,842@40369L133:AddProviderScreen.kt#jsbuih");
                                        IconKt.m2682Iconww6aTOc(CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), OmegaTokens.INSTANCE.m9415getOk0d7_KjU(), $composer5, 432, 0);
                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer5, 6);
                                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.add_provider_authenticated, $composer5, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getBodyLarge(), $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        $composer5.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        if (AddProviderScreenKt.OAuthConfigSection$lambda$73(mutableState) != null) {
                                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer5, 6);
                                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.add_provider_token, $composer5, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getLabelSmall(), $composer5, 0, 0, 65530);
                                            String strOAuthConfigSection$lambda$73 = AddProviderScreenKt.OAuthConfigSection$lambda$73(mutableState);
                                            Intrinsics.checkNotNull(strOAuthConfigSection$lambda$73);
                                            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getBodySmall();
                                            TextKt.m3225Text4IGK_g(strOAuthConfigSection$lambda$73, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodySmall.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodySmall.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodySmall.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodySmall.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodySmall.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodySmall.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodySmall.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodySmall.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodySmall.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodySmall.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodySmall.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodySmall.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodySmall.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodySmall.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodySmall.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodySmall.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodySmall.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodySmall.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodySmall.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodySmall.platformStyle : null, (16777183 & 1048576) != 0 ? bodySmall.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodySmall.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodySmall.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodySmall.paragraphStyle.getTextMotion() : null), $composer5, 0, 0, 65530);
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer5.skipToGroupEnd();
                                }
                            }, $composer4, 54), $composer4, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer3, 54), $composer3, 3072, 4);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer3, 6);
                final SaveOnce saveOnce2 = rememberSaveOnce($composer3, 0);
                $composer3.startReplaceGroup(-1893740732);
                ComposerKt.sourceInformation($composer3, "CC(remember):AddProviderScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer3.changedInstance(saveOnce2) | $composer3.changed(pendingInstanceId) | (($dirty2 & 896) == 256) | (($dirty2 & 112) == 32) | $composer3.changedInstance(providerRepository) | (($dirty2 & 57344) == 16384);
                Object value$iv10 = $composer3.rememberedValue();
                if (invalid$iv2 || value$iv10 == Composer.INSTANCE.getEmpty()) {
                    value$iv10 = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AddProviderScreenKt.OAuthConfigSection$lambda$107$lambda$106(saveOnce2, pendingInstanceId, label, providerType, providerRepository, function0);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv10);
                }
                $composer3.endReplaceGroup();
                MinisButtonKt.MinisButton((Function0) value$iv10, PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), false, null, null, null, null, null, null, ComposableSingletons$AddProviderScreenKt.INSTANCE.m11860getLambda4$app_githubDebug(), $composer3, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
            } else {
                $composer3.startReplaceGroup(1425061037);
                ComposerKt.sourceInformation($composer3, "883@42405L48,884@42476L78,885@42566L9666,882@42367L9865,1076@54116L59,1077@54198L78,1078@54288L1150,1075@54078L1360,1106@55448L30,1107@55502L18,1109@55564L995,1108@55529L1281");
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.provider_detail_sign_in, $composer3, 0), StringResources_androidKt.stringResource(R.string.add_provider_opens_the_provider_s_web_sign_in_flow_af, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(1005792472, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt.OAuthConfigSection.5

                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddProviderScreenKt$OAuthConfigSection$5$1, reason: invalid class name */
                    /* JADX INFO: compiled from: AddProviderScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ Context $context;
                        final /* synthetic */ MutableState<CopilotDeviceFlow.DeviceAuthorization> $copilotDeviceAuth$delegate;
                        final /* synthetic */ MutableState<String> $errorMessage$delegate;
                        final /* synthetic */ MutableState<Boolean> $isAuthenticated$delegate;
                        final /* synthetic */ MutableState<Boolean> $isAuthenticating$delegate;
                        final /* synthetic */ MutableState<KimiDeviceFlow.DeviceAuthorization> $kimiDeviceAuth$delegate;
                        final /* synthetic */ MutableState<Job> $kimiLoginJob$delegate;
                        final /* synthetic */ MutableState<String> $maskedToken$delegate;
                        final /* synthetic */ String $pendingInstanceId;
                        final /* synthetic */ ProviderRepository $providerRepository;
                        final /* synthetic */ ProviderType $providerType;
                        final /* synthetic */ CoroutineScope $scope;
                        final /* synthetic */ MutableState<Boolean> $showCopilotDisclaimer$delegate;
                        final /* synthetic */ String $signInLabel;

                        AnonymousClass1(CoroutineScope coroutineScope, ProviderType providerType, Context context, String str, ProviderRepository providerRepository, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<KimiDeviceFlow.DeviceAuthorization> mutableState3, MutableState<String> mutableState4, MutableState<CopilotDeviceFlow.DeviceAuthorization> mutableState5, MutableState<Boolean> mutableState6, MutableState<Job> mutableState7, MutableState<Boolean> mutableState8, String str2) {
                            this.$scope = coroutineScope;
                            this.$providerType = providerType;
                            this.$context = context;
                            this.$pendingInstanceId = str;
                            this.$providerRepository = providerRepository;
                            this.$isAuthenticating$delegate = mutableState;
                            this.$errorMessage$delegate = mutableState2;
                            this.$kimiDeviceAuth$delegate = mutableState3;
                            this.$maskedToken$delegate = mutableState4;
                            this.$copilotDeviceAuth$delegate = mutableState5;
                            this.$isAuthenticated$delegate = mutableState6;
                            this.$kimiLoginJob$delegate = mutableState7;
                            this.$showCopilotDisclaimer$delegate = mutableState8;
                            this.$signInLabel = str2;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope SettingsCardBlock, Composer $composer, int $changed) {
                            String str;
                            Intrinsics.checkNotNullParameter(SettingsCardBlock, "$this$SettingsCardBlock");
                            ComposerKt.sourceInformation($composer, "C893@43098L6226,1009@50587L616,1023@51328L547,1008@50544L1331,1037@51940L29,1040@52082L10,1041@52150L11,1038@51990L200:AddProviderScreen.kt#jsbuih");
                            if (($changed & 17) == 16 && $composer.getSkipping()) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1978388214, $changed, -1, "com.openminis.app.ui.settings.OAuthConfigSection.<anonymous>.<anonymous> (AddProviderScreen.kt:893)");
                            }
                            $composer.startReplaceGroup(-1630395453);
                            ComposerKt.sourceInformation($composer, "CC(remember):AddProviderScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changed(this.$providerType) | $composer.changedInstance(this.$context) | $composer.changed(this.$pendingInstanceId) | $composer.changedInstance(this.$providerRepository);
                            final CoroutineScope coroutineScope = this.$scope;
                            final MutableState<Boolean> mutableState = this.$isAuthenticating$delegate;
                            final MutableState<String> mutableState2 = this.$errorMessage$delegate;
                            final ProviderType providerType = this.$providerType;
                            final Context context = this.$context;
                            final String str2 = this.$pendingInstanceId;
                            final ProviderRepository providerRepository = this.$providerRepository;
                            final MutableState<KimiDeviceFlow.DeviceAuthorization> mutableState3 = this.$kimiDeviceAuth$delegate;
                            final MutableState<String> mutableState4 = this.$maskedToken$delegate;
                            final MutableState<CopilotDeviceFlow.DeviceAuthorization> mutableState5 = this.$copilotDeviceAuth$delegate;
                            final MutableState<Boolean> mutableState6 = this.$isAuthenticated$delegate;
                            final MutableState<Job> mutableState7 = this.$kimiLoginJob$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$OAuthConfigSection$5$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AddProviderScreenKt.AnonymousClass5.AnonymousClass1.invoke$lambda$1$lambda$0(coroutineScope, mutableState, mutableState2, providerType, context, str2, providerRepository, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            final Function0 beginSignIn = (Function0) it$iv;
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(-1630187388);
                            ComposerKt.sourceInformation($composer, "995@49880L535,1004@50452L33,994@49820L688");
                            if (AddProviderScreenKt.OAuthConfigSection$lambda$100(this.$showCopilotDisclaimer$delegate)) {
                                $composer.startReplaceGroup(-1630184120);
                                str = "CC(remember):AddProviderScreen.kt#9igjgp";
                                ComposerKt.sourceInformation($composer, str);
                                boolean invalid$iv2 = $composer.changedInstance(this.$context) | $composer.changed(beginSignIn);
                                final Context context2 = this.$context;
                                final MutableState<Boolean> mutableState8 = this.$showCopilotDisclaimer$delegate;
                                Object it$iv2 = $composer.rememberedValue();
                                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$OAuthConfigSection$5$1$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return AddProviderScreenKt.AnonymousClass5.AnonymousClass1.invoke$lambda$3$lambda$2(context2, beginSignIn, mutableState8);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                    it$iv2 = value$iv2;
                                }
                                Function0 function0 = (Function0) it$iv2;
                                $composer.endReplaceGroup();
                                $composer.startReplaceGroup(-1630166318);
                                ComposerKt.sourceInformation($composer, str);
                                final MutableState<Boolean> mutableState9 = this.$showCopilotDisclaimer$delegate;
                                Object it$iv3 = $composer.rememberedValue();
                                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$OAuthConfigSection$5$1$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return AddProviderScreenKt.AnonymousClass5.AnonymousClass1.invoke$lambda$5$lambda$4(mutableState9);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv3);
                                    it$iv3 = value$iv3;
                                }
                                $composer.endReplaceGroup();
                                CopilotDisclaimerDialogKt.CopilotDisclaimerDialog(function0, (Function0) it$iv3, $composer, 48);
                            } else {
                                str = "CC(remember):AddProviderScreen.kt#9igjgp";
                            }
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(-1630161415);
                            ComposerKt.sourceInformation($composer, str);
                            boolean invalid$iv3 = $composer.changed(this.$providerType) | $composer.changedInstance(this.$context) | $composer.changed(beginSignIn);
                            final ProviderType providerType2 = this.$providerType;
                            final Context context3 = this.$context;
                            final MutableState<Boolean> mutableState10 = this.$showCopilotDisclaimer$delegate;
                            Object it$iv4 = $composer.rememberedValue();
                            if (invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$OAuthConfigSection$5$1$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AddProviderScreenKt.AnonymousClass5.AnonymousClass1.invoke$lambda$7$lambda$6(providerType2, context3, beginSignIn, mutableState10);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv4);
                                it$iv4 = value$iv4;
                            }
                            Function0 function1 = (Function0) it$iv4;
                            $composer.endReplaceGroup();
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            boolean z = !AddProviderScreenKt.OAuthConfigSection$lambda$67(this.$isAuthenticating$delegate);
                            final String str3 = this.$signInLabel;
                            final MutableState<Boolean> mutableState11 = this.$isAuthenticating$delegate;
                            MinisButtonKt.MinisButton(function1, modifierFillMaxWidth$default, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1229578916, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt.OAuthConfigSection.5.1.4
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                    invoke(rowScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope MinisButton, Composer $composer2, int $changed2) {
                                    Intrinsics.checkNotNullParameter(MinisButton, "$this$MinisButton");
                                    ComposerKt.sourceInformation($composer2, "C:AddProviderScreen.kt#jsbuih");
                                    if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1229578916, $changed2, -1, "com.openminis.app.ui.settings.OAuthConfigSection.<anonymous>.<anonymous>.<anonymous> (AddProviderScreen.kt:1024)");
                                        }
                                        if (AddProviderScreenKt.OAuthConfigSection$lambda$67(mutableState11)) {
                                            $composer2.startReplaceGroup(-1843437068);
                                            ComposerKt.sourceInformation($composer2, "1027@51536L11,1025@51398L234,1030@51657L28,1031@51715L48,1031@51710L54");
                                            ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnPrimary(), Dp.m7946constructorimpl(2), 0L, 0, $composer2, 390, 24);
                                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
                                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.add_provider_signing_in, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131070);
                                            $composer2.endReplaceGroup();
                                        } else {
                                            $composer2.startReplaceGroup(-1843031247);
                                            ComposerKt.sourceInformation($composer2, "1033@51818L17");
                                            TextKt.m3225Text4IGK_g(str3, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131070);
                                            $composer2.endReplaceGroup();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer2.skipToGroupEnd();
                                }
                            }, $composer, 54), $composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
                            if (AddProviderScreenKt.OAuthConfigSection$lambda$76(this.$errorMessage$delegate) != null) {
                                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                                String strOAuthConfigSection$lambda$76 = AddProviderScreenKt.OAuthConfigSection$lambda$76(this.$errorMessage$delegate);
                                Intrinsics.checkNotNull(strOAuthConfigSection$lambda$76);
                                TextKt.m3225Text4IGK_g(strOAuthConfigSection$lambda$76, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, MutableState $isAuthenticating$delegate, MutableState $errorMessage$delegate, ProviderType $providerType, Context $context, String $pendingInstanceId, ProviderRepository $providerRepository, MutableState $kimiDeviceAuth$delegate, MutableState $maskedToken$delegate, MutableState $copilotDeviceAuth$delegate, MutableState $isAuthenticated$delegate, MutableState $kimiLoginJob$delegate) {
                            AddProviderScreenKt.OAuthConfigSection$lambda$68($isAuthenticating$delegate, true);
                            AddProviderScreenKt.OAuthConfigSection$lambda$77($errorMessage$delegate, null);
                            AddProviderScreenKt.OAuthConfigSection$lambda$92($kimiLoginJob$delegate, BuildersKt__Builders_commonKt.launch$default($scope, null, null, new AddProviderScreenKt$OAuthConfigSection$5$1$beginSignIn$1$1$1($providerType, $context, $pendingInstanceId, $providerRepository, $kimiDeviceAuth$delegate, $maskedToken$delegate, $copilotDeviceAuth$delegate, $isAuthenticated$delegate, $errorMessage$delegate, $isAuthenticating$delegate, null), 3, null));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(Context $context, Function0 $beginSignIn, MutableState $showCopilotDisclaimer$delegate) {
                            CopilotFeatureFlag.INSTANCE.recordConsent($context);
                            AddProviderScreenKt.OAuthConfigSection$lambda$101($showCopilotDisclaimer$delegate, false);
                            $beginSignIn.invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(MutableState $showCopilotDisclaimer$delegate) {
                            AddProviderScreenKt.OAuthConfigSection$lambda$101($showCopilotDisclaimer$delegate, false);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$7$lambda$6(ProviderType $providerType, Context $context, Function0 $beginSignIn, MutableState $showCopilotDisclaimer$delegate) {
                            if ($providerType == ProviderType.githubCopilot && !CopilotFeatureFlag.INSTANCE.hasAcceptedConsent($context)) {
                                AddProviderScreenKt.OAuthConfigSection$lambda$101($showCopilotDisclaimer$delegate, true);
                            } else {
                                $beginSignIn.invoke();
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer4, int $changed2) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer4, "C886@42598L9624,886@42580L9642:AddProviderScreen.kt#jsbuih");
                        if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1005792472, $changed2, -1, "com.openminis.app.ui.settings.OAuthConfigSection.<anonymous> (AddProviderScreen.kt:886)");
                            }
                            SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(1978388214, true, new AnonymousClass1(scope, providerType, context, pendingInstanceId, providerRepository, isAuthenticating$delegate, errorMessage$delegate, kimiDeviceAuth$delegate, maskedToken$delegate, copilotDeviceAuth$delegate, isAuthenticated$delegate, kimiLoginJob$delegate, showCopilotDisclaimer$delegate, signInLabel), $composer4, 54), $composer4, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer3, 54), $composer3, 3072, 4);
                if (providerType != ProviderType.githubCopilot) {
                    String defaultUrl = "https://api.openai.com";
                    switch (WhenMappings.$EnumSwitchMapping$1[providerType.ordinal()]) {
                        case 1:
                        case 8:
                            $composer2 = $composer3;
                            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.add_provider_or_configure_manually, $composer3, 0), StringResources_androidKt.stringResource(R.string.add_provider_for_third_party_coding_plans_e_g_minimax, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(873347357, true, new AnonymousClass6(providerType, defaultUrl, customBaseURL$delegate, manualToken$delegate, appendV1Suffix$delegate), $composer3, 54), $composer3, 3072, 4);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer2, 6);
                            saveOnce = rememberSaveOnce($composer2, 0);
                            $composer2.startReplaceGroup(-1893281514);
                            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
                            boolean zChangedInstance = $composer2.changedInstance(saveOnce);
                            if (($dirty2 & 896) == 256) {
                                z = true;
                            } else {
                                z = false;
                            }
                            boolean z3 = zChangedInstance | z;
                            if (($dirty2 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = (($dirty2 & 57344) == 16384) | z3 | z2 | $composer2.changedInstance(providerRepository);
                            value$iv = $composer2.rememberedValue();
                            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AddProviderScreenKt.OAuthConfigSection$lambda$111$lambda$110(saveOnce, label, providerType, providerRepository, function0, customBaseURL$delegate, appendV1Suffix$delegate, manualToken$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                            }
                            $composer2.endReplaceGroup();
                            MinisButtonKt.MinisButton((Function0) value$iv, PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), !StringsKt.isBlank(OAuthConfigSection$lambda$79(manualToken$delegate)), null, null, null, null, null, null, ComposableSingletons$AddProviderScreenKt.INSTANCE.m11861getLambda5$app_githubDebug(), $composer2, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
                            break;
                        case 2:
                            defaultUrl = "https://api.anthropic.com";
                            $composer2 = $composer3;
                            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.add_provider_or_configure_manually, $composer3, 0), StringResources_androidKt.stringResource(R.string.add_provider_for_third_party_coding_plans_e_g_minimax, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(873347357, true, new AnonymousClass6(providerType, defaultUrl, customBaseURL$delegate, manualToken$delegate, appendV1Suffix$delegate), $composer3, 54), $composer3, 3072, 4);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer2, 6);
                            saveOnce = rememberSaveOnce($composer2, 0);
                            $composer2.startReplaceGroup(-1893281514);
                            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
                            boolean zChangedInstance2 = $composer2.changedInstance(saveOnce);
                            if (($dirty2 & 896) == 256) {
                                z = true;
                            } else {
                                z = false;
                            }
                            boolean z4 = zChangedInstance2 | z;
                            if (($dirty2 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = (($dirty2 & 57344) == 16384) | z4 | z2 | $composer2.changedInstance(providerRepository);
                            value$iv = $composer2.rememberedValue();
                            if (invalid$iv) {
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AddProviderScreenKt.OAuthConfigSection$lambda$111$lambda$110(saveOnce, label, providerType, providerRepository, function0, customBaseURL$delegate, appendV1Suffix$delegate, manualToken$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                            } else {
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AddProviderScreenKt.OAuthConfigSection$lambda$111$lambda$110(saveOnce, label, providerType, providerRepository, function0, customBaseURL$delegate, appendV1Suffix$delegate, manualToken$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                            }
                            $composer2.endReplaceGroup();
                            MinisButtonKt.MinisButton((Function0) value$iv, PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), !StringsKt.isBlank(OAuthConfigSection$lambda$79(manualToken$delegate)), null, null, null, null, null, null, ComposableSingletons$AddProviderScreenKt.INSTANCE.m11861getLambda5$app_githubDebug(), $composer2, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
                            break;
                        case 3:
                            defaultUrl = "https://generativelanguage.googleapis.com/v1beta";
                            $composer2 = $composer3;
                            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.add_provider_or_configure_manually, $composer3, 0), StringResources_androidKt.stringResource(R.string.add_provider_for_third_party_coding_plans_e_g_minimax, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(873347357, true, new AnonymousClass6(providerType, defaultUrl, customBaseURL$delegate, manualToken$delegate, appendV1Suffix$delegate), $composer3, 54), $composer3, 3072, 4);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer2, 6);
                            saveOnce = rememberSaveOnce($composer2, 0);
                            $composer2.startReplaceGroup(-1893281514);
                            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
                            boolean zChangedInstance3 = $composer2.changedInstance(saveOnce);
                            if (($dirty2 & 896) == 256) {
                                z = true;
                            } else {
                                z = false;
                            }
                            boolean z5 = zChangedInstance3 | z;
                            if (($dirty2 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = (($dirty2 & 57344) == 16384) | z5 | z2 | $composer2.changedInstance(providerRepository);
                            value$iv = $composer2.rememberedValue();
                            if (invalid$iv) {
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AddProviderScreenKt.OAuthConfigSection$lambda$111$lambda$110(saveOnce, label, providerType, providerRepository, function0, customBaseURL$delegate, appendV1Suffix$delegate, manualToken$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                            } else {
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AddProviderScreenKt.OAuthConfigSection$lambda$111$lambda$110(saveOnce, label, providerType, providerRepository, function0, customBaseURL$delegate, appendV1Suffix$delegate, manualToken$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                            }
                            $composer2.endReplaceGroup();
                            MinisButtonKt.MinisButton((Function0) value$iv, PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), !StringsKt.isBlank(OAuthConfigSection$lambda$79(manualToken$delegate)), null, null, null, null, null, null, ComposableSingletons$AddProviderScreenKt.INSTANCE.m11861getLambda5$app_githubDebug(), $composer2, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
                            break;
                        case 4:
                            defaultUrl = OpenRouterAuth.API_BASE;
                            $composer2 = $composer3;
                            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.add_provider_or_configure_manually, $composer3, 0), StringResources_androidKt.stringResource(R.string.add_provider_for_third_party_coding_plans_e_g_minimax, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(873347357, true, new AnonymousClass6(providerType, defaultUrl, customBaseURL$delegate, manualToken$delegate, appendV1Suffix$delegate), $composer3, 54), $composer3, 3072, 4);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer2, 6);
                            saveOnce = rememberSaveOnce($composer2, 0);
                            $composer2.startReplaceGroup(-1893281514);
                            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
                            boolean zChangedInstance4 = $composer2.changedInstance(saveOnce);
                            if (($dirty2 & 896) == 256) {
                                z = true;
                            } else {
                                z = false;
                            }
                            boolean z6 = zChangedInstance4 | z;
                            if (($dirty2 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = (($dirty2 & 57344) == 16384) | z6 | z2 | $composer2.changedInstance(providerRepository);
                            value$iv = $composer2.rememberedValue();
                            if (invalid$iv) {
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AddProviderScreenKt.OAuthConfigSection$lambda$111$lambda$110(saveOnce, label, providerType, providerRepository, function0, customBaseURL$delegate, appendV1Suffix$delegate, manualToken$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                            } else {
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AddProviderScreenKt.OAuthConfigSection$lambda$111$lambda$110(saveOnce, label, providerType, providerRepository, function0, customBaseURL$delegate, appendV1Suffix$delegate, manualToken$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                            }
                            $composer2.endReplaceGroup();
                            MinisButtonKt.MinisButton((Function0) value$iv, PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), !StringsKt.isBlank(OAuthConfigSection$lambda$79(manualToken$delegate)), null, null, null, null, null, null, ComposableSingletons$AddProviderScreenKt.INSTANCE.m11861getLambda5$app_githubDebug(), $composer2, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
                            break;
                        case 5:
                            defaultUrl = XaiAuth.API_BASE;
                            $composer2 = $composer3;
                            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.add_provider_or_configure_manually, $composer3, 0), StringResources_androidKt.stringResource(R.string.add_provider_for_third_party_coding_plans_e_g_minimax, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(873347357, true, new AnonymousClass6(providerType, defaultUrl, customBaseURL$delegate, manualToken$delegate, appendV1Suffix$delegate), $composer3, 54), $composer3, 3072, 4);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer2, 6);
                            saveOnce = rememberSaveOnce($composer2, 0);
                            $composer2.startReplaceGroup(-1893281514);
                            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
                            boolean zChangedInstance5 = $composer2.changedInstance(saveOnce);
                            if (($dirty2 & 896) == 256) {
                                z = true;
                            } else {
                                z = false;
                            }
                            boolean z7 = zChangedInstance5 | z;
                            if (($dirty2 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = (($dirty2 & 57344) == 16384) | z7 | z2 | $composer2.changedInstance(providerRepository);
                            value$iv = $composer2.rememberedValue();
                            if (invalid$iv) {
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AddProviderScreenKt.OAuthConfigSection$lambda$111$lambda$110(saveOnce, label, providerType, providerRepository, function0, customBaseURL$delegate, appendV1Suffix$delegate, manualToken$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                            } else {
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AddProviderScreenKt.OAuthConfigSection$lambda$111$lambda$110(saveOnce, label, providerType, providerRepository, function0, customBaseURL$delegate, appendV1Suffix$delegate, manualToken$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                            }
                            $composer2.endReplaceGroup();
                            MinisButtonKt.MinisButton((Function0) value$iv, PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), !StringsKt.isBlank(OAuthConfigSection$lambda$79(manualToken$delegate)), null, null, null, null, null, null, ComposableSingletons$AddProviderScreenKt.INSTANCE.m11861getLambda5$app_githubDebug(), $composer2, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
                            break;
                        case 6:
                            defaultUrl = "https://api.kimi.com/coding/v1";
                            $composer2 = $composer3;
                            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.add_provider_or_configure_manually, $composer3, 0), StringResources_androidKt.stringResource(R.string.add_provider_for_third_party_coding_plans_e_g_minimax, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(873347357, true, new AnonymousClass6(providerType, defaultUrl, customBaseURL$delegate, manualToken$delegate, appendV1Suffix$delegate), $composer3, 54), $composer3, 3072, 4);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer2, 6);
                            saveOnce = rememberSaveOnce($composer2, 0);
                            $composer2.startReplaceGroup(-1893281514);
                            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
                            boolean zChangedInstance6 = $composer2.changedInstance(saveOnce);
                            if (($dirty2 & 896) == 256) {
                                z = true;
                            } else {
                                z = false;
                            }
                            boolean z8 = zChangedInstance6 | z;
                            if (($dirty2 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = (($dirty2 & 57344) == 16384) | z8 | z2 | $composer2.changedInstance(providerRepository);
                            value$iv = $composer2.rememberedValue();
                            if (invalid$iv) {
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AddProviderScreenKt.OAuthConfigSection$lambda$111$lambda$110(saveOnce, label, providerType, providerRepository, function0, customBaseURL$delegate, appendV1Suffix$delegate, manualToken$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                            } else {
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AddProviderScreenKt.OAuthConfigSection$lambda$111$lambda$110(saveOnce, label, providerType, providerRepository, function0, customBaseURL$delegate, appendV1Suffix$delegate, manualToken$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                            }
                            $composer2.endReplaceGroup();
                            MinisButtonKt.MinisButton((Function0) value$iv, PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), !StringsKt.isBlank(OAuthConfigSection$lambda$79(manualToken$delegate)), null, null, null, null, null, null, ComposableSingletons$AddProviderScreenKt.INSTANCE.m11861getLambda5$app_githubDebug(), $composer2, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
                            break;
                        case 7:
                            defaultUrl = CopilotDeviceFlow.API_BASE;
                            $composer2 = $composer3;
                            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.add_provider_or_configure_manually, $composer3, 0), StringResources_androidKt.stringResource(R.string.add_provider_for_third_party_coding_plans_e_g_minimax, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(873347357, true, new AnonymousClass6(providerType, defaultUrl, customBaseURL$delegate, manualToken$delegate, appendV1Suffix$delegate), $composer3, 54), $composer3, 3072, 4);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer2, 6);
                            saveOnce = rememberSaveOnce($composer2, 0);
                            $composer2.startReplaceGroup(-1893281514);
                            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
                            boolean zChangedInstance7 = $composer2.changedInstance(saveOnce);
                            if (($dirty2 & 896) == 256) {
                                z = true;
                            } else {
                                z = false;
                            }
                            boolean z9 = zChangedInstance7 | z;
                            if (($dirty2 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = (($dirty2 & 57344) == 16384) | z9 | z2 | $composer2.changedInstance(providerRepository);
                            value$iv = $composer2.rememberedValue();
                            if (invalid$iv) {
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AddProviderScreenKt.OAuthConfigSection$lambda$111$lambda$110(saveOnce, label, providerType, providerRepository, function0, customBaseURL$delegate, appendV1Suffix$delegate, manualToken$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                            } else {
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AddProviderScreenKt.OAuthConfigSection$lambda$111$lambda$110(saveOnce, label, providerType, providerRepository, function0, customBaseURL$delegate, appendV1Suffix$delegate, manualToken$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                            }
                            $composer2.endReplaceGroup();
                            MinisButtonKt.MinisButton((Function0) value$iv, PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), !StringsKt.isBlank(OAuthConfigSection$lambda$79(manualToken$delegate)), null, null, null, null, null, null, ComposableSingletons$AddProviderScreenKt.INSTANCE.m11861getLambda5$app_githubDebug(), $composer2, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
                            break;
                        case 9:
                        case 10:
                            defaultUrl = "";
                            $composer2 = $composer3;
                            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.add_provider_or_configure_manually, $composer3, 0), StringResources_androidKt.stringResource(R.string.add_provider_for_third_party_coding_plans_e_g_minimax, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(873347357, true, new AnonymousClass6(providerType, defaultUrl, customBaseURL$delegate, manualToken$delegate, appendV1Suffix$delegate), $composer3, 54), $composer3, 3072, 4);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer2, 6);
                            saveOnce = rememberSaveOnce($composer2, 0);
                            $composer2.startReplaceGroup(-1893281514);
                            ComposerKt.sourceInformation($composer2, "CC(remember):AddProviderScreen.kt#9igjgp");
                            boolean zChangedInstance8 = $composer2.changedInstance(saveOnce);
                            if (($dirty2 & 896) == 256) {
                                z = true;
                            } else {
                                z = false;
                            }
                            boolean z10 = zChangedInstance8 | z;
                            if (($dirty2 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = (($dirty2 & 57344) == 16384) | z10 | z2 | $composer2.changedInstance(providerRepository);
                            value$iv = $composer2.rememberedValue();
                            if (invalid$iv) {
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AddProviderScreenKt.OAuthConfigSection$lambda$111$lambda$110(saveOnce, label, providerType, providerRepository, function0, customBaseURL$delegate, appendV1Suffix$delegate, manualToken$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                            } else {
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AddProviderScreenKt.OAuthConfigSection$lambda$111$lambda$110(saveOnce, label, providerType, providerRepository, function0, customBaseURL$delegate, appendV1Suffix$delegate, manualToken$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                            }
                            $composer2.endReplaceGroup();
                            MinisButtonKt.MinisButton((Function0) value$iv, PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), !StringsKt.isBlank(OAuthConfigSection$lambda$79(manualToken$delegate)), null, null, null, null, null, null, ComposableSingletons$AddProviderScreenKt.INSTANCE.m11861getLambda5$app_githubDebug(), $composer2, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                } else {
                    $composer2 = $composer3;
                }
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AddProviderScreenKt.OAuthConfigSection$lambda$112($this$OAuthConfigSection, providerType, label, providerRepository, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OAuthConfigSection$lambda$67(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OAuthConfigSection$lambda$68(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean OAuthConfigSection$lambda$70(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OAuthConfigSection$lambda$71(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OAuthConfigSection$lambda$73(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OAuthConfigSection$lambda$76(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OAuthConfigSection$lambda$77(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OAuthConfigSection$lambda$79(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OAuthConfigSection$lambda$80(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OAuthConfigSection$lambda$82(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OAuthConfigSection$lambda$83(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OAuthConfigSection$lambda$85(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OAuthConfigSection$lambda$86(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final KimiDeviceFlow.DeviceAuthorization OAuthConfigSection$lambda$88(MutableState<KimiDeviceFlow.DeviceAuthorization> mutableState) {
        MutableState<KimiDeviceFlow.DeviceAuthorization> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final Job OAuthConfigSection$lambda$91(MutableState<Job> mutableState) {
        MutableState<Job> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OAuthConfigSection$lambda$92(MutableState<Job> mutableState, Job job) {
        mutableState.setValue(job);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OAuthConfigSection$lambda$95$lambda$94$lambda$93(MutableState $kimiLoginJob$delegate, MutableState $kimiDeviceAuth$delegate) {
        Job jobOAuthConfigSection$lambda$91 = OAuthConfigSection$lambda$91($kimiLoginJob$delegate);
        if (jobOAuthConfigSection$lambda$91 != null) {
            Job.DefaultImpls.cancel$default(jobOAuthConfigSection$lambda$91, (CancellationException) null, 1, (Object) null);
        }
        $kimiDeviceAuth$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    private static final CopilotDeviceFlow.DeviceAuthorization OAuthConfigSection$lambda$97(MutableState<CopilotDeviceFlow.DeviceAuthorization> mutableState) {
        MutableState<CopilotDeviceFlow.DeviceAuthorization> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OAuthConfigSection$lambda$100(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OAuthConfigSection$lambda$101(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OAuthConfigSection$lambda$104$lambda$103$lambda$102(MutableState $kimiLoginJob$delegate, MutableState $copilotDeviceAuth$delegate) {
        Job jobOAuthConfigSection$lambda$91 = OAuthConfigSection$lambda$91($kimiLoginJob$delegate);
        if (jobOAuthConfigSection$lambda$91 != null) {
            Job.DefaultImpls.cancel$default(jobOAuthConfigSection$lambda$91, (CancellationException) null, 1, (Object) null);
        }
        $copilotDeviceAuth$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OAuthConfigSection$lambda$107$lambda$106(SaveOnce $saveOnce, String $pendingInstanceId, String $label, ProviderType $providerType, ProviderRepository $providerRepository, Function0 $onSaved) {
        if (!$saveOnce.claim()) {
            return Unit.INSTANCE;
        }
        String displayName = $label;
        if (StringsKt.isBlank(displayName)) {
            displayName = $providerType.getDisplayName();
        }
        ProviderInstance instance = new ProviderInstance($pendingInstanceId, displayName, $providerType, ProviderCredential.oauth, false, 0L, (String) null, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 8176, (DefaultConstructorMarker) null);
        $providerRepository.addInstance(instance);
        ProviderRepository.triggerAsyncModelReconcile$default($providerRepository, instance.getId(), false, 2, null);
        $onSaved.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddProviderScreenKt$OAuthConfigSection$6, reason: invalid class name */
    /* JADX INFO: compiled from: AddProviderScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $appendV1Suffix$delegate;
        final /* synthetic */ MutableState<String> $customBaseURL$delegate;
        final /* synthetic */ String $defaultUrl;
        final /* synthetic */ MutableState<String> $manualToken$delegate;
        final /* synthetic */ ProviderType $providerType;

        AnonymousClass6(ProviderType providerType, String str, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3) {
            this.$providerType = providerType;
            this.$defaultUrl = str;
            this.$customBaseURL$delegate = mutableState;
            this.$manualToken$delegate = mutableState2;
            this.$appendV1Suffix$delegate = mutableState3;
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddProviderScreenKt$OAuthConfigSection$6$1, reason: invalid class name */
        /* JADX INFO: compiled from: AddProviderScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<String> $customBaseURL$delegate;
            final /* synthetic */ String $defaultUrl;
            final /* synthetic */ MutableState<String> $manualToken$delegate;

            AnonymousClass1(String str, MutableState<String> mutableState, MutableState<String> mutableState2) {
                this.$defaultUrl = str;
                this.$customBaseURL$delegate = mutableState;
                this.$manualToken$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope SettingsCardBlock, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(SettingsCardBlock, "$this$SettingsCardBlock");
                ComposerKt.sourceInformation($composer, "C1080@54354L62,1080@54338L79,1083@54531L22,1081@54434L223,1087@54674L30,1088@54737L50,1088@54721L67,1091@54900L20,1089@54805L248:AddProviderScreen.kt#jsbuih");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2081337925, $changed, -1, "com.openminis.app.ui.settings.OAuthConfigSection.<anonymous>.<anonymous> (AddProviderScreen.kt:1080)");
                    }
                    SectionDesignKt.RowLabel(StringResources_androidKt.stringResource(R.string.add_provider_custom_api_base_optional, $composer, 0), null, $composer, 0, 2);
                    String strOAuthConfigSection$lambda$82 = AddProviderScreenKt.OAuthConfigSection$lambda$82(this.$customBaseURL$delegate);
                    $composer.startReplaceGroup(-1630035801);
                    ComposerKt.sourceInformation($composer, "CC(remember):AddProviderScreen.kt#9igjgp");
                    final MutableState<String> mutableState = this.$customBaseURL$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$OAuthConfigSection$6$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AddProviderScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    SectionTextFieldKt.m11154SectionTextFieldizyzRew(strOAuthConfigSection$lambda$82, (Function1) it$iv, null, this.$defaultUrl, false, true, false, false, 0, null, null, null, null, null, null, null, 0.0f, $composer, 196656, 0, 131028);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                    SectionDesignKt.RowLabel(StringResources_androidKt.stringResource(R.string.add_provider_bearer_token, $composer, 0), null, $composer, 0, 2);
                    String strOAuthConfigSection$lambda$79 = AddProviderScreenKt.OAuthConfigSection$lambda$79(this.$manualToken$delegate);
                    $composer.startReplaceGroup(-1630023995);
                    ComposerKt.sourceInformation($composer, "CC(remember):AddProviderScreen.kt#9igjgp");
                    final MutableState<String> mutableState2 = this.$manualToken$delegate;
                    Object it$iv2 = $composer.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$OAuthConfigSection$6$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AddProviderScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$3$lambda$2(mutableState2, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    SectionTextFieldKt.m11154SectionTextFieldizyzRew(strOAuthConfigSection$lambda$79, (Function1) it$iv2, null, null, false, true, false, false, 0, null, null, new PasswordVisualTransformation((char) 0, 1, null), null, null, null, null, 0.0f, $composer, 196656, 0, 128988);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState $customBaseURL$delegate, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                AddProviderScreenKt.OAuthConfigSection$lambda$83($customBaseURL$delegate, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(MutableState $manualToken$delegate, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                AddProviderScreenKt.OAuthConfigSection$lambda$80($manualToken$delegate, it);
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C1079@54320L747,1079@54302L765,1098@55186L59,1100@55331L23,1097@55139L275:AddProviderScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(873347357, $changed, -1, "com.openminis.app.ui.settings.OAuthConfigSection.<anonymous> (AddProviderScreen.kt:1079)");
                }
                SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(-2081337925, true, new AnonymousClass1(this.$defaultUrl, this.$customBaseURL$delegate, this.$manualToken$delegate), $composer, 54), $composer, 48, 1);
                if (this.$providerType != ProviderType.gemini) {
                    String strStringResource = StringResources_androidKt.stringResource(R.string.add_provider_auto_append_v1_quoted, $composer, 0);
                    boolean zOAuthConfigSection$lambda$85 = AddProviderScreenKt.OAuthConfigSection$lambda$85(this.$appendV1Suffix$delegate);
                    $composer.startReplaceGroup(126156201);
                    ComposerKt.sourceInformation($composer, "CC(remember):AddProviderScreen.kt#9igjgp");
                    final MutableState<Boolean> mutableState = this.$appendV1Suffix$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AddProviderScreenKt$OAuthConfigSection$6$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AddProviderScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    SettingsComponentsKt.m12362SettingsSwitchRow1YH7lEI(strStringResource, null, zOAuthConfigSection$lambda$85, (Function1) it$iv, null, 0L, false, false, $composer, 12585984, 114);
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
        public static final Unit invoke$lambda$1$lambda$0(MutableState $appendV1Suffix$delegate, boolean it) {
            AddProviderScreenKt.OAuthConfigSection$lambda$86($appendV1Suffix$delegate, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OAuthConfigSection$lambda$111$lambda$110(SaveOnce $saveOnce, String $label, ProviderType $providerType, ProviderRepository $providerRepository, Function0 $onSaved, MutableState $customBaseURL$delegate, MutableState $appendV1Suffix$delegate, MutableState $manualToken$delegate) {
        if (!$saveOnce.claim()) {
            return Unit.INSTANCE;
        }
        String trimmedBase = StringsKt.trim((CharSequence) OAuthConfigSection$lambda$82($customBaseURL$delegate)).toString();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String displayName = $label;
        if (StringsKt.isBlank(displayName)) {
            displayName = $providerType.getDisplayName();
        }
        String str = displayName;
        ProviderCredential providerCredential = ProviderCredential.oauth;
        String str2 = trimmedBase;
        if (str2.length() == 0) {
            str2 = null;
        }
        ProviderInstance instance = new ProviderInstance(string, str, $providerType, providerCredential, false, 0L, str2, OAuthConfigSection$lambda$85($appendV1Suffix$delegate), (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 7984, (DefaultConstructorMarker) null);
        $providerRepository.addInstance(instance);
        $providerRepository.saveApiKey(instance.getId(), StringsKt.trim((CharSequence) OAuthConfigSection$lambda$79($manualToken$delegate)).toString());
        ProviderRepository.triggerAsyncModelReconcile$default($providerRepository, instance.getId(), false, 2, null);
        $onSaved.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String maskOAuthToken(String token) {
        if (token.length() <= 4) {
            return StringsKt.repeat(ProxyConfig.MATCH_ALL_SCHEMES, token.length());
        }
        int edge = Math.min(10, token.length() / 3);
        return StringsKt.take(token, edge) + StringsKt.repeat(ProxyConfig.MATCH_ALL_SCHEMES, 10) + StringsKt.takeLast(token, edge);
    }

    private static final SaveOnce rememberSaveOnce(Composer $composer, int $changed) {
        $composer.startReplaceGroup(822452970);
        ComposerKt.sourceInformation($composer, "C(rememberSaveOnce)1158@57717L23:AddProviderScreen.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(822452970, $changed, -1, "com.openminis.app.ui.settings.rememberSaveOnce (AddProviderScreen.kt:1158)");
        }
        $composer.startReplaceGroup(-1601654839);
        ComposerKt.sourceInformation($composer, "CC(remember):AddProviderScreen.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new SaveOnce();
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        SaveOnce saveOnce = (SaveOnce) it$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return saveOnce;
    }
}
