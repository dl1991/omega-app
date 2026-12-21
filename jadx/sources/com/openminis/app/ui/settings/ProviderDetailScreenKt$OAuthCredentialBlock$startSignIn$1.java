package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.openminis.app.R;
import com.openminis.app.auth.ClaudeOAuthManager;
import com.openminis.app.auth.KimiDeviceFlow;
import com.openminis.app.auth.KimiOAuthManager;
import com.openminis.app.auth.OAuthForegroundGate;
import com.openminis.app.auth.OAuthNetworkUnreachableException;
import com.openminis.app.auth.OpenAIOAuthManager;
import com.openminis.app.auth.OpenRouterOAuthManager;
import com.openminis.app.auth.XAIOAuthManager;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.logging.AppLogger;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ProviderDetailScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.ProviderDetailScreenKt$OAuthCredentialBlock$startSignIn$1", f = "ProviderDetailScreen.kt", i = {}, l = {1126, 1131, 1135, 1139, 1143}, m = "invokeSuspend", n = {}, s = {})
final class ProviderDetailScreenKt$OAuthCredentialBlock$startSignIn$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $authError$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $displayedKey$delegate;
    final /* synthetic */ ProviderInstance $instance;
    final /* synthetic */ MutableState<Boolean> $isAuthenticating$delegate;
    final /* synthetic */ MutableState<KimiDeviceFlow.DeviceAuthorization> $kimiDeviceAuth$delegate;
    final /* synthetic */ MutableState<Boolean> $needsReauth$delegate;
    final /* synthetic */ ProviderRepository $providerRepository;
    int label;

    /* JADX INFO: compiled from: ProviderDetailScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProviderType.values().length];
            try {
                iArr[ProviderType.kimiCode.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ProviderType.anthropic.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ProviderType.openAI.ordinal()] = 3;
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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProviderDetailScreenKt$OAuthCredentialBlock$startSignIn$1(ProviderInstance providerInstance, Context context, ProviderRepository providerRepository, MutableState<KimiDeviceFlow.DeviceAuthorization> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super ProviderDetailScreenKt$OAuthCredentialBlock$startSignIn$1> continuation) {
        super(2, continuation);
        this.$instance = providerInstance;
        this.$context = context;
        this.$providerRepository = providerRepository;
        this.$kimiDeviceAuth$delegate = mutableState;
        this.$displayedKey$delegate = mutableState2;
        this.$needsReauth$delegate = mutableState3;
        this.$authError$delegate = mutableState4;
        this.$isAuthenticating$delegate = mutableState5;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProviderDetailScreenKt$OAuthCredentialBlock$startSignIn$1(this.$instance, this.$context, this.$providerRepository, this.$kimiDeviceAuth$delegate, this.$displayedKey$delegate, this.$needsReauth$delegate, this.$authError$delegate, this.$isAuthenticating$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0107 A[Catch: all -> 0x00f9, Exception -> 0x00ff, TryCatch #4 {Exception -> 0x00ff, all -> 0x00f9, blocks: (B:24:0x006d, B:55:0x0107, B:59:0x0119, B:30:0x008c, B:36:0x00ab, B:42:0x00c9, B:48:0x00ed), top: B:77:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0117  */
    /* JADX WARN: Code duplicated, block: B:58:0x0118  */
    /* JADX WARN: Code duplicated, block: B:63:0x015e A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:6:0x0016, B:61:0x015a, B:63:0x015e, B:65:0x0190, B:70:0x01b3, B:66:0x0199, B:68:0x01a3, B:69:0x01ab, B:74:0x01c9, B:7:0x001b, B:8:0x0021, B:9:0x0027, B:10:0x002d, B:17:0x003d, B:18:0x004b, B:20:0x0052, B:26:0x0071, B:32:0x0090, B:38:0x00ae, B:44:0x00cc), top: B:77:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0190 A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:6:0x0016, B:61:0x015a, B:63:0x015e, B:65:0x0190, B:70:0x01b3, B:66:0x0199, B:68:0x01a3, B:69:0x01ab, B:74:0x01c9, B:7:0x001b, B:8:0x0021, B:9:0x0027, B:10:0x002d, B:17:0x003d, B:18:0x004b, B:20:0x0052, B:26:0x0071, B:32:0x0090, B:38:0x00ae, B:44:0x00cc), top: B:77:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0199 A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:6:0x0016, B:61:0x015a, B:63:0x015e, B:65:0x0190, B:70:0x01b3, B:66:0x0199, B:68:0x01a3, B:69:0x01ab, B:74:0x01c9, B:7:0x001b, B:8:0x0021, B:9:0x0027, B:10:0x002d, B:17:0x003d, B:18:0x004b, B:20:0x0052, B:26:0x0071, B:32:0x0090, B:38:0x00ae, B:44:0x00cc), top: B:77:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01a3 A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:6:0x0016, B:61:0x015a, B:63:0x015e, B:65:0x0190, B:70:0x01b3, B:66:0x0199, B:68:0x01a3, B:69:0x01ab, B:74:0x01c9, B:7:0x001b, B:8:0x0021, B:9:0x0027, B:10:0x002d, B:17:0x003d, B:18:0x004b, B:20:0x0052, B:26:0x0071, B:32:0x0090, B:38:0x00ae, B:44:0x00cc), top: B:77:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01c9 A[Catch: all -> 0x0033, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0033, blocks: (B:6:0x0016, B:61:0x015a, B:63:0x015e, B:65:0x0190, B:70:0x01b3, B:66:0x0199, B:68:0x01a3, B:69:0x01ab, B:74:0x01c9, B:7:0x001b, B:8:0x0021, B:9:0x0027, B:10:0x002d, B:17:0x003d, B:18:0x004b, B:20:0x0052, B:26:0x0071, B:32:0x0090, B:38:0x00ae, B:44:0x00cc), top: B:77:0x000b }] */
    public final Object invokeSuspend(Object $result) throws Exception {
        Exception e;
        Exception e2;
        String message;
        String string;
        String token;
        String strLoadApiKey;
        $result = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            switch (WhenMappings.$EnumSwitchMapping$0[this.$instance.getProviderType().ordinal()]) {
                                case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                                    KimiOAuthManager.Companion companion = KimiOAuthManager.Companion;
                                    Context context = this.$context;
                                    String id = this.$instance.getId();
                                    ProviderRepository providerRepository = this.$providerRepository;
                                    final MutableState<KimiDeviceFlow.DeviceAuthorization> mutableState = this.$kimiDeviceAuth$delegate;
                                    this.label = 1;
                                    Object objLogin = companion.login(context, id, providerRepository, new Function1() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$OAuthCredentialBlock$startSignIn$1$$ExternalSyntheticLambda0
                                        public final Object invoke(Object obj) {
                                            return ProviderDetailScreenKt$OAuthCredentialBlock$startSignIn$1.invokeSuspend$lambda$0(mutableState, (KimiDeviceFlow.DeviceAuthorization) obj);
                                        }
                                    }, (Continuation) this);
                                    if (objLogin == $result) {
                                        return $result;
                                    }
                                    $result = objLogin;
                                    this.$kimiDeviceAuth$delegate.setValue(null);
                                    token = (String) $result;
                                    if (token != null) {
                                        MutableState<String> mutableState2 = this.$displayedKey$delegate;
                                        strLoadApiKey = this.$providerRepository.loadApiKey(this.$instance.getId());
                                        if (strLoadApiKey != null) {
                                            token = strLoadApiKey;
                                        }
                                        mutableState2.setValue(token);
                                        ProviderDetailScreenKt.OAuthCredentialBlock$lambda$116(this.$needsReauth$delegate, false);
                                        AppLogger.INSTANCE.info("ProviderDetail", "OAuth signed in for " + this.$instance.getId());
                                        this.$providerRepository.triggerAsyncModelReconcile(this.$instance.getId(), true);
                                        break;
                                    }
                                    ProviderDetailScreenKt.OAuthCredentialBlock$lambda$100(this.$isAuthenticating$delegate, false);
                                    this.$kimiDeviceAuth$delegate.setValue(null);
                                    OAuthForegroundGate.INSTANCE.end();
                                    return Unit.INSTANCE;
                                case 2:
                                    this.label = 2;
                                    Object objLogin2 = ClaudeOAuthManager.Companion.login(this.$context, this.$instance.getId(), this.$providerRepository, (Continuation) this);
                                    if (objLogin2 == $result) {
                                        return $result;
                                    }
                                    $result = objLogin2;
                                    token = (String) $result;
                                    if (token != null) {
                                        MutableState<String> mutableState3 = this.$displayedKey$delegate;
                                        strLoadApiKey = this.$providerRepository.loadApiKey(this.$instance.getId());
                                        if (strLoadApiKey != null) {
                                            token = strLoadApiKey;
                                        }
                                        mutableState3.setValue(token);
                                        ProviderDetailScreenKt.OAuthCredentialBlock$lambda$116(this.$needsReauth$delegate, false);
                                        AppLogger.INSTANCE.info("ProviderDetail", "OAuth signed in for " + this.$instance.getId());
                                        this.$providerRepository.triggerAsyncModelReconcile(this.$instance.getId(), true);
                                        break;
                                    }
                                    ProviderDetailScreenKt.OAuthCredentialBlock$lambda$100(this.$isAuthenticating$delegate, false);
                                    this.$kimiDeviceAuth$delegate.setValue(null);
                                    OAuthForegroundGate.INSTANCE.end();
                                    return Unit.INSTANCE;
                                case LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD /* 3 */:
                                    this.label = 3;
                                    Object objLogin3 = OpenAIOAuthManager.Companion.login(this.$context, this.$instance.getId(), this.$providerRepository, (Continuation) this);
                                    if (objLogin3 == $result) {
                                        return $result;
                                    }
                                    $result = objLogin3;
                                    token = (String) $result;
                                    if (token != null) {
                                        MutableState<String> mutableState4 = this.$displayedKey$delegate;
                                        strLoadApiKey = this.$providerRepository.loadApiKey(this.$instance.getId());
                                        if (strLoadApiKey != null) {
                                            token = strLoadApiKey;
                                        }
                                        mutableState4.setValue(token);
                                        ProviderDetailScreenKt.OAuthCredentialBlock$lambda$116(this.$needsReauth$delegate, false);
                                        AppLogger.INSTANCE.info("ProviderDetail", "OAuth signed in for " + this.$instance.getId());
                                        this.$providerRepository.triggerAsyncModelReconcile(this.$instance.getId(), true);
                                        break;
                                    }
                                    ProviderDetailScreenKt.OAuthCredentialBlock$lambda$100(this.$isAuthenticating$delegate, false);
                                    this.$kimiDeviceAuth$delegate.setValue(null);
                                    OAuthForegroundGate.INSTANCE.end();
                                    return Unit.INSTANCE;
                                case 4:
                                    this.label = 4;
                                    Object objLogin4 = OpenRouterOAuthManager.INSTANCE.login(this.$context, this.$instance.getId(), this.$providerRepository, (Continuation) this);
                                    if (objLogin4 == $result) {
                                        return $result;
                                    }
                                    $result = objLogin4;
                                    token = (String) $result;
                                    if (token != null) {
                                        MutableState<String> mutableState5 = this.$displayedKey$delegate;
                                        strLoadApiKey = this.$providerRepository.loadApiKey(this.$instance.getId());
                                        if (strLoadApiKey != null) {
                                            token = strLoadApiKey;
                                        }
                                        mutableState5.setValue(token);
                                        ProviderDetailScreenKt.OAuthCredentialBlock$lambda$116(this.$needsReauth$delegate, false);
                                        AppLogger.INSTANCE.info("ProviderDetail", "OAuth signed in for " + this.$instance.getId());
                                        this.$providerRepository.triggerAsyncModelReconcile(this.$instance.getId(), true);
                                        break;
                                    }
                                    ProviderDetailScreenKt.OAuthCredentialBlock$lambda$100(this.$isAuthenticating$delegate, false);
                                    this.$kimiDeviceAuth$delegate.setValue(null);
                                    OAuthForegroundGate.INSTANCE.end();
                                    return Unit.INSTANCE;
                                case 5:
                                    this.label = 5;
                                    Object objLogin5 = XAIOAuthManager.Companion.login(this.$context, this.$instance.getId(), this.$providerRepository, (Continuation) this);
                                    if (objLogin5 == $result) {
                                        return $result;
                                    }
                                    $result = objLogin5;
                                    token = (String) $result;
                                    if (token != null) {
                                        MutableState<String> mutableState6 = this.$displayedKey$delegate;
                                        strLoadApiKey = this.$providerRepository.loadApiKey(this.$instance.getId());
                                        if (strLoadApiKey != null) {
                                            token = strLoadApiKey;
                                        }
                                        mutableState6.setValue(token);
                                        ProviderDetailScreenKt.OAuthCredentialBlock$lambda$116(this.$needsReauth$delegate, false);
                                        AppLogger.INSTANCE.info("ProviderDetail", "OAuth signed in for " + this.$instance.getId());
                                        this.$providerRepository.triggerAsyncModelReconcile(this.$instance.getId(), true);
                                        break;
                                    }
                                    ProviderDetailScreenKt.OAuthCredentialBlock$lambda$100(this.$isAuthenticating$delegate, false);
                                    this.$kimiDeviceAuth$delegate.setValue(null);
                                    OAuthForegroundGate.INSTANCE.end();
                                    return Unit.INSTANCE;
                                default:
                                    $result = $result;
                                    token = null;
                                    if (token != null) {
                                        MutableState<String> mutableState7 = this.$displayedKey$delegate;
                                        strLoadApiKey = this.$providerRepository.loadApiKey(this.$instance.getId());
                                        if (strLoadApiKey != null) {
                                            token = strLoadApiKey;
                                        }
                                        mutableState7.setValue(token);
                                        ProviderDetailScreenKt.OAuthCredentialBlock$lambda$116(this.$needsReauth$delegate, false);
                                        AppLogger.INSTANCE.info("ProviderDetail", "OAuth signed in for " + this.$instance.getId());
                                        this.$providerRepository.triggerAsyncModelReconcile(this.$instance.getId(), true);
                                        break;
                                    }
                                    ProviderDetailScreenKt.OAuthCredentialBlock$lambda$100(this.$isAuthenticating$delegate, false);
                                    this.$kimiDeviceAuth$delegate.setValue(null);
                                    OAuthForegroundGate.INSTANCE.end();
                                    return Unit.INSTANCE;
                            }
                        case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                            ResultKt.throwOnFailure($result);
                            this.$kimiDeviceAuth$delegate.setValue(null);
                            token = (String) $result;
                            if (token != null) {
                                MutableState<String> mutableState8 = this.$displayedKey$delegate;
                                strLoadApiKey = this.$providerRepository.loadApiKey(this.$instance.getId());
                                if (strLoadApiKey != null) {
                                    token = strLoadApiKey;
                                }
                                mutableState8.setValue(token);
                                ProviderDetailScreenKt.OAuthCredentialBlock$lambda$116(this.$needsReauth$delegate, false);
                                AppLogger.INSTANCE.info("ProviderDetail", "OAuth signed in for " + this.$instance.getId());
                                this.$providerRepository.triggerAsyncModelReconcile(this.$instance.getId(), true);
                                break;
                            }
                            ProviderDetailScreenKt.OAuthCredentialBlock$lambda$100(this.$isAuthenticating$delegate, false);
                            this.$kimiDeviceAuth$delegate.setValue(null);
                            OAuthForegroundGate.INSTANCE.end();
                            return Unit.INSTANCE;
                        case 2:
                            ResultKt.throwOnFailure($result);
                            token = (String) $result;
                            if (token != null) {
                                MutableState<String> mutableState9 = this.$displayedKey$delegate;
                                strLoadApiKey = this.$providerRepository.loadApiKey(this.$instance.getId());
                                if (strLoadApiKey != null) {
                                    token = strLoadApiKey;
                                }
                                mutableState9.setValue(token);
                                ProviderDetailScreenKt.OAuthCredentialBlock$lambda$116(this.$needsReauth$delegate, false);
                                AppLogger.INSTANCE.info("ProviderDetail", "OAuth signed in for " + this.$instance.getId());
                                this.$providerRepository.triggerAsyncModelReconcile(this.$instance.getId(), true);
                                break;
                            }
                            ProviderDetailScreenKt.OAuthCredentialBlock$lambda$100(this.$isAuthenticating$delegate, false);
                            this.$kimiDeviceAuth$delegate.setValue(null);
                            OAuthForegroundGate.INSTANCE.end();
                            return Unit.INSTANCE;
                        case LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD /* 3 */:
                            ResultKt.throwOnFailure($result);
                            token = (String) $result;
                            if (token != null) {
                                MutableState<String> mutableState10 = this.$displayedKey$delegate;
                                strLoadApiKey = this.$providerRepository.loadApiKey(this.$instance.getId());
                                if (strLoadApiKey != null) {
                                    token = strLoadApiKey;
                                }
                                mutableState10.setValue(token);
                                ProviderDetailScreenKt.OAuthCredentialBlock$lambda$116(this.$needsReauth$delegate, false);
                                AppLogger.INSTANCE.info("ProviderDetail", "OAuth signed in for " + this.$instance.getId());
                                this.$providerRepository.triggerAsyncModelReconcile(this.$instance.getId(), true);
                                break;
                            }
                            ProviderDetailScreenKt.OAuthCredentialBlock$lambda$100(this.$isAuthenticating$delegate, false);
                            this.$kimiDeviceAuth$delegate.setValue(null);
                            OAuthForegroundGate.INSTANCE.end();
                            return Unit.INSTANCE;
                        case 4:
                            ResultKt.throwOnFailure($result);
                            token = (String) $result;
                            if (token != null) {
                                MutableState<String> mutableState11 = this.$displayedKey$delegate;
                                strLoadApiKey = this.$providerRepository.loadApiKey(this.$instance.getId());
                                if (strLoadApiKey != null) {
                                    token = strLoadApiKey;
                                }
                                mutableState11.setValue(token);
                                ProviderDetailScreenKt.OAuthCredentialBlock$lambda$116(this.$needsReauth$delegate, false);
                                AppLogger.INSTANCE.info("ProviderDetail", "OAuth signed in for " + this.$instance.getId());
                                this.$providerRepository.triggerAsyncModelReconcile(this.$instance.getId(), true);
                                break;
                            }
                            ProviderDetailScreenKt.OAuthCredentialBlock$lambda$100(this.$isAuthenticating$delegate, false);
                            this.$kimiDeviceAuth$delegate.setValue(null);
                            OAuthForegroundGate.INSTANCE.end();
                            return Unit.INSTANCE;
                        case 5:
                            ResultKt.throwOnFailure($result);
                            token = (String) $result;
                            if (token != null) {
                                MutableState<String> mutableState12 = this.$displayedKey$delegate;
                                strLoadApiKey = this.$providerRepository.loadApiKey(this.$instance.getId());
                                if (strLoadApiKey != null) {
                                    token = strLoadApiKey;
                                }
                                mutableState12.setValue(token);
                                ProviderDetailScreenKt.OAuthCredentialBlock$lambda$116(this.$needsReauth$delegate, false);
                                AppLogger.INSTANCE.info("ProviderDetail", "OAuth signed in for " + this.$instance.getId());
                                this.$providerRepository.triggerAsyncModelReconcile(this.$instance.getId(), true);
                                break;
                            }
                            ProviderDetailScreenKt.OAuthCredentialBlock$lambda$100(this.$isAuthenticating$delegate, false);
                            this.$kimiDeviceAuth$delegate.setValue(null);
                            OAuthForegroundGate.INSTANCE.end();
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th) {
                    e = th;
                    ProviderDetailScreenKt.OAuthCredentialBlock$lambda$100(this.$isAuthenticating$delegate, false);
                    this.$kimiDeviceAuth$delegate.setValue(null);
                    OAuthForegroundGate.INSTANCE.end();
                    throw e;
                }
            } catch (Exception e3) {
                e2 = e3;
                if (!(e2 instanceof CancellationException)) {
                    throw e2;
                }
                AppLogger.INSTANCE.warning("ProviderDetail", "OAuth sign-in failed for " + this.$instance.getId() + ": " + e2.getMessage());
                MutableState<String> mutableState13 = this.$authError$delegate;
                if (e2 instanceof OAuthNetworkUnreachableException) {
                    string = this.$context.getString(R.string.add_provider_oauth_network_unreachable);
                } else {
                    Context context2 = this.$context;
                    int i = R.string.oauth_sign_in_failed;
                    message = e2.getMessage();
                    if (message == null) {
                        message = e2.getClass().getSimpleName();
                    }
                    string = context2.getString(i, message);
                }
                mutableState13.setValue(string);
                ProviderDetailScreenKt.OAuthCredentialBlock$lambda$100(this.$isAuthenticating$delegate, false);
                this.$kimiDeviceAuth$delegate.setValue(null);
                OAuthForegroundGate.INSTANCE.end();
            }
        } catch (Exception e4) {
            Object obj = $result;
            e2 = e4;
            $result = obj;
            if (!(e2 instanceof CancellationException)) {
                throw e2;
            }
            AppLogger.INSTANCE.warning("ProviderDetail", "OAuth sign-in failed for " + this.$instance.getId() + ": " + e2.getMessage());
            MutableState<String> mutableState14 = this.$authError$delegate;
            if (e2 instanceof OAuthNetworkUnreachableException) {
                string = this.$context.getString(R.string.add_provider_oauth_network_unreachable);
            } else {
                Context context3 = this.$context;
                int i2 = R.string.oauth_sign_in_failed;
                message = e2.getMessage();
                if (message == null) {
                    message = e2.getClass().getSimpleName();
                }
                string = context3.getString(i2, message);
            }
            mutableState14.setValue(string);
            ProviderDetailScreenKt.OAuthCredentialBlock$lambda$100(this.$isAuthenticating$delegate, false);
            this.$kimiDeviceAuth$delegate.setValue(null);
            OAuthForegroundGate.INSTANCE.end();
        } catch (Throwable th2) {
            e = th2;
            ProviderDetailScreenKt.OAuthCredentialBlock$lambda$100(this.$isAuthenticating$delegate, false);
            this.$kimiDeviceAuth$delegate.setValue(null);
            OAuthForegroundGate.INSTANCE.end();
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(MutableState $kimiDeviceAuth$delegate, KimiDeviceFlow.DeviceAuthorization auth) {
        $kimiDeviceAuth$delegate.setValue(auth);
        return Unit.INSTANCE;
    }
}
