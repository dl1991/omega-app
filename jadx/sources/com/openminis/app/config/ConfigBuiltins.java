package com.openminis.app.config;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.omegabot.core.OmegaControl;
import com.openminis.app.agent.SoulBodyLimitCheck;
import com.openminis.app.agent.SoulFile;
import com.openminis.app.agent.SoulIcon;
import com.openminis.app.agent.SoulMDParser;
import com.openminis.app.agent.SoulMetadata;
import com.openminis.app.agent.SoulStore;
import com.openminis.app.agent.SystemPromptBuilder;
import com.openminis.app.agent.userask.UserAskSettingsSpec;
import com.openminis.app.config.collections.EnvVarsCollection;
import com.openminis.app.config.collections.GroupsCollection;
import com.openminis.app.config.collections.ModelsCollection;
import com.openminis.app.config.collections.ProvidersCollection;
import com.openminis.app.config.collections.ProxiesCollection;
import com.openminis.app.config.collections.SubAgentsCollection;
import com.openminis.app.config.collections.ThinkingRulesCollection;
import com.openminis.app.config.fields.ClosureField;
import com.openminis.app.config.fields.ContainerDnsFields;
import com.openminis.app.config.fields.NetworkConfigFields;
import com.openminis.app.config.fields.PrefsBoolField;
import com.openminis.app.config.fields.PrefsIntCodedEnumField;
import com.openminis.app.config.fields.PrefsIntField;
import com.openminis.app.config.fields.PrefsStringField;
import com.openminis.app.config.fields.ReadOnlyField;
import com.openminis.app.config.readable.ConfigReadable;
import com.openminis.app.config.readable.ConfigReadableRenderer;
import com.openminis.app.config.readable.ConfigReadableStrings;
import com.openminis.app.config.readable.ConfigRefKind;
import com.openminis.app.config.readable.ConfigRefResolver;
import com.openminis.app.config.readable.ConfigValueFormatter;
import com.openminis.app.config.readable.NumberUnit;
import com.openminis.app.config.readable.ProviderRepositoryNames;
import com.openminis.app.config.readable.ReadableArg;
import com.openminis.app.config.readable.ReadableThinkingLabels;
import com.openminis.app.data.DeviceIdentity;
import com.openminis.app.data.EnvVarPrivacyStore;
import com.openminis.app.data.FastModePrefs;
import com.openminis.app.data.SpeedTier;
import com.openminis.app.data.UpdateAutoChecker;
import com.openminis.app.data.UpdatePolicy;
import com.openminis.app.data.UpdateStateStore;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.repository.EnvVarRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.i18n.LocaleWrap;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.sandbox.RootfsManager;
import com.openminis.app.scheduled.ScheduledTaskStore;
import com.openminis.app.service.DynamicIslandSupport;
import com.openminis.app.speech.VoiceOutputState;
import com.openminis.app.tools.AgentToolSwitch;
import com.openminis.app.ui.chat.ChatViewModelStore;
import com.openminis.app.ui.sandbox.FileBrowserViewModel;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigBuiltins.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J \u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0018\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010 \u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J \u0010!\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$H\u0002J\u0012\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020\u0013H\u0002J\u0012\u0010'\u001a\u00020\u00132\b\u0010(\u001a\u0004\u0018\u00010\u0013H\u0002J\u0018\u0010)\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010*\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J0\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0013H\u0002J\u0018\u00103\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u00104\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J(\u00105\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0018\u00106\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u000bH\u0002J\u0018\u00108\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\t2\u0006\u00109\u001a\u00020\u0013H\u0002J\u0018\u0010:\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/openminis/app/config/ConfigBuiltins;", "", "<init>", "()V", "registerInto", "", "r", "Lcom/openminis/app/config/ConfigRegistry;", "context", "Landroid/content/Context;", "providerRepo", "Lcom/openminis/app/data/repository/ProviderRepository;", "envVarRepo", "Lcom/openminis/app/data/repository/EnvVarRepository;", "chatRepo", "Lcom/openminis/app/data/repository/ChatRepository;", "installReadable", "fontScaleLabels", "", "", "languagePhrase", "Lcom/openminis/app/config/readable/ReadableArg;", "v", "Lcom/openminis/app/config/ConfigValue;", "registerNetwork", "registerAgentTools", "registerSpeech", "registerScheduled", "registerUpdates", "registerFiles", "registerBackup", "registerMemory", "registerSelfMeta", "registerSession", "thinkingLevelToToken", "level", "Lcom/openminis/app/data/model/ThinkingLevel;", "thinkingLevelFromToken", "token", "formatBinding", "bindingJson", "registerAppearance", "registerChat", "fontScaleField", "Lcom/openminis/app/config/ConfigField;", "path", "displayName", "description", "prefs", "Landroid/content/SharedPreferences;", "key", "registerBackground", "registerLogs", "registerProviderCollections", "registerDefaults", "repo", "resolveSoulIconImage", "raw", "registerSoul", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
public final class ConfigBuiltins {
    public static final ConfigBuiltins INSTANCE = new ConfigBuiltins();
    private static final Map<String, String> fontScaleLabels = MapsKt.mapOf(new Pair[]{TuplesKt.to("xSmall", "Extra small"), TuplesKt.to("small", "Small"), TuplesKt.to("default", "Default"), TuplesKt.to("medium", "Medium"), TuplesKt.to("large", "Large"), TuplesKt.to("extraLarge", "Extra large")});
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ConfigBuiltins.kt */
    @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ThinkingLevel.values().length];
            try {
                iArr[ThinkingLevel.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ThinkingLevel.LOW.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ThinkingLevel.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ThinkingLevel.HIGH.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ThinkingLevel.XHIGH.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ThinkingLevel.MAX.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[ThinkingLevel.ULTRA.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SoulIcon.Rejection.values().length];
            try {
                iArr2[SoulIcon.Rejection.TOO_LARGE.ordinal()] = 1;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[SoulIcon.Rejection.UNREADABLE.ordinal()] = 2;
            } catch (NoSuchFieldError e9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private ConfigBuiltins() {
    }

    public final void registerInto(ConfigRegistry r, Context context, ProviderRepository providerRepo, EnvVarRepository envVarRepo, ChatRepository chatRepo) {
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(providerRepo, "providerRepo");
        Intrinsics.checkNotNullParameter(envVarRepo, "envVarRepo");
        Intrinsics.checkNotNullParameter(chatRepo, "chatRepo");
        installReadable(context, providerRepo);
        registerSelfMeta(r);
        registerSession(r, providerRepo, chatRepo);
        registerAppearance(r, context);
        registerChat(r, context);
        registerBackground(r, context);
        registerLogs(r, context);
        registerProviderCollections(r, context, providerRepo, envVarRepo);
        registerDefaults(r, providerRepo);
        registerSoul(r, context);
        registerMemory(r, context);
        registerNetwork(r, context, envVarRepo);
        registerAgentTools(r, context);
        registerSpeech(r, context);
        registerScheduled(r, context);
        registerUpdates(r, context);
        registerBackup(r, context);
        registerFiles(r, context);
    }

    private final void installReadable(Context context, ProviderRepository providerRepo) {
        final Context app = context.getApplicationContext();
        ConfigRefResolver.INSTANCE.setNames(new ProviderRepositoryNames(providerRepo));
        ConfigReadableRenderer.INSTANCE.setLocalizerFactory(new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda7
            public final Object invoke() {
                return ConfigBuiltins.installReadable$lambda$1(app);
            }
        });
        ConfigReadableRenderer.INSTANCE.setCurrentLocale(new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda8
            public final Object invoke() {
                return ConfigBuiltins.installReadable$lambda$2(app);
            }
        });
        ConfigReadableRenderer.INSTANCE.setCurrentLanguage(new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda9
            public final Object invoke() {
                return ConfigBuiltins.installReadable$lambda$3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1 installReadable$lambda$1(Context $app) {
        LocaleWrap localeWrap = LocaleWrap.INSTANCE;
        Intrinsics.checkNotNull($app);
        final Context ctx = localeWrap.wrap($app);
        Function1 lookup = new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return ConfigBuiltins.installReadable$lambda$1$lambda$0(ctx, (String) obj);
            }
        };
        return lookup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String installReadable$lambda$1$lambda$0(Context $ctx, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ConfigReadableStrings.INSTANCE.lookup($ctx, key);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Locale installReadable$lambda$2(Context $app) {
        LocaleWrap localeWrap = LocaleWrap.INSTANCE;
        Intrinsics.checkNotNull($app);
        Locale locale = localeWrap.wrap($app).getResources().getConfiguration().getLocales().get(0);
        if (locale != null) {
            return locale;
        }
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        return locale2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String installReadable$lambda$3() {
        return ((Locale) ConfigReadableRenderer.INSTANCE.getCurrentLocale().invoke()).toLanguageTag();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReadableArg languagePhrase(ConfigValue v) {
        String code;
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (code = str.getValue()) == null) {
            return ConfigReadableRenderer.INSTANCE.genericPhrase(v);
        }
        if (code.length() == 0) {
            return new ReadableArg.Key("System");
        }
        String name = Locale.forLanguageTag(StringsKt.replace$default(code, '_', '-', false, 4, (Object) null)).getDisplayName((Locale) ConfigReadableRenderer.INSTANCE.getCurrentLocale().invoke());
        String str2 = name;
        if (StringsKt.isBlank(str2)) {
            str2 = code;
        }
        Intrinsics.checkNotNullExpressionValue(str2, "ifBlank(...)");
        return new ReadableArg.Text(str2);
    }

    private final void registerNetwork(ConfigRegistry r, final Context context, EnvVarRepository envVarRepo) {
        Iterable fields = ContainerDnsFields.INSTANCE.build(new ContainerDns.PrefsStore(context), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda6
            public final Object invoke() {
                return ConfigBuiltins.registerNetwork$lambda$6(context);
            }
        });
        Iterable $this$forEach$iv = fields;
        for (Object element$iv : $this$forEach$iv) {
            ConfigField it = (ConfigField) element$iv;
            r.register(it);
        }
        Iterable $this$forEach$iv2 = NetworkConfigFields.INSTANCE.build(envVarRepo);
        for (Object element$iv2 : $this$forEach$iv2) {
            ConfigField it2 = (ConfigField) element$iv2;
            r.register(it2);
        }
        r.register((ConfigCollection) new ProxiesCollection(envVarRepo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerNetwork$lambda$6(Context $context) {
        ConfigBuiltins configBuiltins = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            RootfsManager.Companion.getInstance($context).refreshDns();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    private final void registerAgentTools(ConfigRegistry r, Context context) {
        UserAskSettingsSpec userAskSettingsSpec = UserAskSettingsSpec.INSTANCE;
        SharedPreferences prefs = context.getSharedPreferences("agent_settings", 0);
        Intrinsics.checkNotNull(prefs);
        r.register((ConfigField) new PrefsBoolField("agentTools.userAsk.enabled", "User interaction tool (user_ask)", "Whether the assistant may ask you structured questions (choices, or a confirmation before a risky action) on an in-chat card. Never offered to sub agents. In a run you are not watching, the card stays open and your answer is sent as your next message. When off, the tool is removed.", prefs, "agent.tools.userAsk.enabled", true, (ConfigRisk) null, 64, (DefaultConstructorMarker) null));
        r.register((ConfigField) new PrefsIntField("agentTools.userAsk.timeoutMinutes", "Question timeout (minutes)", "Minutes the assistant waits for an answer. After that the question is returned to the assistant as timed out - nothing is applied, approved or cancelled on your behalf. 0 = wait indefinitely. Default 5.", prefs, "agent.tools.userAsk.timeoutMinutes", 5, 0, 1440, (ConfigRisk) null, (NumberUnit) null, "Wait indefinitely", 768, (DefaultConstructorMarker) null));
        r.register((ConfigField) new PrefsBoolField("agentTools.userAsk.notifyInBackground", "Notify about questions in the background", "Post a notification when the assistant asks while Omega is in the background. The question can be answered from the notification.", prefs, "agent.tools.userAsk.notifyInBackground", true, (ConfigRisk) null, 64, (DefaultConstructorMarker) null));
    }

    private final void registerSpeech(ConfigRegistry r, final Context context) {
        final VoiceOutputState state = VoiceOutputState.INSTANCE;
        r.register((ConfigField) new ClosureField("speech.volume", "Speech volume", "Read-aloud volume, 0.0 (mute) to 2.0 (200%); 1.0 (default) is the system media volume as is. Applied to both the system voice and provider TTS; above 1.0 a limiter-backed loudness boost makes quiet voices louder.", new ConfigSchema.Double(Double.valueOf(0.0d), Double.valueOf(2.0d)), (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.Number((NumberUnit) null, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda10
            public final Object invoke() {
                return ConfigBuiltins.registerSpeech$lambda$9(state, context);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda12
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerSpeech$lambda$10(state, context, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerSpeech$lambda$9(VoiceOutputState $state, Context $context) {
        $state.init($context);
        return new ConfigValue.Double(Math.round(((Number) $state.getVolume().getValue()).doubleValue() * 100.0d) / 100.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerSpeech$lambda$10(VoiceOutputState $state, Context $context, ConfigValue v) throws ConfigError.TypeMismatch {
        double d;
        Intrinsics.checkNotNullParameter(v, "v");
        if (v instanceof ConfigValue.Double) {
            d = ((ConfigValue.Double) v).getValue();
        } else {
            if (!(v instanceof ConfigValue.Int)) {
                throw new ConfigError.TypeMismatch("double");
            }
            d = ((ConfigValue.Int) v).getValue();
        }
        $state.init($context);
        VoiceOutputState.setVolume$default($state, (float) d, false, 2, (Object) null);
        return Unit.INSTANCE;
    }

    private final void registerScheduled(ConfigRegistry r, Context context) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        final ScheduledTaskStore store = new ScheduledTaskStore(applicationContext);
        r.register((ConfigField) new ClosureField("scheduled.showHomeBadge", "Show scheduled task count on Home", "Whether the clock icon on the home screen shows the number of enabled scheduled tasks. Default true. It only hides the count; tasks keep running. Tasks themselves are managed with the omega-scheduled command, not here.", ConfigSchema.Bool.INSTANCE, (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.Bool((String) null, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda50
            public final Object invoke() {
                return ConfigBuiltins.registerScheduled$lambda$11(store);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda51
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerScheduled$lambda$12(store, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerScheduled$lambda$11(ScheduledTaskStore $store) {
        return new ConfigValue.Bool($store.showHomeBadge());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerScheduled$lambda$12(ScheduledTaskStore $store, ConfigValue v) throws ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Bool bool = v instanceof ConfigValue.Bool ? (ConfigValue.Bool) v : null;
        if (bool == null) {
            throw new ConfigError.TypeMismatch("bool");
        }
        boolean b = bool.getValue();
        $store.setShowHomeBadge(b);
        return Unit.INSTANCE;
    }

    private final void registerUpdates(ConfigRegistry r, Context context) {
        final Context app = context.getApplicationContext();
        final UpdateStateStore store = UpdateStateStore.INSTANCE;
        final Iterable entries = UpdatePolicy.Channel.getEntries();
        Iterable $this$map$iv = entries;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            UpdatePolicy.Channel it = (UpdatePolicy.Channel) item$iv$iv;
            destination$iv$iv.add(it.getId());
        }
        r.register((ConfigField) new ClosureField("updates.channel", "Update channel", "Which releases the in-app updater offers: stable (tested releases, recommended) or beta (earlier builds with new features; may be less stable). Switching back to stable keeps the installed beta until a newer stable release exists. Changing it only changes what is OFFERED - installing an update is always the user's own tap.", new ConfigSchema.StrEnum((List) destination$iv$iv), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.EnumLabels(MapsKt.mapOf(new Pair[]{TuplesKt.to("stable", "Stable"), TuplesKt.to("beta", "Beta")})), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda2
            public final Object invoke() {
                return ConfigBuiltins.registerUpdates$lambda$14(store, app);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerUpdates$lambda$18(entries, store, app, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
        ClosureField autoCheck = new ClosureField("updates.autoCheck", "Check for updates automatically", "Whether Omega looks for a new version by itself when it comes to the foreground (at most once a day on stable, every 6 hours on beta). false stops those requests and hides the update badges; Check for Updates in Settings still works.", ConfigSchema.Bool.INSTANCE, (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.Bool((String) null, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda4
            public final Object invoke() {
                return ConfigBuiltins.registerUpdates$lambda$19(store, app);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerUpdates$lambda$20(store, app, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
        r.register((ConfigField) autoCheck);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerUpdates$lambda$14(UpdateStateStore $store, Context $app) {
        Intrinsics.checkNotNull($app);
        $store.init($app);
        return new ConfigValue.Str(((UpdatePolicy.Channel) $store.getChannel().getValue()).getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerUpdates$lambda$18(EnumEntries $channels, UpdateStateStore $store, Context $app, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.TypeMismatch {
        String s;
        Intrinsics.checkNotNullParameter(v, "v");
        Object obj = null;
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        Iterable $this$firstOrNull$iv = (Iterable) $channels;
        for (Object element$iv : $this$firstOrNull$iv) {
            UpdatePolicy.Channel it = (UpdatePolicy.Channel) element$iv;
            if (Intrinsics.areEqual(it.getId(), s)) {
                obj = element$iv;
                break;
            }
        }
        UpdatePolicy.Channel ch = (UpdatePolicy.Channel) obj;
        if (ch == null) {
            throw new ConfigError.InvalidValue("must be one of: " + CollectionsKt.joinToString$default((Iterable) $channels, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda46
                public final Object invoke(Object obj2) {
                    return ConfigBuiltins.registerUpdates$lambda$18$lambda$16((UpdatePolicy.Channel) obj2);
                }
            }, 30, (Object) null));
        }
        Intrinsics.checkNotNull($app);
        $store.setChannel($app, ch);
        ConfigBuiltins configBuiltins = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            UpdateAutoChecker.INSTANCE.maybeCheck($app, "channel");
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence registerUpdates$lambda$18$lambda$16(UpdatePolicy.Channel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerUpdates$lambda$19(UpdateStateStore $store, Context $app) {
        Intrinsics.checkNotNull($app);
        $store.init($app);
        return new ConfigValue.Bool(((Boolean) $store.getAutoEnabled().getValue()).booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerUpdates$lambda$20(UpdateStateStore $store, Context $app, ConfigValue v) throws ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Bool bool = v instanceof ConfigValue.Bool ? (ConfigValue.Bool) v : null;
        if (bool == null) {
            throw new ConfigError.TypeMismatch("bool");
        }
        boolean b = bool.getValue();
        Intrinsics.checkNotNull($app);
        $store.setAutoEnabled($app, b);
        return Unit.INSTANCE;
    }

    private final void registerFiles(ConfigRegistry r, Context context) {
        FileBrowserViewModel.Companion companion = FileBrowserViewModel.Companion;
        SharedPreferences sharedPreferences = context.getSharedPreferences("file_browser_prefs", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        r.register((ConfigField) new PrefsBoolField("files.showHidden", "Show Hidden Files", "Whether the in-app file browser lists dot-files and dot-folders (.git, .env, …). Default false. Only changes what the browser shows; the shell always sees them. A file browser that is already open picks it up the next time it is opened.", sharedPreferences, "file_browser_show_hidden", false, (ConfigRisk) null, 64, (DefaultConstructorMarker) null));
    }

    private final void registerBackup(ConfigRegistry r, Context context) {
        final Context app = context.getApplicationContext();
        final DeviceIdentity identity = DeviceIdentity.INSTANCE;
        r.register((ConfigField) new ClosureField("backup.deviceName", "Backup device name", "The name that leads every backup file name and is recorded in the backup, so two devices backing up into one folder can be told apart. Empty string (default) = automatic: the device's own name. At most 48 characters. Backup destinations and their credentials are not configurable here.", new ConfigSchema.Str(48, null, 2, null), (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.Text(0, "Automatic", 1, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda0
            public final Object invoke() {
                return ConfigBuiltins.registerBackup$lambda$21(identity, app);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda11
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerBackup$lambda$22(identity, app, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerBackup$lambda$21(DeviceIdentity $identity, Context $app) {
        Intrinsics.checkNotNull($app);
        String strCustomName = $identity.customName($app);
        if (strCustomName == null) {
            strCustomName = "";
        }
        return new ConfigValue.Str(strCustomName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerBackup$lambda$22(DeviceIdentity $identity, Context $app, ConfigValue v) throws ConfigError.TypeMismatch {
        String s;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        Intrinsics.checkNotNull($app);
        $identity.setCustomName($app, s);
        return Unit.INSTANCE;
    }

    private final void registerMemory(ConfigRegistry r, Context context) {
        SharedPreferences prefs = context.getSharedPreferences("minis_memory_prefs", 0);
        Intrinsics.checkNotNull(prefs);
        r.register((ConfigField) new PrefsBoolField("memory.enabled", "Memory enabled (global default)", "Default for whether NEW chat sessions start with memory on. When on, a new session auto-injects GLOBAL.md + recent daily logs into the system prompt and exposes the memory_get / memory_write tools. When off, new sessions get neither. Already-open sessions keep their own per-session setting (toggle in the session memory sheet) and are not changed by this.", prefs, "memory.global.enabled", true, (ConfigRisk) null, 64, (DefaultConstructorMarker) null));
    }

    private final void registerSelfMeta(ConfigRegistry r) {
        r.register((ConfigField) new ClosureField("permissions.minisConfig.enabled", "Allow minis-config", "Master switch. Read-only here — toggle via Settings → Permissions.", ConfigSchema.Bool.INSTANCE, ConfigAccess.READONLY, ConfigRisk.DESTRUCTIVE, false, ConfigReadable.Companion.getNotWritable(), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda43
            public final Object invoke() {
                return ConfigBuiltins.registerSelfMeta$lambda$23();
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda45
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerSelfMeta$lambda$24((ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3072, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerSelfMeta$lambda$23() {
        return new ConfigValue.Bool(MinisConfigPermissionStore.INSTANCE.isEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerSelfMeta$lambda$24(ConfigValue configValue) throws ConfigError.PermissionDenied {
        Intrinsics.checkNotNullParameter(configValue, "<unused var>");
        throw new ConfigError.PermissionDenied("Master switch — toggle via Settings → Permissions only");
    }

    private final void registerSession(ConfigRegistry r, final ProviderRepository providerRepo, final ChatRepository chatRepo) {
        r.register((ConfigField) new ClosureField("session.thinkingLevel", "Thinking level (current session)", "off / low / medium / high / xhigh. Applied to the active chat.", new ConfigSchema.StrEnum(CollectionsKt.listOf(new String[]{"off", "low", "medium", "high", "xhigh"})), (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.EnumLabels(ReadableThinkingLabels.INSTANCE.getLevels()), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda28
            public final Object invoke() {
                return ConfigBuiltins.registerSession$lambda$25(chatRepo);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda29
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerSession$lambda$26(chatRepo, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
        r.register((ConfigField) new ClosureField("session.primaryModel", "Primary model (current session)", "Set as `entry:<uuid>` or `group:<id>` (use `models` / `groups` topics to discover ids). Empty clears the binding.", new ConfigSchema.Str(200, null, 2, null), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.Ref(ConfigRefKind.ModelSource.INSTANCE, (String) null, 2, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda30
            public final Object invoke() {
                return ConfigBuiltins.registerSession$lambda$27(chatRepo);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda31
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerSession$lambda$31(providerRepo, chatRepo, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final ConfigValue registerSession$lambda$25(ChatRepository $chatRepo) throws NoWhenBranchMatchedException {
        String token;
        String sid = ChatViewModelStore.INSTANCE.getActiveSessionId();
        if (sid == null) {
            return ConfigValue.Null.INSTANCE;
        }
        ChatSessionEntity session = (ChatSessionEntity) BuildersKt.runBlocking$default((CoroutineContext) null, new ConfigBuiltins$registerSession$1$session$1($chatRepo, sid, null), 1, (Object) null);
        String raw = session != null ? session.getThinkingOverride() : null;
        if (raw == null) {
            token = "off";
        } else {
            ConfigBuiltins configBuiltins = INSTANCE;
            ThinkingLevel orNull = ThinkingLevel.Companion.parseOrNull(raw);
            if (orNull == null) {
                orNull = ThinkingLevel.OFF;
            }
            token = configBuiltins.thinkingLevelToToken(orNull);
        }
        return new ConfigValue.Str(token);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerSession$lambda$26(ChatRepository $chatRepo, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.TypeMismatch {
        String token;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (token = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        ThinkingLevel level = INSTANCE.thinkingLevelFromToken(token);
        if (level == null) {
            throw new ConfigError.InvalidValue("Unknown thinking level: " + token);
        }
        String sid = ChatViewModelStore.INSTANCE.getActiveSessionId();
        if (sid == null) {
            throw new ConfigError.InvalidValue("No active session — open a chat first");
        }
        BuildersKt.runBlocking$default((CoroutineContext) null, new ConfigBuiltins$registerSession$2$1($chatRepo, sid, level, null), 1, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerSession$lambda$27(ChatRepository $chatRepo) {
        String sid = ChatViewModelStore.INSTANCE.getActiveSessionId();
        if (sid == null) {
            return new ConfigValue.Str("");
        }
        ChatSessionEntity session = (ChatSessionEntity) BuildersKt.runBlocking$default((CoroutineContext) null, new ConfigBuiltins$registerSession$3$session$1($chatRepo, sid, null), 1, (Object) null);
        return new ConfigValue.Str(INSTANCE.formatBinding(session != null ? session.getModelBinding() : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerSession$lambda$31(ProviderRepository $providerRepo, ChatRepository $chatRepo, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.TypeMismatch {
        String s;
        Object next;
        Object next2;
        Pair pair;
        ModelEntry it;
        ModelGroup it2;
        Object next3;
        ModelEntry it3;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        String sid = ChatViewModelStore.INSTANCE.getActiveSessionId();
        if (sid == null) {
            throw new ConfigError.InvalidValue("No active session — open a chat first");
        }
        if (s.length() == 0) {
            BuildersKt.runBlocking$default((CoroutineContext) null, new ConfigBuiltins$registerSession$4$1($chatRepo, sid, null), 1, (Object) null);
            return Unit.INSTANCE;
        }
        ProviderConfig cfg = (ProviderConfig) $providerRepo.getConfig().getValue();
        if (StringsKt.startsWith$default(s, "entry:", false, 2, (Object) null)) {
            String uuid = StringsKt.removePrefix(s, "entry:");
            if (uuid.length() == 0) {
                throw new ConfigError.InvalidValue("entry uuid is empty");
            }
            Iterator it4 = cfg.getModelEntries().iterator();
            do {
                if (!it4.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it4.next();
                it3 = (ModelEntry) next3;
            } while (!Intrinsics.areEqual(it3.getId(), uuid));
            ModelEntry entry = (ModelEntry) next3;
            if (entry == null) {
                throw new ConfigError.InvalidValue("Unknown model entry uuid: " + uuid);
            }
            pair = TuplesKt.to("{\"type\":\"entry\",\"entryId\":\"" + uuid + "\"}", entry.getBaseModel().getId());
        } else if (StringsKt.startsWith$default(s, "group:", false, 2, (Object) null)) {
            String gid = StringsKt.removePrefix(s, "group:");
            if (gid.length() == 0) {
                throw new ConfigError.InvalidValue("group id is empty");
            }
            Iterator it5 = cfg.getModelGroups().iterator();
            do {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
                it2 = (ModelGroup) next;
            } while (!Intrinsics.areEqual(it2.getId(), gid));
            ModelGroup group = (ModelGroup) next;
            if (group == null) {
                throw new ConfigError.InvalidValue("Unknown group id: " + gid);
            }
            String firstEntryId = (String) CollectionsKt.firstOrNull(group.getMemberEntryIds());
            if (firstEntryId == null) {
                throw new ConfigError.InvalidValue("Group " + gid + " has no member entries");
            }
            Iterator it6 = cfg.getModelEntries().iterator();
            do {
                if (!it6.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it6.next();
                it = (ModelEntry) next2;
            } while (!Intrinsics.areEqual(it.getId(), firstEntryId));
            ModelEntry firstEntry = (ModelEntry) next2;
            if (firstEntry == null) {
                throw new ConfigError.InvalidValue("Group " + gid + " references missing entry " + firstEntryId);
            }
            pair = TuplesKt.to("{\"type\":\"group\",\"groupId\":\"" + gid + "\"}", firstEntry.getBaseModel().getId());
        } else {
            throw new ConfigError.InvalidValue("Expected `entry:<uuid>` or `group:<id>`, got '" + s + "'");
        }
        String bindingJson = (String) pair.component1();
        String modelId = (String) pair.component2();
        BuildersKt.runBlocking$default((CoroutineContext) null, new ConfigBuiltins$registerSession$4$2($chatRepo, sid, bindingJson, modelId, null), 1, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String thinkingLevelToToken(ThinkingLevel level) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                return "off";
            case OmegaControl.AUTONOMY_FULL /* 2 */:
                return "low";
            case 3:
                return "medium";
            case 4:
                return "high";
            case 5:
                return "xhigh";
            case 6:
                return "max";
            case 7:
                return "ultra";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final ThinkingLevel thinkingLevelFromToken(String token) {
        switch (token.hashCode()) {
            case -1078030475:
                if (token.equals("medium")) {
                    return ThinkingLevel.MEDIUM;
                }
                return null;
            case 107348:
                if (token.equals("low")) {
                    return ThinkingLevel.LOW;
                }
                return null;
            case 107876:
                if (token.equals("max")) {
                    return ThinkingLevel.MAX;
                }
                return null;
            case 109935:
                if (token.equals("off")) {
                    return ThinkingLevel.OFF;
                }
                return null;
            case 3202466:
                if (token.equals("high")) {
                    return ThinkingLevel.HIGH;
                }
                return null;
            case 111384492:
                if (token.equals("ultra")) {
                    return ThinkingLevel.ULTRA;
                }
                return null;
            case 114024986:
                if (token.equals("xhigh")) {
                    return ThinkingLevel.XHIGH;
                }
                return null;
            default:
                return null;
        }
    }

    private final String formatBinding(String bindingJson) {
        String str = bindingJson;
        String str2 = "";
        if (str == null || str.length() == 0) {
            return "";
        }
        try {
            JSONObject obj = new JSONObject(bindingJson);
            String strOptString = obj.optString("type");
            if (Intrinsics.areEqual(strOptString, "entry")) {
                String id = obj.optString("entryId");
                Intrinsics.checkNotNull(id);
                if (!(id.length() == 0)) {
                    str2 = "entry:" + id;
                }
            } else if (Intrinsics.areEqual(strOptString, "group")) {
                String id2 = obj.optString("groupId");
                Intrinsics.checkNotNull(id2);
                if (!(id2.length() == 0)) {
                    str2 = "group:" + id2;
                }
            }
        } catch (Exception e) {
        }
        return str2;
    }

    private final void registerAppearance(ConfigRegistry r, Context context) {
        SharedPreferences prefs = context.getSharedPreferences("appearance_prefs", 0);
        Intrinsics.checkNotNull(prefs);
        r.register((ConfigField) new PrefsIntCodedEnumField("appearance.theme", "Theme", "Light / Dark / System color scheme.", prefs, "theme_mode", CollectionsKt.listOf(new String[]{"system", "light", "dark"}), MapsKt.mapOf(new Pair[]{TuplesKt.to("system", "System"), TuplesKt.to("light", "Light"), TuplesKt.to("dark", "Dark")}), 0, (ConfigRisk) null, 256, (DefaultConstructorMarker) null));
        r.register((ConfigField) new PrefsBoolField("appearance.show_chat_title", "Show chat title pill", "Show a sticky title pill at the top of the chat while scrolling through history.", prefs, "appearance.show_chat_title", true, (ConfigRisk) null, 64, (DefaultConstructorMarker) null));
        r.register((ConfigField) new PrefsStringField("appearance.language", "App language", "BCP-47 code (zh-Hans, en, ja, …) or empty for system.", prefs, "app_language", "", 16, (String) null, (ConfigRisk) null, new ConfigReadable(new ConfigValueFormatter.Custom(new AnonymousClass1(this)), (String) null, 2, (DefaultConstructorMarker) null), 384, (DefaultConstructorMarker) null));
        r.register(fontScaleField("appearance.appFontSize", "App font size", "Base font size for the app's own UI (lists, settings, titles). The chat text has its own two settings: chat.messageFontSize and chat.inputFontSize.", prefs, "font_app_base"));
    }

    /* JADX INFO: renamed from: com.openminis.app.config.ConfigBuiltins$registerAppearance$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConfigBuiltins.kt */
    @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<ConfigValue, ReadableArg> {
        AnonymousClass1(Object obj) {
            super(1, obj, ConfigBuiltins.class, "languagePhrase", "languagePhrase(Lcom/openminis/app/config/ConfigValue;)Lcom/openminis/app/config/readable/ReadableArg;", 0);
        }

        public final ReadableArg invoke(ConfigValue p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ConfigBuiltins) this.receiver).languagePhrase(p0);
        }
    }

    private final void registerChat(ConfigRegistry r, final Context context) {
        context.getSharedPreferences("minis_settings", 0);
        SharedPreferences appearancePrefs = context.getSharedPreferences("appearance_prefs", 0);
        Intrinsics.checkNotNull(appearancePrefs);
        r.register((ConfigField) new PrefsIntCodedEnumField("chat.returnKey", "Return key behavior", "What the on-screen Return key does in the chat box.", appearancePrefs, "returnKeyBehavior", CollectionsKt.listOf(new String[]{"newline", "send"}), MapsKt.mapOf(new Pair[]{TuplesKt.to("newline", "New line"), TuplesKt.to("send", "Send")}), 0, (ConfigRisk) null, 256, (DefaultConstructorMarker) null));
        r.register((ConfigField) new PrefsBoolField("chat.keepScreenAwake", "Keep screen awake during tasks", "Prevents auto-lock while the agent is busy.", appearancePrefs, "keepScreenAwakeDuringTasks", false, (ConfigRisk) null, 64, (DefaultConstructorMarker) null));
        r.register((ConfigField) new PrefsBoolField("chat.toolPreview", "Tool preview", "Show live preview during agent tool execution.", appearancePrefs, "tool_preview", true, (ConfigRisk) null, 64, (DefaultConstructorMarker) null));
        r.register((ConfigField) new PrefsBoolField("chat.autoExpandThinking", "Expand Thinking While Streaming", "true (default): a new thinking block opens while the model reasons and collapses when it finishes. false: thinking blocks stay collapsed until tapped. Long-pressing a thinking block switches it too.", appearancePrefs, "chat.autoExpandThinking", true, (ConfigRisk) null, 64, (DefaultConstructorMarker) null));
        r.register((ConfigField) new PrefsBoolField("chat.autoGrouping", "Auto-Grouping", "When a chat's title is first generated, also file the chat into a matching existing group. Runs once per chat, only uses groups that already exist, and leaves the chat ungrouped when none fits. Default true.", appearancePrefs, "autoGroupingEnabled", true, (ConfigRisk) null, 64, (DefaultConstructorMarker) null));
        final LinkedHashMap speedNames = MapsKt.linkedMapOf(new Pair[]{TuplesKt.to(SpeedTier.STANDARD, "standard"), TuplesKt.to(SpeedTier.FAST, "fast"), TuplesKt.to(SpeedTier.ULTRAFAST, "ultrafast")});
        Collection collectionValues = speedNames.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        r.register((ConfigField) new ClosureField("chat.speedTier", "Speed", "Response speed tier requested from models that offer one (ChatGPT sign-in / OpenAI and compatible providers). standard (default) = normal; fast = priority processing; ultrafast = fastest tier, only on models that support it - other models fall back to fast. Faster tiers use more of the account's quota. Applies from the next request.", new ConfigSchema.StrEnum(CollectionsKt.toList(collectionValues)), (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.EnumLabels(MapsKt.mapOf(new Pair[]{TuplesKt.to("standard", "Standard"), TuplesKt.to("fast", "Fast"), TuplesKt.to("ultrafast", "Ultrafast")})), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda13
            public final Object invoke() {
                return ConfigBuiltins.registerChat$lambda$32(speedNames);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda14
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerChat$lambda$34(speedNames, context, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
        SharedPreferences toolPrefs = context.getSharedPreferences("agent_settings", 0);
        Intrinsics.checkNotNull(toolPrefs);
        r.register((ConfigField) new PrefsBoolField("chat.tools.browserUse", "Browser Use tool", "Whether the assistant is offered browser_use. When off the tool is removed from the schema and the system prompt no longer mentions it — the model never learns it exists. Each tool that is on adds its schema and its prompt section to every request.", toolPrefs, AgentToolSwitch.BROWSER.getKey(), AgentToolSwitch.BROWSER.getDefaultValue(), (ConfigRisk) null, 64, (DefaultConstructorMarker) null));
        r.register((ConfigField) new PrefsBoolField("chat.tools.subAgents", "Sub Agents tool", "Whether the assistant is offered subagent_task. When off that tool and the sub agent roster both leave the request. Configure the agents themselves under `subagents`.", toolPrefs, AgentToolSwitch.AGENTS.getKey(), AgentToolSwitch.AGENTS.getDefaultValue(), (ConfigRisk) null, 64, (DefaultConstructorMarker) null));
        r.register((ConfigField) new PrefsBoolField("chat.foldTools", "Fold Consecutive Tool Calls", "Show consecutive tool calls as one tappable line.", appearancePrefs, "fold_consecutive_tools", true, (ConfigRisk) null, 64, (DefaultConstructorMarker) null));
        r.register((ConfigField) new PrefsBoolField("chat.confirmBeforeStopping", "Confirm before stopping", "What tapping the composer's stop button does while a task runs. false (default) = stop immediately; true = ask \"Stop this task?\" first. Long-pressing the stop button switches it too. Stopping a conversation with scheduled tasks always asks, either way.", appearancePrefs, "chat.confirmBeforeStopping", false, (ConfigRisk) null, 64, (DefaultConstructorMarker) null));
        r.register((ConfigField) new PrefsBoolField("chat.autoFocusAfterReply", "Auto-focus input after reply", "When ON, the keyboard pops up automatically after the model finishes a reply so the input is ready for a follow-up. Turn OFF if you prefer to read the response without an unexpected keyboard.", appearancePrefs, "chat.autoFocusAfterReply", true, (ConfigRisk) null, 64, (DefaultConstructorMarker) null));
        r.register(fontScaleField("chat.inputFontSize", "Input font size", "Font size for the chat composer text editor.", appearancePrefs, "font_chat_input"));
        r.register(fontScaleField("chat.messageFontSize", "Message font size", "Base font size for assistant / user message bodies (markdown). Setting this invalidates rendered markdown caches.", appearancePrefs, "font_message"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerChat$lambda$32(LinkedHashMap $speedNames) {
        String str = (String) $speedNames.get(FastModePrefs.INSTANCE.tier());
        if (str == null) {
            str = "standard";
        }
        return new ConfigValue.Str(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerChat$lambda$34(LinkedHashMap $speedNames, Context $context, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.TypeMismatch {
        String s;
        SpeedTier tier;
        Intrinsics.checkNotNullParameter(v, "v");
        Object obj = null;
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        Iterable iterableEntrySet = $speedNames.entrySet();
        Intrinsics.checkNotNullExpressionValue(iterableEntrySet, "<get-entries>(...)");
        Iterable $this$firstOrNull$iv = iterableEntrySet;
        for (Object element$iv : $this$firstOrNull$iv) {
            Map.Entry it = (Map.Entry) element$iv;
            if (Intrinsics.areEqual(it.getValue(), s)) {
                obj = element$iv;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry == null || (tier = (SpeedTier) entry.getKey()) == null) {
            Collection collectionValues = $speedNames.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            throw new ConfigError.InvalidValue("must be one of: " + CollectionsKt.joinToString$default(collectionValues, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        FastModePrefs fastModePrefs = FastModePrefs.INSTANCE;
        Context applicationContext = $context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        fastModePrefs.setTier(applicationContext, tier);
        return Unit.INSTANCE;
    }

    private final ConfigField fontScaleField(String path, String displayName, String description, final SharedPreferences prefs, final String key) {
        List cases = CollectionsKt.listOf(new String[]{"xSmall", "small", "default", "medium", "large", "extraLarge"});
        return new ClosureField(path, displayName, description, new ConfigSchema.StrEnum(cases), (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.EnumLabels(fontScaleLabels), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda32
            public final Object invoke() {
                return ConfigBuiltins.fontScaleField$lambda$35(prefs, key);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda34
            public final Object invoke(Object obj) {
                return ConfigBuiltins.fontScaleField$lambda$36(prefs, key, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue fontScaleField$lambda$35(SharedPreferences $prefs, String $key) {
        int level = $prefs.getInt($key, 0);
        String token = "default";
        switch (level) {
            case -2:
                token = "xSmall";
                break;
            case -1:
                token = "small";
                break;
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                token = "medium";
                break;
            case OmegaControl.AUTONOMY_FULL /* 2 */:
                token = "large";
                break;
            case 3:
                token = "extraLarge";
                break;
        }
        return new ConfigValue.Str(token);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Unit fontScaleField$lambda$36(SharedPreferences $prefs, String $key, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.TypeMismatch {
        String token;
        int level;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (token = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        switch (token.hashCode()) {
            case -1078030475:
                if (token.equals("medium")) {
                    level = 1;
                    $prefs.edit().putInt($key, level).apply();
                    return Unit.INSTANCE;
                }
                break;
            case -779473041:
                if (token.equals("xSmall")) {
                    level = -2;
                    $prefs.edit().putInt($key, level).apply();
                    return Unit.INSTANCE;
                }
                break;
            case 102742843:
                if (token.equals("large")) {
                    level = 2;
                    $prefs.edit().putInt($key, level).apply();
                    return Unit.INSTANCE;
                }
                break;
            case 109548807:
                if (token.equals("small")) {
                    level = -1;
                    $prefs.edit().putInt($key, level).apply();
                    return Unit.INSTANCE;
                }
                break;
            case 729760011:
                if (token.equals("extraLarge")) {
                    level = 3;
                    $prefs.edit().putInt($key, level).apply();
                    return Unit.INSTANCE;
                }
                break;
            case 1544803905:
                if (token.equals("default")) {
                    level = 0;
                    $prefs.edit().putInt($key, level).apply();
                    return Unit.INSTANCE;
                }
                break;
        }
        throw new ConfigError.InvalidValue("Unknown font scale: " + token);
    }

    private final void registerBackground(ConfigRegistry r, Context context) {
        UnavailableField unavailableField;
        SharedPreferences prefs = context.getSharedPreferences("background_settings", 0);
        Intrinsics.checkNotNull(prefs);
        r.register((ConfigField) new PrefsBoolField("background.enhanced", "Enhanced background execution", "Keep agent tasks running when the app is backgrounded.", prefs, "enhanced_background_execution", false, ConfigRisk.SENSITIVE));
        r.register((ConfigField) new PrefsBoolField("background.notifications", "Background notifications", "Post a system notification when long-running tasks complete.", prefs, "taskNotificationsEnabled", true, (ConfigRisk) null, 64, (DefaultConstructorMarker) null));
        ConfigField prefsBoolField = new PrefsBoolField("background.dynamicIsland", "Live Updates (dynamic island)", "Show agent progress in the Android 16 Live Updates status chip.", prefs, "dynamicIslandEnabled", false, (ConfigRisk) null, 64, (DefaultConstructorMarker) null);
        if (DynamicIslandSupport.INSTANCE.isDynamicIslandCapable(context)) {
            unavailableField = prefsBoolField;
        } else {
            unavailableField = new UnavailableField(prefsBoolField, "Live Updates requires Android 16 or newer plus the per-app Live Updates permission; this device doesn't support it.");
        }
        r.register(unavailableField);
        r.register((ConfigField) new PrefsIntCodedEnumField("background.scheduledCountdown", "Scheduled task countdown", "How long before a scheduled task's next run its chat shows the countdown in the notification and keeps running in the background.", prefs, "scheduledCountdownLead", BackgroundSettingsRepository.Companion.getSCHEDULED_COUNTDOWN_CASES$app_githubDebug(), MapsKt.mapOf(new Pair[]{TuplesKt.to("off", "Off"), TuplesKt.to("1m", "1 minute before"), TuplesKt.to("5m", "5 minutes before"), TuplesKt.to("15m", "15 minutes before"), TuplesKt.to("always", "Whole wait")}), 1, (ConfigRisk) null, 256, (DefaultConstructorMarker) null));
    }

    private final void registerLogs(ConfigRegistry r, final Context context) {
        r.register((ConfigField) new ClosureField("logs.enabled", "Logging enabled", "Capture stdout/stderr to daily log files for diagnostics.", ConfigSchema.Bool.INSTANCE, (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.Bool((String) null, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda26
            public final Object invoke() {
                return ConfigBuiltins.registerLogs$lambda$37(context);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda27
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerLogs$lambda$38(context, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerLogs$lambda$37(Context $context) {
        return new ConfigValue.Bool(AppLogger.INSTANCE.isEnabled($context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerLogs$lambda$38(Context $context, ConfigValue v) throws ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Bool bool = v instanceof ConfigValue.Bool ? (ConfigValue.Bool) v : null;
        if (bool == null) {
            throw new ConfigError.TypeMismatch("bool");
        }
        boolean b = bool.getValue();
        AppLogger.INSTANCE.setEnabled($context, b);
        return Unit.INSTANCE;
    }

    private final void registerProviderCollections(ConfigRegistry r, Context context, final ProviderRepository providerRepo, final EnvVarRepository envVarRepo) {
        r.register((ConfigCollection) new ProvidersCollection(providerRepo, envVarRepo, context.getApplicationContext()));
        r.register((ConfigCollection) new SubAgentsCollection(providerRepo));
        r.register(SubAgentsCollection.Companion.orderField(providerRepo));
        r.register(SubAgentsCollection.Companion.summaryField(providerRepo));
        r.register((ConfigCollection) new ModelsCollection(providerRepo));
        r.register((ConfigCollection) new GroupsCollection(providerRepo));
        r.register((ConfigCollection) new EnvVarsCollection(envVarRepo));
        r.register((ConfigCollection) new ThinkingRulesCollection(providerRepo));
        final SimpleDateFormat $this$registerProviderCollections_u24lambda_u2439 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        $this$registerProviderCollections_u24lambda_u2439.setTimeZone(TimeZone.getTimeZone("UTC"));
        r.register((ConfigField) new ReadOnlyField("providers", "LLM provider instances (summary)", "Read-only list of configured providers (id, label, type, credential type, enabled, base URL). Credentials are not included. Use `omega-config add providers <json>` to create a new provider (payload mirrors a provider-export `config` block, with optional `apiKey` as literal or `$$ENV_VAR`).", ConfigSchema.Json.INSTANCE, (ConfigRisk) null, new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda22
            public final Object invoke() {
                return ConfigBuiltins.registerProviderCollections$lambda$42(providerRepo);
            }
        }, 16, (DefaultConstructorMarker) null));
        r.register((ConfigField) new ReadOnlyField("models", "Model entries (summary)", "Read-only list of every model entry (entry_id, display_name, model_id, provider).", ConfigSchema.Json.INSTANCE, (ConfigRisk) null, new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda33
            public final Object invoke() {
                return ConfigBuiltins.registerProviderCollections$lambda$46(providerRepo);
            }
        }, 16, (DefaultConstructorMarker) null));
        r.register((ConfigField) new ReadOnlyField("envvars", "Environment variables (summary)", "Read-only list of env var keys with note, createdAt and enabled. Values are never exposed.", ConfigSchema.Json.INSTANCE, (ConfigRisk) null, new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda44
            public final Object invoke() {
                return ConfigBuiltins.registerProviderCollections$lambda$48(envVarRepo, $this$registerProviderCollections_u24lambda_u2439);
            }
        }, 16, (DefaultConstructorMarker) null));
        r.register((ConfigField) new ClosureField("envvars.privacyMode", "Privacy Mode", "When ON, env-var values that appear in shell-execute output are masked before reaching the model. Turning OFF lets the model see raw values — only do this if the user explicitly asked.", ConfigSchema.Bool.INSTANCE, (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.Bool((String) null, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda47
            public final Object invoke() {
                return ConfigBuiltins.registerProviderCollections$lambda$49();
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda48
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerProviderCollections$lambda$50((ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
        r.register((ConfigField) new ReadOnlyField("groups", "Model groups (summary)", "Read-only list of model groups with entries expanded.", ConfigSchema.Json.INSTANCE, (ConfigRisk) null, new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda49
            public final Object invoke() {
                return ConfigBuiltins.registerProviderCollections$lambda$54(providerRepo);
            }
        }, 16, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerProviderCollections$lambda$42(ProviderRepository $providerRepo) {
        Iterable instances = ((ProviderConfig) $providerRepo.getConfig().getValue()).getInstances();
        Iterable $this$map$iv = instances;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProviderInstance inst = (ProviderInstance) item$iv$iv;
            Pair[] pairArr = new Pair[9];
            pairArr[0] = TuplesKt.to("id", new ConfigValue.Str(inst.getId()));
            pairArr[1] = TuplesKt.to("label", new ConfigValue.Str(inst.getLabel()));
            pairArr[2] = TuplesKt.to("providerType", new ConfigValue.Str(inst.getProviderType().name()));
            pairArr[3] = TuplesKt.to("credentialType", new ConfigValue.Str(inst.getCredentialType().name()));
            pairArr[4] = TuplesKt.to("isEnabled", new ConfigValue.Bool(inst.isEnabled()));
            String it = inst.getCustomBaseURL();
            pairArr[5] = TuplesKt.to("customBaseURL", it != null ? new ConfigValue.Str(it) : ConfigValue.Null.INSTANCE);
            pairArr[6] = TuplesKt.to("appendV1Suffix", new ConfigValue.Bool(inst.getAppendV1Suffix()));
            pairArr[7] = TuplesKt.to("useResponsesAPI", new ConfigValue.Bool(inst.getUseResponsesAPI()));
            pairArr[8] = TuplesKt.to("azureMode", new ConfigValue.Bool(inst.getAzureMode()));
            destination$iv$iv.add(new ConfigValue.Obj(MapsKt.linkedMapOf(pairArr)));
        }
        return new ConfigValue.Arr((List) destination$iv$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerProviderCollections$lambda$46(ProviderRepository $providerRepo) {
        ProviderConfig cfg = (ProviderConfig) $providerRepo.getConfig().getValue();
        HashMap providersById = new HashMap(cfg.getInstances().size());
        for (ProviderInstance inst : cfg.getInstances()) {
            providersById.put(inst.getId(), inst);
        }
        Iterable $this$map$iv = cfg.getModelEntries();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ModelEntry entry = (ModelEntry) item$iv$iv;
            ProviderInstance inst2 = (ProviderInstance) providersById.get(entry.getProviderInstanceId());
            Pair[] pairArr = new Pair[8];
            pairArr[0] = TuplesKt.to("entry_id", new ConfigValue.Str(entry.getId()));
            pairArr[1] = TuplesKt.to("display_name", new ConfigValue.Str(entry.getModel().getDisplayName()));
            pairArr[2] = TuplesKt.to("model_id", new ConfigValue.Str(entry.getBaseModel().getId()));
            pairArr[3] = TuplesKt.to("provider_id", new ConfigValue.Str(entry.getProviderInstanceId()));
            pairArr[4] = TuplesKt.to("provider_label", inst2 != null ? new ConfigValue.Str(inst2.getLabel()) : ConfigValue.Null.INSTANCE);
            pairArr[5] = TuplesKt.to("provider_type", inst2 != null ? new ConfigValue.Str(inst2.getProviderType().name()) : ConfigValue.Null.INSTANCE);
            pairArr[6] = TuplesKt.to("is_custom", new ConfigValue.Bool(entry.isCustom()));
            pairArr[7] = TuplesKt.to("is_hidden", new ConfigValue.Bool(entry.isHidden()));
            destination$iv$iv.add(new ConfigValue.Obj(MapsKt.linkedMapOf(pairArr)));
            cfg = cfg;
        }
        return new ConfigValue.Arr((List) destination$iv$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerProviderCollections$lambda$48(EnvVarRepository $envVarRepo, SimpleDateFormat $isoFormatter) {
        Iterable $this$map$iv = (Iterable) $envVarRepo.getEntries().getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            EnvVarRepository.EnvVarEntry e = (EnvVarRepository.EnvVarEntry) item$iv$iv;
            String str = $isoFormatter.format(new Date(e.getCreatedAt()));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            destination$iv$iv.add(new ConfigValue.Obj(MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("key", new ConfigValue.Str(e.getKey())), TuplesKt.to("note", new ConfigValue.Str(e.getNote())), TuplesKt.to("created_at", new ConfigValue.Str(str)), TuplesKt.to("enabled", new ConfigValue.Bool(e.getEnabled()))})));
        }
        return new ConfigValue.Arr((List) destination$iv$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerProviderCollections$lambda$49() {
        return new ConfigValue.Bool(EnvVarPrivacyStore.INSTANCE.isEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerProviderCollections$lambda$50(ConfigValue v) throws ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Bool bool = v instanceof ConfigValue.Bool ? (ConfigValue.Bool) v : null;
        if (bool == null) {
            throw new ConfigError.TypeMismatch("bool");
        }
        boolean b = bool.getValue();
        EnvVarPrivacyStore.INSTANCE.setEnabled(b);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerProviderCollections$lambda$54(ProviderRepository $providerRepo) {
        ConfigValue.Obj obj;
        ProviderConfig cfg = (ProviderConfig) $providerRepo.getConfig().getValue();
        HashMap entriesById = new HashMap(cfg.getModelEntries().size());
        for (ModelEntry e : cfg.getModelEntries()) {
            entriesById.put(e.getId(), e);
        }
        HashMap providersById = new HashMap(cfg.getInstances().size());
        for (ProviderInstance inst : cfg.getInstances()) {
            providersById.put(inst.getId(), inst);
        }
        Iterable $this$map$iv = cfg.getModelGroups();
        int $i$f$map = 0;
        int i = 10;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterable $this$mapTo$iv$iv = $this$map$iv;
        int $i$f$mapTo = 0;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            ModelGroup g = (ModelGroup) item$iv$iv;
            Iterable $this$map$iv2 = g.getMemberEntryIds();
            ProviderConfig cfg2 = cfg;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, i));
            for (Object item$iv$iv2 : $this$map$iv2) {
                String entryId = (String) item$iv$iv2;
                ModelEntry e2 = (ModelEntry) entriesById.get(entryId);
                HashMap entriesById2 = entriesById;
                if (e2 == null) {
                    obj = new ConfigValue.Obj(MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("entry_id", new ConfigValue.Str(entryId)), TuplesKt.to("missing", new ConfigValue.Bool(true))}));
                    providersById = providersById;
                } else {
                    ProviderInstance inst2 = (ProviderInstance) providersById.get(e2.getProviderInstanceId());
                    Pair[] pairArr = new Pair[5];
                    pairArr[0] = TuplesKt.to("entry_id", new ConfigValue.Str(entryId));
                    pairArr[1] = TuplesKt.to("display_name", new ConfigValue.Str(e2.getModel().getDisplayName()));
                    pairArr[2] = TuplesKt.to("model_id", new ConfigValue.Str(e2.getBaseModel().getId()));
                    pairArr[3] = TuplesKt.to("provider_id", new ConfigValue.Str(e2.getProviderInstanceId()));
                    pairArr[4] = TuplesKt.to("provider_label", inst2 != null ? new ConfigValue.Str(inst2.getLabel()) : ConfigValue.Null.INSTANCE);
                    obj = new ConfigValue.Obj(MapsKt.linkedMapOf(pairArr));
                }
                destination$iv$iv2.add(obj);
                entriesById = entriesById2;
                $this$map$iv = $this$map$iv;
                $i$f$map = $i$f$map;
                $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                $i$f$mapTo = $i$f$mapTo;
                providersById = providersById;
            }
            List entries = (List) destination$iv$iv2;
            destination$iv$iv.add(new ConfigValue.Obj(MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("id", new ConfigValue.Str(g.getId())), TuplesKt.to("name", new ConfigValue.Str(g.getName())), TuplesKt.to("strategy", new ConfigValue.Str(g.getStrategy().name())), TuplesKt.to("fallback_strategy", new ConfigValue.Str(g.getFallbackStrategy().name())), TuplesKt.to("entries", new ConfigValue.Arr(entries))})));
            cfg = cfg2;
            entriesById = entriesById;
            $this$map$iv = $this$map$iv;
            $i$f$map = $i$f$map;
            providersById = providersById;
            i = 10;
        }
        return new ConfigValue.Arr((List) destination$iv$iv);
    }

    private final void registerDefaults(ConfigRegistry r, final ProviderRepository repo) {
        r.register((ConfigField) new ClosureField("defaults.primaryGroup", "Default primary group", "Group used by new sessions. Empty string clears the default.", new ConfigSchema.Str(200, null, 2, null), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.Ref(ConfigRefKind.Group.INSTANCE, (String) null, 2, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda35
            public final Object invoke() {
                return ConfigBuiltins.registerDefaults$lambda$55(repo);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda36
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerDefaults$lambda$57(repo, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
        r.register((ConfigField) new ClosureField("defaults.subGroup", "Default sub group", "Secondary group for fallback. Empty string clears the default.", new ConfigSchema.Str(200, null, 2, null), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.Ref(ConfigRefKind.Group.INSTANCE, (String) null, 2, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda37
            public final Object invoke() {
                return ConfigBuiltins.registerDefaults$lambda$58(repo);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda38
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerDefaults$lambda$60(repo, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
        r.register((ConfigField) new ClosureField("defaults.agentLoopEntries", "Agent loop model entries", "Model entries available via omega-model-use. Replace with full list to set; use .append/.remove for single-element ops.", new ConfigSchema.Array(new ConfigSchema.Str(null, null, 3, null)), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.RefList(ConfigRefKind.ModelEntry.INSTANCE, false), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda39
            public final Object invoke() {
                return ConfigBuiltins.registerDefaults$lambda$64(repo);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda40
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerDefaults$lambda$70(repo, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
        r.register((ConfigField) new ClosureField("defaults.agentLoopGroups", "Agent loop groups", "Whole groups exposed via omega-model-use.", new ConfigSchema.Array(new ConfigSchema.Str(null, null, 3, null)), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.RefList(ConfigRefKind.Group.INSTANCE, false), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda41
            public final Object invoke() {
                return ConfigBuiltins.registerDefaults$lambda$74(repo);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda42
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerDefaults$lambda$80(repo, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerDefaults$lambda$55(ProviderRepository $repo) {
        String defaultPrimaryGroupId = $repo.getDefaultPrimaryGroupId();
        if (defaultPrimaryGroupId == null) {
            defaultPrimaryGroupId = "";
        }
        return new ConfigValue.Str(defaultPrimaryGroupId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerDefaults$lambda$57(ProviderRepository $repo, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.TypeMismatch {
        String s;
        ModelGroup it;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        boolean z = false;
        if (s.length() == 0) {
            $repo.setDefaultPrimaryGroupId((String) null);
        } else {
            Iterable $this$none$iv = ((ProviderConfig) $repo.getConfig().getValue()).getModelGroups();
            if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                Iterator it2 = $this$none$iv.iterator();
                do {
                    if (!it2.hasNext()) {
                        z = true;
                        break;
                    }
                    Object element$iv = it2.next();
                    it = (ModelGroup) element$iv;
                } while (!Intrinsics.areEqual(it.getId(), s));
            } else {
                z = true;
            }
            if (z) {
                throw new ConfigError.InvalidValue("No group with id " + s);
            }
            $repo.setDefaultPrimaryGroupId(s);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerDefaults$lambda$58(ProviderRepository $repo) {
        String defaultSubGroupId = $repo.getDefaultSubGroupId();
        if (defaultSubGroupId == null) {
            defaultSubGroupId = "";
        }
        return new ConfigValue.Str(defaultSubGroupId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerDefaults$lambda$60(ProviderRepository $repo, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.TypeMismatch {
        String s;
        ModelGroup it;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        boolean z = false;
        if (s.length() == 0) {
            $repo.setDefaultSubGroupId((String) null);
        } else {
            Iterable $this$none$iv = ((ProviderConfig) $repo.getConfig().getValue()).getModelGroups();
            if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                Iterator it2 = $this$none$iv.iterator();
                do {
                    if (!it2.hasNext()) {
                        z = true;
                        break;
                    }
                    Object element$iv = it2.next();
                    it = (ModelGroup) element$iv;
                } while (!Intrinsics.areEqual(it.getId(), s));
            } else {
                z = true;
            }
            if (z) {
                throw new ConfigError.InvalidValue("No group with id " + s);
            }
            $repo.setDefaultSubGroupId(s);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerDefaults$lambda$64(ProviderRepository $repo) {
        Iterable $this$map$iv = ((ProviderConfig) $repo.getConfig().getValue()).getModelEntries();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ModelEntry it = (ModelEntry) item$iv$iv;
            destination$iv$iv.add(it.getId());
        }
        Set valid = CollectionsKt.toSet((List) destination$iv$iv);
        Iterable $this$filter$iv = ((ProviderConfig) $repo.getConfig().getValue()).getAgentLoopModelEntryIds();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (valid.contains(it2)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv2 = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            String it3 = (String) item$iv$iv2;
            destination$iv$iv3.add(new ConfigValue.Str(it3));
        }
        return new ConfigValue.Arr((List) destination$iv$iv3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerDefaults$lambda$70(ProviderRepository $repo, ConfigValue v) throws ConfigError.TypeMismatch {
        Iterable value;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Arr arr = v instanceof ConfigValue.Arr ? (ConfigValue.Arr) v : null;
        if (arr == null || (value = arr.getValue()) == null) {
            throw new ConfigError.TypeMismatch("array");
        }
        Iterable $this$mapNotNull$iv = value;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            ConfigValue it = (ConfigValue) element$iv$iv$iv;
            ConfigValue.Str str = it instanceof ConfigValue.Str ? (ConfigValue.Str) it : null;
            String value2 = str != null ? str.getValue() : null;
            if (value2 != null) {
                destination$iv$iv.add(value2);
            }
        }
        Iterable ids = (List) destination$iv$iv;
        Iterable $this$map$iv = ((ProviderConfig) $repo.getConfig().getValue()).getModelEntries();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ModelEntry it2 = (ModelEntry) item$iv$iv;
            destination$iv$iv2.add(it2.getId());
        }
        Set valid = CollectionsKt.toSet((List) destination$iv$iv2);
        Iterable $this$filter$iv = ids;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it3 = (String) element$iv$iv;
            if (valid.contains(it3)) {
                destination$iv$iv3.add(element$iv$iv);
            }
        }
        List cleanIds = (List) destination$iv$iv3;
        Iterable $this$filterNot$iv = ids;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterNot$iv) {
            String it4 = (String) element$iv$iv2;
            if (!valid.contains(it4)) {
                destination$iv$iv4.add(element$iv$iv2);
            }
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv4;
        for (Object element$iv : $this$forEach$iv) {
            String bad = (String) element$iv;
            AppLogger.INSTANCE.warning("MinisConfig", "skipped unknown agentLoopEntries id: " + bad);
        }
        $repo.setAgentLoopEntryIds(cleanIds);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerDefaults$lambda$74(ProviderRepository $repo) {
        Iterable $this$map$iv = ((ProviderConfig) $repo.getConfig().getValue()).getModelGroups();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ModelGroup it = (ModelGroup) item$iv$iv;
            destination$iv$iv.add(it.getId());
        }
        Set valid = CollectionsKt.toSet((List) destination$iv$iv);
        Iterable $this$filter$iv = ((ProviderConfig) $repo.getConfig().getValue()).getAgentLoopGroupIds();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (valid.contains(it2)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv2 = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            String it3 = (String) item$iv$iv2;
            destination$iv$iv3.add(new ConfigValue.Str(it3));
        }
        return new ConfigValue.Arr((List) destination$iv$iv3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerDefaults$lambda$80(ProviderRepository $repo, ConfigValue v) throws ConfigError.TypeMismatch {
        Iterable value;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Arr arr = v instanceof ConfigValue.Arr ? (ConfigValue.Arr) v : null;
        if (arr == null || (value = arr.getValue()) == null) {
            throw new ConfigError.TypeMismatch("array");
        }
        Iterable $this$mapNotNull$iv = value;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            ConfigValue it = (ConfigValue) element$iv$iv$iv;
            ConfigValue.Str str = it instanceof ConfigValue.Str ? (ConfigValue.Str) it : null;
            String value2 = str != null ? str.getValue() : null;
            if (value2 != null) {
                destination$iv$iv.add(value2);
            }
        }
        Iterable ids = (List) destination$iv$iv;
        Iterable $this$map$iv = ((ProviderConfig) $repo.getConfig().getValue()).getModelGroups();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ModelGroup it2 = (ModelGroup) item$iv$iv;
            destination$iv$iv2.add(it2.getId());
        }
        Set valid = CollectionsKt.toSet((List) destination$iv$iv2);
        Iterable $this$filter$iv = ids;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it3 = (String) element$iv$iv;
            if (valid.contains(it3)) {
                destination$iv$iv3.add(element$iv$iv);
            }
        }
        List cleanIds = (List) destination$iv$iv3;
        Iterable $this$filterNot$iv = ids;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterNot$iv) {
            String it4 = (String) element$iv$iv2;
            if (!valid.contains(it4)) {
                destination$iv$iv4.add(element$iv$iv2);
            }
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv4;
        for (Object element$iv : $this$forEach$iv) {
            String bad = (String) element$iv;
            AppLogger.INSTANCE.warning("MinisConfig", "skipped unknown agentLoopGroups id: " + bad);
        }
        $repo.setAgentLoopGroupIds(cleanIds);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String resolveSoulIconImage(Context context, String raw) throws NoWhenBranchMatchedException, ConfigError.InvalidValue {
        Object element$iv;
        Object obj;
        byte[] data;
        String it;
        Object obj2;
        SoulIcon icon = SoulIcon.INSTANCE;
        SoulIcon.Source.Bytes bytesClassifySource = icon.classifySource(raw);
        if (bytesClassifySource instanceof SoulIcon.Source.Unsupported) {
            throw new ConfigError.InvalidValue(((SoulIcon.Source.Unsupported) bytesClassifySource).getReason());
        }
        if (bytesClassifySource instanceof SoulIcon.Source.Bytes) {
            data = bytesClassifySource.getData();
        } else {
            if (!(bytesClassifySource instanceof SoulIcon.Source.LinuxPath)) {
                throw new NoWhenBranchMatchedException();
            }
            Iterable $this$firstOrNull$iv = icon.getALLOWED_LINUX_ROOTS();
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (String) element$iv;
            } while (!(Intrinsics.areEqual(((SoulIcon.Source.LinuxPath) bytesClassifySource).getPath(), it) || StringsKt.startsWith$default(((SoulIcon.Source.LinuxPath) bytesClassifySource).getPath(), new StringBuilder().append(it).append("/").toString(), false, 2, (Object) null)));
            String root = (String) element$iv;
            if (root == null) {
                throw new ConfigError.InvalidValue("path must be inside one of " + CollectionsKt.joinToString$default(icon.getALLOWED_LINUX_ROOTS(), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            }
            String sid = ChatViewModelStore.INSTANCE.getActiveSessionId();
            if (sid == null) {
                throw new ConfigError.InvalidValue("no active session — open a chat first, or pass the image inline as a data URI");
            }
            PRootKernel kernel = PRootKernel.INSTANCE;
            File hostRoot = kernel.resolveSessionHostPath(sid, root, context);
            if (hostRoot == null) {
                throw new ConfigError.InvalidValue("could not resolve " + root + " on this device");
            }
            File hostFile = kernel.resolveSessionHostPath(sid, ((SoulIcon.Source.LinuxPath) bytesClassifySource).getPath(), context);
            if (hostFile == null) {
                throw new ConfigError.InvalidValue("could not resolve " + ((SoulIcon.Source.LinuxPath) bytesClassifySource).getPath());
            }
            if (!icon.isContained(hostFile, hostRoot)) {
                throw new ConfigError.InvalidValue(((SoulIcon.Source.LinuxPath) bytesClassifySource).getPath() + " resolves outside " + root);
            }
            if (!hostFile.isFile()) {
                throw new ConfigError.InvalidValue(((SoulIcon.Source.LinuxPath) bytesClassifySource).getPath() + " does not exist");
            }
            try {
                Result.Companion companion = Result.Companion;
                ConfigBuiltins configBuiltins = this;
                obj = Result.constructor-impl(FilesKt.readBytes(hostFile));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.exceptionOrNull-impl(obj) == null) {
                data = (byte[]) obj;
            } else {
                throw new ConfigError.InvalidValue("could not read " + ((SoulIcon.Source.LinuxPath) bytesClassifySource).getPath());
            }
        }
        byte[] bytes = data;
        try {
            Result.Companion companion3 = Result.Companion;
            ConfigBuiltins configBuiltins2 = this;
            obj2 = Result.constructor-impl(BitmapFactory.decodeByteArray(bytes, 0, bytes.length));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Bitmap bitmap = (Bitmap) (Result.isFailure-impl(obj2) ? null : obj2);
        if (bitmap == null) {
            throw new ConfigError.InvalidValue("that data isn't a decodable image (png / jpeg / webp / gif are supported; svg is not)");
        }
        SoulIcon.EncodeResult.Success successEncode = icon.encode(bitmap);
        if (successEncode instanceof SoulIcon.EncodeResult.Success) {
            return successEncode.getDataUri();
        }
        if (!(successEncode instanceof SoulIcon.EncodeResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        switch (WhenMappings.$EnumSwitchMapping$1[((SoulIcon.EncodeResult.Failure) successEncode).getReason().ordinal()]) {
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                throw new ConfigError.InvalidValue("that image is too large to store inline");
            case OmegaControl.AUTONOMY_FULL /* 2 */:
                throw new ConfigError.InvalidValue("that image could not be processed");
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final SoulFile registerSoul$loadCurrent(Context $context) {
        SoulFile soulFileLoad = SoulStore.INSTANCE.load($context);
        if (soulFileLoad == null) {
            return SoulMDParser.INSTANCE.parse(SoulStore.INSTANCE.getDEFAULT_CONTENT());
        }
        return soulFileLoad;
    }

    private static final void registerSoul$saveCurrent(Context $context, SoulFile file) {
        SoulStore.INSTANCE.save($context, file);
    }

    private final void registerSoul(ConfigRegistry r, final Context context) {
        r.register((ConfigField) new ClosureField("soul.name", "Soul name", "The agent's name as shown in chat bubble headers and as the system-prompt identity. Trimmed; empty falls back to \"Omega\".", new ConfigSchema.Str(64, null, 2, null), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.Text(0, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda15
            public final Object invoke() {
                return ConfigBuiltins.registerSoul$lambda$85(context);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda16
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerSoul$lambda$87(context, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
        r.register((ConfigField) new ClosureField("soul.icon", "Soul icon", "The Soul's identity icon — also called its avatar, its persona image, or its character image (中文：角色形象 / 图标 / 头像). All of those refer to THIS one setting; there is no separate avatar field. Shown beside the assistant name in the chat header and on the Soul settings card.\n\nEMOJI\n  A single emoji, e.g. \"⚡\". An empty string \"\" restores the default sparkle.\n\nIMAGE — any of these forms:\n  • data URI: data:image/png;base64,iVBORw0KGgo...\n  • bare base64 (no data: prefix) — auto-detected\n  • minis:// resource, e.g. minis://attachments/icon.png\n  • a path inside the minis directories, e.g. /var/minis/attachments/icon.png\n  Remote http(s) URLs are NOT supported on Android — download the file first, then pass its path.\n\nTRANSPARENCY — not required. Opaque images (a JPEG, a flattened PNG) are fine; the icon renders with rounded corners, so it still reads as a normal small avatar. Transparency is preserved when the source has it.\n\nPROCESSING — identical to picking an image in Settings → Soul: centre-cropped to a square, downscaled to 96×96, re-encoded as PNG and stored inline.\n\nREADING — `get soul.icon` returns \"<image>\" for an image, never the base64.\n\nEXAMPLES (the value is JSON, so the string needs its own quotes)\n  omega-config set soul.icon '\"⚡\"'\n  omega-config set soul.icon '\"minis://attachments/icon.png\"'\n  omega-config set soul.icon '\"\"'   # back to the default sparkle", new ConfigSchema.Str(null, null, 3, null), (ConfigAccess) null, ConfigRisk.SENSITIVE, false, new ConfigReadable(ConfigValueFormatter.Image.INSTANCE, (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda17
            public final Object invoke() {
                return ConfigBuiltins.registerSoul$lambda$88(context);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda18
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerSoul$lambda$89(context, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
        r.register((ConfigField) new ClosureField("soul.style", "Soul style", "Short style descriptor used as a hint in the system prompt (e.g. \"Warm, direct, opinionated\").", new ConfigSchema.Str(256, null, 2, null), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.Text(60, (String) null, 2, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda19
            public final Object invoke() {
                return ConfigBuiltins.registerSoul$lambda$90(context);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda20
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerSoul$lambda$91(context, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
        r.register((ConfigField) new ClosureField("soul.lang", "Soul language", "Preferred response language: auto / zh / en. Older SOUL.md files missing the field are upgraded on first write.", new ConfigSchema.StrEnum(CollectionsKt.listOf(new String[]{"auto", "zh", "en"})), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.EnumLabels(MapsKt.mapOf(new Pair[]{TuplesKt.to("auto", "Automatic"), TuplesKt.to("zh", "Chinese"), TuplesKt.to("en", "English")})), "Soul language preference"), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda21
            public final Object invoke() {
                return ConfigBuiltins.registerSoul$lambda$93(context);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda23
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerSoul$lambda$94(context, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
        r.register((ConfigField) new ClosureField("soul.body", "Soul personality prompt", "Personality / voice instructions injected as a block in the system prompt. Length cap is language-aware: Chinese ≤ 1600 chars OR English ≤ 1000 words (rule picked by the majority language). The writer also rejects prompt-injection patterns (\"ignore previous instructions\" etc.) — keep this to genuine character / tone guidance.", new ConfigSchema.Str(null, null, 3, null), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(ConfigValueFormatter.LongText.INSTANCE, "Soul personality body"), new Function0() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda24
            public final Object invoke() {
                return ConfigBuiltins.registerSoul$lambda$95(context);
            }
        }, new Function1() { // from class: com.openminis.app.config.ConfigBuiltins$$ExternalSyntheticLambda25
            public final Object invoke(Object obj) {
                return ConfigBuiltins.registerSoul$lambda$96(context, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerSoul$lambda$85(Context $context) {
        SoulMetadata meta = registerSoul$loadCurrent($context).getMetadata();
        return new ConfigValue.Str(meta.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerSoul$lambda$87(Context $context, ConfigValue v) throws ConfigError.TypeMismatch {
        String raw;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (raw = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        String string = StringsKt.trim(raw).toString();
        if (StringsKt.isBlank(string)) {
            string = SoulMetadata.Companion.getDEFAULT().getName();
        }
        String name = string;
        SoulFile cur = registerSoul$loadCurrent($context);
        registerSoul$saveCurrent($context, SoulFile.copy$default(cur, SoulMetadata.copy$default(cur.getMetadata(), name, (String) null, (String) null, (String) null, (String) null, 30, (Object) null), (String) null, 2, (Object) null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerSoul$lambda$88(Context $context) {
        String raw = registerSoul$loadCurrent($context).getMetadata().getIcon();
        return new ConfigValue.Str(SoulIcon.INSTANCE.isDataUri(raw) ? "<image>" : raw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerSoul$lambda$89(Context $context, ConfigValue v) throws ConfigError.TypeMismatch {
        String raw;
        String next;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (raw = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        String trimmed = StringsKt.trim(raw).toString();
        SoulFile cur = registerSoul$loadCurrent($context);
        if (trimmed.length() == 0) {
            next = "";
        } else {
            next = (SoulIcon.INSTANCE.graphemeClusters(trimmed).size() == 1 && SoulIcon.INSTANCE.isEmojiGlyph(trimmed)) ? trimmed : INSTANCE.resolveSoulIconImage($context, trimmed);
        }
        registerSoul$saveCurrent($context, SoulFile.copy$default(cur, SoulMetadata.copy$default(cur.getMetadata(), (String) null, (String) null, next, (String) null, (String) null, 27, (Object) null), (String) null, 2, (Object) null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerSoul$lambda$90(Context $context) {
        SoulMetadata meta = registerSoul$loadCurrent($context).getMetadata();
        return new ConfigValue.Str(meta.getStyle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerSoul$lambda$91(Context $context, ConfigValue v) throws ConfigError.TypeMismatch {
        String raw;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (raw = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        String style = StringsKt.trim(raw).toString();
        SoulFile cur = registerSoul$loadCurrent($context);
        registerSoul$saveCurrent($context, SoulFile.copy$default(cur, SoulMetadata.copy$default(cur.getMetadata(), (String) null, (String) null, (String) null, style, (String) null, 23, (Object) null), (String) null, 2, (Object) null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerSoul$lambda$93(Context $context) {
        SoulFile cur = registerSoul$loadCurrent($context);
        String lang = cur.getMetadata().getLang();
        if (StringsKt.isBlank(lang)) {
            lang = SoulMetadata.Companion.getDEFAULT().getLang();
        }
        return new ConfigValue.Str(lang);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerSoul$lambda$94(Context $context, ConfigValue v) throws ConfigError.TypeMismatch {
        String raw;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (raw = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        String lang = StringsKt.trim(raw).toString();
        SoulFile cur = registerSoul$loadCurrent($context);
        registerSoul$saveCurrent($context, SoulFile.copy$default(cur, SoulMetadata.copy$default(cur.getMetadata(), (String) null, (String) null, (String) null, (String) null, lang, 15, (Object) null), (String) null, 2, (Object) null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue registerSoul$lambda$95(Context $context) {
        return new ConfigValue.Str(registerSoul$loadCurrent($context).getBody());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit registerSoul$lambda$96(Context $context, ConfigValue v) throws ConfigError.InvalidValue, NoWhenBranchMatchedException, ConfigError.TypeMismatch {
        String raw;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (raw = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        if (SystemPromptBuilder.INSTANCE.containsInjectionPattern(raw)) {
            throw new ConfigError.InvalidValue("Body contains a prompt-injection pattern (\"ignore/disregard/forget … previous/prior instructions\"). SOUL.md is for personality, not instructions to the model.");
        }
        SoulBodyLimitCheck.OverLimitEnglish overLimitEnglishIsOverLimit = SoulStore.INSTANCE.isOverLimit(raw);
        if (!(overLimitEnglishIsOverLimit instanceof SoulBodyLimitCheck.Ok)) {
            if (overLimitEnglishIsOverLimit instanceof SoulBodyLimitCheck.OverLimitChinese) {
                throw new ConfigError.InvalidValue("Over limit: " + ((SoulBodyLimitCheck.OverLimitChinese) overLimitEnglishIsOverLimit).getChars() + " Chinese chars exceeds cap of " + ((SoulBodyLimitCheck.OverLimitChinese) overLimitEnglishIsOverLimit).getCap() + ". Either trim to ≤ " + ((SoulBodyLimitCheck.OverLimitChinese) overLimitEnglishIsOverLimit).getCap() + " chars, or rewrite mostly in English to use the ≤ 1000-word cap.");
            }
            if (!(overLimitEnglishIsOverLimit instanceof SoulBodyLimitCheck.OverLimitEnglish)) {
                throw new NoWhenBranchMatchedException();
            }
            throw new ConfigError.InvalidValue("Over limit: " + overLimitEnglishIsOverLimit.getWords() + " English words exceeds cap of " + overLimitEnglishIsOverLimit.getCap() + ". Either trim to ≤ " + overLimitEnglishIsOverLimit.getCap() + " words, or rewrite mostly in Chinese to use the ≤ 1600-char cap.");
        }
        SoulFile cur = registerSoul$loadCurrent($context);
        registerSoul$saveCurrent($context, SoulFile.copy$default(cur, (SoulMetadata) null, raw, 1, (Object) null));
        return Unit.INSTANCE;
    }
}
