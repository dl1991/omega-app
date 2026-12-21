package com.openminis.app.data.repository;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.oauth.OpenRouterAuth;
import com.mibot.core.oauth.XaiAuth;
import com.mibot.core.uistate.UiStates;
import com.mibot.core.verify.Verifier;
import com.openminis.app.auth.ClaudeOAuthManager;
import com.openminis.app.auth.CopilotDeviceFlow;
import com.openminis.app.auth.CopilotOAuthManager;
import com.openminis.app.auth.GeminiOAuthManager;
import com.openminis.app.auth.KimiOAuthManager;
import com.openminis.app.auth.OAuthManager;
import com.openminis.app.auth.OpenAIOAuthManager;
import com.openminis.app.auth.XAIOAuthManager;
import com.openminis.app.backup.BackupCredentialRestore;
import com.openminis.app.backup.BackupProviderMerge;
import com.openminis.app.backup.BackupSecrets;
import com.openminis.app.backup.BackupThinkingRuleRecord;
import com.openminis.app.data.db.ProviderAgentLoopIdEntity;
import com.openminis.app.data.db.ProviderConfigDao;
import com.openminis.app.data.db.ProviderConfigMappingKt;
import com.openminis.app.data.db.ProviderConfigMetaEntity;
import com.openminis.app.data.db.ProviderConfigMetaKeys;
import com.openminis.app.data.db.ProviderConfigSnapshot;
import com.openminis.app.data.db.ProviderDatabase;
import com.openminis.app.data.db.ProviderInstanceEntity;
import com.openminis.app.data.db.ProviderModelEntryEntity;
import com.openminis.app.data.db.ProviderModelGroupEntity;
import com.openminis.app.data.db.ProviderThinkingRuleEntity;
import com.openminis.app.data.model.FallbackStrategy;
import com.openminis.app.data.model.ImageEndpointMode;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ModelOverrides;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderCredential;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.model.RoutingStrategy;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.model.SubAgentRoster;
import com.openminis.app.data.model.SystemVoiceIds;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.model.VoiceModalityKt;
import com.openminis.app.data.model.VoiceProviderTemplate;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.mibot.gateway.GatewayHealth;
import com.openminis.app.network.NetworkRuntime;
import com.openminis.app.provider.ModelsDevApi;
import com.openminis.app.provider.anthropic.AnthropicModelsApi;
import com.openminis.app.provider.gemini.GeminiModelsApi;
import com.openminis.app.provider.openai.CodexModelsApi;
import com.openminis.app.provider.openai.OpenAIModelsApi;
import com.openminis.app.provider.openai.OpenAIProvider;
import com.openminis.app.provider.openrouter.OpenRouterModelsApi;
import com.openminis.app.provider.thinking.ThinkingResolveContext;
import com.openminis.app.provider.thinking.ThinkingRule;
import com.openminis.app.provider.thinking.ThinkingRuleCoding;
import com.openminis.app.provider.thinking.ThinkingRuleResolver;
import com.openminis.app.provider.voice.VoiceProviderFactory;
import com.openminis.app.provider.xai.XAIModelsApi;
import com.openminis.app.quota.QuotaStore;
import com.openminis.app.usage.UsageReportBuilder;
import com.openminis.app.util.EncryptedPrefsFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.archivers.zip.UnixStat;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProviderRepository.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 õ\u00012\u00020\u0001:\u000eõ\u0001ö\u0001÷\u0001ø\u0001ù\u0001ú\u0001û\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u000e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010&\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010'J\b\u0010)\u001a\u00020\u001aH\u0002J\u000e\u0010*\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010'J\u0010\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000fH\u0002J\u0016\u0010-\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010.J\r\u0010/\u001a\u00020\rH\u0000¢\u0006\u0002\b0J\u0010\u00101\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u00107\u001a\u00020\u001aH\u0002J\u000e\u00108\u001a\u00020\r2\u0006\u00109\u001a\u000204J\u0006\u0010:\u001a\u00020\rJ\u0010\u0010;\u001a\u00020\u00112\u0006\u00109\u001a\u000204H\u0002J\u000e\u0010<\u001a\u00020\r2\u0006\u00109\u001a\u000204J\u000e\u0010=\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010>\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020@J\u0010\u00109\u001a\u0004\u0018\u0001042\u0006\u0010A\u001a\u00020\u000fJ\u0014\u0010B\u001a\b\u0012\u0004\u0012\u000204032\u0006\u0010C\u001a\u00020DJ\u0014\u0010E\u001a\b\u0012\u0004\u0012\u00020F032\u0006\u0010\u000e\u001a\u00020\u000fJ\u0014\u0010G\u001a\b\u0012\u0004\u0012\u00020F032\u0006\u0010\u000e\u001a\u00020\u000fJ\f\u0010H\u001a\b\u0012\u0004\u0012\u00020F03J\u0018\u0010I\u001a\b\u0012\u0004\u0012\u00020F03*\b\u0012\u0004\u0012\u00020F03H\u0002J\b\u0010P\u001a\u0004\u0018\u00010FJ\b\u0010Q\u001a\u0004\u0018\u00010FJ\u0014\u0010R\u001a\b\u0012\u0004\u0012\u00020F032\u0006\u0010S\u001a\u00020TJ\u0010\u0010U\u001a\u0004\u0018\u00010F2\u0006\u0010S\u001a\u00020TJ\u000e\u0010V\u001a\u00020\u00112\u0006\u00109\u001a\u000204J\u0014\u0010W\u001a\b\u0012\u0004\u0012\u00020F032\u0006\u0010S\u001a\u00020TJ\b\u0010X\u001a\u0004\u0018\u00010FJ\u000e\u0010Y\u001a\u00020\u00112\u0006\u0010Z\u001a\u00020\u000fJ\u001c\u0010[\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020]03J\u000e\u0010^\u001a\u00020\r2\u0006\u0010_\u001a\u00020FJ\u000e\u0010`\u001a\u00020\r2\u0006\u0010_\u001a\u00020FJ\u000e\u0010a\u001a\u00020\r2\u0006\u0010Z\u001a\u00020\u000fJ\u000e\u0010b\u001a\u00020\r2\u0006\u0010S\u001a\u00020TJ\u000e\u0010c\u001a\u00020\r2\u0006\u0010S\u001a\u00020TJ\u000e\u0010d\u001a\u00020\r2\u0006\u0010e\u001a\u00020\u000fJ\u0014\u0010f\u001a\u00020\r2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020\u000f03J\u0014\u0010h\u001a\u00020\r2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020\u000f03J\u000e\u0010i\u001a\u00020\r2\u0006\u0010Z\u001a\u00020\u000fJ\u000e\u0010j\u001a\u00020\r2\u0006\u0010Z\u001a\u00020\u000fJ\u000e\u0010k\u001a\u00020\r2\u0006\u0010e\u001a\u00020\u000fJ\u000e\u0010l\u001a\u00020\r2\u0006\u0010e\u001a\u00020\u000fJ\u0014\u0010m\u001a\u00020\r2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020\u000f03J\u0014\u0010o\u001a\u00020\r2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020\u000f03J\u0014\u0010p\u001a\u00020\r2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020\u000f03J\u0014\u0010q\u001a\u00020\r2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020\u000f03J\f\u0010r\u001a\b\u0012\u0004\u0012\u00020F03J\f\u0010s\u001a\b\u0012\u0004\u0012\u00020F03J\u0018\u0010t\u001a\b\u0012\u0004\u0012\u00020F032\n\b\u0002\u0010u\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010v\u001a\u00020\u00112\u0006\u0010w\u001a\u00020FH\u0002J\u0010\u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010A\u001a\u00020\u000fJ\u0010\u0010{\u001a\u0004\u0018\u00010y2\u0006\u0010A\u001a\u00020\u000fJ\u000e\u0010|\u001a\u00020\r2\u0006\u0010}\u001a\u00020yJ\u000e\u0010~\u001a\u00020\r2\u0006\u0010A\u001a\u00020\u000fJ\u0015\u0010\u007f\u001a\u00020\r2\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f03J\u0007\u0010\u0090\u0001\u001a\u00020\u0011J\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u000fJ&\u0010\u0092\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020F0\u0093\u0001032\n\b\u0002\u0010\u0094\u0001\u001a\u00030\u0095\u0001J\u0016\u0010\u0096\u0001\u001a\t\u0012\u0005\u0012\u00030\u0097\u0001032\u0006\u0010\u000e\u001a\u00020\u000fJ\u0015\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f032\u0006\u0010\u000e\u001a\u00020\u000fJ\u0011\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0007\u0010\u009a\u0001\u001a\u00020\rJ\u0011\u0010\u009b\u0001\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J%\u0010\u009c\u0001\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u009d\u0001\u001a\u00030\u0097\u00012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u000fJ\u0017\u0010\u009e\u0001\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\u000fJ\u001e\u0010\u009f\u0001\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f03J\u0016\u0010 \u0001\u001a\t\u0012\u0005\u0012\u00030\u0097\u0001032\u0006\u0010\u000e\u001a\u00020\u000fJ\t\u0010¡\u0001\u001a\u0004\u0018\u00010\u000fJ\t\u0010¢\u0001\u001a\u0004\u0018\u00010\u000fJ\b\u0010¦\u0001\u001a\u00030§\u0001J\t\u0010¨\u0001\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010©\u0001\u001a\u0011\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020F\u0018\u00010\u0093\u0001J&\u0010ª\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020F0\u0093\u0001032\n\b\u0002\u0010\u0094\u0001\u001a\u00030\u0095\u0001J\b\u0010®\u0001\u001a\u00030¯\u0001J\u0012\u0010°\u0001\u001a\u0004\u0018\u00010\u000f2\u0007\u0010±\u0001\u001a\u00020\u0011J\t\u0010²\u0001\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010³\u0001\u001a\u0011\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020F\u0018\u00010\u0093\u0001J\u000f\u0010´\u0001\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fJ\u000f\u0010µ\u0001\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010¶\u0001\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010·\u0001\u001a\u00020\u0011J\u000e\u0010¸\u0001\u001a\t\u0012\u0005\u0012\u00030¹\u000103J\u0007\u0010º\u0001\u001a\u00020\u0011J\u001b\u0010¾\u0001\u001a\u00030¿\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\t\b\u0002\u0010À\u0001\u001a\u00020\u0011J>\u0010Á\u0001\u001a\u00030Â\u00012\u0006\u00109\u001a\u0002042\t\b\u0002\u0010À\u0001\u001a\u00020\u00112\u0018\b\u0002\u0010Ã\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010Ä\u0001H\u0086@¢\u0006\u0003\u0010Å\u0001J\u0011\u0010Æ\u0001\u001a\u00020\r2\u0006\u00109\u001a\u000204H\u0002J8\u0010Ç\u0001\u001a\u00030È\u00012\u0006\u00109\u001a\u0002042\u0007\u0010À\u0001\u001a\u00020\u00112\u0014\u0010É\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0Ä\u0001H\u0082@¢\u0006\u0003\u0010Å\u0001J4\u0010Ê\u0001\u001a\n\u0012\u0004\u0012\u00020]\u0018\u0001032\u0006\u00109\u001a\u0002042\t\u0010Ë\u0001\u001a\u0004\u0018\u00010\u000f2\u0007\u0010À\u0001\u001a\u00020\u0011H\u0082@¢\u0006\u0003\u0010Ì\u0001J\u0018\u0010Í\u0001\u001a\u00020\r2\u0006\u00109\u001a\u000204H\u0082@¢\u0006\u0003\u0010Î\u0001J\u0010\u0010Ï\u0001\u001a\u00020\r2\u0007\u0010Ð\u0001\u001a\u00020#J\u0010\u0010Ñ\u0001\u001a\u00020\r2\u0007\u0010Ð\u0001\u001a\u00020#J\u0011\u0010Ò\u0001\u001a\u00020\u000f2\u0006\u00109\u001a\u000204H\u0002J\u0018\u0010Ó\u0001\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010Ô\u0001\u001a\u00020\u000fJ\u0011\u0010Õ\u0001\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0011\u0010Ö\u0001\u001a\u0004\u0018\u00010\u000f2\u0006\u00109\u001a\u000204J\u001a\u0010×\u0001\u001a\u0004\u0018\u00010\u000f2\u0006\u00109\u001a\u000204H\u0086@¢\u0006\u0003\u0010Î\u0001J\u000f\u0010Ø\u0001\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0014\u0010Ù\u0001\u001a\u0005\u0018\u00010Ú\u00012\u0006\u00109\u001a\u000204H\u0002J\u0011\u0010Û\u0001\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0012\u0010Ü\u0001\u001a\u0005\u0018\u00010Ý\u00012\u0006\u00109\u001a\u000204J\u0011\u0010Þ\u0001\u001a\u00020\u00112\b\u0010ß\u0001\u001a\u00030Ý\u0001J\u0011\u0010à\u0001\u001a\u00030á\u00012\u0007\u0010â\u0001\u001a\u00020\u001aJ%\u0010ã\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u0095\u0001\u0012\u0005\u0012\u00030\u0095\u00010\u0093\u00012\r\u0010ä\u0001\u001a\b\u0012\u0004\u0012\u00020y03J&\u0010å\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u0095\u0001\u0012\u0005\u0012\u00030\u0095\u00010\u0093\u00012\u000e\u0010æ\u0001\u001a\t\u0012\u0005\u0012\u00030ç\u000103J\u0012\u0010è\u0001\u001a\u0004\u0018\u00010\u000f2\u0007\u0010é\u0001\u001a\u00020\u000fJ,\u0010ê\u0001\u001a\u00030\u0095\u00012\u000f\u0010ë\u0001\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001032\u000f\u0010ì\u0001\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u000103H\u0002J0\u0010í\u0001\u001a\u001f\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u000103\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001030\u0093\u00012\b\u0010î\u0001\u001a\u00030\u0095\u0001H\u0002J0\u0010ï\u0001\u001a\u001f\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u000103\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001030\u0093\u00012\b\u0010ð\u0001\u001a\u00030ñ\u0001H\u0002J\u0015\u0010ò\u0001\u001a\u0005\u0018\u00010ó\u00012\u0007\u0010ô\u0001\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\u001c¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00102\u001a\b\u0012\u0004\u0012\u000204038F¢\u0006\u0006\u001a\u0004\b5\u00106R(\u0010K\u001a\u0004\u0018\u00010\u000f2\b\u0010J\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0017\u0010x\u001a\b\u0012\u0004\u0012\u00020y038F¢\u0006\u0006\u001a\u0004\bz\u00106R+\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u000f2\b\u0010J\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0082\u0001\u0010M\"\u0005\b\u0083\u0001\u0010OR+\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u000f2\b\u0010J\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0085\u0001\u0010M\"\u0005\b\u0086\u0001\u0010OR+\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u000f2\b\u0010J\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0088\u0001\u0010M\"\u0005\b\u0089\u0001\u0010OR+\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u000f2\b\u0010J\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008b\u0001\u0010M\"\u0005\b\u008c\u0001\u0010OR+\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u000f2\b\u0010J\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008e\u0001\u0010M\"\u0005\b\u008f\u0001\u0010OR+\u0010£\u0001\u001a\u0004\u0018\u00010\u000f2\b\u0010J\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¤\u0001\u0010M\"\u0005\b¥\u0001\u0010OR+\u0010«\u0001\u001a\u0004\u0018\u00010\u000f2\b\u0010J\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¬\u0001\u0010M\"\u0005\b\u00ad\u0001\u0010OR\u000f\u0010»\u0001\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010¼\u0001\u001a\u00030½\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006ü\u0001"}, d2 = {"Lcom/openminis/app/data/repository/ProviderRepository;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "json", "Lkotlinx/serialization/json/Json;", "prefs", "Landroid/content/SharedPreferences;", "providerDao", "Lcom/openminis/app/data/db/ProviderConfigDao;", "markInstanceFetched", "", "instanceId", "", "isInstanceStale", "", "invalidateModelCache", "encryptedPrefs", "getEncryptedPrefs", "()Landroid/content/SharedPreferences;", "encryptedPrefs$delegate", "Lkotlin/Lazy;", "_config", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/data/model/ProviderConfig;", "config", "Lkotlinx/coroutines/flow/StateFlow;", "getConfig", "()Lkotlinx/coroutines/flow/StateFlow;", "_configLoaded", "configLoaded", "getConfigLoaded", "loadScope", "Lkotlinx/coroutines/CoroutineScope;", "configLoadComplete", "Lkotlinx/coroutines/CompletableDeferred;", "awaitConfigLoaded", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "configLock", "loadConfig", "loadConfigSuspending", "hashJsonMirror", "str", "persistToDbAndMirror", "(Lcom/openminis/app/data/model/ProviderConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureConfigLoaded", "ensureConfigLoaded$app_githubDebug", "saveConfig", "instances", "", "Lcom/openminis/app/data/model/ProviderInstance;", "getInstances", "()Ljava/util/List;", "workingCopy", "addInstance", "instance", "ensureVoiceTemplateModels", "isThirdPartyOpenAICompat", "updateInstance", "removeInstance", "setImageEndpointResolved", "endpoint", "Lcom/openminis/app/data/model/ImageEndpointMode;", "id", "enabledInstances", "providerType", "Lcom/openminis/app/data/model/ProviderType;", "entriesFor", "Lcom/openminis/app/data/model/ModelEntry;", "visibleEntries", "allVisibleEntries", "sortedByReleaseRank", "value", "lastUsedEntryId", "getLastUsedEntryId", "()Ljava/lang/String;", "setLastUsedEntryId", "(Ljava/lang/String;)V", "lastUsedVisibleEntry", "newestProviderNewestTextEntry", "enabledMemberEntries", "group", "Lcom/openminis/app/data/model/ModelGroup;", "firstEnabledMemberEntry", "hasAnyCredential", "availableMemberEntries", "resolveTitleSubEntry", "isEntryProviderEnabled", "entryId", "replaceEntries", "models", "Lcom/openminis/app/data/model/LLMModel;", "addEntry", "entry", "updateEntry", "removeEntry", "addGroup", "updateGroup", "removeGroup", "groupId", "setAgentLoopEntryIds", "ids", "setAgentLoopGroupIds", "addAgentLoopEntry", "removeAgentLoopEntry", "addAgentLoopGroup", "removeAgentLoopGroup", "reorderAgentLoopEntries", "newOrder", "reorderAgentLoopGroups", "reorderInstances", "reorderModelGroups", "resolvedAgentLoopEntries", "resolvedModelUseEntries", "imageGenerationEntries", "preferredEntryId", "isMediaGenerator", "e", "subAgents", "Lcom/openminis/app/data/model/SubAgentDefinition;", "getSubAgents", "subAgent", "upsertSubAgent", "def", "deleteSubAgent", "reorderSubAgents", "orderedIds", "defaultPrimaryGroupId", "getDefaultPrimaryGroupId", "setDefaultPrimaryGroupId", "defaultSubGroupId", "getDefaultSubGroupId", "setDefaultSubGroupId", "voiceInputGroupId", "getVoiceInputGroupId", "setVoiceInputGroupId", "voiceOutputGroupId", "getVoiceOutputGroupId", "setVoiceOutputGroupId", "visionGroupId", "getVisionGroupId", "setVisionGroupId", "hasVisionGroupConfigured", "visionGroupName", "resolveVisionCandidates", "Lkotlin/Pair;", "loadBalanceSeed", "", "thinkingRules", "Lcom/openminis/app/provider/thinking/ThinkingRule;", "thinkingRuleIds", "firstModelId", "loadAllThinkingRulesIntoCache", "republishThinkingCache", "saveThinkingRule", "rule", "deleteThinkingRule", "reorderThinkingRules", "builtInThinkingRulesForDisplay", "ensureDefaultVoiceInputGroup", "ensureDefaultVoiceOutputGroup", "voiceInputOverrideEntryId", "getVoiceInputOverrideEntryId", "setVoiceInputOverrideEntryId", "resolveVoiceInputChoice", "Lcom/openminis/app/data/repository/ProviderRepository$VoiceInputChoice;", "voiceInputGroupName", "resolveVoiceInputEntry", "resolveVoiceInputCandidates", "voiceOutputOverrideEntryId", "getVoiceOutputOverrideEntryId", "setVoiceOutputOverrideEntryId", "resolveVoiceOutputChoice", "Lcom/openminis/app/data/repository/ProviderRepository$VoiceOutputChoice;", "activeVoiceGroupMemberId", "output", "voiceOutputGroupName", "resolveVoiceOutputEntry", "hasVoiceModels", "isVoiceShadowDisabled", "setVoiceShadowDisabled", UiStates.DISABLED, "shadowVoiceProviders", "Lcom/openminis/app/data/repository/ProviderRepository$ShadowVoiceProvider;", "hasFoldedShadowDuplicates", "repositoryScope", "modelReconciler", "Lcom/openminis/app/data/repository/ModelReconciler;", "triggerAsyncModelReconcile", "Lkotlinx/coroutines/Job;", "forceRefresh", "refreshModels", "Lcom/openminis/app/data/repository/ProviderRepository$ModelRefreshOutcome;", "onVendorError", "Lkotlin/Function1;", "(Lcom/openminis/app/data/model/ProviderInstance;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addMissingBuiltInModels", "refreshModelsInner", "Lcom/openminis/app/data/repository/ProviderRepository$ModelRefreshSource;", "reportVendorError", "discoverCodexModels", "accessToken", "(Lcom/openminis/app/data/model/ProviderInstance;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "autoRefreshModels", "(Lcom/openminis/app/data/model/ProviderInstance;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "triggerBackgroundRefreshIfStale", "scope", "refreshAllModelsIfNeeded", "modelsDevBaseURL", "saveApiKey", "key", "loadApiKey", "usableApiKey", "requestCredential", "deleteApiKey", "oauthManagerFor", "Lcom/openminis/app/auth/OAuthManager;", "exportInstanceJSON", "collectBackupProviderSecret", "Lcom/openminis/app/backup/BackupSecrets$ProviderSecret;", "restoreBackupProviderSecret", "secret", "mergeBackupProviderConfig", "Lcom/openminis/app/data/repository/ProviderRepository$RestoreMergeOutcome;", "remote", "restoreBackupSubAgents", "incoming", "restoreBackupThinkingRules", "rules", "Lcom/openminis/app/backup/BackupThinkingRuleRecord;", "importInstanceJSON", "jsonStr", "modalityBitfieldFromLists", "inputs", "outputs", "modalityListsFromBitfield", "bits", "readModalitiesWithBitfieldFallback", "obj", "Lorg/json/JSONObject;", "thinkingLevelFromWire", "Lcom/openminis/app/data/model/ThinkingLevel;", "raw", "Companion", "VoiceInputChoice", "VoiceOutputChoice", "ShadowVoiceProvider", "ModelRefreshSource", "ModelRefreshOutcome", "RestoreMergeOutcome", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderRepository {
    private static final String KEY_LAST_USED_ENTRY = "lastUsedModelEntryId";
    private static final long MODELS_REFRESH_WINDOW_MS = 21600000;
    public static final long MODEL_ABSENCE_GRACE_MS = 604800000;
    private static final long MODEL_CACHE_TTL_MS = 86400000;
    private static final String SUB_AGENT_LOG = "SubAgents";
    private final MutableStateFlow<ProviderConfig> _config;
    private final MutableStateFlow<Boolean> _configLoaded;
    private final StateFlow<ProviderConfig> config;
    private final CompletableDeferred<Unit> configLoadComplete;
    private final StateFlow<Boolean> configLoaded;
    private final Object configLock;
    private final Context context;

    /* JADX INFO: renamed from: encryptedPrefs$delegate, reason: from kotlin metadata */
    private final Lazy encryptedPrefs;
    private final Json json;
    private final CoroutineScope loadScope;
    private final ModelReconciler modelReconciler;
    private final SharedPreferences prefs;
    private final ProviderConfigDao providerDao;
    private final CoroutineScope repositoryScope;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProviderType.values().length];
            try {
                iArr[ProviderType.anthropic.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ProviderType.gemini.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ProviderType.openAI.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ProviderType.openAIResponses.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ProviderType.openRouter.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ProviderType.xAI.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[ProviderType.kimiCode.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[ProviderType.githubCopilot.ordinal()] = 8;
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

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ProviderRepository$discoverCodexModels$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository", f = "ProviderRepository.kt", i = {0, 0}, l = {2986}, m = "discoverCodexModels", n = {"instance", "forceRefresh"}, s = {"L$0", "Z$0"})
    static final class C15251 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C15251(Continuation<? super C15251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProviderRepository.this.discoverCodexModels(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ProviderRepository$loadConfigSuspending$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository", f = "ProviderRepository.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6}, l = {370, 385, 386, 387, 388, 389, 428}, m = "loadConfigSuspending", n = {"this", "rawJson", "daoReadFailed", "this", "rawJson", "daoReadFailed", "this", "rawJson", "daoReadFailed", "this", "rawJson", "daoReadFailed", "this", "rawJson", "daoReadFailed", "this", "rawJson", "daoReadFailed", "this", "parsed"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1"})
    static final class C15271 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C15271(Continuation<? super C15271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProviderRepository.this.loadConfigSuspending(this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ProviderRepository$persistToDbAndMirror$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository", f = "ProviderRepository.kt", i = {0, 0, 0}, l = {534}, m = "persistToDbAndMirror", n = {"this", "mirrorStr", "snapshot"}, s = {"L$0", "L$1", "L$2"})
    static final class C15281 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C15281(Continuation<? super C15281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProviderRepository.this.persistToDbAndMirror(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ProviderRepository$refreshModelsInner$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository", f = "ProviderRepository.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9}, l = {2685, 2698, 2728, 2761, 2768, 2777, 2780, 2813, 2834, 2858}, m = "refreshModelsInner", n = {"this", "instance", "reportVendorError", "forceRefresh", "this", "instance", "reportVendorError", "apiKey", "forceRefresh", "this", "instance", "reportVendorError", "apiKey", "forceRefresh", "this", "instance", "reportVendorError", "forceRefresh", "isThirdParty", "this", "instance", "reportVendorError", "forceRefresh", "isThirdParty", "this", "instance", "reportVendorError", "forceRefresh", "isThirdParty", "this", "instance", "reportVendorError", "forceRefresh", "isThirdParty", "this", "instance", "reportVendorError", "forceRefresh", "isThirdParty", "this", "instance", "reportVendorError", "forceRefresh", "isThirdParty", "this", "instance", "reportVendorError", "forceRefresh", "isThirdParty"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0"})
    static final class C15301 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C15301(Continuation<? super C15301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProviderRepository.this.refreshModelsInner(null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ProviderRepository$requestCredential$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository", f = "ProviderRepository.kt", i = {0, 0, 0}, l = {3225}, m = "requestCredential", n = {"this", "instance", "apiKey"}, s = {"L$0", "L$1", "L$2"})
    static final class C15321 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C15321(Continuation<? super C15321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProviderRepository.this.requestCredential(null, this);
        }
    }

    public ProviderRepository(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderRepository.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        SharedPreferences sharedPreferences = this.context.getSharedPreferences("provider_config", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
        this.providerDao = ProviderDatabase.INSTANCE.getInstance(this.context).providerConfigDao();
        this.encryptedPrefs = LazyKt.lazy(new Function0() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProviderRepository.encryptedPrefs_delegate$lambda$1(this.f$0);
            }
        });
        this._config = StateFlowKt.MutableStateFlow(new ProviderConfig(null, null, null, null, null, null, null, null, null, null, null, 0L, UnixStat.PERM_MASK, null));
        this.config = FlowKt.asStateFlow(this._config);
        this._configLoaded = StateFlowKt.MutableStateFlow(false);
        this.configLoaded = FlowKt.asStateFlow(this._configLoaded);
        this.loadScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.configLoadComplete = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        BuildersKt__Builders_commonKt.launch$default(this.loadScope, null, null, new AnonymousClass1(null), 3, null);
        this.configLock = new Object();
        this.repositoryScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.modelReconciler = new ModelReconciler(this.repositoryScope, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderRepository.modelReconciler$lambda$233(this.f$0, (String) obj);
            }
        }, new ProviderRepository$modelReconciler$2(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        Json.setCoerceInputValues(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J\u0010\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/data/repository/ProviderRepository$Companion;", "", "<init>", "()V", "SUB_AGENT_LOG", "", "MODEL_CACHE_TTL_MS", "", "MODELS_REFRESH_WINDOW_MS", "MODEL_ABSENCE_GRACE_MS", "lastFetchKey", "instanceId", "KEY_LAST_USED_ENTRY", "normalizedShadowKey", "baseURL", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String lastFetchKey(String instanceId) {
            return "modelsLastFetchAt_" + instanceId;
        }

        public final String normalizedShadowKey(String baseURL) {
            String string;
            if (baseURL == null || (string = StringsKt.trim((CharSequence) baseURL).toString()) == null) {
                return "";
            }
            String s = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(s, "toLowerCase(...)");
            if (s == null) {
                return "";
            }
            while (StringsKt.endsWith$default(s, "/", false, 2, (Object) null)) {
                s = StringsKt.dropLast(s, 1);
            }
            if (StringsKt.endsWith$default(s, "/v1", false, 2, (Object) null)) {
                s = StringsKt.dropLast(s, 3);
            }
            while (StringsKt.endsWith$default(s, "/", false, 2, (Object) null)) {
                s = StringsKt.dropLast(s, 1);
            }
            return s;
        }
    }

    private final void markInstanceFetched(String instanceId) {
        this.prefs.edit().putLong(INSTANCE.lastFetchKey(instanceId), System.currentTimeMillis()).apply();
    }

    private final boolean isInstanceStale(String instanceId) {
        long last = this.prefs.getLong(INSTANCE.lastFetchKey(instanceId), 0L);
        return last == 0 || System.currentTimeMillis() - last > 86400000;
    }

    public final void invalidateModelCache(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        this.prefs.edit().remove(INSTANCE.lastFetchKey(instanceId)).apply();
    }

    private final SharedPreferences getEncryptedPrefs() {
        return (SharedPreferences) this.encryptedPrefs.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences encryptedPrefs_delegate$lambda$1(ProviderRepository this$0) {
        return EncryptedPrefsFactory.INSTANCE.safeCreate(this$0.context, "provider_secrets");
    }

    public final StateFlow<ProviderConfig> getConfig() {
        return this.config;
    }

    public final StateFlow<Boolean> getConfigLoaded() {
        return this.configLoaded;
    }

    public final Object awaitConfigLoaded(Continuation<? super Unit> continuation) {
        Object objAwait = this.configLoadComplete.await(continuation);
        return objAwait == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ProviderRepository$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository$1", f = "ProviderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProviderRepository.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Ref.BooleanRef adoptedByAsyncLoader = new Ref.BooleanRef();
                    try {
                        ProviderConfig loaded = ProviderRepository.this.loadConfig();
                        Object obj2 = ProviderRepository.this.configLock;
                        ProviderRepository providerRepository = ProviderRepository.this;
                        synchronized (obj2) {
                            if (!((Boolean) providerRepository._configLoaded.getValue()).booleanValue()) {
                                providerRepository._config.setValue(loaded);
                                providerRepository._configLoaded.setValue(Boxing.boxBoolean(true));
                                adoptedByAsyncLoader.element = true;
                                Log.i(ModelReconciler.TAG, "[ProviderStore] async loader adopted " + loaded.getInstances().size() + " instances");
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                        if (adoptedByAsyncLoader.element) {
                            ProviderRepository.this.loadAllThinkingRulesIntoCache();
                        }
                    } catch (Exception e) {
                        Log.e(ModelReconciler.TAG, "[ProviderStore] initial load failed; leaving config unloaded for retry: " + e.getMessage());
                    }
                    if (!ProviderRepository.this.configLoadComplete.isCompleted()) {
                        ProviderRepository.this.configLoadComplete.complete(Unit.INSTANCE);
                    }
                    try {
                        ProviderRepository.this.ensureVoiceTemplateModels();
                        break;
                    } catch (Exception e2) {
                        Log.w(ModelReconciler.TAG, "[Voice] ensureVoiceTemplateModels failed: " + e2.getMessage());
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ProviderRepository$loadConfig$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/model/ProviderConfig;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository$loadConfig$1", f = "ProviderRepository.kt", i = {}, l = {337}, m = "invokeSuspend", n = {}, s = {})
    static final class C15261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ProviderConfig>, Object> {
        int label;

        C15261(Continuation<? super C15261> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProviderRepository.this.new C15261(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ProviderConfig> continuation) {
            return ((C15261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws NoSuchAlgorithmException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objLoadConfigSuspending = ProviderRepository.this.loadConfigSuspending(this);
                    return objLoadConfigSuspending == coroutine_suspended ? coroutine_suspended : objLoadConfigSuspending;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProviderConfig loadConfig() {
        return (ProviderConfig) BuildersKt__BuildersKt.runBlocking$default(null, new C15261(null), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:105:0x02b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:107:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:109:0x02be  */
    /* JADX WARN: Code duplicated, block: B:110:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:121:0x0339 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:122:0x033a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0367  */
    /* JADX WARN: Code duplicated, block: B:135:0x0387  */
    /* JADX WARN: Code duplicated, block: B:141:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:142:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:145:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:149:0x0426  */
    /* JADX WARN: Code duplicated, block: B:151:0x044b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x044d  */
    /* JADX WARN: Code duplicated, block: B:154:0x046c  */
    /* JADX WARN: Code duplicated, block: B:156:0x0323 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x02ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x039a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x023e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0243 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0141  */
    /* JADX WARN: Code duplicated, block: B:54:0x0144  */
    /* JADX WARN: Code duplicated, block: B:55:0x0149  */
    /* JADX WARN: Code duplicated, block: B:58:0x0178 A[Catch: Exception -> 0x00e1, TRY_ENTER, TryCatch #7 {Exception -> 0x00e1, blocks: (B:18:0x0065, B:77:0x0204, B:78:0x0222, B:80:0x0228, B:85:0x0246, B:87:0x024b, B:89:0x0251, B:73:0x01df, B:31:0x00c4, B:34:0x00db, B:61:0x0189, B:58:0x0178), top: B:158:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0188 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x019e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x019f  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x01db A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:75:0x01fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0228 A[Catch: Exception -> 0x00e1, TryCatch #7 {Exception -> 0x00e1, blocks: (B:18:0x0065, B:77:0x0204, B:78:0x0222, B:80:0x0228, B:85:0x0246, B:87:0x024b, B:89:0x0251, B:73:0x01df, B:31:0x00c4, B:34:0x00db, B:61:0x0189, B:58:0x0178), top: B:158:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:83:0x023f A[LOOP:1: B:78:0x0222->B:83:0x023f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x024b A[Catch: Exception -> 0x00e1, TryCatch #7 {Exception -> 0x00e1, blocks: (B:18:0x0065, B:77:0x0204, B:78:0x0222, B:80:0x0228, B:85:0x0246, B:87:0x024b, B:89:0x0251, B:73:0x01df, B:31:0x00c4, B:34:0x00db, B:61:0x0189, B:58:0x0178), top: B:158:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0250  */
    /* JADX WARN: Code duplicated, block: B:95:0x0285  */
    /* JADX WARN: Code duplicated, block: B:98:0x029e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x02a0  */
    public final Object loadConfigSuspending(Continuation<? super ProviderConfig> continuation) throws NoSuchAlgorithmException {
        C15271 c15271;
        int i;
        int iIntValue;
        int instanceCount;
        int length;
        ProviderRepository providerRepository;
        int i2;
        Pair pair;
        Object objLoadInstances;
        String rawJson;
        ProviderRepository providerRepository2;
        List list;
        Object objLoadEntries;
        List list2;
        ProviderRepository providerRepository3;
        ProviderRepository providerRepository4;
        List list3;
        Object objLoadGroups;
        ProviderRepository providerRepository5;
        List list4;
        Object obj;
        List list5;
        Object objLoadAgentLoopIds;
        List list6;
        List list7;
        int i3;
        Pair pair2;
        List list8;
        Object objLoadMeta;
        List list9;
        List list10;
        List list11;
        List list12;
        ProviderConfig dbConfig;
        String dbHashStored;
        ProviderConfig providerConfig;
        ProviderConfig parsed;
        ProviderConfig parsed2;
        Object objPersistToDbAndMirror;
        String p0;
        int i4;
        String strTake;
        String strTake2;
        Iterator it;
        int i5;
        Object element$iv;
        ProviderConfigMetaEntity providerConfigMetaEntity;
        String storedHash;
        ProviderConfig mirrored;
        String legacyLastUsed;
        Iterator it2;
        Object element$iv2;
        ModelEntry it3;
        String strCompositeEntryKey;
        String rewritten;
        Object objInstanceCount;
        if (continuation instanceof C15271) {
            c15271 = (C15271) continuation;
            if ((c15271.label & Integer.MIN_VALUE) != 0) {
                c15271.label -= Integer.MIN_VALUE;
            } else {
                c15271 = new C15271(continuation);
            }
        } else {
            c15271 = new C15271(continuation);
        }
        C15271 c15272 = c15271;
        Object $result = c15272.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (c15272.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        providerRepository2 = this;
                        rawJson = providerRepository2.prefs.getString("config", null);
                        i = 0;
                        ProviderConfigDao providerConfigDao = providerRepository2.providerDao;
                        c15272.L$0 = providerRepository2;
                        c15272.L$1 = rawJson;
                        c15272.I$0 = 0;
                        c15272.label = 1;
                        objInstanceCount = providerConfigDao.instanceCount(c15272);
                        if (objInstanceCount == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        iIntValue = ((Number) objInstanceCount).intValue();
                        instanceCount = iIntValue;
                        boolean z = i != 0;
                        if (rawJson != 0) {
                            length = rawJson.length();
                        } else {
                            length = -1;
                        }
                        Log.i(ModelReconciler.TAG, "[ProviderStore] load: dbInstances=" + instanceCount + " daoFailed=" + z + " mirrorBytes=" + length);
                        if (instanceCount > 0) {
                            ProviderConfigDao providerConfigDao2 = providerRepository2.providerDao;
                            c15272.L$0 = providerRepository2;
                            c15272.L$1 = rawJson;
                            c15272.I$0 = i;
                            c15272.label = 2;
                            objLoadInstances = providerConfigDao2.loadInstances(c15272);
                            if (objLoadInstances == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            list = (List) objLoadInstances;
                            ProviderConfigDao providerConfigDao3 = providerRepository2.providerDao;
                            c15272.L$0 = providerRepository2;
                            c15272.L$1 = rawJson;
                            c15272.L$2 = list;
                            c15272.I$0 = i;
                            c15272.label = 3;
                            objLoadEntries = providerConfigDao3.loadEntries(c15272);
                            if (objLoadEntries == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ProviderRepository providerRepository6 = providerRepository2;
                            list2 = list;
                            providerRepository3 = providerRepository6;
                            try {
                                list3 = (List) objLoadEntries;
                                ProviderConfigDao providerConfigDao4 = providerRepository3.providerDao;
                                c15272.L$0 = providerRepository3;
                                c15272.L$1 = rawJson;
                                c15272.L$2 = list2;
                                c15272.L$3 = list3;
                                c15272.I$0 = i;
                                c15272.label = 4;
                                objLoadGroups = providerConfigDao4.loadGroups(c15272);
                                if (objLoadGroups == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                providerRepository5 = providerRepository3;
                                list4 = list3;
                                obj = objLoadGroups;
                                list5 = (List) obj;
                                ProviderConfigDao providerConfigDao5 = providerRepository5.providerDao;
                                c15272.L$0 = providerRepository5;
                                c15272.L$1 = rawJson;
                                c15272.L$2 = list2;
                                c15272.L$3 = list4;
                                c15272.L$4 = list5;
                                c15272.I$0 = i;
                                c15272.label = 5;
                                objLoadAgentLoopIds = providerConfigDao5.loadAgentLoopIds(c15272);
                                if (objLoadAgentLoopIds == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                list6 = list2;
                                providerRepository4 = providerRepository5;
                                list7 = list5;
                                list8 = (List) objLoadAgentLoopIds;
                                ProviderConfigDao providerConfigDao6 = providerRepository4.providerDao;
                                c15272.L$0 = providerRepository4;
                                c15272.L$1 = rawJson;
                                c15272.L$2 = list6;
                                c15272.L$3 = list4;
                                c15272.L$4 = list7;
                                c15272.L$5 = list8;
                                c15272.I$0 = i;
                                c15272.label = 6;
                                objLoadMeta = providerConfigDao6.loadMeta(c15272);
                                if (objLoadMeta == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                list9 = list4;
                                list10 = list8;
                                list11 = list7;
                                list12 = list6;
                                ProviderConfigSnapshot snapshot = new ProviderConfigSnapshot(list12, list9, list11, list10, (List) objLoadMeta);
                                ProviderConfig cfg = ProviderConfigMappingKt.toProviderConfig(snapshot, providerRepository4.json);
                                Iterable $this$firstOrNull$iv = snapshot.getMeta();
                                it = $this$firstOrNull$iv.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        element$iv = it.next();
                                        i5 = i;
                                        if (!Intrinsics.areEqual(((ProviderConfigMetaEntity) element$iv).getKey(), ProviderConfigMetaKeys.JSON_SYNC_HASH)) {
                                            i = i5;
                                        }
                                    } else {
                                        i5 = i;
                                        element$iv = null;
                                    }
                                }
                                providerConfigMetaEntity = (ProviderConfigMetaEntity) element$iv;
                                if (providerConfigMetaEntity != null) {
                                    storedHash = providerConfigMetaEntity.getValue();
                                } else {
                                    storedHash = null;
                                }
                                pair2 = TuplesKt.to(cfg, storedHash);
                                i3 = i5;
                                providerRepository = providerRepository4;
                                Pair pair3 = pair2;
                                i2 = i3;
                                pair = pair3;
                            } catch (Exception e) {
                                e = e;
                                providerRepository4 = providerRepository3;
                                Log.w(ModelReconciler.TAG, "[ProviderStore] DB load failed, falling back to JSON: " + e.getMessage());
                                i3 = 1;
                                pair2 = TuplesKt.to(null, null);
                            }
                        } else {
                            providerRepository = providerRepository2;
                            i2 = i;
                            pair = TuplesKt.to(null, null);
                        }
                        dbConfig = (ProviderConfig) pair.component1();
                        dbHashStored = (String) pair.component2();
                        if (dbConfig != null) {
                            if (rawJson != null) {
                                String p1 = rawJson;
                                p0 = providerRepository.hashJsonMirror(p1);
                            } else {
                                p0 = null;
                            }
                            if (Intrinsics.areEqual(p0, dbHashStored)) {
                                return dbConfig;
                            }
                            if (dbHashStored != null) {
                                i4 = 8;
                                strTake = StringsKt.take(dbHashStored, 8);
                            } else {
                                i4 = 8;
                                strTake = null;
                            }
                            if (p0 != null) {
                                strTake2 = StringsKt.take(p0, i4);
                            } else {
                                strTake2 = null;
                            }
                            Log.i(ModelReconciler.TAG, "[ProviderStore] hash mismatch (stored=" + strTake + " live=" + strTake2 + ") — re-importing JSON mirror");
                        }
                        if (rawJson != null) {
                            try {
                                Json this_$iv = providerRepository.json;
                                this_$iv.getSerializersModule();
                                providerConfig = (ProviderConfig) this_$iv.decodeFromString(ProviderConfig.INSTANCE.serializer(), rawJson);
                            } catch (Exception e2) {
                                Log.w(ModelReconciler.TAG, "[ProviderStore] JSON decode failed: " + e2.getMessage());
                                providerConfig = null;
                            }
                            parsed = providerConfig;
                            if (parsed != null) {
                                try {
                                    c15272.L$0 = providerRepository;
                                    c15272.L$1 = parsed;
                                    c15272.L$2 = null;
                                    c15272.L$3 = null;
                                    c15272.L$4 = null;
                                    c15272.L$5 = null;
                                    c15272.label = 7;
                                    objPersistToDbAndMirror = providerRepository.persistToDbAndMirror(parsed, c15272);
                                    if (objPersistToDbAndMirror == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    parsed2 = parsed;
                                    mirrored = (ProviderConfig) objPersistToDbAndMirror;
                                    legacyLastUsed = providerRepository.prefs.getString(KEY_LAST_USED_ENTRY, null);
                                    if (legacyLastUsed != null && !StringsKt.contains$default((CharSequence) legacyLastUsed, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null)) {
                                        Iterable $this$firstOrNull$iv2 = parsed2.getModelEntries();
                                        it2 = $this$firstOrNull$iv2.iterator();
                                        do {
                                            if (it2.hasNext()) {
                                                element$iv2 = it2.next();
                                            } else {
                                                element$iv2 = null;
                                            }
                                            it3 = (ModelEntry) element$iv2;
                                            if (it3 != null) {
                                                strCompositeEntryKey = ProviderConfigMappingKt.compositeEntryKey(it3.getProviderInstanceId(), it3.getBaseModel().getId());
                                            } else {
                                                strCompositeEntryKey = null;
                                            }
                                            rewritten = strCompositeEntryKey;
                                            if (rewritten != null) {
                                                providerRepository.prefs.edit().putString(KEY_LAST_USED_ENTRY, rewritten).apply();
                                                Log.i(ModelReconciler.TAG, "[ProviderStore] lastUsedEntryId rewritten " + StringsKt.take(legacyLastUsed, 8) + " → " + rewritten);
                                            }
                                        } while (!Intrinsics.areEqual(((ModelEntry) element$iv2).getUuid(), legacyLastUsed));
                                        it3 = (ModelEntry) element$iv2;
                                        if (it3 != null) {
                                            strCompositeEntryKey = ProviderConfigMappingKt.compositeEntryKey(it3.getProviderInstanceId(), it3.getBaseModel().getId());
                                        } else {
                                            strCompositeEntryKey = null;
                                        }
                                        rewritten = strCompositeEntryKey;
                                        if (rewritten != null) {
                                            providerRepository.prefs.edit().putString(KEY_LAST_USED_ENTRY, rewritten).apply();
                                            Log.i(ModelReconciler.TAG, "[ProviderStore] lastUsedEntryId rewritten " + StringsKt.take(legacyLastUsed, 8) + " → " + rewritten);
                                        }
                                    }
                                    Log.i(ModelReconciler.TAG, "[ProviderStore] migrated/synced " + mirrored.getInstances().size() + " instances " + mirrored.getModelEntries().size() + " entries from JSON → Room");
                                    return mirrored;
                                } catch (Exception e3) {
                                    e = e3;
                                    parsed2 = parsed;
                                    Log.w(ModelReconciler.TAG, "[ProviderStore] JSON→DB import failed: " + e.getMessage());
                                    mirrored = parsed2;
                                }
                            }
                            break;
                        }
                        if (dbConfig != null) {
                            Log.w(ModelReconciler.TAG, "[ProviderStore] mirror unreadable + re-import failed; keeping " + dbConfig.getInstances().size() + " DB instances as authoritative");
                            return dbConfig;
                        }
                        if (i2 == 0) {
                            return new ProviderConfig(null, null, null, null, null, null, null, null, null, null, null, 0L, UnixStat.PERM_MASK, null);
                        }
                        Log.e(ModelReconciler.TAG, "[ProviderStore] REFUSING empty config — DB read failed and JSON mirror unusable; not overwriting a possibly-populated store");
                        throw new IllegalStateException("Provider store unreadable (DB read failed, JSON mirror unusable) — refusing to load an empty config that would overwrite existing providers");
                    case 1:
                        i = c15272.I$0;
                        rawJson = (String) c15272.L$1;
                        providerRepository2 = (ProviderRepository) c15272.L$0;
                        ResultKt.throwOnFailure($result);
                        objInstanceCount = $result;
                        iIntValue = ((Number) objInstanceCount).intValue();
                        instanceCount = iIntValue;
                        if (i != 0) {
                        }
                        if (rawJson != 0) {
                            length = rawJson.length();
                        } else {
                            length = -1;
                        }
                        Log.i(ModelReconciler.TAG, "[ProviderStore] load: dbInstances=" + instanceCount + " daoFailed=" + z + " mirrorBytes=" + length);
                        if (instanceCount > 0) {
                            ProviderConfigDao providerConfigDao7 = providerRepository2.providerDao;
                            c15272.L$0 = providerRepository2;
                            c15272.L$1 = rawJson;
                            c15272.I$0 = i;
                            c15272.label = 2;
                            objLoadInstances = providerConfigDao7.loadInstances(c15272);
                            if (objLoadInstances == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            list = (List) objLoadInstances;
                            ProviderConfigDao providerConfigDao8 = providerRepository2.providerDao;
                            c15272.L$0 = providerRepository2;
                            c15272.L$1 = rawJson;
                            c15272.L$2 = list;
                            c15272.I$0 = i;
                            c15272.label = 3;
                            objLoadEntries = providerConfigDao8.loadEntries(c15272);
                            if (objLoadEntries == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ProviderRepository providerRepository7 = providerRepository2;
                            list2 = list;
                            providerRepository3 = providerRepository7;
                            list3 = (List) objLoadEntries;
                            ProviderConfigDao providerConfigDao9 = providerRepository3.providerDao;
                            c15272.L$0 = providerRepository3;
                            c15272.L$1 = rawJson;
                            c15272.L$2 = list2;
                            c15272.L$3 = list3;
                            c15272.I$0 = i;
                            c15272.label = 4;
                            objLoadGroups = providerConfigDao9.loadGroups(c15272);
                            if (objLoadGroups == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            providerRepository5 = providerRepository3;
                            list4 = list3;
                            obj = objLoadGroups;
                            list5 = (List) obj;
                            ProviderConfigDao providerConfigDao10 = providerRepository5.providerDao;
                            c15272.L$0 = providerRepository5;
                            c15272.L$1 = rawJson;
                            c15272.L$2 = list2;
                            c15272.L$3 = list4;
                            c15272.L$4 = list5;
                            c15272.I$0 = i;
                            c15272.label = 5;
                            objLoadAgentLoopIds = providerConfigDao10.loadAgentLoopIds(c15272);
                            if (objLoadAgentLoopIds == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            list6 = list2;
                            providerRepository4 = providerRepository5;
                            list7 = list5;
                            list8 = (List) objLoadAgentLoopIds;
                            ProviderConfigDao providerConfigDao11 = providerRepository4.providerDao;
                            c15272.L$0 = providerRepository4;
                            c15272.L$1 = rawJson;
                            c15272.L$2 = list6;
                            c15272.L$3 = list4;
                            c15272.L$4 = list7;
                            c15272.L$5 = list8;
                            c15272.I$0 = i;
                            c15272.label = 6;
                            objLoadMeta = providerConfigDao11.loadMeta(c15272);
                            if (objLoadMeta == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            list9 = list4;
                            list10 = list8;
                            list11 = list7;
                            list12 = list6;
                            ProviderConfigSnapshot snapshot2 = new ProviderConfigSnapshot(list12, list9, list11, list10, (List) objLoadMeta);
                            ProviderConfig cfg2 = ProviderConfigMappingKt.toProviderConfig(snapshot2, providerRepository4.json);
                            Iterable $this$firstOrNull$iv3 = snapshot2.getMeta();
                            it = $this$firstOrNull$iv3.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    element$iv = it.next();
                                    i5 = i;
                                    if (!Intrinsics.areEqual(((ProviderConfigMetaEntity) element$iv).getKey(), ProviderConfigMetaKeys.JSON_SYNC_HASH)) {
                                        i = i5;
                                    }
                                } else {
                                    i5 = i;
                                    element$iv = null;
                                }
                            }
                            providerConfigMetaEntity = (ProviderConfigMetaEntity) element$iv;
                            if (providerConfigMetaEntity != null) {
                                storedHash = providerConfigMetaEntity.getValue();
                            } else {
                                storedHash = null;
                            }
                            pair2 = TuplesKt.to(cfg2, storedHash);
                            i3 = i5;
                            providerRepository = providerRepository4;
                            Pair pair4 = pair2;
                            i2 = i3;
                            pair = pair4;
                        } else {
                            providerRepository = providerRepository2;
                            i2 = i;
                            pair = TuplesKt.to(null, null);
                        }
                        dbConfig = (ProviderConfig) pair.component1();
                        dbHashStored = (String) pair.component2();
                        if (dbConfig != null) {
                            if (rawJson != null) {
                                String p2 = rawJson;
                                p0 = providerRepository.hashJsonMirror(p2);
                            } else {
                                p0 = null;
                            }
                            if (Intrinsics.areEqual(p0, dbHashStored)) {
                                return dbConfig;
                            }
                            if (dbHashStored != null) {
                                i4 = 8;
                                strTake = StringsKt.take(dbHashStored, 8);
                            } else {
                                i4 = 8;
                                strTake = null;
                            }
                            if (p0 != null) {
                                strTake2 = StringsKt.take(p0, i4);
                            } else {
                                strTake2 = null;
                            }
                            Log.i(ModelReconciler.TAG, "[ProviderStore] hash mismatch (stored=" + strTake + " live=" + strTake2 + ") — re-importing JSON mirror");
                        }
                        if (rawJson != null) {
                            Json this_$iv2 = providerRepository.json;
                            this_$iv2.getSerializersModule();
                            providerConfig = (ProviderConfig) this_$iv2.decodeFromString(ProviderConfig.INSTANCE.serializer(), rawJson);
                            parsed = providerConfig;
                            if (parsed != null) {
                                c15272.L$0 = providerRepository;
                                c15272.L$1 = parsed;
                                c15272.L$2 = null;
                                c15272.L$3 = null;
                                c15272.L$4 = null;
                                c15272.L$5 = null;
                                c15272.label = 7;
                                objPersistToDbAndMirror = providerRepository.persistToDbAndMirror(parsed, c15272);
                                if (objPersistToDbAndMirror == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                parsed2 = parsed;
                                mirrored = (ProviderConfig) objPersistToDbAndMirror;
                                legacyLastUsed = providerRepository.prefs.getString(KEY_LAST_USED_ENTRY, null);
                                if (legacyLastUsed != null) {
                                    Iterable $this$firstOrNull$iv4 = parsed2.getModelEntries();
                                    it2 = $this$firstOrNull$iv4.iterator();
                                    do {
                                        if (it2.hasNext()) {
                                            element$iv2 = it2.next();
                                        } else {
                                            element$iv2 = null;
                                        }
                                        it3 = (ModelEntry) element$iv2;
                                        if (it3 != null) {
                                            strCompositeEntryKey = ProviderConfigMappingKt.compositeEntryKey(it3.getProviderInstanceId(), it3.getBaseModel().getId());
                                        } else {
                                            strCompositeEntryKey = null;
                                        }
                                        rewritten = strCompositeEntryKey;
                                        if (rewritten != null) {
                                            providerRepository.prefs.edit().putString(KEY_LAST_USED_ENTRY, rewritten).apply();
                                            Log.i(ModelReconciler.TAG, "[ProviderStore] lastUsedEntryId rewritten " + StringsKt.take(legacyLastUsed, 8) + " → " + rewritten);
                                        }
                                    } while (!Intrinsics.areEqual(((ModelEntry) element$iv2).getUuid(), legacyLastUsed));
                                    it3 = (ModelEntry) element$iv2;
                                    if (it3 != null) {
                                        strCompositeEntryKey = ProviderConfigMappingKt.compositeEntryKey(it3.getProviderInstanceId(), it3.getBaseModel().getId());
                                    } else {
                                        strCompositeEntryKey = null;
                                    }
                                    rewritten = strCompositeEntryKey;
                                    if (rewritten != null) {
                                        providerRepository.prefs.edit().putString(KEY_LAST_USED_ENTRY, rewritten).apply();
                                        Log.i(ModelReconciler.TAG, "[ProviderStore] lastUsedEntryId rewritten " + StringsKt.take(legacyLastUsed, 8) + " → " + rewritten);
                                    }
                                }
                                Log.i(ModelReconciler.TAG, "[ProviderStore] migrated/synced " + mirrored.getInstances().size() + " instances " + mirrored.getModelEntries().size() + " entries from JSON → Room");
                                return mirrored;
                            }
                        }
                        if (dbConfig != null) {
                            Log.w(ModelReconciler.TAG, "[ProviderStore] mirror unreadable + re-import failed; keeping " + dbConfig.getInstances().size() + " DB instances as authoritative");
                            return dbConfig;
                        }
                        if (i2 == 0) {
                            return new ProviderConfig(null, null, null, null, null, null, null, null, null, null, null, 0L, UnixStat.PERM_MASK, null);
                        }
                        Log.e(ModelReconciler.TAG, "[ProviderStore] REFUSING empty config — DB read failed and JSON mirror unusable; not overwriting a possibly-populated store");
                        throw new IllegalStateException("Provider store unreadable (DB read failed, JSON mirror unusable) — refusing to load an empty config that would overwrite existing providers");
                    case 2:
                        i = c15272.I$0;
                        rawJson = (String) c15272.L$1;
                        providerRepository2 = (ProviderRepository) c15272.L$0;
                        ResultKt.throwOnFailure($result);
                        objLoadInstances = $result;
                        list = (List) objLoadInstances;
                        ProviderConfigDao providerConfigDao12 = providerRepository2.providerDao;
                        c15272.L$0 = providerRepository2;
                        c15272.L$1 = rawJson;
                        c15272.L$2 = list;
                        c15272.I$0 = i;
                        c15272.label = 3;
                        objLoadEntries = providerConfigDao12.loadEntries(c15272);
                        if (objLoadEntries == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ProviderRepository providerRepository8 = providerRepository2;
                        list2 = list;
                        providerRepository3 = providerRepository8;
                        list3 = (List) objLoadEntries;
                        ProviderConfigDao providerConfigDao13 = providerRepository3.providerDao;
                        c15272.L$0 = providerRepository3;
                        c15272.L$1 = rawJson;
                        c15272.L$2 = list2;
                        c15272.L$3 = list3;
                        c15272.I$0 = i;
                        c15272.label = 4;
                        objLoadGroups = providerConfigDao13.loadGroups(c15272);
                        if (objLoadGroups == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        providerRepository5 = providerRepository3;
                        list4 = list3;
                        obj = objLoadGroups;
                        list5 = (List) obj;
                        ProviderConfigDao providerConfigDao14 = providerRepository5.providerDao;
                        c15272.L$0 = providerRepository5;
                        c15272.L$1 = rawJson;
                        c15272.L$2 = list2;
                        c15272.L$3 = list4;
                        c15272.L$4 = list5;
                        c15272.I$0 = i;
                        c15272.label = 5;
                        objLoadAgentLoopIds = providerConfigDao14.loadAgentLoopIds(c15272);
                        if (objLoadAgentLoopIds == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list6 = list2;
                        providerRepository4 = providerRepository5;
                        list7 = list5;
                        list8 = (List) objLoadAgentLoopIds;
                        ProviderConfigDao providerConfigDao15 = providerRepository4.providerDao;
                        c15272.L$0 = providerRepository4;
                        c15272.L$1 = rawJson;
                        c15272.L$2 = list6;
                        c15272.L$3 = list4;
                        c15272.L$4 = list7;
                        c15272.L$5 = list8;
                        c15272.I$0 = i;
                        c15272.label = 6;
                        objLoadMeta = providerConfigDao15.loadMeta(c15272);
                        if (objLoadMeta == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list9 = list4;
                        list10 = list8;
                        list11 = list7;
                        list12 = list6;
                        ProviderConfigSnapshot snapshot3 = new ProviderConfigSnapshot(list12, list9, list11, list10, (List) objLoadMeta);
                        ProviderConfig cfg3 = ProviderConfigMappingKt.toProviderConfig(snapshot3, providerRepository4.json);
                        Iterable $this$firstOrNull$iv5 = snapshot3.getMeta();
                        it = $this$firstOrNull$iv5.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                element$iv = it.next();
                                i5 = i;
                                if (!Intrinsics.areEqual(((ProviderConfigMetaEntity) element$iv).getKey(), ProviderConfigMetaKeys.JSON_SYNC_HASH)) {
                                    i = i5;
                                }
                            } else {
                                i5 = i;
                                element$iv = null;
                            }
                        }
                        providerConfigMetaEntity = (ProviderConfigMetaEntity) element$iv;
                        if (providerConfigMetaEntity != null) {
                            storedHash = providerConfigMetaEntity.getValue();
                        } else {
                            storedHash = null;
                        }
                        pair2 = TuplesKt.to(cfg3, storedHash);
                        i3 = i5;
                        providerRepository = providerRepository4;
                        Pair pair5 = pair2;
                        i2 = i3;
                        pair = pair5;
                        dbConfig = (ProviderConfig) pair.component1();
                        dbHashStored = (String) pair.component2();
                        if (dbConfig != null) {
                            if (rawJson != null) {
                                String p3 = rawJson;
                                p0 = providerRepository.hashJsonMirror(p3);
                            } else {
                                p0 = null;
                            }
                            if (Intrinsics.areEqual(p0, dbHashStored)) {
                                return dbConfig;
                            }
                            if (dbHashStored != null) {
                                i4 = 8;
                                strTake = StringsKt.take(dbHashStored, 8);
                            } else {
                                i4 = 8;
                                strTake = null;
                            }
                            if (p0 != null) {
                                strTake2 = StringsKt.take(p0, i4);
                            } else {
                                strTake2 = null;
                            }
                            Log.i(ModelReconciler.TAG, "[ProviderStore] hash mismatch (stored=" + strTake + " live=" + strTake2 + ") — re-importing JSON mirror");
                        }
                        if (rawJson != null) {
                            Json this_$iv3 = providerRepository.json;
                            this_$iv3.getSerializersModule();
                            providerConfig = (ProviderConfig) this_$iv3.decodeFromString(ProviderConfig.INSTANCE.serializer(), rawJson);
                            parsed = providerConfig;
                            if (parsed != null) {
                                c15272.L$0 = providerRepository;
                                c15272.L$1 = parsed;
                                c15272.L$2 = null;
                                c15272.L$3 = null;
                                c15272.L$4 = null;
                                c15272.L$5 = null;
                                c15272.label = 7;
                                objPersistToDbAndMirror = providerRepository.persistToDbAndMirror(parsed, c15272);
                                if (objPersistToDbAndMirror == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                parsed2 = parsed;
                                mirrored = (ProviderConfig) objPersistToDbAndMirror;
                                legacyLastUsed = providerRepository.prefs.getString(KEY_LAST_USED_ENTRY, null);
                                if (legacyLastUsed != null) {
                                    Iterable $this$firstOrNull$iv6 = parsed2.getModelEntries();
                                    it2 = $this$firstOrNull$iv6.iterator();
                                    do {
                                        if (it2.hasNext()) {
                                            element$iv2 = it2.next();
                                        } else {
                                            element$iv2 = null;
                                        }
                                        it3 = (ModelEntry) element$iv2;
                                        if (it3 != null) {
                                            strCompositeEntryKey = ProviderConfigMappingKt.compositeEntryKey(it3.getProviderInstanceId(), it3.getBaseModel().getId());
                                        } else {
                                            strCompositeEntryKey = null;
                                        }
                                        rewritten = strCompositeEntryKey;
                                        if (rewritten != null) {
                                            providerRepository.prefs.edit().putString(KEY_LAST_USED_ENTRY, rewritten).apply();
                                            Log.i(ModelReconciler.TAG, "[ProviderStore] lastUsedEntryId rewritten " + StringsKt.take(legacyLastUsed, 8) + " → " + rewritten);
                                        }
                                    } while (!Intrinsics.areEqual(((ModelEntry) element$iv2).getUuid(), legacyLastUsed));
                                    it3 = (ModelEntry) element$iv2;
                                    if (it3 != null) {
                                        strCompositeEntryKey = ProviderConfigMappingKt.compositeEntryKey(it3.getProviderInstanceId(), it3.getBaseModel().getId());
                                    } else {
                                        strCompositeEntryKey = null;
                                    }
                                    rewritten = strCompositeEntryKey;
                                    if (rewritten != null) {
                                        providerRepository.prefs.edit().putString(KEY_LAST_USED_ENTRY, rewritten).apply();
                                        Log.i(ModelReconciler.TAG, "[ProviderStore] lastUsedEntryId rewritten " + StringsKt.take(legacyLastUsed, 8) + " → " + rewritten);
                                    }
                                }
                                Log.i(ModelReconciler.TAG, "[ProviderStore] migrated/synced " + mirrored.getInstances().size() + " instances " + mirrored.getModelEntries().size() + " entries from JSON → Room");
                                return mirrored;
                            }
                        }
                        if (dbConfig != null) {
                            Log.w(ModelReconciler.TAG, "[ProviderStore] mirror unreadable + re-import failed; keeping " + dbConfig.getInstances().size() + " DB instances as authoritative");
                            return dbConfig;
                        }
                        if (i2 == 0) {
                            return new ProviderConfig(null, null, null, null, null, null, null, null, null, null, null, 0L, UnixStat.PERM_MASK, null);
                        }
                        Log.e(ModelReconciler.TAG, "[ProviderStore] REFUSING empty config — DB read failed and JSON mirror unusable; not overwriting a possibly-populated store");
                        throw new IllegalStateException("Provider store unreadable (DB read failed, JSON mirror unusable) — refusing to load an empty config that would overwrite existing providers");
                    case 3:
                        i = c15272.I$0;
                        List list13 = (List) c15272.L$2;
                        rawJson = (String) c15272.L$1;
                        ProviderRepository providerRepository9 = (ProviderRepository) c15272.L$0;
                        ResultKt.throwOnFailure($result);
                        objLoadEntries = $result;
                        list2 = list13;
                        providerRepository3 = providerRepository9;
                        list3 = (List) objLoadEntries;
                        ProviderConfigDao providerConfigDao16 = providerRepository3.providerDao;
                        c15272.L$0 = providerRepository3;
                        c15272.L$1 = rawJson;
                        c15272.L$2 = list2;
                        c15272.L$3 = list3;
                        c15272.I$0 = i;
                        c15272.label = 4;
                        objLoadGroups = providerConfigDao16.loadGroups(c15272);
                        if (objLoadGroups == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        providerRepository5 = providerRepository3;
                        list4 = list3;
                        obj = objLoadGroups;
                        list5 = (List) obj;
                        ProviderConfigDao providerConfigDao17 = providerRepository5.providerDao;
                        c15272.L$0 = providerRepository5;
                        c15272.L$1 = rawJson;
                        c15272.L$2 = list2;
                        c15272.L$3 = list4;
                        c15272.L$4 = list5;
                        c15272.I$0 = i;
                        c15272.label = 5;
                        objLoadAgentLoopIds = providerConfigDao17.loadAgentLoopIds(c15272);
                        if (objLoadAgentLoopIds == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list6 = list2;
                        providerRepository4 = providerRepository5;
                        list7 = list5;
                        list8 = (List) objLoadAgentLoopIds;
                        ProviderConfigDao providerConfigDao18 = providerRepository4.providerDao;
                        c15272.L$0 = providerRepository4;
                        c15272.L$1 = rawJson;
                        c15272.L$2 = list6;
                        c15272.L$3 = list4;
                        c15272.L$4 = list7;
                        c15272.L$5 = list8;
                        c15272.I$0 = i;
                        c15272.label = 6;
                        objLoadMeta = providerConfigDao18.loadMeta(c15272);
                        if (objLoadMeta == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list9 = list4;
                        list10 = list8;
                        list11 = list7;
                        list12 = list6;
                        ProviderConfigSnapshot snapshot4 = new ProviderConfigSnapshot(list12, list9, list11, list10, (List) objLoadMeta);
                        ProviderConfig cfg4 = ProviderConfigMappingKt.toProviderConfig(snapshot4, providerRepository4.json);
                        Iterable $this$firstOrNull$iv7 = snapshot4.getMeta();
                        it = $this$firstOrNull$iv7.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                element$iv = it.next();
                                i5 = i;
                                if (!Intrinsics.areEqual(((ProviderConfigMetaEntity) element$iv).getKey(), ProviderConfigMetaKeys.JSON_SYNC_HASH)) {
                                    i = i5;
                                }
                            } else {
                                i5 = i;
                                element$iv = null;
                            }
                        }
                        providerConfigMetaEntity = (ProviderConfigMetaEntity) element$iv;
                        if (providerConfigMetaEntity != null) {
                            storedHash = providerConfigMetaEntity.getValue();
                        } else {
                            storedHash = null;
                        }
                        pair2 = TuplesKt.to(cfg4, storedHash);
                        i3 = i5;
                        providerRepository = providerRepository4;
                        Pair pair6 = pair2;
                        i2 = i3;
                        pair = pair6;
                        dbConfig = (ProviderConfig) pair.component1();
                        dbHashStored = (String) pair.component2();
                        if (dbConfig != null) {
                            if (rawJson != null) {
                                String p4 = rawJson;
                                p0 = providerRepository.hashJsonMirror(p4);
                            } else {
                                p0 = null;
                            }
                            if (Intrinsics.areEqual(p0, dbHashStored)) {
                                return dbConfig;
                            }
                            if (dbHashStored != null) {
                                i4 = 8;
                                strTake = StringsKt.take(dbHashStored, 8);
                            } else {
                                i4 = 8;
                                strTake = null;
                            }
                            if (p0 != null) {
                                strTake2 = StringsKt.take(p0, i4);
                            } else {
                                strTake2 = null;
                            }
                            Log.i(ModelReconciler.TAG, "[ProviderStore] hash mismatch (stored=" + strTake + " live=" + strTake2 + ") — re-importing JSON mirror");
                        }
                        if (rawJson != null) {
                            Json this_$iv4 = providerRepository.json;
                            this_$iv4.getSerializersModule();
                            providerConfig = (ProviderConfig) this_$iv4.decodeFromString(ProviderConfig.INSTANCE.serializer(), rawJson);
                            parsed = providerConfig;
                            if (parsed != null) {
                                c15272.L$0 = providerRepository;
                                c15272.L$1 = parsed;
                                c15272.L$2 = null;
                                c15272.L$3 = null;
                                c15272.L$4 = null;
                                c15272.L$5 = null;
                                c15272.label = 7;
                                objPersistToDbAndMirror = providerRepository.persistToDbAndMirror(parsed, c15272);
                                if (objPersistToDbAndMirror == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                parsed2 = parsed;
                                mirrored = (ProviderConfig) objPersistToDbAndMirror;
                                legacyLastUsed = providerRepository.prefs.getString(KEY_LAST_USED_ENTRY, null);
                                if (legacyLastUsed != null) {
                                    Iterable $this$firstOrNull$iv8 = parsed2.getModelEntries();
                                    it2 = $this$firstOrNull$iv8.iterator();
                                    do {
                                        if (it2.hasNext()) {
                                            element$iv2 = it2.next();
                                        } else {
                                            element$iv2 = null;
                                        }
                                        it3 = (ModelEntry) element$iv2;
                                        if (it3 != null) {
                                            strCompositeEntryKey = ProviderConfigMappingKt.compositeEntryKey(it3.getProviderInstanceId(), it3.getBaseModel().getId());
                                        } else {
                                            strCompositeEntryKey = null;
                                        }
                                        rewritten = strCompositeEntryKey;
                                        if (rewritten != null) {
                                            providerRepository.prefs.edit().putString(KEY_LAST_USED_ENTRY, rewritten).apply();
                                            Log.i(ModelReconciler.TAG, "[ProviderStore] lastUsedEntryId rewritten " + StringsKt.take(legacyLastUsed, 8) + " → " + rewritten);
                                        }
                                    } while (!Intrinsics.areEqual(((ModelEntry) element$iv2).getUuid(), legacyLastUsed));
                                    it3 = (ModelEntry) element$iv2;
                                    if (it3 != null) {
                                        strCompositeEntryKey = ProviderConfigMappingKt.compositeEntryKey(it3.getProviderInstanceId(), it3.getBaseModel().getId());
                                    } else {
                                        strCompositeEntryKey = null;
                                    }
                                    rewritten = strCompositeEntryKey;
                                    if (rewritten != null) {
                                        providerRepository.prefs.edit().putString(KEY_LAST_USED_ENTRY, rewritten).apply();
                                        Log.i(ModelReconciler.TAG, "[ProviderStore] lastUsedEntryId rewritten " + StringsKt.take(legacyLastUsed, 8) + " → " + rewritten);
                                    }
                                }
                                Log.i(ModelReconciler.TAG, "[ProviderStore] migrated/synced " + mirrored.getInstances().size() + " instances " + mirrored.getModelEntries().size() + " entries from JSON → Room");
                                return mirrored;
                            }
                        }
                        if (dbConfig != null) {
                            Log.w(ModelReconciler.TAG, "[ProviderStore] mirror unreadable + re-import failed; keeping " + dbConfig.getInstances().size() + " DB instances as authoritative");
                            return dbConfig;
                        }
                        if (i2 == 0) {
                            return new ProviderConfig(null, null, null, null, null, null, null, null, null, null, null, 0L, UnixStat.PERM_MASK, null);
                        }
                        Log.e(ModelReconciler.TAG, "[ProviderStore] REFUSING empty config — DB read failed and JSON mirror unusable; not overwriting a possibly-populated store");
                        throw new IllegalStateException("Provider store unreadable (DB read failed, JSON mirror unusable) — refusing to load an empty config that would overwrite existing providers");
                    case 4:
                        i = c15272.I$0;
                        list4 = (List) c15272.L$3;
                        list2 = (List) c15272.L$2;
                        rawJson = (String) c15272.L$1;
                        providerRepository5 = (ProviderRepository) c15272.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            obj = $result;
                            list5 = (List) obj;
                            ProviderConfigDao providerConfigDao19 = providerRepository5.providerDao;
                            c15272.L$0 = providerRepository5;
                            c15272.L$1 = rawJson;
                            c15272.L$2 = list2;
                            c15272.L$3 = list4;
                            c15272.L$4 = list5;
                            c15272.I$0 = i;
                            c15272.label = 5;
                            objLoadAgentLoopIds = providerConfigDao19.loadAgentLoopIds(c15272);
                            if (objLoadAgentLoopIds == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            list6 = list2;
                            providerRepository4 = providerRepository5;
                            list7 = list5;
                            list8 = (List) objLoadAgentLoopIds;
                            ProviderConfigDao providerConfigDao110 = providerRepository4.providerDao;
                            c15272.L$0 = providerRepository4;
                            c15272.L$1 = rawJson;
                            c15272.L$2 = list6;
                            c15272.L$3 = list4;
                            c15272.L$4 = list7;
                            c15272.L$5 = list8;
                            c15272.I$0 = i;
                            c15272.label = 6;
                            objLoadMeta = providerConfigDao110.loadMeta(c15272);
                            if (objLoadMeta == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            list9 = list4;
                            list10 = list8;
                            list11 = list7;
                            list12 = list6;
                            ProviderConfigSnapshot snapshot5 = new ProviderConfigSnapshot(list12, list9, list11, list10, (List) objLoadMeta);
                            ProviderConfig cfg5 = ProviderConfigMappingKt.toProviderConfig(snapshot5, providerRepository4.json);
                            Iterable $this$firstOrNull$iv9 = snapshot5.getMeta();
                            it = $this$firstOrNull$iv9.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    element$iv = it.next();
                                    i5 = i;
                                    if (!Intrinsics.areEqual(((ProviderConfigMetaEntity) element$iv).getKey(), ProviderConfigMetaKeys.JSON_SYNC_HASH)) {
                                        i = i5;
                                    }
                                } else {
                                    i5 = i;
                                    element$iv = null;
                                }
                            }
                            providerConfigMetaEntity = (ProviderConfigMetaEntity) element$iv;
                            if (providerConfigMetaEntity != null) {
                                storedHash = providerConfigMetaEntity.getValue();
                            } else {
                                storedHash = null;
                            }
                            pair2 = TuplesKt.to(cfg5, storedHash);
                            i3 = i5;
                            providerRepository = providerRepository4;
                            Pair pair7 = pair2;
                            i2 = i3;
                            pair = pair7;
                            dbConfig = (ProviderConfig) pair.component1();
                            dbHashStored = (String) pair.component2();
                            if (dbConfig != null) {
                                if (rawJson != null) {
                                    String p5 = rawJson;
                                    p0 = providerRepository.hashJsonMirror(p5);
                                } else {
                                    p0 = null;
                                }
                                if (Intrinsics.areEqual(p0, dbHashStored)) {
                                    return dbConfig;
                                }
                                if (dbHashStored != null) {
                                    i4 = 8;
                                    strTake = StringsKt.take(dbHashStored, 8);
                                } else {
                                    i4 = 8;
                                    strTake = null;
                                }
                                if (p0 != null) {
                                    strTake2 = StringsKt.take(p0, i4);
                                } else {
                                    strTake2 = null;
                                }
                                Log.i(ModelReconciler.TAG, "[ProviderStore] hash mismatch (stored=" + strTake + " live=" + strTake2 + ") — re-importing JSON mirror");
                            }
                            if (rawJson != null) {
                                Json this_$iv5 = providerRepository.json;
                                this_$iv5.getSerializersModule();
                                providerConfig = (ProviderConfig) this_$iv5.decodeFromString(ProviderConfig.INSTANCE.serializer(), rawJson);
                                parsed = providerConfig;
                                if (parsed != null) {
                                    c15272.L$0 = providerRepository;
                                    c15272.L$1 = parsed;
                                    c15272.L$2 = null;
                                    c15272.L$3 = null;
                                    c15272.L$4 = null;
                                    c15272.L$5 = null;
                                    c15272.label = 7;
                                    objPersistToDbAndMirror = providerRepository.persistToDbAndMirror(parsed, c15272);
                                    if (objPersistToDbAndMirror == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    parsed2 = parsed;
                                    mirrored = (ProviderConfig) objPersistToDbAndMirror;
                                    legacyLastUsed = providerRepository.prefs.getString(KEY_LAST_USED_ENTRY, null);
                                    if (legacyLastUsed != null) {
                                        Iterable $this$firstOrNull$iv10 = parsed2.getModelEntries();
                                        it2 = $this$firstOrNull$iv10.iterator();
                                        do {
                                            if (it2.hasNext()) {
                                                element$iv2 = it2.next();
                                            } else {
                                                element$iv2 = null;
                                            }
                                            it3 = (ModelEntry) element$iv2;
                                            if (it3 != null) {
                                                strCompositeEntryKey = ProviderConfigMappingKt.compositeEntryKey(it3.getProviderInstanceId(), it3.getBaseModel().getId());
                                            } else {
                                                strCompositeEntryKey = null;
                                            }
                                            rewritten = strCompositeEntryKey;
                                            if (rewritten != null) {
                                                providerRepository.prefs.edit().putString(KEY_LAST_USED_ENTRY, rewritten).apply();
                                                Log.i(ModelReconciler.TAG, "[ProviderStore] lastUsedEntryId rewritten " + StringsKt.take(legacyLastUsed, 8) + " → " + rewritten);
                                            }
                                        } while (!Intrinsics.areEqual(((ModelEntry) element$iv2).getUuid(), legacyLastUsed));
                                        it3 = (ModelEntry) element$iv2;
                                        if (it3 != null) {
                                            strCompositeEntryKey = ProviderConfigMappingKt.compositeEntryKey(it3.getProviderInstanceId(), it3.getBaseModel().getId());
                                        } else {
                                            strCompositeEntryKey = null;
                                        }
                                        rewritten = strCompositeEntryKey;
                                        if (rewritten != null) {
                                            providerRepository.prefs.edit().putString(KEY_LAST_USED_ENTRY, rewritten).apply();
                                            Log.i(ModelReconciler.TAG, "[ProviderStore] lastUsedEntryId rewritten " + StringsKt.take(legacyLastUsed, 8) + " → " + rewritten);
                                        }
                                    }
                                    Log.i(ModelReconciler.TAG, "[ProviderStore] migrated/synced " + mirrored.getInstances().size() + " instances " + mirrored.getModelEntries().size() + " entries from JSON → Room");
                                    return mirrored;
                                }
                            }
                            if (dbConfig != null) {
                                Log.w(ModelReconciler.TAG, "[ProviderStore] mirror unreadable + re-import failed; keeping " + dbConfig.getInstances().size() + " DB instances as authoritative");
                                return dbConfig;
                            }
                            if (i2 == 0) {
                                return new ProviderConfig(null, null, null, null, null, null, null, null, null, null, null, 0L, UnixStat.PERM_MASK, null);
                            }
                            Log.e(ModelReconciler.TAG, "[ProviderStore] REFUSING empty config — DB read failed and JSON mirror unusable; not overwriting a possibly-populated store");
                            throw new IllegalStateException("Provider store unreadable (DB read failed, JSON mirror unusable) — refusing to load an empty config that would overwrite existing providers");
                        } catch (Exception e4) {
                            e = e4;
                            providerRepository4 = providerRepository5;
                            Log.w(ModelReconciler.TAG, "[ProviderStore] DB load failed, falling back to JSON: " + e.getMessage());
                            i3 = 1;
                            pair2 = TuplesKt.to(null, null);
                        }
                        break;
                    case 5:
                        i = c15272.I$0;
                        List list14 = (List) c15272.L$4;
                        List list15 = (List) c15272.L$3;
                        List list16 = (List) c15272.L$2;
                        rawJson = (String) c15272.L$1;
                        ProviderRepository providerRepository10 = (ProviderRepository) c15272.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            list6 = list16;
                            list7 = list14;
                            list4 = list15;
                            providerRepository4 = providerRepository10;
                            objLoadAgentLoopIds = $result;
                            list8 = (List) objLoadAgentLoopIds;
                            ProviderConfigDao providerConfigDao111 = providerRepository4.providerDao;
                            c15272.L$0 = providerRepository4;
                            c15272.L$1 = rawJson;
                            c15272.L$2 = list6;
                            c15272.L$3 = list4;
                            c15272.L$4 = list7;
                            c15272.L$5 = list8;
                            c15272.I$0 = i;
                            c15272.label = 6;
                            objLoadMeta = providerConfigDao111.loadMeta(c15272);
                            if (objLoadMeta == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            list9 = list4;
                            list10 = list8;
                            list11 = list7;
                            list12 = list6;
                            ProviderConfigSnapshot snapshot6 = new ProviderConfigSnapshot(list12, list9, list11, list10, (List) objLoadMeta);
                            ProviderConfig cfg6 = ProviderConfigMappingKt.toProviderConfig(snapshot6, providerRepository4.json);
                            Iterable $this$firstOrNull$iv11 = snapshot6.getMeta();
                            it = $this$firstOrNull$iv11.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    element$iv = it.next();
                                    i5 = i;
                                    if (!Intrinsics.areEqual(((ProviderConfigMetaEntity) element$iv).getKey(), ProviderConfigMetaKeys.JSON_SYNC_HASH)) {
                                        i = i5;
                                    }
                                } else {
                                    i5 = i;
                                    element$iv = null;
                                }
                            }
                            providerConfigMetaEntity = (ProviderConfigMetaEntity) element$iv;
                            if (providerConfigMetaEntity != null) {
                                storedHash = providerConfigMetaEntity.getValue();
                            } else {
                                storedHash = null;
                            }
                            pair2 = TuplesKt.to(cfg6, storedHash);
                            i3 = i5;
                            providerRepository = providerRepository4;
                            Pair pair8 = pair2;
                            i2 = i3;
                            pair = pair8;
                            dbConfig = (ProviderConfig) pair.component1();
                            dbHashStored = (String) pair.component2();
                            if (dbConfig != null) {
                                if (rawJson != null) {
                                    String p6 = rawJson;
                                    p0 = providerRepository.hashJsonMirror(p6);
                                } else {
                                    p0 = null;
                                }
                                if (Intrinsics.areEqual(p0, dbHashStored)) {
                                    return dbConfig;
                                }
                                if (dbHashStored != null) {
                                    i4 = 8;
                                    strTake = StringsKt.take(dbHashStored, 8);
                                } else {
                                    i4 = 8;
                                    strTake = null;
                                }
                                if (p0 != null) {
                                    strTake2 = StringsKt.take(p0, i4);
                                } else {
                                    strTake2 = null;
                                }
                                Log.i(ModelReconciler.TAG, "[ProviderStore] hash mismatch (stored=" + strTake + " live=" + strTake2 + ") — re-importing JSON mirror");
                            }
                            if (rawJson != null) {
                                Json this_$iv6 = providerRepository.json;
                                this_$iv6.getSerializersModule();
                                providerConfig = (ProviderConfig) this_$iv6.decodeFromString(ProviderConfig.INSTANCE.serializer(), rawJson);
                                parsed = providerConfig;
                                if (parsed != null) {
                                    c15272.L$0 = providerRepository;
                                    c15272.L$1 = parsed;
                                    c15272.L$2 = null;
                                    c15272.L$3 = null;
                                    c15272.L$4 = null;
                                    c15272.L$5 = null;
                                    c15272.label = 7;
                                    objPersistToDbAndMirror = providerRepository.persistToDbAndMirror(parsed, c15272);
                                    if (objPersistToDbAndMirror == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    parsed2 = parsed;
                                    mirrored = (ProviderConfig) objPersistToDbAndMirror;
                                    legacyLastUsed = providerRepository.prefs.getString(KEY_LAST_USED_ENTRY, null);
                                    if (legacyLastUsed != null) {
                                        Iterable $this$firstOrNull$iv12 = parsed2.getModelEntries();
                                        it2 = $this$firstOrNull$iv12.iterator();
                                        do {
                                            if (it2.hasNext()) {
                                                element$iv2 = it2.next();
                                            } else {
                                                element$iv2 = null;
                                            }
                                            it3 = (ModelEntry) element$iv2;
                                            if (it3 != null) {
                                                strCompositeEntryKey = ProviderConfigMappingKt.compositeEntryKey(it3.getProviderInstanceId(), it3.getBaseModel().getId());
                                            } else {
                                                strCompositeEntryKey = null;
                                            }
                                            rewritten = strCompositeEntryKey;
                                            if (rewritten != null) {
                                                providerRepository.prefs.edit().putString(KEY_LAST_USED_ENTRY, rewritten).apply();
                                                Log.i(ModelReconciler.TAG, "[ProviderStore] lastUsedEntryId rewritten " + StringsKt.take(legacyLastUsed, 8) + " → " + rewritten);
                                            }
                                        } while (!Intrinsics.areEqual(((ModelEntry) element$iv2).getUuid(), legacyLastUsed));
                                        it3 = (ModelEntry) element$iv2;
                                        if (it3 != null) {
                                            strCompositeEntryKey = ProviderConfigMappingKt.compositeEntryKey(it3.getProviderInstanceId(), it3.getBaseModel().getId());
                                        } else {
                                            strCompositeEntryKey = null;
                                        }
                                        rewritten = strCompositeEntryKey;
                                        if (rewritten != null) {
                                            providerRepository.prefs.edit().putString(KEY_LAST_USED_ENTRY, rewritten).apply();
                                            Log.i(ModelReconciler.TAG, "[ProviderStore] lastUsedEntryId rewritten " + StringsKt.take(legacyLastUsed, 8) + " → " + rewritten);
                                        }
                                    }
                                    Log.i(ModelReconciler.TAG, "[ProviderStore] migrated/synced " + mirrored.getInstances().size() + " instances " + mirrored.getModelEntries().size() + " entries from JSON → Room");
                                    return mirrored;
                                }
                            }
                            if (dbConfig != null) {
                                Log.w(ModelReconciler.TAG, "[ProviderStore] mirror unreadable + re-import failed; keeping " + dbConfig.getInstances().size() + " DB instances as authoritative");
                                return dbConfig;
                            }
                            if (i2 == 0) {
                                return new ProviderConfig(null, null, null, null, null, null, null, null, null, null, null, 0L, UnixStat.PERM_MASK, null);
                            }
                            Log.e(ModelReconciler.TAG, "[ProviderStore] REFUSING empty config — DB read failed and JSON mirror unusable; not overwriting a possibly-populated store");
                            throw new IllegalStateException("Provider store unreadable (DB read failed, JSON mirror unusable) — refusing to load an empty config that would overwrite existing providers");
                        } catch (Exception e5) {
                            e = e5;
                            providerRepository4 = providerRepository10;
                            Log.w(ModelReconciler.TAG, "[ProviderStore] DB load failed, falling back to JSON: " + e.getMessage());
                            i3 = 1;
                            pair2 = TuplesKt.to(null, null);
                        }
                        break;
                    case 6:
                        i = c15272.I$0;
                        List list17 = (List) c15272.L$5;
                        List list18 = (List) c15272.L$4;
                        List list19 = (List) c15272.L$3;
                        List list20 = (List) c15272.L$2;
                        rawJson = (String) c15272.L$1;
                        providerRepository4 = (ProviderRepository) c15272.L$0;
                        ResultKt.throwOnFailure($result);
                        objLoadMeta = $result;
                        list10 = list17;
                        list11 = list18;
                        list9 = list19;
                        list12 = list20;
                        ProviderConfigSnapshot snapshot7 = new ProviderConfigSnapshot(list12, list9, list11, list10, (List) objLoadMeta);
                        ProviderConfig cfg7 = ProviderConfigMappingKt.toProviderConfig(snapshot7, providerRepository4.json);
                        Iterable $this$firstOrNull$iv13 = snapshot7.getMeta();
                        it = $this$firstOrNull$iv13.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                element$iv = it.next();
                                i5 = i;
                                if (!Intrinsics.areEqual(((ProviderConfigMetaEntity) element$iv).getKey(), ProviderConfigMetaKeys.JSON_SYNC_HASH)) {
                                    i = i5;
                                }
                            } else {
                                i5 = i;
                                element$iv = null;
                            }
                        }
                        providerConfigMetaEntity = (ProviderConfigMetaEntity) element$iv;
                        if (providerConfigMetaEntity != null) {
                            storedHash = providerConfigMetaEntity.getValue();
                        } else {
                            storedHash = null;
                        }
                        pair2 = TuplesKt.to(cfg7, storedHash);
                        i3 = i5;
                        providerRepository = providerRepository4;
                        Pair pair9 = pair2;
                        i2 = i3;
                        pair = pair9;
                        dbConfig = (ProviderConfig) pair.component1();
                        dbHashStored = (String) pair.component2();
                        if (dbConfig != null) {
                            if (rawJson != null) {
                                String p7 = rawJson;
                                p0 = providerRepository.hashJsonMirror(p7);
                            } else {
                                p0 = null;
                            }
                            if (Intrinsics.areEqual(p0, dbHashStored)) {
                                return dbConfig;
                            }
                            if (dbHashStored != null) {
                                i4 = 8;
                                strTake = StringsKt.take(dbHashStored, 8);
                            } else {
                                i4 = 8;
                                strTake = null;
                            }
                            if (p0 != null) {
                                strTake2 = StringsKt.take(p0, i4);
                            } else {
                                strTake2 = null;
                            }
                            Log.i(ModelReconciler.TAG, "[ProviderStore] hash mismatch (stored=" + strTake + " live=" + strTake2 + ") — re-importing JSON mirror");
                        }
                        if (rawJson != null) {
                            Json this_$iv7 = providerRepository.json;
                            this_$iv7.getSerializersModule();
                            providerConfig = (ProviderConfig) this_$iv7.decodeFromString(ProviderConfig.INSTANCE.serializer(), rawJson);
                            parsed = providerConfig;
                            if (parsed != null) {
                                c15272.L$0 = providerRepository;
                                c15272.L$1 = parsed;
                                c15272.L$2 = null;
                                c15272.L$3 = null;
                                c15272.L$4 = null;
                                c15272.L$5 = null;
                                c15272.label = 7;
                                objPersistToDbAndMirror = providerRepository.persistToDbAndMirror(parsed, c15272);
                                if (objPersistToDbAndMirror == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                parsed2 = parsed;
                                mirrored = (ProviderConfig) objPersistToDbAndMirror;
                                legacyLastUsed = providerRepository.prefs.getString(KEY_LAST_USED_ENTRY, null);
                                if (legacyLastUsed != null) {
                                    Iterable $this$firstOrNull$iv14 = parsed2.getModelEntries();
                                    it2 = $this$firstOrNull$iv14.iterator();
                                    do {
                                        if (it2.hasNext()) {
                                            element$iv2 = it2.next();
                                        } else {
                                            element$iv2 = null;
                                        }
                                        it3 = (ModelEntry) element$iv2;
                                        if (it3 != null) {
                                            strCompositeEntryKey = ProviderConfigMappingKt.compositeEntryKey(it3.getProviderInstanceId(), it3.getBaseModel().getId());
                                        } else {
                                            strCompositeEntryKey = null;
                                        }
                                        rewritten = strCompositeEntryKey;
                                        if (rewritten != null) {
                                            providerRepository.prefs.edit().putString(KEY_LAST_USED_ENTRY, rewritten).apply();
                                            Log.i(ModelReconciler.TAG, "[ProviderStore] lastUsedEntryId rewritten " + StringsKt.take(legacyLastUsed, 8) + " → " + rewritten);
                                        }
                                    } while (!Intrinsics.areEqual(((ModelEntry) element$iv2).getUuid(), legacyLastUsed));
                                    it3 = (ModelEntry) element$iv2;
                                    if (it3 != null) {
                                        strCompositeEntryKey = ProviderConfigMappingKt.compositeEntryKey(it3.getProviderInstanceId(), it3.getBaseModel().getId());
                                    } else {
                                        strCompositeEntryKey = null;
                                    }
                                    rewritten = strCompositeEntryKey;
                                    if (rewritten != null) {
                                        providerRepository.prefs.edit().putString(KEY_LAST_USED_ENTRY, rewritten).apply();
                                        Log.i(ModelReconciler.TAG, "[ProviderStore] lastUsedEntryId rewritten " + StringsKt.take(legacyLastUsed, 8) + " → " + rewritten);
                                    }
                                }
                                Log.i(ModelReconciler.TAG, "[ProviderStore] migrated/synced " + mirrored.getInstances().size() + " instances " + mirrored.getModelEntries().size() + " entries from JSON → Room");
                                return mirrored;
                            }
                        }
                        if (dbConfig != null) {
                            Log.w(ModelReconciler.TAG, "[ProviderStore] mirror unreadable + re-import failed; keeping " + dbConfig.getInstances().size() + " DB instances as authoritative");
                            return dbConfig;
                        }
                        if (i2 == 0) {
                            return new ProviderConfig(null, null, null, null, null, null, null, null, null, null, null, 0L, UnixStat.PERM_MASK, null);
                        }
                        Log.e(ModelReconciler.TAG, "[ProviderStore] REFUSING empty config — DB read failed and JSON mirror unusable; not overwriting a possibly-populated store");
                        throw new IllegalStateException("Provider store unreadable (DB read failed, JSON mirror unusable) — refusing to load an empty config that would overwrite existing providers");
                    case 7:
                        parsed2 = (ProviderConfig) c15272.L$1;
                        providerRepository = (ProviderRepository) c15272.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            objPersistToDbAndMirror = $result;
                            mirrored = (ProviderConfig) objPersistToDbAndMirror;
                            break;
                        } catch (Exception e6) {
                            e = e6;
                            Log.w(ModelReconciler.TAG, "[ProviderStore] JSON→DB import failed: " + e.getMessage());
                            mirrored = parsed2;
                        }
                        legacyLastUsed = providerRepository.prefs.getString(KEY_LAST_USED_ENTRY, null);
                        if (legacyLastUsed != null) {
                            Iterable $this$firstOrNull$iv15 = parsed2.getModelEntries();
                            it2 = $this$firstOrNull$iv15.iterator();
                            do {
                                if (it2.hasNext()) {
                                    element$iv2 = it2.next();
                                } else {
                                    element$iv2 = null;
                                }
                                it3 = (ModelEntry) element$iv2;
                                if (it3 != null) {
                                    strCompositeEntryKey = ProviderConfigMappingKt.compositeEntryKey(it3.getProviderInstanceId(), it3.getBaseModel().getId());
                                } else {
                                    strCompositeEntryKey = null;
                                }
                                rewritten = strCompositeEntryKey;
                                if (rewritten != null) {
                                    providerRepository.prefs.edit().putString(KEY_LAST_USED_ENTRY, rewritten).apply();
                                    Log.i(ModelReconciler.TAG, "[ProviderStore] lastUsedEntryId rewritten " + StringsKt.take(legacyLastUsed, 8) + " → " + rewritten);
                                }
                            } while (!Intrinsics.areEqual(((ModelEntry) element$iv2).getUuid(), legacyLastUsed));
                            it3 = (ModelEntry) element$iv2;
                            if (it3 != null) {
                                strCompositeEntryKey = ProviderConfigMappingKt.compositeEntryKey(it3.getProviderInstanceId(), it3.getBaseModel().getId());
                            } else {
                                strCompositeEntryKey = null;
                            }
                            rewritten = strCompositeEntryKey;
                            if (rewritten != null) {
                                providerRepository.prefs.edit().putString(KEY_LAST_USED_ENTRY, rewritten).apply();
                                Log.i(ModelReconciler.TAG, "[ProviderStore] lastUsedEntryId rewritten " + StringsKt.take(legacyLastUsed, 8) + " → " + rewritten);
                            }
                        }
                        Log.i(ModelReconciler.TAG, "[ProviderStore] migrated/synced " + mirrored.getInstances().size() + " instances " + mirrored.getModelEntries().size() + " entries from JSON → Room");
                        return mirrored;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e7) {
                Log.w(ModelReconciler.TAG, "[ProviderStore] DAO instanceCount failed: " + e7.getMessage());
                i = 1;
                iIntValue = 0;
            }
        } catch (Exception e8) {
            e = e8;
        }
    }

    private final String hashJsonMirror(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        StringBuilder $this$hashJsonMirror_u24lambda_u245 = new StringBuilder(digest.length * 2);
        for (byte b : digest) {
            int v = b & 255;
            $this$hashJsonMirror_u24lambda_u245.append(Character.forDigit(v >> 4, 16));
            $this$hashJsonMirror_u24lambda_u245.append(Character.forDigit(v & 15, 16));
        }
        return $this$hashJsonMirror_u24lambda_u245.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object persistToDbAndMirror(ProviderConfig config, Continuation<? super ProviderConfig> continuation) throws NoSuchAlgorithmException {
        C15281 c15281;
        ProviderConfigSnapshot snapshot;
        ProviderRepository providerRepository;
        String mirrorStr;
        if (continuation instanceof C15281) {
            c15281 = (C15281) continuation;
            if ((c15281.label & Integer.MIN_VALUE) != 0) {
                c15281.label -= Integer.MIN_VALUE;
            } else {
                c15281 = new C15281(continuation);
            }
        } else {
            c15281 = new C15281(continuation);
        }
        Object $result = c15281.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15281.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String mirrorStr2 = this.json.encodeToString(ProviderConfig.INSTANCE.serializer(), config);
                String mirrorHash = hashJsonMirror(mirrorStr2);
                snapshot = ProviderConfigMappingKt.toSnapshot(config, this.json, mirrorHash);
                ProviderConfigDao providerConfigDao = this.providerDao;
                List<ProviderInstanceEntity> instances = snapshot.getInstances();
                List<ProviderModelEntryEntity> entries = snapshot.getEntries();
                List<ProviderModelGroupEntity> groups = snapshot.getGroups();
                List<ProviderAgentLoopIdEntity> loopIds = snapshot.getLoopIds();
                List<ProviderConfigMetaEntity> meta = snapshot.getMeta();
                c15281.L$0 = this;
                c15281.L$1 = mirrorStr2;
                c15281.L$2 = snapshot;
                c15281.label = 1;
                if (providerConfigDao.replaceAll(instances, entries, groups, loopIds, meta, c15281) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                providerRepository = this;
                mirrorStr = mirrorStr2;
                break;
                break;
            case 1:
                snapshot = (ProviderConfigSnapshot) c15281.L$2;
                mirrorStr = (String) c15281.L$1;
                providerRepository = (ProviderRepository) c15281.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean mirrorWritten = providerRepository.prefs.edit().putString("config", mirrorStr).commit();
        if (!mirrorWritten) {
            Log.w(ModelReconciler.TAG, "[ProviderStore] mirror commit() returned false — DB updated but JSON write rejected (disk full? prefs corruption?); DB remains authoritative");
        }
        return ProviderConfigMappingKt.toProviderConfig(snapshot, providerRepository.json);
    }

    public final void ensureConfigLoaded$app_githubDebug() {
        if (this._configLoaded.getValue().booleanValue()) {
            return;
        }
        synchronized (this.configLock) {
            if (this._configLoaded.getValue().booleanValue()) {
                return;
            }
            try {
                ProviderConfig loaded = loadConfig();
                this._config.setValue(loaded);
                this._configLoaded.setValue(true);
                Unit unit = Unit.INSTANCE;
                loadAllThinkingRulesIntoCache();
                if (!this.configLoadComplete.isCompleted()) {
                    this.configLoadComplete.complete(Unit.INSTANCE);
                }
            } catch (Exception e) {
                Log.e(ModelReconciler.TAG, "[ProviderStore] ensureConfigLoaded failed; staying unloaded for retry: " + e.getMessage());
            }
        }
    }

    private final void saveConfig(ProviderConfig config) throws Throwable {
        ProviderConfig providerConfig;
        ProviderConfig canonical;
        synchronized (this.configLock) {
            try {
                providerConfig = config;
                try {
                    try {
                        canonical = (ProviderConfig) BuildersKt__BuildersKt.runBlocking$default(null, new ProviderRepository$saveConfig$1$canonical$1(this, providerConfig, null), 1, null);
                    } catch (Exception e) {
                        e = e;
                        Log.e(ModelReconciler.TAG, "[ProviderStore] saveConfig persistence failed; emitting in-memory only: " + e.getMessage(), e);
                        canonical = providerConfig;
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                providerConfig = config;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
            this._config.setValue(canonical.copy((TarConstants.SPARSELEN_GNU_SPARSE & 1) != 0 ? canonical.instances : CollectionsKt.toMutableList((Collection) canonical.getInstances()), (TarConstants.SPARSELEN_GNU_SPARSE & 2) != 0 ? canonical.modelEntries : CollectionsKt.toMutableList((Collection) canonical.getModelEntries()), (TarConstants.SPARSELEN_GNU_SPARSE & 4) != 0 ? canonical.modelGroups : CollectionsKt.toMutableList((Collection) canonical.getModelGroups()), (TarConstants.SPARSELEN_GNU_SPARSE & 8) != 0 ? canonical.defaultPrimaryGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 16) != 0 ? canonical.defaultSubGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 32) != 0 ? canonical.voiceInputGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 64) != 0 ? canonical.voiceOutputGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 128) != 0 ? canonical.visionGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 256) != 0 ? canonical.subAgents : null, (TarConstants.SPARSELEN_GNU_SPARSE & 512) != 0 ? canonical.agentLoopModelEntryIds : CollectionsKt.toMutableList((Collection) canonical.getAgentLoopModelEntryIds()), (TarConstants.SPARSELEN_GNU_SPARSE & 1024) != 0 ? canonical.agentLoopGroupIds : CollectionsKt.toMutableList((Collection) canonical.getAgentLoopGroupIds()), (TarConstants.SPARSELEN_GNU_SPARSE & 2048) != 0 ? canonical.revision : ProviderConfig.INSTANCE.nextRevision()));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final List<ProviderInstance> getInstances() {
        return CollectionsKt.toList(this._config.getValue().getInstances());
    }

    private final ProviderConfig workingCopy() {
        ProviderConfig live = this._config.getValue();
        List mutableList = CollectionsKt.toMutableList((Collection) live.getInstances());
        List mutableList2 = CollectionsKt.toMutableList((Collection) live.getModelEntries());
        Iterable $this$map$iv = live.getModelGroups();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ModelGroup g = (ModelGroup) item$iv$iv;
            destination$iv$iv.add(g.copy((251 & 1) != 0 ? g.id : null, (251 & 2) != 0 ? g.name : null, (251 & 4) != 0 ? g.memberEntryIds : CollectionsKt.toMutableList((Collection) g.getMemberEntryIds()), (251 & 8) != 0 ? g.strategy : null, (251 & 16) != 0 ? g.fallbackStrategy : null, (251 & 32) != 0 ? g.defaultThinkingLevel : null, (251 & 64) != 0 ? g.contextLimitTokens : null, (251 & 128) != 0 ? g.lastContextLimitTokens : null));
        }
        return live.copy((TarConstants.SPARSELEN_GNU_SPARSE & 1) != 0 ? live.instances : mutableList, (TarConstants.SPARSELEN_GNU_SPARSE & 2) != 0 ? live.modelEntries : mutableList2, (TarConstants.SPARSELEN_GNU_SPARSE & 4) != 0 ? live.modelGroups : CollectionsKt.toMutableList(destination$iv$iv), (TarConstants.SPARSELEN_GNU_SPARSE & 8) != 0 ? live.defaultPrimaryGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 16) != 0 ? live.defaultSubGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 32) != 0 ? live.voiceInputGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 64) != 0 ? live.voiceOutputGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 128) != 0 ? live.visionGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 256) != 0 ? live.subAgents : CollectionsKt.toMutableList((Collection) live.getSubAgents()), (TarConstants.SPARSELEN_GNU_SPARSE & 512) != 0 ? live.agentLoopModelEntryIds : CollectionsKt.toMutableList((Collection) live.getAgentLoopModelEntryIds()), (TarConstants.SPARSELEN_GNU_SPARSE & 1024) != 0 ? live.agentLoopGroupIds : CollectionsKt.toMutableList((Collection) live.getAgentLoopGroupIds()), (TarConstants.SPARSELEN_GNU_SPARSE & 2048) != 0 ? live.revision : 0L);
    }

    public final void addInstance(ProviderInstance instance) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(instance, "instance");
        synchronized (this.configLock) {
            int i3 = 0;
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            config.getInstances().add(instance);
            boolean shouldSeed = instance.getCredentialType() == ProviderCredential.oauth || !isThirdPartyOpenAICompat(instance);
            if (shouldSeed) {
                Iterable $this$map$iv = instance.getProviderType().getBuiltInModels();
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    LLMModel model = (LLMModel) item$iv$iv;
                    destination$iv$iv.add(new ModelEntry(instance.getId(), model, (ModelOverrides) null, false, false, (String) null, (Long) null, (Long) null, 252, (DefaultConstructorMarker) null));
                }
                List entries = (List) destination$iv$iv;
                config.getModelEntries().addAll(entries);
            } else {
                Log.i(ModelReconciler.TAG, "[ModelList] addInstance: skip built-in seed for third-party OpenAI-compat base (label=" + instance.getLabel() + " base=" + instance.getEffectiveBaseURL() + ") — models will populate from upstream /v1/models on refresh");
            }
            Iterable $this$filter$iv = VoiceProviderTemplate.INSTANCE.mockEntries(instance);
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                ModelEntry seed = (ModelEntry) element$iv$iv;
                Iterable $this$none$iv = config.getModelEntries();
                if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                    Iterator it = $this$none$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv = it.next();
                            ModelEntry it2 = (ModelEntry) element$iv;
                            i = i3;
                            if (Intrinsics.areEqual(it2.getProviderInstanceId(), instance.getId()) && Intrinsics.areEqual(it2.getBaseModel().getId(), seed.getBaseModel().getId())) {
                                i2 = 0;
                                break;
                            }
                            i3 = i;
                        } else {
                            i = i3;
                            i2 = 1;
                            break;
                        }
                    }
                } else {
                    i = i3;
                    i2 = 1;
                }
                if (i2 != 0) {
                    destination$iv$iv2.add(element$iv$iv);
                }
                i3 = i;
            }
            List voiceSeeds = (List) destination$iv$iv2;
            if (!voiceSeeds.isEmpty()) {
                config.getModelEntries().addAll(voiceSeeds);
                Log.i(ModelReconciler.TAG, "[Voice] addInstance seeded " + voiceSeeds.size() + " voice-template models for " + instance.getLabel());
            }
            saveConfig(config);
            invalidateModelCache(instance.getId());
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void ensureVoiceTemplateModels() {
        LLMModel tplModel;
        synchronized (this.configLock) {
            int i = 0;
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            boolean changed = false;
            Iterator<ProviderInstance> it = config.getInstances().iterator();
            while (it.hasNext()) {
                final ProviderInstance instance = it.next();
                VoiceProviderTemplate tpl = VoiceProviderTemplate.INSTANCE.template(instance.getCustomBaseURL());
                if (tpl != null) {
                    Iterable $this$associateBy$iv = tpl.getMockModels();
                    int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                    Map destination$iv$iv = new LinkedHashMap(capacity$iv);
                    for (Object element$iv$iv : $this$associateBy$iv) {
                        LLMModel it2 = (LLMModel) element$iv$iv;
                        destination$iv$iv.put(it2.getId(), element$iv$iv);
                        i = i;
                    }
                    int i2 = i;
                    Iterable $this$filter$iv = config.getModelEntries();
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv2 : $this$filter$iv) {
                        ModelEntry it3 = (ModelEntry) element$iv$iv2;
                        Iterator<ProviderInstance> it4 = it;
                        Iterable $this$filter$iv2 = $this$filter$iv;
                        if (Intrinsics.areEqual(it3.getProviderInstanceId(), instance.getId())) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                        it = it4;
                        $this$filter$iv = $this$filter$iv2;
                    }
                    Iterator<ProviderInstance> it5 = it;
                    List instanceEntries = (List) destination$iv$iv2;
                    List $this$map$iv = instanceEntries;
                    Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        ModelEntry it6 = (ModelEntry) item$iv$iv;
                        destination$iv$iv3.add(it6.getBaseModel().getId());
                        $this$map$iv = $this$map$iv;
                    }
                    Set existingIds = CollectionsKt.toSet((List) destination$iv$iv3);
                    Collection destination$iv$iv4 = new ArrayList();
                    for (Object element$iv$iv3 : instanceEntries) {
                        ModelEntry it7 = (ModelEntry) element$iv$iv3;
                        if (VoiceModalityKt.isVoiceTemplateSeedShape(it7.getBaseModel())) {
                            destination$iv$iv4.add(element$iv$iv3);
                        }
                    }
                    Iterable $this$map$iv2 = (List) destination$iv$iv4;
                    Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    for (Object item$iv$iv2 : $this$map$iv2) {
                        ModelEntry it8 = (ModelEntry) item$iv$iv2;
                        destination$iv$iv5.add(it8.getBaseModel().getId());
                        instanceEntries = instanceEntries;
                    }
                    Collection destination$iv$iv6 = new ArrayList();
                    for (Object element$iv$iv4 : (List) destination$iv$iv5) {
                        String it9 = (String) element$iv$iv4;
                        if (!destination$iv$iv.containsKey(it9)) {
                            destination$iv$iv6.add(element$iv$iv4);
                        }
                    }
                    final List staleSeedIds = (List) destination$iv$iv6;
                    if (!staleSeedIds.isEmpty()) {
                        CollectionsKt.removeAll((List) config.getModelEntries(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(ProviderRepository.ensureVoiceTemplateModels$lambda$22$lambda$19(instance, staleSeedIds, (ModelEntry) obj));
                            }
                        });
                        changed = true;
                        Log.i(ModelReconciler.TAG, "[VoiceTemplateMigrate] " + instance.getLabel() + ": removed stale voice entries: " + CollectionsKt.sorted(staleSeedIds));
                    }
                    Set toAdd = SetsKt.minus(destination$iv$iv.keySet(), (Iterable) existingIds);
                    if (!toAdd.isEmpty()) {
                        Iterable $this$filter$iv3 = tpl.getMockModels();
                        Collection destination$iv$iv7 = new ArrayList();
                        for (Object element$iv$iv5 : $this$filter$iv3) {
                            boolean changed2 = changed;
                            LLMModel it10 = (LLMModel) element$iv$iv5;
                            List staleSeedIds2 = staleSeedIds;
                            if (toAdd.contains(it10.getId())) {
                                destination$iv$iv7.add(element$iv$iv5);
                            }
                            changed = changed2;
                            staleSeedIds = staleSeedIds2;
                        }
                        Iterable $this$map$iv3 = (List) destination$iv$iv7;
                        Collection destination$iv$iv8 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                        for (Object item$iv$iv3 : $this$map$iv3) {
                            LLMModel it11 = (LLMModel) item$iv$iv3;
                            destination$iv$iv8.add(new ModelEntry(instance.getId(), it11, (ModelOverrides) null, false, false, (String) null, (Long) null, (Long) null, 252, (DefaultConstructorMarker) null));
                            $this$map$iv3 = $this$map$iv3;
                        }
                        List newEntries = (List) destination$iv$iv8;
                        config.getModelEntries().addAll(newEntries);
                        Log.i(ModelReconciler.TAG, "[VoiceTemplateMigrate] " + instance.getLabel() + ": added " + newEntries.size() + " new entries: " + CollectionsKt.sorted(toAdd));
                        changed = true;
                    }
                    int size = config.getModelEntries().size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ModelEntry e = config.getModelEntries().get(i3);
                        if (Intrinsics.areEqual(e.getProviderInstanceId(), instance.getId()) && (tplModel = (LLMModel) destination$iv$iv.get(e.getBaseModel().getId())) != null && (!Intrinsics.areEqual(e.getBaseModel().getInputModalities(), tplModel.getInputModalities()) || !Intrinsics.areEqual(e.getBaseModel().getOutputModalities(), tplModel.getOutputModalities()))) {
                            Log.i(ModelReconciler.TAG, "[VoiceTemplateMigrate] " + instance.getLabel() + ": healing modality for " + e.getBaseModel().getId());
                            config.getModelEntries().set(i3, e.copy((253 & 1) != 0 ? e.providerInstanceId : null, (253 & 2) != 0 ? e.baseModel : tplModel, (253 & 4) != 0 ? e.overrides : null, (253 & 8) != 0 ? e.isCustom : false, (253 & 16) != 0 ? e.isHidden : false, (253 & 32) != 0 ? e.uuid : null, (253 & 64) != 0 ? e.userModifiedAt : null, (253 & 128) != 0 ? e.absentSince : null));
                            changed = true;
                        }
                    }
                    it = it5;
                    i = i2;
                }
            }
            if (changed) {
                saveConfig(config);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ensureVoiceTemplateModels$lambda$22$lambda$19(ProviderInstance $instance, List $staleSeedIds, ModelEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getProviderInstanceId(), $instance.getId()) && $staleSeedIds.contains(it.getBaseModel().getId());
    }

    private final boolean isThirdPartyOpenAICompat(ProviderInstance instance) {
        String customBaseURL;
        if (instance.getProviderType() == ProviderType.openAI && (customBaseURL = instance.getCustomBaseURL()) != null) {
            String custom = customBaseURL.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(custom, "toLowerCase(...)");
            if (custom != null) {
                Iterable officialHosts = CollectionsKt.listOf((Object[]) new String[]{"api.openai.com", "chatgpt.com"});
                Iterable $this$none$iv = officialHosts;
                if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
                    return true;
                }
                for (Object element$iv : $this$none$iv) {
                    String it = (String) element$iv;
                    if (StringsKt.contains$default((CharSequence) custom, (CharSequence) it, false, 2, (Object) null)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void updateInstance(ProviderInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            int index$iv = 0;
            Iterator<ProviderInstance> it = config.getInstances().iterator();
            while (true) {
                if (it.hasNext()) {
                    Object item$iv = it.next();
                    ProviderInstance it2 = (ProviderInstance) item$iv;
                    if (Intrinsics.areEqual(it2.getId(), instance.getId())) {
                        break;
                    } else {
                        index$iv++;
                    }
                } else {
                    index$iv = -1;
                    break;
                }
            }
            int idx = index$iv;
            if (idx >= 0) {
                ProviderInstance prior = config.getInstances().get(idx);
                if ((!Intrinsics.areEqual(prior.getCustomBaseURL(), instance.getCustomBaseURL()) || prior.getAppendV1Suffix() != instance.getAppendV1Suffix()) && instance.getImageEndpointResolved() != null) {
                    instance.setImageEndpointResolved(null);
                }
                config.getInstances().set(idx, instance);
                saveConfig(config);
                if (!Intrinsics.areEqual(prior.getEffectiveBaseURL(), instance.getEffectiveBaseURL()) || prior.getCredentialType() != instance.getCredentialType() || prior.isEnabled() != instance.isEnabled() || prior.getUseResponsesAPI() != instance.getUseResponsesAPI()) {
                    invalidateModelCache(instance.getId());
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void removeInstance(final String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            invalidateModelCache(instanceId);
            ProviderConfig config = workingCopy();
            Iterable $this$filter$iv = config.getModelEntries();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                ModelEntry it = (ModelEntry) element$iv$iv;
                if (Intrinsics.areEqual(it.getProviderInstanceId(), instanceId)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ModelEntry it2 = (ModelEntry) item$iv$iv;
                destination$iv$iv2.add(it2.getId());
            }
            final Set removedEntryIds = CollectionsKt.toSet((List) destination$iv$iv2);
            CollectionsKt.removeAll((List) config.getInstances(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ProviderRepository.removeInstance$lambda$36$lambda$28(instanceId, (ProviderInstance) obj));
                }
            });
            CollectionsKt.removeAll((List) config.getModelEntries(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ProviderRepository.removeInstance$lambda$36$lambda$29(instanceId, (ModelEntry) obj));
                }
            });
            if (!removedEntryIds.isEmpty()) {
                for (ModelGroup group : config.getModelGroups()) {
                    CollectionsKt.removeAll((List) group.getMemberEntryIds(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(ProviderRepository.removeInstance$lambda$36$lambda$30(removedEntryIds, (String) obj));
                        }
                    });
                }
                CollectionsKt.removeAll((List) config.getAgentLoopModelEntryIds(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ProviderRepository.removeInstance$lambda$36$lambda$31(removedEntryIds, (String) obj));
                    }
                });
            }
            Iterable $this$filter$iv2 = config.getModelGroups();
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                ModelGroup it3 = (ModelGroup) element$iv$iv2;
                if (it3.getMemberEntryIds().isEmpty()) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
            }
            Iterable $this$map$iv2 = (List) destination$iv$iv3;
            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                ModelGroup it4 = (ModelGroup) item$iv$iv2;
                destination$iv$iv4.add(it4.getId());
            }
            final Set emptyGroupIds = CollectionsKt.toSet((List) destination$iv$iv4);
            if (!emptyGroupIds.isEmpty()) {
                CollectionsKt.removeAll((List) config.getModelGroups(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ProviderRepository.removeInstance$lambda$36$lambda$34(emptyGroupIds, (ModelGroup) obj));
                    }
                });
                if (CollectionsKt.contains(emptyGroupIds, config.getDefaultPrimaryGroupId())) {
                    config.setDefaultPrimaryGroupId(null);
                }
                if (CollectionsKt.contains(emptyGroupIds, config.getDefaultSubGroupId())) {
                    config.setDefaultSubGroupId(null);
                }
            }
            saveConfig(config);
            deleteApiKey(instanceId);
            try {
                Result.Companion companion = Result.INSTANCE;
                ProviderRepository $this$removeInstance_u24lambda_u2436_u24lambda_u2435 = this;
                BuildersKt__BuildersKt.runBlocking$default(null, new ProviderRepository$removeInstance$1$6$1($this$removeInstance_u24lambda_u2436_u24lambda_u2435, instanceId, null), 1, null);
                ThinkingRuleResolver.INSTANCE.setCustomRules(instanceId, CollectionsKt.emptyList());
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeInstance$lambda$36$lambda$28(String $instanceId, ProviderInstance it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getId(), $instanceId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeInstance$lambda$36$lambda$29(String $instanceId, ModelEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getProviderInstanceId(), $instanceId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeInstance$lambda$36$lambda$30(Set $removedEntryIds, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $removedEntryIds.contains(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeInstance$lambda$36$lambda$31(Set $removedEntryIds, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $removedEntryIds.contains(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeInstance$lambda$36$lambda$34(Set $emptyGroupIds, ModelGroup it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $emptyGroupIds.contains(it.getId());
    }

    public final void setImageEndpointResolved(String instanceId, ImageEndpointMode endpoint) throws Throwable {
        Object obj;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Object obj2 = this.configLock;
        synchronized (obj2) {
            try {
                ensureConfigLoaded$app_githubDebug();
                ProviderConfig config = workingCopy();
                int index$iv = 0;
                Iterator<ProviderInstance> it = config.getInstances().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object item$iv = it.next();
                        ProviderInstance it2 = (ProviderInstance) item$iv;
                        if (Intrinsics.areEqual(it2.getId(), instanceId)) {
                            break;
                        } else {
                            index$iv++;
                        }
                    } else {
                        index$iv = -1;
                        break;
                    }
                }
                int idx = index$iv;
                if (idx < 0 || config.getInstances().get(idx).getImageEndpointResolved() == endpoint) {
                    obj = obj2;
                } else {
                    List<ProviderInstance> instances = config.getInstances();
                    ProviderInstance providerInstance = config.getInstances().get(idx);
                    obj = obj2;
                    try {
                        instances.set(idx, providerInstance.copy((6143 & 1) != 0 ? providerInstance.id : null, (6143 & 2) != 0 ? providerInstance.label : null, (6143 & 4) != 0 ? providerInstance.providerType : null, (6143 & 8) != 0 ? providerInstance.credentialType : null, (6143 & 16) != 0 ? providerInstance.isEnabled : false, (6143 & 32) != 0 ? providerInstance.createdAt : 0L, (6143 & 64) != 0 ? providerInstance.customBaseURL : null, (6143 & 128) != 0 ? providerInstance.appendV1Suffix : false, (6143 & 256) != 0 ? providerInstance.customUserAgent : null, (6143 & 512) != 0 ? providerInstance.useResponsesAPI : false, (6143 & 1024) != 0 ? providerInstance.imageEndpointMode : null, (6143 & 2048) != 0 ? providerInstance.imageEndpointResolved : endpoint, (6143 & 4096) != 0 ? providerInstance.azureMode : false));
                        saveConfig(config);
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                obj = obj2;
            }
        }
    }

    public final ProviderInstance instance(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = this._config.getValue().getInstances().iterator();
        while (it.hasNext()) {
            next = it.next();
            ProviderInstance it2 = (ProviderInstance) next;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (ProviderInstance) next;
            }
        }
        next = null;
        return (ProviderInstance) next;
    }

    public final List<ProviderInstance> enabledInstances(ProviderType providerType) {
        Intrinsics.checkNotNullParameter(providerType, "providerType");
        Iterable $this$filter$iv = this._config.getValue().getInstances();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ProviderInstance it = (ProviderInstance) element$iv$iv;
            if (it.getProviderType() == providerType && it.isEnabled()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public final List<ModelEntry> entriesFor(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Iterable $this$filter$iv = this._config.getValue().getModelEntries();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ModelEntry it = (ModelEntry) element$iv$iv;
            if (Intrinsics.areEqual(it.getProviderInstanceId(), instanceId)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return sortedByReleaseRank((List) destination$iv$iv);
    }

    public final List<ModelEntry> visibleEntries(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Iterable $this$filter$iv = this._config.getValue().getModelEntries();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ModelEntry it = (ModelEntry) element$iv$iv;
            if (Intrinsics.areEqual(it.getProviderInstanceId(), instanceId) && !it.isHidden()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return sortedByReleaseRank((List) destination$iv$iv);
    }

    public final List<ModelEntry> allVisibleEntries() {
        ProviderConfig config = this._config.getValue();
        Iterable $this$filter$iv = config.getInstances();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((ProviderInstance) element$iv$iv).isEnabled()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv2.add(((ProviderInstance) item$iv$iv).getId());
        }
        Set enabledIds = CollectionsKt.toSet((List) destination$iv$iv2);
        Iterable $this$filter$iv2 = config.getModelEntries();
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            ModelEntry it = (ModelEntry) element$iv$iv2;
            if (enabledIds.contains(it.getProviderInstanceId()) && !it.isHidden()) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        return sortedByReleaseRank((List) destination$iv$iv3);
    }

    private final List<ModelEntry> sortedByReleaseRank(List<ModelEntry> list) {
        return ModelEntryRanking.INSTANCE.sortedByReleaseRank(list);
    }

    public final String getLastUsedEntryId() {
        return this.prefs.getString(KEY_LAST_USED_ENTRY, null);
    }

    public final void setLastUsedEntryId(String value) {
        SharedPreferences.Editor $this$_set_lastUsedEntryId__u24lambda_u2447 = this.prefs.edit();
        if (value == null) {
            $this$_set_lastUsedEntryId__u24lambda_u2447.remove(KEY_LAST_USED_ENTRY);
        } else {
            $this$_set_lastUsedEntryId__u24lambda_u2447.putString(KEY_LAST_USED_ENTRY, value);
        }
        $this$_set_lastUsedEntryId__u24lambda_u2447.apply();
    }

    public final ModelEntry lastUsedVisibleEntry() {
        String id = getLastUsedEntryId();
        Object obj = null;
        if (id == null) {
            return null;
        }
        Iterable $this$firstOrNull$iv = allVisibleEntries();
        for (Object element$iv : $this$firstOrNull$iv) {
            ModelEntry it = (ModelEntry) element$iv;
            if (Intrinsics.areEqual(it.getId(), id)) {
                obj = element$iv;
                break;
            }
        }
        return (ModelEntry) obj;
    }

    public final ModelEntry newestProviderNewestTextEntry() {
        ProviderConfig config = this._config.getValue();
        Iterable $this$filter$iv = config.getInstances();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((ProviderInstance) element$iv$iv).isEnabled()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv;
        List<ProviderInstance> enabledProviders = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.data.repository.ProviderRepository$newestProviderNewestTextEntry$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                ProviderInstance it = (ProviderInstance) t2;
                ProviderInstance it2 = (ProviderInstance) t;
                return ComparisonsKt.compareValues(Long.valueOf(it.getCreatedAt()), Long.valueOf(it2.getCreatedAt()));
            }
        });
        for (ProviderInstance instance : enabledProviders) {
            Iterable $this$filter$iv2 = config.getModelEntries();
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                ModelEntry it = (ModelEntry) element$iv$iv2;
                if (Intrinsics.areEqual(it.getProviderInstanceId(), instance.getId()) && !it.isHidden() && it.getModel().isTextOutput()) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            ModelEntry textEntry = (ModelEntry) CollectionsKt.lastOrNull((List) destination$iv$iv2);
            if (textEntry != null) {
                return textEntry;
            }
        }
        return null;
    }

    public final List<ModelEntry> enabledMemberEntries(ModelGroup group) {
        ModelEntry modelEntry;
        Object next;
        ModelEntry it;
        Intrinsics.checkNotNullParameter(group, "group");
        ProviderConfig config = this._config.getValue();
        Iterable $this$filter$iv = config.getInstances();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ProviderInstance it2 = (ProviderInstance) element$iv$iv;
            if (it2.isEnabled()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProviderInstance it3 = (ProviderInstance) item$iv$iv;
            destination$iv$iv2.add(it3.getId());
        }
        Set enabledIds = CollectionsKt.toSet((List) destination$iv$iv2);
        Iterable $this$mapNotNull$iv = group.getMemberEntryIds();
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String entryId = (String) element$iv$iv$iv;
            Iterator<T> it4 = config.getModelEntries().iterator();
            do {
                modelEntry = null;
                if (!it4.hasNext()) {
                    next = null;
                    break;
                }
                next = it4.next();
                it = (ModelEntry) next;
            } while (!Intrinsics.areEqual(it.getId(), entryId));
            ModelEntry entry = (ModelEntry) next;
            if (entry != null && enabledIds.contains(entry.getProviderInstanceId()) && !entry.isUnavailableFromProvider()) {
                modelEntry = entry;
            }
            if (modelEntry != null) {
                destination$iv$iv3.add(modelEntry);
            }
        }
        return (List) destination$iv$iv3;
    }

    public final ModelEntry firstEnabledMemberEntry(ModelGroup group) {
        Intrinsics.checkNotNullParameter(group, "group");
        return (ModelEntry) CollectionsKt.firstOrNull((List) enabledMemberEntries(group));
    }

    public final boolean hasAnyCredential(ProviderInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (usableApiKey(instance) != null) {
            return true;
        }
        if (OAuthManager.INSTANCE.needsReauth(this.context, instance.getId())) {
            return false;
        }
        OAuthManager mgr = OAuthManager.INSTANCE.forInstance(this.context, instance);
        if (mgr == null || !mgr.isAuthenticated()) {
            return OAuthManager.INSTANCE.hasStoredCredential(this.context, instance.getId());
        }
        return true;
    }

    public final List<ModelEntry> availableMemberEntries(ModelGroup group) {
        ModelEntry modelEntry;
        Object next;
        ProviderConfig config;
        Iterable $this$mapNotNull$iv;
        Object next2;
        Intrinsics.checkNotNullParameter(group, "group");
        ProviderConfig config2 = this._config.getValue();
        Iterable $this$mapNotNull$iv2 = group.getMemberEntryIds();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv2) {
            String entryId = (String) element$iv$iv$iv;
            Iterator<T> it = config2.getModelEntries().iterator();
            do {
                modelEntry = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ModelEntry) next).getId(), entryId));
            ModelEntry entry = (ModelEntry) next;
            if (entry == null || entry.isHidden()) {
                config = config2;
                $this$mapNotNull$iv = $this$mapNotNull$iv2;
            } else {
                Iterator<T> it2 = config2.getInstances().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        config = config2;
                        $this$mapNotNull$iv = $this$mapNotNull$iv2;
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    config = config2;
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    if (Intrinsics.areEqual(((ProviderInstance) next2).getId(), entry.getProviderInstanceId())) {
                        break;
                    }
                    config2 = config;
                    $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                }
                ProviderInstance instance = (ProviderInstance) next2;
                if (instance != null && instance.isEnabled() && hasAnyCredential(instance)) {
                    modelEntry = entry;
                }
            }
            if (modelEntry != null) {
                destination$iv$iv.add(modelEntry);
            }
            config2 = config;
            $this$mapNotNull$iv2 = $this$mapNotNull$iv;
        }
        List list = (List) destination$iv$iv;
        List $this$filter$iv = list;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ModelEntry it3 = (ModelEntry) element$iv$iv;
            if (GatewayHealth.INSTANCE.isEntryUsable(it3.getProviderInstanceId(), it3.getModel().getId())) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List healthy = (List) destination$iv$iv2;
        return healthy.isEmpty() ? list : healthy;
    }

    public final ModelEntry resolveTitleSubEntry() {
        ModelGroup group;
        String subGroupId = getDefaultSubGroupId();
        if (subGroupId == null || (group = group(subGroupId)) == null) {
            return null;
        }
        return (ModelEntry) CollectionsKt.firstOrNull((List) availableMemberEntries(group));
    }

    public final boolean isEntryProviderEnabled(String entryId) {
        Object obj;
        Object next;
        ModelEntry it;
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        ProviderConfig config = this._config.getValue();
        Iterator<T> it2 = config.getModelEntries().iterator();
        do {
            obj = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            it = (ModelEntry) next;
        } while (!Intrinsics.areEqual(it.getId(), entryId));
        ModelEntry entry = (ModelEntry) next;
        if (entry == null) {
            return false;
        }
        for (Object obj2 : config.getInstances()) {
            ProviderInstance it3 = (ProviderInstance) obj2;
            if (Intrinsics.areEqual(it3.getId(), entry.getProviderInstanceId())) {
                obj = obj2;
                break;
            }
        }
        ProviderInstance instance = (ProviderInstance) obj;
        if (instance == null) {
            return false;
        }
        return instance.isEnabled();
    }

    /* JADX WARN: Code duplicated, block: B:125:0x04c4 A[Catch: all -> 0x0bc3, TryCatch #0 {all -> 0x0bc3, blocks: (B:5:0x0014, B:6:0x006d, B:8:0x0073, B:10:0x0087, B:12:0x008d, B:13:0x00ad, B:15:0x00b3, B:16:0x00c6, B:17:0x0128, B:19:0x012e, B:21:0x0144, B:23:0x014a, B:24:0x014e, B:25:0x0165, B:27:0x016b, B:28:0x0181, B:29:0x0199, B:31:0x01a1, B:36:0x01bd, B:38:0x01c1, B:40:0x01c8, B:42:0x01d6, B:44:0x01dc, B:45:0x01ed, B:47:0x01f3, B:49:0x0209, B:51:0x020f, B:52:0x0239, B:54:0x023f, B:57:0x0268, B:58:0x0284, B:60:0x028e, B:65:0x02b9, B:67:0x02e3, B:69:0x0318, B:71:0x034a, B:73:0x0357, B:76:0x0366, B:95:0x03a6, B:97:0x03d2, B:102:0x03fd, B:105:0x0407, B:111:0x0421, B:113:0x042a, B:109:0x0411, B:99:0x03d8, B:79:0x0371, B:81:0x0377, B:83:0x037e, B:85:0x0389, B:94:0x03a0, B:114:0x046e, B:115:0x0492, B:117:0x0498, B:119:0x04a7, B:125:0x04c4, B:127:0x04ce, B:129:0x04df, B:130:0x052a, B:131:0x053c, B:133:0x0542, B:135:0x0552, B:137:0x0562, B:144:0x0586, B:146:0x0590, B:148:0x05a4, B:149:0x05ef, B:150:0x0607, B:152:0x060d, B:154:0x0623, B:156:0x0633, B:162:0x064a, B:164:0x0652, B:165:0x066d, B:167:0x0673, B:169:0x0681, B:171:0x0688, B:173:0x0691, B:174:0x069b, B:176:0x06c3, B:262:0x0bb4, B:56:0x0264), top: B:271:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0586 A[Catch: all -> 0x0bc3, TryCatch #0 {all -> 0x0bc3, blocks: (B:5:0x0014, B:6:0x006d, B:8:0x0073, B:10:0x0087, B:12:0x008d, B:13:0x00ad, B:15:0x00b3, B:16:0x00c6, B:17:0x0128, B:19:0x012e, B:21:0x0144, B:23:0x014a, B:24:0x014e, B:25:0x0165, B:27:0x016b, B:28:0x0181, B:29:0x0199, B:31:0x01a1, B:36:0x01bd, B:38:0x01c1, B:40:0x01c8, B:42:0x01d6, B:44:0x01dc, B:45:0x01ed, B:47:0x01f3, B:49:0x0209, B:51:0x020f, B:52:0x0239, B:54:0x023f, B:57:0x0268, B:58:0x0284, B:60:0x028e, B:65:0x02b9, B:67:0x02e3, B:69:0x0318, B:71:0x034a, B:73:0x0357, B:76:0x0366, B:95:0x03a6, B:97:0x03d2, B:102:0x03fd, B:105:0x0407, B:111:0x0421, B:113:0x042a, B:109:0x0411, B:99:0x03d8, B:79:0x0371, B:81:0x0377, B:83:0x037e, B:85:0x0389, B:94:0x03a0, B:114:0x046e, B:115:0x0492, B:117:0x0498, B:119:0x04a7, B:125:0x04c4, B:127:0x04ce, B:129:0x04df, B:130:0x052a, B:131:0x053c, B:133:0x0542, B:135:0x0552, B:137:0x0562, B:144:0x0586, B:146:0x0590, B:148:0x05a4, B:149:0x05ef, B:150:0x0607, B:152:0x060d, B:154:0x0623, B:156:0x0633, B:162:0x064a, B:164:0x0652, B:165:0x066d, B:167:0x0673, B:169:0x0681, B:171:0x0688, B:173:0x0691, B:174:0x069b, B:176:0x06c3, B:262:0x0bb4, B:56:0x0264), top: B:271:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x064a A[Catch: all -> 0x0bc3, TryCatch #0 {all -> 0x0bc3, blocks: (B:5:0x0014, B:6:0x006d, B:8:0x0073, B:10:0x0087, B:12:0x008d, B:13:0x00ad, B:15:0x00b3, B:16:0x00c6, B:17:0x0128, B:19:0x012e, B:21:0x0144, B:23:0x014a, B:24:0x014e, B:25:0x0165, B:27:0x016b, B:28:0x0181, B:29:0x0199, B:31:0x01a1, B:36:0x01bd, B:38:0x01c1, B:40:0x01c8, B:42:0x01d6, B:44:0x01dc, B:45:0x01ed, B:47:0x01f3, B:49:0x0209, B:51:0x020f, B:52:0x0239, B:54:0x023f, B:57:0x0268, B:58:0x0284, B:60:0x028e, B:65:0x02b9, B:67:0x02e3, B:69:0x0318, B:71:0x034a, B:73:0x0357, B:76:0x0366, B:95:0x03a6, B:97:0x03d2, B:102:0x03fd, B:105:0x0407, B:111:0x0421, B:113:0x042a, B:109:0x0411, B:99:0x03d8, B:79:0x0371, B:81:0x0377, B:83:0x037e, B:85:0x0389, B:94:0x03a0, B:114:0x046e, B:115:0x0492, B:117:0x0498, B:119:0x04a7, B:125:0x04c4, B:127:0x04ce, B:129:0x04df, B:130:0x052a, B:131:0x053c, B:133:0x0542, B:135:0x0552, B:137:0x0562, B:144:0x0586, B:146:0x0590, B:148:0x05a4, B:149:0x05ef, B:150:0x0607, B:152:0x060d, B:154:0x0623, B:156:0x0633, B:162:0x064a, B:164:0x0652, B:165:0x066d, B:167:0x0673, B:169:0x0681, B:171:0x0688, B:173:0x0691, B:174:0x069b, B:176:0x06c3, B:262:0x0bb4, B:56:0x0264), top: B:271:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:296:0x04c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x0589 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x064d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x03a0 A[Catch: all -> 0x0bc3, TryCatch #0 {all -> 0x0bc3, blocks: (B:5:0x0014, B:6:0x006d, B:8:0x0073, B:10:0x0087, B:12:0x008d, B:13:0x00ad, B:15:0x00b3, B:16:0x00c6, B:17:0x0128, B:19:0x012e, B:21:0x0144, B:23:0x014a, B:24:0x014e, B:25:0x0165, B:27:0x016b, B:28:0x0181, B:29:0x0199, B:31:0x01a1, B:36:0x01bd, B:38:0x01c1, B:40:0x01c8, B:42:0x01d6, B:44:0x01dc, B:45:0x01ed, B:47:0x01f3, B:49:0x0209, B:51:0x020f, B:52:0x0239, B:54:0x023f, B:57:0x0268, B:58:0x0284, B:60:0x028e, B:65:0x02b9, B:67:0x02e3, B:69:0x0318, B:71:0x034a, B:73:0x0357, B:76:0x0366, B:95:0x03a6, B:97:0x03d2, B:102:0x03fd, B:105:0x0407, B:111:0x0421, B:113:0x042a, B:109:0x0411, B:99:0x03d8, B:79:0x0371, B:81:0x0377, B:83:0x037e, B:85:0x0389, B:94:0x03a0, B:114:0x046e, B:115:0x0492, B:117:0x0498, B:119:0x04a7, B:125:0x04c4, B:127:0x04ce, B:129:0x04df, B:130:0x052a, B:131:0x053c, B:133:0x0542, B:135:0x0552, B:137:0x0562, B:144:0x0586, B:146:0x0590, B:148:0x05a4, B:149:0x05ef, B:150:0x0607, B:152:0x060d, B:154:0x0623, B:156:0x0633, B:162:0x064a, B:164:0x0652, B:165:0x066d, B:167:0x0673, B:169:0x0681, B:171:0x0688, B:173:0x0691, B:174:0x069b, B:176:0x06c3, B:262:0x0bb4, B:56:0x0264), top: B:271:0x0014 }] */
    public final void replaceEntries(final String instanceId, List<LLMModel> models) throws Throwable {
        Object element$iv;
        LinkedHashMap destination$iv$iv;
        boolean z;
        int count$iv;
        int $i$f$filter;
        int $i$f$filter2;
        Iterable $this$filter$iv;
        int $i$f$filter3;
        Map templateVoiceModelById;
        boolean z2;
        Iterable $this$filter$iv2;
        Set refreshedModelIds;
        boolean z3;
        LLMModel lLMModelCopy;
        String resolvedDisplayName;
        LLMModel baseModel;
        String it;
        ModelOverrides modelOverrides;
        String string;
        Iterable mockModels;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(models, "models");
        synchronized (this.configLock) {
            int i = 0;
            try {
                ensureConfigLoaded$app_githubDebug();
                Log.i(ModelReconciler.TAG, "[Restore][DIAG] replaceEntries ENTER instanceId=" + instanceId + " models=" + CollectionsKt.joinToString$default(models, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProviderRepository.replaceEntries$lambda$91$lambda$63((LLMModel) obj);
                    }
                }, 31, null));
                ProviderConfig config = workingCopy();
                Iterable $this$filter$iv3 = config.getModelEntries();
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv3) {
                    ModelEntry it2 = (ModelEntry) element$iv$iv;
                    Iterable $this$filter$iv4 = $this$filter$iv3;
                    if (Intrinsics.areEqual(it2.getProviderInstanceId(), instanceId)) {
                        destination$iv$iv2.add(element$iv$iv);
                    }
                    $this$filter$iv3 = $this$filter$iv4;
                }
                List<ModelEntry> existing = (List) destination$iv$iv2;
                List $this$map$iv = existing;
                Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    ModelEntry it3 = (ModelEntry) item$iv$iv;
                    destination$iv$iv3.add(it3.getId());
                }
                Set existingEntryIds = CollectionsKt.toSet((List) destination$iv$iv3);
                Log.i(ModelReconciler.TAG, "[Restore][DIAG] replaceEntries existing(before) instanceId=" + instanceId + " count=" + existing.size() + ": " + CollectionsKt.joinToString$default(existing, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProviderRepository.replaceEntries$lambda$91$lambda$66((ModelEntry) obj);
                    }
                }, 31, null));
                Map existingByModelId = new LinkedHashMap();
                for (ModelEntry entry : existing) {
                    String key = entry.getBaseModel().getId();
                    ModelEntry current = (ModelEntry) existingByModelId.get(key);
                    if (current == null || current.isCustom()) {
                        existingByModelId.put(key, entry);
                    }
                }
                List<LLMModel> $this$map$iv2 = models;
                Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                for (Object item$iv$iv2 : $this$map$iv2) {
                    LLMModel it4 = (LLMModel) item$iv$iv2;
                    destination$iv$iv4.add(it4.getId());
                    $this$map$iv2 = $this$map$iv2;
                }
                Set refreshedModelIds2 = CollectionsKt.toSet((List) destination$iv$iv4);
                Iterable $this$firstOrNull$iv = config.getInstances();
                Iterator it5 = $this$firstOrNull$iv.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it5.next();
                    ProviderInstance it6 = (ProviderInstance) element$iv;
                    Iterable $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                    if (Intrinsics.areEqual(it6.getId(), instanceId)) {
                        break;
                    } else {
                        $this$firstOrNull$iv = $this$firstOrNull$iv2;
                    }
                }
                ProviderInstance providerInstance = (ProviderInstance) element$iv;
                String instanceBaseURL = providerInstance != null ? providerInstance.getCustomBaseURL() : null;
                VoiceProviderTemplate voiceTemplate = VoiceProviderTemplate.INSTANCE.template(instanceBaseURL);
                if (voiceTemplate == null || (mockModels = voiceTemplate.getMockModels()) == null) {
                    destination$iv$iv = MapsKt.emptyMap();
                } else {
                    Iterable $this$filter$iv5 = mockModels;
                    Collection destination$iv$iv5 = new ArrayList();
                    for (Object element$iv$iv2 : $this$filter$iv5) {
                        Iterable $this$filter$iv6 = $this$filter$iv5;
                        LLMModel it7 = (LLMModel) element$iv$iv2;
                        if (VoiceModalityKt.getHasVoiceModality(it7)) {
                            destination$iv$iv5.add(element$iv$iv2);
                        }
                        $this$filter$iv5 = $this$filter$iv6;
                    }
                    Iterable $this$associateBy$iv = (List) destination$iv$iv5;
                    int $i$f$associateBy = 0;
                    int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                    destination$iv$iv = new LinkedHashMap(capacity$iv);
                    for (Object element$iv$iv3 : $this$associateBy$iv) {
                        LLMModel it8 = (LLMModel) element$iv$iv3;
                        destination$iv$iv.put(it8.getId(), element$iv$iv3);
                        $this$associateBy$iv = $this$associateBy$iv;
                        $i$f$associateBy = $i$f$associateBy;
                    }
                }
                Map templateVoiceModelById2 = destination$iv$iv;
                Iterable $this$map$iv3 = models;
                int i2 = 10;
                Collection destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                Iterator it9 = $this$map$iv3.iterator();
                while (true) {
                    z = true;
                    if (!it9.hasNext()) {
                        break;
                    }
                    Object item$iv$iv3 = it9.next();
                    LLMModel model = (LLMModel) item$iv$iv3;
                    ModelEntry prior = (ModelEntry) existingByModelId.get(model.getId());
                    Collection destination$iv$iv7 = destination$iv$iv6;
                    Log.i(ModelReconciler.TAG, "[Restore][DIAG] replaceEntries lookup key=" + model.getId() + " hit=" + (prior != null) + (prior != null ? " prior.baseModel.id=" + prior.getBaseModel().getId() : ""));
                    LLMModel lLMModelWithInferredVoiceModality = VoiceModalityKt.withInferredVoiceModality(model);
                    Object resolved = model.getId();
                    LLMModel tplModel = (LLMModel) templateVoiceModelById2.get(resolved);
                    if (tplModel != null) {
                        lLMModelCopy = lLMModelWithInferredVoiceModality.copy((13221 & 1) != 0 ? lLMModelWithInferredVoiceModality.id : null, (13221 & 2) != 0 ? lLMModelWithInferredVoiceModality.displayName : null, (13221 & 4) != 0 ? lLMModelWithInferredVoiceModality.provider : null, (13221 & 8) != 0 ? lLMModelWithInferredVoiceModality.contextWindow : null, (13221 & 16) != 0 ? lLMModelWithInferredVoiceModality.maxOutputTokens : null, (13221 & 32) != 0 ? lLMModelWithInferredVoiceModality.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? lLMModelWithInferredVoiceModality.supportsReasoning : null, (13221 & 128) != 0 ? lLMModelWithInferredVoiceModality.interleavedReasoningField : null, (13221 & 256) != 0 ? lLMModelWithInferredVoiceModality.reasoningEffortValues : null, (13221 & 512) != 0 ? lLMModelWithInferredVoiceModality.declaresNoEffortTiers : null, (13221 & 1024) != 0 ? lLMModelWithInferredVoiceModality.inputModalities : tplModel.getInputModalities(), (13221 & 2048) != 0 ? lLMModelWithInferredVoiceModality.outputModalities : tplModel.getOutputModalities(), (13221 & 4096) != 0 ? lLMModelWithInferredVoiceModality.voiceRole : null, (13221 & 8192) != 0 ? lLMModelWithInferredVoiceModality.serviceTiers : null);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    } else {
                        lLMModelCopy = lLMModelWithInferredVoiceModality;
                    }
                    if (!StringsKt.isBlank(model.getDisplayName()) && !Intrinsics.areEqual(model.getDisplayName(), model.getId())) {
                        resolvedDisplayName = model.getDisplayName();
                    } else if (prior == null || (baseModel = prior.getBaseModel()) == null || (it = baseModel.getDisplayName()) == null) {
                        resolvedDisplayName = model.getDisplayName();
                    } else {
                        if (StringsKt.isBlank(it) || Intrinsics.areEqual(it, model.getId())) {
                            z = false;
                        }
                        if (!z) {
                            it = null;
                        }
                        if (it != null) {
                            resolvedDisplayName = it;
                        } else {
                            resolvedDisplayName = model.getDisplayName();
                        }
                    }
                    LLMModel lLMModel = lLMModelCopy;
                    LLMModel lLMModelCopy2 = lLMModel.copy((13221 & 1) != 0 ? lLMModel.id : null, (13221 & 2) != 0 ? lLMModel.displayName : resolvedDisplayName, (13221 & 4) != 0 ? lLMModel.provider : null, (13221 & 8) != 0 ? lLMModel.contextWindow : null, (13221 & 16) != 0 ? lLMModel.maxOutputTokens : null, (13221 & 32) != 0 ? lLMModel.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? lLMModel.supportsReasoning : null, (13221 & 128) != 0 ? lLMModel.interleavedReasoningField : null, (13221 & 256) != 0 ? lLMModel.reasoningEffortValues : null, (13221 & 512) != 0 ? lLMModel.declaresNoEffortTiers : null, (13221 & 1024) != 0 ? lLMModel.inputModalities : null, (13221 & 2048) != 0 ? lLMModel.outputModalities : null, (13221 & 4096) != 0 ? lLMModel.voiceRole : null, (13221 & 8192) != 0 ? lLMModel.serviceTiers : null);
                    if (prior == null || (modelOverrides = prior.getOverrides()) == null) {
                        modelOverrides = new ModelOverrides((String) null, (Integer) null, (Integer) null, (Boolean) null, (List) null, (List) null, (ThinkingLevel) null, (Double) null, (Double) null, (Map) null, (JsonObject) null, 2047, (DefaultConstructorMarker) null);
                    }
                    ModelOverrides modelOverrides2 = modelOverrides;
                    boolean zIsHidden = prior != null ? prior.isHidden() : false;
                    if (prior == null || (string = prior.getId()) == null) {
                        string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    }
                    Set refreshedModelIds3 = refreshedModelIds2;
                    ModelEntry modelEntry = new ModelEntry(instanceId, lLMModelCopy2, modelOverrides2, false, zIsHidden, string, prior != null ? prior.getUserModifiedAt() : null, null);
                    destination$iv$iv6 = destination$iv$iv7;
                    destination$iv$iv6.add(modelEntry);
                    existingEntryIds = existingEntryIds;
                    i2 = 10;
                    i = i;
                    $this$map$iv3 = $this$map$iv3;
                    instanceBaseURL = instanceBaseURL;
                    existingByModelId = existingByModelId;
                    templateVoiceModelById2 = templateVoiceModelById2;
                    refreshedModelIds2 = refreshedModelIds3;
                    throw th;
                }
                Map templateVoiceModelById3 = templateVoiceModelById2;
                Set refreshedModelIds4 = refreshedModelIds2;
                Set existingEntryIds2 = existingEntryIds;
                List newEntries = (List) destination$iv$iv6;
                List $this$filter$iv7 = existing;
                Collection destination$iv$iv8 = new ArrayList();
                for (Object element$iv$iv4 : $this$filter$iv7) {
                    ModelEntry it10 = (ModelEntry) element$iv$iv4;
                    if (it10.isCustom()) {
                        $this$filter$iv2 = $this$filter$iv7;
                        refreshedModelIds = refreshedModelIds4;
                        z3 = refreshedModelIds.contains(it10.getBaseModel().getId()) ? false : true;
                        if (z3) {
                            destination$iv$iv8.add(element$iv$iv4);
                        }
                        refreshedModelIds4 = refreshedModelIds;
                        $this$filter$iv7 = $this$filter$iv2;
                    } else {
                        $this$filter$iv2 = $this$filter$iv7;
                        refreshedModelIds = refreshedModelIds4;
                    }
                    if (z3) {
                        destination$iv$iv8.add(element$iv$iv4);
                    }
                    refreshedModelIds4 = refreshedModelIds;
                    $this$filter$iv7 = $this$filter$iv2;
                }
                Set refreshedModelIds5 = refreshedModelIds4;
                List remainingCustom = (List) destination$iv$iv8;
                if (!remainingCustom.isEmpty()) {
                    Log.i(ModelReconciler.TAG, "[Restore][DIAG] replaceEntries remainingCustom BRANCH HIT instanceId=" + instanceId + " count=" + remainingCustom.size() + ": " + CollectionsKt.joinToString$default(remainingCustom, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ProviderRepository.replaceEntries$lambda$91$lambda$75((ModelEntry) obj);
                        }
                    }, 31, null));
                }
                List $this$filter$iv8 = existing;
                int $i$f$filter4 = 0;
                Collection destination$iv$iv9 = new ArrayList();
                for (Object element$iv$iv5 : $this$filter$iv8) {
                    ModelEntry e = (ModelEntry) element$iv$iv5;
                    if (e.isCustom()) {
                        $this$filter$iv = $this$filter$iv8;
                        $i$f$filter3 = $i$f$filter4;
                        templateVoiceModelById = templateVoiceModelById3;
                    } else {
                        $this$filter$iv = $this$filter$iv8;
                        if (refreshedModelIds5.contains(e.getBaseModel().getId())) {
                            $i$f$filter3 = $i$f$filter4;
                            templateVoiceModelById = templateVoiceModelById3;
                        } else {
                            $i$f$filter3 = $i$f$filter4;
                            templateVoiceModelById = templateVoiceModelById3;
                            z2 = templateVoiceModelById.containsKey(e.getBaseModel().getId());
                            if (z2) {
                                destination$iv$iv9.add(element$iv$iv5);
                            }
                            templateVoiceModelById3 = templateVoiceModelById;
                            $i$f$filter4 = $i$f$filter3;
                            $this$filter$iv8 = $this$filter$iv;
                        }
                    }
                    if (z2) {
                        destination$iv$iv9.add(element$iv$iv5);
                    }
                    templateVoiceModelById3 = templateVoiceModelById;
                    $i$f$filter4 = $i$f$filter3;
                    $this$filter$iv8 = $this$filter$iv;
                }
                Map templateVoiceModelById4 = templateVoiceModelById3;
                List preservedVoice = (List) destination$iv$iv9;
                if (!preservedVoice.isEmpty()) {
                    Log.i(ModelReconciler.TAG, "[Restore][DIAG] replaceEntries preservedVoice BRANCH HIT instanceId=" + instanceId + " count=" + preservedVoice.size() + ": " + CollectionsKt.joinToString$default(preservedVoice, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ProviderRepository.replaceEntries$lambda$91$lambda$77((ModelEntry) obj);
                        }
                    }, 31, null));
                }
                long nowMs = System.currentTimeMillis();
                List $this$filter$iv9 = existing;
                int $i$f$filter5 = 0;
                Collection destination$iv$iv10 = new ArrayList();
                for (Object element$iv$iv6 : $this$filter$iv9) {
                    Iterable $this$filter$iv10 = $this$filter$iv9;
                    ModelEntry e2 = (ModelEntry) element$iv$iv6;
                    if (e2.isCustom()) {
                        $i$f$filter = $i$f$filter5;
                    } else {
                        $i$f$filter = $i$f$filter5;
                        if (!refreshedModelIds5.contains(e2.getBaseModel().getId()) && !templateVoiceModelById4.containsKey(e2.getBaseModel().getId())) {
                            $i$f$filter2 = 1;
                        }
                        if ($i$f$filter2 != 0) {
                            destination$iv$iv10.add(element$iv$iv6);
                        }
                        $this$filter$iv9 = $this$filter$iv10;
                        $i$f$filter5 = $i$f$filter;
                    }
                    $i$f$filter2 = 0;
                    if ($i$f$filter2 != 0) {
                        destination$iv$iv10.add(element$iv$iv6);
                    }
                    $this$filter$iv9 = $this$filter$iv10;
                    $i$f$filter5 = $i$f$filter;
                }
                List<ModelEntry> absentCatalog = (List) destination$iv$iv10;
                List keptAbsent = new ArrayList();
                List expiredAbsent = new ArrayList();
                for (ModelEntry entry2 : absentCatalog) {
                    Long absentSince = entry2.getAbsentSince();
                    long since = absentSince != null ? absentSince.longValue() : nowMs;
                    if (nowMs - since > 604800000) {
                        expiredAbsent.add(entry2);
                    } else {
                        keptAbsent.add(entry2.copy((253 & 1) != 0 ? entry2.providerInstanceId : null, (253 & 2) != 0 ? entry2.baseModel : null, (253 & 4) != 0 ? entry2.overrides : null, (253 & 8) != 0 ? entry2.isCustom : false, (253 & 16) != 0 ? entry2.isHidden : false, (253 & 32) != 0 ? entry2.uuid : null, (253 & 64) != 0 ? entry2.userModifiedAt : null, (253 & 128) != 0 ? entry2.absentSince : Long.valueOf(since)));
                    }
                    refreshedModelIds5 = refreshedModelIds5;
                }
                if (!keptAbsent.isEmpty()) {
                    try {
                        int size = keptAbsent.size();
                        List $this$map$iv4 = keptAbsent;
                        Collection destination$iv$iv11 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                        Iterable $this$mapTo$iv$iv = $this$map$iv4;
                        for (Object item$iv$iv4 : $this$mapTo$iv$iv) {
                            ModelEntry it11 = (ModelEntry) item$iv$iv4;
                            destination$iv$iv11.add(it11.getBaseModel().getId());
                            $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                        }
                        Log.i(ModelReconciler.TAG, "[ModelList] replaceEntries kept " + size + " unlisted catalog entr(ies) within the 168h grace window: " + CollectionsKt.take((List) destination$iv$iv11, 10));
                    } catch (Throwable th) {
                        th = th;
                    }
                }
                if (!expiredAbsent.isEmpty()) {
                    int size2 = expiredAbsent.size();
                    List $this$map$iv5 = expiredAbsent;
                    int $i$f$map = CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10);
                    Collection destination$iv$iv12 = new ArrayList($i$f$map);
                    for (Object item$iv$iv5 : $this$map$iv5) {
                        ModelEntry it12 = (ModelEntry) item$iv$iv5;
                        destination$iv$iv12.add(it12.getBaseModel().getId());
                        $this$map$iv5 = $this$map$iv5;
                    }
                    Log.i(ModelReconciler.TAG, "[ModelList] replaceEntries dropped " + size2 + " catalog entr(ies) absent beyond the grace window: " + CollectionsKt.take((List) destination$iv$iv12, 10));
                }
                Iterable $this$filter$iv11 = config.getModelEntries();
                int $i$f$filter6 = 0;
                Collection destination$iv$iv13 = new ArrayList();
                for (Object element$iv$iv7 : $this$filter$iv11) {
                    Iterable $this$filter$iv12 = $this$filter$iv11;
                    ModelEntry it13 = (ModelEntry) element$iv$iv7;
                    int $i$f$filter7 = $i$f$filter6;
                    if (Intrinsics.areEqual(it13.getProviderInstanceId(), instanceId)) {
                        destination$iv$iv13.add(element$iv$iv7);
                    }
                    $this$filter$iv11 = $this$filter$iv12;
                    $i$f$filter6 = $i$f$filter7;
                }
                List entriesToRemove = (List) destination$iv$iv13;
                int size3 = entriesToRemove.size();
                List $this$map$iv6 = entriesToRemove;
                int $i$f$map2 = CollectionsKt.collectionSizeOrDefault($this$map$iv6, 10);
                Collection destination$iv$iv14 = new ArrayList($i$f$map2);
                for (Object item$iv$iv6 : $this$map$iv6) {
                    ModelEntry it14 = (ModelEntry) item$iv$iv6;
                    destination$iv$iv14.add(it14.getBaseModel().getId());
                    $this$map$iv6 = $this$map$iv6;
                }
                Log.i(ModelReconciler.TAG, "[Restore][DIAG] replaceEntries removeAll about to remove instanceId=" + instanceId + " count=" + size3 + " ids=" + ((List) destination$iv$iv14));
                CollectionsKt.removeAll((List) config.getModelEntries(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ProviderRepository.replaceEntries$lambda$91$lambda$83(instanceId, (ModelEntry) obj));
                    }
                });
                Iterable $this$count$iv = config.getModelEntries();
                if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                    count$iv = 0;
                } else {
                    count$iv = 0;
                    for (Object element$iv2 : $this$count$iv) {
                        ModelEntry it15 = (ModelEntry) element$iv2;
                        $this$count$iv = $this$count$iv;
                        if (Intrinsics.areEqual(it15.getProviderInstanceId(), instanceId)) {
                            count$iv++;
                            if (count$iv < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                }
                int remainingAfterRemove = count$iv;
                Log.i(ModelReconciler.TAG, "[Restore][DIAG] replaceEntries post-removeAll instanceId=" + instanceId + " remaining=" + remainingAfterRemove + " (expected 0)");
                config.getModelEntries().addAll(newEntries);
                config.getModelEntries().addAll(remainingCustom);
                config.getModelEntries().addAll(keptAbsent);
                if (!preservedVoice.isEmpty()) {
                    config.getModelEntries().addAll(preservedVoice);
                    int size4 = preservedVoice.size();
                    List $this$map$iv7 = preservedVoice;
                    Collection destination$iv$iv15 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv7, 10));
                    Iterable $this$mapTo$iv$iv2 = $this$map$iv7;
                    for (Object item$iv$iv7 : $this$mapTo$iv$iv2) {
                        ModelEntry it16 = (ModelEntry) item$iv$iv7;
                        destination$iv$iv15.add(it16.getBaseModel().getId());
                        $this$mapTo$iv$iv2 = $this$mapTo$iv$iv2;
                    }
                    Log.i(ModelReconciler.TAG, "[ModelList] replaceEntries preserved " + size4 + " voice-template seed entries: " + CollectionsKt.take((List) destination$iv$iv15, 10));
                }
                Iterable $this$filter$iv13 = config.getModelEntries();
                Collection destination$iv$iv16 = new ArrayList();
                for (Object element$iv$iv8 : $this$filter$iv13) {
                    ModelEntry it17 = (ModelEntry) element$iv$iv8;
                    Iterable $this$filter$iv14 = $this$filter$iv13;
                    if (Intrinsics.areEqual(it17.getProviderInstanceId(), instanceId)) {
                        destination$iv$iv16.add(element$iv$iv8);
                    }
                    $this$filter$iv13 = $this$filter$iv14;
                }
                List finalForInstance = (List) destination$iv$iv16;
                Log.i(ModelReconciler.TAG, "[Restore][DIAG] replaceEntries FINAL instanceId=" + instanceId + " count=" + finalForInstance.size() + ": " + CollectionsKt.joinToString$default(finalForInstance, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProviderRepository.replaceEntries$lambda$91$lambda$87((ModelEntry) obj);
                    }
                }, 31, null));
                Iterable $this$map$iv8 = config.getModelEntries();
                Collection destination$iv$iv17 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv8, 10));
                for (Object item$iv$iv8 : $this$map$iv8) {
                    ModelEntry it18 = (ModelEntry) item$iv$iv8;
                    destination$iv$iv17.add(it18.getId());
                    finalForInstance = finalForInstance;
                }
                Set survivingEntryIds = CollectionsKt.toSet((List) destination$iv$iv17);
                final Set prunedEntryIds = SetsKt.minus(existingEntryIds2, (Iterable) survivingEntryIds);
                if (!prunedEntryIds.isEmpty()) {
                    if (existing.size() < 4 || models.size() * 2 >= existing.size()) {
                        z = false;
                    }
                    boolean suspiciousShrink = z;
                    if (suspiciousShrink) {
                        Integer.valueOf(Log.w(ModelReconciler.TAG, "[ModelList] replaceEntries SUSPICIOUS SHRINK before=" + existing.size() + " after=" + models.size() + " — group references PRESERVED as stale"));
                    } else {
                        int i3 = 0;
                        int size5 = config.getModelGroups().size();
                        while (i3 < size5) {
                            int before = config.getModelGroups().get(i3).getMemberEntryIds().size();
                            CollectionsKt.removeAll((List) config.getModelGroups().get(i3).getMemberEntryIds(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda38
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Boolean.valueOf(ProviderRepository.replaceEntries$lambda$91$lambda$89(prunedEntryIds, (String) obj));
                                }
                            });
                            int removed = before - config.getModelGroups().get(i3).getMemberEntryIds().size();
                            if (removed > 0) {
                                Log.i(ModelReconciler.TAG, "[ModelList] replaceEntries pruned " + removed + " stale refs from group '" + config.getModelGroups().get(i3).getName() + "'");
                            }
                            i3++;
                            suspiciousShrink = suspiciousShrink;
                            remainingCustom = remainingCustom;
                            preservedVoice = preservedVoice;
                        }
                        int agentBefore = config.getAgentLoopModelEntryIds().size();
                        CollectionsKt.removeAll((List) config.getAgentLoopModelEntryIds(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(ProviderRepository.replaceEntries$lambda$91$lambda$90(prunedEntryIds, (String) obj));
                            }
                        });
                        int agentRemoved = agentBefore - config.getAgentLoopModelEntryIds().size();
                        if (agentRemoved > 0) {
                            Log.i(ModelReconciler.TAG, "[ModelList] replaceEntries pruned " + agentRemoved + " stale agent-loop entry pins");
                        }
                        Unit unit3 = Unit.INSTANCE;
                    }
                }
                saveConfig(config);
                markInstanceFetched(instanceId);
                Unit unit4 = Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence replaceEntries$lambda$91$lambda$63(LLMModel m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return "(id=" + m.getId() + ", displayName=" + m.getDisplayName() + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence replaceEntries$lambda$91$lambda$66(ModelEntry e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return "(baseModel.id=" + e.getBaseModel().getId() + ", displayName=" + e.getBaseModel().getDisplayName() + ", uuid=" + e.getId() + ", isCustom=" + e.isCustom() + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence replaceEntries$lambda$91$lambda$75(ModelEntry e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return "(baseModel.id=" + e.getBaseModel().getId() + ", uuid=" + e.getId() + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence replaceEntries$lambda$91$lambda$77(ModelEntry e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return "(baseModel.id=" + e.getBaseModel().getId() + ", uuid=" + e.getId() + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean replaceEntries$lambda$91$lambda$83(String $instanceId, ModelEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getProviderInstanceId(), $instanceId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence replaceEntries$lambda$91$lambda$87(ModelEntry e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return "(baseModel.id=" + e.getBaseModel().getId() + ", displayName=" + e.getBaseModel().getDisplayName() + ", uuid=" + e.getId() + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean replaceEntries$lambda$91$lambda$89(Set $prunedEntryIds, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $prunedEntryIds.contains(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean replaceEntries$lambda$91$lambda$90(Set $prunedEntryIds, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $prunedEntryIds.contains(it);
    }

    public final void addEntry(ModelEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            if (!entry.isCustom()) {
                Iterable $this$any$iv = config.getModelEntries();
                boolean z = false;
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    for (Object element$iv : $this$any$iv) {
                        ModelEntry it = (ModelEntry) element$iv;
                        if (Intrinsics.areEqual(it.getProviderInstanceId(), entry.getProviderInstanceId()) && Intrinsics.areEqual(it.getBaseModel().getId(), entry.getBaseModel().getId())) {
                            z = true;
                            break;
                        }
                    }
                }
                boolean exists = z;
                if (exists) {
                    return;
                }
            }
            config.getModelEntries().add(entry);
            saveConfig(config);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void updateEntry(ModelEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            int index$iv = 0;
            Iterator<ModelEntry> it = config.getModelEntries().iterator();
            while (true) {
                if (it.hasNext()) {
                    Object item$iv = it.next();
                    ModelEntry it2 = (ModelEntry) item$iv;
                    if (Intrinsics.areEqual(it2.getId(), entry.getId())) {
                        break;
                    } else {
                        index$iv++;
                    }
                } else {
                    index$iv = -1;
                    break;
                }
            }
            int idx = index$iv;
            if (idx >= 0) {
                config.getModelEntries().set(idx, entry.copy((253 & 1) != 0 ? entry.providerInstanceId : null, (253 & 2) != 0 ? entry.baseModel : null, (253 & 4) != 0 ? entry.overrides : null, (253 & 8) != 0 ? entry.isCustom : false, (253 & 16) != 0 ? entry.isHidden : false, (253 & 32) != 0 ? entry.uuid : null, (253 & 64) != 0 ? entry.userModifiedAt : Long.valueOf(System.currentTimeMillis()), (253 & 128) != 0 ? entry.absentSince : null));
                saveConfig(config);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void removeEntry(final String entryId) {
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            CollectionsKt.removeAll((List) config.getModelEntries(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ProviderRepository.removeEntry$lambda$100$lambda$96(entryId, (ModelEntry) obj));
                }
            });
            Iterable $this$forEach$iv = config.getModelGroups();
            for (Object element$iv : $this$forEach$iv) {
                ModelGroup group = (ModelGroup) element$iv;
                CollectionsKt.removeAll((List) group.getMemberEntryIds(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ProviderRepository.removeEntry$lambda$100$lambda$98$lambda$97(entryId, (String) obj));
                    }
                });
            }
            CollectionsKt.removeAll((List) config.getAgentLoopModelEntryIds(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ProviderRepository.removeEntry$lambda$100$lambda$99(entryId, (String) obj));
                }
            });
            saveConfig(config);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeEntry$lambda$100$lambda$96(String $entryId, ModelEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getId(), $entryId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeEntry$lambda$100$lambda$98$lambda$97(String $entryId, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it, $entryId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeEntry$lambda$100$lambda$99(String $entryId, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it, $entryId);
    }

    public final void addGroup(ModelGroup group) {
        Intrinsics.checkNotNullParameter(group, "group");
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            config.getModelGroups().add(group);
            saveConfig(config);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void updateGroup(ModelGroup group) {
        Intrinsics.checkNotNullParameter(group, "group");
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            int index$iv = 0;
            Iterator<ModelGroup> it = config.getModelGroups().iterator();
            while (true) {
                if (it.hasNext()) {
                    Object item$iv = it.next();
                    ModelGroup it2 = (ModelGroup) item$iv;
                    if (Intrinsics.areEqual(it2.getId(), group.getId())) {
                        break;
                    } else {
                        index$iv++;
                    }
                } else {
                    index$iv = -1;
                    break;
                }
            }
            int idx = index$iv;
            if (idx >= 0) {
                config.getModelGroups().set(idx, group.copy((251 & 1) != 0 ? group.id : null, (251 & 2) != 0 ? group.name : null, (251 & 4) != 0 ? group.memberEntryIds : CollectionsKt.toMutableList((Collection) group.getMemberEntryIds()), (251 & 8) != 0 ? group.strategy : null, (251 & 16) != 0 ? group.fallbackStrategy : null, (251 & 32) != 0 ? group.defaultThinkingLevel : null, (251 & 64) != 0 ? group.contextLimitTokens : null, (251 & 128) != 0 ? group.lastContextLimitTokens : null));
                saveConfig(config);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void removeGroup(final String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            CollectionsKt.removeAll((List) config.getModelGroups(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ProviderRepository.removeGroup$lambda$107$lambda$104(groupId, (ModelGroup) obj));
                }
            });
            if (Intrinsics.areEqual(config.getDefaultPrimaryGroupId(), groupId)) {
                config.setDefaultPrimaryGroupId(null);
            }
            if (Intrinsics.areEqual(config.getDefaultSubGroupId(), groupId)) {
                config.setDefaultSubGroupId(null);
            }
            if (Intrinsics.areEqual(config.getVoiceInputGroupId(), groupId)) {
                config.setVoiceInputGroupId(null);
            }
            if (Intrinsics.areEqual(config.getVoiceOutputGroupId(), groupId)) {
                config.setVoiceOutputGroupId(null);
            }
            if (Intrinsics.areEqual(config.getVisionGroupId(), groupId)) {
                config.setVisionGroupId(null);
            }
            CollectionsKt.removeAll((List) config.getAgentLoopGroupIds(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ProviderRepository.removeGroup$lambda$107$lambda$105(groupId, (String) obj));
                }
            });
            Iterable $this$forEachIndexed$iv = config.getSubAgents();
            int i = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SubAgentDefinition def = (SubAgentDefinition) item$iv;
                if (Intrinsics.areEqual(def.getModelGroupId(), groupId)) {
                    config.getSubAgents().set(i, SubAgentDefinition.copy$default(def, null, null, null, null, null, null, false, 0, 0L, 495, null));
                }
                i = index$iv;
            }
            saveConfig(config);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeGroup$lambda$107$lambda$104(String $groupId, ModelGroup it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getId(), $groupId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeGroup$lambda$107$lambda$105(String $groupId, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it, $groupId);
    }

    public final void setAgentLoopEntryIds(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            config.getAgentLoopModelEntryIds().clear();
            config.getAgentLoopModelEntryIds().addAll(CollectionsKt.distinct(ids));
            saveConfig(config);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void setAgentLoopGroupIds(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            config.getAgentLoopGroupIds().clear();
            config.getAgentLoopGroupIds().addAll(CollectionsKt.distinct(ids));
            saveConfig(config);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void addAgentLoopEntry(String entryId) {
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        List cur = CollectionsKt.toList(this._config.getValue().getAgentLoopModelEntryIds());
        if (cur.contains(entryId)) {
            return;
        }
        setAgentLoopEntryIds(CollectionsKt.plus((Collection<? extends String>) cur, entryId));
    }

    public final void removeAgentLoopEntry(String entryId) {
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        List cur = CollectionsKt.toList(this._config.getValue().getAgentLoopModelEntryIds());
        if (cur.contains(entryId)) {
            List $this$filterNot$iv = cur;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterNot$iv) {
                String it = (String) element$iv$iv;
                if (!Intrinsics.areEqual(it, entryId)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            setAgentLoopEntryIds((List) destination$iv$iv);
        }
    }

    public final void addAgentLoopGroup(String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        List cur = CollectionsKt.toList(this._config.getValue().getAgentLoopGroupIds());
        if (cur.contains(groupId)) {
            return;
        }
        setAgentLoopGroupIds(CollectionsKt.plus((Collection<? extends String>) cur, groupId));
    }

    public final void removeAgentLoopGroup(String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        List cur = CollectionsKt.toList(this._config.getValue().getAgentLoopGroupIds());
        if (cur.contains(groupId)) {
            List $this$filterNot$iv = cur;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterNot$iv) {
                String it = (String) element$iv$iv;
                if (!Intrinsics.areEqual(it, groupId)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            setAgentLoopGroupIds((List) destination$iv$iv);
        }
    }

    public final void reorderAgentLoopEntries(List<String> newOrder) {
        Intrinsics.checkNotNullParameter(newOrder, "newOrder");
        Set cur = CollectionsKt.toSet(this._config.getValue().getAgentLoopModelEntryIds());
        if (Intrinsics.areEqual(CollectionsKt.toSet(newOrder), cur)) {
            setAgentLoopEntryIds(newOrder);
        }
    }

    public final void reorderAgentLoopGroups(List<String> newOrder) {
        Intrinsics.checkNotNullParameter(newOrder, "newOrder");
        Set cur = CollectionsKt.toSet(this._config.getValue().getAgentLoopGroupIds());
        if (Intrinsics.areEqual(CollectionsKt.toSet(newOrder), cur)) {
            setAgentLoopGroupIds(newOrder);
        }
    }

    public final void reorderInstances(List<String> newOrder) {
        Intrinsics.checkNotNullParameter(newOrder, "newOrder");
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            List<ProviderInstance> current = CollectionsKt.toList(config.getInstances());
            if (current.isEmpty()) {
                return;
            }
            List $this$associateBy$iv = current;
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
            Map destination$iv$iv = new LinkedHashMap(capacity$iv);
            for (Object element$iv$iv : $this$associateBy$iv) {
                ProviderInstance it = (ProviderInstance) element$iv$iv;
                destination$iv$iv.put(it.getId(), element$iv$iv);
            }
            LinkedHashSet seen = new LinkedHashSet();
            ArrayList reordered = new ArrayList(current.size());
            for (String id : newOrder) {
                ProviderInstance inst = (ProviderInstance) destination$iv$iv.get(id);
                if (inst != null && seen.add(id)) {
                    reordered.add(inst);
                }
            }
            for (ProviderInstance inst2 : current) {
                if (seen.add(inst2.getId())) {
                    reordered.add(inst2);
                }
            }
            ArrayList $this$map$iv = reordered;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ProviderInstance it2 = (ProviderInstance) item$iv$iv;
                destination$iv$iv2.add(it2.getId());
                $this$map$iv = $this$map$iv;
            }
            ArrayList arrayList = (List) destination$iv$iv2;
            List $this$map$iv2 = current;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                ProviderInstance it3 = (ProviderInstance) item$iv$iv2;
                destination$iv$iv3.add(it3.getId());
            }
            if (Intrinsics.areEqual(arrayList, (List) destination$iv$iv3)) {
                return;
            }
            synchronized (this.configLock) {
                config.getInstances().clear();
                config.getInstances().addAll(reordered);
                saveConfig(config);
                Unit unit = Unit.INSTANCE;
            }
            Unit unit2 = Unit.INSTANCE;
        }
    }

    public final void reorderModelGroups(List<String> newOrder) {
        Intrinsics.checkNotNullParameter(newOrder, "newOrder");
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            List<ModelGroup> current = CollectionsKt.toList(config.getModelGroups());
            if (current.isEmpty()) {
                return;
            }
            List $this$associateBy$iv = current;
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
            Map destination$iv$iv = new LinkedHashMap(capacity$iv);
            for (Object element$iv$iv : $this$associateBy$iv) {
                ModelGroup it = (ModelGroup) element$iv$iv;
                destination$iv$iv.put(it.getId(), element$iv$iv);
            }
            LinkedHashSet seen = new LinkedHashSet();
            ArrayList reordered = new ArrayList(current.size());
            for (String id : newOrder) {
                ModelGroup group = (ModelGroup) destination$iv$iv.get(id);
                if (group != null && seen.add(id)) {
                    reordered.add(group);
                }
            }
            for (ModelGroup group2 : current) {
                if (seen.add(group2.getId())) {
                    reordered.add(group2);
                }
            }
            ArrayList $this$map$iv = reordered;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ModelGroup it2 = (ModelGroup) item$iv$iv;
                destination$iv$iv2.add(it2.getId());
                $this$map$iv = $this$map$iv;
            }
            ArrayList arrayList = (List) destination$iv$iv2;
            List $this$map$iv2 = current;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                ModelGroup it3 = (ModelGroup) item$iv$iv2;
                destination$iv$iv3.add(it3.getId());
            }
            if (Intrinsics.areEqual(arrayList, (List) destination$iv$iv3)) {
                return;
            }
            synchronized (this.configLock) {
                config.getModelGroups().clear();
                config.getModelGroups().addAll(reordered);
                saveConfig(config);
                Unit unit = Unit.INSTANCE;
            }
            Unit unit2 = Unit.INSTANCE;
        }
    }

    public final List<ModelEntry> resolvedAgentLoopEntries() {
        Object next;
        Object next2;
        ModelEntry it;
        ModelGroup it2;
        Object obj;
        ProviderConfig config = this._config.getValue();
        Iterable $this$filter$iv = config.getInstances();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ProviderInstance it3 = (ProviderInstance) element$iv$iv;
            if (it3.isEnabled()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProviderInstance it4 = (ProviderInstance) item$iv$iv;
            destination$iv$iv2.add(it4.getId());
        }
        Set enabledIds = CollectionsKt.toSet((List) destination$iv$iv2);
        Set seen = new LinkedHashSet();
        List out = new ArrayList();
        for (String str : config.getAgentLoopModelEntryIds()) {
            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
            String id = str;
            Iterator<T> it5 = config.getModelEntries().iterator();
            while (true) {
                if (!it5.hasNext()) {
                    obj = null;
                    break;
                }
                Object next3 = it5.next();
                ModelEntry it6 = (ModelEntry) next3;
                if (Intrinsics.areEqual(it6.getId(), id)) {
                    obj = next3;
                    break;
                }
            }
            ModelEntry p0 = (ModelEntry) obj;
            if (p0 != null) {
                resolvedAgentLoopEntries$consider(enabledIds, seen, out, p0);
            }
        }
        for (String str2 : config.getAgentLoopGroupIds()) {
            Intrinsics.checkNotNullExpressionValue(str2, "next(...)");
            String gid = str2;
            Iterator<T> it7 = config.getModelGroups().iterator();
            do {
                if (!it7.hasNext()) {
                    next = null;
                    break;
                }
                next = it7.next();
                it2 = (ModelGroup) next;
            } while (!Intrinsics.areEqual(it2.getId(), gid));
            ModelGroup group = (ModelGroup) next;
            if (group != null) {
                for (String str3 : group.getMemberEntryIds()) {
                    Intrinsics.checkNotNullExpressionValue(str3, "next(...)");
                    String memberId = str3;
                    Iterator<T> it8 = config.getModelEntries().iterator();
                    do {
                        if (!it8.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it8.next();
                        it = (ModelEntry) next2;
                    } while (!Intrinsics.areEqual(it.getId(), memberId));
                    ModelEntry p1 = (ModelEntry) next2;
                    if (p1 != null) {
                        resolvedAgentLoopEntries$consider(enabledIds, seen, out, p1);
                    }
                }
            }
        }
        return out;
    }

    private static final void resolvedAgentLoopEntries$consider(Set<String> set, Set<String> set2, List<ModelEntry> list, ModelEntry entry) {
        if (set.contains(entry.getProviderInstanceId()) && set2.add(entry.getId())) {
            list.add(entry);
        }
    }

    public final List<ModelEntry> resolvedModelUseEntries() {
        List list;
        ProviderConfig config = this._config.getValue();
        Iterable $this$filter$iv = config.getInstances();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ProviderInstance it = (ProviderInstance) element$iv$iv;
            if (it.isEnabled()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProviderInstance it2 = (ProviderInstance) item$iv$iv;
            destination$iv$iv2.add(it2.getId());
        }
        Set enabledIds = CollectionsKt.toSet((List) destination$iv$iv2);
        List<ModelEntry> listResolvedAgentLoopEntries = resolvedAgentLoopEntries();
        List<ModelEntry> $this$map$iv2 = listResolvedAgentLoopEntries;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            ModelEntry it3 = (ModelEntry) item$iv$iv2;
            destination$iv$iv3.add(it3.getId());
        }
        Set seen = CollectionsKt.toMutableSet((List) destination$iv$iv3);
        List<ModelEntry> mutableList = CollectionsKt.toMutableList((Collection) listResolvedAgentLoopEntries);
        Iterable $this$filter$iv2 = config.getModelEntries();
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            ModelEntry it4 = (ModelEntry) element$iv$iv2;
            if (enabledIds.contains(it4.getProviderInstanceId())) {
                destination$iv$iv4.add(element$iv$iv2);
            }
        }
        List enabled = (List) destination$iv$iv4;
        if (listResolvedAgentLoopEntries.isEmpty()) {
            list = enabled;
        } else {
            List $this$filter$iv3 = enabled;
            Collection destination$iv$iv5 = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv3) {
                ModelEntry it5 = (ModelEntry) element$iv$iv3;
                if (isMediaGenerator(it5)) {
                    destination$iv$iv5.add(element$iv$iv3);
                }
            }
            list = (List) destination$iv$iv5;
        }
        List<ModelEntry> extra = list;
        for (ModelEntry e : extra) {
            if (seen.add(e.getId())) {
                mutableList.add(e);
            }
        }
        return mutableList;
    }

    public static /* synthetic */ List imageGenerationEntries$default(ProviderRepository providerRepository, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return providerRepository.imageGenerationEntries(str);
    }

    public final List<ModelEntry> imageGenerationEntries(final String preferredEntryId) {
        Iterable $this$filter$iv = resolvedModelUseEntries();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ModelEntry it = (ModelEntry) element$iv$iv;
            List<String> outputModalities = it.getModel().getOutputModalities();
            if (outputModalities == null) {
                outputModalities = CollectionsKt.emptyList();
            }
            if (outputModalities.contains(Verifier.IMAGE)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List all = (List) destination$iv$iv;
        return CollectionsKt.sortedWith(all, ComparisonsKt.compareBy(new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderRepository.imageGenerationEntries$lambda$135(preferredEntryId, (ModelEntry) obj);
            }
        }, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderRepository.imageGenerationEntries$lambda$136((ModelEntry) obj);
            }
        }, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderRepository.imageGenerationEntries$lambda$137((ModelEntry) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable imageGenerationEntries$lambda$135(String $preferredEntryId, ModelEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(($preferredEntryId == null || !Intrinsics.areEqual(it.getId(), $preferredEntryId)) ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable imageGenerationEntries$lambda$136(ModelEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<String> outputModalities = it.getModel().getOutputModalities();
        if (outputModalities == null) {
            outputModalities = CollectionsKt.emptyList();
        }
        return Integer.valueOf(outputModalities.contains("text") ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable imageGenerationEntries$lambda$137(ModelEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.contains$default((CharSequence) it.getModel().getId(), (CharSequence) "2.1", false, 2, (Object) null) ? 0 : 1;
    }

    private final boolean isMediaGenerator(ModelEntry e) {
        List<String> outputModalities = e.getModel().getOutputModalities();
        if (outputModalities == null) {
            outputModalities = CollectionsKt.emptyList();
        }
        return outputModalities.contains(Verifier.IMAGE) || outputModalities.contains("video") || (outputModalities.contains("audio") && !outputModalities.contains("text"));
    }

    public final ModelGroup group(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = this._config.getValue().getModelGroups().iterator();
        while (it.hasNext()) {
            next = it.next();
            ModelGroup it2 = (ModelGroup) next;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (ModelGroup) next;
            }
        }
        next = null;
        return (ModelGroup) next;
    }

    public final List<SubAgentDefinition> getSubAgents() {
        return SubAgentRoster.INSTANCE.normalize(this._config.getValue().getSubAgents(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderRepository._get_subAgents_$lambda$139((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_subAgents_$lambda$139(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        AppLogger.INSTANCE.info(SUB_AGENT_LOG, msg);
        return Unit.INSTANCE;
    }

    public final SubAgentDefinition subAgent(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = getSubAgents().iterator();
        while (it.hasNext()) {
            next = it.next();
            SubAgentDefinition it2 = (SubAgentDefinition) next;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (SubAgentDefinition) next;
            }
        }
        next = null;
        return (SubAgentDefinition) next;
    }

    public final void upsertSubAgent(SubAgentDefinition def) throws Throwable {
        Object obj;
        Intrinsics.checkNotNullParameter(def, "def");
        Object obj2 = this.configLock;
        synchronized (obj2) {
            try {
                ensureConfigLoaded$app_githubDebug();
                ProviderConfig config = workingCopy();
                obj = obj2;
                try {
                    SubAgentDefinition stamped = SubAgentDefinition.copy$default(def, null, null, null, null, null, null, false, 0, System.currentTimeMillis(), 255, null);
                    int index$iv = 0;
                    Iterator<SubAgentDefinition> it = config.getSubAgents().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object item$iv = it.next();
                            SubAgentDefinition it2 = (SubAgentDefinition) item$iv;
                            if (Intrinsics.areEqual(it2.getId(), stamped.getId())) {
                                break;
                            } else {
                                index$iv++;
                            }
                        } else {
                            index$iv = -1;
                            break;
                        }
                    }
                    int idx = index$iv;
                    if (idx >= 0) {
                        config.getSubAgents().set(idx, stamped);
                    } else {
                        config.getSubAgents().add(stamped);
                    }
                    List<SubAgentDefinition> listNormalize = SubAgentRoster.INSTANCE.normalize(config.getSubAgents(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return ProviderRepository.upsertSubAgent$lambda$143$lambda$142((String) obj3);
                        }
                    });
                    config.getSubAgents().clear();
                    config.getSubAgents().addAll(listNormalize);
                    saveConfig(config);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                obj = obj2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit upsertSubAgent$lambda$143$lambda$142(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AppLogger.INSTANCE.info(SUB_AGENT_LOG, it);
        return Unit.INSTANCE;
    }

    public final void deleteSubAgent(final String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.configLock) {
            if (Intrinsics.areEqual(id, SubAgentDefinition.BUILT_IN_ID)) {
                return;
            }
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            CollectionsKt.removeAll((List) config.getSubAgents(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ProviderRepository.deleteSubAgent$lambda$146$lambda$144(id, (SubAgentDefinition) obj));
                }
            });
            List<SubAgentDefinition> listNormalize = SubAgentRoster.INSTANCE.normalize(config.getSubAgents(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderRepository.deleteSubAgent$lambda$146$lambda$145((String) obj);
                }
            });
            config.getSubAgents().clear();
            config.getSubAgents().addAll(listNormalize);
            saveConfig(config);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deleteSubAgent$lambda$146$lambda$144(String $id, SubAgentDefinition it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getId(), $id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteSubAgent$lambda$146$lambda$145(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AppLogger.INSTANCE.info(SUB_AGENT_LOG, it);
        return Unit.INSTANCE;
    }

    public final void reorderSubAgents(List<String> orderedIds) {
        Intrinsics.checkNotNullParameter(orderedIds, "orderedIds");
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            Iterable $this$associateBy$iv = config.getSubAgents();
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
            Map destination$iv$iv = new LinkedHashMap(capacity$iv);
            for (Object element$iv$iv : $this$associateBy$iv) {
                destination$iv$iv.put(((SubAgentDefinition) element$iv$iv).getId(), element$iv$iv);
            }
            List reordered = new ArrayList();
            List<String> $this$forEach$iv = orderedIds;
            for (Object element$iv : $this$forEach$iv) {
                String id = (String) element$iv;
                SubAgentDefinition it = (SubAgentDefinition) destination$iv$iv.get(id);
                if (it != null) {
                    reordered.add(it);
                }
            }
            Iterable $this$forEach$iv2 = config.getSubAgents();
            for (Object element$iv2 : $this$forEach$iv2) {
                SubAgentDefinition it2 = (SubAgentDefinition) element$iv2;
                if (!orderedIds.contains(it2.getId())) {
                    reordered.add(it2);
                }
            }
            List $this$forEachIndexed$iv = reordered;
            int i = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SubAgentDefinition def = (SubAgentDefinition) item$iv;
                reordered.set(i, SubAgentDefinition.copy$default(def, null, null, null, null, null, null, false, i, 0L, 383, null));
                i = index$iv;
            }
            List<SubAgentDefinition> listNormalize = SubAgentRoster.INSTANCE.normalize(reordered, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderRepository.reorderSubAgents$lambda$153$lambda$152((String) obj);
                }
            });
            config.getSubAgents().clear();
            config.getSubAgents().addAll(listNormalize);
            saveConfig(config);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reorderSubAgents$lambda$153$lambda$152(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AppLogger.INSTANCE.info(SUB_AGENT_LOG, it);
        return Unit.INSTANCE;
    }

    public final String getDefaultPrimaryGroupId() {
        return this._config.getValue().getDefaultPrimaryGroupId();
    }

    public final void setDefaultPrimaryGroupId(String value) {
        synchronized (this.configLock) {
            ProviderConfig config = workingCopy();
            config.setDefaultPrimaryGroupId(value);
            saveConfig(config);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final String getDefaultSubGroupId() {
        return this._config.getValue().getDefaultSubGroupId();
    }

    public final void setDefaultSubGroupId(String value) {
        synchronized (this.configLock) {
            ProviderConfig config = workingCopy();
            config.setDefaultSubGroupId(value);
            saveConfig(config);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final String getVoiceInputGroupId() {
        return this._config.getValue().getVoiceInputGroupId();
    }

    public final void setVoiceInputGroupId(String value) {
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            config.setVoiceInputGroupId(value);
            saveConfig(config);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final String getVoiceOutputGroupId() {
        return this._config.getValue().getVoiceOutputGroupId();
    }

    public final void setVoiceOutputGroupId(String value) {
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            config.setVoiceOutputGroupId(value);
            saveConfig(config);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final String getVisionGroupId() {
        return this._config.getValue().getVisionGroupId();
    }

    public final void setVisionGroupId(String value) {
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            config.setVisionGroupId(value);
            saveConfig(config);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean hasVisionGroupConfigured() {
        String gid = this._config.getValue().getVisionGroupId();
        if (gid == null) {
            return false;
        }
        Iterable $this$any$iv = this._config.getValue().getModelGroups();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            ModelGroup it = (ModelGroup) element$iv;
            if (Intrinsics.areEqual(it.getId(), gid)) {
                return true;
            }
        }
        return false;
    }

    public final String visionGroupName() {
        Object next;
        ModelGroup it;
        String gid = this._config.getValue().getVisionGroupId();
        if (gid == null) {
            return null;
        }
        Iterator<T> it2 = this._config.getValue().getModelGroups().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            it = (ModelGroup) next;
        } while (!Intrinsics.areEqual(it.getId(), gid));
        ModelGroup modelGroup = (ModelGroup) next;
        if (modelGroup != null) {
            return modelGroup.getName();
        }
        return null;
    }

    public static /* synthetic */ List resolveVisionCandidates$default(ProviderRepository providerRepository, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return providerRepository.resolveVisionCandidates(i);
    }

    public final List<Pair<ProviderInstance, ModelEntry>> resolveVisionCandidates(int loadBalanceSeed) {
        Object next;
        ModelGroup it;
        ensureConfigLoaded$app_githubDebug();
        ProviderConfig config = this._config.getValue();
        String gid = config.getVisionGroupId();
        if (gid == null) {
            return CollectionsKt.emptyList();
        }
        Iterator<T> it2 = config.getModelGroups().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            it = (ModelGroup) next;
        } while (!Intrinsics.areEqual(it.getId(), gid));
        ModelGroup group = (ModelGroup) next;
        if (group == null) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv = group.getMemberEntryIds();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String it3 = (String) element$iv$iv$iv;
            Pair<ProviderInstance, ModelEntry> pairResolveVisionCandidates$providerEntry = resolveVisionCandidates$providerEntry(config, it3);
            if (pairResolveVisionCandidates$providerEntry != null) {
                destination$iv$iv.add(pairResolveVisionCandidates$providerEntry);
            }
        }
        List<Pair> members = (List) destination$iv$iv;
        boolean z = true;
        if (group.getStrategy() == RoutingStrategy.loadBalance && members.size() > 1) {
            int offset = Math.abs(loadBalanceSeed) % members.size();
            members = CollectionsKt.plus((Collection) CollectionsKt.drop(members, offset), (Iterable) CollectionsKt.take(members, offset));
        }
        List out = new ArrayList();
        for (Pair m : members) {
            List $this$none$iv = out;
            if (!($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
                Iterator it4 = $this$none$iv.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        z = true;
                        break;
                    }
                    Object element$iv = it4.next();
                    Pair it5 = (Pair) element$iv;
                    if (Intrinsics.areEqual(((ModelEntry) it5.getSecond()).getId(), ((ModelEntry) m.getSecond()).getId())) {
                        z = false;
                        break;
                    }
                }
            }
            if (z) {
                out.add(m);
            }
            z = true;
        }
        return out;
    }

    private static final Pair<ProviderInstance, ModelEntry> resolveVisionCandidates$providerEntry(ProviderConfig config, String memberId) {
        Object next;
        Object next2;
        ProviderInstance it;
        ModelEntry it2;
        Iterator<T> it3 = config.getModelEntries().iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
            it2 = (ModelEntry) next;
        } while (!Intrinsics.areEqual(it2.getId(), memberId));
        ModelEntry entry = (ModelEntry) next;
        if (entry == null) {
            return null;
        }
        Iterator<T> it4 = config.getInstances().iterator();
        do {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
            it = (ProviderInstance) next2;
        } while (!Intrinsics.areEqual(it.getId(), entry.getProviderInstanceId()));
        ProviderInstance inst = (ProviderInstance) next2;
        if (inst != null && inst.isEnabled() && VoiceModalityKt.getHasImageInput(entry.getModel())) {
            return TuplesKt.to(inst, entry);
        }
        return null;
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ProviderRepository$thinkingRules$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/provider/thinking/ThinkingRule;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository$thinkingRules$1", f = "ProviderRepository.kt", i = {}, l = {2006}, m = "invokeSuspend", n = {}, s = {})
    static final class C15361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends ThinkingRule>>, Object> {
        final /* synthetic */ String $instanceId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15361(String str, Continuation<? super C15361> continuation) {
            super(2, continuation);
            this.$instanceId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15361 c15361 = ProviderRepository.this.new C15361(this.$instanceId, continuation);
            c15361.L$0 = obj;
            return c15361;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends ThinkingRule>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<ThinkingRule>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<ThinkingRule>> continuation) {
            return ((C15361) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v1 */
        /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Iterable] */
        /* JADX WARN: Type inference failed for: r11v17 */
        /* JADX WARN: Type inference failed for: r11v2 */
        /* JADX WARN: Type inference failed for: r11v6 */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r11v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            ?? r11;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        ProviderRepository providerRepository = ProviderRepository.this;
                        String str = this.$instanceId;
                        Result.Companion companion = Result.INSTANCE;
                        ProviderConfigDao providerConfigDao = providerRepository.providerDao;
                        this.label = 1;
                        Object objLoadThinkingRules = providerConfigDao.loadThinkingRules(str, this);
                        if (objLoadThinkingRules == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r11 = objLoadThinkingRules;
                        break;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        r11 = obj;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    obj = (Iterable) r11;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(obj, 10));
                    Iterator it = obj.iterator();
                    while (it.hasNext()) {
                        arrayList.add(ThinkingRuleCoding.INSTANCE.toRule((ProviderThinkingRuleEntity) it.next()));
                    }
                    objM13175constructorimpl = Result.m13175constructorimpl(arrayList);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            return Result.m13181isFailureimpl(objM13175constructorimpl) ? CollectionsKt.emptyList() : objM13175constructorimpl;
        }
    }

    public final List<ThinkingRule> thinkingRules(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        return (List) BuildersKt__BuildersKt.runBlocking$default(null, new C15361(instanceId, null), 1, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ProviderRepository$thinkingRuleIds$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository$thinkingRuleIds$1", f = "ProviderRepository.kt", i = {}, l = {2012}, m = "invokeSuspend", n = {}, s = {})
    static final class C15351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        final /* synthetic */ String $instanceId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15351(String str, Continuation<? super C15351> continuation) {
            super(2, continuation);
            this.$instanceId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15351 c15351 = ProviderRepository.this.new C15351(this.$instanceId, continuation);
            c15351.L$0 = obj;
            return c15351;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
            return ((C15351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v1 */
        /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Iterable] */
        /* JADX WARN: Type inference failed for: r11v17 */
        /* JADX WARN: Type inference failed for: r11v2 */
        /* JADX WARN: Type inference failed for: r11v6 */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r11v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            ?? r11;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        ProviderRepository providerRepository = ProviderRepository.this;
                        String str = this.$instanceId;
                        Result.Companion companion = Result.INSTANCE;
                        ProviderConfigDao providerConfigDao = providerRepository.providerDao;
                        this.label = 1;
                        Object objLoadThinkingRules = providerConfigDao.loadThinkingRules(str, this);
                        if (objLoadThinkingRules == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r11 = objLoadThinkingRules;
                        break;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        r11 = obj;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    obj = (Iterable) r11;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(obj, 10));
                    Iterator it = obj.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ProviderThinkingRuleEntity) it.next()).getId());
                    }
                    objM13175constructorimpl = Result.m13175constructorimpl(arrayList);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            return Result.m13181isFailureimpl(objM13175constructorimpl) ? CollectionsKt.emptyList() : objM13175constructorimpl;
        }
    }

    public final List<String> thinkingRuleIds(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        return (List) BuildersKt__BuildersKt.runBlocking$default(null, new C15351(instanceId, null), 1, null);
    }

    public final String firstModelId(String instanceId) {
        Object element$iv;
        LLMModel model;
        ModelEntry it;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        ensureConfigLoaded$app_githubDebug();
        Iterable $this$firstOrNull$iv = this._config.getValue().getModelEntries();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ModelEntry) element$iv;
        } while (!Intrinsics.areEqual(it.getProviderInstanceId(), instanceId));
        ModelEntry modelEntry = (ModelEntry) element$iv;
        if (modelEntry == null || (model = modelEntry.getModel()) == null) {
            return null;
        }
        return model.getId();
    }

    public final void loadAllThinkingRulesIntoCache() {
        Object answer$iv$iv$iv;
        try {
            Result.Companion companion = Result.INSTANCE;
            ProviderRepository $this$loadAllThinkingRulesIntoCache_u24lambda_u24171 = this;
            int i = 0;
            List rows = (List) BuildersKt__BuildersKt.runBlocking$default(null, new ProviderRepository$loadAllThinkingRulesIntoCache$1$rows$1($this$loadAllThinkingRulesIntoCache_u24lambda_u24171, null), 1, null);
            List $this$groupBy$iv = rows;
            Map destination$iv$iv = new LinkedHashMap();
            for (Object element$iv$iv : $this$groupBy$iv) {
                ProviderThinkingRuleEntity it = (ProviderThinkingRuleEntity) element$iv$iv;
                String providerInstanceId = it.getProviderInstanceId();
                Object value$iv$iv$iv = destination$iv$iv.get(providerInstanceId);
                if (value$iv$iv$iv == null) {
                    answer$iv$iv$iv = new ArrayList();
                    destination$iv$iv.put(providerInstanceId, answer$iv$iv$iv);
                } else {
                    answer$iv$iv$iv = value$iv$iv$iv;
                }
                List list$iv$iv = (List) answer$iv$iv$iv;
                list$iv$iv.add(element$iv$iv);
            }
            Map destination$iv$iv2 = new LinkedHashMap(MapsKt.mapCapacity(destination$iv$iv.size()));
            Iterable $this$associateByTo$iv$iv$iv = destination$iv$iv.entrySet();
            for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                Object key = it$iv$iv.getKey();
                Iterable rs = (List) ((Map.Entry) element$iv$iv$iv).getValue();
                Iterable $this$sortedBy$iv = rs;
                ProviderRepository $this$loadAllThinkingRulesIntoCache_u24lambda_u24172 = $this$loadAllThinkingRulesIntoCache_u24lambda_u24171;
                Iterable $this$map$iv = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.data.repository.ProviderRepository$loadAllThinkingRulesIntoCache$lambda$171$lambda$170$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        ProviderThinkingRuleEntity it2 = (ProviderThinkingRuleEntity) t;
                        ProviderThinkingRuleEntity it3 = (ProviderThinkingRuleEntity) t2;
                        return ComparisonsKt.compareValues(Integer.valueOf(it2.getSortOrder()), Integer.valueOf(it3.getSortOrder()));
                    }
                });
                int i2 = i;
                List rows2 = rows;
                Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterable $this$mapTo$iv$iv = $this$map$iv;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    ProviderThinkingRuleEntity it2 = (ProviderThinkingRuleEntity) item$iv$iv;
                    destination$iv$iv3.add(ThinkingRuleCoding.INSTANCE.toRule(it2));
                    $this$map$iv = $this$map$iv;
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                }
                destination$iv$iv2.put(key, (List) destination$iv$iv3);
                i = i2;
                rows = rows2;
                $this$loadAllThinkingRulesIntoCache_u24lambda_u24171 = $this$loadAllThinkingRulesIntoCache_u24lambda_u24172;
            }
            ThinkingRuleResolver.INSTANCE.setAllCustomRules(destination$iv$iv2);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void republishThinkingCache(String instanceId) {
        ThinkingRuleResolver.INSTANCE.setCustomRules(instanceId, thinkingRules(instanceId));
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ProviderRepository$saveThinkingRule$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository$saveThinkingRule$1", f = "ProviderRepository.kt", i = {1}, l = {2042, 2053}, m = "invokeSuspend", n = {"ruleId"}, s = {"L$0"})
    static final class C15341 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ String $instanceId;
        final /* synthetic */ ThinkingRule $rule;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15341(String str, String str2, ThinkingRule thinkingRule, Continuation<? super C15341> continuation) {
            super(2, continuation);
            this.$instanceId = str;
            this.$id = str2;
            this.$rule = thinkingRule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProviderRepository.this.new C15341(this.$instanceId, this.$id, this.$rule, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C15341) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0049  */
        /* JADX WARN: Code duplicated, block: B:17:0x0063  */
        /* JADX WARN: Code duplicated, block: B:20:0x0076 A[LOOP:0: B:15:0x005d->B:20:0x0076, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:24:0x007f  */
        /* JADX WARN: Code duplicated, block: B:25:0x0097  */
        /* JADX WARN: Code duplicated, block: B:29:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:31:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:35:0x0109 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:36:0x010a  */
        /* JADX WARN: Code duplicated, block: B:39:0x007a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:40:0x007c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:41:0x00ed A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:43:0x00ce A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object $result2;
            Object objLoadThinkingRules;
            List existing;
            String ruleId;
            int index$iv;
            Iterator it;
            int idx;
            Collection destination$iv$iv;
            int index$iv$iv;
            Iterator it2;
            int index$iv$iv2;
            List renumbered;
            Object $result3;
            ProviderThinkingRuleEntity it3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $result2 = $result;
                    this.label = 1;
                    objLoadThinkingRules = ProviderRepository.this.providerDao.loadThinkingRules(this.$instanceId, this);
                    if (objLoadThinkingRules == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    existing = CollectionsKt.toMutableList((Collection) objLoadThinkingRules);
                    ruleId = this.$id;
                    if (ruleId == null) {
                        ruleId = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(ruleId, "toString(...)");
                    }
                    index$iv = 0;
                    it = existing.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object item$iv = it.next();
                            it3 = (ProviderThinkingRuleEntity) item$iv;
                            if (Intrinsics.areEqual(it3.getId(), ruleId)) {
                                index$iv++;
                            }
                        } else {
                            index$iv = -1;
                        }
                    }
                    idx = index$iv;
                    if (idx >= 0) {
                        existing.set(idx, ThinkingRuleCoding.INSTANCE.toEntity(this.$rule, ruleId, this.$instanceId, ((ProviderThinkingRuleEntity) existing.get(idx)).getSortOrder()));
                    } else {
                        existing.add(0, ThinkingRuleCoding.INSTANCE.toEntity(this.$rule, ruleId, this.$instanceId, 0));
                    }
                    List $this$mapIndexed$iv = existing;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
                    index$iv$iv = 0;
                    it2 = $this$mapIndexed$iv.iterator();
                    while (true) {
                        index$iv$iv2 = index$iv$iv;
                        if (it2.hasNext()) {
                            renumbered = (List) destination$iv$iv;
                            this.L$0 = ruleId;
                            this.label = 2;
                            if (ProviderRepository.this.providerDao.replaceThinkingRules(this.$instanceId, renumbered, this) == coroutine_suspended) {
                                $result3 = ruleId;
                                ProviderRepository.this.republishThinkingCache(this.$instanceId);
                                return $result3;
                            }
                            return coroutine_suspended;
                        }
                        Object item$iv$iv = it2.next();
                        index$iv$iv = index$iv$iv2 + 1;
                        if (index$iv$iv2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        ProviderThinkingRuleEntity e = (ProviderThinkingRuleEntity) item$iv$iv;
                        destination$iv$iv.add(e.copy((127 & 1) != 0 ? e.id : null, (127 & 2) != 0 ? e.providerInstanceId : null, (127 & 4) != 0 ? e.label : null, (127 & 8) != 0 ? e.scopeKind : null, (127 & 16) != 0 ? e.scopePattern : null, (127 & 32) != 0 ? e.wireFormatJson : null, (127 & 64) != 0 ? e.reasoningEchoJson : null, (127 & 128) != 0 ? e.sortOrder : index$iv$iv2));
                    }
                    break;
                case 1:
                    $result2 = $result;
                    ResultKt.throwOnFailure($result2);
                    objLoadThinkingRules = $result2;
                    existing = CollectionsKt.toMutableList((Collection) objLoadThinkingRules);
                    ruleId = this.$id;
                    if (ruleId == null) {
                        ruleId = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(ruleId, "toString(...)");
                    }
                    index$iv = 0;
                    it = existing.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object item$iv2 = it.next();
                            it3 = (ProviderThinkingRuleEntity) item$iv2;
                            if (Intrinsics.areEqual(it3.getId(), ruleId)) {
                                index$iv++;
                            }
                        } else {
                            index$iv = -1;
                        }
                    }
                    idx = index$iv;
                    if (idx >= 0) {
                        existing.set(idx, ThinkingRuleCoding.INSTANCE.toEntity(this.$rule, ruleId, this.$instanceId, ((ProviderThinkingRuleEntity) existing.get(idx)).getSortOrder()));
                    } else {
                        existing.add(0, ThinkingRuleCoding.INSTANCE.toEntity(this.$rule, ruleId, this.$instanceId, 0));
                    }
                    List $this$mapIndexed$iv2 = existing;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv2, 10));
                    index$iv$iv = 0;
                    it2 = $this$mapIndexed$iv2.iterator();
                    while (true) {
                        index$iv$iv2 = index$iv$iv;
                        if (it2.hasNext()) {
                            renumbered = (List) destination$iv$iv;
                            this.L$0 = ruleId;
                            this.label = 2;
                            if (ProviderRepository.this.providerDao.replaceThinkingRules(this.$instanceId, renumbered, this) == coroutine_suspended) {
                                $result3 = ruleId;
                                ProviderRepository.this.republishThinkingCache(this.$instanceId);
                                return $result3;
                            }
                            return coroutine_suspended;
                        }
                        Object item$iv$iv2 = it2.next();
                        index$iv$iv = index$iv$iv2 + 1;
                        if (index$iv$iv2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        ProviderThinkingRuleEntity e2 = (ProviderThinkingRuleEntity) item$iv$iv2;
                        destination$iv$iv.add(e2.copy((127 & 1) != 0 ? e2.id : null, (127 & 2) != 0 ? e2.providerInstanceId : null, (127 & 4) != 0 ? e2.label : null, (127 & 8) != 0 ? e2.scopeKind : null, (127 & 16) != 0 ? e2.scopePattern : null, (127 & 32) != 0 ? e2.wireFormatJson : null, (127 & 64) != 0 ? e2.reasoningEchoJson : null, (127 & 128) != 0 ? e2.sortOrder : index$iv$iv2));
                    }
                    break;
                case 2:
                    $result3 = (String) this.L$0;
                    ResultKt.throwOnFailure($result);
                    ProviderRepository.this.republishThinkingCache(this.$instanceId);
                    return $result3;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static /* synthetic */ String saveThinkingRule$default(ProviderRepository providerRepository, String str, ThinkingRule thinkingRule, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return providerRepository.saveThinkingRule(str, thinkingRule, str2);
    }

    public final String saveThinkingRule(String instanceId, ThinkingRule rule, String id) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(rule, "rule");
        return (String) BuildersKt__BuildersKt.runBlocking$default(null, new C15341(instanceId, id, rule, null), 1, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ProviderRepository$deleteThinkingRule$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository$deleteThinkingRule$1", f = "ProviderRepository.kt", i = {}, l = {2061, 2063, 2066}, m = "invokeSuspend", n = {}, s = {})
    static final class C15241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ String $instanceId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15241(String str, String str2, Continuation<? super C15241> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$instanceId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProviderRepository.this.new C15241(this.$id, this.$instanceId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0055 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0082  */
        /* JADX WARN: Code duplicated, block: B:20:0x008a  */
        /* JADX WARN: Code duplicated, block: B:24:0x00c6 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:28:0x00ab A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:30:0x008d A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object $result2;
            Object objLoadThinkingRules;
            Collection destination$iv$iv;
            int index$iv$iv;
            Iterator it;
            int index$iv$iv2;
            List survivors;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $result2 = $result;
                    this.label = 1;
                    if (ProviderRepository.this.providerDao.deleteThinkingRule(this.$id, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.label = 2;
                    objLoadThinkingRules = ProviderRepository.this.providerDao.loadThinkingRules(this.$instanceId, this);
                    if (objLoadThinkingRules == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Iterable $this$sortedBy$iv = (Iterable) objLoadThinkingRules;
                    Iterable $this$mapIndexed$iv = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.data.repository.ProviderRepository$deleteThinkingRule$1$invokeSuspend$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            ProviderThinkingRuleEntity it2 = (ProviderThinkingRuleEntity) t;
                            ProviderThinkingRuleEntity it3 = (ProviderThinkingRuleEntity) t2;
                            return ComparisonsKt.compareValues(Integer.valueOf(it2.getSortOrder()), Integer.valueOf(it3.getSortOrder()));
                        }
                    });
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
                    index$iv$iv = 0;
                    it = $this$mapIndexed$iv.iterator();
                    while (true) {
                        index$iv$iv2 = index$iv$iv;
                        if (!it.hasNext()) {
                            survivors = (List) destination$iv$iv;
                            this.label = 3;
                            if (ProviderRepository.this.providerDao.replaceThinkingRules(this.$instanceId, survivors, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ProviderRepository.this.republishThinkingCache(this.$instanceId);
                            return Unit.INSTANCE;
                        }
                        Object item$iv$iv = it.next();
                        index$iv$iv = index$iv$iv2 + 1;
                        if (index$iv$iv2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        ProviderThinkingRuleEntity e = (ProviderThinkingRuleEntity) item$iv$iv;
                        destination$iv$iv.add(e.copy((127 & 1) != 0 ? e.id : null, (127 & 2) != 0 ? e.providerInstanceId : null, (127 & 4) != 0 ? e.label : null, (127 & 8) != 0 ? e.scopeKind : null, (127 & 16) != 0 ? e.scopePattern : null, (127 & 32) != 0 ? e.wireFormatJson : null, (127 & 64) != 0 ? e.reasoningEchoJson : null, (127 & 128) != 0 ? e.sortOrder : index$iv$iv2));
                    }
                    break;
                case 1:
                    $result2 = $result;
                    ResultKt.throwOnFailure($result2);
                    this.label = 2;
                    objLoadThinkingRules = ProviderRepository.this.providerDao.loadThinkingRules(this.$instanceId, this);
                    if (objLoadThinkingRules == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Iterable $this$sortedBy$iv2 = (Iterable) objLoadThinkingRules;
                    Iterable $this$mapIndexed$iv2 = CollectionsKt.sortedWith($this$sortedBy$iv2, new Comparator() { // from class: com.openminis.app.data.repository.ProviderRepository$deleteThinkingRule$1$invokeSuspend$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            ProviderThinkingRuleEntity it2 = (ProviderThinkingRuleEntity) t;
                            ProviderThinkingRuleEntity it3 = (ProviderThinkingRuleEntity) t2;
                            return ComparisonsKt.compareValues(Integer.valueOf(it2.getSortOrder()), Integer.valueOf(it3.getSortOrder()));
                        }
                    });
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv2, 10));
                    index$iv$iv = 0;
                    it = $this$mapIndexed$iv2.iterator();
                    while (true) {
                        index$iv$iv2 = index$iv$iv;
                        if (!it.hasNext()) {
                            survivors = (List) destination$iv$iv;
                            this.label = 3;
                            if (ProviderRepository.this.providerDao.replaceThinkingRules(this.$instanceId, survivors, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ProviderRepository.this.republishThinkingCache(this.$instanceId);
                            return Unit.INSTANCE;
                        }
                        Object item$iv$iv2 = it.next();
                        index$iv$iv = index$iv$iv2 + 1;
                        if (index$iv$iv2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        ProviderThinkingRuleEntity e2 = (ProviderThinkingRuleEntity) item$iv$iv2;
                        destination$iv$iv.add(e2.copy((127 & 1) != 0 ? e2.id : null, (127 & 2) != 0 ? e2.providerInstanceId : null, (127 & 4) != 0 ? e2.label : null, (127 & 8) != 0 ? e2.scopeKind : null, (127 & 16) != 0 ? e2.scopePattern : null, (127 & 32) != 0 ? e2.wireFormatJson : null, (127 & 64) != 0 ? e2.reasoningEchoJson : null, (127 & 128) != 0 ? e2.sortOrder : index$iv$iv2));
                    }
                    break;
                case 2:
                    $result2 = $result;
                    ResultKt.throwOnFailure($result2);
                    objLoadThinkingRules = $result2;
                    Iterable $this$sortedBy$iv3 = (Iterable) objLoadThinkingRules;
                    Iterable $this$mapIndexed$iv3 = CollectionsKt.sortedWith($this$sortedBy$iv3, new Comparator() { // from class: com.openminis.app.data.repository.ProviderRepository$deleteThinkingRule$1$invokeSuspend$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            ProviderThinkingRuleEntity it2 = (ProviderThinkingRuleEntity) t;
                            ProviderThinkingRuleEntity it3 = (ProviderThinkingRuleEntity) t2;
                            return ComparisonsKt.compareValues(Integer.valueOf(it2.getSortOrder()), Integer.valueOf(it3.getSortOrder()));
                        }
                    });
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv3, 10));
                    index$iv$iv = 0;
                    it = $this$mapIndexed$iv3.iterator();
                    while (true) {
                        index$iv$iv2 = index$iv$iv;
                        if (!it.hasNext()) {
                            survivors = (List) destination$iv$iv;
                            this.label = 3;
                            if (ProviderRepository.this.providerDao.replaceThinkingRules(this.$instanceId, survivors, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ProviderRepository.this.republishThinkingCache(this.$instanceId);
                            return Unit.INSTANCE;
                        }
                        Object item$iv$iv3 = it.next();
                        index$iv$iv = index$iv$iv2 + 1;
                        if (index$iv$iv2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        ProviderThinkingRuleEntity e3 = (ProviderThinkingRuleEntity) item$iv$iv3;
                        destination$iv$iv.add(e3.copy((127 & 1) != 0 ? e3.id : null, (127 & 2) != 0 ? e3.providerInstanceId : null, (127 & 4) != 0 ? e3.label : null, (127 & 8) != 0 ? e3.scopeKind : null, (127 & 16) != 0 ? e3.scopePattern : null, (127 & 32) != 0 ? e3.wireFormatJson : null, (127 & 64) != 0 ? e3.reasoningEchoJson : null, (127 & 128) != 0 ? e3.sortOrder : index$iv$iv2));
                    }
                    break;
                case 3:
                    ResultKt.throwOnFailure($result);
                    ProviderRepository.this.republishThinkingCache(this.$instanceId);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void deleteThinkingRule(String instanceId, String id) throws InterruptedException {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(id, "id");
        BuildersKt__BuildersKt.runBlocking$default(null, new C15241(id, instanceId, null), 1, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ProviderRepository$reorderThinkingRules$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository$reorderThinkingRules$1", f = "ProviderRepository.kt", i = {}, l = {2072, 2077}, m = "invokeSuspend", n = {}, s = {})
    static final class C15311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $instanceId;
        final /* synthetic */ List<String> $orderedIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15311(String str, List<String> list, Continuation<? super C15311> continuation) {
            super(2, continuation);
            this.$instanceId = str;
            this.$orderedIds = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProviderRepository.this.new C15311(this.$instanceId, this.$orderedIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15311) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0061 A[LOOP:0: B:12:0x005b->B:14:0x0061, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:18:0x008d  */
        /* JADX WARN: Code duplicated, block: B:25:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:27:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:32:0x0114  */
        /* JADX WARN: Code duplicated, block: B:34:0x0126  */
        /* JADX WARN: Code duplicated, block: B:35:0x0128  */
        /* JADX WARN: Code duplicated, block: B:41:0x014e A[LOOP:4: B:39:0x0148->B:41:0x014e, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:44:0x017f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:45:0x0180  */
        /* JADX WARN: Code duplicated, block: B:50:0x009e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:52:0x0087 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:54:0x00f2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:56:0x00d1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x012b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:60:0x010e A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object $result2;
            Object objLoadThinkingRules;
            Map destination$iv$iv;
            Collection destination$iv$iv2;
            Collection destination$iv$iv3;
            int index$iv$iv;
            Iterator it;
            int index$iv$iv2;
            List reordered;
            List<String> list;
            Collection destination$iv$iv4;
            Collection destination$iv$iv5;
            List omitted;
            ProviderThinkingRuleEntity it2;
            boolean z;
            ProviderThinkingRuleEntity providerThinkingRuleEntity;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $result2 = $result;
                    this.label = 1;
                    objLoadThinkingRules = ProviderRepository.this.providerDao.loadThinkingRules(this.$instanceId, this);
                    if (objLoadThinkingRules == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Iterable $this$associateBy$iv = (Iterable) objLoadThinkingRules;
                    int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                    destination$iv$iv = new LinkedHashMap(capacity$iv);
                    for (Object element$iv$iv : $this$associateBy$iv) {
                        ProviderThinkingRuleEntity it3 = (ProviderThinkingRuleEntity) element$iv$iv;
                        destination$iv$iv.put(it3.getId(), element$iv$iv);
                    }
                    Iterable<String> $this$forEach$iv$iv$iv = this.$orderedIds;
                    destination$iv$iv2 = new ArrayList();
                    for (String it4 : $this$forEach$iv$iv$iv) {
                        providerThinkingRuleEntity = (ProviderThinkingRuleEntity) destination$iv$iv.get(it4);
                        if (providerThinkingRuleEntity != null) {
                            destination$iv$iv2.add(providerThinkingRuleEntity);
                        }
                    }
                    Iterable $this$mapIndexed$iv = (List) destination$iv$iv2;
                    destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
                    index$iv$iv = 0;
                    it = $this$mapIndexed$iv.iterator();
                    while (true) {
                        index$iv$iv2 = index$iv$iv;
                        if (it.hasNext()) {
                            reordered = (List) destination$iv$iv3;
                            Iterable $this$filterTo$iv$iv = destination$iv$iv.values();
                            list = this.$orderedIds;
                            destination$iv$iv4 = new ArrayList();
                            for (Object element$iv$iv2 : $this$filterTo$iv$iv) {
                                it2 = (ProviderThinkingRuleEntity) element$iv$iv2;
                                if (list.contains(it2.getId())) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    destination$iv$iv4.add(element$iv$iv2);
                                }
                            }
                            Iterable $this$map$iv = (List) destination$iv$iv4;
                            destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                            for (Object item$iv$iv : $this$map$iv) {
                                ProviderThinkingRuleEntity it5 = (ProviderThinkingRuleEntity) item$iv$iv;
                                destination$iv$iv5.add(it5);
                            }
                            omitted = (List) destination$iv$iv5;
                            this.label = 2;
                            if (ProviderRepository.this.providerDao.replaceThinkingRules(this.$instanceId, CollectionsKt.plus((Collection) reordered, (Iterable) omitted), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ProviderRepository.this.republishThinkingCache(this.$instanceId);
                            return Unit.INSTANCE;
                        }
                        Object item$iv$iv2 = it.next();
                        index$iv$iv = index$iv$iv2 + 1;
                        if (index$iv$iv2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        ProviderThinkingRuleEntity e = (ProviderThinkingRuleEntity) item$iv$iv2;
                        destination$iv$iv3.add(e.copy((127 & 1) != 0 ? e.id : null, (127 & 2) != 0 ? e.providerInstanceId : null, (127 & 4) != 0 ? e.label : null, (127 & 8) != 0 ? e.scopeKind : null, (127 & 16) != 0 ? e.scopePattern : null, (127 & 32) != 0 ? e.wireFormatJson : null, (127 & 64) != 0 ? e.reasoningEchoJson : null, (127 & 128) != 0 ? e.sortOrder : index$iv$iv2));
                    }
                    break;
                case 1:
                    $result2 = $result;
                    ResultKt.throwOnFailure($result2);
                    objLoadThinkingRules = $result2;
                    Iterable $this$associateBy$iv2 = (Iterable) objLoadThinkingRules;
                    int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv2, 10)), 16);
                    destination$iv$iv = new LinkedHashMap(capacity$iv2);
                    while (r9.hasNext()) {
                        ProviderThinkingRuleEntity it6 = (ProviderThinkingRuleEntity) element$iv$iv;
                        destination$iv$iv.put(it6.getId(), element$iv$iv);
                    }
                    Iterable<String> $this$forEach$iv$iv$iv2 = this.$orderedIds;
                    destination$iv$iv2 = new ArrayList();
                    while (r11.hasNext()) {
                        providerThinkingRuleEntity = (ProviderThinkingRuleEntity) destination$iv$iv.get(it4);
                        if (providerThinkingRuleEntity != null) {
                            destination$iv$iv2.add(providerThinkingRuleEntity);
                        }
                    }
                    Iterable $this$mapIndexed$iv2 = (List) destination$iv$iv2;
                    destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv2, 10));
                    index$iv$iv = 0;
                    it = $this$mapIndexed$iv2.iterator();
                    while (true) {
                        index$iv$iv2 = index$iv$iv;
                        if (it.hasNext()) {
                            reordered = (List) destination$iv$iv3;
                            Iterable $this$filterTo$iv$iv2 = destination$iv$iv.values();
                            list = this.$orderedIds;
                            destination$iv$iv4 = new ArrayList();
                            while (r11.hasNext()) {
                                it2 = (ProviderThinkingRuleEntity) element$iv$iv2;
                                if (list.contains(it2.getId())) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    destination$iv$iv4.add(element$iv$iv2);
                                }
                            }
                            Iterable $this$map$iv2 = (List) destination$iv$iv4;
                            destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                            while (r8.hasNext()) {
                                ProviderThinkingRuleEntity it7 = (ProviderThinkingRuleEntity) item$iv$iv;
                                destination$iv$iv5.add(it7);
                            }
                            omitted = (List) destination$iv$iv5;
                            this.label = 2;
                            if (ProviderRepository.this.providerDao.replaceThinkingRules(this.$instanceId, CollectionsKt.plus((Collection) reordered, (Iterable) omitted), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ProviderRepository.this.republishThinkingCache(this.$instanceId);
                            return Unit.INSTANCE;
                        }
                        Object item$iv$iv3 = it.next();
                        index$iv$iv = index$iv$iv2 + 1;
                        if (index$iv$iv2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        ProviderThinkingRuleEntity e2 = (ProviderThinkingRuleEntity) item$iv$iv3;
                        destination$iv$iv3.add(e2.copy((127 & 1) != 0 ? e2.id : null, (127 & 2) != 0 ? e2.providerInstanceId : null, (127 & 4) != 0 ? e2.label : null, (127 & 8) != 0 ? e2.scopeKind : null, (127 & 16) != 0 ? e2.scopePattern : null, (127 & 32) != 0 ? e2.wireFormatJson : null, (127 & 64) != 0 ? e2.reasoningEchoJson : null, (127 & 128) != 0 ? e2.sortOrder : index$iv$iv2));
                    }
                    break;
                case 2:
                    ResultKt.throwOnFailure($result);
                    ProviderRepository.this.republishThinkingCache(this.$instanceId);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void reorderThinkingRules(String instanceId, List<String> orderedIds) throws InterruptedException {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(orderedIds, "orderedIds");
        BuildersKt__BuildersKt.runBlocking$default(null, new C15311(instanceId, orderedIds, null), 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01b9  */
    public final List<ThinkingRule> builtInThinkingRulesForDisplay(String instanceId) {
        Object next;
        boolean z;
        boolean z2;
        ProviderInstance it;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        ensureConfigLoaded$app_githubDebug();
        ProviderConfig config = this._config.getValue();
        Iterator<T> it2 = config.getInstances().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            it = (ProviderInstance) next;
        } while (!Intrinsics.areEqual(it.getId(), instanceId));
        ProviderInstance inst = (ProviderInstance) next;
        if (inst == null) {
            return CollectionsKt.emptyList();
        }
        String effectiveBaseURL = inst.getEffectiveBaseURL();
        if (effectiveBaseURL == null) {
            effectiveBaseURL = "";
        }
        String base = effectiveBaseURL.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(base, "toLowerCase(...)");
        ThinkingResolveContext ctx = new ThinkingResolveContext("", null, null, null, false, ThinkingLevel.OFF, 0, StringsKt.contains$default((CharSequence) base, (CharSequence) "openrouter.ai", false, 2, (Object) null), StringsKt.contains$default((CharSequence) base, (CharSequence) "volces", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) base, (CharSequence) "ark.", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) base, (CharSequence) "venice.ai", false, 2, (Object) null), StringsKt.contains$default((CharSequence) base, (CharSequence) "mistral.ai", false, 2, (Object) null), StringsKt.contains$default((CharSequence) base, (CharSequence) "dashscope", false, 2, (Object) null), false, false, null, 6162, null);
        Iterable $this$filter$iv = config.getModelEntries();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ModelEntry it3 = (ModelEntry) element$iv$iv;
            if (Intrinsics.areEqual(it3.getProviderInstanceId(), instanceId)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ModelEntry it4 = (ModelEntry) item$iv$iv;
            destination$iv$iv2.add(it4.getModel().getId());
        }
        List modelIds = (List) destination$iv$iv2;
        Iterable $this$filter$iv2 = ThinkingRuleResolver.INSTANCE.builtInRules(ctx);
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            ThinkingRule rule = (ThinkingRule) element$iv$iv2;
            ThinkingRule.Scope scope = rule.getScope();
            if (scope instanceof ThinkingRule.Scope.AllModels) {
                z = true;
            } else {
                if (!(scope instanceof ThinkingRule.Scope.ModelPattern)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (modelIds.isEmpty()) {
                    z = true;
                } else {
                    List $this$any$iv = modelIds;
                    if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                        z2 = false;
                    } else {
                        Iterator it5 = $this$any$iv.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                z2 = false;
                                break;
                            }
                            Object element$iv = it5.next();
                            Iterable $this$any$iv2 = $this$any$iv;
                            String it6 = (String) element$iv;
                            Iterator it7 = it5;
                            if (rule.getScope().matches(it6)) {
                                z2 = true;
                                break;
                            }
                            $this$any$iv = $this$any$iv2;
                            it5 = it7;
                        }
                    }
                    if (z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            if (z) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        return (List) destination$iv$iv3;
    }

    public final String ensureDefaultVoiceInputGroup() {
        boolean z;
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            String gid = config.getVoiceInputGroupId();
            if (gid != null) {
                Iterable $this$any$iv = config.getModelGroups();
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv = it.next();
                            ModelGroup it2 = (ModelGroup) element$iv;
                            if (Intrinsics.areEqual(it2.getId(), gid)) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                } else {
                    z = false;
                }
                if (z) {
                    return gid;
                }
            }
            ModelGroup group = new ModelGroup((String) null, "Voice Input", CollectionsKt.mutableListOf(SystemVoiceIds.BUILTIN_PROVIDER_ID + "/system-asr-online", SystemVoiceIds.BUILTIN_PROVIDER_ID + "/system-asr-offline"), (RoutingStrategy) null, (FallbackStrategy) null, (ThinkingLevel) null, (Integer) null, (Integer) null, 249, (DefaultConstructorMarker) null);
            config.getModelGroups().add(group);
            config.setVoiceInputGroupId(group.getId());
            saveConfig(config);
            Log.i(ModelReconciler.TAG, "[Voice] auto-created default Voice Input group " + StringsKt.take(group.getId(), 8) + " [System ASR online+offline]");
            return group.getId();
        }
    }

    public final String ensureDefaultVoiceOutputGroup() {
        boolean z;
        synchronized (this.configLock) {
            ensureConfigLoaded$app_githubDebug();
            ProviderConfig config = workingCopy();
            String gid = config.getVoiceOutputGroupId();
            if (gid != null) {
                Iterable $this$any$iv = config.getModelGroups();
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv = it.next();
                            ModelGroup it2 = (ModelGroup) element$iv;
                            if (Intrinsics.areEqual(it2.getId(), gid)) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                } else {
                    z = false;
                }
                if (z) {
                    return gid;
                }
            }
            ModelGroup group = new ModelGroup((String) null, "Voice Output", CollectionsKt.mutableListOf(SystemVoiceIds.BUILTIN_PROVIDER_ID + "/system-tts"), (RoutingStrategy) null, (FallbackStrategy) null, (ThinkingLevel) null, (Integer) null, (Integer) null, 249, (DefaultConstructorMarker) null);
            config.getModelGroups().add(group);
            config.setVoiceOutputGroupId(group.getId());
            saveConfig(config);
            Log.i(ModelReconciler.TAG, "[Voice] auto-created default Voice Output group " + StringsKt.take(group.getId(), 8) + " [System Voice (Auto)]");
            return group.getId();
        }
    }

    public final String getVoiceInputOverrideEntryId() {
        return this.prefs.getString("voice.input.overrideEntryId", null);
    }

    public final void setVoiceInputOverrideEntryId(String value) {
        this.prefs.edit().putString("voice.input.overrideEntryId", value).apply();
        synchronized (this.configLock) {
            ProviderConfig config = this._config.getValue();
            this._config.setValue(config.copy((TarConstants.SPARSELEN_GNU_SPARSE & 1) != 0 ? config.instances : null, (TarConstants.SPARSELEN_GNU_SPARSE & 2) != 0 ? config.modelEntries : null, (TarConstants.SPARSELEN_GNU_SPARSE & 4) != 0 ? config.modelGroups : null, (TarConstants.SPARSELEN_GNU_SPARSE & 8) != 0 ? config.defaultPrimaryGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 16) != 0 ? config.defaultSubGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 32) != 0 ? config.voiceInputGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 64) != 0 ? config.voiceOutputGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 128) != 0 ? config.visionGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 256) != 0 ? config.subAgents : null, (TarConstants.SPARSELEN_GNU_SPARSE & 512) != 0 ? config.agentLoopModelEntryIds : null, (TarConstants.SPARSELEN_GNU_SPARSE & 1024) != 0 ? config.agentLoopGroupIds : null, (TarConstants.SPARSELEN_GNU_SPARSE & 2048) != 0 ? config.revision : ProviderConfig.INSTANCE.nextRevision()));
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0017\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/data/repository/ProviderRepository$VoiceInputChoice;", "", "systemPreferOffline", "", "entry", "Lkotlin/Pair;", "Lcom/openminis/app/data/model/ProviderInstance;", "Lcom/openminis/app/data/model/ModelEntry;", "<init>", "(Ljava/lang/Boolean;Lkotlin/Pair;)V", "getSystemPreferOffline", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEntry", "()Lkotlin/Pair;", "isSystem", "()Z", "component1", "component2", "copy", "(Ljava/lang/Boolean;Lkotlin/Pair;)Lcom/openminis/app/data/repository/ProviderRepository$VoiceInputChoice;", "equals", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class VoiceInputChoice {
        public static final int $stable = 8;
        private final Pair<ProviderInstance, ModelEntry> entry;
        private final Boolean systemPreferOffline;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ VoiceInputChoice copy$default(VoiceInputChoice voiceInputChoice, Boolean bool, Pair pair, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = voiceInputChoice.systemPreferOffline;
            }
            if ((i & 2) != 0) {
                pair = voiceInputChoice.entry;
            }
            return voiceInputChoice.copy(bool, pair);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getSystemPreferOffline() {
            return this.systemPreferOffline;
        }

        public final Pair<ProviderInstance, ModelEntry> component2() {
            return this.entry;
        }

        public final VoiceInputChoice copy(Boolean systemPreferOffline, Pair<ProviderInstance, ModelEntry> entry) {
            return new VoiceInputChoice(systemPreferOffline, entry);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VoiceInputChoice)) {
                return false;
            }
            VoiceInputChoice voiceInputChoice = (VoiceInputChoice) other;
            return Intrinsics.areEqual(this.systemPreferOffline, voiceInputChoice.systemPreferOffline) && Intrinsics.areEqual(this.entry, voiceInputChoice.entry);
        }

        public int hashCode() {
            return ((this.systemPreferOffline == null ? 0 : this.systemPreferOffline.hashCode()) * 31) + (this.entry != null ? this.entry.hashCode() : 0);
        }

        public String toString() {
            return "VoiceInputChoice(systemPreferOffline=" + this.systemPreferOffline + ", entry=" + this.entry + ")";
        }

        public VoiceInputChoice(Boolean systemPreferOffline, Pair<ProviderInstance, ModelEntry> pair) {
            this.systemPreferOffline = systemPreferOffline;
            this.entry = pair;
        }

        public final Boolean getSystemPreferOffline() {
            return this.systemPreferOffline;
        }

        public final Pair<ProviderInstance, ModelEntry> getEntry() {
            return this.entry;
        }

        public final boolean isSystem() {
            return this.entry == null;
        }
    }

    public final VoiceInputChoice resolveVoiceInputChoice() {
        ModelGroup modelGroup;
        Object next;
        ModelGroup it;
        ensureConfigLoaded$app_githubDebug();
        ProviderConfig config = this._config.getValue();
        String override = getVoiceInputOverrideEntryId();
        if (override != null) {
            if (StringsKt.startsWith$default(override, SystemVoiceIds.BUILTIN_PROVIDER_ID, false, 2, (Object) null)) {
                return resolveVoiceInputChoice$systemChoice(override);
            }
            Pair<ProviderInstance, ModelEntry> pairResolveVoiceInputChoice$providerEntry$186 = resolveVoiceInputChoice$providerEntry$186(config, override);
            if (pairResolveVoiceInputChoice$providerEntry$186 != null) {
                return new VoiceInputChoice(null, pairResolveVoiceInputChoice$providerEntry$186);
            }
        }
        String gid = config.getVoiceInputGroupId();
        if (gid != null) {
            Iterator<T> it2 = config.getModelGroups().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                it = (ModelGroup) next;
            } while (!Intrinsics.areEqual(it.getId(), gid));
            modelGroup = (ModelGroup) next;
        } else {
            modelGroup = null;
        }
        ModelGroup group = modelGroup;
        if (group != null) {
            for (String str : group.getMemberEntryIds()) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                String memberId = str;
                if (StringsKt.startsWith$default(memberId, SystemVoiceIds.BUILTIN_PROVIDER_ID, false, 2, (Object) null)) {
                    return resolveVoiceInputChoice$systemChoice(memberId);
                }
                Pair<ProviderInstance, ModelEntry> pairResolveVoiceInputChoice$providerEntry$187 = resolveVoiceInputChoice$providerEntry$186(config, memberId);
                if (pairResolveVoiceInputChoice$providerEntry$187 != null) {
                    return new VoiceInputChoice(null, pairResolveVoiceInputChoice$providerEntry$187);
                }
            }
        }
        return new VoiceInputChoice(null, null);
    }

    private static final VoiceInputChoice resolveVoiceInputChoice$systemChoice(String memberId) {
        return new VoiceInputChoice(Boolean.valueOf(StringsKt.endsWith$default(memberId, "/system-asr-offline", false, 2, (Object) null)), null);
    }

    private static final Pair<ProviderInstance, ModelEntry> resolveVoiceInputChoice$providerEntry$186(ProviderConfig config, String memberId) {
        Object next;
        Object next2;
        ProviderInstance it;
        ModelEntry it2;
        Iterator<T> it3 = config.getModelEntries().iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
            it2 = (ModelEntry) next;
        } while (!Intrinsics.areEqual(it2.getId(), memberId));
        ModelEntry entry = (ModelEntry) next;
        if (entry == null) {
            return null;
        }
        Iterator<T> it4 = config.getInstances().iterator();
        do {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
            it = (ProviderInstance) next2;
        } while (!Intrinsics.areEqual(it.getId(), entry.getProviderInstanceId()));
        ProviderInstance inst = (ProviderInstance) next2;
        if (inst != null && inst.isEnabled() && VoiceModalityKt.isVoiceInputCandidate(entry.getModel())) {
            return TuplesKt.to(inst, entry);
        }
        return null;
    }

    public final String voiceInputGroupName() {
        Object next;
        ModelGroup it;
        String gid = this._config.getValue().getVoiceInputGroupId();
        if (gid == null) {
            return null;
        }
        Iterator<T> it2 = this._config.getValue().getModelGroups().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            it = (ModelGroup) next;
        } while (!Intrinsics.areEqual(it.getId(), gid));
        ModelGroup modelGroup = (ModelGroup) next;
        if (modelGroup != null) {
            return modelGroup.getName();
        }
        return null;
    }

    public final Pair<ProviderInstance, ModelEntry> resolveVoiceInputEntry() {
        return resolveVoiceInputChoice().getEntry();
    }

    public static /* synthetic */ List resolveVoiceInputCandidates$default(ProviderRepository providerRepository, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return providerRepository.resolveVoiceInputCandidates(i);
    }

    public final List<Pair<ProviderInstance, ModelEntry>> resolveVoiceInputCandidates(int loadBalanceSeed) {
        ModelGroup modelGroup;
        boolean z;
        Object next;
        ModelGroup it;
        ensureConfigLoaded$app_githubDebug();
        ProviderConfig config = this._config.getValue();
        List out = new ArrayList();
        String override = getVoiceInputOverrideEntryId();
        if (override != null) {
            if (StringsKt.startsWith$default(override, SystemVoiceIds.BUILTIN_PROVIDER_ID, false, 2, (Object) null)) {
                return CollectionsKt.emptyList();
            }
            Pair<ProviderInstance, ModelEntry> pairResolveVoiceInputCandidates$providerEntry$195 = resolveVoiceInputCandidates$providerEntry$195(config, override);
            if (pairResolveVoiceInputCandidates$providerEntry$195 != null) {
                out.add(pairResolveVoiceInputCandidates$providerEntry$195);
            }
        }
        String gid = config.getVoiceInputGroupId();
        if (gid != null) {
            Iterator<T> it2 = config.getModelGroups().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                it = (ModelGroup) next;
            } while (!Intrinsics.areEqual(it.getId(), gid));
            modelGroup = (ModelGroup) next;
        } else {
            modelGroup = null;
        }
        ModelGroup group = modelGroup;
        if (group != null) {
            Iterable $this$filter$iv = group.getMemberEntryIds();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it3 = (String) element$iv$iv;
                if (!StringsKt.startsWith$default(it3, SystemVoiceIds.BUILTIN_PROVIDER_ID, false, 2, (Object) null)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$mapNotNull$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                String it4 = (String) element$iv$iv$iv;
                Pair<ProviderInstance, ModelEntry> pairResolveVoiceInputCandidates$providerEntry$196 = resolveVoiceInputCandidates$providerEntry$195(config, it4);
                if (pairResolveVoiceInputCandidates$providerEntry$196 != null) {
                    destination$iv$iv2.add(pairResolveVoiceInputCandidates$providerEntry$196);
                }
            }
            List<Pair> members = (List) destination$iv$iv2;
            if (group.getStrategy() == RoutingStrategy.loadBalance && members.size() > 1) {
                int offset = Math.abs(loadBalanceSeed) % members.size();
                members = CollectionsKt.plus((Collection) CollectionsKt.drop(members, offset), (Iterable) CollectionsKt.take(members, offset));
            }
            for (Pair m : members) {
                List $this$none$iv = out;
                if (!($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
                    Iterator it5 = $this$none$iv.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            z = true;
                            break;
                        }
                        Object element$iv = it5.next();
                        Pair it6 = (Pair) element$iv;
                        if (Intrinsics.areEqual(((ModelEntry) it6.getSecond()).getId(), ((ModelEntry) m.getSecond()).getId())) {
                            z = false;
                            break;
                        }
                    }
                } else {
                    z = true;
                }
                if (z) {
                    out.add(m);
                }
            }
        }
        return out;
    }

    private static final Pair<ProviderInstance, ModelEntry> resolveVoiceInputCandidates$providerEntry$195(ProviderConfig config, String memberId) {
        Object next;
        Object next2;
        ProviderInstance it;
        ModelEntry it2;
        Iterator<T> it3 = config.getModelEntries().iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
            it2 = (ModelEntry) next;
        } while (!Intrinsics.areEqual(it2.getId(), memberId));
        ModelEntry entry = (ModelEntry) next;
        if (entry == null) {
            return null;
        }
        Iterator<T> it4 = config.getInstances().iterator();
        do {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
            it = (ProviderInstance) next2;
        } while (!Intrinsics.areEqual(it.getId(), entry.getProviderInstanceId()));
        ProviderInstance inst = (ProviderInstance) next2;
        if (inst != null && inst.isEnabled() && VoiceModalityKt.isVoiceInputCandidate(entry.getModel())) {
            return TuplesKt.to(inst, entry);
        }
        return null;
    }

    public final String getVoiceOutputOverrideEntryId() {
        return this.prefs.getString("voice.output.overrideEntryId", null);
    }

    public final void setVoiceOutputOverrideEntryId(String value) {
        this.prefs.edit().putString("voice.output.overrideEntryId", value).apply();
        synchronized (this.configLock) {
            ProviderConfig config = this._config.getValue();
            this._config.setValue(config.copy((TarConstants.SPARSELEN_GNU_SPARSE & 1) != 0 ? config.instances : null, (TarConstants.SPARSELEN_GNU_SPARSE & 2) != 0 ? config.modelEntries : null, (TarConstants.SPARSELEN_GNU_SPARSE & 4) != 0 ? config.modelGroups : null, (TarConstants.SPARSELEN_GNU_SPARSE & 8) != 0 ? config.defaultPrimaryGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 16) != 0 ? config.defaultSubGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 32) != 0 ? config.voiceInputGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 64) != 0 ? config.voiceOutputGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 128) != 0 ? config.visionGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 256) != 0 ? config.subAgents : null, (TarConstants.SPARSELEN_GNU_SPARSE & 512) != 0 ? config.agentLoopModelEntryIds : null, (TarConstants.SPARSELEN_GNU_SPARSE & 1024) != 0 ? config.agentLoopGroupIds : null, (TarConstants.SPARSELEN_GNU_SPARSE & 2048) != 0 ? config.revision : ProviderConfig.INSTANCE.nextRevision()));
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/data/repository/ProviderRepository$VoiceOutputChoice;", "", "isSystemEngine", "", "entry", "Lkotlin/Pair;", "Lcom/openminis/app/data/model/ProviderInstance;", "Lcom/openminis/app/data/model/ModelEntry;", "<init>", "(ZLkotlin/Pair;)V", "()Z", "getEntry", "()Lkotlin/Pair;", "isSystem", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class VoiceOutputChoice {
        public static final int $stable = 8;
        private final Pair<ProviderInstance, ModelEntry> entry;
        private final boolean isSystemEngine;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ VoiceOutputChoice copy$default(VoiceOutputChoice voiceOutputChoice, boolean z, Pair pair, int i, Object obj) {
            if ((i & 1) != 0) {
                z = voiceOutputChoice.isSystemEngine;
            }
            if ((i & 2) != 0) {
                pair = voiceOutputChoice.entry;
            }
            return voiceOutputChoice.copy(z, pair);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsSystemEngine() {
            return this.isSystemEngine;
        }

        public final Pair<ProviderInstance, ModelEntry> component2() {
            return this.entry;
        }

        public final VoiceOutputChoice copy(boolean isSystemEngine, Pair<ProviderInstance, ModelEntry> entry) {
            return new VoiceOutputChoice(isSystemEngine, entry);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VoiceOutputChoice)) {
                return false;
            }
            VoiceOutputChoice voiceOutputChoice = (VoiceOutputChoice) other;
            return this.isSystemEngine == voiceOutputChoice.isSystemEngine && Intrinsics.areEqual(this.entry, voiceOutputChoice.entry);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isSystemEngine) * 31) + (this.entry == null ? 0 : this.entry.hashCode());
        }

        public String toString() {
            return "VoiceOutputChoice(isSystemEngine=" + this.isSystemEngine + ", entry=" + this.entry + ")";
        }

        public VoiceOutputChoice(boolean isSystemEngine, Pair<ProviderInstance, ModelEntry> pair) {
            this.isSystemEngine = isSystemEngine;
            this.entry = pair;
        }

        public final boolean isSystemEngine() {
            return this.isSystemEngine;
        }

        public final Pair<ProviderInstance, ModelEntry> getEntry() {
            return this.entry;
        }

        public final boolean isSystem() {
            return this.entry == null;
        }
    }

    public final VoiceOutputChoice resolveVoiceOutputChoice() {
        ModelGroup modelGroup;
        Object next;
        ModelGroup it;
        ensureConfigLoaded$app_githubDebug();
        ProviderConfig config = this._config.getValue();
        String override = getVoiceOutputOverrideEntryId();
        if (override != null) {
            if (StringsKt.startsWith$default(override, SystemVoiceIds.BUILTIN_PROVIDER_ID, false, 2, (Object) null)) {
                return new VoiceOutputChoice(true, null);
            }
            Pair<ProviderInstance, ModelEntry> pairResolveVoiceOutputChoice$providerEntry$206 = resolveVoiceOutputChoice$providerEntry$206(config, override);
            if (pairResolveVoiceOutputChoice$providerEntry$206 != null) {
                return new VoiceOutputChoice(false, pairResolveVoiceOutputChoice$providerEntry$206);
            }
        }
        String gid = config.getVoiceOutputGroupId();
        if (gid != null) {
            Iterator<T> it2 = config.getModelGroups().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                it = (ModelGroup) next;
            } while (!Intrinsics.areEqual(it.getId(), gid));
            modelGroup = (ModelGroup) next;
        } else {
            modelGroup = null;
        }
        ModelGroup group = modelGroup;
        if (group != null) {
            for (String str : group.getMemberEntryIds()) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                String memberId = str;
                if (StringsKt.startsWith$default(memberId, SystemVoiceIds.BUILTIN_PROVIDER_ID, false, 2, (Object) null)) {
                    return new VoiceOutputChoice(true, null);
                }
                Pair<ProviderInstance, ModelEntry> pairResolveVoiceOutputChoice$providerEntry$207 = resolveVoiceOutputChoice$providerEntry$206(config, memberId);
                if (pairResolveVoiceOutputChoice$providerEntry$207 != null) {
                    return new VoiceOutputChoice(false, pairResolveVoiceOutputChoice$providerEntry$207);
                }
            }
        }
        return new VoiceOutputChoice(true, null);
    }

    private static final Pair<ProviderInstance, ModelEntry> resolveVoiceOutputChoice$providerEntry$206(ProviderConfig config, String memberId) {
        Object next;
        Object next2;
        ProviderInstance it;
        ModelEntry it2;
        Iterator<T> it3 = config.getModelEntries().iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
            it2 = (ModelEntry) next;
        } while (!Intrinsics.areEqual(it2.getId(), memberId));
        ModelEntry entry = (ModelEntry) next;
        if (entry == null) {
            return null;
        }
        Iterator<T> it4 = config.getInstances().iterator();
        do {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
            it = (ProviderInstance) next2;
        } while (!Intrinsics.areEqual(it.getId(), entry.getProviderInstanceId()));
        ProviderInstance inst = (ProviderInstance) next2;
        if (inst != null && inst.isEnabled() && VoiceModalityKt.isVoiceOutputCandidate(entry.getModel())) {
            return TuplesKt.to(inst, entry);
        }
        return null;
    }

    public final String activeVoiceGroupMemberId(boolean output) {
        Object next;
        Object next2;
        Object next3;
        ProviderInstance it;
        ModelEntry it2;
        ModelGroup it3;
        ensureConfigLoaded$app_githubDebug();
        ProviderConfig config = this._config.getValue();
        String gid = output ? config.getVoiceOutputGroupId() : config.getVoiceInputGroupId();
        Iterator<T> it4 = config.getModelGroups().iterator();
        do {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
            it3 = (ModelGroup) next;
        } while (!Intrinsics.areEqual(it3.getId(), gid));
        ModelGroup group = (ModelGroup) next;
        if (group == null) {
            return null;
        }
        for (String str : group.getMemberEntryIds()) {
            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
            String memberId = str;
            if (StringsKt.startsWith$default(memberId, SystemVoiceIds.BUILTIN_PROVIDER_ID, false, 2, (Object) null)) {
                return memberId;
            }
            Iterator<T> it5 = config.getModelEntries().iterator();
            do {
                if (!it5.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it5.next();
                it2 = (ModelEntry) next2;
            } while (!Intrinsics.areEqual(it2.getId(), memberId));
            ModelEntry entry = (ModelEntry) next2;
            if (entry != null) {
                Iterator<T> it6 = config.getInstances().iterator();
                do {
                    if (!it6.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it6.next();
                    it = (ProviderInstance) next3;
                } while (!Intrinsics.areEqual(it.getId(), entry.getProviderInstanceId()));
                ProviderInstance inst = (ProviderInstance) next3;
                if (inst != null && inst.isEnabled()) {
                    LLMModel model = entry.getModel();
                    boolean usable = output ? VoiceModalityKt.isVoiceOutputCandidate(model) : VoiceModalityKt.isVoiceInputCandidate(model);
                    if (usable) {
                        return memberId;
                    }
                }
            }
        }
        return null;
    }

    public final String voiceOutputGroupName() {
        Object next;
        ModelGroup it;
        String gid = this._config.getValue().getVoiceOutputGroupId();
        if (gid == null) {
            return null;
        }
        Iterator<T> it2 = this._config.getValue().getModelGroups().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            it = (ModelGroup) next;
        } while (!Intrinsics.areEqual(it.getId(), gid));
        ModelGroup modelGroup = (ModelGroup) next;
        if (modelGroup != null) {
            return modelGroup.getName();
        }
        return null;
    }

    public final Pair<ProviderInstance, ModelEntry> resolveVoiceOutputEntry() {
        return resolveVoiceOutputChoice().getEntry();
    }

    public final boolean hasVoiceModels(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Iterable $this$any$iv = this._config.getValue().getModelEntries();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            ModelEntry it = (ModelEntry) element$iv;
            if (Intrinsics.areEqual(it.getProviderInstanceId(), instanceId) && VoiceModalityKt.isVoiceCandidate(it.getModel())) {
                return true;
            }
        }
        return false;
    }

    public final boolean isVoiceShadowDisabled(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        return this.prefs.getBoolean("voiceShadowDisabled." + instanceId, false);
    }

    public final void setVoiceShadowDisabled(String instanceId, boolean disabled) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        this.prefs.edit().putBoolean("voiceShadowDisabled." + instanceId, disabled).apply();
        synchronized (this.configLock) {
            MutableStateFlow<ProviderConfig> mutableStateFlow = this._config;
            ProviderConfig value = this._config.getValue();
            mutableStateFlow.setValue(value.copy((TarConstants.SPARSELEN_GNU_SPARSE & 1) != 0 ? value.instances : null, (TarConstants.SPARSELEN_GNU_SPARSE & 2) != 0 ? value.modelEntries : null, (TarConstants.SPARSELEN_GNU_SPARSE & 4) != 0 ? value.modelGroups : null, (TarConstants.SPARSELEN_GNU_SPARSE & 8) != 0 ? value.defaultPrimaryGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 16) != 0 ? value.defaultSubGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 32) != 0 ? value.voiceInputGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 64) != 0 ? value.voiceOutputGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 128) != 0 ? value.visionGroupId : null, (TarConstants.SPARSELEN_GNU_SPARSE & 256) != 0 ? value.subAgents : null, (TarConstants.SPARSELEN_GNU_SPARSE & 512) != 0 ? value.agentLoopModelEntryIds : null, (TarConstants.SPARSELEN_GNU_SPARSE & 1024) != 0 ? value.agentLoopGroupIds : null, (TarConstants.SPARSELEN_GNU_SPARSE & 2048) != 0 ? value.revision : ProviderConfig.INSTANCE.nextRevision()));
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/data/repository/ProviderRepository$ShadowVoiceProvider;", "", "instanceId", "", "displayName", "inputModels", "", "Lcom/openminis/app/data/model/ModelEntry;", "outputModels", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getInstanceId", "()Ljava/lang/String;", "getDisplayName", "getInputModels", "()Ljava/util/List;", "getOutputModels", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShadowVoiceProvider {
        public static final int $stable = 8;
        private final String displayName;
        private final List<ModelEntry> inputModels;
        private final String instanceId;
        private final List<ModelEntry> outputModels;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ShadowVoiceProvider copy$default(ShadowVoiceProvider shadowVoiceProvider, String str, String str2, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = shadowVoiceProvider.instanceId;
            }
            if ((i & 2) != 0) {
                str2 = shadowVoiceProvider.displayName;
            }
            if ((i & 4) != 0) {
                list = shadowVoiceProvider.inputModels;
            }
            if ((i & 8) != 0) {
                list2 = shadowVoiceProvider.outputModels;
            }
            return shadowVoiceProvider.copy(str, str2, list, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInstanceId() {
            return this.instanceId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        public final List<ModelEntry> component3() {
            return this.inputModels;
        }

        public final List<ModelEntry> component4() {
            return this.outputModels;
        }

        public final ShadowVoiceProvider copy(String instanceId, String displayName, List<ModelEntry> inputModels, List<ModelEntry> outputModels) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(inputModels, "inputModels");
            Intrinsics.checkNotNullParameter(outputModels, "outputModels");
            return new ShadowVoiceProvider(instanceId, displayName, inputModels, outputModels);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShadowVoiceProvider)) {
                return false;
            }
            ShadowVoiceProvider shadowVoiceProvider = (ShadowVoiceProvider) other;
            return Intrinsics.areEqual(this.instanceId, shadowVoiceProvider.instanceId) && Intrinsics.areEqual(this.displayName, shadowVoiceProvider.displayName) && Intrinsics.areEqual(this.inputModels, shadowVoiceProvider.inputModels) && Intrinsics.areEqual(this.outputModels, shadowVoiceProvider.outputModels);
        }

        public int hashCode() {
            return (((((this.instanceId.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.inputModels.hashCode()) * 31) + this.outputModels.hashCode();
        }

        public String toString() {
            return "ShadowVoiceProvider(instanceId=" + this.instanceId + ", displayName=" + this.displayName + ", inputModels=" + this.inputModels + ", outputModels=" + this.outputModels + ")";
        }

        public ShadowVoiceProvider(String instanceId, String displayName, List<ModelEntry> inputModels, List<ModelEntry> outputModels) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(inputModels, "inputModels");
            Intrinsics.checkNotNullParameter(outputModels, "outputModels");
            this.instanceId = instanceId;
            this.displayName = displayName;
            this.inputModels = inputModels;
            this.outputModels = outputModels;
        }

        public final String getInstanceId() {
            return this.instanceId;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final List<ModelEntry> getInputModels() {
            return this.inputModels;
        }

        public final List<ModelEntry> getOutputModels() {
            return this.outputModels;
        }
    }

    public final List<ShadowVoiceProvider> shadowVoiceProviders() {
        Object answer$iv$iv$iv;
        ensureConfigLoaded$app_githubDebug();
        final ProviderConfig config = this._config.getValue();
        Iterable $this$filter$iv = CollectionsKt.toList(config.getInstances());
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ProviderInstance inst = (ProviderInstance) element$iv$iv;
            if (inst.isEnabled() && hasVoiceModels(inst.getId()) && !isVoiceShadowDisabled(inst.getId()) && VoiceProviderFactory.INSTANCE.supports(inst, loadApiKey(inst.getId()))) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List candidates = (List) destination$iv$iv;
        List $this$groupBy$iv = candidates;
        Map destination$iv$iv2 = new LinkedHashMap();
        for (Object element$iv$iv2 : $this$groupBy$iv) {
            ProviderInstance inst2 = (ProviderInstance) element$iv$iv2;
            String strNormalizedShadowKey = INSTANCE.normalizedShadowKey(inst2.getCustomBaseURL());
            if (strNormalizedShadowKey.length() == 0) {
                strNormalizedShadowKey = "id:" + inst2.getId();
            }
            String str = strNormalizedShadowKey;
            Object value$iv$iv$iv = destination$iv$iv2.get(str);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv2.put(str, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv2);
        }
        Map byKey = destination$iv$iv2;
        Iterable $this$map$iv = byKey.values();
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            List insts = (List) item$iv$iv;
            final Comparator comparator = new Comparator() { // from class: com.openminis.app.data.repository.ProviderRepository$shadowVoiceProviders$lambda$230$$inlined$compareByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    ProviderInstance it = (ProviderInstance) t2;
                    Boolean boolValueOf = Boolean.valueOf(it.isEnabled());
                    ProviderInstance it2 = (ProviderInstance) t;
                    return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(it2.isEnabled()));
                }
            };
            final Comparator comparator2 = new Comparator() { // from class: com.openminis.app.data.repository.ProviderRepository$shadowVoiceProviders$lambda$230$$inlined$thenByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int previousCompare = comparator.compare(t, t2);
                    if (previousCompare != 0) {
                        return previousCompare;
                    }
                    ProviderInstance it = (ProviderInstance) t2;
                    Long lValueOf = Long.valueOf(ProviderRepository.shadowVoiceProviders$mostRecentModified(config, it.getId()));
                    ProviderInstance it2 = (ProviderInstance) t;
                    return ComparisonsKt.compareValues(lValueOf, Long.valueOf(ProviderRepository.shadowVoiceProviders$mostRecentModified(config, it2.getId())));
                }
            };
            final Comparator comparator3 = new Comparator() { // from class: com.openminis.app.data.repository.ProviderRepository$shadowVoiceProviders$lambda$230$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int previousCompare = comparator2.compare(t, t2);
                    if (previousCompare != 0) {
                        return previousCompare;
                    }
                    ProviderInstance it = (ProviderInstance) t;
                    Long lValueOf = Long.valueOf(it.getCreatedAt());
                    ProviderInstance it2 = (ProviderInstance) t2;
                    return ComparisonsKt.compareValues(lValueOf, Long.valueOf(it2.getCreatedAt()));
                }
            };
            ProviderInstance rep = (ProviderInstance) CollectionsKt.first(CollectionsKt.sortedWith(insts, new Comparator() { // from class: com.openminis.app.data.repository.ProviderRepository$shadowVoiceProviders$lambda$230$$inlined$thenBy$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int previousCompare = comparator3.compare(t, t2);
                    if (previousCompare != 0) {
                        return previousCompare;
                    }
                    ProviderInstance it = (ProviderInstance) t;
                    String id = it.getId();
                    ProviderInstance it2 = (ProviderInstance) t2;
                    return ComparisonsKt.compareValues(id, it2.getId());
                }
            }));
            Iterable $this$filter$iv2 = config.getModelEntries();
            Collection destination$iv$iv4 = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv2) {
                ModelEntry it = (ModelEntry) element$iv$iv3;
                ProviderConfig config2 = config;
                List candidates2 = candidates;
                if (Intrinsics.areEqual(it.getProviderInstanceId(), rep.getId())) {
                    destination$iv$iv4.add(element$iv$iv3);
                }
                config = config2;
                candidates = candidates2;
            }
            ProviderConfig config3 = config;
            List candidates3 = candidates;
            Object element$iv$iv4 = (List) destination$iv$iv4;
            String id = rep.getId();
            String label = rep.getLabel();
            Iterable $this$filter$iv3 = (Iterable) element$iv$iv4;
            Collection destination$iv$iv5 = new ArrayList();
            for (Object element$iv$iv5 : $this$filter$iv3) {
                Map byKey2 = byKey;
                ModelEntry it2 = (ModelEntry) element$iv$iv5;
                if (VoiceModalityKt.isVoiceInputCandidate(it2.getModel())) {
                    destination$iv$iv5.add(element$iv$iv5);
                }
                byKey = byKey2;
                $this$map$iv = $this$map$iv;
            }
            Map byKey3 = byKey;
            Iterable $this$map$iv2 = $this$map$iv;
            ArrayList arrayList = (List) destination$iv$iv5;
            Iterable $this$filter$iv4 = (Iterable) element$iv$iv4;
            Collection destination$iv$iv6 = new ArrayList();
            for (Object element$iv$iv6 : $this$filter$iv4) {
                Object entries = element$iv$iv4;
                ModelEntry it3 = (ModelEntry) element$iv$iv6;
                if (VoiceModalityKt.isVoiceOutputCandidate(it3.getModel())) {
                    destination$iv$iv6.add(element$iv$iv6);
                }
                element$iv$iv4 = entries;
            }
            destination$iv$iv3.add(new ShadowVoiceProvider(id, label, arrayList, (List) destination$iv$iv6));
            byKey = byKey3;
            $this$map$iv = $this$map$iv2;
            config = config3;
            candidates = candidates3;
        }
        return CollectionsKt.sortedWith((List) destination$iv$iv3, ComparisonsKt.compareBy(new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderRepository.shadowVoiceProviders$lambda$231((ProviderRepository.ShadowVoiceProvider) obj);
            }
        }, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderRepository.shadowVoiceProviders$lambda$232((ProviderRepository.ShadowVoiceProvider) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long shadowVoiceProviders$mostRecentModified(ProviderConfig config, String instanceId) {
        Iterable $this$filter$iv = config.getModelEntries();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ModelEntry it = (ModelEntry) element$iv$iv;
            if (Intrinsics.areEqual(it.getProviderInstanceId(), instanceId)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$mapNotNull$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            ModelEntry it2 = (ModelEntry) element$iv$iv$iv;
            Long userModifiedAt = it2.getUserModifiedAt();
            if (userModifiedAt != null) {
                destination$iv$iv2.add(userModifiedAt);
            }
        }
        Long l = (Long) CollectionsKt.maxOrNull(destination$iv$iv2);
        if (l != null) {
            return l.longValue();
        }
        return Long.MIN_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable shadowVoiceProviders$lambda$231(ShadowVoiceProvider it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable shadowVoiceProviders$lambda$232(ShadowVoiceProvider it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getInstanceId();
    }

    public final boolean hasFoldedShadowDuplicates() {
        Set seen = new LinkedHashSet();
        Iterator it = CollectionsKt.toList(this._config.getValue().getInstances()).iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            ProviderInstance inst = (ProviderInstance) it.next();
            if (inst.isEnabled() && hasVoiceModels(inst.getId())) {
                String key = INSTANCE.normalizedShadowKey(inst.getCustomBaseURL());
                if (!(key.length() == 0) && !seen.add(key)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderInstance modelReconciler$lambda$233(ProviderRepository this$0, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this$0.instance(id);
    }

    public static /* synthetic */ Job triggerAsyncModelReconcile$default(ProviderRepository providerRepository, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return providerRepository.triggerAsyncModelReconcile(str, z);
    }

    public final Job triggerAsyncModelReconcile(String instanceId, boolean forceRefresh) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        return this.modelReconciler.trigger(instanceId, forceRefresh);
    }

    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/data/repository/ProviderRepository$ModelRefreshSource;", "", "<init>", "(Ljava/lang/String;I)V", "VENDOR", "BUILT_IN", "MODELS_DEV", "KEPT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum ModelRefreshSource {
        VENDOR,
        BUILT_IN,
        MODELS_DEV,
        KEPT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<ModelRefreshSource> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/data/repository/ProviderRepository$ModelRefreshOutcome;", "", "source", "Lcom/openminis/app/data/repository/ProviderRepository$ModelRefreshSource;", "total", "", "added", UsageReportBuilder.REMOVED_INSTANCE, "vendorError", "", "<init>", "(Lcom/openminis/app/data/repository/ProviderRepository$ModelRefreshSource;IIILjava/lang/String;)V", "getSource", "()Lcom/openminis/app/data/repository/ProviderRepository$ModelRefreshSource;", "getTotal", "()I", "getAdded", "getRemoved", "getVendorError", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ModelRefreshOutcome {
        public static final int $stable = 0;
        private final int added;
        private final int removed;
        private final ModelRefreshSource source;
        private final int total;
        private final String vendorError;

        public static /* synthetic */ ModelRefreshOutcome copy$default(ModelRefreshOutcome modelRefreshOutcome, ModelRefreshSource modelRefreshSource, int i, int i2, int i3, String str, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                modelRefreshSource = modelRefreshOutcome.source;
            }
            if ((i4 & 2) != 0) {
                i = modelRefreshOutcome.total;
            }
            int i5 = i;
            if ((i4 & 4) != 0) {
                i2 = modelRefreshOutcome.added;
            }
            int i6 = i2;
            if ((i4 & 8) != 0) {
                i3 = modelRefreshOutcome.removed;
            }
            int i7 = i3;
            if ((i4 & 16) != 0) {
                str = modelRefreshOutcome.vendorError;
            }
            return modelRefreshOutcome.copy(modelRefreshSource, i5, i6, i7, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ModelRefreshSource getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTotal() {
            return this.total;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getAdded() {
            return this.added;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getRemoved() {
            return this.removed;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getVendorError() {
            return this.vendorError;
        }

        public final ModelRefreshOutcome copy(ModelRefreshSource source, int total, int added, int removed, String vendorError) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new ModelRefreshOutcome(source, total, added, removed, vendorError);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModelRefreshOutcome)) {
                return false;
            }
            ModelRefreshOutcome modelRefreshOutcome = (ModelRefreshOutcome) other;
            return this.source == modelRefreshOutcome.source && this.total == modelRefreshOutcome.total && this.added == modelRefreshOutcome.added && this.removed == modelRefreshOutcome.removed && Intrinsics.areEqual(this.vendorError, modelRefreshOutcome.vendorError);
        }

        public int hashCode() {
            return (((((((this.source.hashCode() * 31) + Integer.hashCode(this.total)) * 31) + Integer.hashCode(this.added)) * 31) + Integer.hashCode(this.removed)) * 31) + (this.vendorError == null ? 0 : this.vendorError.hashCode());
        }

        public String toString() {
            return "ModelRefreshOutcome(source=" + this.source + ", total=" + this.total + ", added=" + this.added + ", removed=" + this.removed + ", vendorError=" + this.vendorError + ")";
        }

        public ModelRefreshOutcome(ModelRefreshSource source, int total, int added, int removed, String vendorError) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.source = source;
            this.total = total;
            this.added = added;
            this.removed = removed;
            this.vendorError = vendorError;
        }

        public final ModelRefreshSource getSource() {
            return this.source;
        }

        public final int getTotal() {
            return this.total;
        }

        public final int getAdded() {
            return this.added;
        }

        public final int getRemoved() {
            return this.removed;
        }

        public final String getVendorError() {
            return this.vendorError;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object refreshModels$default(ProviderRepository providerRepository, ProviderInstance providerInstance, boolean z, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        return providerRepository.refreshModels(providerInstance, z, function1, continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ProviderRepository$refreshModels$2, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/repository/ProviderRepository$ModelRefreshOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository$refreshModels$2", f = "ProviderRepository.kt", i = {0, 0}, l = {2596}, m = "invokeSuspend", n = {"before", "vendorError"}, s = {"L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ModelRefreshOutcome>, Object> {
        final /* synthetic */ boolean $forceRefresh;
        final /* synthetic */ ProviderInstance $instance;
        final /* synthetic */ Function1<String, Unit> $onVendorError;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(ProviderInstance providerInstance, boolean z, Function1<? super String, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$instance = providerInstance;
            this.$forceRefresh = z;
            this.$onVendorError = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProviderRepository.this.new AnonymousClass2(this.$instance, this.$forceRefresh, this.$onVendorError, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ModelRefreshOutcome> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            Set before;
            final Ref.ObjectRef vendorError;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Iterable $this$map$iv = ProviderRepository.this.entriesFor(this.$instance.getId());
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        ModelEntry it = (ModelEntry) item$iv$iv;
                        destination$iv$iv.add(it.getBaseModel().getId());
                    }
                    before = CollectionsKt.toSet((List) destination$iv$iv);
                    vendorError = new Ref.ObjectRef();
                    ProviderRepository providerRepository = ProviderRepository.this;
                    ProviderInstance providerInstance = this.$instance;
                    boolean z = this.$forceRefresh;
                    final Function1<String, Unit> function1 = this.$onVendorError;
                    this.L$0 = before;
                    this.L$1 = vendorError;
                    this.label = 1;
                    Object objRefreshModelsInner = providerRepository.refreshModelsInner(providerInstance, z, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$refreshModels$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ProviderRepository.AnonymousClass2.invokeSuspend$lambda$1(vendorError, function1, (String) obj);
                        }
                    }, this);
                    if (objRefreshModelsInner == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objRefreshModelsInner;
                    break;
                    break;
                case 1:
                    Ref.ObjectRef vendorError2 = (Ref.ObjectRef) this.L$1;
                    before = (Set) this.L$0;
                    ResultKt.throwOnFailure($result);
                    vendorError = vendorError2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ModelRefreshSource source = (ModelRefreshSource) $result;
            if (source != ModelRefreshSource.VENDOR && source != ModelRefreshSource.BUILT_IN) {
                ProviderRepository.this.addMissingBuiltInModels(this.$instance);
            }
            Iterable $this$map$iv2 = ProviderRepository.this.entriesFor(this.$instance.getId());
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                ModelEntry it2 = (ModelEntry) item$iv$iv2;
                destination$iv$iv2.add(it2.getBaseModel().getId());
            }
            Set after = CollectionsKt.toSet((List) destination$iv$iv2);
            ModelRefreshOutcome outcome = new ModelRefreshOutcome(source, after.size(), SetsKt.minus(after, (Iterable) before).size(), SetsKt.minus(before, (Iterable) after).size(), source == ModelRefreshSource.VENDOR ? null : (String) vendorError.element);
            AppLogger.INSTANCE.info(ModelReconciler.TAG, "refreshModels outcome id=" + StringsKt.take(this.$instance.getId(), 8) + StringUtils.SPACE + outcome);
            return outcome;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit invokeSuspend$lambda$1(Ref.ObjectRef $vendorError, Function1 $onVendorError, String str) {
            if ($vendorError.element == 0) {
                $vendorError.element = str;
            }
            if ($onVendorError != null) {
                $onVendorError.invoke(str);
            }
            return Unit.INSTANCE;
        }
    }

    public final Object refreshModels(ProviderInstance instance, boolean forceRefresh, Function1<? super String, Unit> function1, Continuation<? super ModelRefreshOutcome> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(instance, forceRefresh, function1, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addMissingBuiltInModels(ProviderInstance instance) {
        synchronized (this.configLock) {
            int i = 0;
            ensureConfigLoaded$app_githubDebug();
            boolean seeds = instance.getCredentialType() == ProviderCredential.oauth || !isThirdPartyOpenAICompat(instance);
            if (seeds) {
                ProviderConfig config = workingCopy();
                Iterable $this$filter$iv = config.getModelEntries();
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    ModelEntry it = (ModelEntry) element$iv$iv;
                    if (Intrinsics.areEqual(it.getProviderInstanceId(), instance.getId())) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Iterable $this$map$iv = (List) destination$iv$iv;
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    ModelEntry it2 = (ModelEntry) item$iv$iv;
                    destination$iv$iv2.add(it2.getBaseModel().getId());
                }
                Set have = CollectionsKt.toSet((List) destination$iv$iv2);
                Iterable $this$filter$iv2 = instance.getProviderType().getBuiltInModels();
                Collection destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv2 : $this$filter$iv2) {
                    LLMModel it3 = (LLMModel) element$iv$iv2;
                    if (!have.contains(it3.getId())) {
                        destination$iv$iv3.add(element$iv$iv2);
                    }
                }
                List missing = (List) destination$iv$iv3;
                if (!missing.isEmpty()) {
                    List<ModelEntry> modelEntries = config.getModelEntries();
                    List $this$map$iv2 = missing;
                    Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    for (Object item$iv$iv2 : $this$map$iv2) {
                        LLMModel it4 = (LLMModel) item$iv$iv2;
                        destination$iv$iv4.add(new ModelEntry(instance.getId(), it4, (ModelOverrides) null, false, false, (String) null, (Long) null, (Long) null, 252, (DefaultConstructorMarker) null));
                        i = i;
                    }
                    modelEntries.addAll((List) destination$iv$iv4);
                    saveConfig(config);
                    String label = instance.getLabel();
                    List $this$map$iv3 = missing;
                    Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                    for (Object item$iv$iv3 : $this$map$iv3) {
                        LLMModel it5 = (LLMModel) item$iv$iv3;
                        destination$iv$iv5.add(it5.getId());
                    }
                    Log.i(ModelReconciler.TAG, "[ModelList] " + label + ": added built-in " + ((List) destination$iv$iv5));
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x0334  */
    /* JADX WARN: Code duplicated, block: B:103:0x035e  */
    /* JADX WARN: Code duplicated, block: B:107:0x036f  */
    /* JADX WARN: Code duplicated, block: B:109:0x038c  */
    /* JADX WARN: Code duplicated, block: B:115:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:117:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:118:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:121:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:124:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:127:0x03e4 A[Catch: Exception -> 0x03f2, TRY_ENTER, TRY_LEAVE, TryCatch #9 {Exception -> 0x03f2, blocks: (B:127:0x03e4, B:133:0x0408), top: B:383:0x03cd }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0408 A[Catch: Exception -> 0x03f2, TRY_ENTER, TRY_LEAVE, TryCatch #9 {Exception -> 0x03f2, blocks: (B:127:0x03e4, B:133:0x0408), top: B:383:0x03cd }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0416 A[Catch: Exception -> 0x04fe, TRY_ENTER, TRY_LEAVE, TryCatch #29 {Exception -> 0x04fe, blocks: (B:131:0x0404, B:135:0x0416), top: B:419:0x0404 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0438 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:138:0x0439  */
    /* JADX WARN: Code duplicated, block: B:142:0x0458 A[Catch: Exception -> 0x04ee, TRY_LEAVE, TryCatch #2 {Exception -> 0x04ee, blocks: (B:139:0x043d, B:140:0x0452, B:142:0x0458, B:146:0x0489), top: B:368:0x043d }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0488  */
    /* JADX WARN: Code duplicated, block: B:153:0x04aa A[Catch: Exception -> 0x04e2, TryCatch #16 {Exception -> 0x04e2, blocks: (B:150:0x0493, B:154:0x04b5, B:153:0x04aa, B:155:0x04cf), top: B:395:0x0493 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0512  */
    /* JADX WARN: Code duplicated, block: B:166:0x051d  */
    /* JADX WARN: Code duplicated, block: B:170:0x0531  */
    /* JADX WARN: Code duplicated, block: B:176:0x056e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:177:0x056f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0590 A[Catch: Exception -> 0x0860, LOOP:1: B:179:0x058a->B:181:0x0590, LOOP_END, TryCatch #10 {Exception -> 0x0860, blocks: (B:178:0x0575, B:179:0x058a, B:181:0x0590, B:182:0x05c1, B:205:0x0645, B:206:0x0659, B:208:0x065f, B:209:0x0690, B:211:0x069d, B:212:0x06a5, B:263:0x07cc, B:265:0x07d6, B:266:0x07dc, B:285:0x0856), top: B:372:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:186:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:189:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:193:0x0605  */
    /* JADX WARN: Code duplicated, block: B:203:0x063d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:204:0x063e  */
    /* JADX WARN: Code duplicated, block: B:208:0x065f A[Catch: Exception -> 0x0860, LOOP:2: B:206:0x0659->B:208:0x065f, LOOP_END, TryCatch #10 {Exception -> 0x0860, blocks: (B:178:0x0575, B:179:0x058a, B:181:0x0590, B:182:0x05c1, B:205:0x0645, B:206:0x0659, B:208:0x065f, B:209:0x0690, B:211:0x069d, B:212:0x06a5, B:263:0x07cc, B:265:0x07d6, B:266:0x07dc, B:285:0x0856), top: B:372:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:211:0x069d A[Catch: Exception -> 0x0860, TryCatch #10 {Exception -> 0x0860, blocks: (B:178:0x0575, B:179:0x058a, B:181:0x0590, B:182:0x05c1, B:205:0x0645, B:206:0x0659, B:208:0x065f, B:209:0x0690, B:211:0x069d, B:212:0x06a5, B:263:0x07cc, B:265:0x07d6, B:266:0x07dc, B:285:0x0856), top: B:372:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:222:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:235:0x072a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:236:0x072b  */
    /* JADX WARN: Code duplicated, block: B:254:0x0787  */
    /* JADX WARN: Code duplicated, block: B:261:0x07c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:262:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:265:0x07d6 A[Catch: Exception -> 0x0860, TryCatch #10 {Exception -> 0x0860, blocks: (B:178:0x0575, B:179:0x058a, B:181:0x0590, B:182:0x05c1, B:205:0x0645, B:206:0x0659, B:208:0x065f, B:209:0x0690, B:211:0x069d, B:212:0x06a5, B:263:0x07cc, B:265:0x07d6, B:266:0x07dc, B:285:0x0856), top: B:372:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:274:0x0812  */
    /* JADX WARN: Code duplicated, block: B:283:0x084f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:284:0x0850  */
    /* JADX WARN: Code duplicated, block: B:297:0x089d  */
    /* JADX WARN: Code duplicated, block: B:300:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:301:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:312:0x08f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:313:0x08f4  */
    /* JADX WARN: Code duplicated, block: B:336:0x099a  */
    /* JADX WARN: Code duplicated, block: B:338:0x09a5  */
    /* JADX WARN: Code duplicated, block: B:339:0x09a8  */
    /* JADX WARN: Code duplicated, block: B:342:0x09ad  */
    /* JADX WARN: Code duplicated, block: B:344:0x09b1  */
    /* JADX WARN: Code duplicated, block: B:348:0x0a32  */
    /* JADX WARN: Code duplicated, block: B:350:0x0a3c  */
    /* JADX WARN: Code duplicated, block: B:351:0x0a42  */
    /* JADX WARN: Code duplicated, block: B:354:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:355:0x0a5f  */
    /* JADX WARN: Code duplicated, block: B:358:0x0a6e  */
    /* JADX WARN: Code duplicated, block: B:360:0x0ade A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:361:0x0ae0  */
    /* JADX WARN: Code duplicated, block: B:419:0x0404 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0241 A[Catch: Exception -> 0x023c, TryCatch #30 {Exception -> 0x023c, blocks: (B:67:0x0238, B:72:0x0241, B:74:0x0247, B:62:0x021b, B:64:0x0225), top: B:421:0x021b }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0247 A[Catch: Exception -> 0x023c, TRY_LEAVE, TryCatch #30 {Exception -> 0x023c, blocks: (B:67:0x0238, B:72:0x0241, B:74:0x0247, B:62:0x021b, B:64:0x0225), top: B:421:0x021b }] */
    /* JADX WARN: Code duplicated, block: B:77:0x027e A[PHI: r4 r5 r6 r7 r11
      0x027e: PHI (r4v3 boolean) = (r4v1 boolean), (r4v1 boolean), (r4v1 boolean), (r4v9 boolean), (r4v9 boolean) binds: [B:58:0x020e, B:59:0x0210, B:61:0x0218, B:71:0x023f, B:73:0x0245] A[DONT_GENERATE, DONT_INLINE]
      0x027e: PHI (r5v4 java.lang.String) = 
      (r5v1 java.lang.String)
      (r5v1 java.lang.String)
      (r5v1 java.lang.String)
      (r5v10 java.lang.String)
      (r5v10 java.lang.String)
     binds: [B:58:0x020e, B:59:0x0210, B:61:0x0218, B:71:0x023f, B:73:0x0245] A[DONT_GENERATE, DONT_INLINE]
      0x027e: PHI (r6v4 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>) = 
      (r6v1 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
      (r6v1 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
      (r6v1 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
      (r6v10 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
      (r6v10 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
     binds: [B:58:0x020e, B:59:0x0210, B:61:0x0218, B:71:0x023f, B:73:0x0245] A[DONT_GENERATE, DONT_INLINE]
      0x027e: PHI (r7v5 com.openminis.app.data.repository.ProviderRepository) = 
      (r7v3 com.openminis.app.data.repository.ProviderRepository)
      (r7v3 com.openminis.app.data.repository.ProviderRepository)
      (r7v3 com.openminis.app.data.repository.ProviderRepository)
      (r7v12 com.openminis.app.data.repository.ProviderRepository)
      (r7v12 com.openminis.app.data.repository.ProviderRepository)
     binds: [B:58:0x020e, B:59:0x0210, B:61:0x0218, B:71:0x023f, B:73:0x0245] A[DONT_GENERATE, DONT_INLINE]
      0x027e: PHI (r11v4 com.openminis.app.data.model.ProviderInstance) = 
      (r11v1 com.openminis.app.data.model.ProviderInstance)
      (r11v1 com.openminis.app.data.model.ProviderInstance)
      (r11v1 com.openminis.app.data.model.ProviderInstance)
      (r11v10 com.openminis.app.data.model.ProviderInstance)
      (r11v10 com.openminis.app.data.model.ProviderInstance)
     binds: [B:58:0x020e, B:59:0x0210, B:61:0x0218, B:71:0x023f, B:73:0x0245] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0291  */
    /* JADX WARN: Code duplicated, block: B:81:0x0293  */
    /* JADX WARN: Code duplicated, block: B:83:0x0296  */
    /* JADX WARN: Code duplicated, block: B:84:0x029d  */
    /* JADX WARN: Code duplicated, block: B:87:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:97:0x031b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0325  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x014b: MOVE (r1 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY] A[D('this' com.openminis.app.data.repository.ProviderRepository)]), block:B:34:0x0143 */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x094d: MOVE (r1 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY] A[D('this' com.openminis.app.data.repository.ProviderRepository)]), block:B:331:0x094b */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x094f: MOVE (r4 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r20 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('isThirdParty' boolean)]), block:B:331:0x094b */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r12v29, types: [com.openminis.app.data.repository.ProviderRepository] */
    /* JADX WARN: Type inference failed for: r12v30, types: [com.openminis.app.data.repository.ProviderRepository] */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r15v12, types: [com.openminis.app.data.model.ProviderInstance] */
    /* JADX WARN: Type inference failed for: r15v13, types: [com.openminis.app.data.model.ProviderInstance] */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v18 */
    /* JADX WARN: Type inference failed for: r17v32 */
    /* JADX WARN: Type inference failed for: r17v33 */
    /* JADX WARN: Type inference failed for: r17v34 */
    /* JADX WARN: Type inference failed for: r17v35 */
    /* JADX WARN: Type inference failed for: r17v37 */
    /* JADX WARN: Type inference failed for: r17v38 */
    /* JADX WARN: Type inference failed for: r17v47 */
    /* JADX WARN: Type inference failed for: r17v48 */
    /* JADX WARN: Type inference failed for: r17v50 */
    /* JADX WARN: Type inference failed for: r17v51 */
    /* JADX WARN: Type inference failed for: r17v52 */
    /* JADX WARN: Type inference failed for: r17v54 */
    /* JADX WARN: Type inference failed for: r17v55 */
    /* JADX WARN: Type inference failed for: r17v57 */
    /* JADX WARN: Type inference failed for: r17v58 */
    /* JADX WARN: Type inference failed for: r17v59 */
    /* JADX WARN: Type inference failed for: r17v60 */
    /* JADX WARN: Type inference failed for: r17v62 */
    /* JADX WARN: Type inference failed for: r17v63 */
    /* JADX WARN: Type inference failed for: r17v64 */
    /* JADX WARN: Type inference failed for: r17v67 */
    /* JADX WARN: Type inference failed for: r17v68 */
    /* JADX WARN: Type inference failed for: r17v69 */
    /* JADX WARN: Type inference failed for: r17v70 */
    /* JADX WARN: Type inference failed for: r17v71 */
    /* JADX WARN: Type inference failed for: r17v72 */
    /* JADX WARN: Type inference failed for: r17v73 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r1v115 */
    /* JADX WARN: Type inference failed for: r1v116 */
    /* JADX WARN: Type inference failed for: r1v117 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r1v68 */
    /* JADX WARN: Type inference failed for: r2v32, types: [com.openminis.app.provider.ModelsDevApi] */
    /* JADX WARN: Type inference failed for: r5v102 */
    /* JADX WARN: Type inference failed for: r5v103 */
    /* JADX WARN: Type inference failed for: r5v104 */
    /* JADX WARN: Type inference failed for: r5v105 */
    /* JADX WARN: Type inference failed for: r5v106 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v80 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 10 */
    public final Object refreshModelsInner(ProviderInstance providerInstance, boolean z, Function1<? super String, Unit> function1, Continuation<? super ModelRefreshSource> continuation) throws Throwable {
        C15301 c15301;
        ?? r17;
        String str;
        Object obj;
        Object obj2;
        ProviderRepository providerRepository;
        String str2;
        String str3;
        ProviderInstance providerInstance2;
        ProviderRepository providerRepository2;
        Function1<? super String, Unit> function2;
        String str4;
        boolean z2;
        String str5;
        Object objValidAccessToken;
        boolean z3;
        String str6;
        Function1<? super String, Unit> function3;
        ProviderInstance providerInstance3;
        ProviderRepository providerRepository3;
        ProviderRepository providerRepository4;
        Exception e;
        boolean z4;
        int length;
        boolean z5;
        String str7;
        Function1<? super String, Unit> function4;
        ProviderInstance providerInstance4;
        ProviderRepository providerRepository5;
        Object objDiscoverCodexModels;
        ProviderRepository providerRepository6;
        String customBaseURL;
        int i;
        int i2;
        String str8;
        String str9;
        ?? r18;
        String effectiveBaseURL;
        String strProviderTag;
        Function1<? super String, Unit> function5;
        Object obj3;
        int i3;
        ?? r5;
        Object obj4;
        int i4;
        Object objFetchModelsDetailed;
        boolean z6;
        ProviderInstance providerInstance5;
        List<LLMModel> listEmptyList;
        boolean z7;
        boolean z8;
        ProviderRepository providerRepository7;
        boolean z9;
        ProviderRepository providerRepository8;
        Object objFetchModels;
        ProviderInstance providerInstance6;
        boolean z10;
        boolean z11;
        ProviderRepository providerRepository9;
        Object objFetchModels2;
        Function1<? super String, Unit> function6;
        ProviderInstance providerInstance7;
        int i5;
        boolean z12;
        boolean z13;
        ProviderRepository providerRepository10;
        Object objFetchModelsDetailed2;
        Function1<? super String, Unit> function7;
        ProviderInstance providerInstance8;
        int i6;
        boolean z14;
        boolean z15;
        Function1<? super String, Unit> function8;
        ProviderRepository providerRepository11;
        String str10;
        Object objFetchModels3;
        boolean z16;
        ProviderInstance providerInstance9;
        boolean z17;
        ProviderRepository providerRepository12;
        String str11;
        Function1<? super String, Unit> function9;
        int i7;
        Object objFetchModels4;
        ProviderInstance providerInstance10;
        Function1<? super String, Unit> function10;
        int i8;
        boolean z18;
        String str12;
        boolean z19;
        boolean z20;
        ProviderRepository providerRepository13;
        Object objFetchModels5;
        Function1<? super String, Unit> function11;
        ProviderInstance providerInstance11;
        boolean z21;
        int i9;
        String lowerCase;
        boolean z22;
        ProviderRepository providerRepository14;
        List<LLMModel> list;
        List<LLMModel> listFetchModelsOAuth;
        ProviderRepository providerRepository15;
        ProviderRepository providerRepository16;
        String error;
        ProviderRepository providerRepository17;
        ProviderRepository providerRepository18;
        ArrayList arrayList;
        ArrayList arrayListFetchModelsOAuth;
        ProviderRepository providerRepository19;
        ArrayList arrayList2;
        ?? r15;
        ?? r12;
        ?? r1;
        ?? r10;
        List<LLMModel> listFetchModels;
        ?? r19;
        ?? r16;
        ?? r13;
        ?? r2;
        String message;
        ProviderRepository providerRepository20;
        ArrayList arrayList3;
        boolean z23;
        List listListOf;
        ProviderRepository providerRepository21;
        ProviderInstance providerInstance12;
        Function1<? super String, Unit> function12;
        Object objValidAccessToken2;
        ProviderRepository providerRepository22;
        Continuation<? super ModelRefreshSource> continuation2 = continuation;
        if (continuation2 instanceof C15301) {
            c15301 = (C15301) continuation2;
            if ((c15301.label & Integer.MIN_VALUE) != 0) {
                c15301.label -= Integer.MIN_VALUE;
            } else {
                c15301 = new C15301(continuation2);
            }
        } else {
            c15301 = new C15301(continuation2);
        }
        C15301 c15302 = c15301;
        Object obj5 = c15302.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = c15302.label;
        String str13 = ModelReconciler.TAG;
        try {
            try {
                try {
                    switch (i10) {
                        case 0:
                            ResultKt.throwOnFailure(obj5);
                            providerRepository21 = this;
                            z2 = z;
                            providerInstance12 = providerInstance;
                            function12 = function1;
                            String strUsableApiKey = providerRepository21.usableApiKey(providerInstance12);
                            if (providerInstance12.getProviderType() == ProviderType.githubCopilot && strUsableApiKey == null) {
                                CopilotOAuthManager copilotOAuthManager = new CopilotOAuthManager(providerRepository21.context, providerInstance12.getId());
                                c15302.L$0 = providerRepository21;
                                c15302.L$1 = providerInstance12;
                                c15302.L$2 = function12;
                                c15302.Z$0 = z2;
                                c15302.label = 1;
                                objValidAccessToken2 = copilotOAuthManager.validAccessToken(c15302);
                                if (objValidAccessToken2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                str3 = (String) objValidAccessToken2;
                                providerRepository2 = providerRepository21;
                                providerInstance2 = providerInstance12;
                                function2 = function12;
                                str4 = str3;
                            } else {
                                providerRepository2 = providerRepository21;
                                providerInstance2 = providerInstance12;
                                function2 = function12;
                                str4 = strUsableApiKey;
                            }
                            if (providerInstance2.getCredentialType() == ProviderCredential.oauth || str4 == null || providerInstance2.getProviderType() == ProviderType.githubCopilot) {
                                providerRepository2 = providerRepository2;
                                z3 = z2;
                                str6 = str4;
                                function3 = function2;
                                providerInstance3 = providerInstance2;
                                providerRepository3 = providerRepository2;
                            } else {
                                try {
                                    OAuthManager oAuthManagerForInstance = OAuthManager.INSTANCE.forInstance(providerRepository2.context, providerInstance2);
                                    if (oAuthManagerForInstance != null) {
                                        c15302.L$0 = providerRepository2;
                                        c15302.L$1 = providerInstance2;
                                        c15302.L$2 = function2;
                                        c15302.L$3 = str4;
                                        c15302.Z$0 = z2;
                                        c15302.label = 2;
                                        objValidAccessToken = oAuthManagerForInstance.validAccessToken(c15302);
                                        if (objValidAccessToken == coroutine_suspended) {
                                            providerRepository6 = providerRepository2;
                                            return coroutine_suspended;
                                        }
                                        providerRepository6 = providerRepository2;
                                        str5 = (String) objValidAccessToken;
                                        providerRepository2 = providerRepository6;
                                    } else {
                                        str5 = null;
                                    }
                                    if (str5 != null) {
                                        providerRepository2 = providerRepository2;
                                        if (Intrinsics.areEqual(str5, str4)) {
                                            providerRepository2 = providerRepository2;
                                            z3 = z2;
                                            str6 = str4;
                                            function3 = function2;
                                            providerInstance3 = providerInstance2;
                                            providerRepository3 = providerRepository2;
                                        } else {
                                            providerRepository2.saveApiKey(providerInstance2.getId(), str5);
                                            str4 = str5;
                                            Log.i(ModelReconciler.TAG, "refreshModels: OAuth token refreshed");
                                            z3 = z2;
                                            str6 = str4;
                                            function3 = function2;
                                            providerInstance3 = providerInstance2;
                                            providerRepository3 = providerRepository2;
                                        }
                                    } else {
                                        providerRepository2 = providerRepository2;
                                        z3 = z2;
                                        str6 = str4;
                                        function3 = function2;
                                        providerInstance3 = providerInstance2;
                                        providerRepository3 = providerRepository2;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    providerRepository4 = providerRepository2;
                                    Boxing.boxInt(Log.w(ModelReconciler.TAG, "OAuth token refresh failed: " + e.getMessage()));
                                    z3 = z2;
                                    str6 = str4;
                                    function3 = function2;
                                    providerInstance3 = providerInstance2;
                                    providerRepository3 = providerRepository4;
                                }
                            }
                            String id = providerInstance3.getId();
                            ProviderType providerType = providerInstance3.getProviderType();
                            ProviderCredential credentialType = providerInstance3.getCredentialType();
                            if (str6 != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (str6 != null) {
                                length = str6.length();
                            } else {
                                length = 0;
                            }
                            str = " models=";
                            Log.i(ModelReconciler.TAG, "refreshModels: id=" + id + " type=" + providerType + " credential=" + credentialType + " hasKey=" + z4 + " keyLen=" + length + " baseURL=" + providerInstance3.getEffectiveBaseURL());
                            if (providerInstance3.getProviderType() == ProviderType.openAI || providerInstance3.getCredentialType() != ProviderCredential.oauth) {
                                z5 = z3;
                                str7 = str6;
                                function4 = function3;
                                providerInstance4 = providerInstance3;
                                providerRepository5 = providerRepository3;
                            } else {
                                boolean z24 = z3;
                                c15302.L$0 = providerRepository3;
                                c15302.L$1 = providerInstance3;
                                c15302.L$2 = function3;
                                c15302.L$3 = str6;
                                c15302.Z$0 = z3;
                                c15302.label = 3;
                                objDiscoverCodexModels = providerRepository3.discoverCodexModels(providerInstance3, str6, z24, c15302);
                                providerRepository14 = providerRepository3;
                                if (objDiscoverCodexModels == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                list = (List) objDiscoverCodexModels;
                                if (list != null) {
                                    providerRepository14.replaceEntries(providerInstance3.getId(), list);
                                    return ModelRefreshSource.VENDOR;
                                }
                                listFetchModelsOAuth = OpenAIModelsApi.INSTANCE.fetchModelsOAuth();
                                if (!listFetchModelsOAuth.isEmpty()) {
                                    Log.i(ModelReconciler.TAG, "Codex discovery unavailable — using built-in list (" + listFetchModelsOAuth.size() + ")");
                                    providerRepository14.replaceEntries(providerInstance3.getId(), listFetchModelsOAuth);
                                    return ModelRefreshSource.BUILT_IN;
                                }
                                z5 = z3;
                                str7 = str6;
                                function4 = function3;
                                providerInstance4 = providerInstance3;
                                providerRepository5 = providerRepository14;
                            }
                            customBaseURL = providerInstance4.getCustomBaseURL();
                            if (customBaseURL != null) {
                                lowerCase = customBaseURL.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "api.openai.com", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "chatgpt.com", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "openrouter.ai", false, 2, (Object) null)) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (z22) {
                                    i = 0;
                                } else {
                                    i = 1;
                                }
                            } else {
                                i = 0;
                            }
                            i2 = i;
                            if (str7 != null) {
                                effectiveBaseURL = providerInstance4.getEffectiveBaseURL();
                                strProviderTag = NetworkRuntime.INSTANCE.providerTag(providerInstance4.getId());
                                try {
                                    try {
                                        try {
                                            switch (WhenMappings.$EnumSwitchMapping$0[providerInstance4.getProviderType().ordinal()]) {
                                                case 1:
                                                    z8 = z5 ? 1 : 0;
                                                    str13 = ModelReconciler.TAG;
                                                    providerRepository7 = providerRepository5;
                                                    str = str;
                                                    providerRepository = null;
                                                    r17 = 1;
                                                    z7 = true;
                                                    r17 = 1;
                                                    r17 = 1;
                                                    try {
                                                        AnthropicModelsApi anthropicModelsApi = AnthropicModelsApi.INSTANCE;
                                                        if (providerInstance4.getCredentialType() == ProviderCredential.oauth) {
                                                            z9 = true;
                                                        } else {
                                                            z9 = false;
                                                        }
                                                        String customUserAgent = providerInstance4.getCustomUserAgent();
                                                        c15302.L$0 = providerRepository7;
                                                        c15302.L$1 = providerInstance4;
                                                        c15302.L$2 = function4;
                                                        try {
                                                            c15302.L$3 = null;
                                                            try {
                                                                c15302.Z$0 = z8;
                                                                try {
                                                                    c15302.I$0 = i2;
                                                                    c15302.label = 4;
                                                                    str2 = null;
                                                                    providerRepository8 = providerRepository7;
                                                                    objFetchModels = anthropicModelsApi.fetchModels(str7, (24 & 2) != 0 ? null : effectiveBaseURL, (24 & 4) != 0 ? false : z9, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? false : false, (24 & 32) != 0 ? null : customUserAgent, (24 & 64) != 0 ? null : strProviderTag, c15302);
                                                                    if (objFetchModels == coroutine_suspended) {
                                                                        return coroutine_suspended;
                                                                    }
                                                                    function5 = function4;
                                                                    providerInstance6 = providerInstance4;
                                                                    i3 = i2;
                                                                    z10 = z8 ? 1 : 0;
                                                                    try {
                                                                        listEmptyList = (List) objFetchModels;
                                                                        i2 = i3;
                                                                        z5 = z10 ? 1 : 0;
                                                                        function4 = function5;
                                                                        providerInstance4 = providerInstance6;
                                                                        providerRepository5 = providerRepository8;
                                                                        str8 = str13;
                                                                        r2 = z5;
                                                                        r13 = providerRepository5;
                                                                        r16 = providerInstance4;
                                                                        r19 = z7;
                                                                    } catch (Exception e3) {
                                                                        e = e3;
                                                                        obj2 = providerRepository8;
                                                                        r5 = z10;
                                                                        obj3 = providerInstance6;
                                                                        r17 = z7;
                                                                        JobKt.ensureActive(c15302.get$context());
                                                                        str8 = str13;
                                                                        Log.e(str8, "refreshModels fetch error: " + e.getMessage(), e);
                                                                        message = e.getMessage();
                                                                        if (message == null) {
                                                                            message = e.getClass().getSimpleName();
                                                                        } else {
                                                                            if (StringsKt.isBlank(message)) {
                                                                                providerRepository20 = providerRepository;
                                                                            } else {
                                                                                providerRepository20 = r17 == true ? 1 : 0;
                                                                            }
                                                                            if (providerRepository20 == null) {
                                                                                message = str2;
                                                                            }
                                                                            if (message == null) {
                                                                                message = e.getClass().getSimpleName();
                                                                            }
                                                                        }
                                                                        Intrinsics.checkNotNull(message);
                                                                        function5.invoke(message);
                                                                        listEmptyList = CollectionsKt.emptyList();
                                                                        r13 = obj2;
                                                                        i2 = i3;
                                                                        r2 = r5;
                                                                        function4 = function5;
                                                                        r16 = obj3;
                                                                        r19 = r17;
                                                                    }
                                                                    Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                                                    str9 = str;
                                                                    Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                                                        @Override // kotlin.jvm.functions.Function1
                                                                        public final Object invoke(Object obj6) {
                                                                            return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                                                        }
                                                                    }, 31, null));
                                                                    if (!listEmptyList.isEmpty()) {
                                                                        r13.replaceEntries(r16.getId(), listEmptyList);
                                                                        return ModelRefreshSource.VENDOR;
                                                                    }
                                                                    function4.invoke("the provider returned no models");
                                                                    r1 = r2;
                                                                    r12 = r13;
                                                                    r15 = r16;
                                                                    r18 = r19;
                                                                } catch (Exception e4) {
                                                                    e = e4;
                                                                    str2 = null;
                                                                    function5 = function4;
                                                                    obj3 = providerInstance4;
                                                                    i3 = i2;
                                                                    r5 = z8 ? 1 : 0;
                                                                    obj2 = providerRepository7;
                                                                }
                                                            } catch (Exception e5) {
                                                                e = e5;
                                                                str2 = null;
                                                                function5 = function4;
                                                                obj3 = providerInstance4;
                                                                i3 = i2;
                                                                r5 = z8 ? 1 : 0;
                                                                obj2 = providerRepository7;
                                                            }
                                                        } catch (Exception e6) {
                                                            e = e6;
                                                            str2 = null;
                                                            function5 = function4;
                                                            obj3 = providerInstance4;
                                                            i3 = i2;
                                                            r5 = z8 ? 1 : 0;
                                                            obj2 = providerRepository7;
                                                        }
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        str2 = null;
                                                    }
                                                    break;
                                                case 2:
                                                    z11 = z5 ? 1 : 0;
                                                    str13 = ModelReconciler.TAG;
                                                    providerRepository9 = providerRepository5;
                                                    str = str;
                                                    providerRepository = null;
                                                    r17 = 1;
                                                    z7 = true;
                                                    r17 = 1;
                                                    r17 = 1;
                                                    r17 = 1;
                                                    try {
                                                        GeminiModelsApi geminiModelsApi = GeminiModelsApi.INSTANCE;
                                                        c15302.L$0 = providerRepository9;
                                                        c15302.L$1 = providerInstance4;
                                                        c15302.L$2 = function4;
                                                        c15302.L$3 = null;
                                                        try {
                                                            c15302.Z$0 = z11;
                                                            try {
                                                                c15302.I$0 = i2;
                                                                c15302.label = 5;
                                                                try {
                                                                    objFetchModels2 = geminiModelsApi.fetchModels(str7, (30 & 2) != 0 ? false : false, (30 & 4) != 0 ? false : false, (30 & 8) != 0 ? null : null, (30 & 16) != 0 ? false : false, (30 & 32) != 0 ? null : strProviderTag, c15302);
                                                                    if (objFetchModels2 == coroutine_suspended) {
                                                                        return coroutine_suspended;
                                                                    }
                                                                    function6 = function4;
                                                                    providerInstance7 = providerInstance4;
                                                                    i5 = i2;
                                                                    z12 = z11 ? 1 : 0;
                                                                    providerRepository15 = providerRepository9;
                                                                    listEmptyList = (List) objFetchModels2;
                                                                    providerRepository5 = providerRepository15;
                                                                    i2 = i5;
                                                                    z5 = z12;
                                                                    function4 = function6;
                                                                    providerInstance4 = providerInstance7;
                                                                    str8 = str13;
                                                                    r2 = z5;
                                                                    r13 = providerRepository5;
                                                                    r16 = providerInstance4;
                                                                    r19 = z7;
                                                                    Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                                                    str9 = str;
                                                                    Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                                                        @Override // kotlin.jvm.functions.Function1
                                                                        public final Object invoke(Object obj6) {
                                                                            return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                                                        }
                                                                    }, 31, null));
                                                                    if (!listEmptyList.isEmpty()) {
                                                                        r13.replaceEntries(r16.getId(), listEmptyList);
                                                                        return ModelRefreshSource.VENDOR;
                                                                    }
                                                                    function4.invoke("the provider returned no models");
                                                                    r1 = r2;
                                                                    r12 = r13;
                                                                    r15 = r16;
                                                                    r18 = r19;
                                                                } catch (Exception e8) {
                                                                    e = e8;
                                                                    function5 = function4;
                                                                    obj3 = providerInstance4;
                                                                    i3 = i2;
                                                                    r5 = z11 ? 1 : 0;
                                                                    str2 = null;
                                                                    obj2 = providerRepository9;
                                                                    JobKt.ensureActive(c15302.get$context());
                                                                    str8 = str13;
                                                                    Log.e(str8, "refreshModels fetch error: " + e.getMessage(), e);
                                                                    message = e.getMessage();
                                                                    if (message == null) {
                                                                        message = e.getClass().getSimpleName();
                                                                    } else {
                                                                        if (StringsKt.isBlank(message)) {
                                                                            providerRepository20 = r17 == true ? 1 : 0;
                                                                        } else {
                                                                            providerRepository20 = providerRepository;
                                                                        }
                                                                        if (providerRepository20 == null) {
                                                                            message = str2;
                                                                        }
                                                                        if (message == null) {
                                                                            message = e.getClass().getSimpleName();
                                                                        }
                                                                    }
                                                                    Intrinsics.checkNotNull(message);
                                                                    function5.invoke(message);
                                                                    listEmptyList = CollectionsKt.emptyList();
                                                                    r13 = obj2;
                                                                    i2 = i3;
                                                                    r2 = r5;
                                                                    function4 = function5;
                                                                    r16 = obj3;
                                                                    r19 = r17;
                                                                }
                                                            } catch (Exception e9) {
                                                                e = e9;
                                                                function5 = function4;
                                                                obj3 = providerInstance4;
                                                                i3 = i2;
                                                                r5 = z11 ? 1 : 0;
                                                                str2 = null;
                                                                obj2 = providerRepository9;
                                                            }
                                                        } catch (Exception e10) {
                                                            e = e10;
                                                            function5 = function4;
                                                            obj3 = providerInstance4;
                                                            i3 = i2;
                                                            r5 = z11 ? 1 : 0;
                                                            str2 = null;
                                                            obj2 = providerRepository9;
                                                        }
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        function5 = function4;
                                                        obj3 = providerInstance4;
                                                        i3 = i2;
                                                        r5 = z11 ? 1 : 0;
                                                        str2 = null;
                                                        obj2 = providerRepository9;
                                                    }
                                                    break;
                                                case 3:
                                                case 4:
                                                    str13 = ModelReconciler.TAG;
                                                    str = str;
                                                    providerRepository = null;
                                                    r17 = 1;
                                                    z7 = true;
                                                    r17 = 1;
                                                    r17 = 1;
                                                    z13 = z5 ? 1 : 0;
                                                    providerRepository10 = providerRepository5;
                                                    try {
                                                        OpenAIModelsApi openAIModelsApi = OpenAIModelsApi.INSTANCE;
                                                        String customUserAgent2 = providerInstance4.getCustomUserAgent();
                                                        c15302.L$0 = providerRepository10;
                                                        c15302.L$1 = providerInstance4;
                                                        c15302.L$2 = function4;
                                                        c15302.L$3 = null;
                                                        c15302.Z$0 = z13;
                                                        try {
                                                            c15302.I$0 = i2;
                                                            c15302.label = 6;
                                                            try {
                                                                objFetchModelsDetailed2 = openAIModelsApi.fetchModelsDetailed(str7, (12 & 2) != 0 ? null : effectiveBaseURL, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? false : false, (12 & 16) != 0 ? null : customUserAgent2, (12 & 32) != 0 ? null : strProviderTag, c15302);
                                                                if (objFetchModelsDetailed2 == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                                function7 = function4;
                                                                providerInstance8 = providerInstance4;
                                                                i6 = i2;
                                                                z14 = z13 ? 1 : 0;
                                                                providerRepository16 = providerRepository10;
                                                                error = ((OpenAIModelsApi.FetchResult) objFetchModelsDetailed2).getError();
                                                                if (error != null) {
                                                                    function7.invoke(error);
                                                                    Unit unit = Unit.INSTANCE;
                                                                }
                                                                listEmptyList = ((OpenAIModelsApi.FetchResult) objFetchModelsDetailed2).getModels();
                                                                providerRepository5 = providerRepository16;
                                                                i2 = i6;
                                                                z5 = z14;
                                                                function4 = function7;
                                                                providerInstance4 = providerInstance8;
                                                                str8 = str13;
                                                                r2 = z5;
                                                                r13 = providerRepository5;
                                                                r16 = providerInstance4;
                                                                r19 = z7;
                                                                Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                                                str9 = str;
                                                                Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                                                    @Override // kotlin.jvm.functions.Function1
                                                                    public final Object invoke(Object obj6) {
                                                                        return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                                                    }
                                                                }, 31, null));
                                                                if (!listEmptyList.isEmpty()) {
                                                                    r13.replaceEntries(r16.getId(), listEmptyList);
                                                                    return ModelRefreshSource.VENDOR;
                                                                }
                                                                function4.invoke("the provider returned no models");
                                                                r1 = r2;
                                                                r12 = r13;
                                                                r15 = r16;
                                                                r18 = r19;
                                                            } catch (Exception e12) {
                                                                e = e12;
                                                                function5 = function4;
                                                                obj3 = providerInstance4;
                                                                i3 = i2;
                                                                r5 = z13 ? 1 : 0;
                                                                str2 = null;
                                                                obj2 = providerRepository10;
                                                                JobKt.ensureActive(c15302.get$context());
                                                                str8 = str13;
                                                                Log.e(str8, "refreshModels fetch error: " + e.getMessage(), e);
                                                                message = e.getMessage();
                                                                if (message == null) {
                                                                    message = e.getClass().getSimpleName();
                                                                } else {
                                                                    if (StringsKt.isBlank(message)) {
                                                                        providerRepository20 = r17 == true ? 1 : 0;
                                                                    } else {
                                                                        providerRepository20 = providerRepository;
                                                                    }
                                                                    if (providerRepository20 == null) {
                                                                        message = str2;
                                                                    }
                                                                    if (message == null) {
                                                                        message = e.getClass().getSimpleName();
                                                                    }
                                                                }
                                                                Intrinsics.checkNotNull(message);
                                                                function5.invoke(message);
                                                                listEmptyList = CollectionsKt.emptyList();
                                                                r13 = obj2;
                                                                i2 = i3;
                                                                r2 = r5;
                                                                function4 = function5;
                                                                r16 = obj3;
                                                                r19 = r17;
                                                            }
                                                        } catch (Exception e13) {
                                                            e = e13;
                                                            function5 = function4;
                                                            obj3 = providerInstance4;
                                                            i3 = i2;
                                                            r5 = z13 ? 1 : 0;
                                                            str2 = null;
                                                            obj2 = providerRepository10;
                                                        }
                                                    } catch (Exception e14) {
                                                        e = e14;
                                                        function5 = function4;
                                                        obj3 = providerInstance4;
                                                        i3 = i2;
                                                        r5 = z13 ? 1 : 0;
                                                        str2 = null;
                                                        obj2 = providerRepository10;
                                                    }
                                                    break;
                                                case 5:
                                                    z15 = z5 ? 1 : 0;
                                                    function8 = function4;
                                                    str13 = ModelReconciler.TAG;
                                                    providerRepository11 = providerRepository5;
                                                    str = str;
                                                    providerRepository = null;
                                                    r17 = 1;
                                                    z7 = true;
                                                    r17 = 1;
                                                    r17 = 1;
                                                    r17 = 1;
                                                    r17 = 1;
                                                    try {
                                                        OpenRouterModelsApi openRouterModelsApi = OpenRouterModelsApi.INSTANCE;
                                                        c15302.L$0 = providerRepository11;
                                                        c15302.L$1 = providerInstance4;
                                                        try {
                                                            c15302.L$2 = function8;
                                                            str10 = null;
                                                            try {
                                                                c15302.L$3 = null;
                                                                try {
                                                                    c15302.Z$0 = z15;
                                                                    try {
                                                                        c15302.I$0 = i2;
                                                                        c15302.label = 7;
                                                                        try {
                                                                            objFetchModels3 = openRouterModelsApi.fetchModels(str7, (6 & 2) != 0 ? null : null, (6 & 4) != 0 ? false : false, (6 & 8) != 0 ? null : strProviderTag, c15302);
                                                                            if (objFetchModels3 == coroutine_suspended) {
                                                                                return coroutine_suspended;
                                                                            }
                                                                            function5 = function8;
                                                                            z16 = z15 ? 1 : 0;
                                                                            providerInstance9 = providerInstance4;
                                                                            i3 = i2;
                                                                            providerRepository17 = providerRepository11;
                                                                            try {
                                                                                listEmptyList = (List) objFetchModels3;
                                                                                providerRepository5 = providerRepository17;
                                                                                i2 = i3;
                                                                                z5 = z16 ? 1 : 0;
                                                                                function4 = function5;
                                                                                providerInstance4 = providerInstance9;
                                                                                str8 = str13;
                                                                                r2 = z5;
                                                                                r13 = providerRepository5;
                                                                                r16 = providerInstance4;
                                                                                r19 = z7;
                                                                            } catch (Exception e15) {
                                                                                e = e15;
                                                                                str2 = str10;
                                                                                obj2 = providerRepository17;
                                                                                r5 = z16;
                                                                                obj3 = providerInstance9;
                                                                                r17 = z7;
                                                                                JobKt.ensureActive(c15302.get$context());
                                                                                str8 = str13;
                                                                                Log.e(str8, "refreshModels fetch error: " + e.getMessage(), e);
                                                                                message = e.getMessage();
                                                                                if (message == null) {
                                                                                    message = e.getClass().getSimpleName();
                                                                                } else {
                                                                                    if (StringsKt.isBlank(message)) {
                                                                                        providerRepository20 = r17 == true ? 1 : 0;
                                                                                    } else {
                                                                                        providerRepository20 = providerRepository;
                                                                                    }
                                                                                    if (providerRepository20 == null) {
                                                                                        message = str2;
                                                                                    }
                                                                                    if (message == null) {
                                                                                        message = e.getClass().getSimpleName();
                                                                                    }
                                                                                }
                                                                                Intrinsics.checkNotNull(message);
                                                                                function5.invoke(message);
                                                                                listEmptyList = CollectionsKt.emptyList();
                                                                                r13 = obj2;
                                                                                i2 = i3;
                                                                                r2 = r5;
                                                                                function4 = function5;
                                                                                r16 = obj3;
                                                                                r19 = r17;
                                                                            }
                                                                            Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                                                            str9 = str;
                                                                            Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                public final Object invoke(Object obj6) {
                                                                                    return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                                                                }
                                                                            }, 31, null));
                                                                            if (!listEmptyList.isEmpty()) {
                                                                                r13.replaceEntries(r16.getId(), listEmptyList);
                                                                                return ModelRefreshSource.VENDOR;
                                                                            }
                                                                            function4.invoke("the provider returned no models");
                                                                            r1 = r2;
                                                                            r12 = r13;
                                                                            r15 = r16;
                                                                            r18 = r19;
                                                                        } catch (Exception e16) {
                                                                            e = e16;
                                                                            function5 = function8;
                                                                            r5 = z15 ? 1 : 0;
                                                                            str2 = null;
                                                                            obj3 = providerInstance4;
                                                                            i3 = i2;
                                                                            obj2 = providerRepository11;
                                                                        }
                                                                    } catch (Exception e17) {
                                                                        e = e17;
                                                                        function5 = function8;
                                                                        r5 = z15 ? 1 : 0;
                                                                        str2 = null;
                                                                        obj3 = providerInstance4;
                                                                        i3 = i2;
                                                                        obj2 = providerRepository11;
                                                                    }
                                                                } catch (Exception e18) {
                                                                    e = e18;
                                                                    function5 = function8;
                                                                    r5 = z15 ? 1 : 0;
                                                                    str2 = null;
                                                                    obj3 = providerInstance4;
                                                                    i3 = i2;
                                                                    obj2 = providerRepository11;
                                                                }
                                                            } catch (Exception e19) {
                                                                e = e19;
                                                                function5 = function8;
                                                                r5 = z15 ? 1 : 0;
                                                                str2 = str10;
                                                                obj3 = providerInstance4;
                                                                i3 = i2;
                                                                obj2 = providerRepository11;
                                                            }
                                                        } catch (Exception e20) {
                                                            e = e20;
                                                            str10 = null;
                                                        }
                                                    } catch (Exception e21) {
                                                        e = e21;
                                                        function5 = function8;
                                                        r5 = z15 ? 1 : 0;
                                                        str2 = null;
                                                        obj3 = providerInstance4;
                                                        i3 = i2;
                                                        obj2 = providerRepository11;
                                                    }
                                                    break;
                                                case 6:
                                                    z17 = z5 ? 1 : 0;
                                                    str13 = ModelReconciler.TAG;
                                                    providerRepository12 = providerRepository5;
                                                    str = str;
                                                    providerRepository = null;
                                                    r17 = 1;
                                                    z7 = true;
                                                    r17 = 1;
                                                    r17 = 1;
                                                    r17 = 1;
                                                    try {
                                                        OpenAIModelsApi openAIModelsApi2 = OpenAIModelsApi.INSTANCE;
                                                        if (effectiveBaseURL == null) {
                                                            str11 = XaiAuth.API_BASE;
                                                        } else {
                                                            str11 = effectiveBaseURL;
                                                        }
                                                        String customUserAgent3 = providerInstance4.getCustomUserAgent();
                                                        c15302.L$0 = providerRepository12;
                                                        c15302.L$1 = providerInstance4;
                                                        c15302.L$2 = function4;
                                                        c15302.L$3 = null;
                                                        try {
                                                            c15302.Z$0 = z17;
                                                            try {
                                                                c15302.I$0 = i2;
                                                                c15302.label = 8;
                                                                function9 = function4;
                                                                i7 = 10;
                                                                try {
                                                                    objFetchModels4 = openAIModelsApi2.fetchModels(str7, (12 & 2) != 0 ? null : str11, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? false : false, (12 & 16) != 0 ? null : customUserAgent3, (12 & 32) != 0 ? null : strProviderTag, c15302);
                                                                    if (objFetchModels4 == coroutine_suspended) {
                                                                        return coroutine_suspended;
                                                                    }
                                                                    providerInstance10 = providerInstance4;
                                                                    function10 = function9;
                                                                    i8 = i2;
                                                                    z18 = z17 ? 1 : 0;
                                                                    providerRepository18 = providerRepository12;
                                                                    Iterable<LLMModel> iterable = (Iterable) objFetchModels4;
                                                                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, i7));
                                                                    for (LLMModel lLMModel : iterable) {
                                                                        arrayList.add(lLMModel.copy((13221 & 1) != 0 ? lLMModel.id : null, (13221 & 2) != 0 ? lLMModel.displayName : null, (13221 & 4) != 0 ? lLMModel.provider : "xAI", (13221 & 8) != 0 ? lLMModel.contextWindow : null, (13221 & 16) != 0 ? lLMModel.maxOutputTokens : null, (13221 & 32) != 0 ? lLMModel.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? lLMModel.supportsReasoning : null, (13221 & 128) != 0 ? lLMModel.interleavedReasoningField : null, (13221 & 256) != 0 ? lLMModel.reasoningEffortValues : null, (13221 & 512) != 0 ? lLMModel.declaresNoEffortTiers : null, (13221 & 1024) != 0 ? lLMModel.inputModalities : null, (13221 & 2048) != 0 ? lLMModel.outputModalities : null, (13221 & 4096) != 0 ? lLMModel.voiceRole : null, (13221 & 8192) != 0 ? lLMModel.serviceTiers : null));
                                                                    }
                                                                    arrayListFetchModelsOAuth = arrayList;
                                                                    if (arrayListFetchModelsOAuth.isEmpty()) {
                                                                        arrayListFetchModelsOAuth = XAIModelsApi.INSTANCE.fetchModelsOAuth();
                                                                    }
                                                                    listEmptyList = arrayListFetchModelsOAuth;
                                                                    providerRepository5 = providerRepository18;
                                                                    i2 = i8;
                                                                    z5 = z18;
                                                                    function4 = function10;
                                                                    providerInstance4 = providerInstance10;
                                                                    str8 = str13;
                                                                    r2 = z5;
                                                                    r13 = providerRepository5;
                                                                    r16 = providerInstance4;
                                                                    r19 = z7;
                                                                    Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                                                    str9 = str;
                                                                    Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                                                        @Override // kotlin.jvm.functions.Function1
                                                                        public final Object invoke(Object obj6) {
                                                                            return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                                                        }
                                                                    }, 31, null));
                                                                    if (!listEmptyList.isEmpty()) {
                                                                        r13.replaceEntries(r16.getId(), listEmptyList);
                                                                        return ModelRefreshSource.VENDOR;
                                                                    }
                                                                    function4.invoke("the provider returned no models");
                                                                    r1 = r2;
                                                                    r12 = r13;
                                                                    r15 = r16;
                                                                    r18 = r19;
                                                                } catch (Exception e22) {
                                                                    e = e22;
                                                                    obj3 = providerInstance4;
                                                                    function5 = function9;
                                                                    i3 = i2;
                                                                    r5 = z17 ? 1 : 0;
                                                                    str2 = null;
                                                                    obj2 = providerRepository12;
                                                                    JobKt.ensureActive(c15302.get$context());
                                                                    str8 = str13;
                                                                    Log.e(str8, "refreshModels fetch error: " + e.getMessage(), e);
                                                                    message = e.getMessage();
                                                                    if (message == null) {
                                                                        message = e.getClass().getSimpleName();
                                                                    } else {
                                                                        if (StringsKt.isBlank(message)) {
                                                                            providerRepository20 = r17 == true ? 1 : 0;
                                                                        } else {
                                                                            providerRepository20 = providerRepository;
                                                                        }
                                                                        if (providerRepository20 == null) {
                                                                            message = str2;
                                                                        }
                                                                        if (message == null) {
                                                                            message = e.getClass().getSimpleName();
                                                                        }
                                                                    }
                                                                    Intrinsics.checkNotNull(message);
                                                                    function5.invoke(message);
                                                                    listEmptyList = CollectionsKt.emptyList();
                                                                    r13 = obj2;
                                                                    i2 = i3;
                                                                    r2 = r5;
                                                                    function4 = function5;
                                                                    r16 = obj3;
                                                                    r19 = r17;
                                                                }
                                                            } catch (Exception e23) {
                                                                e = e23;
                                                                obj3 = providerInstance4;
                                                                function5 = function4;
                                                                i3 = i2;
                                                                r5 = z17 ? 1 : 0;
                                                                str2 = null;
                                                                obj2 = providerRepository12;
                                                            }
                                                        } catch (Exception e24) {
                                                            e = e24;
                                                            obj3 = providerInstance4;
                                                            function5 = function4;
                                                            i3 = i2;
                                                            r5 = z17 ? 1 : 0;
                                                            str2 = null;
                                                            obj2 = providerRepository12;
                                                        }
                                                    } catch (Exception e25) {
                                                        e = e25;
                                                        obj3 = providerInstance4;
                                                        function5 = function4;
                                                        i3 = i2;
                                                        r5 = z17 ? 1 : 0;
                                                        str2 = null;
                                                        obj2 = providerRepository12;
                                                    }
                                                    break;
                                                case 7:
                                                    providerRepository = null;
                                                    try {
                                                        OpenAIModelsApi openAIModelsApi3 = OpenAIModelsApi.INSTANCE;
                                                        if (effectiveBaseURL == null) {
                                                            str12 = "https://api.kimi.com/coding/v1";
                                                        } else {
                                                            str12 = effectiveBaseURL;
                                                        }
                                                        String customUserAgent4 = providerInstance4.getCustomUserAgent();
                                                        c15302.L$0 = providerRepository5;
                                                        c15302.L$1 = providerInstance4;
                                                        c15302.L$2 = function4;
                                                        c15302.L$3 = null;
                                                        c15302.Z$0 = z5;
                                                        c15302.I$0 = i2;
                                                        c15302.label = 9;
                                                        String str14 = str7;
                                                        str13 = ModelReconciler.TAG;
                                                        z19 = true;
                                                        z20 = z5 ? 1 : 0;
                                                        providerRepository13 = providerRepository5;
                                                        str = str;
                                                        try {
                                                            objFetchModels5 = openAIModelsApi3.fetchModels(str14, (12 & 2) != 0 ? null : str12, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? false : false, (12 & 16) != 0 ? null : customUserAgent4, (12 & 32) != 0 ? null : strProviderTag, c15302);
                                                            if (objFetchModels5 == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            function11 = function4;
                                                            providerInstance11 = providerInstance4;
                                                            z21 = z20 ? 1 : 0;
                                                            i9 = i2;
                                                            providerRepository19 = providerRepository13;
                                                            z7 = z19;
                                                            Iterable<LLMModel> iterable2 = (Iterable) objFetchModels5;
                                                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
                                                            for (LLMModel lLMModel2 : iterable2) {
                                                                arrayList2.add(lLMModel2.copy((13221 & 1) != 0 ? lLMModel2.id : null, (13221 & 2) != 0 ? lLMModel2.displayName : null, (13221 & 4) != 0 ? lLMModel2.provider : "Kimi", (13221 & 8) != 0 ? lLMModel2.contextWindow : null, (13221 & 16) != 0 ? lLMModel2.maxOutputTokens : null, (13221 & 32) != 0 ? lLMModel2.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? lLMModel2.supportsReasoning : null, (13221 & 128) != 0 ? lLMModel2.interleavedReasoningField : null, (13221 & 256) != 0 ? lLMModel2.reasoningEffortValues : null, (13221 & 512) != 0 ? lLMModel2.declaresNoEffortTiers : null, (13221 & 1024) != 0 ? lLMModel2.inputModalities : null, (13221 & 2048) != 0 ? lLMModel2.outputModalities : null, (13221 & 4096) != 0 ? lLMModel2.voiceRole : null, (13221 & 8192) != 0 ? lLMModel2.serviceTiers : null));
                                                            }
                                                            listEmptyList = arrayList2;
                                                            providerRepository5 = providerRepository19;
                                                            i2 = i9;
                                                            z5 = z21;
                                                            function4 = function11;
                                                            providerInstance4 = providerInstance11;
                                                            str8 = str13;
                                                            r2 = z5;
                                                            r13 = providerRepository5;
                                                            r16 = providerInstance4;
                                                            r19 = z7;
                                                            Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                                            str9 = str;
                                                            Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj6) {
                                                                    return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                                                }
                                                            }, 31, null));
                                                            if (!listEmptyList.isEmpty()) {
                                                                r13.replaceEntries(r16.getId(), listEmptyList);
                                                                return ModelRefreshSource.VENDOR;
                                                            }
                                                            function4.invoke("the provider returned no models");
                                                            r1 = r2;
                                                            r12 = r13;
                                                            r15 = r16;
                                                            r18 = r19;
                                                        } catch (Exception e26) {
                                                            e = e26;
                                                            function5 = function4;
                                                            obj3 = providerInstance4;
                                                            r5 = z20 ? 1 : 0;
                                                            i3 = i2;
                                                            str2 = null;
                                                            obj2 = providerRepository13;
                                                            r17 = z19;
                                                            JobKt.ensureActive(c15302.get$context());
                                                            str8 = str13;
                                                            Log.e(str8, "refreshModels fetch error: " + e.getMessage(), e);
                                                            message = e.getMessage();
                                                            if (message == null) {
                                                                message = e.getClass().getSimpleName();
                                                            } else {
                                                                if (StringsKt.isBlank(message)) {
                                                                    providerRepository20 = r17 == true ? 1 : 0;
                                                                } else {
                                                                    providerRepository20 = providerRepository;
                                                                }
                                                                if (providerRepository20 == null) {
                                                                    message = str2;
                                                                }
                                                                if (message == null) {
                                                                    message = e.getClass().getSimpleName();
                                                                }
                                                            }
                                                            Intrinsics.checkNotNull(message);
                                                            function5.invoke(message);
                                                            listEmptyList = CollectionsKt.emptyList();
                                                            r13 = obj2;
                                                            i2 = i3;
                                                            r2 = r5;
                                                            function4 = function5;
                                                            r16 = obj3;
                                                            r19 = r17;
                                                        }
                                                    } catch (Exception e27) {
                                                        e = e27;
                                                        str13 = ModelReconciler.TAG;
                                                        r17 = 1;
                                                        str = str;
                                                        boolean z25 = z5 ? 1 : 0;
                                                        obj2 = providerRepository5;
                                                        function5 = function4;
                                                        obj3 = providerInstance4;
                                                        r5 = z25 ? 1 : 0;
                                                        i3 = i2;
                                                        str2 = null;
                                                    }
                                                    break;
                                                case 8:
                                                    try {
                                                        if (providerRepository5.context == null) {
                                                            CopilotOAuthManager copilotOAuthManager2 = new CopilotOAuthManager(providerRepository5.context, providerInstance4.getId());
                                                            c15302.L$0 = providerRepository5;
                                                            c15302.L$1 = providerInstance4;
                                                            c15302.L$2 = function4;
                                                            c15302.L$3 = null;
                                                            c15302.Z$0 = z5;
                                                            c15302.I$0 = i2;
                                                            c15302.label = 10;
                                                            objFetchModelsDetailed = copilotOAuthManager2.fetchModelsDetailed(c15302);
                                                            if (objFetchModelsDetailed == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            z6 = z5 ? 1 : 0;
                                                            function5 = function4;
                                                            i3 = i2;
                                                            providerInstance5 = providerInstance4;
                                                            providerRepository5 = providerRepository5;
                                                            try {
                                                                Iterable<CopilotDeviceFlow.CopilotModel> iterable3 = (Iterable) objFetchModelsDetailed;
                                                                arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable3, 10));
                                                                for (CopilotDeviceFlow.CopilotModel copilotModel : iterable3) {
                                                                    String id2 = copilotModel.getId();
                                                                    String displayName = copilotModel.getDisplayName();
                                                                    Integer contextWindow = copilotModel.getContextWindow();
                                                                    Integer maxOutputTokens = copilotModel.getMaxOutputTokens();
                                                                    Boolean supportsReasoning = copilotModel.getSupportsReasoning();
                                                                    List<String> reasoningEffortValues = copilotModel.getReasoningEffortValues();
                                                                    if (copilotModel.getSupportsVision()) {
                                                                        String[] strArr = new String[2];
                                                                        providerRepository = null;
                                                                        try {
                                                                            strArr[0] = "text";
                                                                            z23 = true;
                                                                            try {
                                                                                strArr[1] = Verifier.IMAGE;
                                                                                listListOf = CollectionsKt.listOf((Object[]) strArr);
                                                                            } catch (Exception e28) {
                                                                                e = e28;
                                                                                str13 = ModelReconciler.TAG;
                                                                                obj2 = providerRepository5;
                                                                                r17 = z23;
                                                                                str = str;
                                                                                str2 = null;
                                                                                r5 = z6;
                                                                                obj3 = providerInstance5;
                                                                            }
                                                                        } catch (Exception e29) {
                                                                            e = e29;
                                                                            str13 = ModelReconciler.TAG;
                                                                            obj2 = providerRepository5;
                                                                            r17 = 1;
                                                                            str = str;
                                                                            str2 = null;
                                                                            r5 = z6;
                                                                            obj3 = providerInstance5;
                                                                        }
                                                                    } else {
                                                                        listListOf = CollectionsKt.listOf("text");
                                                                    }
                                                                    arrayList3.add(new LLMModel(id2, displayName, "GitHub Copilot", contextWindow, maxOutputTokens, (Boolean) null, supportsReasoning, (String) null, reasoningEffortValues, (Boolean) null, listListOf, (List) null, (String) null, (List) null, 15008, (DefaultConstructorMarker) null));
                                                                }
                                                                providerRepository = null;
                                                                z23 = true;
                                                                listEmptyList = arrayList3;
                                                                i2 = i3;
                                                                z5 = z6 ? 1 : 0;
                                                                function4 = function5;
                                                                str13 = ModelReconciler.TAG;
                                                                providerInstance4 = providerInstance5;
                                                                z7 = true;
                                                                str = str;
                                                                str8 = str13;
                                                                r2 = z5;
                                                                r13 = providerRepository5;
                                                                r16 = providerInstance4;
                                                                r19 = z7;
                                                            } catch (Exception e30) {
                                                                e = e30;
                                                                providerRepository = null;
                                                                str13 = ModelReconciler.TAG;
                                                                obj2 = providerRepository5;
                                                                r17 = 1;
                                                                str = str;
                                                                str2 = null;
                                                                r5 = z6;
                                                                obj3 = providerInstance5;
                                                            }
                                                            Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                                            str9 = str;
                                                            Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj6) {
                                                                    return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                                                }
                                                            }, 31, null));
                                                            if (!listEmptyList.isEmpty()) {
                                                                r13.replaceEntries(r16.getId(), listEmptyList);
                                                                return ModelRefreshSource.VENDOR;
                                                            }
                                                            function4.invoke("the provider returned no models");
                                                            r1 = r2;
                                                            r12 = r13;
                                                            r15 = r16;
                                                            r18 = r19;
                                                        } else {
                                                            listEmptyList = CollectionsKt.emptyList();
                                                            providerRepository = null;
                                                            z7 = true;
                                                            str8 = str13;
                                                            r2 = z5;
                                                            r13 = providerRepository5;
                                                            r16 = providerInstance4;
                                                            r19 = z7;
                                                            Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                                            str9 = str;
                                                            Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj6) {
                                                                    return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                                                }
                                                            }, 31, null));
                                                            if (!listEmptyList.isEmpty()) {
                                                                r13.replaceEntries(r16.getId(), listEmptyList);
                                                                return ModelRefreshSource.VENDOR;
                                                            }
                                                            function4.invoke("the provider returned no models");
                                                            r1 = r2;
                                                            r12 = r13;
                                                            r15 = r16;
                                                            r18 = r19;
                                                        }
                                                    } catch (Exception e31) {
                                                        e = e31;
                                                        providerRepository = null;
                                                        r5 = z5 ? 1 : 0;
                                                        function5 = function4;
                                                        str13 = ModelReconciler.TAG;
                                                        i3 = i2;
                                                        obj2 = providerRepository5;
                                                        obj3 = providerInstance4;
                                                        r17 = 1;
                                                        str = str;
                                                        str2 = null;
                                                    }
                                                    JobKt.ensureActive(c15302.get$context());
                                                    str8 = str13;
                                                    Log.e(str8, "refreshModels fetch error: " + e.getMessage(), e);
                                                    message = e.getMessage();
                                                    if (message == null) {
                                                        message = e.getClass().getSimpleName();
                                                    } else {
                                                        if (StringsKt.isBlank(message)) {
                                                            providerRepository20 = r17 == true ? 1 : 0;
                                                        } else {
                                                            providerRepository20 = providerRepository;
                                                        }
                                                        if (providerRepository20 == null) {
                                                            message = str2;
                                                        }
                                                        if (message == null) {
                                                            message = e.getClass().getSimpleName();
                                                        }
                                                    }
                                                    Intrinsics.checkNotNull(message);
                                                    function5.invoke(message);
                                                    listEmptyList = CollectionsKt.emptyList();
                                                    r13 = obj2;
                                                    i2 = i3;
                                                    r2 = r5;
                                                    function4 = function5;
                                                    r16 = obj3;
                                                    r19 = r17;
                                                    Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                                    str9 = str;
                                                    Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj6) {
                                                            return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                                        }
                                                    }, 31, null));
                                                    if (!listEmptyList.isEmpty()) {
                                                        r13.replaceEntries(r16.getId(), listEmptyList);
                                                        return ModelRefreshSource.VENDOR;
                                                    }
                                                    function4.invoke("the provider returned no models");
                                                    r1 = r2;
                                                    r12 = r13;
                                                    r15 = r16;
                                                    r18 = r19;
                                                    break;
                                                    break;
                                                case 9:
                                                case 10:
                                                    listEmptyList = CollectionsKt.emptyList();
                                                    providerRepository = null;
                                                    z7 = true;
                                                    str8 = str13;
                                                    r2 = z5;
                                                    r13 = providerRepository5;
                                                    r16 = providerInstance4;
                                                    r19 = z7;
                                                    Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                                    str9 = str;
                                                    Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj6) {
                                                            return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                                        }
                                                    }, 31, null));
                                                    if (!listEmptyList.isEmpty()) {
                                                        r13.replaceEntries(r16.getId(), listEmptyList);
                                                        return ModelRefreshSource.VENDOR;
                                                    }
                                                    function4.invoke("the provider returned no models");
                                                    r1 = r2;
                                                    r12 = r13;
                                                    r15 = r16;
                                                    r18 = r19;
                                                    break;
                                                    break;
                                                default:
                                                    boolean z26 = z5 ? 1 : 0;
                                                    throw new NoWhenBranchMatchedException();
                                            }
                                        } catch (Exception e32) {
                                            e = e32;
                                            r5 = z5 ? 1 : 0;
                                            function5 = function4;
                                            str13 = ModelReconciler.TAG;
                                            i3 = i2;
                                            obj2 = providerRepository5;
                                            obj3 = providerInstance4;
                                            str = str;
                                            providerRepository = null;
                                            r17 = 1;
                                            str2 = null;
                                        }
                                    } catch (Exception e33) {
                                        e = e33;
                                        function5 = function4;
                                        obj3 = providerInstance4;
                                        obj2 = obj4;
                                        i3 = i4;
                                        r5 = str;
                                        r17 = providerRepository22;
                                    }
                                } catch (Exception e34) {
                                    e = e34;
                                    str13 = ModelReconciler.TAG;
                                    str = str;
                                    providerRepository = null;
                                    r17 = 1;
                                    str2 = null;
                                    boolean z27 = z5 ? 1 : 0;
                                    function5 = function4;
                                    obj3 = providerInstance4;
                                    obj2 = providerRepository5;
                                    i3 = i2;
                                    r5 = z27 ? 1 : 0;
                                }
                            } else {
                                str8 = ModelReconciler.TAG;
                                str9 = str;
                                providerRepository = null;
                                r18 = 1;
                                boolean z28 = z5 ? 1 : 0;
                                function4.invoke("no API key for this provider");
                                r1 = z5;
                                r12 = providerRepository5;
                                r15 = providerInstance4;
                            }
                            String strModelsDevBaseURL = r12.modelsDevBaseURL(r15);
                            ?? r3 = ModelsDevApi.INSTANCE;
                            if (r1 != 0) {
                                r10 = r18;
                            } else {
                                r10 = providerRepository;
                            }
                            listFetchModels = r3.fetchModels(strModelsDevBaseURL, r10);
                            if (listFetchModels.isEmpty()) {
                                if (i2 != 0) {
                                    Log.i(str8, "Third-party endpoint, no models.dev match — preserving existing models for " + r15.getLabel());
                                }
                                return ModelRefreshSource.KEPT;
                            }
                            Log.i(str8, "models.dev fallback returned " + listFetchModels.size() + " models for " + r15.getLabel());
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP3(models.dev-fallback) id=" + r15.getId() + str9 + CollectionsKt.joinToString$default(listFetchModels, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$248((LLMModel) obj6);
                                }
                            }, 31, null));
                            r12.replaceEntries(r15.getId(), listFetchModels);
                            return ModelRefreshSource.MODELS_DEV;
                        case 1:
                            z2 = c15302.Z$0;
                            function12 = (Function1) c15302.L$2;
                            providerInstance12 = (ProviderInstance) c15302.L$1;
                            providerRepository21 = (ProviderRepository) c15302.L$0;
                            ResultKt.throwOnFailure(obj5);
                            objValidAccessToken2 = obj5;
                            str3 = (String) objValidAccessToken2;
                            providerRepository2 = providerRepository21;
                            providerInstance2 = providerInstance12;
                            function2 = function12;
                            str4 = str3;
                            if (providerInstance2.getCredentialType() == ProviderCredential.oauth) {
                            }
                            providerRepository2 = providerRepository2;
                            z3 = z2;
                            str6 = str4;
                            function3 = function2;
                            providerInstance3 = providerInstance2;
                            providerRepository3 = providerRepository2;
                            String id3 = providerInstance3.getId();
                            ProviderType providerType2 = providerInstance3.getProviderType();
                            ProviderCredential credentialType2 = providerInstance3.getCredentialType();
                            if (str6 != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (str6 != null) {
                                length = str6.length();
                            } else {
                                length = 0;
                            }
                            str = " models=";
                            Log.i(ModelReconciler.TAG, "refreshModels: id=" + id3 + " type=" + providerType2 + " credential=" + credentialType2 + " hasKey=" + z4 + " keyLen=" + length + " baseURL=" + providerInstance3.getEffectiveBaseURL());
                            if (providerInstance3.getProviderType() == ProviderType.openAI) {
                                break;
                            }
                            z5 = z3;
                            str7 = str6;
                            function4 = function3;
                            providerInstance4 = providerInstance3;
                            providerRepository5 = providerRepository3;
                            customBaseURL = providerInstance4.getCustomBaseURL();
                            if (customBaseURL != null) {
                                lowerCase = customBaseURL.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "api.openai.com", false, 2, (Object) null)) {
                                    z22 = true;
                                } else {
                                    z22 = true;
                                }
                                if (z22) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                            } else {
                                i = 0;
                            }
                            i2 = i;
                            if (str7 != null) {
                                effectiveBaseURL = providerInstance4.getEffectiveBaseURL();
                                strProviderTag = NetworkRuntime.INSTANCE.providerTag(providerInstance4.getId());
                                switch (WhenMappings.$EnumSwitchMapping$0[providerInstance4.getProviderType().ordinal()]) {
                                    case 1:
                                        z8 = z5 ? 1 : 0;
                                        str13 = ModelReconciler.TAG;
                                        providerRepository7 = providerRepository5;
                                        str = str;
                                        providerRepository = null;
                                        r17 = 1;
                                        z7 = true;
                                        r17 = 1;
                                        r17 = 1;
                                        AnthropicModelsApi anthropicModelsApi2 = AnthropicModelsApi.INSTANCE;
                                        if (providerInstance4.getCredentialType() == ProviderCredential.oauth) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        String customUserAgent5 = providerInstance4.getCustomUserAgent();
                                        c15302.L$0 = providerRepository7;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function4;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z8;
                                        c15302.I$0 = i2;
                                        c15302.label = 4;
                                        str2 = null;
                                        providerRepository8 = providerRepository7;
                                        objFetchModels = anthropicModelsApi2.fetchModels(str7, (24 & 2) != 0 ? null : effectiveBaseURL, (24 & 4) != 0 ? false : z9, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? false : false, (24 & 32) != 0 ? null : customUserAgent5, (24 & 64) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModels == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        function5 = function4;
                                        providerInstance6 = providerInstance4;
                                        i3 = i2;
                                        z10 = z8 ? 1 : 0;
                                        listEmptyList = (List) objFetchModels;
                                        i2 = i3;
                                        z5 = z10 ? 1 : 0;
                                        function4 = function5;
                                        providerInstance4 = providerInstance6;
                                        providerRepository5 = providerRepository8;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 2:
                                        z11 = z5 ? 1 : 0;
                                        str13 = ModelReconciler.TAG;
                                        providerRepository9 = providerRepository5;
                                        str = str;
                                        providerRepository = null;
                                        r17 = 1;
                                        z7 = true;
                                        r17 = 1;
                                        r17 = 1;
                                        r17 = 1;
                                        GeminiModelsApi geminiModelsApi2 = GeminiModelsApi.INSTANCE;
                                        c15302.L$0 = providerRepository9;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function4;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z11;
                                        c15302.I$0 = i2;
                                        c15302.label = 5;
                                        objFetchModels2 = geminiModelsApi2.fetchModels(str7, (30 & 2) != 0 ? false : false, (30 & 4) != 0 ? false : false, (30 & 8) != 0 ? null : null, (30 & 16) != 0 ? false : false, (30 & 32) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModels2 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        function6 = function4;
                                        providerInstance7 = providerInstance4;
                                        i5 = i2;
                                        z12 = z11 ? 1 : 0;
                                        providerRepository15 = providerRepository9;
                                        listEmptyList = (List) objFetchModels2;
                                        providerRepository5 = providerRepository15;
                                        i2 = i5;
                                        z5 = z12;
                                        function4 = function6;
                                        providerInstance4 = providerInstance7;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 3:
                                    case 4:
                                        str13 = ModelReconciler.TAG;
                                        str = str;
                                        providerRepository = null;
                                        r17 = 1;
                                        z7 = true;
                                        r17 = 1;
                                        r17 = 1;
                                        z13 = z5 ? 1 : 0;
                                        providerRepository10 = providerRepository5;
                                        OpenAIModelsApi openAIModelsApi4 = OpenAIModelsApi.INSTANCE;
                                        String customUserAgent6 = providerInstance4.getCustomUserAgent();
                                        c15302.L$0 = providerRepository10;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function4;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z13;
                                        c15302.I$0 = i2;
                                        c15302.label = 6;
                                        objFetchModelsDetailed2 = openAIModelsApi4.fetchModelsDetailed(str7, (12 & 2) != 0 ? null : effectiveBaseURL, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? false : false, (12 & 16) != 0 ? null : customUserAgent6, (12 & 32) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModelsDetailed2 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        function7 = function4;
                                        providerInstance8 = providerInstance4;
                                        i6 = i2;
                                        z14 = z13 ? 1 : 0;
                                        providerRepository16 = providerRepository10;
                                        error = ((OpenAIModelsApi.FetchResult) objFetchModelsDetailed2).getError();
                                        if (error != null) {
                                            function7.invoke(error);
                                            Unit unit2 = Unit.INSTANCE;
                                        }
                                        listEmptyList = ((OpenAIModelsApi.FetchResult) objFetchModelsDetailed2).getModels();
                                        providerRepository5 = providerRepository16;
                                        i2 = i6;
                                        z5 = z14;
                                        function4 = function7;
                                        providerInstance4 = providerInstance8;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 5:
                                        z15 = z5 ? 1 : 0;
                                        function8 = function4;
                                        str13 = ModelReconciler.TAG;
                                        providerRepository11 = providerRepository5;
                                        str = str;
                                        providerRepository = null;
                                        r17 = 1;
                                        z7 = true;
                                        r17 = 1;
                                        r17 = 1;
                                        r17 = 1;
                                        r17 = 1;
                                        OpenRouterModelsApi openRouterModelsApi2 = OpenRouterModelsApi.INSTANCE;
                                        c15302.L$0 = providerRepository11;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function8;
                                        str10 = null;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z15;
                                        c15302.I$0 = i2;
                                        c15302.label = 7;
                                        objFetchModels3 = openRouterModelsApi2.fetchModels(str7, (6 & 2) != 0 ? null : null, (6 & 4) != 0 ? false : false, (6 & 8) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModels3 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        function5 = function8;
                                        z16 = z15 ? 1 : 0;
                                        providerInstance9 = providerInstance4;
                                        i3 = i2;
                                        providerRepository17 = providerRepository11;
                                        listEmptyList = (List) objFetchModels3;
                                        providerRepository5 = providerRepository17;
                                        i2 = i3;
                                        z5 = z16 ? 1 : 0;
                                        function4 = function5;
                                        providerInstance4 = providerInstance9;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 6:
                                        z17 = z5 ? 1 : 0;
                                        str13 = ModelReconciler.TAG;
                                        providerRepository12 = providerRepository5;
                                        str = str;
                                        providerRepository = null;
                                        r17 = 1;
                                        z7 = true;
                                        r17 = 1;
                                        r17 = 1;
                                        r17 = 1;
                                        OpenAIModelsApi openAIModelsApi5 = OpenAIModelsApi.INSTANCE;
                                        if (effectiveBaseURL == null) {
                                            str11 = XaiAuth.API_BASE;
                                        } else {
                                            str11 = effectiveBaseURL;
                                        }
                                        String customUserAgent7 = providerInstance4.getCustomUserAgent();
                                        c15302.L$0 = providerRepository12;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function4;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z17;
                                        c15302.I$0 = i2;
                                        c15302.label = 8;
                                        function9 = function4;
                                        i7 = 10;
                                        objFetchModels4 = openAIModelsApi5.fetchModels(str7, (12 & 2) != 0 ? null : str11, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? false : false, (12 & 16) != 0 ? null : customUserAgent7, (12 & 32) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModels4 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        providerInstance10 = providerInstance4;
                                        function10 = function9;
                                        i8 = i2;
                                        z18 = z17 ? 1 : 0;
                                        providerRepository18 = providerRepository12;
                                        Iterable<LLMModel> iterable4 = (Iterable) objFetchModels4;
                                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable4, i7));
                                        while (r8.hasNext()) {
                                            arrayList.add(lLMModel.copy((13221 & 1) != 0 ? lLMModel.id : null, (13221 & 2) != 0 ? lLMModel.displayName : null, (13221 & 4) != 0 ? lLMModel.provider : "xAI", (13221 & 8) != 0 ? lLMModel.contextWindow : null, (13221 & 16) != 0 ? lLMModel.maxOutputTokens : null, (13221 & 32) != 0 ? lLMModel.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? lLMModel.supportsReasoning : null, (13221 & 128) != 0 ? lLMModel.interleavedReasoningField : null, (13221 & 256) != 0 ? lLMModel.reasoningEffortValues : null, (13221 & 512) != 0 ? lLMModel.declaresNoEffortTiers : null, (13221 & 1024) != 0 ? lLMModel.inputModalities : null, (13221 & 2048) != 0 ? lLMModel.outputModalities : null, (13221 & 4096) != 0 ? lLMModel.voiceRole : null, (13221 & 8192) != 0 ? lLMModel.serviceTiers : null));
                                        }
                                        arrayListFetchModelsOAuth = arrayList;
                                        if (arrayListFetchModelsOAuth.isEmpty()) {
                                            arrayListFetchModelsOAuth = XAIModelsApi.INSTANCE.fetchModelsOAuth();
                                        }
                                        listEmptyList = arrayListFetchModelsOAuth;
                                        providerRepository5 = providerRepository18;
                                        i2 = i8;
                                        z5 = z18;
                                        function4 = function10;
                                        providerInstance4 = providerInstance10;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 7:
                                        providerRepository = null;
                                        OpenAIModelsApi openAIModelsApi6 = OpenAIModelsApi.INSTANCE;
                                        if (effectiveBaseURL == null) {
                                            str12 = "https://api.kimi.com/coding/v1";
                                        } else {
                                            str12 = effectiveBaseURL;
                                        }
                                        String customUserAgent8 = providerInstance4.getCustomUserAgent();
                                        c15302.L$0 = providerRepository5;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function4;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z5;
                                        c15302.I$0 = i2;
                                        c15302.label = 9;
                                        String str15 = str7;
                                        str13 = ModelReconciler.TAG;
                                        z19 = true;
                                        z20 = z5 ? 1 : 0;
                                        providerRepository13 = providerRepository5;
                                        str = str;
                                        objFetchModels5 = openAIModelsApi6.fetchModels(str15, (12 & 2) != 0 ? null : str12, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? false : false, (12 & 16) != 0 ? null : customUserAgent8, (12 & 32) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModels5 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        function11 = function4;
                                        providerInstance11 = providerInstance4;
                                        z21 = z20 ? 1 : 0;
                                        i9 = i2;
                                        providerRepository19 = providerRepository13;
                                        z7 = z19;
                                        Iterable<LLMModel> iterable5 = (Iterable) objFetchModels5;
                                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable5, 10));
                                        while (r8.hasNext()) {
                                            arrayList2.add(lLMModel2.copy((13221 & 1) != 0 ? lLMModel2.id : null, (13221 & 2) != 0 ? lLMModel2.displayName : null, (13221 & 4) != 0 ? lLMModel2.provider : "Kimi", (13221 & 8) != 0 ? lLMModel2.contextWindow : null, (13221 & 16) != 0 ? lLMModel2.maxOutputTokens : null, (13221 & 32) != 0 ? lLMModel2.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? lLMModel2.supportsReasoning : null, (13221 & 128) != 0 ? lLMModel2.interleavedReasoningField : null, (13221 & 256) != 0 ? lLMModel2.reasoningEffortValues : null, (13221 & 512) != 0 ? lLMModel2.declaresNoEffortTiers : null, (13221 & 1024) != 0 ? lLMModel2.inputModalities : null, (13221 & 2048) != 0 ? lLMModel2.outputModalities : null, (13221 & 4096) != 0 ? lLMModel2.voiceRole : null, (13221 & 8192) != 0 ? lLMModel2.serviceTiers : null));
                                        }
                                        listEmptyList = arrayList2;
                                        providerRepository5 = providerRepository19;
                                        i2 = i9;
                                        z5 = z21;
                                        function4 = function11;
                                        providerInstance4 = providerInstance11;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 8:
                                        if (providerRepository5.context == null) {
                                            CopilotOAuthManager copilotOAuthManager3 = new CopilotOAuthManager(providerRepository5.context, providerInstance4.getId());
                                            c15302.L$0 = providerRepository5;
                                            c15302.L$1 = providerInstance4;
                                            c15302.L$2 = function4;
                                            c15302.L$3 = null;
                                            c15302.Z$0 = z5;
                                            c15302.I$0 = i2;
                                            c15302.label = 10;
                                            objFetchModelsDetailed = copilotOAuthManager3.fetchModelsDetailed(c15302);
                                            if (objFetchModelsDetailed == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            z6 = z5 ? 1 : 0;
                                            function5 = function4;
                                            i3 = i2;
                                            providerInstance5 = providerInstance4;
                                            providerRepository5 = providerRepository5;
                                            Iterable<CopilotDeviceFlow.CopilotModel> iterable6 = (Iterable) objFetchModelsDetailed;
                                            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable6, 10));
                                            while (r7.hasNext()) {
                                                String id4 = copilotModel.getId();
                                                String displayName2 = copilotModel.getDisplayName();
                                                Integer contextWindow2 = copilotModel.getContextWindow();
                                                Integer maxOutputTokens2 = copilotModel.getMaxOutputTokens();
                                                Boolean supportsReasoning2 = copilotModel.getSupportsReasoning();
                                                List<String> reasoningEffortValues2 = copilotModel.getReasoningEffortValues();
                                                if (copilotModel.getSupportsVision()) {
                                                    String[] strArr2 = new String[2];
                                                    providerRepository = null;
                                                    strArr2[0] = "text";
                                                    z23 = true;
                                                    strArr2[1] = Verifier.IMAGE;
                                                    listListOf = CollectionsKt.listOf((Object[]) strArr2);
                                                } else {
                                                    listListOf = CollectionsKt.listOf("text");
                                                }
                                                arrayList3.add(new LLMModel(id4, displayName2, "GitHub Copilot", contextWindow2, maxOutputTokens2, (Boolean) null, supportsReasoning2, (String) null, reasoningEffortValues2, (Boolean) null, listListOf, (List) null, (String) null, (List) null, 15008, (DefaultConstructorMarker) null));
                                            }
                                            providerRepository = null;
                                            z23 = true;
                                            listEmptyList = arrayList3;
                                            i2 = i3;
                                            z5 = z6 ? 1 : 0;
                                            function4 = function5;
                                            str13 = ModelReconciler.TAG;
                                            providerInstance4 = providerInstance5;
                                            z7 = true;
                                            str = str;
                                            str8 = str13;
                                            r2 = z5;
                                            r13 = providerRepository5;
                                            r16 = providerInstance4;
                                            r19 = z7;
                                            Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                            str9 = str;
                                            Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj6) {
                                                    return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                                }
                                            }, 31, null));
                                            if (!listEmptyList.isEmpty()) {
                                                r13.replaceEntries(r16.getId(), listEmptyList);
                                                return ModelRefreshSource.VENDOR;
                                            }
                                            function4.invoke("the provider returned no models");
                                            r1 = r2;
                                            r12 = r13;
                                            r15 = r16;
                                            r18 = r19;
                                        } else {
                                            listEmptyList = CollectionsKt.emptyList();
                                            providerRepository = null;
                                            z7 = true;
                                            str8 = str13;
                                            r2 = z5;
                                            r13 = providerRepository5;
                                            r16 = providerInstance4;
                                            r19 = z7;
                                            Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                            str9 = str;
                                            Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj6) {
                                                    return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                                }
                                            }, 31, null));
                                            if (!listEmptyList.isEmpty()) {
                                                r13.replaceEntries(r16.getId(), listEmptyList);
                                                return ModelRefreshSource.VENDOR;
                                            }
                                            function4.invoke("the provider returned no models");
                                            r1 = r2;
                                            r12 = r13;
                                            r15 = r16;
                                            r18 = r19;
                                        }
                                        JobKt.ensureActive(c15302.get$context());
                                        str8 = str13;
                                        Log.e(str8, "refreshModels fetch error: " + e.getMessage(), e);
                                        message = e.getMessage();
                                        if (message == null) {
                                            message = e.getClass().getSimpleName();
                                        } else {
                                            if (StringsKt.isBlank(message)) {
                                                providerRepository20 = r17 == true ? 1 : 0;
                                            } else {
                                                providerRepository20 = providerRepository;
                                            }
                                            if (providerRepository20 == null) {
                                                message = str2;
                                            }
                                            if (message == null) {
                                                message = e.getClass().getSimpleName();
                                            }
                                        }
                                        Intrinsics.checkNotNull(message);
                                        function5.invoke(message);
                                        listEmptyList = CollectionsKt.emptyList();
                                        r13 = obj2;
                                        i2 = i3;
                                        r2 = r5;
                                        function4 = function5;
                                        r16 = obj3;
                                        r19 = r17;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 9:
                                    case 10:
                                        listEmptyList = CollectionsKt.emptyList();
                                        providerRepository = null;
                                        z7 = true;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    default:
                                        boolean z29 = z5 ? 1 : 0;
                                        throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                str8 = ModelReconciler.TAG;
                                str9 = str;
                                providerRepository = null;
                                r18 = 1;
                                boolean z210 = z5 ? 1 : 0;
                                function4.invoke("no API key for this provider");
                                r1 = z5;
                                r12 = providerRepository5;
                                r15 = providerInstance4;
                            }
                            String strModelsDevBaseURL2 = r12.modelsDevBaseURL(r15);
                            ?? r4 = ModelsDevApi.INSTANCE;
                            if (r1 != 0) {
                                r10 = r18;
                            } else {
                                r10 = providerRepository;
                            }
                            listFetchModels = r4.fetchModels(strModelsDevBaseURL2, r10);
                            if (listFetchModels.isEmpty()) {
                                if (i2 != 0) {
                                    Log.i(str8, "Third-party endpoint, no models.dev match — preserving existing models for " + r15.getLabel());
                                }
                                return ModelRefreshSource.KEPT;
                            }
                            Log.i(str8, "models.dev fallback returned " + listFetchModels.size() + " models for " + r15.getLabel());
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP3(models.dev-fallback) id=" + r15.getId() + str9 + CollectionsKt.joinToString$default(listFetchModels, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$248((LLMModel) obj6);
                                }
                            }, 31, null));
                            r12.replaceEntries(r15.getId(), listFetchModels);
                            return ModelRefreshSource.MODELS_DEV;
                        case 2:
                            z2 = c15302.Z$0;
                            str4 = (String) c15302.L$3;
                            function2 = (Function1) c15302.L$2;
                            providerInstance2 = (ProviderInstance) c15302.L$1;
                            providerRepository22 = (ProviderRepository) c15302.L$0;
                            try {
                                ResultKt.throwOnFailure(obj5);
                                objValidAccessToken = obj5;
                                providerRepository6 = providerRepository22;
                                providerRepository6 = providerRepository2;
                                str5 = (String) objValidAccessToken;
                                providerRepository2 = providerRepository6;
                                if (str5 != null) {
                                    providerRepository2 = providerRepository2;
                                    if (Intrinsics.areEqual(str5, str4)) {
                                        providerRepository2.saveApiKey(providerInstance2.getId(), str5);
                                        str4 = str5;
                                        Log.i(ModelReconciler.TAG, "refreshModels: OAuth token refreshed");
                                        z3 = z2;
                                        str6 = str4;
                                        function3 = function2;
                                        providerInstance3 = providerInstance2;
                                        providerRepository3 = providerRepository2;
                                    } else {
                                        providerRepository2 = providerRepository2;
                                        z3 = z2;
                                        str6 = str4;
                                        function3 = function2;
                                        providerInstance3 = providerInstance2;
                                        providerRepository3 = providerRepository2;
                                    }
                                } else {
                                    providerRepository2 = providerRepository2;
                                    z3 = z2;
                                    str6 = str4;
                                    function3 = function2;
                                    providerInstance3 = providerInstance2;
                                    providerRepository3 = providerRepository2;
                                }
                            } catch (Exception e35) {
                                e = e35;
                                providerRepository4 = providerRepository22;
                                Boxing.boxInt(Log.w(ModelReconciler.TAG, "OAuth token refresh failed: " + e.getMessage()));
                                z3 = z2;
                                str6 = str4;
                                function3 = function2;
                                providerInstance3 = providerInstance2;
                                providerRepository3 = providerRepository4;
                            }
                            String id5 = providerInstance3.getId();
                            ProviderType providerType3 = providerInstance3.getProviderType();
                            ProviderCredential credentialType3 = providerInstance3.getCredentialType();
                            if (str6 != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (str6 != null) {
                                length = str6.length();
                            } else {
                                length = 0;
                            }
                            str = " models=";
                            Log.i(ModelReconciler.TAG, "refreshModels: id=" + id5 + " type=" + providerType3 + " credential=" + credentialType3 + " hasKey=" + z4 + " keyLen=" + length + " baseURL=" + providerInstance3.getEffectiveBaseURL());
                            if (providerInstance3.getProviderType() == ProviderType.openAI) {
                                break;
                            }
                            z5 = z3;
                            str7 = str6;
                            function4 = function3;
                            providerInstance4 = providerInstance3;
                            providerRepository5 = providerRepository3;
                            customBaseURL = providerInstance4.getCustomBaseURL();
                            if (customBaseURL != null) {
                                lowerCase = customBaseURL.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "api.openai.com", false, 2, (Object) null)) {
                                    z22 = true;
                                } else {
                                    z22 = true;
                                }
                                if (z22) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                            } else {
                                i = 0;
                            }
                            i2 = i;
                            if (str7 != null) {
                                effectiveBaseURL = providerInstance4.getEffectiveBaseURL();
                                strProviderTag = NetworkRuntime.INSTANCE.providerTag(providerInstance4.getId());
                                switch (WhenMappings.$EnumSwitchMapping$0[providerInstance4.getProviderType().ordinal()]) {
                                    case 1:
                                        z8 = z5 ? 1 : 0;
                                        str13 = ModelReconciler.TAG;
                                        providerRepository7 = providerRepository5;
                                        str = str;
                                        providerRepository = null;
                                        r17 = 1;
                                        z7 = true;
                                        r17 = 1;
                                        r17 = 1;
                                        AnthropicModelsApi anthropicModelsApi3 = AnthropicModelsApi.INSTANCE;
                                        if (providerInstance4.getCredentialType() == ProviderCredential.oauth) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        String customUserAgent9 = providerInstance4.getCustomUserAgent();
                                        c15302.L$0 = providerRepository7;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function4;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z8;
                                        c15302.I$0 = i2;
                                        c15302.label = 4;
                                        str2 = null;
                                        providerRepository8 = providerRepository7;
                                        objFetchModels = anthropicModelsApi3.fetchModels(str7, (24 & 2) != 0 ? null : effectiveBaseURL, (24 & 4) != 0 ? false : z9, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? false : false, (24 & 32) != 0 ? null : customUserAgent9, (24 & 64) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModels == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        function5 = function4;
                                        providerInstance6 = providerInstance4;
                                        i3 = i2;
                                        z10 = z8 ? 1 : 0;
                                        listEmptyList = (List) objFetchModels;
                                        i2 = i3;
                                        z5 = z10 ? 1 : 0;
                                        function4 = function5;
                                        providerInstance4 = providerInstance6;
                                        providerRepository5 = providerRepository8;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 2:
                                        z11 = z5 ? 1 : 0;
                                        str13 = ModelReconciler.TAG;
                                        providerRepository9 = providerRepository5;
                                        str = str;
                                        providerRepository = null;
                                        r17 = 1;
                                        z7 = true;
                                        r17 = 1;
                                        r17 = 1;
                                        r17 = 1;
                                        GeminiModelsApi geminiModelsApi3 = GeminiModelsApi.INSTANCE;
                                        c15302.L$0 = providerRepository9;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function4;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z11;
                                        c15302.I$0 = i2;
                                        c15302.label = 5;
                                        objFetchModels2 = geminiModelsApi3.fetchModels(str7, (30 & 2) != 0 ? false : false, (30 & 4) != 0 ? false : false, (30 & 8) != 0 ? null : null, (30 & 16) != 0 ? false : false, (30 & 32) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModels2 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        function6 = function4;
                                        providerInstance7 = providerInstance4;
                                        i5 = i2;
                                        z12 = z11 ? 1 : 0;
                                        providerRepository15 = providerRepository9;
                                        listEmptyList = (List) objFetchModels2;
                                        providerRepository5 = providerRepository15;
                                        i2 = i5;
                                        z5 = z12;
                                        function4 = function6;
                                        providerInstance4 = providerInstance7;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 3:
                                    case 4:
                                        str13 = ModelReconciler.TAG;
                                        str = str;
                                        providerRepository = null;
                                        r17 = 1;
                                        z7 = true;
                                        r17 = 1;
                                        r17 = 1;
                                        z13 = z5 ? 1 : 0;
                                        providerRepository10 = providerRepository5;
                                        OpenAIModelsApi openAIModelsApi7 = OpenAIModelsApi.INSTANCE;
                                        String customUserAgent10 = providerInstance4.getCustomUserAgent();
                                        c15302.L$0 = providerRepository10;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function4;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z13;
                                        c15302.I$0 = i2;
                                        c15302.label = 6;
                                        objFetchModelsDetailed2 = openAIModelsApi7.fetchModelsDetailed(str7, (12 & 2) != 0 ? null : effectiveBaseURL, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? false : false, (12 & 16) != 0 ? null : customUserAgent10, (12 & 32) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModelsDetailed2 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        function7 = function4;
                                        providerInstance8 = providerInstance4;
                                        i6 = i2;
                                        z14 = z13 ? 1 : 0;
                                        providerRepository16 = providerRepository10;
                                        error = ((OpenAIModelsApi.FetchResult) objFetchModelsDetailed2).getError();
                                        if (error != null) {
                                            function7.invoke(error);
                                            Unit unit3 = Unit.INSTANCE;
                                        }
                                        listEmptyList = ((OpenAIModelsApi.FetchResult) objFetchModelsDetailed2).getModels();
                                        providerRepository5 = providerRepository16;
                                        i2 = i6;
                                        z5 = z14;
                                        function4 = function7;
                                        providerInstance4 = providerInstance8;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 5:
                                        z15 = z5 ? 1 : 0;
                                        function8 = function4;
                                        str13 = ModelReconciler.TAG;
                                        providerRepository11 = providerRepository5;
                                        str = str;
                                        providerRepository = null;
                                        r17 = 1;
                                        z7 = true;
                                        r17 = 1;
                                        r17 = 1;
                                        r17 = 1;
                                        r17 = 1;
                                        OpenRouterModelsApi openRouterModelsApi3 = OpenRouterModelsApi.INSTANCE;
                                        c15302.L$0 = providerRepository11;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function8;
                                        str10 = null;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z15;
                                        c15302.I$0 = i2;
                                        c15302.label = 7;
                                        objFetchModels3 = openRouterModelsApi3.fetchModels(str7, (6 & 2) != 0 ? null : null, (6 & 4) != 0 ? false : false, (6 & 8) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModels3 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        function5 = function8;
                                        z16 = z15 ? 1 : 0;
                                        providerInstance9 = providerInstance4;
                                        i3 = i2;
                                        providerRepository17 = providerRepository11;
                                        listEmptyList = (List) objFetchModels3;
                                        providerRepository5 = providerRepository17;
                                        i2 = i3;
                                        z5 = z16 ? 1 : 0;
                                        function4 = function5;
                                        providerInstance4 = providerInstance9;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 6:
                                        z17 = z5 ? 1 : 0;
                                        str13 = ModelReconciler.TAG;
                                        providerRepository12 = providerRepository5;
                                        str = str;
                                        providerRepository = null;
                                        r17 = 1;
                                        z7 = true;
                                        r17 = 1;
                                        r17 = 1;
                                        r17 = 1;
                                        OpenAIModelsApi openAIModelsApi8 = OpenAIModelsApi.INSTANCE;
                                        if (effectiveBaseURL == null) {
                                            str11 = XaiAuth.API_BASE;
                                        } else {
                                            str11 = effectiveBaseURL;
                                        }
                                        String customUserAgent11 = providerInstance4.getCustomUserAgent();
                                        c15302.L$0 = providerRepository12;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function4;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z17;
                                        c15302.I$0 = i2;
                                        c15302.label = 8;
                                        function9 = function4;
                                        i7 = 10;
                                        objFetchModels4 = openAIModelsApi8.fetchModels(str7, (12 & 2) != 0 ? null : str11, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? false : false, (12 & 16) != 0 ? null : customUserAgent11, (12 & 32) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModels4 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        providerInstance10 = providerInstance4;
                                        function10 = function9;
                                        i8 = i2;
                                        z18 = z17 ? 1 : 0;
                                        providerRepository18 = providerRepository12;
                                        Iterable<LLMModel> iterable7 = (Iterable) objFetchModels4;
                                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable7, i7));
                                        while (r8.hasNext()) {
                                            arrayList.add(lLMModel.copy((13221 & 1) != 0 ? lLMModel.id : null, (13221 & 2) != 0 ? lLMModel.displayName : null, (13221 & 4) != 0 ? lLMModel.provider : "xAI", (13221 & 8) != 0 ? lLMModel.contextWindow : null, (13221 & 16) != 0 ? lLMModel.maxOutputTokens : null, (13221 & 32) != 0 ? lLMModel.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? lLMModel.supportsReasoning : null, (13221 & 128) != 0 ? lLMModel.interleavedReasoningField : null, (13221 & 256) != 0 ? lLMModel.reasoningEffortValues : null, (13221 & 512) != 0 ? lLMModel.declaresNoEffortTiers : null, (13221 & 1024) != 0 ? lLMModel.inputModalities : null, (13221 & 2048) != 0 ? lLMModel.outputModalities : null, (13221 & 4096) != 0 ? lLMModel.voiceRole : null, (13221 & 8192) != 0 ? lLMModel.serviceTiers : null));
                                        }
                                        arrayListFetchModelsOAuth = arrayList;
                                        if (arrayListFetchModelsOAuth.isEmpty()) {
                                            arrayListFetchModelsOAuth = XAIModelsApi.INSTANCE.fetchModelsOAuth();
                                        }
                                        listEmptyList = arrayListFetchModelsOAuth;
                                        providerRepository5 = providerRepository18;
                                        i2 = i8;
                                        z5 = z18;
                                        function4 = function10;
                                        providerInstance4 = providerInstance10;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 7:
                                        providerRepository = null;
                                        OpenAIModelsApi openAIModelsApi9 = OpenAIModelsApi.INSTANCE;
                                        if (effectiveBaseURL == null) {
                                            str12 = "https://api.kimi.com/coding/v1";
                                        } else {
                                            str12 = effectiveBaseURL;
                                        }
                                        String customUserAgent12 = providerInstance4.getCustomUserAgent();
                                        c15302.L$0 = providerRepository5;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function4;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z5;
                                        c15302.I$0 = i2;
                                        c15302.label = 9;
                                        String str16 = str7;
                                        str13 = ModelReconciler.TAG;
                                        z19 = true;
                                        z20 = z5 ? 1 : 0;
                                        providerRepository13 = providerRepository5;
                                        str = str;
                                        objFetchModels5 = openAIModelsApi9.fetchModels(str16, (12 & 2) != 0 ? null : str12, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? false : false, (12 & 16) != 0 ? null : customUserAgent12, (12 & 32) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModels5 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        function11 = function4;
                                        providerInstance11 = providerInstance4;
                                        z21 = z20 ? 1 : 0;
                                        i9 = i2;
                                        providerRepository19 = providerRepository13;
                                        z7 = z19;
                                        Iterable<LLMModel> iterable8 = (Iterable) objFetchModels5;
                                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable8, 10));
                                        while (r8.hasNext()) {
                                            arrayList2.add(lLMModel2.copy((13221 & 1) != 0 ? lLMModel2.id : null, (13221 & 2) != 0 ? lLMModel2.displayName : null, (13221 & 4) != 0 ? lLMModel2.provider : "Kimi", (13221 & 8) != 0 ? lLMModel2.contextWindow : null, (13221 & 16) != 0 ? lLMModel2.maxOutputTokens : null, (13221 & 32) != 0 ? lLMModel2.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? lLMModel2.supportsReasoning : null, (13221 & 128) != 0 ? lLMModel2.interleavedReasoningField : null, (13221 & 256) != 0 ? lLMModel2.reasoningEffortValues : null, (13221 & 512) != 0 ? lLMModel2.declaresNoEffortTiers : null, (13221 & 1024) != 0 ? lLMModel2.inputModalities : null, (13221 & 2048) != 0 ? lLMModel2.outputModalities : null, (13221 & 4096) != 0 ? lLMModel2.voiceRole : null, (13221 & 8192) != 0 ? lLMModel2.serviceTiers : null));
                                        }
                                        listEmptyList = arrayList2;
                                        providerRepository5 = providerRepository19;
                                        i2 = i9;
                                        z5 = z21;
                                        function4 = function11;
                                        providerInstance4 = providerInstance11;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 8:
                                        if (providerRepository5.context == null) {
                                            CopilotOAuthManager copilotOAuthManager4 = new CopilotOAuthManager(providerRepository5.context, providerInstance4.getId());
                                            c15302.L$0 = providerRepository5;
                                            c15302.L$1 = providerInstance4;
                                            c15302.L$2 = function4;
                                            c15302.L$3 = null;
                                            c15302.Z$0 = z5;
                                            c15302.I$0 = i2;
                                            c15302.label = 10;
                                            objFetchModelsDetailed = copilotOAuthManager4.fetchModelsDetailed(c15302);
                                            if (objFetchModelsDetailed == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            z6 = z5 ? 1 : 0;
                                            function5 = function4;
                                            i3 = i2;
                                            providerInstance5 = providerInstance4;
                                            providerRepository5 = providerRepository5;
                                            Iterable<CopilotDeviceFlow.CopilotModel> iterable9 = (Iterable) objFetchModelsDetailed;
                                            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable9, 10));
                                            while (r7.hasNext()) {
                                                String id6 = copilotModel.getId();
                                                String displayName3 = copilotModel.getDisplayName();
                                                Integer contextWindow3 = copilotModel.getContextWindow();
                                                Integer maxOutputTokens3 = copilotModel.getMaxOutputTokens();
                                                Boolean supportsReasoning3 = copilotModel.getSupportsReasoning();
                                                List<String> reasoningEffortValues3 = copilotModel.getReasoningEffortValues();
                                                if (copilotModel.getSupportsVision()) {
                                                    String[] strArr3 = new String[2];
                                                    providerRepository = null;
                                                    strArr3[0] = "text";
                                                    z23 = true;
                                                    strArr3[1] = Verifier.IMAGE;
                                                    listListOf = CollectionsKt.listOf((Object[]) strArr3);
                                                } else {
                                                    listListOf = CollectionsKt.listOf("text");
                                                }
                                                arrayList3.add(new LLMModel(id6, displayName3, "GitHub Copilot", contextWindow3, maxOutputTokens3, (Boolean) null, supportsReasoning3, (String) null, reasoningEffortValues3, (Boolean) null, listListOf, (List) null, (String) null, (List) null, 15008, (DefaultConstructorMarker) null));
                                            }
                                            providerRepository = null;
                                            z23 = true;
                                            listEmptyList = arrayList3;
                                            i2 = i3;
                                            z5 = z6 ? 1 : 0;
                                            function4 = function5;
                                            str13 = ModelReconciler.TAG;
                                            providerInstance4 = providerInstance5;
                                            z7 = true;
                                            str = str;
                                            str8 = str13;
                                            r2 = z5;
                                            r13 = providerRepository5;
                                            r16 = providerInstance4;
                                            r19 = z7;
                                            Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                            str9 = str;
                                            Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj6) {
                                                    return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                                }
                                            }, 31, null));
                                            if (!listEmptyList.isEmpty()) {
                                                r13.replaceEntries(r16.getId(), listEmptyList);
                                                return ModelRefreshSource.VENDOR;
                                            }
                                            function4.invoke("the provider returned no models");
                                            r1 = r2;
                                            r12 = r13;
                                            r15 = r16;
                                            r18 = r19;
                                        } else {
                                            listEmptyList = CollectionsKt.emptyList();
                                            providerRepository = null;
                                            z7 = true;
                                            str8 = str13;
                                            r2 = z5;
                                            r13 = providerRepository5;
                                            r16 = providerInstance4;
                                            r19 = z7;
                                            Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                            str9 = str;
                                            Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj6) {
                                                    return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                                }
                                            }, 31, null));
                                            if (!listEmptyList.isEmpty()) {
                                                r13.replaceEntries(r16.getId(), listEmptyList);
                                                return ModelRefreshSource.VENDOR;
                                            }
                                            function4.invoke("the provider returned no models");
                                            r1 = r2;
                                            r12 = r13;
                                            r15 = r16;
                                            r18 = r19;
                                        }
                                        JobKt.ensureActive(c15302.get$context());
                                        str8 = str13;
                                        Log.e(str8, "refreshModels fetch error: " + e.getMessage(), e);
                                        message = e.getMessage();
                                        if (message == null) {
                                            message = e.getClass().getSimpleName();
                                        } else {
                                            if (StringsKt.isBlank(message)) {
                                                providerRepository20 = r17 == true ? 1 : 0;
                                            } else {
                                                providerRepository20 = providerRepository;
                                            }
                                            if (providerRepository20 == null) {
                                                message = str2;
                                            }
                                            if (message == null) {
                                                message = e.getClass().getSimpleName();
                                            }
                                        }
                                        Intrinsics.checkNotNull(message);
                                        function5.invoke(message);
                                        listEmptyList = CollectionsKt.emptyList();
                                        r13 = obj2;
                                        i2 = i3;
                                        r2 = r5;
                                        function4 = function5;
                                        r16 = obj3;
                                        r19 = r17;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 9:
                                    case 10:
                                        listEmptyList = CollectionsKt.emptyList();
                                        providerRepository = null;
                                        z7 = true;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    default:
                                        boolean z211 = z5 ? 1 : 0;
                                        throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                str8 = ModelReconciler.TAG;
                                str9 = str;
                                providerRepository = null;
                                r18 = 1;
                                boolean z212 = z5 ? 1 : 0;
                                function4.invoke("no API key for this provider");
                                r1 = z5;
                                r12 = providerRepository5;
                                r15 = providerInstance4;
                            }
                            String strModelsDevBaseURL3 = r12.modelsDevBaseURL(r15);
                            ?? r6 = ModelsDevApi.INSTANCE;
                            if (r1 != 0) {
                                r10 = r18;
                            } else {
                                r10 = providerRepository;
                            }
                            listFetchModels = r6.fetchModels(strModelsDevBaseURL3, r10);
                            if (listFetchModels.isEmpty()) {
                                if (i2 != 0) {
                                    Log.i(str8, "Third-party endpoint, no models.dev match — preserving existing models for " + r15.getLabel());
                                }
                                return ModelRefreshSource.KEPT;
                            }
                            Log.i(str8, "models.dev fallback returned " + listFetchModels.size() + " models for " + r15.getLabel());
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP3(models.dev-fallback) id=" + r15.getId() + str9 + CollectionsKt.joinToString$default(listFetchModels, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$248((LLMModel) obj6);
                                }
                            }, 31, null));
                            r12.replaceEntries(r15.getId(), listFetchModels);
                            return ModelRefreshSource.MODELS_DEV;
                        case 3:
                            z3 = c15302.Z$0;
                            str6 = (String) c15302.L$3;
                            function3 = (Function1) c15302.L$2;
                            providerInstance3 = (ProviderInstance) c15302.L$1;
                            ProviderRepository providerRepository23 = (ProviderRepository) c15302.L$0;
                            ResultKt.throwOnFailure(obj5);
                            str = " models=";
                            objDiscoverCodexModels = obj5;
                            providerRepository14 = providerRepository23;
                            list = (List) objDiscoverCodexModels;
                            if (list != null) {
                                providerRepository14.replaceEntries(providerInstance3.getId(), list);
                                return ModelRefreshSource.VENDOR;
                            }
                            listFetchModelsOAuth = OpenAIModelsApi.INSTANCE.fetchModelsOAuth();
                            if (!listFetchModelsOAuth.isEmpty()) {
                                Log.i(ModelReconciler.TAG, "Codex discovery unavailable — using built-in list (" + listFetchModelsOAuth.size() + ")");
                                providerRepository14.replaceEntries(providerInstance3.getId(), listFetchModelsOAuth);
                                return ModelRefreshSource.BUILT_IN;
                            }
                            z5 = z3;
                            str7 = str6;
                            function4 = function3;
                            providerInstance4 = providerInstance3;
                            providerRepository5 = providerRepository14;
                            customBaseURL = providerInstance4.getCustomBaseURL();
                            if (customBaseURL != null) {
                                lowerCase = customBaseURL.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "api.openai.com", false, 2, (Object) null)) {
                                    z22 = true;
                                } else {
                                    z22 = true;
                                }
                                if (z22) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                            } else {
                                i = 0;
                            }
                            i2 = i;
                            if (str7 != null) {
                                effectiveBaseURL = providerInstance4.getEffectiveBaseURL();
                                strProviderTag = NetworkRuntime.INSTANCE.providerTag(providerInstance4.getId());
                                switch (WhenMappings.$EnumSwitchMapping$0[providerInstance4.getProviderType().ordinal()]) {
                                    case 1:
                                        z8 = z5 ? 1 : 0;
                                        str13 = ModelReconciler.TAG;
                                        providerRepository7 = providerRepository5;
                                        str = str;
                                        providerRepository = null;
                                        r17 = 1;
                                        z7 = true;
                                        r17 = 1;
                                        r17 = 1;
                                        AnthropicModelsApi anthropicModelsApi4 = AnthropicModelsApi.INSTANCE;
                                        if (providerInstance4.getCredentialType() == ProviderCredential.oauth) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        String customUserAgent13 = providerInstance4.getCustomUserAgent();
                                        c15302.L$0 = providerRepository7;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function4;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z8;
                                        c15302.I$0 = i2;
                                        c15302.label = 4;
                                        str2 = null;
                                        providerRepository8 = providerRepository7;
                                        objFetchModels = anthropicModelsApi4.fetchModels(str7, (24 & 2) != 0 ? null : effectiveBaseURL, (24 & 4) != 0 ? false : z9, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? false : false, (24 & 32) != 0 ? null : customUserAgent13, (24 & 64) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModels == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        function5 = function4;
                                        providerInstance6 = providerInstance4;
                                        i3 = i2;
                                        z10 = z8 ? 1 : 0;
                                        listEmptyList = (List) objFetchModels;
                                        i2 = i3;
                                        z5 = z10 ? 1 : 0;
                                        function4 = function5;
                                        providerInstance4 = providerInstance6;
                                        providerRepository5 = providerRepository8;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 2:
                                        z11 = z5 ? 1 : 0;
                                        str13 = ModelReconciler.TAG;
                                        providerRepository9 = providerRepository5;
                                        str = str;
                                        providerRepository = null;
                                        r17 = 1;
                                        z7 = true;
                                        r17 = 1;
                                        r17 = 1;
                                        r17 = 1;
                                        GeminiModelsApi geminiModelsApi4 = GeminiModelsApi.INSTANCE;
                                        c15302.L$0 = providerRepository9;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function4;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z11;
                                        c15302.I$0 = i2;
                                        c15302.label = 5;
                                        objFetchModels2 = geminiModelsApi4.fetchModels(str7, (30 & 2) != 0 ? false : false, (30 & 4) != 0 ? false : false, (30 & 8) != 0 ? null : null, (30 & 16) != 0 ? false : false, (30 & 32) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModels2 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        function6 = function4;
                                        providerInstance7 = providerInstance4;
                                        i5 = i2;
                                        z12 = z11 ? 1 : 0;
                                        providerRepository15 = providerRepository9;
                                        listEmptyList = (List) objFetchModels2;
                                        providerRepository5 = providerRepository15;
                                        i2 = i5;
                                        z5 = z12;
                                        function4 = function6;
                                        providerInstance4 = providerInstance7;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 3:
                                    case 4:
                                        str13 = ModelReconciler.TAG;
                                        str = str;
                                        providerRepository = null;
                                        r17 = 1;
                                        z7 = true;
                                        r17 = 1;
                                        r17 = 1;
                                        z13 = z5 ? 1 : 0;
                                        providerRepository10 = providerRepository5;
                                        OpenAIModelsApi openAIModelsApi10 = OpenAIModelsApi.INSTANCE;
                                        String customUserAgent14 = providerInstance4.getCustomUserAgent();
                                        c15302.L$0 = providerRepository10;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function4;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z13;
                                        c15302.I$0 = i2;
                                        c15302.label = 6;
                                        objFetchModelsDetailed2 = openAIModelsApi10.fetchModelsDetailed(str7, (12 & 2) != 0 ? null : effectiveBaseURL, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? false : false, (12 & 16) != 0 ? null : customUserAgent14, (12 & 32) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModelsDetailed2 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        function7 = function4;
                                        providerInstance8 = providerInstance4;
                                        i6 = i2;
                                        z14 = z13 ? 1 : 0;
                                        providerRepository16 = providerRepository10;
                                        error = ((OpenAIModelsApi.FetchResult) objFetchModelsDetailed2).getError();
                                        if (error != null) {
                                            function7.invoke(error);
                                            Unit unit4 = Unit.INSTANCE;
                                        }
                                        listEmptyList = ((OpenAIModelsApi.FetchResult) objFetchModelsDetailed2).getModels();
                                        providerRepository5 = providerRepository16;
                                        i2 = i6;
                                        z5 = z14;
                                        function4 = function7;
                                        providerInstance4 = providerInstance8;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 5:
                                        z15 = z5 ? 1 : 0;
                                        function8 = function4;
                                        str13 = ModelReconciler.TAG;
                                        providerRepository11 = providerRepository5;
                                        str = str;
                                        providerRepository = null;
                                        r17 = 1;
                                        z7 = true;
                                        r17 = 1;
                                        r17 = 1;
                                        r17 = 1;
                                        r17 = 1;
                                        OpenRouterModelsApi openRouterModelsApi4 = OpenRouterModelsApi.INSTANCE;
                                        c15302.L$0 = providerRepository11;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function8;
                                        str10 = null;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z15;
                                        c15302.I$0 = i2;
                                        c15302.label = 7;
                                        objFetchModels3 = openRouterModelsApi4.fetchModels(str7, (6 & 2) != 0 ? null : null, (6 & 4) != 0 ? false : false, (6 & 8) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModels3 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        function5 = function8;
                                        z16 = z15 ? 1 : 0;
                                        providerInstance9 = providerInstance4;
                                        i3 = i2;
                                        providerRepository17 = providerRepository11;
                                        listEmptyList = (List) objFetchModels3;
                                        providerRepository5 = providerRepository17;
                                        i2 = i3;
                                        z5 = z16 ? 1 : 0;
                                        function4 = function5;
                                        providerInstance4 = providerInstance9;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 6:
                                        z17 = z5 ? 1 : 0;
                                        str13 = ModelReconciler.TAG;
                                        providerRepository12 = providerRepository5;
                                        str = str;
                                        providerRepository = null;
                                        r17 = 1;
                                        z7 = true;
                                        r17 = 1;
                                        r17 = 1;
                                        r17 = 1;
                                        OpenAIModelsApi openAIModelsApi11 = OpenAIModelsApi.INSTANCE;
                                        if (effectiveBaseURL == null) {
                                            str11 = XaiAuth.API_BASE;
                                        } else {
                                            str11 = effectiveBaseURL;
                                        }
                                        String customUserAgent15 = providerInstance4.getCustomUserAgent();
                                        c15302.L$0 = providerRepository12;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function4;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z17;
                                        c15302.I$0 = i2;
                                        c15302.label = 8;
                                        function9 = function4;
                                        i7 = 10;
                                        objFetchModels4 = openAIModelsApi11.fetchModels(str7, (12 & 2) != 0 ? null : str11, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? false : false, (12 & 16) != 0 ? null : customUserAgent15, (12 & 32) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModels4 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        providerInstance10 = providerInstance4;
                                        function10 = function9;
                                        i8 = i2;
                                        z18 = z17 ? 1 : 0;
                                        providerRepository18 = providerRepository12;
                                        Iterable<LLMModel> iterable10 = (Iterable) objFetchModels4;
                                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable10, i7));
                                        while (r8.hasNext()) {
                                            arrayList.add(lLMModel.copy((13221 & 1) != 0 ? lLMModel.id : null, (13221 & 2) != 0 ? lLMModel.displayName : null, (13221 & 4) != 0 ? lLMModel.provider : "xAI", (13221 & 8) != 0 ? lLMModel.contextWindow : null, (13221 & 16) != 0 ? lLMModel.maxOutputTokens : null, (13221 & 32) != 0 ? lLMModel.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? lLMModel.supportsReasoning : null, (13221 & 128) != 0 ? lLMModel.interleavedReasoningField : null, (13221 & 256) != 0 ? lLMModel.reasoningEffortValues : null, (13221 & 512) != 0 ? lLMModel.declaresNoEffortTiers : null, (13221 & 1024) != 0 ? lLMModel.inputModalities : null, (13221 & 2048) != 0 ? lLMModel.outputModalities : null, (13221 & 4096) != 0 ? lLMModel.voiceRole : null, (13221 & 8192) != 0 ? lLMModel.serviceTiers : null));
                                        }
                                        arrayListFetchModelsOAuth = arrayList;
                                        if (arrayListFetchModelsOAuth.isEmpty()) {
                                            arrayListFetchModelsOAuth = XAIModelsApi.INSTANCE.fetchModelsOAuth();
                                        }
                                        listEmptyList = arrayListFetchModelsOAuth;
                                        providerRepository5 = providerRepository18;
                                        i2 = i8;
                                        z5 = z18;
                                        function4 = function10;
                                        providerInstance4 = providerInstance10;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 7:
                                        providerRepository = null;
                                        OpenAIModelsApi openAIModelsApi12 = OpenAIModelsApi.INSTANCE;
                                        if (effectiveBaseURL == null) {
                                            str12 = "https://api.kimi.com/coding/v1";
                                        } else {
                                            str12 = effectiveBaseURL;
                                        }
                                        String customUserAgent16 = providerInstance4.getCustomUserAgent();
                                        c15302.L$0 = providerRepository5;
                                        c15302.L$1 = providerInstance4;
                                        c15302.L$2 = function4;
                                        c15302.L$3 = null;
                                        c15302.Z$0 = z5;
                                        c15302.I$0 = i2;
                                        c15302.label = 9;
                                        String str17 = str7;
                                        str13 = ModelReconciler.TAG;
                                        z19 = true;
                                        z20 = z5 ? 1 : 0;
                                        providerRepository13 = providerRepository5;
                                        str = str;
                                        objFetchModels5 = openAIModelsApi12.fetchModels(str17, (12 & 2) != 0 ? null : str12, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? false : false, (12 & 16) != 0 ? null : customUserAgent16, (12 & 32) != 0 ? null : strProviderTag, c15302);
                                        if (objFetchModels5 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        function11 = function4;
                                        providerInstance11 = providerInstance4;
                                        z21 = z20 ? 1 : 0;
                                        i9 = i2;
                                        providerRepository19 = providerRepository13;
                                        z7 = z19;
                                        Iterable<LLMModel> iterable11 = (Iterable) objFetchModels5;
                                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable11, 10));
                                        while (r8.hasNext()) {
                                            arrayList2.add(lLMModel2.copy((13221 & 1) != 0 ? lLMModel2.id : null, (13221 & 2) != 0 ? lLMModel2.displayName : null, (13221 & 4) != 0 ? lLMModel2.provider : "Kimi", (13221 & 8) != 0 ? lLMModel2.contextWindow : null, (13221 & 16) != 0 ? lLMModel2.maxOutputTokens : null, (13221 & 32) != 0 ? lLMModel2.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? lLMModel2.supportsReasoning : null, (13221 & 128) != 0 ? lLMModel2.interleavedReasoningField : null, (13221 & 256) != 0 ? lLMModel2.reasoningEffortValues : null, (13221 & 512) != 0 ? lLMModel2.declaresNoEffortTiers : null, (13221 & 1024) != 0 ? lLMModel2.inputModalities : null, (13221 & 2048) != 0 ? lLMModel2.outputModalities : null, (13221 & 4096) != 0 ? lLMModel2.voiceRole : null, (13221 & 8192) != 0 ? lLMModel2.serviceTiers : null));
                                        }
                                        listEmptyList = arrayList2;
                                        providerRepository5 = providerRepository19;
                                        i2 = i9;
                                        z5 = z21;
                                        function4 = function11;
                                        providerInstance4 = providerInstance11;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 8:
                                        if (providerRepository5.context == null) {
                                            CopilotOAuthManager copilotOAuthManager5 = new CopilotOAuthManager(providerRepository5.context, providerInstance4.getId());
                                            c15302.L$0 = providerRepository5;
                                            c15302.L$1 = providerInstance4;
                                            c15302.L$2 = function4;
                                            c15302.L$3 = null;
                                            c15302.Z$0 = z5;
                                            c15302.I$0 = i2;
                                            c15302.label = 10;
                                            objFetchModelsDetailed = copilotOAuthManager5.fetchModelsDetailed(c15302);
                                            if (objFetchModelsDetailed == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            z6 = z5 ? 1 : 0;
                                            function5 = function4;
                                            i3 = i2;
                                            providerInstance5 = providerInstance4;
                                            providerRepository5 = providerRepository5;
                                            Iterable<CopilotDeviceFlow.CopilotModel> iterable12 = (Iterable) objFetchModelsDetailed;
                                            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable12, 10));
                                            while (r7.hasNext()) {
                                                String id7 = copilotModel.getId();
                                                String displayName4 = copilotModel.getDisplayName();
                                                Integer contextWindow4 = copilotModel.getContextWindow();
                                                Integer maxOutputTokens4 = copilotModel.getMaxOutputTokens();
                                                Boolean supportsReasoning4 = copilotModel.getSupportsReasoning();
                                                List<String> reasoningEffortValues4 = copilotModel.getReasoningEffortValues();
                                                if (copilotModel.getSupportsVision()) {
                                                    String[] strArr4 = new String[2];
                                                    providerRepository = null;
                                                    strArr4[0] = "text";
                                                    z23 = true;
                                                    strArr4[1] = Verifier.IMAGE;
                                                    listListOf = CollectionsKt.listOf((Object[]) strArr4);
                                                } else {
                                                    listListOf = CollectionsKt.listOf("text");
                                                }
                                                arrayList3.add(new LLMModel(id7, displayName4, "GitHub Copilot", contextWindow4, maxOutputTokens4, (Boolean) null, supportsReasoning4, (String) null, reasoningEffortValues4, (Boolean) null, listListOf, (List) null, (String) null, (List) null, 15008, (DefaultConstructorMarker) null));
                                            }
                                            providerRepository = null;
                                            z23 = true;
                                            listEmptyList = arrayList3;
                                            i2 = i3;
                                            z5 = z6 ? 1 : 0;
                                            function4 = function5;
                                            str13 = ModelReconciler.TAG;
                                            providerInstance4 = providerInstance5;
                                            z7 = true;
                                            str = str;
                                            str8 = str13;
                                            r2 = z5;
                                            r13 = providerRepository5;
                                            r16 = providerInstance4;
                                            r19 = z7;
                                            Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                            str9 = str;
                                            Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj6) {
                                                    return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                                }
                                            }, 31, null));
                                            if (!listEmptyList.isEmpty()) {
                                                r13.replaceEntries(r16.getId(), listEmptyList);
                                                return ModelRefreshSource.VENDOR;
                                            }
                                            function4.invoke("the provider returned no models");
                                            r1 = r2;
                                            r12 = r13;
                                            r15 = r16;
                                            r18 = r19;
                                        } else {
                                            listEmptyList = CollectionsKt.emptyList();
                                            providerRepository = null;
                                            z7 = true;
                                            str8 = str13;
                                            r2 = z5;
                                            r13 = providerRepository5;
                                            r16 = providerInstance4;
                                            r19 = z7;
                                            Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                            str9 = str;
                                            Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj6) {
                                                    return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                                }
                                            }, 31, null));
                                            if (!listEmptyList.isEmpty()) {
                                                r13.replaceEntries(r16.getId(), listEmptyList);
                                                return ModelRefreshSource.VENDOR;
                                            }
                                            function4.invoke("the provider returned no models");
                                            r1 = r2;
                                            r12 = r13;
                                            r15 = r16;
                                            r18 = r19;
                                        }
                                        JobKt.ensureActive(c15302.get$context());
                                        str8 = str13;
                                        Log.e(str8, "refreshModels fetch error: " + e.getMessage(), e);
                                        message = e.getMessage();
                                        if (message == null) {
                                            message = e.getClass().getSimpleName();
                                        } else {
                                            if (StringsKt.isBlank(message)) {
                                                providerRepository20 = r17 == true ? 1 : 0;
                                            } else {
                                                providerRepository20 = providerRepository;
                                            }
                                            if (providerRepository20 == null) {
                                                message = str2;
                                            }
                                            if (message == null) {
                                                message = e.getClass().getSimpleName();
                                            }
                                        }
                                        Intrinsics.checkNotNull(message);
                                        function5.invoke(message);
                                        listEmptyList = CollectionsKt.emptyList();
                                        r13 = obj2;
                                        i2 = i3;
                                        r2 = r5;
                                        function4 = function5;
                                        r16 = obj3;
                                        r19 = r17;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    case 9:
                                    case 10:
                                        listEmptyList = CollectionsKt.emptyList();
                                        providerRepository = null;
                                        z7 = true;
                                        str8 = str13;
                                        r2 = z5;
                                        r13 = providerRepository5;
                                        r16 = providerInstance4;
                                        r19 = z7;
                                        Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                                        str9 = str;
                                        Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                            }
                                        }, 31, null));
                                        if (!listEmptyList.isEmpty()) {
                                            r13.replaceEntries(r16.getId(), listEmptyList);
                                            return ModelRefreshSource.VENDOR;
                                        }
                                        function4.invoke("the provider returned no models");
                                        r1 = r2;
                                        r12 = r13;
                                        r15 = r16;
                                        r18 = r19;
                                        break;
                                        break;
                                    default:
                                        boolean z213 = z5 ? 1 : 0;
                                        throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                str8 = ModelReconciler.TAG;
                                str9 = str;
                                providerRepository = null;
                                r18 = 1;
                                boolean z214 = z5 ? 1 : 0;
                                function4.invoke("no API key for this provider");
                                r1 = z5;
                                r12 = providerRepository5;
                                r15 = providerInstance4;
                            }
                            String strModelsDevBaseURL4 = r12.modelsDevBaseURL(r15);
                            ?? r7 = ModelsDevApi.INSTANCE;
                            if (r1 != 0) {
                                r10 = r18;
                            } else {
                                r10 = providerRepository;
                            }
                            listFetchModels = r7.fetchModels(strModelsDevBaseURL4, r10);
                            if (listFetchModels.isEmpty()) {
                                if (i2 != 0) {
                                    Log.i(str8, "Third-party endpoint, no models.dev match — preserving existing models for " + r15.getLabel());
                                }
                                return ModelRefreshSource.KEPT;
                            }
                            Log.i(str8, "models.dev fallback returned " + listFetchModels.size() + " models for " + r15.getLabel());
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP3(models.dev-fallback) id=" + r15.getId() + str9 + CollectionsKt.joinToString$default(listFetchModels, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$248((LLMModel) obj6);
                                }
                            }, 31, null));
                            r12.replaceEntries(r15.getId(), listFetchModels);
                            return ModelRefreshSource.MODELS_DEV;
                        case 4:
                            i3 = c15302.I$0;
                            boolean z30 = c15302.Z$0;
                            function5 = (Function1) c15302.L$2;
                            ProviderInstance providerInstance13 = (ProviderInstance) c15302.L$1;
                            ProviderRepository providerRepository24 = (ProviderRepository) c15302.L$0;
                            ResultKt.throwOnFailure(obj5);
                            str13 = ModelReconciler.TAG;
                            z7 = true;
                            str = " models=";
                            objFetchModels = obj5;
                            providerRepository8 = providerRepository24;
                            providerRepository = null;
                            str2 = null;
                            z10 = z30;
                            providerInstance6 = providerInstance13;
                            listEmptyList = (List) objFetchModels;
                            i2 = i3;
                            z5 = z10 ? 1 : 0;
                            function4 = function5;
                            providerInstance4 = providerInstance6;
                            providerRepository5 = providerRepository8;
                            str8 = str13;
                            r2 = z5;
                            r13 = providerRepository5;
                            r16 = providerInstance4;
                            r19 = z7;
                            Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                            str9 = str;
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                }
                            }, 31, null));
                            if (!listEmptyList.isEmpty()) {
                                r13.replaceEntries(r16.getId(), listEmptyList);
                                return ModelRefreshSource.VENDOR;
                            }
                            function4.invoke("the provider returned no models");
                            r1 = r2;
                            r12 = r13;
                            r15 = r16;
                            r18 = r19;
                            String strModelsDevBaseURL5 = r12.modelsDevBaseURL(r15);
                            ?? r8 = ModelsDevApi.INSTANCE;
                            if (r1 != 0) {
                                r10 = r18;
                            } else {
                                r10 = providerRepository;
                            }
                            listFetchModels = r8.fetchModels(strModelsDevBaseURL5, r10);
                            if (listFetchModels.isEmpty()) {
                                if (i2 != 0) {
                                    Log.i(str8, "Third-party endpoint, no models.dev match — preserving existing models for " + r15.getLabel());
                                }
                                return ModelRefreshSource.KEPT;
                            }
                            Log.i(str8, "models.dev fallback returned " + listFetchModels.size() + " models for " + r15.getLabel());
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP3(models.dev-fallback) id=" + r15.getId() + str9 + CollectionsKt.joinToString$default(listFetchModels, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$248((LLMModel) obj6);
                                }
                            }, 31, null));
                            r12.replaceEntries(r15.getId(), listFetchModels);
                            return ModelRefreshSource.MODELS_DEV;
                        case 5:
                            i5 = c15302.I$0;
                            z12 = c15302.Z$0;
                            function6 = (Function1) c15302.L$2;
                            ProviderInstance providerInstance14 = (ProviderInstance) c15302.L$1;
                            ProviderRepository providerRepository25 = (ProviderRepository) c15302.L$0;
                            ResultKt.throwOnFailure(obj5);
                            str13 = ModelReconciler.TAG;
                            z7 = true;
                            str = " models=";
                            objFetchModels2 = obj5;
                            providerRepository15 = providerRepository25;
                            providerRepository = null;
                            providerInstance7 = providerInstance14;
                            listEmptyList = (List) objFetchModels2;
                            providerRepository5 = providerRepository15;
                            i2 = i5;
                            z5 = z12;
                            function4 = function6;
                            providerInstance4 = providerInstance7;
                            str8 = str13;
                            r2 = z5;
                            r13 = providerRepository5;
                            r16 = providerInstance4;
                            r19 = z7;
                            Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                            str9 = str;
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                }
                            }, 31, null));
                            if (!listEmptyList.isEmpty()) {
                                r13.replaceEntries(r16.getId(), listEmptyList);
                                return ModelRefreshSource.VENDOR;
                            }
                            function4.invoke("the provider returned no models");
                            r1 = r2;
                            r12 = r13;
                            r15 = r16;
                            r18 = r19;
                            String strModelsDevBaseURL6 = r12.modelsDevBaseURL(r15);
                            ?? r9 = ModelsDevApi.INSTANCE;
                            if (r1 != 0) {
                                r10 = r18;
                            } else {
                                r10 = providerRepository;
                            }
                            listFetchModels = r9.fetchModels(strModelsDevBaseURL6, r10);
                            if (listFetchModels.isEmpty()) {
                                if (i2 != 0) {
                                    Log.i(str8, "Third-party endpoint, no models.dev match — preserving existing models for " + r15.getLabel());
                                }
                                return ModelRefreshSource.KEPT;
                            }
                            Log.i(str8, "models.dev fallback returned " + listFetchModels.size() + " models for " + r15.getLabel());
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP3(models.dev-fallback) id=" + r15.getId() + str9 + CollectionsKt.joinToString$default(listFetchModels, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$248((LLMModel) obj6);
                                }
                            }, 31, null));
                            r12.replaceEntries(r15.getId(), listFetchModels);
                            return ModelRefreshSource.MODELS_DEV;
                        case 6:
                            i6 = c15302.I$0;
                            z14 = c15302.Z$0;
                            function7 = (Function1) c15302.L$2;
                            ProviderInstance providerInstance15 = (ProviderInstance) c15302.L$1;
                            ProviderRepository providerRepository26 = (ProviderRepository) c15302.L$0;
                            ResultKt.throwOnFailure(obj5);
                            str13 = ModelReconciler.TAG;
                            z7 = true;
                            str = " models=";
                            objFetchModelsDetailed2 = obj5;
                            providerRepository16 = providerRepository26;
                            providerRepository = null;
                            providerInstance8 = providerInstance15;
                            error = ((OpenAIModelsApi.FetchResult) objFetchModelsDetailed2).getError();
                            if (error != null) {
                                function7.invoke(error);
                                Unit unit5 = Unit.INSTANCE;
                            }
                            listEmptyList = ((OpenAIModelsApi.FetchResult) objFetchModelsDetailed2).getModels();
                            providerRepository5 = providerRepository16;
                            i2 = i6;
                            z5 = z14;
                            function4 = function7;
                            providerInstance4 = providerInstance8;
                            str8 = str13;
                            r2 = z5;
                            r13 = providerRepository5;
                            r16 = providerInstance4;
                            r19 = z7;
                            Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                            str9 = str;
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                }
                            }, 31, null));
                            if (!listEmptyList.isEmpty()) {
                                r13.replaceEntries(r16.getId(), listEmptyList);
                                return ModelRefreshSource.VENDOR;
                            }
                            function4.invoke("the provider returned no models");
                            r1 = r2;
                            r12 = r13;
                            r15 = r16;
                            r18 = r19;
                            String strModelsDevBaseURL7 = r12.modelsDevBaseURL(r15);
                            ?? r11 = ModelsDevApi.INSTANCE;
                            if (r1 != 0) {
                                r10 = r18;
                            } else {
                                r10 = providerRepository;
                            }
                            listFetchModels = r11.fetchModels(strModelsDevBaseURL7, r10);
                            if (listFetchModels.isEmpty()) {
                                if (i2 != 0) {
                                    Log.i(str8, "Third-party endpoint, no models.dev match — preserving existing models for " + r15.getLabel());
                                }
                                return ModelRefreshSource.KEPT;
                            }
                            Log.i(str8, "models.dev fallback returned " + listFetchModels.size() + " models for " + r15.getLabel());
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP3(models.dev-fallback) id=" + r15.getId() + str9 + CollectionsKt.joinToString$default(listFetchModels, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$248((LLMModel) obj6);
                                }
                            }, 31, null));
                            r12.replaceEntries(r15.getId(), listFetchModels);
                            return ModelRefreshSource.MODELS_DEV;
                        case 7:
                            i3 = c15302.I$0;
                            boolean z31 = c15302.Z$0;
                            function5 = (Function1) c15302.L$2;
                            ProviderInstance providerInstance16 = (ProviderInstance) c15302.L$1;
                            ProviderRepository providerRepository27 = (ProviderRepository) c15302.L$0;
                            ResultKt.throwOnFailure(obj5);
                            str13 = ModelReconciler.TAG;
                            z7 = true;
                            str = " models=";
                            objFetchModels3 = obj5;
                            providerRepository17 = providerRepository27;
                            str10 = null;
                            providerRepository = null;
                            z16 = z31;
                            providerInstance9 = providerInstance16;
                            listEmptyList = (List) objFetchModels3;
                            providerRepository5 = providerRepository17;
                            i2 = i3;
                            z5 = z16 ? 1 : 0;
                            function4 = function5;
                            providerInstance4 = providerInstance9;
                            str8 = str13;
                            r2 = z5;
                            r13 = providerRepository5;
                            r16 = providerInstance4;
                            r19 = z7;
                            Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                            str9 = str;
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                }
                            }, 31, null));
                            if (!listEmptyList.isEmpty()) {
                                r13.replaceEntries(r16.getId(), listEmptyList);
                                return ModelRefreshSource.VENDOR;
                            }
                            function4.invoke("the provider returned no models");
                            r1 = r2;
                            r12 = r13;
                            r15 = r16;
                            r18 = r19;
                            String strModelsDevBaseURL8 = r12.modelsDevBaseURL(r15);
                            ?? r14 = ModelsDevApi.INSTANCE;
                            if (r1 != 0) {
                                r10 = r18;
                            } else {
                                r10 = providerRepository;
                            }
                            listFetchModels = r14.fetchModels(strModelsDevBaseURL8, r10);
                            if (listFetchModels.isEmpty()) {
                                if (i2 != 0) {
                                    Log.i(str8, "Third-party endpoint, no models.dev match — preserving existing models for " + r15.getLabel());
                                }
                                return ModelRefreshSource.KEPT;
                            }
                            Log.i(str8, "models.dev fallback returned " + listFetchModels.size() + " models for " + r15.getLabel());
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP3(models.dev-fallback) id=" + r15.getId() + str9 + CollectionsKt.joinToString$default(listFetchModels, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$248((LLMModel) obj6);
                                }
                            }, 31, null));
                            r12.replaceEntries(r15.getId(), listFetchModels);
                            return ModelRefreshSource.MODELS_DEV;
                        case 8:
                            i8 = c15302.I$0;
                            z18 = c15302.Z$0;
                            function10 = (Function1) c15302.L$2;
                            ProviderInstance providerInstance17 = (ProviderInstance) c15302.L$1;
                            ProviderRepository providerRepository28 = (ProviderRepository) c15302.L$0;
                            ResultKt.throwOnFailure(obj5);
                            str13 = ModelReconciler.TAG;
                            z7 = true;
                            str = " models=";
                            objFetchModels4 = obj5;
                            providerRepository18 = providerRepository28;
                            i7 = 10;
                            providerRepository = null;
                            providerInstance10 = providerInstance17;
                            Iterable<LLMModel> iterable13 = (Iterable) objFetchModels4;
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable13, i7));
                            while (r8.hasNext()) {
                                arrayList.add(lLMModel.copy((13221 & 1) != 0 ? lLMModel.id : null, (13221 & 2) != 0 ? lLMModel.displayName : null, (13221 & 4) != 0 ? lLMModel.provider : "xAI", (13221 & 8) != 0 ? lLMModel.contextWindow : null, (13221 & 16) != 0 ? lLMModel.maxOutputTokens : null, (13221 & 32) != 0 ? lLMModel.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? lLMModel.supportsReasoning : null, (13221 & 128) != 0 ? lLMModel.interleavedReasoningField : null, (13221 & 256) != 0 ? lLMModel.reasoningEffortValues : null, (13221 & 512) != 0 ? lLMModel.declaresNoEffortTiers : null, (13221 & 1024) != 0 ? lLMModel.inputModalities : null, (13221 & 2048) != 0 ? lLMModel.outputModalities : null, (13221 & 4096) != 0 ? lLMModel.voiceRole : null, (13221 & 8192) != 0 ? lLMModel.serviceTiers : null));
                            }
                            arrayListFetchModelsOAuth = arrayList;
                            if (arrayListFetchModelsOAuth.isEmpty()) {
                                arrayListFetchModelsOAuth = XAIModelsApi.INSTANCE.fetchModelsOAuth();
                            }
                            listEmptyList = arrayListFetchModelsOAuth;
                            providerRepository5 = providerRepository18;
                            i2 = i8;
                            z5 = z18;
                            function4 = function10;
                            providerInstance4 = providerInstance10;
                            str8 = str13;
                            r2 = z5;
                            r13 = providerRepository5;
                            r16 = providerInstance4;
                            r19 = z7;
                            Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                            str9 = str;
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                }
                            }, 31, null));
                            if (!listEmptyList.isEmpty()) {
                                r13.replaceEntries(r16.getId(), listEmptyList);
                                return ModelRefreshSource.VENDOR;
                            }
                            function4.invoke("the provider returned no models");
                            r1 = r2;
                            r12 = r13;
                            r15 = r16;
                            r18 = r19;
                            String strModelsDevBaseURL9 = r12.modelsDevBaseURL(r15);
                            ?? r110 = ModelsDevApi.INSTANCE;
                            if (r1 != 0) {
                                r10 = r18;
                            } else {
                                r10 = providerRepository;
                            }
                            listFetchModels = r110.fetchModels(strModelsDevBaseURL9, r10);
                            if (listFetchModels.isEmpty()) {
                                if (i2 != 0) {
                                    Log.i(str8, "Third-party endpoint, no models.dev match — preserving existing models for " + r15.getLabel());
                                }
                                return ModelRefreshSource.KEPT;
                            }
                            Log.i(str8, "models.dev fallback returned " + listFetchModels.size() + " models for " + r15.getLabel());
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP3(models.dev-fallback) id=" + r15.getId() + str9 + CollectionsKt.joinToString$default(listFetchModels, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$248((LLMModel) obj6);
                                }
                            }, 31, null));
                            r12.replaceEntries(r15.getId(), listFetchModels);
                            return ModelRefreshSource.MODELS_DEV;
                        case 9:
                            i9 = c15302.I$0;
                            z21 = c15302.Z$0;
                            function11 = (Function1) c15302.L$2;
                            ProviderInstance providerInstance18 = (ProviderInstance) c15302.L$1;
                            ProviderRepository providerRepository29 = (ProviderRepository) c15302.L$0;
                            ResultKt.throwOnFailure(obj5);
                            str13 = ModelReconciler.TAG;
                            z7 = true;
                            str = " models=";
                            objFetchModels5 = obj5;
                            providerRepository19 = providerRepository29;
                            providerRepository = null;
                            providerInstance11 = providerInstance18;
                            Iterable<LLMModel> iterable14 = (Iterable) objFetchModels5;
                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable14, 10));
                            while (r8.hasNext()) {
                                arrayList2.add(lLMModel2.copy((13221 & 1) != 0 ? lLMModel2.id : null, (13221 & 2) != 0 ? lLMModel2.displayName : null, (13221 & 4) != 0 ? lLMModel2.provider : "Kimi", (13221 & 8) != 0 ? lLMModel2.contextWindow : null, (13221 & 16) != 0 ? lLMModel2.maxOutputTokens : null, (13221 & 32) != 0 ? lLMModel2.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? lLMModel2.supportsReasoning : null, (13221 & 128) != 0 ? lLMModel2.interleavedReasoningField : null, (13221 & 256) != 0 ? lLMModel2.reasoningEffortValues : null, (13221 & 512) != 0 ? lLMModel2.declaresNoEffortTiers : null, (13221 & 1024) != 0 ? lLMModel2.inputModalities : null, (13221 & 2048) != 0 ? lLMModel2.outputModalities : null, (13221 & 4096) != 0 ? lLMModel2.voiceRole : null, (13221 & 8192) != 0 ? lLMModel2.serviceTiers : null));
                            }
                            listEmptyList = arrayList2;
                            providerRepository5 = providerRepository19;
                            i2 = i9;
                            z5 = z21;
                            function4 = function11;
                            providerInstance4 = providerInstance11;
                            str8 = str13;
                            r2 = z5;
                            r13 = providerRepository5;
                            r16 = providerInstance4;
                            r19 = z7;
                            Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                            str9 = str;
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                }
                            }, 31, null));
                            if (!listEmptyList.isEmpty()) {
                                r13.replaceEntries(r16.getId(), listEmptyList);
                                return ModelRefreshSource.VENDOR;
                            }
                            function4.invoke("the provider returned no models");
                            r1 = r2;
                            r12 = r13;
                            r15 = r16;
                            r18 = r19;
                            String strModelsDevBaseURL10 = r12.modelsDevBaseURL(r15);
                            ?? r111 = ModelsDevApi.INSTANCE;
                            if (r1 != 0) {
                                r10 = r18;
                            } else {
                                r10 = providerRepository;
                            }
                            listFetchModels = r111.fetchModels(strModelsDevBaseURL10, r10);
                            if (listFetchModels.isEmpty()) {
                                if (i2 != 0) {
                                    Log.i(str8, "Third-party endpoint, no models.dev match — preserving existing models for " + r15.getLabel());
                                }
                                return ModelRefreshSource.KEPT;
                            }
                            Log.i(str8, "models.dev fallback returned " + listFetchModels.size() + " models for " + r15.getLabel());
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP3(models.dev-fallback) id=" + r15.getId() + str9 + CollectionsKt.joinToString$default(listFetchModels, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$248((LLMModel) obj6);
                                }
                            }, 31, null));
                            r12.replaceEntries(r15.getId(), listFetchModels);
                            return ModelRefreshSource.MODELS_DEV;
                        case 10:
                            i3 = c15302.I$0;
                            boolean z32 = c15302.Z$0;
                            function5 = (Function1) c15302.L$2;
                            ProviderInstance providerInstance19 = (ProviderInstance) c15302.L$1;
                            ProviderRepository providerRepository30 = (ProviderRepository) c15302.L$0;
                            ResultKt.throwOnFailure(obj5);
                            str = " models=";
                            objFetchModelsDetailed = obj5;
                            providerRepository5 = providerRepository30;
                            z6 = z32;
                            providerInstance5 = providerInstance19;
                            Iterable<CopilotDeviceFlow.CopilotModel> iterable15 = (Iterable) objFetchModelsDetailed;
                            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable15, 10));
                            while (r7.hasNext()) {
                                String id8 = copilotModel.getId();
                                String displayName5 = copilotModel.getDisplayName();
                                Integer contextWindow5 = copilotModel.getContextWindow();
                                Integer maxOutputTokens5 = copilotModel.getMaxOutputTokens();
                                Boolean supportsReasoning5 = copilotModel.getSupportsReasoning();
                                List<String> reasoningEffortValues5 = copilotModel.getReasoningEffortValues();
                                if (copilotModel.getSupportsVision()) {
                                    String[] strArr5 = new String[2];
                                    providerRepository = null;
                                    strArr5[0] = "text";
                                    z23 = true;
                                    strArr5[1] = Verifier.IMAGE;
                                    listListOf = CollectionsKt.listOf((Object[]) strArr5);
                                } else {
                                    listListOf = CollectionsKt.listOf("text");
                                }
                                arrayList3.add(new LLMModel(id8, displayName5, "GitHub Copilot", contextWindow5, maxOutputTokens5, (Boolean) null, supportsReasoning5, (String) null, reasoningEffortValues5, (Boolean) null, listListOf, (List) null, (String) null, (List) null, 15008, (DefaultConstructorMarker) null));
                            }
                            providerRepository = null;
                            z23 = true;
                            listEmptyList = arrayList3;
                            i2 = i3;
                            z5 = z6 ? 1 : 0;
                            function4 = function5;
                            str13 = ModelReconciler.TAG;
                            providerInstance4 = providerInstance5;
                            z7 = true;
                            str = str;
                            str8 = str13;
                            r2 = z5;
                            r13 = providerRepository5;
                            r16 = providerInstance4;
                            r19 = z7;
                            Log.i(str8, "refreshModels: got " + listEmptyList.size() + " models");
                            str9 = str;
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP1(vendor-api) id=" + r16.getId() + str9 + CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$247((LLMModel) obj6);
                                }
                            }, 31, null));
                            if (!listEmptyList.isEmpty()) {
                                r13.replaceEntries(r16.getId(), listEmptyList);
                                return ModelRefreshSource.VENDOR;
                            }
                            function4.invoke("the provider returned no models");
                            r1 = r2;
                            r12 = r13;
                            r15 = r16;
                            r18 = r19;
                            String strModelsDevBaseURL11 = r12.modelsDevBaseURL(r15);
                            ?? r112 = ModelsDevApi.INSTANCE;
                            if (r1 != 0) {
                                r10 = r18;
                            } else {
                                r10 = providerRepository;
                            }
                            listFetchModels = r112.fetchModels(strModelsDevBaseURL11, r10);
                            if (listFetchModels.isEmpty()) {
                                if (i2 != 0) {
                                    Log.i(str8, "Third-party endpoint, no models.dev match — preserving existing models for " + r15.getLabel());
                                }
                                return ModelRefreshSource.KEPT;
                            }
                            Log.i(str8, "models.dev fallback returned " + listFetchModels.size() + " models for " + r15.getLabel());
                            Log.i(str8, "[Restore][DIAG] refreshModels STEP3(models.dev-fallback) id=" + r15.getId() + str9 + CollectionsKt.joinToString$default(listFetchModels, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return ProviderRepository.refreshModelsInner$lambda$248((LLMModel) obj6);
                                }
                            }, 31, null));
                            r12.replaceEntries(r15.getId(), listFetchModels);
                            return ModelRefreshSource.MODELS_DEV;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Exception e36) {
                    Log.w(ModelReconciler.TAG, "Copilot session token unavailable: " + e36.getMessage());
                    str3 = null;
                }
            } catch (Exception e37) {
                e = e37;
                str2 = null;
                obj2 = continuation2;
                obj3 = coroutine_suspended;
            }
        } catch (Exception e38) {
            e = e38;
            str13 = ModelReconciler.TAG;
            r17 = 1;
            str = " models=";
            obj2 = obj;
            providerRepository = null;
            str2 = null;
            obj3 = coroutine_suspended;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence refreshModelsInner$lambda$247(LLMModel m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return "(id=" + m.getId() + ", displayName=" + m.getDisplayName() + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence refreshModelsInner$lambda$248(LLMModel m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return "(id=" + m.getId() + ", displayName=" + m.getDisplayName() + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object discoverCodexModels(ProviderInstance instance, String accessToken, boolean forceRefresh, Continuation<? super List<LLMModel>> continuation) throws CodexDiscoveryAuthException {
        C15251 c15251;
        String accountId;
        boolean forceRefresh2;
        Object objFetchModels;
        ProviderInstance instance2;
        if (continuation instanceof C15251) {
            c15251 = (C15251) continuation;
            if ((c15251.label & Integer.MIN_VALUE) != 0) {
                c15251.label -= Integer.MIN_VALUE;
            } else {
                c15251 = new C15251(continuation);
            }
        } else {
            c15251 = new C15251(continuation);
        }
        C15251 c15252 = c15251;
        Object $result = c15252.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15252.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String str = accessToken;
                if (str == null || StringsKt.isBlank(str)) {
                    return null;
                }
                Context ctx = this.context;
                try {
                    accountId = new OpenAIOAuthManager(ctx, instance.getId()).getAccountId();
                } catch (Exception e) {
                    Log.w(ModelReconciler.TAG, "Codex accountId unavailable: " + e.getMessage());
                    accountId = null;
                }
                CodexModelsApi codexModelsApi = CodexModelsApi.INSTANCE;
                boolean forceRefresh3 = forceRefresh;
                String strProviderTag = NetworkRuntime.INSTANCE.providerTag(instance.getId());
                c15252.L$0 = instance;
                c15252.Z$0 = forceRefresh;
                c15252.label = 1;
                forceRefresh2 = forceRefresh;
                objFetchModels = codexModelsApi.fetchModels(accessToken, accountId, OpenAIProvider.CODEX_CLIENT_VERSION, ctx, forceRefresh3, strProviderTag, c15252);
                if (objFetchModels == coroutine_suspended) {
                    return coroutine_suspended;
                }
                instance2 = instance;
                break;
                break;
            case 1:
                boolean forceRefresh4 = c15252.Z$0;
                instance2 = (ProviderInstance) c15252.L$0;
                ResultKt.throwOnFailure($result);
                forceRefresh2 = forceRefresh4;
                objFetchModels = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        CodexModelsApi.Result result = (CodexModelsApi.Result) objFetchModels;
        if (result instanceof CodexModelsApi.Result.Success) {
            Iterable iterableCodexImageModels = OpenAIModelsApi.INSTANCE.codexImageModels();
            Iterable $this$map$iv = ((CodexModelsApi.Result.Success) result).getModels();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                LLMModel it = (LLMModel) item$iv$iv;
                destination$iv$iv.add(it.getId());
            }
            Set discoveredIds = CollectionsKt.toSet((List) destination$iv$iv);
            Log.i(ModelReconciler.TAG, "Codex discovery: " + ((CodexModelsApi.Result.Success) result).getModels().size() + " live models for " + instance2.getLabel());
            List<LLMModel> models = ((CodexModelsApi.Result.Success) result).getModels();
            Iterable $this$filterTo$iv$iv = iterableCodexImageModels;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                LLMModel it2 = (LLMModel) element$iv$iv;
                if ((!discoveredIds.contains(it2.getId()) ? 1 : 0) != 0) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            return CollectionsKt.plus((Collection) models, destination$iv$iv2);
        }
        if (result instanceof CodexModelsApi.Result.AuthFailed) {
            if (forceRefresh2) {
                throw new CodexDiscoveryAuthException(((CodexModelsApi.Result.AuthFailed) result).getStatus());
            }
            Log.w(ModelReconciler.TAG, "Codex discovery auth failure (HTTP " + ((CodexModelsApi.Result.AuthFailed) result).getStatus() + ") on background refresh — falling back");
            return null;
        }
        if (!(result instanceof CodexModelsApi.Result.Failed)) {
            throw new NoWhenBranchMatchedException();
        }
        Log.i(ModelReconciler.TAG, "Codex discovery unavailable (" + ((CodexModelsApi.Result.Failed) result).getReason() + ") for " + instance2.getLabel());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object autoRefreshModels(ProviderInstance instance, Continuation<? super Unit> continuation) {
        int count$iv;
        Iterable $this$count$iv = this._config.getValue().getModelEntries();
        boolean z = false;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                if (Intrinsics.areEqual(((ModelEntry) element$iv).getProviderInstanceId(), instance.getId()) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int existingCountBeforeRefresh = count$iv;
        Iterable $this$any$iv = this._config.getValue().getModelEntries();
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv2 : $this$any$iv) {
                ModelEntry it = (ModelEntry) element$iv2;
                if (Intrinsics.areEqual(it.getProviderInstanceId(), instance.getId()) && it.isCustom()) {
                    z = true;
                    break;
                }
            }
        }
        boolean hasCustom = z;
        Log.i(ModelReconciler.TAG, "[Restore][DIAG] autoRefreshModels ENTER id=" + instance.getId() + " label=" + instance.getLabel() + " existingEntries=" + existingCountBeforeRefresh + " hasCustom=" + hasCustom);
        if (hasCustom) {
            Log.i(ModelReconciler.TAG, "[ModelList] autoRefresh SKIP " + instance.getLabel() + " — has custom models");
            Log.i(ModelReconciler.TAG, "[Restore][DIAG] autoRefreshModels SKIP-branch HIT id=" + instance.getId() + " — refreshModels/replaceEntries NOT called");
            return Unit.INSTANCE;
        }
        Object objRefreshModels$default = refreshModels$default(this, instance, false, null, continuation, 6, null);
        return objRefreshModels$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRefreshModels$default : Unit.INSTANCE;
    }

    public final void triggerBackgroundRefreshIfStale(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Iterable $this$filter$iv = this._config.getValue().getInstances();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ProviderInstance it = (ProviderInstance) element$iv$iv;
            if (it.isEnabled() && isInstanceStale(it.getId())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List<ProviderInstance> stale = (List) destination$iv$iv;
        if (stale.isEmpty()) {
            return;
        }
        Log.i(ModelReconciler.TAG, "[ModelList] SWR refresh — " + stale.size() + " stale instance(s)");
        for (ProviderInstance instance : stale) {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C15371(instance, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ProviderRepository$triggerBackgroundRefreshIfStale$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository$triggerBackgroundRefreshIfStale$1", f = "ProviderRepository.kt", i = {}, l = {3077}, m = "invokeSuspend", n = {}, s = {})
    static final class C15371 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProviderInstance $instance;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15371(ProviderInstance providerInstance, Continuation<? super C15371> continuation) {
            super(2, continuation);
            this.$instance = providerInstance;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProviderRepository.this.new C15371(this.$instance, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15371) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ProviderRepository.this.autoRefreshModels(this.$instance, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ProviderRepository$refreshAllModelsIfNeeded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository$refreshAllModelsIfNeeded$1", f = "ProviderRepository.kt", i = {0, 0}, l = {3140}, m = "invokeSuspend", n = {"key", MainScreenWatch.KEY_NOW}, s = {"L$0", "J$0"})
    static final class C15291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CoroutineScope $scope;
        long J$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15291(CoroutineScope coroutineScope, Continuation<? super C15291> continuation) {
            super(2, continuation);
            this.$scope = coroutineScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProviderRepository.this.new C15291(this.$scope, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            String key;
            long now;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    long lastMs = ProviderRepository.this.prefs.getLong("lastModelsRefreshDate", 0L);
                    long now2 = System.currentTimeMillis();
                    long elapsed = now2 - lastMs;
                    if (lastMs <= 0 || elapsed >= 21600000) {
                        this.L$0 = "lastModelsRefreshDate";
                        this.J$0 = now2;
                        this.label = 1;
                        if (ProviderRepository.this.awaitConfigLoaded(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        key = "lastModelsRefreshDate";
                        now = now2;
                    } else {
                        Log.i(ModelReconciler.TAG, "[ModelList] refreshAllModelsIfNeeded SKIP — refreshed " + (elapsed / ((long) 60000)) + "m ago (window 360m)");
                        return Unit.INSTANCE;
                    }
                    break;
                case 1:
                    now = this.J$0;
                    key = (String) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Iterable $this$filterTo$iv$iv = ((ProviderConfig) ProviderRepository.this._config.getValue()).getInstances();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                ProviderInstance it = (ProviderInstance) element$iv$iv;
                if (it.isEnabled()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List<ProviderInstance> enabled = (List) destination$iv$iv;
            if (enabled.isEmpty()) {
                Log.i(ModelReconciler.TAG, "[ModelList] refreshAllModelsIfNeeded SKIP — no enabled instances");
                return Unit.INSTANCE;
            }
            Log.i(ModelReconciler.TAG, "[ModelList] refreshAllModelsIfNeeded FIRE — " + enabled.size() + " instances");
            Log.i(ModelReconciler.TAG, "[Restore][DIAG] refreshAllModelsIfNeeded enabled providers: " + CollectionsKt.joinToString$default(enabled, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$refreshAllModelsIfNeeded$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderRepository.C15291.invokeSuspend$lambda$1((ProviderInstance) obj);
                }
            }, 31, null));
            ProviderRepository.this.prefs.edit().putLong(key, now).apply();
            for (ProviderInstance instance : enabled) {
                BuildersKt__Builders_commonKt.launch$default(this.$scope, null, null, new AnonymousClass2(ProviderRepository.this, instance, null), 3, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$1(ProviderInstance ei) {
            return "(id=" + ei.getId() + ", label=" + ei.getLabel() + ")";
        }

        /* JADX INFO: renamed from: com.openminis.app.data.repository.ProviderRepository$refreshAllModelsIfNeeded$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: ProviderRepository.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository$refreshAllModelsIfNeeded$1$2", f = "ProviderRepository.kt", i = {}, l = {3156}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ProviderInstance $instance;
            int label;
            final /* synthetic */ ProviderRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(ProviderRepository providerRepository, ProviderInstance providerInstance, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = providerRepository;
                this.$instance = providerInstance;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$instance, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (this.this$0.autoRefreshModels(this.$instance, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }
        }
    }

    public final void refreshAllModelsIfNeeded(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C15291(scope, null), 3, null);
    }

    private final String modelsDevBaseURL(ProviderInstance instance) {
        String it = instance.getEffectiveBaseURL();
        if (it != null) {
            return it;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[instance.getProviderType().ordinal()]) {
            case 1:
                return "https://api.anthropic.com/v1";
            case 2:
                return "https://generativelanguage.googleapis.com";
            case 3:
            case 4:
            case 9:
            case 10:
                return "https://api.openai.com/v1";
            case 5:
                return OpenRouterAuth.API_BASE;
            case 6:
                return XaiAuth.API_BASE;
            case 7:
                return "https://api.kimi.com/coding/v1";
            case 8:
                return CopilotDeviceFlow.API_BASE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void saveApiKey(String instanceId, String key) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(key, "key");
        getEncryptedPrefs().edit().putString("apikey_" + instanceId, key).apply();
        QuotaStore.INSTANCE.credentialsChanged();
        ProviderCredentialEdits.INSTANCE.changed(instanceId);
    }

    public final String loadApiKey(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        return getEncryptedPrefs().getString("apikey_" + instanceId, null);
    }

    public final String usableApiKey(ProviderInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        String strLoadApiKey = loadApiKey(instance.getId());
        if (strLoadApiKey != null) {
            return strLoadApiKey;
        }
        if (instance.getAllowsEmptyAPIKey()) {
            return "";
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object requestCredential(ProviderInstance instance, Continuation<? super String> continuation) {
        C15321 c15321;
        ProviderRepository providerRepository;
        String str;
        ProviderInstance instance2;
        String apiKey;
        Object objValidAccessToken;
        String apiKey2;
        if (continuation instanceof C15321) {
            c15321 = (C15321) continuation;
            if ((c15321.label & Integer.MIN_VALUE) != 0) {
                c15321.label -= Integer.MIN_VALUE;
            } else {
                c15321 = new C15321(continuation);
            }
        } else {
            c15321 = new C15321(continuation);
        }
        Object $result = c15321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15321.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                providerRepository = this;
                String apiKey3 = providerRepository.usableApiKey(instance);
                str = null;
                if (apiKey3 == null) {
                    if (!providerRepository.hasAnyCredential(instance)) {
                        return null;
                    }
                    apiKey3 = "";
                }
                if (instance.getCredentialType() == ProviderCredential.oauth) {
                    try {
                        OAuthManager oAuthManagerForInstance = OAuthManager.INSTANCE.forInstance(providerRepository.context, instance);
                        if (oAuthManagerForInstance != null) {
                            c15321.L$0 = providerRepository;
                            c15321.L$1 = instance;
                            c15321.L$2 = apiKey3;
                            c15321.label = 1;
                            objValidAccessToken = oAuthManagerForInstance.validAccessToken(c15321);
                            if (objValidAccessToken == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            instance2 = instance;
                            apiKey = apiKey3;
                            str = (String) objValidAccessToken;
                        } else {
                            instance2 = instance;
                            apiKey = apiKey3;
                        }
                        apiKey2 = str;
                        if (apiKey2 == null && !Intrinsics.areEqual(apiKey2, apiKey)) {
                            providerRepository.saveApiKey(instance2.getId(), apiKey2);
                            return apiKey2;
                        }
                        return apiKey;
                    } catch (Exception e) {
                        e = e;
                        instance2 = instance;
                        apiKey = apiKey3;
                        AppLogger.INSTANCE.warning(ModelReconciler.TAG, "requestCredential: OAuth refresh failed for " + StringsKt.take(instance2.getId(), 8) + ": " + e.getMessage());
                        return apiKey;
                    }
                }
                return apiKey3;
            case 1:
                apiKey = (String) c15321.L$2;
                instance2 = (ProviderInstance) c15321.L$1;
                providerRepository = (ProviderRepository) c15321.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objValidAccessToken = $result;
                    str = (String) objValidAccessToken;
                    apiKey2 = str;
                    if (apiKey2 == null) {
                        break;
                    }
                    return apiKey;
                } catch (Exception e2) {
                    e = e2;
                    AppLogger.INSTANCE.warning(ModelReconciler.TAG, "requestCredential: OAuth refresh failed for " + StringsKt.take(instance2.getId(), 8) + ": " + e.getMessage());
                    return apiKey;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void deleteApiKey(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        getEncryptedPrefs().edit().remove("apikey_" + instanceId).apply();
        QuotaStore.INSTANCE.credentialsChanged();
        ProviderCredentialEdits.INSTANCE.changed(instanceId);
    }

    private final OAuthManager oauthManagerFor(ProviderInstance instance) {
        switch (WhenMappings.$EnumSwitchMapping$0[instance.getProviderType().ordinal()]) {
            case 1:
                return new ClaudeOAuthManager(this.context, instance.getId());
            case 2:
                return new GeminiOAuthManager(this.context, instance.getId());
            case 3:
                return new OpenAIOAuthManager(this.context, instance.getId());
            case 4:
            case 5:
            default:
                return null;
            case 6:
                return new XAIOAuthManager(this.context, instance.getId());
            case 7:
                return new KimiOAuthManager(this.context, instance.getId());
        }
    }

    public final String exportInstanceJSON(String instanceId) throws JSONException {
        String tokenJson;
        JSONObject o;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        ensureConfigLoaded$app_githubDebug();
        ProviderInstance instance = instance(instanceId);
        if (instance == null) {
            return null;
        }
        List<ModelEntry> listVisibleEntries = visibleEntries(instanceId);
        Iterable $this$filter$iv = this._config.getValue().getModelEntries();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ModelEntry it = (ModelEntry) element$iv$iv;
            if (Intrinsics.areEqual(it.getProviderInstanceId(), instanceId) && it.isHidden()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List entries = CollectionsKt.plus((Collection) listVisibleEntries, destination$iv$iv);
        JSONObject jSONObject = new JSONObject();
        int i = 0;
        jSONObject.put("providerType", instance.getProviderType().name());
        jSONObject.put("label", instance.getLabel());
        jSONObject.put("credentialType", instance.getCredentialType().name());
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = entries.iterator();
        while (it2.hasNext()) {
            ModelEntry entry = (ModelEntry) it2.next();
            JSONObject $this$exportInstanceJSON_u24lambda_u24288_u24lambda_u24276 = new JSONObject();
            $this$exportInstanceJSON_u24lambda_u24288_u24lambda_u24276.put("modelId", entry.getBaseModel().getId());
            $this$exportInstanceJSON_u24lambda_u24288_u24lambda_u24276.put("displayName", entry.getBaseModel().getDisplayName());
            $this$exportInstanceJSON_u24lambda_u24288_u24lambda_u24276.put("isHidden", entry.isHidden());
            if (entry.isCustom()) {
                $this$exportInstanceJSON_u24lambda_u24288_u24lambda_u24276.put("isCustom", true);
            }
            Integer contextWindow = entry.getBaseModel().getContextWindow();
            if (contextWindow != null) {
                $this$exportInstanceJSON_u24lambda_u24288_u24lambda_u24276.put("contextWindow", contextWindow.intValue());
            }
            Integer maxOutputTokens = entry.getBaseModel().getMaxOutputTokens();
            if (maxOutputTokens != null) {
                $this$exportInstanceJSON_u24lambda_u24288_u24lambda_u24276.put("maxOutputTokens", maxOutputTokens.intValue());
            }
            List entries2 = entries;
            if (Intrinsics.areEqual((Object) entry.getBaseModel().getLimitsReportedByEndpoint(), (Object) true)) {
                $this$exportInstanceJSON_u24lambda_u24288_u24lambda_u24276.put("limitsReportedByEndpoint", true);
            }
            Boolean supportsReasoning = entry.getBaseModel().getSupportsReasoning();
            if (supportsReasoning != null) {
                $this$exportInstanceJSON_u24lambda_u24288_u24lambda_u24276.put("supportsReasoning", supportsReasoning.booleanValue());
            }
            String it3 = entry.getBaseModel().getInterleavedReasoningField();
            if (it3 != null) {
                $this$exportInstanceJSON_u24lambda_u24288_u24lambda_u24276.put("interleavedReasoningField", it3);
            }
            Iterator it4 = it2;
            if (entry.getOverrides().isEmpty()) {
                jSONObject = jSONObject;
            } else {
                JSONObject o2 = new JSONObject();
                String it5 = entry.getOverrides().getDisplayName();
                if (it5 != null) {
                    o = o2;
                    o.put("displayName", it5);
                } else {
                    o = o2;
                }
                Integer maxOutputTokens2 = entry.getOverrides().getMaxOutputTokens();
                if (maxOutputTokens2 != null) {
                    o.put("maxOutputTokens", maxOutputTokens2.intValue());
                }
                Integer contextWindow2 = entry.getOverrides().getContextWindow();
                if (contextWindow2 != null) {
                    o.put("contextWindow", contextWindow2.intValue());
                }
                Boolean supportsReasoning2 = entry.getOverrides().getSupportsReasoning();
                if (supportsReasoning2 != null) {
                    o.put("supportsReasoning", supportsReasoning2.booleanValue());
                }
                List<String> inputModalities = entry.getOverrides().getInputModalities();
                if (inputModalities != null) {
                    o.put("inputModalities", new JSONArray((Collection) inputModalities));
                }
                List<String> outputModalities = entry.getOverrides().getOutputModalities();
                if (outputModalities != null) {
                    o.put("outputModalities", new JSONArray((Collection) outputModalities));
                }
                ThinkingLevel it6 = entry.getOverrides().getMaxThinkingLevel();
                if (it6 != null) {
                    String lowerCase = it6.name().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    o.put("maxThinkingLevel", lowerCase);
                }
                Double temperature = entry.getOverrides().getTemperature();
                if (temperature != null) {
                    o.put("temperature", temperature.doubleValue());
                }
                Double topP = entry.getOverrides().getTopP();
                if (topP != null) {
                    o.put("topP", topP.doubleValue());
                }
                Map<String, String> customHeaders = entry.getOverrides().getCustomHeaders();
                if (customHeaders != null && !customHeaders.isEmpty()) {
                    JSONObject h = new JSONObject();
                    for (Map.Entry<String, String> entry2 : customHeaders.entrySet()) {
                        Map<String, String> map = customHeaders;
                        String k = entry2.getKey();
                        String v = entry2.getValue();
                        h.put(k, v);
                        customHeaders = map;
                    }
                    o.put("customHeaders", h);
                }
                JsonObject extra = entry.getOverrides().getExtraBodyParams();
                if (extra != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(extra.toString()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    JSONObject it7 = (JSONObject) objM13175constructorimpl;
                    if (it7 != null) {
                        o.put("extraBodyParams", it7);
                    }
                }
                int bitfield = modalityBitfieldFromLists(entry.getOverrides().getInputModalities(), entry.getOverrides().getOutputModalities());
                if (bitfield != 0) {
                    o.put("modalityOverride", bitfield);
                }
                $this$exportInstanceJSON_u24lambda_u24288_u24lambda_u24276.put("overrides", o);
            }
            int bf = modalityBitfieldFromLists(entry.getBaseModel().getInputModalities(), entry.getBaseModel().getOutputModalities());
            if (bf != 0) {
                $this$exportInstanceJSON_u24lambda_u24288_u24lambda_u24276.put("modalityOverride", bf);
            }
            List<String> inputModalities2 = entry.getBaseModel().getInputModalities();
            if (inputModalities2 != null) {
                $this$exportInstanceJSON_u24lambda_u24288_u24lambda_u24276.put("inputModalities", new JSONArray((Collection) inputModalities2));
            }
            List<String> outputModalities2 = entry.getBaseModel().getOutputModalities();
            if (outputModalities2 != null) {
                $this$exportInstanceJSON_u24lambda_u24288_u24lambda_u24276.put("outputModalities", new JSONArray((Collection) outputModalities2));
            }
            jSONArray.put($this$exportInstanceJSON_u24lambda_u24288_u24lambda_u24276);
            it2 = it4;
            entries = entries2;
            i = i;
            jSONObject = jSONObject;
        }
        JSONObject jSONObject2 = jSONObject;
        jSONObject.put("models", jSONArray);
        String key = loadApiKey(instanceId);
        if (key != null) {
            byte[] bytes = key.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            jSONObject.put("apiKey", Base64.encodeToString(bytes, 2));
        }
        OAuthManager mgr = OAuthManager.INSTANCE.forInstance(this.context, instance);
        String manual = mgr != null ? mgr.loadManualBearerToken() : null;
        String str = manual;
        if (!(str == null || str.length() == 0)) {
            byte[] bytes2 = manual.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            jSONObject.put("manualOAuthToken", Base64.encodeToString(bytes2, 2));
        }
        OAuthManager mgr2 = oauthManagerFor(instance);
        if (mgr2 != null && (tokenJson = mgr2.exportStoredTokensJson()) != null) {
            byte[] bytes3 = tokenJson.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
            jSONObject.put("oauthToken", Base64.encodeToString(bytes3, 2));
        }
        if (instance.getProviderType() == ProviderType.gemini && mgr2 != null) {
            String it8 = mgr2.exportOAuthString("email");
            if (it8 != null) {
                if (!(it8.length() > 0)) {
                    it8 = null;
                }
                if (it8 != null) {
                    byte[] bytes4 = it8.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                    jSONObject.put("oauthEmail", Base64.encodeToString(bytes4, 2));
                }
            }
            String it9 = mgr2.exportOAuthString("gcp_project");
            if (it9 != null) {
                if (!(it9.length() > 0)) {
                    it9 = null;
                }
                if (it9 != null) {
                    byte[] bytes5 = it9.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
                    jSONObject.put("oauthGcpProject", Base64.encodeToString(bytes5, 2));
                }
            }
        }
        String it10 = instance.getCustomBaseURL();
        if (it10 != null) {
            jSONObject.put("customBaseURL", it10);
        }
        if (!instance.getAppendV1Suffix()) {
            jSONObject.put("appendV1Suffix", false);
        }
        if (instance.getUseResponsesAPI()) {
            jSONObject.put("useResponsesAPI", true);
        }
        String it11 = instance.getCustomUserAgent();
        if (it11 != null) {
            String it12 = !StringsKt.isBlank(it11) ? it11 : null;
            if (it12 != null) {
                jSONObject.put("customUserAgent", it12);
            }
        }
        return jSONObject2.toString(2);
    }

    private static final String collectBackupProviderSecret$b64(String s) {
        byte[] bytes = s.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2  */
    public final BackupSecrets.ProviderSecret collectBackupProviderSecret(ProviderInstance instance) {
        String manualOAuth;
        String oauthEmail;
        String oauthGcpProject;
        String p0;
        String p1;
        String p2;
        String p3;
        String p4;
        Intrinsics.checkNotNullParameter(instance, "instance");
        String p5 = loadApiKey(instance.getId());
        String apiKey = p5 != null ? collectBackupProviderSecret$b64(p5) : null;
        OAuthManager oAuthManagerForInstance = OAuthManager.INSTANCE.forInstance(this.context, instance);
        if (oAuthManagerForInstance == null || (p4 = oAuthManagerForInstance.loadManualBearerToken()) == null) {
            manualOAuth = null;
        } else {
            if (!(p4.length() > 0)) {
                p4 = null;
            }
            if (p4 != null) {
                manualOAuth = collectBackupProviderSecret$b64(p4);
            } else {
                manualOAuth = null;
            }
        }
        String oauthToken = null;
        OAuthManager mgr = oauthManagerFor(instance);
        if (mgr != null) {
            if (instance.getProviderType() == ProviderType.githubCopilot) {
                CopilotOAuthManager copilotOAuthManager = mgr instanceof CopilotOAuthManager ? (CopilotOAuthManager) mgr : null;
                p0 = (copilotOAuthManager == null || (p3 = copilotOAuthManager.exportCopilotTokensJson()) == null) ? null : collectBackupProviderSecret$b64(p3);
            } else {
                String p6 = mgr.exportStoredTokensJson();
                p0 = p6 != null ? collectBackupProviderSecret$b64(p6) : null;
            }
            oauthToken = p0;
            if (instance.getProviderType() == ProviderType.gemini) {
                String p7 = mgr.exportOAuthString("email");
                if (p7 == null) {
                    p1 = null;
                } else {
                    if (!(p7.length() > 0)) {
                        p7 = null;
                    }
                    if (p7 != null) {
                        p1 = collectBackupProviderSecret$b64(p7);
                    } else {
                        p1 = null;
                    }
                }
                String oauthEmail2 = p1;
                String it = mgr.exportOAuthString("gcp_project");
                if (it == null) {
                    p2 = null;
                } else {
                    if (!(it.length() > 0)) {
                        it = null;
                    }
                    if (it != null) {
                        p2 = collectBackupProviderSecret$b64(it);
                    } else {
                        p2 = null;
                    }
                }
                String oauthGcpProject2 = p2;
                oauthEmail = oauthEmail2;
                oauthGcpProject = oauthGcpProject2;
            } else {
                oauthEmail = null;
                oauthGcpProject = null;
            }
        } else {
            oauthEmail = null;
            oauthGcpProject = null;
        }
        BackupSecrets.ProviderSecret secret = new BackupSecrets.ProviderSecret(instance.getId(), instance.getLabel(), instance.getProviderType().name(), apiKey, manualOAuth, oauthToken, oauthEmail, oauthGcpProject);
        if (secret.isEmpty()) {
            return null;
        }
        return secret;
    }

    private static final String restoreBackupProviderSecret$deb64(ProviderRepository this$0, String s) {
        Object objM13175constructorimpl;
        if (s == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            byte[] bArrDecode = Base64.decode(s, 2);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            objM13175constructorimpl = Result.m13175constructorimpl(new String(bArrDecode, Charsets.UTF_8));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    public final boolean restoreBackupProviderSecret(BackupSecrets.ProviderSecret secret) {
        final CopilotOAuthManager copilotMgr;
        Intrinsics.checkNotNullParameter(secret, "secret");
        final ProviderInstance instance = instance(secret.getInstanceId());
        if (instance == null) {
            return false;
        }
        final OAuthManager bearerMgr = OAuthManager.INSTANCE.forInstance(this.context, instance);
        final OAuthManager mgr = oauthManagerFor(instance);
        CopilotOAuthManager copilotOAuthManager = mgr instanceof CopilotOAuthManager ? (CopilotOAuthManager) mgr : null;
        if (copilotOAuthManager == null) {
            copilotMgr = null;
        } else {
            if (instance.getProviderType() == ProviderType.githubCopilot) {
                copilotMgr = copilotOAuthManager;
            } else {
                copilotMgr = null;
            }
        }
        final boolean isGemini = instance.getProviderType() == ProviderType.gemini;
        BackupCredentialRestore.Store store = new BackupCredentialRestore.Store() { // from class: com.openminis.app.data.repository.ProviderRepository$restoreBackupProviderSecret$store$1

            /* JADX INFO: compiled from: ProviderRepository.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[BackupCredentialRestore.Slot.values().length];
                    try {
                        iArr[BackupCredentialRestore.Slot.API_KEY.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                    }
                    try {
                        iArr[BackupCredentialRestore.Slot.MANUAL_OAUTH_TOKEN.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                    }
                    try {
                        iArr[BackupCredentialRestore.Slot.OAUTH_TOKEN.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                    }
                    try {
                        iArr[BackupCredentialRestore.Slot.OAUTH_EMAIL.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                    }
                    try {
                        iArr[BackupCredentialRestore.Slot.OAUTH_GCP_PROJECT.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.openminis.app.backup.BackupCredentialRestore.Store
            public boolean supports(BackupCredentialRestore.Slot slot) {
                Intrinsics.checkNotNullParameter(slot, "slot");
                switch (WhenMappings.$EnumSwitchMapping$0[slot.ordinal()]) {
                    case 1:
                        return true;
                    case 2:
                        return bearerMgr != null;
                    case 3:
                        return mgr != null;
                    case 4:
                    case 5:
                        return mgr != null && isGemini;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }

            @Override // com.openminis.app.backup.BackupCredentialRestore.Store
            public String read(BackupCredentialRestore.Slot slot) {
                Intrinsics.checkNotNullParameter(slot, "slot");
                switch (WhenMappings.$EnumSwitchMapping$0[slot.ordinal()]) {
                    case 1:
                        return this.loadApiKey(instance.getId());
                    case 2:
                        OAuthManager oAuthManager = bearerMgr;
                        if (oAuthManager != null) {
                            return oAuthManager.loadManualBearerToken();
                        }
                        return null;
                    case 3:
                        if (copilotMgr != null) {
                            return copilotMgr.exportCopilotTokensJson();
                        }
                        OAuthManager oAuthManager2 = mgr;
                        if (oAuthManager2 != null) {
                            return oAuthManager2.exportStoredTokensJson();
                        }
                        return null;
                    case 4:
                        OAuthManager oAuthManager3 = mgr;
                        if (oAuthManager3 != null) {
                            return oAuthManager3.exportOAuthString("email");
                        }
                        return null;
                    case 5:
                        OAuthManager oAuthManager4 = mgr;
                        if (oAuthManager4 != null) {
                            return oAuthManager4.exportOAuthString("gcp_project");
                        }
                        return null;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }

            @Override // com.openminis.app.backup.BackupCredentialRestore.Store
            public void write(BackupCredentialRestore.Slot slot, String value) {
                Intrinsics.checkNotNullParameter(slot, "slot");
                Intrinsics.checkNotNullParameter(value, "value");
                switch (WhenMappings.$EnumSwitchMapping$0[slot.ordinal()]) {
                    case 1:
                        this.saveApiKey(instance.getId(), value);
                        return;
                    case 2:
                        OAuthManager oAuthManager = bearerMgr;
                        if (oAuthManager != null) {
                            oAuthManager.saveManualBearerToken(value);
                            return;
                        }
                        return;
                    case 3:
                        if (copilotMgr != null) {
                            copilotMgr.importCopilotTokensJson(value);
                            return;
                        }
                        OAuthManager oAuthManager2 = mgr;
                        if (oAuthManager2 != null) {
                            oAuthManager2.importStoredTokensJson(value);
                            return;
                        }
                        return;
                    case 4:
                        OAuthManager oAuthManager3 = mgr;
                        if (oAuthManager3 != null) {
                            oAuthManager3.importOAuthString("email", value);
                            return;
                        }
                        return;
                    case 5:
                        OAuthManager oAuthManager4 = mgr;
                        if (oAuthManager4 != null) {
                            oAuthManager4.importOAuthString("gcp_project", value);
                            return;
                        }
                        return;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }

            @Override // com.openminis.app.backup.BackupCredentialRestore.Store
            public boolean oauthNeedsReauth() {
                return OAuthManager.INSTANCE.needsReauth(this.context, instance.getId());
            }
        };
        Map $this$restoreBackupProviderSecret_u24lambda_u24306 = MapsKt.createMapBuilder();
        String it = restoreBackupProviderSecret$deb64(this, secret.getApiKey());
        if (it != null) {
        }
        String it2 = restoreBackupProviderSecret$deb64(this, secret.getManualOAuthToken());
        if (it2 != null) {
        }
        String it3 = restoreBackupProviderSecret$deb64(this, secret.getOauthToken());
        if (it3 != null) {
        }
        String it4 = restoreBackupProviderSecret$deb64(this, secret.getOauthEmail());
        if (it4 != null) {
        }
        String it5 = restoreBackupProviderSecret$deb64(this, secret.getOauthGcpProject());
        if (it5 != null) {
            $this$restoreBackupProviderSecret_u24lambda_u24306.put(BackupCredentialRestore.Slot.OAUTH_GCP_PROJECT, it5);
        }
        return BackupCredentialRestore.INSTANCE.restore(MapsKt.build($this$restoreBackupProviderSecret_u24lambda_u24306), store);
    }

    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/data/repository/ProviderRepository$RestoreMergeOutcome;", "", "before", "", "after", "groupIdRewrites", "", "", "merge", "Lcom/openminis/app/backup/BackupProviderMerge$Result;", "<init>", "(IILjava/util/Map;Lcom/openminis/app/backup/BackupProviderMerge$Result;)V", "getBefore", "()I", "getAfter", "getGroupIdRewrites", "()Ljava/util/Map;", "getMerge", "()Lcom/openminis/app/backup/BackupProviderMerge$Result;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RestoreMergeOutcome {
        public static final int $stable = 8;
        private final int after;
        private final int before;
        private final Map<String, String> groupIdRewrites;
        private final BackupProviderMerge.Result merge;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RestoreMergeOutcome copy$default(RestoreMergeOutcome restoreMergeOutcome, int i, int i2, Map map, BackupProviderMerge.Result result, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = restoreMergeOutcome.before;
            }
            if ((i3 & 2) != 0) {
                i2 = restoreMergeOutcome.after;
            }
            if ((i3 & 4) != 0) {
                map = restoreMergeOutcome.groupIdRewrites;
            }
            if ((i3 & 8) != 0) {
                result = restoreMergeOutcome.merge;
            }
            return restoreMergeOutcome.copy(i, i2, map, result);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getBefore() {
            return this.before;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getAfter() {
            return this.after;
        }

        public final Map<String, String> component3() {
            return this.groupIdRewrites;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final BackupProviderMerge.Result getMerge() {
            return this.merge;
        }

        public final RestoreMergeOutcome copy(int before, int after, Map<String, String> groupIdRewrites, BackupProviderMerge.Result merge) {
            Intrinsics.checkNotNullParameter(groupIdRewrites, "groupIdRewrites");
            return new RestoreMergeOutcome(before, after, groupIdRewrites, merge);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RestoreMergeOutcome)) {
                return false;
            }
            RestoreMergeOutcome restoreMergeOutcome = (RestoreMergeOutcome) other;
            return this.before == restoreMergeOutcome.before && this.after == restoreMergeOutcome.after && Intrinsics.areEqual(this.groupIdRewrites, restoreMergeOutcome.groupIdRewrites) && Intrinsics.areEqual(this.merge, restoreMergeOutcome.merge);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.before) * 31) + Integer.hashCode(this.after)) * 31) + this.groupIdRewrites.hashCode()) * 31) + (this.merge == null ? 0 : this.merge.hashCode());
        }

        public String toString() {
            return "RestoreMergeOutcome(before=" + this.before + ", after=" + this.after + ", groupIdRewrites=" + this.groupIdRewrites + ", merge=" + this.merge + ")";
        }

        public RestoreMergeOutcome(int before, int after, Map<String, String> groupIdRewrites, BackupProviderMerge.Result merge) {
            Intrinsics.checkNotNullParameter(groupIdRewrites, "groupIdRewrites");
            this.before = before;
            this.after = after;
            this.groupIdRewrites = groupIdRewrites;
            this.merge = merge;
        }

        public /* synthetic */ RestoreMergeOutcome(int i, int i2, Map map, BackupProviderMerge.Result result, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, map, (i3 & 8) != 0 ? null : result);
        }

        public final int getBefore() {
            return this.before;
        }

        public final int getAfter() {
            return this.after;
        }

        public final Map<String, String> getGroupIdRewrites() {
            return this.groupIdRewrites;
        }

        public final BackupProviderMerge.Result getMerge() {
            return this.merge;
        }
    }

    public final RestoreMergeOutcome mergeBackupProviderConfig(ProviderConfig remote) {
        RestoreMergeOutcome restoreMergeOutcome;
        Intrinsics.checkNotNullParameter(remote, "remote");
        ensureConfigLoaded$app_githubDebug();
        synchronized (this.configLock) {
            ProviderConfig local = this._config.getValue();
            int before = local.getInstances().size();
            Log.i(ModelReconciler.TAG, "[Restore][DIAG] remote.instances count=" + remote.getInstances().size() + ": " + CollectionsKt.joinToString$default(remote.getInstances(), null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderRepository.mergeBackupProviderConfig$lambda$310$lambda$307((ProviderInstance) obj);
                }
            }, 31, null));
            Log.i(ModelReconciler.TAG, "[Restore][DIAG] remote.modelEntries count=" + remote.getModelEntries().size());
            for (ModelEntry re : remote.getModelEntries()) {
                Log.i(ModelReconciler.TAG, "[Restore][DIAG] remote entry providerInstanceId=" + re.getProviderInstanceId() + " baseModel.id=" + re.getBaseModel().getId() + " baseModel.displayName=" + re.getBaseModel().getDisplayName() + " uuid=" + re.getId());
            }
            BackupProviderMerge.Result result = BackupProviderMerge.INSTANCE.merge(local, remote, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderRepository.mergeBackupProviderConfig$lambda$310$lambda$308((String) obj);
                }
            });
            ProviderConfig merged = result.getConfig();
            List<ProviderInstance> instances = merged.getInstances();
            List<ModelEntry> modelEntries = merged.getModelEntries();
            List<ModelGroup> modelGroups = merged.getModelGroups();
            saveConfig(merged);
            int after = instances.size();
            Log.i(ModelReconciler.TAG, "[Restore] provider merge: instances " + before + "→" + after + " entries=" + modelEntries.size() + " groups=" + modelGroups.size());
            Log.i(ModelReconciler.TAG, "[Restore][DIAG] orderedInstances count=" + instances.size() + ": " + CollectionsKt.joinToString$default(instances, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderRepository.mergeBackupProviderConfig$lambda$310$lambda$309((ProviderInstance) obj);
                }
            }, 31, null));
            Log.i(ModelReconciler.TAG, "[Restore][DIAG] mergedEntries count=" + modelEntries.size());
            Iterator<ModelEntry> it = modelEntries.iterator();
            while (it.hasNext()) {
                ModelEntry me = it.next();
                Iterator<ModelEntry> it2 = it;
                Log.i(ModelReconciler.TAG, "[Restore][DIAG] merged entry providerInstanceId=" + me.getProviderInstanceId() + " baseModel.id=" + me.getBaseModel().getId() + " baseModel.displayName=" + me.getBaseModel().getDisplayName() + " uuid=" + me.getId());
                local = local;
                it = it2;
            }
            if (!result.getGroupIdRewrites().isEmpty()) {
                AppLogger.INSTANCE.info(ModelReconciler.TAG, "[Restore] same-name groups merged: " + result.getGroupIdRewrites());
            }
            Log.i(ModelReconciler.TAG, "[Restore] entries added=" + result.getEntriesAdded() + " parameters replaced=" + result.getEntriesUpdated());
            restoreMergeOutcome = new RestoreMergeOutcome(before, after, result.getGroupIdRewrites(), result);
        }
        return restoreMergeOutcome;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence mergeBackupProviderConfig$lambda$310$lambda$307(ProviderInstance ri) {
        Intrinsics.checkNotNullParameter(ri, "ri");
        return "(id=" + ri.getId() + ", label=" + ri.getLabel() + ", type=" + ri.getProviderType() + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mergeBackupProviderConfig$lambda$310$lambda$308(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AppLogger.INSTANCE.info(SUB_AGENT_LOG, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence mergeBackupProviderConfig$lambda$310$lambda$309(ProviderInstance oi) {
        Intrinsics.checkNotNullParameter(oi, "oi");
        return "(id=" + oi.getId() + ", label=" + oi.getLabel() + ", type=" + oi.getProviderType() + ")";
    }

    public final Pair<Integer, Integer> restoreBackupSubAgents(List<SubAgentDefinition> incoming) {
        Pair<Integer, Integer> pair;
        Intrinsics.checkNotNullParameter(incoming, "incoming");
        synchronized (this.configLock) {
            if (incoming.isEmpty()) {
                pair = TuplesKt.to(0, 0);
            } else {
                ensureConfigLoaded$app_githubDebug();
                ProviderConfig config = workingCopy();
                SubAgentRoster.BackupMerge merged = SubAgentRoster.INSTANCE.mergeBackup(config.getSubAgents(), incoming, new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProviderRepository.restoreBackupSubAgents$lambda$312$lambda$311((String) obj);
                    }
                });
                if (merged.getWritten() > 0) {
                    config.getSubAgents().clear();
                    config.getSubAgents().addAll(merged.getRoster());
                    saveConfig(config);
                }
                pair = TuplesKt.to(Integer.valueOf(merged.getWritten()), Integer.valueOf(merged.getSkipped()));
            }
        }
        return pair;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit restoreBackupSubAgents$lambda$312$lambda$311(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AppLogger.INSTANCE.info(SUB_AGENT_LOG, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ProviderRepository$restoreBackupThinkingRules$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository$restoreBackupThinkingRules$1", f = "ProviderRepository.kt", i = {1, 1, 1}, l = {3691, 3696}, m = "invokeSuspend", n = {"existing", "written", "skipped"}, s = {"L$0", "I$0", "I$1"})
    static final class C15331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Integer, ? extends Integer>>, Object> {
        final /* synthetic */ List<BackupThinkingRuleRecord> $rules;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ ProviderRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15331(List<BackupThinkingRuleRecord> list, ProviderRepository providerRepository, Continuation<? super C15331> continuation) {
            super(2, continuation);
            this.$rules = list;
            this.this$0 = providerRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15331(this.$rules, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Integer, ? extends Integer>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<Integer, Integer>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Integer, Integer>> continuation) {
            return ((C15331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:25:0x00bd A[LOOP:0: B:21:0x00a7->B:25:0x00bd, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:28:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:31:0x00f9  */
        /* JADX WARN: Code duplicated, block: B:33:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:34:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:37:0x0123 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:42:0x00c0 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0121 -> B:38:0x0124). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 326
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.data.repository.ProviderRepository.C15331.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Pair<Integer, Integer> restoreBackupThinkingRules(List<BackupThinkingRuleRecord> rules) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        return (Pair) BuildersKt__BuildersKt.runBlocking$default(null, new C15331(rules, this, null), 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:146:0x032d  */
    /* JADX WARN: Code duplicated, block: B:155:0x0354  */
    /* JADX WARN: Code duplicated, block: B:186:0x043e  */
    /* JADX WARN: Code duplicated, block: B:195:0x0466  */
    public final String importInstanceJSON(String jsonStr) throws JSONException {
        ProviderCredential credentialType;
        String resolvedLabel;
        String str;
        String str2;
        String str3;
        Integer contextWindow;
        Integer maxOutputTokens;
        ModelOverrides overrides;
        Integer num;
        Integer num2;
        Double d;
        Double d2;
        Map map;
        JsonObject jsonObject;
        Object objM13175constructorimpl;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        ensureConfigLoaded$app_githubDebug();
        try {
            JSONObject dict = new JSONObject(jsonStr);
            String strOptString = dict.optString("providerType", "");
            if (strOptString.length() == 0) {
                return null;
            }
            String providerTypeRaw = strOptString;
            try {
                Intrinsics.checkNotNull(providerTypeRaw);
                ProviderType providerType = ProviderType.valueOf(providerTypeRaw);
                String strOptString2 = dict.optString("label", "");
                if (strOptString2.length() == 0) {
                    return null;
                }
                String label = strOptString2;
                try {
                    String strOptString3 = dict.optString("credentialType", "apiKey");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    credentialType = ProviderCredential.valueOf(strOptString3);
                } catch (Exception e) {
                    credentialType = ProviderCredential.apiKey;
                }
                Iterable $this$map$iv = this._config.getValue().getInstances();
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    destination$iv$iv.add(((ProviderInstance) item$iv$iv).getLabel());
                }
                Set existingLabels = CollectionsKt.toSet((List) destination$iv$iv);
                if (existingLabels.contains(label)) {
                    int suffix = 2;
                    while (existingLabels.contains(label + " (" + suffix + ")")) {
                        suffix++;
                    }
                    String resolvedLabel2 = label + " (" + suffix + ")";
                    resolvedLabel = resolvedLabel2;
                } else {
                    resolvedLabel = label;
                }
                String strOptString4 = dict.optString("customBaseURL", "");
                if (strOptString4.length() == 0) {
                    strOptString4 = null;
                }
                String customBaseURL = strOptString4;
                boolean appendV1 = dict.optBoolean("appendV1Suffix", true);
                boolean useResponsesAPI = dict.optBoolean("useResponsesAPI", false);
                String strOptString5 = dict.optString("customUserAgent", "");
                if (strOptString5.length() == 0) {
                    strOptString5 = null;
                }
                String customUserAgent = strOptString5;
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Intrinsics.checkNotNull(resolvedLabel);
                final ProviderInstance instance = new ProviderInstance(string, resolvedLabel, providerType, credentialType, false, 0L, customBaseURL, appendV1, customUserAgent, useResponsesAPI, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 7216, (DefaultConstructorMarker) null);
                addInstance(instance);
                String strOptString6 = dict.optString("apiKey", "");
                if (strOptString6.length() == 0) {
                    strOptString6 = null;
                }
                String keyValue = strOptString6;
                if (keyValue != null) {
                    try {
                        byte[] bArrDecode = Base64.decode(keyValue, 2);
                        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                        str = new String(bArrDecode, Charsets.UTF_8);
                    } catch (Exception e2) {
                        str = keyValue;
                    }
                    String apiKey = str;
                    saveApiKey(instance.getId(), apiKey);
                }
                String strOptString7 = dict.optString("manualOAuthToken", "");
                if (strOptString7.length() == 0) {
                    strOptString7 = null;
                }
                String manualTokenValue = strOptString7;
                if (manualTokenValue != null) {
                    try {
                        byte[] bArrDecode2 = Base64.decode(manualTokenValue, 2);
                        Intrinsics.checkNotNullExpressionValue(bArrDecode2, "decode(...)");
                        str2 = new String(bArrDecode2, Charsets.UTF_8);
                    } catch (Exception e3) {
                        str2 = manualTokenValue;
                    }
                    String manualToken = str2;
                    OAuthManager mgr = OAuthManager.INSTANCE.forInstance(this.context, instance);
                    if (mgr != null) {
                        mgr.saveManualBearerToken(manualToken);
                        Unit unit = Unit.INSTANCE;
                    }
                }
                String strOptString8 = dict.optString("oauthToken", "");
                if (strOptString8.length() == 0) {
                    strOptString8 = null;
                }
                String oauthTokenValue = strOptString8;
                if (oauthTokenValue != null) {
                    try {
                        byte[] bArrDecode3 = Base64.decode(oauthTokenValue, 2);
                        Intrinsics.checkNotNullExpressionValue(bArrDecode3, "decode(...)");
                        str3 = new String(bArrDecode3, Charsets.UTF_8);
                    } catch (Exception e4) {
                        str3 = oauthTokenValue;
                    }
                    String tokenJson = str3;
                    OAuthManager oAuthManagerOauthManagerFor = oauthManagerFor(instance);
                    if (oAuthManagerOauthManagerFor != null) {
                        oAuthManagerOauthManagerFor.importStoredTokensJson(tokenJson);
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
                if (instance.getProviderType() == ProviderType.gemini) {
                    OAuthManager mgr2 = oauthManagerFor(instance);
                    String strOptString9 = dict.optString("oauthEmail", "");
                    if (strOptString9.length() == 0) {
                        strOptString9 = null;
                    }
                    String b64 = strOptString9;
                    if (b64 != null) {
                        try {
                            byte[] bArrDecode4 = Base64.decode(b64, 2);
                            Intrinsics.checkNotNullExpressionValue(bArrDecode4, "decode(...)");
                            str5 = new String(bArrDecode4, Charsets.UTF_8);
                        } catch (Exception e5) {
                            str5 = b64;
                        }
                        String email = str5;
                        if (mgr2 != null) {
                            mgr2.importOAuthString("email", email);
                            Unit unit3 = Unit.INSTANCE;
                        }
                    }
                    String strOptString10 = dict.optString("oauthGcpProject", "");
                    if (strOptString10.length() == 0) {
                        strOptString10 = null;
                    }
                    String b65 = strOptString10;
                    if (b65 != null) {
                        try {
                            byte[] bArrDecode5 = Base64.decode(b65, 2);
                            Intrinsics.checkNotNullExpressionValue(bArrDecode5, "decode(...)");
                            str4 = new String(bArrDecode5, Charsets.UTF_8);
                        } catch (Exception e6) {
                            str4 = b65;
                        }
                        String project = str4;
                        if (mgr2 != null) {
                            mgr2.importOAuthString("gcp_project", project);
                            Unit unit4 = Unit.INSTANCE;
                        }
                    }
                }
                JSONArray models = dict.optJSONArray("models");
                if (models != null && models.length() > 0) {
                    List entries = new ArrayList();
                    int length = models.length();
                    int i = 0;
                    while (i < length) {
                        JSONObject m = models.getJSONObject(i);
                        JSONArray models2 = models;
                        String modelId = m.optString("modelId", "");
                        Intrinsics.checkNotNull(modelId);
                        if (!(modelId.length() == 0)) {
                            String displayName = m.optString("displayName", modelId);
                            boolean isCustom = m.optBoolean("isCustom", false);
                            boolean isHidden = m.optBoolean("isHidden", false);
                            if (m.has("contextWindow")) {
                                Integer numValueOf = Integer.valueOf(m.optInt("contextWindow"));
                                if ((numValueOf.intValue() > 0 ? 1 : 0) != 0) {
                                    contextWindow = numValueOf;
                                } else {
                                    contextWindow = null;
                                }
                            } else {
                                contextWindow = null;
                            }
                            if (m.has("maxOutputTokens")) {
                                Integer numValueOf2 = Integer.valueOf(m.optInt("maxOutputTokens"));
                                if ((numValueOf2.intValue() > 0 ? 1 : 0) != 0) {
                                    maxOutputTokens = numValueOf2;
                                } else {
                                    maxOutputTokens = null;
                                }
                            } else {
                                maxOutputTokens = null;
                            }
                            Boolean supportsReasoning = m.has("supportsReasoning") ? Boolean.valueOf(m.optBoolean("supportsReasoning")) : null;
                            String strOptString11 = m.optString("interleavedReasoningField", "");
                            if (strOptString11.length() == 0) {
                                strOptString11 = null;
                            }
                            String interleavedReasoningField = strOptString11;
                            Intrinsics.checkNotNull(m);
                            Pair<List<String>, List<String>> modalitiesWithBitfieldFallback = readModalitiesWithBitfieldFallback(m);
                            List<String> listComponent1 = modalitiesWithBitfieldFallback.component1();
                            List<String> listComponent2 = modalitiesWithBitfieldFallback.component2();
                            Intrinsics.checkNotNull(displayName);
                            LLMModel model = new LLMModel(modelId, displayName, providerType.getDisplayName(), contextWindow, maxOutputTokens, m.optBoolean("limitsReportedByEndpoint", false) ? true : null, supportsReasoning, interleavedReasoningField, (List) null, (Boolean) null, listComponent1, listComponent2, (String) null, (List) null, 13056, (DefaultConstructorMarker) null);
                            JSONObject overridesObj = m.optJSONObject("overrides");
                            if (overridesObj != null) {
                                Pair<List<String>, List<String>> modalitiesWithBitfieldFallback2 = readModalitiesWithBitfieldFallback(overridesObj);
                                List<String> listComponent3 = modalitiesWithBitfieldFallback2.component1();
                                List<String> listComponent4 = modalitiesWithBitfieldFallback2.component2();
                                String strOptString12 = overridesObj.optString("displayName", "");
                                if (strOptString12.length() == 0) {
                                    strOptString12 = null;
                                }
                                String str6 = strOptString12;
                                if (overridesObj.has("maxOutputTokens")) {
                                    Integer numValueOf3 = Integer.valueOf(overridesObj.optInt("maxOutputTokens"));
                                    if ((numValueOf3.intValue() > 0 ? 1 : 0) != 0) {
                                        num = numValueOf3;
                                    } else {
                                        num = null;
                                    }
                                } else {
                                    num = null;
                                }
                                if (overridesObj.has("contextWindow")) {
                                    Integer numValueOf4 = Integer.valueOf(overridesObj.optInt("contextWindow"));
                                    if ((numValueOf4.intValue() > 0 ? 1 : 0) != 0) {
                                        num2 = numValueOf4;
                                    } else {
                                        num2 = null;
                                    }
                                } else {
                                    num2 = null;
                                }
                                Boolean boolValueOf = overridesObj.has("supportsReasoning") ? Boolean.valueOf(overridesObj.optBoolean("supportsReasoning")) : null;
                                String strOptString13 = overridesObj.optString("maxThinkingLevel", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString13, "optString(...)");
                                ThinkingLevel thinkingLevelThinkingLevelFromWire = thinkingLevelFromWire(strOptString13);
                                if (overridesObj.has("temperature")) {
                                    Double dValueOf = Double.valueOf(overridesObj.optDouble("temperature"));
                                    d = !Double.isNaN(dValueOf.doubleValue()) ? dValueOf : null;
                                } else {
                                    d = null;
                                }
                                if (overridesObj.has("topP")) {
                                    Double dValueOf2 = Double.valueOf(overridesObj.optDouble("topP"));
                                    d2 = !Double.isNaN(dValueOf2.doubleValue()) ? dValueOf2 : null;
                                } else {
                                    d2 = null;
                                }
                                JSONObject h = overridesObj.optJSONObject("customHeaders");
                                if (h != null) {
                                    Map $this$importInstanceJSON_u24lambda_u24335_u24lambda_u24333 = MapsKt.createMapBuilder();
                                    Iterator<String> itKeys = h.keys();
                                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                    while (itKeys.hasNext()) {
                                        String k = itKeys.next();
                                        $this$importInstanceJSON_u24lambda_u24335_u24lambda_u24333.put(k, h.optString(k, ""));
                                        itKeys = itKeys;
                                        h = h;
                                    }
                                    Map it = MapsKt.build($this$importInstanceJSON_u24lambda_u24335_u24lambda_u24333);
                                    if (it.isEmpty()) {
                                        it = null;
                                    }
                                    map = it;
                                } else {
                                    map = null;
                                }
                                JSONObject ex = overridesObj.optJSONObject("extraBodyParams");
                                if (ex != null) {
                                    try {
                                        Result.Companion companion = Result.INSTANCE;
                                        ProviderRepository providerRepository = this;
                                        Json.Companion companion2 = Json.INSTANCE;
                                        try {
                                            String string2 = ex.toString();
                                            try {
                                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                                JsonElement toJsonElement = companion2.parseToJsonElement(string2);
                                                objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
                                            } catch (Throwable th) {
                                                th = th;
                                                Result.Companion companion3 = Result.INSTANCE;
                                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                        objM13175constructorimpl = null;
                                    }
                                    jsonObject = (JsonObject) objM13175constructorimpl;
                                } else {
                                    jsonObject = null;
                                }
                                overrides = new ModelOverrides(str6, num, num2, boolValueOf, listComponent3, listComponent4, thinkingLevelThinkingLevelFromWire, d, d2, map, jsonObject);
                            } else {
                                overrides = new ModelOverrides((String) null, (Integer) null, (Integer) null, (Boolean) null, (List) null, (List) null, (ThinkingLevel) null, (Double) null, (Double) null, (Map) null, (JsonObject) null, 2047, (DefaultConstructorMarker) null);
                            }
                            entries.add(new ModelEntry(instance.getId(), model, overrides, isCustom, isHidden, (String) null, (Long) null, (Long) null, 224, (DefaultConstructorMarker) null));
                        }
                        i++;
                        models = models2;
                        existingLabels = existingLabels;
                        dict = dict;
                        providerTypeRaw = providerTypeRaw;
                    }
                    synchronized (this.configLock) {
                        ProviderConfig cfg = workingCopy();
                        CollectionsKt.removeAll((List) cfg.getModelEntries(), new Function1() { // from class: com.openminis.app.data.repository.ProviderRepository$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(ProviderRepository.importInstanceJSON$lambda$339$lambda$338(instance, (ModelEntry) obj));
                            }
                        });
                        cfg.getModelEntries().addAll(entries);
                        saveConfig(cfg);
                        Unit unit5 = Unit.INSTANCE;
                    }
                }
                return resolvedLabel;
            } catch (Exception e7) {
                return null;
            }
        } catch (Exception e8) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean importInstanceJSON$lambda$339$lambda$338(ProviderInstance $instance, ModelEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getProviderInstanceId(), $instance.getId());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final int modalityBitfieldFromLists(List<String> inputs, List<String> outputs) {
        int bits = 0;
        if (inputs != null) {
            List<String> $this$forEach$iv = inputs;
            for (Object element$iv : $this$forEach$iv) {
                String raw = (String) element$iv;
                String lowerCase = raw.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                switch (lowerCase.hashCode()) {
                    case 110834:
                        if (lowerCase.equals("pdf")) {
                            bits |= 8;
                        }
                        break;
                    case 3556653:
                        if (lowerCase.equals("text")) {
                            bits |= 1;
                        }
                        break;
                    case 93166550:
                        if (lowerCase.equals("audio")) {
                            bits |= 16;
                        }
                        break;
                    case 100313435:
                        if (lowerCase.equals(Verifier.IMAGE)) {
                            bits |= 4;
                        }
                        break;
                    case 112202875:
                        if (lowerCase.equals("video")) {
                            bits |= 32;
                        }
                        break;
                }
            }
        }
        if (outputs != null) {
            List<String> $this$forEach$iv2 = outputs;
            for (Object element$iv2 : $this$forEach$iv2) {
                String raw2 = (String) element$iv2;
                String lowerCase2 = raw2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                switch (lowerCase2.hashCode()) {
                    case 3556653:
                        if (lowerCase2.equals("text")) {
                            bits |= 2;
                        }
                        break;
                    case 93166550:
                        if (lowerCase2.equals("audio")) {
                            bits |= 128;
                        }
                        break;
                    case 100313435:
                        if (lowerCase2.equals(Verifier.IMAGE)) {
                            bits |= 64;
                        }
                        break;
                    case 112202875:
                        if (lowerCase2.equals("video")) {
                            bits |= 256;
                        }
                        break;
                }
            }
        }
        return bits;
    }

    private final Pair<List<String>, List<String>> modalityListsFromBitfield(int bits) {
        List list = null;
        if (bits == 0) {
            return TuplesKt.to(null, null);
        }
        List $this$modalityListsFromBitfield_u24lambda_u24342 = CollectionsKt.createListBuilder();
        if ((bits & 1) != 0) {
            $this$modalityListsFromBitfield_u24lambda_u24342.add("text");
        }
        if ((bits & 4) != 0) {
            $this$modalityListsFromBitfield_u24lambda_u24342.add(Verifier.IMAGE);
        }
        if ((bits & 8) != 0) {
            $this$modalityListsFromBitfield_u24lambda_u24342.add("pdf");
        }
        if ((bits & 16) != 0) {
            $this$modalityListsFromBitfield_u24lambda_u24342.add("audio");
        }
        if ((bits & 32) != 0) {
            $this$modalityListsFromBitfield_u24lambda_u24342.add("video");
        }
        List inputs = CollectionsKt.build($this$modalityListsFromBitfield_u24lambda_u24342);
        List $this$modalityListsFromBitfield_u24lambda_u24343 = CollectionsKt.createListBuilder();
        if ((bits & 2) != 0) {
            $this$modalityListsFromBitfield_u24lambda_u24343.add("text");
        }
        if ((bits & 64) != 0) {
            $this$modalityListsFromBitfield_u24lambda_u24343.add(Verifier.IMAGE);
        }
        if ((bits & 128) != 0) {
            $this$modalityListsFromBitfield_u24lambda_u24343.add("audio");
        }
        if ((bits & 256) != 0) {
            $this$modalityListsFromBitfield_u24lambda_u24343.add("video");
        }
        List outputs = CollectionsKt.build($this$modalityListsFromBitfield_u24lambda_u24343);
        List list2 = inputs;
        if (list2.isEmpty()) {
            list2 = null;
        }
        List list3 = outputs;
        if (!list3.isEmpty()) {
            list = list3;
        }
        return TuplesKt.to(list2, list);
    }

    private final Pair<List<String>, List<String>> readModalitiesWithBitfieldFallback(JSONObject obj) {
        List it;
        List it2;
        JSONArray arr = obj.optJSONArray("inputModalities");
        if (arr != null) {
            Iterable $this$mapNotNull$iv = RangesKt.until(0, arr.length());
            Collection destination$iv$iv = new ArrayList();
            Iterator<Integer> it3 = $this$mapNotNull$iv.iterator();
            while (it3.hasNext()) {
                int element$iv$iv$iv = ((IntIterator) it3).nextInt();
                String s = arr.optString(element$iv$iv$iv);
                Intrinsics.checkNotNull(s);
                if (!(s.length() > 0)) {
                    s = null;
                }
                if (s != null) {
                    destination$iv$iv.add(s);
                }
            }
            it = (List) destination$iv$iv;
            if (it.isEmpty()) {
                it = null;
            }
        } else {
            it = null;
        }
        List nativeIn = it;
        JSONArray arr2 = obj.optJSONArray("outputModalities");
        if (arr2 != null) {
            Iterable $this$mapNotNull$iv2 = RangesKt.until(0, arr2.length());
            Collection destination$iv$iv2 = new ArrayList();
            Iterator<Integer> it4 = $this$mapNotNull$iv2.iterator();
            while (it4.hasNext()) {
                int element$iv$iv$iv2 = ((IntIterator) it4).nextInt();
                String s2 = arr2.optString(element$iv$iv$iv2);
                Intrinsics.checkNotNull(s2);
                if (!(s2.length() > 0)) {
                    s2 = null;
                }
                if (s2 != null) {
                    destination$iv$iv2.add(s2);
                }
            }
            it2 = (List) destination$iv$iv2;
            if (it2.isEmpty()) {
                it2 = null;
            }
        } else {
            it2 = null;
        }
        List nativeOut = it2;
        if (nativeIn != null || nativeOut != null) {
            return TuplesKt.to(nativeIn, nativeOut);
        }
        if (!obj.has("modalityOverride")) {
            return TuplesKt.to(null, null);
        }
        int bits = obj.optInt("modalityOverride", 0);
        return modalityListsFromBitfield(bits);
    }

    private final ThinkingLevel thinkingLevelFromWire(String raw) {
        Object obj = null;
        if (raw.length() == 0) {
            return null;
        }
        Iterable $this$firstOrNull$iv = ThinkingLevel.getEntries();
        for (Object element$iv : $this$firstOrNull$iv) {
            ThinkingLevel it = (ThinkingLevel) element$iv;
            if (StringsKt.equals(it.name(), raw, true)) {
                obj = element$iv;
                break;
            }
        }
        return (ThinkingLevel) obj;
    }
}
