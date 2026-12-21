package com.openminis.app.provider.openai;

import android.util.Base64;
import android.util.Log;
import androidx.autofill.HintConstants;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.core.app.NotificationCompat;
import androidx.core.view.MotionEventCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import coil.util.Utils;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.model.OpenAiCompatModel;
import com.mibot.core.model.ResponsesModel;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.InterfacesKt;
import com.mibot.core.uistate.PageDialog;
import com.mibot.core.verify.Verifier;
import com.openminis.app.data.FastModePrefs;
import com.openminis.app.data.SpeedTiers;
import com.openminis.app.data.model.AgentContentPart;
import com.openminis.app.data.model.AgentToolDefinition;
import com.openminis.app.data.model.AgentToolParam;
import com.openminis.app.data.model.AgentTypesKt;
import com.openminis.app.data.model.LLMError;
import com.openminis.app.data.model.LLMMediaAttachment;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.LLMResponse;
import com.openminis.app.data.model.LLMStreamChunk;
import com.openminis.app.data.model.LLMUsage;
import com.openminis.app.data.model.ModelOverrides;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.model.VoiceModalityKt;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.data.model.WireToolIdMap;
import com.openminis.app.data.session.SessionStorage;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.network.NetworkMonitor;
import com.openminis.app.network.NetworkTagged;
import com.openminis.app.provider.ImageBudget;
import com.openminis.app.provider.JsonExtKt;
import com.openminis.app.provider.LLMProvider;
import com.openminis.app.provider.LLMProviderKt;
import com.openminis.app.provider.MinisUserAgent;
import com.openminis.app.provider.OpenCodeSessionHeader;
import com.openminis.app.provider.TlsFailure;
import com.openminis.app.provider.UserAgentOverrideKt;
import com.openminis.app.provider.thinking.ThinkingResolveContext;
import com.openminis.app.provider.thinking.ThinkingResolveTrace;
import com.openminis.app.provider.thinking.ThinkingRuleResolver;
import com.openminis.app.tools.VisionGroupResolver;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.usage.ProviderUsageParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.json.JsonObject;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OpenAIProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u0000 î\u00012\u00020\u00012\u00020\u0002:\u0004î\u0001ï\u0001B\u009f\u0001\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u001e\u0010\u0005\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\u0016Bg\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\u0017B=\b\u0016\u0012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\u0018J\u000f\u0010;\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\b<J\u0010\u0010[\u001a\u0004\u0018\u00010\u00042\u0006\u0010\\\u001a\u00020\u0004J\u0010\u0010]\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u0004H\u0002J\u0014\u0010_\u001a\u00020`*\u00020`2\u0006\u0010a\u001a\u00020\u0004H\u0002J\u0012\u0010b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\\\u001a\u00020\u0004H\u0002J\u0010\u0010e\u001a\u00020\u00102\u0006\u0010f\u001a\u00020gH\u0016J\u000e\u0010m\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010nJ\u000b\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0004H\u0002Jl\u0010\u0082\u0001\u001a\u00030\u0083\u00012\u000f\u0010\u0084\u0001\u001a\n\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u00012\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00042\u0007\u0010\u0088\u0001\u001a\u00020+2\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u008a\u00012\u000f\u0010\u008b\u0001\u001a\n\u0012\u0005\u0012\u00030\u008c\u00010\u0085\u00012\u000f\u0010\u008d\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u0085\u00012\u0006\u0010f\u001a\u00020gH\u0096@¢\u0006\u0003\u0010\u008f\u0001Jr\u0010\u0090\u0001\u001a\n\u0012\u0005\u0012\u00030\u0092\u00010\u0091\u00012\u000f\u0010\u0084\u0001\u001a\n\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u00012\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00042\u0007\u0010\u0088\u0001\u001a\u00020+2\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u008a\u00012\u000f\u0010\u008b\u0001\u001a\n\u0012\u0005\u0012\u00030\u008c\u00010\u0085\u00012\u000f\u0010\u008d\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u0085\u00012\u0006\u0010f\u001a\u00020gH\u0016¢\u0006\u0003\u0010\u0093\u0001Jr\u0010\u0094\u0001\u001a\n\u0012\u0005\u0012\u00030\u0092\u00010\u0091\u00012\u000f\u0010\u0084\u0001\u001a\n\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u00012\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00042\u0007\u0010\u0088\u0001\u001a\u00020+2\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u008a\u00012\u000f\u0010\u008b\u0001\u001a\n\u0012\u0005\u0012\u00030\u008c\u00010\u0085\u00012\u000f\u0010\u008d\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u0085\u00012\u0006\u0010f\u001a\u00020gH\u0002¢\u0006\u0003\u0010\u0093\u0001JE\u0010\u0095\u0001\u001a\u00030\u0096\u00012\t\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00042\u0007\u0010\u0098\u0001\u001a\u00020\u00042\u0013\u0010\u0099\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\r2\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010PH\u0086@¢\u0006\u0003\u0010\u009b\u0001J\u0007\u0010\u009c\u0001\u001a\u00020\u0010JQ\u0010\u009d\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u009e\u0001\u001a\u00020\u00042\t\b\u0002\u0010\u009f\u0001\u001a\u00020+2\u000b\b\u0002\u0010 \u0001\u001a\u0004\u0018\u00010\u00042\u000b\b\u0002\u0010¡\u0001\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010¢\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u0085\u0001H\u0086@¢\u0006\u0003\u0010£\u0001J\u0014\u0010¤\u0001\u001a\u00020\b2\t\u0010¥\u0001\u001a\u0004\u0018\u00010\bH\u0002JP\u0010¦\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u009e\u0001\u001a\u00020\u00042\u000f\u0010§\u0001\u001a\n\u0012\u0005\u0012\u00030\u008c\u00010\u0085\u00012\t\b\u0002\u0010\u009f\u0001\u001a\u00020+2\u000b\b\u0002\u0010 \u0001\u001a\u0004\u0018\u00010\u00042\u000b\b\u0002\u0010¡\u0001\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0003\u0010¨\u0001J\u0013\u0010©\u0001\u001a\u00030\u0083\u00012\u0007\u0010ª\u0001\u001a\u00020PH\u0002Jz\u0010«\u0001\u001a\u00020P2\u000f\u0010\u0084\u0001\u001a\n\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u00012\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00042\u0007\u0010\u0088\u0001\u001a\u00020+2\u0007\u0010¬\u0001\u001a\u00020\u00102\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u008a\u00012\u000f\u0010\u008b\u0001\u001a\n\u0012\u0005\u0012\u00030\u008c\u00010\u0085\u00012\u0011\b\u0002\u0010\u008d\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u0085\u00012\b\b\u0002\u0010f\u001a\u00020gH\u0000¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J%\u0010¯\u0001\u001a\u00030°\u00012\u0007\u0010±\u0001\u001a\u00020P2\n\u0010²\u0001\u001a\u0005\u0018\u00010\u008a\u0001H\u0002¢\u0006\u0003\u0010³\u0001J\u0013\u0010´\u0001\u001a\u00030°\u00012\u0007\u0010±\u0001\u001a\u00020PH\u0002J\u0014\u0010µ\u0001\u001a\u00030°\u00012\b\u0010¶\u0001\u001a\u00030·\u0001H\u0002J7\u0010¸\u0001\u001a\u00030¹\u00012\u0007\u0010º\u0001\u001a\u00020\u00042\u000b\b\u0002\u0010»\u0001\u001a\u0004\u0018\u00010\u00042\u000b\b\u0002\u0010¼\u0001\u001a\u0004\u0018\u00010\u0004H\u0080@¢\u0006\u0006\b½\u0001\u0010¾\u0001J!\u0010¿\u0001\u001a\u00020`*\u00020`2\u0007\u0010À\u0001\u001a\u00020\u00042\t\u0010Á\u0001\u001a\u0004\u0018\u00010\u0004H\u0002J\r\u0010Â\u0001\u001a\u00020`*\u00020`H\u0002J\u0013\u0010Ã\u0001\u001a\u00030Ä\u00012\u0007\u0010Å\u0001\u001a\u00020PH\u0002J\u0012\u0010Æ\u0001\u001a\u00020\u00042\u0007\u0010Ç\u0001\u001a\u00020\u0004H\u0002J%\u0010È\u0001\u001a\u00030°\u00012\u0007\u0010±\u0001\u001a\u00020P2\u0007\u0010É\u0001\u001a\u00020g2\u0007\u0010\u0088\u0001\u001a\u00020+H\u0002J*\u0010Ê\u0001\u001a\u00020\u00042\u0007\u0010Ç\u0001\u001a\u00020\u00042\u0010\u0010Ë\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0085\u0001H\u0000¢\u0006\u0003\bÌ\u0001J\u001a\u0010Í\u0001\u001a\u00020P2\u000f\u0010\u0084\u0001\u001a\n\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u0001H\u0002J2\u0010Î\u0001\u001a\u00030°\u00012\b\u0010Ï\u0001\u001a\u00030Ð\u00012\u0015\u0010Ñ\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0092\u0001\u0012\u0005\u0012\u00030°\u00010\u0006H\u0082@¢\u0006\u0003\u0010Ò\u0001J\u0013\u0010Ó\u0001\u001a\u00020\u00042\b\u0010Ô\u0001\u001a\u00030Õ\u0001H\u0002J0\u0010Ö\u0001\u001a\u00020P2\b\u0010Ô\u0001\u001a\u00030Õ\u00012\u0007\u0010×\u0001\u001a\u00020\u00042\u0007\u0010Ø\u0001\u001a\u00020\u00102\t\u0010Ù\u0001\u001a\u0004\u0018\u00010\u0004H\u0002Jm\u0010Ú\u0001\u001a\u00020P2\u000f\u0010\u0084\u0001\u001a\n\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u00012\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00042\u0007\u0010\u0088\u0001\u001a\u00020+2\u0007\u0010¬\u0001\u001a\u00020\u00102\u0011\b\u0002\u0010\u008b\u0001\u001a\n\u0012\u0005\u0012\u00030\u008c\u00010\u0085\u00012\u0011\b\u0002\u0010\u008d\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u0085\u00012\b\b\u0002\u0010f\u001a\u00020gH\u0000¢\u0006\u0003\bÛ\u0001J\u001b\u0010Ü\u0001\u001a\u00020\u00042\u0007\u0010Ý\u0001\u001a\u00020\u00042\u0007\u0010Þ\u0001\u001a\u00020\u0004H\u0002J!\u0010ß\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040à\u00012\u0007\u0010á\u0001\u001a\u00020\u0004H\u0002J\u0012\u0010â\u0001\u001a\u00020\u00042\u0007\u0010ã\u0001\u001a\u00020\u0004H\u0002J\u001a\u0010ä\u0001\u001a\u00020\u00042\u000f\u0010\u0084\u0001\u001a\n\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u0001H\u0002J\u0014\u0010å\u0001\u001a\u0004\u0018\u00010\u00042\u0007\u0010É\u0001\u001a\u00020gH\u0002J\u000e\u0010æ\u0001\u001a\u00020P*\u00030\u008e\u0001H\u0002J\u0013\u0010ç\u0001\u001a\u00030Ä\u00012\u0007\u0010Å\u0001\u001a\u00020PH\u0002J\u001c\u0010è\u0001\u001a\u00030é\u00012\u0007\u0010ê\u0001\u001a\u00020+2\u0007\u0010±\u0001\u001a\u00020\u0004H\u0002J\u0014\u0010ë\u0001\u001a\u00030é\u00012\b\u0010ì\u0001\u001a\u00030í\u0001H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0005\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u001a\u0010\t\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u001c\u0010$\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001f\"\u0004\b&\u0010!R\u001c\u0010'\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010!R\u001a\u0010*\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u00100\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u00106\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u00108R(\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\b0\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR&\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR\u001c\u0010F\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u001f\"\u0004\bH\u0010!R(\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\b0\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010@\"\u0004\bK\u0010BR&\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010@\"\u0004\bN\u0010BR4\u0010O\u001a\u001c\u0012\u0004\u0012\u00020P\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\r\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001c\u0010U\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u001f\"\u0004\bW\u0010!R\u001c\u0010X\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u001f\"\u0004\bZ\u0010!R\u0014\u0010c\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u00108R\u0014\u0010h\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bi\u0010-R\u0014\u0010j\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bk\u00108R\u0014\u0010l\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u00108R\u000e\u0010o\u001a\u00020pX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010q\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010\u001f\"\u0004\bs\u0010!R\u0014\u0010t\u001a\u00020p8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bu\u0010vR\u000e\u0010w\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010x\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\by\u00108R\u0014\u0010z\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b{\u00108R\u000e\u0010|\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006ð\u0001"}, d2 = {"Lcom/openminis/app/provider/openai/OpenAIProvider;", "Lcom/openminis/app/provider/LLMProvider;", "Lcom/openminis/app/network/NetworkTagged;", "apiKey", "", "oauthTokenProvider", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "model", "Lcom/openminis/app/data/model/LLMModel;", "basePath", "extraHeaders", "", "codexAccountId", "useResponsesAPI", "", "forceChatCompletions", "customUserAgent", "isAzure", "azureBase", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/openminis/app/data/model/LLMModel;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;ZZLjava/lang/String;ZLjava/lang/String;)V", "(Ljava/lang/String;Lcom/openminis/app/data/model/LLMModel;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/String;ZLjava/lang/String;)V", "(Lkotlin/jvm/functions/Function1;Lcom/openminis/app/data/model/LLMModel;Ljava/lang/String;)V", "Lkotlin/jvm/functions/Function1;", "getModel", "()Lcom/openminis/app/data/model/LLMModel;", "setModel", "(Lcom/openminis/app/data/model/LLMModel;)V", "getCodexAccountId", "()Ljava/lang/String;", "setCodexAccountId", "(Ljava/lang/String;)V", HintConstants.AUTOFILL_HINT_NAME, "getName", "quotaInstanceId", "getQuotaInstanceId", "setQuotaInstanceId", "thinkingRuleInstanceId", "getThinkingRuleInstanceId", "setThinkingRuleInstanceId", "responseIdleTimeoutSec", "", "getResponseIdleTimeoutSec", "()I", "setResponseIdleTimeoutSec", "(I)V", "modelOverrides", "Lcom/openminis/app/data/model/ModelOverrides;", "getModelOverrides", "()Lcom/openminis/app/data/model/ModelOverrides;", "setModelOverrides", "(Lcom/openminis/app/data/model/ModelOverrides;)V", "supportsPriorityProcessing", "getSupportsPriorityProcessing", "()Z", "setSupportsPriorityProcessing", "(Z)V", "resolvedServiceTier", "resolvedServiceTier$app_githubDebug", "isOAuth", "imageExtraBody", "getImageExtraBody", "()Ljava/util/Map;", "setImageExtraBody", "(Ljava/util/Map;)V", "imageExtraHeaders", "getImageExtraHeaders", "setImageExtraHeaders", "imagePathOverride", "getImagePathOverride", "setImagePathOverride", "chatExtraBody", "getChatExtraBody", "setChatExtraBody", "chatExtraHeaders", "getChatExtraHeaders", "setChatExtraHeaders", "perRequestHeaders", "Lorg/json/JSONObject;", "getPerRequestHeaders", "()Lkotlin/jvm/functions/Function1;", "setPerRequestHeaders", "(Lkotlin/jvm/functions/Function1;)V", "sessionId", "getSessionId", "setSessionId", "absoluteEndpointOverride", "getAbsoluteEndpointOverride", "setAbsoluteEndpointOverride", "hostRootURL", "path", "endpointURL", "defaultPath", "applyKeyAuth", "Lokhttp3/Request$Builder;", HelperHandoff.KEY_TOKEN, "azureUrl", "usesChatCompletionsAPI", "getUsesChatCompletionsAPI", "echoesReasoningContent", "thinkingLevel", "Lcom/openminis/app/data/model/ThinkingLevel;", "defaultMaxOutputTokens", "getDefaultMaxOutputTokens", "streamTextIsMonolithic", "getStreamTextIsMonolithic", "isCodexImageModel", "getToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "baseClient", "Lokhttp3/OkHttpClient;", "netTag", "getNetTag", "setNetTag", "client", "getClient", "()Lokhttp3/OkHttpClient;", "isOpenRouter", "keepsKimiToolIds", "getKeepsKimiToolIds", "needsOpenRouterAnthropicCacheControl", "getNeedsOpenRouterAnthropicCacheControl", "isDashScope", "isMistral", "isCerebras", "isXAI", "usesUnifiedReasoningEffort", "explicitOffEffort", "sendMessageClamped", "Lcom/openminis/app/data/model/LLMResponse;", "messages", "", "Lcom/openminis/app/data/model/LLMMessage;", "systemPrompt", "maxTokens", "temperature", "", "imageParts", "Lcom/openminis/app/data/model/LLMMessage$ImagePart;", "tools", "Lcom/openminis/app/data/model/AgentToolDefinition;", "(Ljava/util/List;Ljava/lang/String;ILjava/lang/Double;Ljava/util/List;Ljava/util/List;Lcom/openminis/app/data/model/ThinkingLevel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "streamMessageClamped", "Lkotlinx/coroutines/flow/Flow;", "Lcom/openminis/app/data/model/LLMStreamChunk;", "(Ljava/util/List;Ljava/lang/String;ILjava/lang/Double;Ljava/util/List;Ljava/util/List;Lcom/openminis/app/data/model/ThinkingLevel;)Lkotlinx/coroutines/flow/Flow;", "rawStreamMessage", "rawPassthroughRequest", "Lcom/openminis/app/provider/openai/OpenAIProvider$RawPassthroughResult;", "endpoint", "method", "headers", "bodyObject", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAgnesImageModel", "generateImage", PageDialog.PROMPT, "n", "size", "quality", "referenceImageDataUris", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toJsonValue", "v", "editImage", "images", "(Ljava/lang/String;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseImageGenerationsResult", "json", "buildRequestBody", "stream", "buildRequestBody$app_githubDebug", "(Ljava/util/List;Ljava/lang/String;IZLjava/lang/Double;Ljava/util/List;Ljava/util/List;Lcom/openminis/app/data/model/ThinkingLevel;)Lorg/json/JSONObject;", "mergeModelOverridesBody", "", ChatSearchUnits.BODY, "explicitTemperature", "(Lorg/json/JSONObject;Ljava/lang/Double;)V", "mergeChatExtraBody", "globallyDedupeToolCallIds", "messagesArray", "Lorg/json/JSONArray;", "buildRequest", "Lokhttp3/Request;", "bodyStr", "routingHint", "promptCacheKey", "buildRequest$app_githubDebug", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyProviderHeaders", "requestUrl", "jsonBody", "applyProviderUserAgent", "parseChatCompletionsUsage", "Lcom/openminis/app/data/model/LLMUsage;", "usage", "clampEffortForModel", "effort", "injectThinkingParams", "level", "clampEffort", "values", "clampEffort$app_githubDebug", "buildCodexImageBody", "handleCodexImageStream", "reader", "Ljava/io/BufferedReader;", "emit", "(Ljava/io/BufferedReader;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectImageMime", "data", "", "responsesImageBlock", "mimeType", "supportsImages", "noVisionPlaceholder", "buildResponsesAPIBody", "buildResponsesAPIBody$app_githubDebug", "combineResponsesAPIIds", "callId", "fcId", "splitResponsesAPIIds", "Lkotlin/Pair;", "combined", "capResponsesId", "id", "derivePromptCacheKey", "mapThinkingLevelToResponsesEffort", "toResponsesAPIJson", "parseResponsesAPIUsage", "mapHttpError", "Lcom/openminis/app/data/model/LLMError;", "statusCode", "mapError", "error", "", "Companion", "RawPassthroughResult", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenAIProvider implements LLMProvider, NetworkTagged {
    public static final int CHAT_COMPLETIONS_DEFAULT_MAX_TOKENS = 16384;
    public static final String CODEX_CLIENT_VERSION = "0.159.0";
    public static final String CODEX_ROUTING_HINT_HEADER = "x-codex-routing-hint";
    public static final int RESPONSES_DEFAULT_MAX_TOKENS = 32768;
    private static final long STREAM_TTFB_TIMEOUT_MS = 120000;
    private static final long STREAM_UPLOAD_CAP_MS = 120000;
    private String absoluteEndpointOverride;
    private final String apiKey;
    private final String azureBase;
    private final OkHttpClient baseClient;
    private final String basePath;
    private Map<String, ? extends Object> chatExtraBody;
    private Map<String, String> chatExtraHeaders;
    private String codexAccountId;
    private final String customUserAgent;
    private final Map<String, String> extraHeaders;
    private final boolean forceChatCompletions;
    private Map<String, ? extends Object> imageExtraBody;
    private Map<String, String> imageExtraHeaders;
    private String imagePathOverride;
    private final boolean isAzure;
    private final boolean isCerebras;
    private final boolean isDashScope;
    private final boolean isMistral;
    private final boolean isOpenRouter;
    private final boolean isXAI;
    private LLMModel model;
    private ModelOverrides modelOverrides;
    private final String name;
    private String netTag;
    private final Function1<Continuation<? super String>, Object> oauthTokenProvider;
    private Function1<? super JSONObject, ? extends Map<String, String>> perRequestHeaders;
    private String quotaInstanceId;
    private int responseIdleTimeoutSec;
    private volatile String sessionId;
    private boolean supportsPriorityProcessing;
    private String thinkingRuleInstanceId;
    private final boolean useResponsesAPI;
    private final boolean usesUnifiedReasoningEffort;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Set<String> CODEX_IMAGE_25_MODEL_IDS = SetsKt.setOf((Object[]) new String[]{"gpt-image-2.5-sunburst", "gpt-image-2.5-flare"});
    private static final Set<String> CODEX_IMAGE_MODEL_IDS = SetsKt.plus(SetsKt.setOf("gpt-image-2"), (Iterable) CODEX_IMAGE_25_MODEL_IDS);

    /* JADX INFO: compiled from: OpenAIProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LLMMessage.Role.values().length];
            try {
                iArr[LLMMessage.Role.ASSISTANT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[LLMMessage.Role.USER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ThinkingLevel.values().length];
            try {
                iArr2[ThinkingLevel.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr2[ThinkingLevel.LOW.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[ThinkingLevel.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[ThinkingLevel.HIGH.ordinal()] = 4;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[ThinkingLevel.XHIGH.ordinal()] = 5;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[ThinkingLevel.MAX.ordinal()] = 6;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[ThinkingLevel.ULTRA.ordinal()] = 7;
            } catch (NoSuchFieldError e9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0148  */
    /* JADX WARN: Multi-variable type inference failed */
    private OpenAIProvider(String apiKey, Function1<? super Continuation<? super String>, ? extends Object> function1, LLMModel model, String basePath, Map<String, String> map, String codexAccountId, boolean useResponsesAPI, boolean forceChatCompletions, String customUserAgent, boolean isAzure, String azureBase) {
        boolean z;
        this.apiKey = apiKey;
        this.oauthTokenProvider = function1;
        this.model = model;
        this.basePath = basePath;
        this.extraHeaders = map;
        this.codexAccountId = codexAccountId;
        this.useResponsesAPI = useResponsesAPI;
        this.forceChatCompletions = forceChatCompletions;
        this.customUserAgent = customUserAgent;
        this.isAzure = isAzure;
        this.azureBase = azureBase;
        this.name = "OpenAI";
        this.responseIdleTimeoutSec = 120;
        this.imageExtraBody = MapsKt.emptyMap();
        this.imageExtraHeaders = MapsKt.emptyMap();
        this.chatExtraBody = MapsKt.emptyMap();
        this.chatExtraHeaders = MapsKt.emptyMap();
        this.baseClient = new OkHttpClient.Builder().connectTimeout(30L, TimeUnit.SECONDS).readTimeout(600L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).connectionPool(NetworkMonitor.INSTANCE.getSharedLLMConnectionPool()).eventListenerFactory(new EventListener.Factory() { // from class: com.openminis.app.provider.openai.OpenAIProvider$$ExternalSyntheticLambda5
            @Override // okhttp3.EventListener.Factory
            public final EventListener create(Call call) {
                return OpenAIProvider.baseClient$lambda$3(call);
            }
        }).build();
        this.isOpenRouter = StringsKt.contains$default((CharSequence) this.basePath, (CharSequence) "openrouter.ai", false, 2, (Object) null);
        this.isDashScope = StringsKt.contains$default((CharSequence) this.basePath, (CharSequence) "dashscope", false, 2, (Object) null);
        String lowerCase = this.basePath.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.isMistral = StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "mistral.ai", false, 2, (Object) null);
        String lowerCase2 = this.basePath.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        this.isCerebras = StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "cerebras.ai", false, 2, (Object) null);
        String it = this.basePath.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(it, "toLowerCase(...)");
        this.isXAI = StringsKt.contains$default((CharSequence) it, (CharSequence) "api.x.ai", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) it, (CharSequence) "//x.ai", false, 2, (Object) null);
        if (!this.isAzure) {
            String it2 = this.basePath.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(it2, "toLowerCase(...)");
            z = StringsKt.contains$default((CharSequence) it2, (CharSequence) "volces", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) it2, (CharSequence) "ark.", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) it2, (CharSequence) "api.venice.ai", false, 2, (Object) null);
        }
        this.usesUnifiedReasoningEffort = z;
    }

    /* synthetic */ OpenAIProvider(String str, Function1 function1, LLMModel lLMModel, String str2, Map map, String str3, boolean z, boolean z2, String str4, boolean z3, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function1, (i & 4) != 0 ? LLMModel.INSTANCE.getGpt4oMini() : lLMModel, (i & 8) != 0 ? "https://api.openai.com/v1" : str2, (i & 16) != 0 ? MapsKt.emptyMap() : map, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? false : z, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? false : z3, (i & 1024) != 0 ? null : str5);
    }

    public static final /* synthetic */ JSONObject access$buildCodexImageBody(OpenAIProvider $this, List messages) {
        return $this.buildCodexImageBody(messages);
    }

    public static final /* synthetic */ String access$combineResponsesAPIIds(OpenAIProvider $this, String callId, String fcId) {
        return $this.combineResponsesAPIIds(callId, fcId);
    }

    public static final /* synthetic */ OkHttpClient access$getClient(OpenAIProvider $this) {
        return $this.getClient();
    }

    public static final /* synthetic */ boolean access$getForceChatCompletions$p(OpenAIProvider $this) {
        return $this.forceChatCompletions;
    }

    public static final /* synthetic */ boolean access$getUsesChatCompletionsAPI(OpenAIProvider $this) {
        return $this.getUsesChatCompletionsAPI();
    }

    public static final /* synthetic */ Object access$handleCodexImageStream(OpenAIProvider $this, BufferedReader reader, Function1 emit, Continuation $completion) {
        return $this.handleCodexImageStream(reader, emit, $completion);
    }

    public static final /* synthetic */ boolean access$isCodexImageModel(OpenAIProvider $this) {
        return $this.isCodexImageModel();
    }

    public static final /* synthetic */ boolean access$isOAuth(OpenAIProvider $this) {
        return $this.isOAuth();
    }

    public static final /* synthetic */ LLMError access$mapError(OpenAIProvider $this, Throwable error) {
        return $this.mapError(error);
    }

    public static final /* synthetic */ LLMError access$mapHttpError(OpenAIProvider $this, int statusCode, String body) {
        return $this.mapHttpError(statusCode, body);
    }

    public static final /* synthetic */ LLMUsage access$parseChatCompletionsUsage(OpenAIProvider $this, JSONObject usage) {
        return $this.parseChatCompletionsUsage(usage);
    }

    public static final /* synthetic */ LLMUsage access$parseResponsesAPIUsage(OpenAIProvider $this, JSONObject usage) {
        return $this.parseResponsesAPIUsage(usage);
    }

    @Override // com.openminis.app.provider.LLMProvider
    public ThinkingLevel clampThinkingLevel(ThinkingLevel level) {
        return LLMProvider.DefaultImpls.clampThinkingLevel(this, level);
    }

    @Override // com.openminis.app.provider.LLMProvider
    public int effectiveMaxOutputTokens(LLMModel model) {
        return LLMProvider.DefaultImpls.effectiveMaxOutputTokens(this, model);
    }

    @Override // com.openminis.app.provider.LLMProvider
    public Object sendMessage(List<LLMMessage> list, String systemPrompt, int maxTokens, Double temperature, List<LLMMessage.ImagePart> list2, List<AgentToolDefinition> list3, ThinkingLevel thinkingLevel, Continuation<? super LLMResponse> continuation) {
        return LLMProvider.DefaultImpls.sendMessage(this, list, systemPrompt, maxTokens, temperature, list2, list3, thinkingLevel, continuation);
    }

    @Override // com.openminis.app.provider.LLMProvider
    public Flow<LLMStreamChunk> streamMessage(List<LLMMessage> list, String systemPrompt, int maxTokens, Double temperature, List<LLMMessage.ImagePart> list2, List<AgentToolDefinition> list3, ThinkingLevel thinkingLevel) {
        return LLMProvider.DefaultImpls.streamMessage(this, list, systemPrompt, maxTokens, temperature, list2, list3, thinkingLevel);
    }

    @Override // com.openminis.app.provider.LLMProvider
    public LLMModel getModel() {
        return this.model;
    }

    @Override // com.openminis.app.provider.LLMProvider
    public void setModel(LLMModel lLMModel) {
        Intrinsics.checkNotNullParameter(lLMModel, "<set-?>");
        this.model = lLMModel;
    }

    public final String getCodexAccountId() {
        return this.codexAccountId;
    }

    public final void setCodexAccountId(String str) {
        this.codexAccountId = str;
    }

    @Override // com.openminis.app.provider.LLMProvider
    public String getName() {
        return this.name;
    }

    public final String getQuotaInstanceId() {
        return this.quotaInstanceId;
    }

    public final void setQuotaInstanceId(String str) {
        this.quotaInstanceId = str;
    }

    public final String getThinkingRuleInstanceId() {
        return this.thinkingRuleInstanceId;
    }

    public final void setThinkingRuleInstanceId(String str) {
        this.thinkingRuleInstanceId = str;
    }

    public final int getResponseIdleTimeoutSec() {
        return this.responseIdleTimeoutSec;
    }

    public final void setResponseIdleTimeoutSec(int i) {
        this.responseIdleTimeoutSec = i;
    }

    public final ModelOverrides getModelOverrides() {
        return this.modelOverrides;
    }

    public final void setModelOverrides(ModelOverrides modelOverrides) {
        this.modelOverrides = modelOverrides;
    }

    public final boolean getSupportsPriorityProcessing() {
        return this.supportsPriorityProcessing;
    }

    public final void setSupportsPriorityProcessing(boolean z) {
        this.supportsPriorityProcessing = z;
    }

    public final String resolvedServiceTier$app_githubDebug() {
        if (this.supportsPriorityProcessing && FastModePrefs.INSTANCE.isEnabled()) {
            return "priority";
        }
        return null;
    }

    public /* synthetic */ OpenAIProvider(String str, LLMModel lLMModel, String str2, Map map, boolean z, String str3, boolean z2, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? LLMModel.INSTANCE.getGpt4oMini() : lLMModel, (i & 4) != 0 ? "https://api.openai.com/v1" : str2, (i & 8) != 0 ? MapsKt.emptyMap() : map, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : str3, (i & 64) == 0 ? z2 : false, (i & 128) == 0 ? str4 : null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenAIProvider(String apiKey, LLMModel model, String basePath, Map<String, String> extraHeaders, boolean useResponsesAPI, String customUserAgent, boolean isAzure, String azureBase) {
        this(apiKey, null, model, basePath, extraHeaders, null, useResponsesAPI, false, customUserAgent, isAzure, azureBase, 160, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(basePath, "basePath");
        Intrinsics.checkNotNullParameter(extraHeaders, "extraHeaders");
    }

    public /* synthetic */ OpenAIProvider(Function1 function1, LLMModel lLMModel, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i & 2) != 0 ? LLMModel.INSTANCE.getCodexMini() : lLMModel, (i & 4) != 0 ? null : str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenAIProvider(Function1<? super Continuation<? super String>, ? extends Object> oauthTokenProvider, LLMModel model, String codexAccountId) {
        this(null, oauthTokenProvider, model, null, null, codexAccountId, false, false, null, false, null, 2008, null);
        Intrinsics.checkNotNullParameter(oauthTokenProvider, "oauthTokenProvider");
        Intrinsics.checkNotNullParameter(model, "model");
    }

    /* JADX INFO: compiled from: OpenAIProvider.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nJ#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0002\b\u0014J#\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0002\b\u0018JO\u0010\u001c\u001a\u00020\u001d2\u001c\u0010\u001e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0 \u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001f2\u0006\u0010\u0016\u001a\u00020!2\u0006\u0010\"\u001a\u00020\r2\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0012¢\u0006\u0002\u0010$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/openminis/app/provider/openai/OpenAIProvider$Companion;", "", "<init>", "()V", "CHAT_COMPLETIONS_DEFAULT_MAX_TOKENS", "", "RESPONSES_DEFAULT_MAX_TOKENS", "defaultMaxOutputTokensFor", "chatCompletions", "", "defaultMaxOutputTokensFor$app_githubDebug", "CODEX_IMAGE_25_MODEL_IDS", "", "", "CODEX_IMAGE_MODEL_IDS", "CODEX_CLIENT_VERSION", "CODEX_ROUTING_HINT_HEADER", "codexConversationHeaders", "", "promptCacheKey", "codexConversationHeaders$app_githubDebug", "codexRoutingHint", "model", "serviceTier", "codexRoutingHint$app_githubDebug", "STREAM_TTFB_TIMEOUT_MS", "", "STREAM_UPLOAD_CAP_MS", "oauthOpenAICompat", "Lcom/openminis/app/provider/openai/OpenAIProvider;", "oauthTokenProvider", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/openminis/app/data/model/LLMModel;", "basePath", "extraHeaders", "(Lkotlin/jvm/functions/Function1;Lcom/openminis/app/data/model/LLMModel;Ljava/lang/String;Ljava/util/Map;)Lcom/openminis/app/provider/openai/OpenAIProvider;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int defaultMaxOutputTokensFor$app_githubDebug(boolean chatCompletions) {
            return chatCompletions ? 16384 : 32768;
        }

        public final Map<String, String> codexConversationHeaders$app_githubDebug(String promptCacheKey) {
            String key = promptCacheKey != null ? StringsKt.trim((CharSequence) promptCacheKey).toString() : null;
            if (key == null) {
                key = "";
            }
            return key.length() == 0 ? MapsKt.emptyMap() : MapsKt.linkedMapOf(TuplesKt.to("Session_id", key), TuplesKt.to("Conversation_id", key));
        }

        public final String codexRoutingHint$app_githubDebug(String model, String serviceTier) {
            StringBuilder sb;
            StringBuilder sbAppend;
            String m = model != null ? StringsKt.trim((CharSequence) model).toString() : null;
            if (m == null) {
                m = "";
            }
            if (m.length() == 0) {
                return null;
            }
            String string = serviceTier != null ? StringsKt.trim((CharSequence) serviceTier).toString() : null;
            String tier = string != null ? string : "";
            if (tier.length() == 0) {
                sb = new StringBuilder();
                sbAppend = sb.append("model=").append(m);
            } else {
                sb = new StringBuilder();
                sbAppend = sb.append("model=").append(m).append(";tier=").append(tier);
            }
            return sbAppend.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OpenAIProvider oauthOpenAICompat$default(Companion companion, Function1 function1, LLMModel lLMModel, String str, Map map, int i, Object obj) {
            if ((i & 8) != 0) {
                map = MapsKt.emptyMap();
            }
            return companion.oauthOpenAICompat(function1, lLMModel, str, map);
        }

        public final OpenAIProvider oauthOpenAICompat(Function1<? super Continuation<? super String>, ? extends Object> oauthTokenProvider, LLMModel model, String basePath, Map<String, String> extraHeaders) {
            Intrinsics.checkNotNullParameter(oauthTokenProvider, "oauthTokenProvider");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(basePath, "basePath");
            Intrinsics.checkNotNullParameter(extraHeaders, "extraHeaders");
            return new OpenAIProvider(null, oauthTokenProvider, model, basePath, extraHeaders, null, false, true, null, false, null, 1888, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isOAuth() {
        return this.oauthTokenProvider != null;
    }

    public final Map<String, Object> getImageExtraBody() {
        return this.imageExtraBody;
    }

    public final void setImageExtraBody(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.imageExtraBody = map;
    }

    public final Map<String, String> getImageExtraHeaders() {
        return this.imageExtraHeaders;
    }

    public final void setImageExtraHeaders(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.imageExtraHeaders = map;
    }

    public final String getImagePathOverride() {
        return this.imagePathOverride;
    }

    public final void setImagePathOverride(String str) {
        this.imagePathOverride = str;
    }

    public final Map<String, Object> getChatExtraBody() {
        return this.chatExtraBody;
    }

    public final void setChatExtraBody(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.chatExtraBody = map;
    }

    public final Map<String, String> getChatExtraHeaders() {
        return this.chatExtraHeaders;
    }

    public final void setChatExtraHeaders(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.chatExtraHeaders = map;
    }

    public final Function1<JSONObject, Map<String, String>> getPerRequestHeaders() {
        return this.perRequestHeaders;
    }

    public final void setPerRequestHeaders(Function1<? super JSONObject, ? extends Map<String, String>> function1) {
        this.perRequestHeaders = function1;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public final String getAbsoluteEndpointOverride() {
        return this.absoluteEndpointOverride;
    }

    public final void setAbsoluteEndpointOverride(String str) {
        this.absoluteEndpointOverride = str;
    }

    public final String hostRootURL(String path) {
        String pathPart;
        String strSubstring;
        Intrinsics.checkNotNullParameter(path, "path");
        HttpUrl base = HttpUrl.INSTANCE.parse(this.basePath);
        if (base == null) {
            return null;
        }
        int qIdx = StringsKt.indexOf$default((CharSequence) path, '?', 0, false, 6, (Object) null);
        if (qIdx >= 0) {
            pathPart = path.substring(0, qIdx);
            Intrinsics.checkNotNullExpressionValue(pathPart, "substring(...)");
        } else {
            pathPart = path;
        }
        if (qIdx >= 0) {
            strSubstring = path.substring(qIdx + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
        }
        String queryPart = strSubstring;
        HttpUrl.Builder builder = base.newBuilder().encodedPath(pathPart).fragment(null);
        builder.encodedQuery(queryPart);
        return builder.build().getUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String endpointURL(String defaultPath) {
        String it;
        String abs = this.absoluteEndpointOverride;
        if (abs != null && StringsKt.startsWith$default(abs, "/", false, 2, (Object) null) && (it = hostRootURL(abs)) != null) {
            return it;
        }
        String it2 = this.basePath;
        return it2 + defaultPath;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Request.Builder applyKeyAuth(Request.Builder $this$applyKeyAuth, String token) {
        if (token.length() == 0) {
            return $this$applyKeyAuth;
        }
        return this.isAzure ? $this$applyKeyAuth.header("api-key", token) : $this$applyKeyAuth.header(HttpHeaders.AUTHORIZATION, "Bearer " + token);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String azureUrl(String path) {
        String raw;
        String query;
        String strSubstring;
        String str = this.azureBase;
        if (str != null && (raw = StringsKt.trim((CharSequence) str).toString()) != null) {
            if (!(raw.length() > 0)) {
                raw = null;
            }
            if (raw != null) {
                int qIdx = StringsKt.indexOf$default((CharSequence) raw, '?', 0, false, 6, (Object) null);
                if (qIdx >= 0) {
                    query = raw.substring(qIdx);
                    Intrinsics.checkNotNullExpressionValue(query, "substring(...)");
                } else {
                    query = "";
                }
                if (qIdx >= 0) {
                    strSubstring = raw.substring(0, qIdx);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = raw;
                }
                String p = StringsKt.trimEnd(strSubstring, IOUtils.DIR_SEPARATOR_UNIX);
                if (StringsKt.endsWith$default(p, "/v1", false, 2, (Object) null)) {
                    p = StringsKt.trimEnd(StringsKt.dropLast(p, 3), IOUtils.DIR_SEPARATOR_UNIX);
                }
                if (StringsKt.endsWith$default(p, "/openai", false, 2, (Object) null)) {
                    p = StringsKt.trimEnd(StringsKt.dropLast(p, 7), IOUtils.DIR_SEPARATOR_UNIX);
                }
                String endpointPath = StringsKt.removePrefix(path, (CharSequence) "/");
                return p + "/openai/deployments/" + getModel().getId() + "/" + endpointPath + query;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getUsesChatCompletionsAPI() {
        return this.forceChatCompletions || !(isOAuth() || this.useResponsesAPI);
    }

    @Override // com.openminis.app.provider.LLMProvider
    public boolean echoesReasoningContent(ThinkingLevel thinkingLevel) {
        Intrinsics.checkNotNullParameter(thinkingLevel, "thinkingLevel");
        if (!getUsesChatCompletionsAPI()) {
            return false;
        }
        ThinkingLevel level = clampThinkingLevel(thinkingLevel);
        boolean modelAlwaysReasons = Intrinsics.areEqual((Object) getModel().getSupportsReasoning(), (Object) true);
        Boolean supportsReasoning = getModel().getSupportsReasoning();
        boolean modelMayReason = supportsReasoning != null ? supportsReasoning.booleanValue() : true;
        return (level.isEnabled() || modelAlwaysReasons) && modelMayReason && !this.isMistral && !this.isCerebras;
    }

    @Override // com.openminis.app.provider.LLMProvider
    public int getDefaultMaxOutputTokens() {
        return INSTANCE.defaultMaxOutputTokensFor$app_githubDebug(getUsesChatCompletionsAPI());
    }

    @Override // com.openminis.app.provider.LLMProvider
    public boolean getStreamTextIsMonolithic() {
        return getUsesChatCompletionsAPI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCodexImageModel() {
        return isOAuth() && CODEX_IMAGE_MODEL_IDS.contains(getModel().getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getToken(Continuation<? super String> continuation) throws LLMError.InvalidApiKey {
        Function1<Continuation<? super String>, Object> function1 = this.oauthTokenProvider;
        if (function1 != null) {
            return function1.invoke(continuation);
        }
        String str = this.apiKey;
        if (str != null) {
            return str;
        }
        throw new LLMError.InvalidApiKey(null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EventListener baseClient$lambda$3(Call it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new OkHttpNetTraceListener();
    }

    @Override // com.openminis.app.network.NetworkTagged
    public String getNetTag() {
        return this.netTag;
    }

    @Override // com.openminis.app.network.NetworkTagged
    public void setNetTag(String str) {
        this.netTag = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OkHttpClient getClient() {
        return NetworkHttp.INSTANCE.client(getNetTag(), this.baseClient);
    }

    private final boolean getKeepsKimiToolIds() {
        String lowerCase = this.basePath.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "moonshot", false, 2, (Object) null)) {
            String lowerCase2 = getModel().getId().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (!StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "kimi", false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    private final boolean getNeedsOpenRouterAnthropicCacheControl() {
        if (!this.isOpenRouter) {
            return false;
        }
        String lowerCase = getModel().getId().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.startsWith$default(lowerCase, "anthropic/", false, 2, (Object) null);
    }

    private final String explicitOffEffort() {
        if (this.isAzure) {
            return null;
        }
        String base = this.basePath.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(base, "toLowerCase(...)");
        if (StringsKt.startsWith$default(base, "https://api.openai.com", false, 2, (Object) null)) {
            return VoiceRole.NONE;
        }
        String lid = getModel().getId().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lid, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) base, (CharSequence) "volces", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) base, (CharSequence) "ark.", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lid, (CharSequence) "seed-", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lid, (CharSequence) "doubao", false, 2, (Object) null)) {
            return "minimal";
        }
        return null;
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.openai.OpenAIProvider$sendMessageClamped$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenAIProvider.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/model/LLMResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.openai.OpenAIProvider$sendMessageClamped$2", f = "OpenAIProvider.kt", i = {0, 0, 0, 0}, l = {886}, m = "invokeSuspend", n = {"textBuf", "stopReason", "usage", SessionStorage.MEDIA_DIR}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C16712 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LLMResponse>, Object> {
        final /* synthetic */ List<LLMMessage.ImagePart> $imageParts;
        final /* synthetic */ int $maxTokens;
        final /* synthetic */ List<LLMMessage> $messages;
        final /* synthetic */ String $systemPrompt;
        final /* synthetic */ Double $temperature;
        final /* synthetic */ ThinkingLevel $thinkingLevel;
        final /* synthetic */ List<AgentToolDefinition> $tools;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16712(List<LLMMessage> list, String str, int i, Double d, List<LLMMessage.ImagePart> list2, List<AgentToolDefinition> list3, ThinkingLevel thinkingLevel, Continuation<? super C16712> continuation) {
            super(2, continuation);
            this.$messages = list;
            this.$systemPrompt = str;
            this.$maxTokens = i;
            this.$temperature = d;
            this.$imageParts = list2;
            this.$tools = list3;
            this.$thinkingLevel = thinkingLevel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OpenAIProvider.this.new C16712(this.$messages, this.$systemPrompt, this.$maxTokens, this.$temperature, this.$imageParts, this.$tools, this.$thinkingLevel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LLMResponse> continuation) {
            return ((C16712) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            final StringBuilder textBuf;
            final Ref.ObjectRef stopReason;
            final Ref.ObjectRef usage;
            List media;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    textBuf = new StringBuilder();
                    stopReason = new Ref.ObjectRef();
                    usage = new Ref.ObjectRef();
                    final List media2 = new ArrayList();
                    this.L$0 = textBuf;
                    this.L$1 = stopReason;
                    this.L$2 = usage;
                    this.L$3 = media2;
                    this.label = 1;
                    if (OpenAIProvider.this.streamMessage(this.$messages, this.$systemPrompt, this.$maxTokens, this.$temperature, this.$imageParts, this.$tools, this.$thinkingLevel).collect(new FlowCollector() { // from class: com.openminis.app.provider.openai.OpenAIProvider.sendMessageClamped.2.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((LLMStreamChunk) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(LLMStreamChunk lLMStreamChunk, Continuation<? super Unit> continuation) {
                            if (lLMStreamChunk instanceof LLMStreamChunk.Text) {
                                textBuf.append(((LLMStreamChunk.Text) lLMStreamChunk).getText());
                            } else if (lLMStreamChunk instanceof LLMStreamChunk.Usage) {
                                usage.element = (T) ((LLMStreamChunk.Usage) lLMStreamChunk).getUsage();
                            } else if (lLMStreamChunk instanceof LLMStreamChunk.Finished) {
                                stopReason.element = (T) ((LLMStreamChunk.Finished) lLMStreamChunk).getStopReason();
                            } else if (lLMStreamChunk instanceof LLMStreamChunk.MediaAttachment) {
                                Boxing.boxBoolean(media2.add(((LLMStreamChunk.MediaAttachment) lLMStreamChunk).getAttachment()));
                            }
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    media = media2;
                    break;
                    break;
                case 1:
                    media = (List) this.L$3;
                    usage = (Ref.ObjectRef) this.L$2;
                    stopReason = (Ref.ObjectRef) this.L$1;
                    textBuf = (StringBuilder) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String string = textBuf.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new LLMResponse(string, (String) stopReason.element, (LLMUsage) usage.element, media);
        }
    }

    @Override // com.openminis.app.provider.LLMProvider
    public Object sendMessageClamped(List<LLMMessage> list, String systemPrompt, int maxTokens, Double temperature, List<LLMMessage.ImagePart> list2, List<AgentToolDefinition> list3, ThinkingLevel thinkingLevel, Continuation<? super LLMResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C16712(list, systemPrompt, maxTokens, temperature, list2, list3, thinkingLevel, null), continuation);
    }

    @Override // com.openminis.app.provider.LLMProvider
    public Flow<LLMStreamChunk> streamMessageClamped(List<LLMMessage> messages, String systemPrompt, int maxTokens, Double temperature, List<LLMMessage.ImagePart> imageParts, List<AgentToolDefinition> tools, ThinkingLevel thinkingLevel) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(imageParts, "imageParts");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(thinkingLevel, "thinkingLevel");
        return LLMProviderKt.failOnSilentEmptyCompletion(rawStreamMessage(messages, systemPrompt, maxTokens, temperature, imageParts, tools, thinkingLevel), getName());
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.openai.OpenAIProvider$rawStreamMessage$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAIProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/openminis/app/data/model/LLMStreamChunk;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.openai.OpenAIProvider$rawStreamMessage$1", f = "OpenAIProvider.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, MotionEventCompat.AXIS_RELATIVE_Y, MotionEventCompat.AXIS_RELATIVE_Y, MotionEventCompat.AXIS_RELATIVE_Y, MotionEventCompat.AXIS_RELATIVE_Y, MotionEventCompat.AXIS_RELATIVE_Y, MotionEventCompat.AXIS_RELATIVE_Y, MotionEventCompat.AXIS_RELATIVE_Y, MotionEventCompat.AXIS_RELATIVE_Y, MotionEventCompat.AXIS_RELATIVE_Y, MotionEventCompat.AXIS_RELATIVE_Y, MotionEventCompat.AXIS_RELATIVE_Y, MotionEventCompat.AXIS_RELATIVE_Y}, l = {985, 1173, 1183, 1240, 1266, 1268, 1276, 1278, 1377, 1382, 1396, 1408, 1435, 1612, 1671, 1691, 1710, 1712, 1734, 1742, 1774, 1785, 1787, 1795, 1812, 1849, 1851, 1854, 1856, 1924}, m = "invokeSuspend", n = {"$this$callbackFlow", ChatSearchUnits.BODY, "requestedServiceTier", "bodyStr", "$this$callbackFlow", NotificationCompat.CATEGORY_CALL, "response", "reader", "$this$callbackFlow", "requestedServiceTier", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "sawReasoningDelta", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "sawNonBlankText", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "sseEventCount", "sentFinished", "$this$callbackFlow", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "fin", "sseEventCount", "$this$callbackFlow", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "sseEventCount", "$this$callbackFlow", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "sseEventCount", "$this$callbackFlow", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "sseEventCount", "$this$callbackFlow", "requestedServiceTier", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "sawReasoningDelta", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "sawNonBlankText", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "line", "sseEventCount", "sentFinished", "isResponsesAPI", "$this$callbackFlow", "requestedServiceTier", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "sawReasoningDelta", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "sawNonBlankText", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "line", "sseEventCount", "sentFinished", "isResponsesAPI", "$this$callbackFlow", "requestedServiceTier", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "sawReasoningDelta", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "sawNonBlankText", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "line", "itemId", "sseEventCount", "sentFinished", "isResponsesAPI", "$this$callbackFlow", "requestedServiceTier", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "sawReasoningDelta", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "sawNonBlankText", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "line", "sseEventCount", "sentFinished", "isResponsesAPI", "$this$callbackFlow", "requestedServiceTier", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "sawReasoningDelta", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "sawNonBlankText", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "line", "sseEventCount", "sentFinished", "isResponsesAPI", "$this$callbackFlow", "requestedServiceTier", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "sawReasoningDelta", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "sawNonBlankText", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "line", "sseEventCount", "sentFinished", "isResponsesAPI", "$this$callbackFlow", "requestedServiceTier", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "sawReasoningDelta", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "sawNonBlankText", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "line", NotificationCompat.CATEGORY_EVENT, "choice", "delta", "d", "sseEventCount", "sentFinished", "isResponsesAPI", "$this$callbackFlow", "requestedServiceTier", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "sawReasoningDelta", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "sawNonBlankText", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "line", NotificationCompat.CATEGORY_EVENT, "choice", "delta", "sseEventCount", "sentFinished", "isResponsesAPI", "$this$callbackFlow", "requestedServiceTier", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "sawReasoningDelta", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "sawNonBlankText", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "line", NotificationCompat.CATEGORY_EVENT, "choice", "delta", "out", "sseEventCount", "sentFinished", "isResponsesAPI", "$this$callbackFlow", "requestedServiceTier", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "sawReasoningDelta", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "sawNonBlankText", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "line", NotificationCompat.CATEGORY_EVENT, "choice", "delta", "sseEventCount", "sentFinished", "isResponsesAPI", "$this$callbackFlow", "requestedServiceTier", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "sawReasoningDelta", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "sawNonBlankText", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "line", NotificationCompat.CATEGORY_EVENT, "choice", "toolCalls", "acc", "sseEventCount", "sentFinished", "isResponsesAPI", "i", "$this$callbackFlow", "requestedServiceTier", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "sawReasoningDelta", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "sawNonBlankText", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "line", NotificationCompat.CATEGORY_EVENT, "choice", "toolCalls", "sseEventCount", "sentFinished", "isResponsesAPI", "i", "$this$callbackFlow", "requestedServiceTier", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "sawReasoningDelta", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "sawNonBlankText", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "line", "sseEventCount", "sentFinished", "isResponsesAPI", "$this$callbackFlow", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "fin", "sseEventCount", "sentFinished", "$this$callbackFlow", NotificationCompat.CATEGORY_CALL, "response", "reader", "toolCallAccumulators", "responsesToolCalls", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "sseEventCount", "sentFinished", "$this$callbackFlow", NotificationCompat.CATEGORY_CALL, "response", "reader", "responsesToolCalls", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "sseEventCount", "sentFinished", "$this$callbackFlow", NotificationCompat.CATEGORY_CALL, "response", "reader", "responsesToolCalls", "reasoningAccum", "sawReasoningField", "thinkParser", "contentLen", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "sseEventCount", "sentFinished", "$this$callbackFlow", NotificationCompat.CATEGORY_CALL, "response", "reader", "reasoningAccum", "sawReasoningField", "contentLen", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "fin", "sseEventCount", "$this$callbackFlow", NotificationCompat.CATEGORY_CALL, "response", "reader", "reasoningAccum", "sawReasoningField", "contentLen", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "sseEventCount", "$this$callbackFlow", NotificationCompat.CATEGORY_CALL, "response", "reader", "contentLen", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "sseEventCount", "$this$callbackFlow", NotificationCompat.CATEGORY_CALL, "response", "reader", "contentLen", "reasoningLen", "encryptedReasoningChunks", "toolCallEventCount", "sawFinishReason", "sawUsageBlock", "finishReason", "sseEventCount"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$24", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super LLMStreamChunk>, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<LLMMessage.ImagePart> $imageParts;
        final /* synthetic */ int $maxTokens;
        final /* synthetic */ List<LLMMessage> $messages;
        final /* synthetic */ String $systemPrompt;
        final /* synthetic */ Double $temperature;
        final /* synthetic */ ThinkingLevel $thinkingLevel;
        final /* synthetic */ List<AgentToolDefinition> $tools;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$17;
        Object L$18;
        Object L$19;
        Object L$2;
        Object L$20;
        Object L$21;
        Object L$22;
        Object L$23;
        Object L$24;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(List<LLMMessage> list, String str, int i, Double d, List<LLMMessage.ImagePart> list2, List<AgentToolDefinition> list3, ThinkingLevel thinkingLevel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$messages = list;
            this.$systemPrompt = str;
            this.$maxTokens = i;
            this.$temperature = d;
            this.$imageParts = list2;
            this.$tools = list3;
            this.$thinkingLevel = thinkingLevel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = OpenAIProvider.this.new AnonymousClass1(this.$messages, this.$systemPrompt, this.$maxTokens, this.$temperature, this.$imageParts, this.$tools, this.$thinkingLevel, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super LLMStreamChunk> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Not initialized variable reg: 16, insn: 0x00f9: MOVE (r4 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('$this$callbackFlow' kotlinx.coroutines.channels.ProducerScope)]) = (r16 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('sseEventCount' int)]), block:B:16:0x00ee */
        /* JADX WARN: Not initialized variable reg: 25, insn: 0x0f36: MOVE (r4 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('$result' java.lang.Object)]) = (r25 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('sseEventCount' int)]), block:B:109:0x0f2a */
        /* JADX WARN: Not initialized variable reg: 25, insn: 0x10eb: MOVE (r4 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('$result' java.lang.Object)]) = (r25 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('sseEventCount' int)]), block:B:119:0x10d4 */
        /* JADX WARN: Not initialized variable reg: 29, insn: 0x11f6: MOVE (r13 I:??[OBJECT, ARRAY]) = (r29 I:??[OBJECT, ARRAY] A[D('reader' java.io.BufferedReader)]), block:B:127:0x11f4 */
        /* JADX WARN: Not initialized variable reg: 29, insn: 0x120a: MOVE (r13 I:??[OBJECT, ARRAY]) = (r29 I:??[OBJECT, ARRAY] A[D('reader' java.io.BufferedReader)]), block:B:129:0x11ff */
        /* JADX WARN: Not initialized variable reg: 30, insn: 0x11f8: MOVE (r14 I:??[OBJECT, ARRAY]) = (r30 I:??[OBJECT, ARRAY] A[D('response' okhttp3.Response)]), block:B:127:0x11f4 */
        /* JADX WARN: Not initialized variable reg: 30, insn: 0x120c: MOVE (r50 I:??[OBJECT, ARRAY]) = (r30 I:??[OBJECT, ARRAY] A[D('response' okhttp3.Response)]), block:B:129:0x11ff */
        /* JADX WARN: Not initialized variable reg: 30, insn: 0x12a5: MOVE (r13 I:??[OBJECT, ARRAY]) = (r30 I:??[OBJECT, ARRAY] A[D('reader' java.io.BufferedReader)]), block:B:134:0x12a5 */
        /* JADX WARN: Not initialized variable reg: 31, insn: 0x10de: MOVE (r10 I:??[OBJECT, ARRAY] A[D('$this$callbackFlow' kotlinx.coroutines.channels.ProducerScope)]) = (r31 I:??[OBJECT, ARRAY] A[D('reasoningLen' kotlin.jvm.internal.Ref$IntRef)]), block:B:119:0x10d4 */
        /* JADX WARN: Not initialized variable reg: 31, insn: 0x120e: MOVE (r7 I:??[OBJECT, ARRAY]) = (r31 I:??[OBJECT, ARRAY] A[D('call' okhttp3.Call)]), block:B:129:0x11ff */
        /* JADX WARN: Not initialized variable reg: 31, insn: 0x12a7: MOVE (r14 I:??[OBJECT, ARRAY]) = (r31 I:??[OBJECT, ARRAY] A[D('response' okhttp3.Response)]), block:B:134:0x12a5 */
        /* JADX WARN: Not initialized variable reg: 31, insn: 0x1351: MOVE (r13 I:??[OBJECT, ARRAY]) = (r31 I:??[OBJECT, ARRAY] A[D('reader' java.io.BufferedReader)]), block:B:141:0x1351 */
        /* JADX WARN: Not initialized variable reg: 32, insn: 0x0f38: MOVE (r10 I:??[OBJECT, ARRAY] A[D('$this$callbackFlow' kotlinx.coroutines.channels.ProducerScope)]) = (r32 I:??[OBJECT, ARRAY] A[D('reasoningLen' kotlin.jvm.internal.Ref$IntRef)]), block:B:109:0x0f2a */
        /* JADX WARN: Not initialized variable reg: 32, insn: 0x1353: MOVE (r14 I:??[OBJECT, ARRAY]) = (r32 I:??[OBJECT, ARRAY] A[D('response' okhttp3.Response)]), block:B:141:0x1351 */
        /* JADX WARN: Not initialized variable reg: 33, insn: 0x10e0: MOVE (r14 I:??[OBJECT, ARRAY]) = (r33 I:??[OBJECT, ARRAY] A[D('contentLen' kotlin.jvm.internal.Ref$IntRef)]), block:B:119:0x10d4 */
        /* JADX WARN: Not initialized variable reg: 34, insn: 0x0f3a: MOVE (r14 I:??[OBJECT, ARRAY]) = (r34 I:??[OBJECT, ARRAY] A[D('contentLen' kotlin.jvm.internal.Ref$IntRef)]), block:B:109:0x0f2a */
        /* JADX WARN: Not initialized variable reg: 40, insn: 0x10cc: MOVE (r13 I:??[OBJECT, ARRAY]) = (r40 I:??[OBJECT, ARRAY] A[D('reader' java.io.BufferedReader)]), block:B:117:0x10c9 */
        /* JADX WARN: Not initialized variable reg: 40, insn: 0x10e2: MOVE (r13 I:??[OBJECT, ARRAY]) = (r40 I:??[OBJECT, ARRAY] A[D('reader' java.io.BufferedReader)]), block:B:119:0x10d4 */
        /* JADX WARN: Not initialized variable reg: 41, insn: 0x0f21: MOVE (r13 I:??[OBJECT, ARRAY]) = (r41 I:??[OBJECT, ARRAY] A[D('reader' java.io.BufferedReader)]), block:B:107:0x0f1e */
        /* JADX WARN: Not initialized variable reg: 41, insn: 0x0f3c: MOVE (r13 I:??[OBJECT, ARRAY]) = (r41 I:??[OBJECT, ARRAY] A[D('reader' java.io.BufferedReader)]), block:B:109:0x0f2a */
        /* JADX WARN: Not initialized variable reg: 41, insn: 0x10ce: MOVE (r14 I:??[OBJECT, ARRAY]) = (r41 I:??[OBJECT, ARRAY] A[D('response' okhttp3.Response)]), block:B:117:0x10c9 */
        /* JADX WARN: Not initialized variable reg: 41, insn: 0x10e4: MOVE (r50 I:??[OBJECT, ARRAY]) = (r41 I:??[OBJECT, ARRAY] A[D('response' okhttp3.Response)]), block:B:119:0x10d4 */
        /* JADX WARN: Not initialized variable reg: 42, insn: 0x0f23: MOVE (r14 I:??[OBJECT, ARRAY]) = (r42 I:??[OBJECT, ARRAY] A[D('response' okhttp3.Response)]), block:B:107:0x0f1e */
        /* JADX WARN: Not initialized variable reg: 42, insn: 0x0f3e: MOVE (r50 I:??[OBJECT, ARRAY]) = (r42 I:??[OBJECT, ARRAY] A[D('response' okhttp3.Response)]), block:B:109:0x0f2a */
        /* JADX WARN: Not initialized variable reg: 42, insn: 0x10e6: MOVE (r7 I:??[OBJECT, ARRAY]) = (r42 I:??[OBJECT, ARRAY] A[D('call' okhttp3.Call)]), block:B:119:0x10d4 */
        /* JADX WARN: Not initialized variable reg: 43, insn: 0x0f40: MOVE (r7 I:??[OBJECT, ARRAY]) = (r43 I:??[OBJECT, ARRAY] A[D('call' okhttp3.Call)]), block:B:109:0x0f2a */
        /* JADX WARN: Not initialized variable reg: 45, insn: 0x0ac6: MOVE (r13 I:??[OBJECT, ARRAY]) = (r45 I:??[OBJECT, ARRAY] A[D('reader' java.io.BufferedReader)]), block:B:84:0x0ac3 */
        /* JADX WARN: Not initialized variable reg: 46, insn: 0x0ac8: MOVE (r14 I:??[OBJECT, ARRAY]) = (r46 I:??[OBJECT, ARRAY] A[D('response' okhttp3.Response)]), block:B:84:0x0ac3 */
        /* JADX WARN: Not initialized variable reg: 46, insn: 0x0bde: MOVE (r13 I:??[OBJECT, ARRAY]) = (r46 I:??[OBJECT, ARRAY] A[D('reader' java.io.BufferedReader)]), block:B:91:0x0bdb */
        /* JADX WARN: Not initialized variable reg: 47, insn: 0x0be0: MOVE (r14 I:??[OBJECT, ARRAY]) = (r47 I:??[OBJECT, ARRAY] A[D('response' okhttp3.Response)]), block:B:91:0x0bdb */
        /* JADX WARN: Unreachable blocks removed: 2, instructions: 15 */
        /* JADX WARN: Unreachable blocks removed: 2, instructions: 17 */
        /* JADX WARN: Unreachable blocks removed: 2, instructions: 20 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1201:0x3cc9 -> B:1700:0x535f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1685:0x5289 -> B:2709:0x5297). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1699:0x5327 -> B:1700:0x535f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1840:0x5a33 -> B:1841:0x5a44). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1898:0x5c54 -> B:1899:0x5c66). Please report as a decompilation issue!!! */
        /*  JADX ERROR: Type inference failed
            jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 270121. Try increasing type updates limit count.
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r112) {
            /*
                Method dump skipped, instruction units count: 27012
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.provider.openai.OpenAIProvider.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$6(ProducerScope $$this$callbackFlow, LLMStreamChunk chunk) {
            $$this$callbackFlow.mo14678trySendJP2dKIU(chunk);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$7(Call $call, Response $response) {
            try {
                $call.cancel();
            } catch (Exception e) {
            }
            try {
                $response.close();
            } catch (Exception e2) {
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.provider.openai.OpenAIProvider$rawStreamMessage$1$ToolCallAccumulator, reason: from toString */
        /* JADX INFO: compiled from: OpenAIProvider.kt */
        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\f\b\u0002\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\r\u0010\u001a\u001a\u00060\u0006j\u0002`\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J:\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\f\b\u0002\u0010\u0005\u001a\u00060\u0006j\u0002`\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u0015\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"com/openminis/app/provider/openai/OpenAIProvider$rawStreamMessage$1$ToolCallAccumulator", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "args", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "started", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;Z)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getName", "setName", "getArgs", "()Ljava/lang/StringBuilder;", "getStarted", "()Z", "setStarted", "(Z)V", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;Z)Lcom/openminis/app/provider/openai/OpenAIProvider$rawStreamMessage$1$ToolCallAccumulator;", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ToolCallAccumulator {
            private final StringBuilder args;
            private String id;
            private String name;
            private boolean started;

            public static /* synthetic */ ToolCallAccumulator copy$default(ToolCallAccumulator toolCallAccumulator, String str, String str2, StringBuilder sb, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = toolCallAccumulator.id;
                }
                if ((i & 2) != 0) {
                    str2 = toolCallAccumulator.name;
                }
                if ((i & 4) != 0) {
                    sb = toolCallAccumulator.args;
                }
                if ((i & 8) != 0) {
                    z = toolCallAccumulator.started;
                }
                return toolCallAccumulator.copy(str, str2, sb, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final StringBuilder getArgs() {
                return this.args;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getStarted() {
                return this.started;
            }

            public final ToolCallAccumulator copy(String id, String name, StringBuilder args, boolean started) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(args, "args");
                return new ToolCallAccumulator(id, name, args, started);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ToolCallAccumulator)) {
                    return false;
                }
                ToolCallAccumulator toolCallAccumulator = (ToolCallAccumulator) other;
                return Intrinsics.areEqual(this.id, toolCallAccumulator.id) && Intrinsics.areEqual(this.name, toolCallAccumulator.name) && Intrinsics.areEqual(this.args, toolCallAccumulator.args) && this.started == toolCallAccumulator.started;
            }

            public int hashCode() {
                return (((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.args.hashCode()) * 31) + Boolean.hashCode(this.started);
            }

            public String toString() {
                return "ToolCallAccumulator(id=" + this.id + ", name=" + this.name + ", args=" + ((Object) this.args) + ", started=" + this.started + ")";
            }

            public ToolCallAccumulator(String id, String name, StringBuilder args, boolean started) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(args, "args");
                this.id = id;
                this.name = name;
                this.args = args;
                this.started = started;
            }

            public /* synthetic */ ToolCallAccumulator(String str, String str2, StringBuilder sb, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? new StringBuilder() : sb, (i & 8) != 0 ? false : z);
            }

            public final StringBuilder getArgs() {
                return this.args;
            }

            public final String getId() {
                return this.id;
            }

            public final String getName() {
                return this.name;
            }

            public final boolean getStarted() {
                return this.started;
            }

            public final void setId(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.id = str;
            }

            public final void setName(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.name = str;
            }

            public final void setStarted(boolean z) {
                this.started = z;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.provider.openai.OpenAIProvider$rawStreamMessage$1$ResponsesToolCallAccumulator, reason: from toString */
        /* JADX INFO: compiled from: OpenAIProvider.kt */
        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\f\b\u0002\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\r\u0010\u001a\u001a\u00060\u0006j\u0002`\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J:\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\f\b\u0002\u0010\u0005\u001a\u00060\u0006j\u0002`\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u0015\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"com/openminis/app/provider/openai/OpenAIProvider$rawStreamMessage$1$ResponsesToolCallAccumulator", "", "callId", "", HintConstants.AUTOFILL_HINT_NAME, "args", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "started", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;Z)V", "getCallId", "()Ljava/lang/String;", "setCallId", "(Ljava/lang/String;)V", "getName", "setName", "getArgs", "()Ljava/lang/StringBuilder;", "getStarted", "()Z", "setStarted", "(Z)V", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;Z)Lcom/openminis/app/provider/openai/OpenAIProvider$rawStreamMessage$1$ResponsesToolCallAccumulator;", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ResponsesToolCallAccumulator {
            private final StringBuilder args;
            private String callId;
            private String name;
            private boolean started;

            public static /* synthetic */ ResponsesToolCallAccumulator copy$default(ResponsesToolCallAccumulator responsesToolCallAccumulator, String str, String str2, StringBuilder sb, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = responsesToolCallAccumulator.callId;
                }
                if ((i & 2) != 0) {
                    str2 = responsesToolCallAccumulator.name;
                }
                if ((i & 4) != 0) {
                    sb = responsesToolCallAccumulator.args;
                }
                if ((i & 8) != 0) {
                    z = responsesToolCallAccumulator.started;
                }
                return responsesToolCallAccumulator.copy(str, str2, sb, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCallId() {
                return this.callId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final StringBuilder getArgs() {
                return this.args;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getStarted() {
                return this.started;
            }

            public final ResponsesToolCallAccumulator copy(String callId, String name, StringBuilder args, boolean started) {
                Intrinsics.checkNotNullParameter(callId, "callId");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(args, "args");
                return new ResponsesToolCallAccumulator(callId, name, args, started);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ResponsesToolCallAccumulator)) {
                    return false;
                }
                ResponsesToolCallAccumulator responsesToolCallAccumulator = (ResponsesToolCallAccumulator) other;
                return Intrinsics.areEqual(this.callId, responsesToolCallAccumulator.callId) && Intrinsics.areEqual(this.name, responsesToolCallAccumulator.name) && Intrinsics.areEqual(this.args, responsesToolCallAccumulator.args) && this.started == responsesToolCallAccumulator.started;
            }

            public int hashCode() {
                return (((((this.callId.hashCode() * 31) + this.name.hashCode()) * 31) + this.args.hashCode()) * 31) + Boolean.hashCode(this.started);
            }

            public String toString() {
                return "ResponsesToolCallAccumulator(callId=" + this.callId + ", name=" + this.name + ", args=" + ((Object) this.args) + ", started=" + this.started + ")";
            }

            public ResponsesToolCallAccumulator(String callId, String name, StringBuilder args, boolean started) {
                Intrinsics.checkNotNullParameter(callId, "callId");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(args, "args");
                this.callId = callId;
                this.name = name;
                this.args = args;
                this.started = started;
            }

            public /* synthetic */ ResponsesToolCallAccumulator(String str, String str2, StringBuilder sb, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? new StringBuilder() : sb, (i & 8) != 0 ? false : z);
            }

            public final StringBuilder getArgs() {
                return this.args;
            }

            public final String getCallId() {
                return this.callId;
            }

            public final String getName() {
                return this.name;
            }

            public final boolean getStarted() {
                return this.started;
            }

            public final void setCallId(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.callId = str;
            }

            public final void setName(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.name = str;
            }

            public final void setStarted(boolean z) {
                this.started = z;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$34(StackTraceElement it) {
            return it.getClassName() + "." + it.getMethodName() + ":" + it.getLineNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$35(Call $call, Response $response) {
            try {
                $call.cancel();
            } catch (Exception e) {
            }
            try {
                $response.close();
            } catch (Exception e2) {
            }
            return Unit.INSTANCE;
        }
    }

    private final Flow<LLMStreamChunk> rawStreamMessage(List<LLMMessage> messages, String systemPrompt, int maxTokens, Double temperature, List<LLMMessage.ImagePart> imageParts, List<AgentToolDefinition> tools, ThinkingLevel thinkingLevel) {
        return FlowKt.callbackFlow(new AnonymousClass1(messages, systemPrompt, maxTokens, temperature, imageParts, tools, thinkingLevel, null));
    }

    /* JADX INFO: compiled from: OpenAIProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/provider/openai/OpenAIProvider$RawPassthroughResult;", "", "data", "", NotificationCompat.CATEGORY_STATUS, "", "contentType", "", ImagesContract.URL, "<init>", "([BILjava/lang/String;Ljava/lang/String;)V", "getData", "()[B", "getStatus", "()I", "getContentType", "()Ljava/lang/String;", "getUrl", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RawPassthroughResult {
        public static final int $stable = 8;
        private final String contentType;
        private final byte[] data;
        private final int status;
        private final String url;

        public RawPassthroughResult(byte[] data, int status, String contentType, String url) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(url, "url");
            this.data = data;
            this.status = status;
            this.contentType = contentType;
            this.url = url;
        }

        public final byte[] getData() {
            return this.data;
        }

        public final int getStatus() {
            return this.status;
        }

        public final String getContentType() {
            return this.contentType;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.openai.OpenAIProvider$rawPassthroughRequest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenAIProvider.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/provider/openai/OpenAIProvider$RawPassthroughResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.openai.OpenAIProvider$rawPassthroughRequest$2", f = "OpenAIProvider.kt", i = {0, 0, 0}, l = {1984}, m = "invokeSuspend", n = {ImagesContract.URL, "verb", "builder"}, s = {"L$0", "L$1", "L$2"})
    static final class C16702 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RawPassthroughResult>, Object> {
        final /* synthetic */ JSONObject $bodyObject;
        final /* synthetic */ String $endpoint;
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ String $method;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ OpenAIProvider this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16702(String str, OpenAIProvider openAIProvider, String str2, JSONObject jSONObject, Map<String, String> map, Continuation<? super C16702> continuation) {
            super(2, continuation);
            this.$endpoint = str;
            this.this$0 = openAIProvider;
            this.$method = str2;
            this.$bodyObject = jSONObject;
            this.$headers = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16702(this.$endpoint, this.this$0, this.$method, this.$bodyObject, this.$headers, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RawPassthroughResult> continuation) {
            return ((C16702) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws LLMError.ProviderError, IOException, LLMError.InvalidApiKey {
            String url;
            Request.Builder builder;
            Object $result;
            String url2;
            String url3;
            String strJoinToString$default;
            byte[] bArrBytes;
            Iterator<String> itKeys;
            Sequence sequenceAsSequence;
            Sequence sequenceSorted;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (this.$endpoint != null && StringsKt.startsWith$default(this.$endpoint, "/", false, 2, (Object) null)) {
                        url = this.this$0.hostRootURL(this.$endpoint);
                        if (url == null) {
                            throw new LLMError.ProviderError("Invalid passthrough endpoint: " + this.$endpoint, null, 2, null);
                        }
                    } else {
                        url = this.$endpoint != null ? this.this$0.basePath + "/" + StringsKt.trimStart(this.$endpoint, IOUtils.DIR_SEPARATOR_UNIX) : this.this$0.endpointURL("/chat/completions");
                    }
                    String verb = this.$method.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(verb, "toUpperCase(...)");
                    builder = new Request.Builder().url(url);
                    if (!Intrinsics.areEqual(verb, ShareTarget.METHOD_GET) && this.$bodyObject != null) {
                        final MediaType jsonMediaType = MediaType.INSTANCE.get("application/json");
                        String string = this.$bodyObject.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        final byte[] bodyBytes = string.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bodyBytes, "getBytes(...)");
                        builder.method(verb, new RequestBody() { // from class: com.openminis.app.provider.openai.OpenAIProvider$rawPassthroughRequest$2$requestBody$1
                            @Override // okhttp3.RequestBody
                            /* JADX INFO: renamed from: contentType, reason: from getter */
                            public MediaType get$jsonMediaType() {
                                return jsonMediaType;
                            }

                            @Override // okhttp3.RequestBody
                            public long contentLength() {
                                return bodyBytes.length;
                            }

                            @Override // okhttp3.RequestBody
                            public void writeTo(BufferedSink sink) throws IOException {
                                Intrinsics.checkNotNullParameter(sink, "sink");
                                sink.write(bodyBytes);
                            }
                        });
                    } else {
                        builder.method(verb, null);
                    }
                    this.L$0 = url;
                    this.L$1 = verb;
                    this.L$2 = builder;
                    this.label = 1;
                    Object token = this.this$0.getToken(this);
                    if (token == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = token;
                    url2 = url;
                    url3 = verb;
                    break;
                    break;
                case 1:
                    $result = obj;
                    Request.Builder builder2 = (Request.Builder) this.L$2;
                    url3 = (String) this.L$1;
                    url2 = (String) this.L$0;
                    ResultKt.throwOnFailure($result);
                    builder = builder2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String token2 = (String) $result;
            this.this$0.applyKeyAuth(builder, token2);
            builder.header(HttpHeaders.CONTENT_TYPE, "application/json");
            OpenAIProvider openAIProvider = this.this$0;
            JSONObject jSONObject = this.$bodyObject;
            openAIProvider.applyProviderHeaders(builder, url2, jSONObject != null ? jSONObject.toString() : null);
            this.this$0.applyProviderUserAgent(builder);
            for (Map.Entry<String, String> entry : this.$headers.entrySet()) {
                String k = entry.getKey();
                String v = entry.getValue();
                builder.header(k, v);
            }
            AppLogger appLogger = AppLogger.INSTANCE;
            JSONObject jSONObject2 = this.$bodyObject;
            if (jSONObject2 == null || (itKeys = jSONObject2.keys()) == null || (sequenceAsSequence = SequencesKt.asSequence(itKeys)) == null || (sequenceSorted = SequencesKt.sorted(sequenceAsSequence)) == null || (strJoinToString$default = SequencesKt.joinToString$default(sequenceSorted, ",", null, null, 0, null, null, 62, null)) == null) {
                strJoinToString$default = "";
            }
            appLogger.info("OpenAIProvider", "[ModelUseRoute] route=raw-passthrough method=" + url3 + " url=" + url2 + " bodyKeys=[" + strJoinToString$default + "] headerOverrides=[" + CollectionsKt.joinToString$default(CollectionsKt.sorted(this.$headers.keySet()), ",", null, null, 0, null, null, 62, null) + "]");
            Response response = this.this$0.getClient().newCall(builder.build()).execute();
            Response response2 = response;
            try {
                Response resp = response2;
                ResponseBody responseBodyBody = resp.body();
                if (responseBodyBody == null || (bArrBytes = responseBodyBody.bytes()) == null) {
                    bArrBytes = new byte[0];
                }
                RawPassthroughResult rawPassthroughResult = new RawPassthroughResult(bArrBytes, resp.code(), Response.header$default(resp, HttpHeaders.CONTENT_TYPE, null, 2, null), url2);
                CloseableKt.closeFinally(response2, null);
                return rawPassthroughResult;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(response2, th);
                    throw th2;
                }
            }
        }
    }

    public final Object rawPassthroughRequest(String endpoint, String method, Map<String, String> map, JSONObject bodyObject, Continuation<? super RawPassthroughResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C16702(endpoint, this, method, bodyObject, map, null), continuation);
    }

    public final boolean isAgnesImageModel() {
        if (StringsKt.contains((CharSequence) this.basePath, (CharSequence) "agnes-ai", true)) {
            return true;
        }
        String lowerCase = getModel().getId().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.startsWith$default(lowerCase, "agnes-image", false, 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object generateImage$default(OpenAIProvider openAIProvider, String str, int i, String str2, String str3, List list, Continuation continuation, int i2, Object obj) {
        return openAIProvider.generateImage(str, (i2 & 2) != 0 ? 1 : i, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? CollectionsKt.emptyList() : list, continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.openai.OpenAIProvider$generateImage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenAIProvider.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/model/LLMResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.openai.OpenAIProvider$generateImage$2", f = "OpenAIProvider.kt", i = {}, l = {2048}, m = "invokeSuspend", n = {}, s = {})
    static final class C16692 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LLMResponse>, Object> {
        final /* synthetic */ int $n;
        final /* synthetic */ String $prompt;
        final /* synthetic */ String $quality;
        final /* synthetic */ List<String> $referenceImageDataUris;
        final /* synthetic */ String $size;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16692(String str, int i, String str2, String str3, List<String> list, Continuation<? super C16692> continuation) {
            super(2, continuation);
            this.$prompt = str;
            this.$n = i;
            this.$size = str2;
            this.$quality = str3;
            this.$referenceImageDataUris = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OpenAIProvider.this.new C16692(this.$prompt, this.$n, this.$size, this.$quality, this.$referenceImageDataUris, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LLMResponse> continuation) {
            return ((C16692) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x004f  */
        /* JADX WARN: Code duplicated, block: B:49:0x00fb  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r3v25 */
        /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Integer, kotlin.jvm.internal.DefaultConstructorMarker] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object $result;
            Object $result2;
            String abs;
            boolean userSetResponseFormat;
            String responseBody;
            Iterator<Map.Entry<String, Object>> it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r3 = 1;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    $result = obj;
                    this.label = 1;
                    Object token = OpenAIProvider.this.getToken(this);
                    if (token == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result2 = token;
                    break;
                    break;
                case 1:
                    $result2 = obj;
                    ResultKt.throwOnFailure($result2);
                    $result = $result2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String token2 = (String) $result2;
            String imagePath = OpenAIProvider.this.getImagePathOverride();
            Object obj2 = null;
            if (imagePath == null) {
                imagePath = "/images/generations";
            } else {
                if (!(!StringsKt.isBlank(imagePath))) {
                    imagePath = null;
                }
                if (imagePath == null) {
                    imagePath = "/images/generations";
                }
            }
            String abs2 = OpenAIProvider.this.getAbsoluteEndpointOverride();
            int i = 2;
            if (abs2 != null && StringsKt.startsWith$default(abs2, "/", false, 2, (Object) null)) {
                abs = OpenAIProvider.this.hostRootURL(abs2);
                if (abs == null) {
                    abs = OpenAIProvider.this.basePath + imagePath;
                }
            } else if (!OpenAIProvider.this.isAzure || (abs = OpenAIProvider.this.azureUrl(imagePath)) == null) {
                abs = OpenAIProvider.this.basePath + imagePath;
            }
            String imagePath2 = abs;
            boolean agnes = OpenAIProvider.this.isAgnesImageModel();
            if (OpenAIProvider.this.getImageExtraBody().containsKey("response_format")) {
                userSetResponseFormat = true;
            } else {
                Object obj3 = OpenAIProvider.this.getImageExtraBody().get("extra_body");
                JSONObject jSONObject = obj3 instanceof JSONObject ? (JSONObject) obj3 : null;
                if (jSONObject != null && jSONObject.has("response_format")) {
                    userSetResponseFormat = true;
                } else {
                    userSetResponseFormat = false;
                }
            }
            int attempt = (agnes || userSetResponseFormat) ? 1 : 0;
            LLMError lastError = null;
            while (attempt <= i) {
                JSONObject jSONObjectPut = new JSONObject().put("model", OpenAIProvider.this.getModel().getId()).put(PageDialog.PROMPT, this.$prompt);
                if (this.$n > r3) {
                    jSONObjectPut.put("n", this.$n);
                }
                String effSize = this.$size;
                if (effSize == null) {
                    if (agnes) {
                        effSize = "1K";
                    } else {
                        effSize = attempt >= i ? "1024x1024" : null;
                    }
                }
                if (effSize != null) {
                    jSONObjectPut.put("size", effSize);
                }
                if (this.$quality != null && !agnes) {
                    jSONObjectPut.put("quality", this.$quality);
                }
                if (attempt == 0) {
                    jSONObjectPut.put("response_format", "b64_json");
                }
                if (agnes) {
                    if (this.$referenceImageDataUris.isEmpty()) {
                        if (!userSetResponseFormat) {
                            jSONObjectPut.put("return_base64", (boolean) r3);
                        }
                    } else {
                        jSONObjectPut.put("extra_body", new JSONObject().put(Verifier.IMAGE, new JSONArray((Collection) this.$referenceImageDataUris)).put("response_format", "b64_json"));
                    }
                }
                Iterator<Map.Entry<String, Object>> it2 = OpenAIProvider.this.getImageExtraBody().entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry<String, Object> next = it2.next();
                    String k = next.getKey();
                    Object v = next.getValue();
                    $result = $result;
                    JSONObject existing = jSONObjectPut.optJSONObject(k);
                    if (existing != null) {
                        it = it2;
                        if (v instanceof JSONObject) {
                            Iterator<String> itKeys = ((JSONObject) v).keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String ik = itKeys.next();
                                existing.put(ik, ((JSONObject) v).get(ik));
                            }
                            it2 = it;
                        }
                    } else {
                        it = it2;
                    }
                    jSONObjectPut.put(k, OpenAIProvider.this.toJsonValue(v));
                    it2 = it;
                }
                Object $result3 = $result;
                if (agnes && jSONObjectPut.has("response_format")) {
                    Object rf = jSONObjectPut.remove("response_format");
                    JSONObject it3 = jSONObjectPut.optJSONObject("extra_body");
                    if (it3 == null) {
                        it3 = new JSONObject();
                        jSONObjectPut.put("extra_body", it3);
                    }
                    if (!it3.has("response_format")) {
                        it3.put("response_format", rf);
                    }
                }
                jSONObjectPut.put("model", OpenAIProvider.this.getModel().getId());
                String bodyStr = jSONObjectPut.toString();
                Intrinsics.checkNotNullExpressionValue(bodyStr, "toString(...)");
                final MediaType jsonMediaType = MediaType.INSTANCE.get("application/json");
                final byte[] bodyBytes = bodyStr.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bodyBytes, "getBytes(...)");
                boolean userSetResponseFormat2 = userSetResponseFormat;
                Request.Builder builder = OpenAIProvider.this.applyKeyAuth(new Request.Builder().url(imagePath2).post(new RequestBody() { // from class: com.openminis.app.provider.openai.OpenAIProvider$generateImage$2$requestBody$1
                    @Override // okhttp3.RequestBody
                    /* JADX INFO: renamed from: contentType, reason: from getter */
                    public MediaType get$jsonMediaType() {
                        return jsonMediaType;
                    }

                    @Override // okhttp3.RequestBody
                    public long contentLength() {
                        return bodyBytes.length;
                    }

                    @Override // okhttp3.RequestBody
                    public void writeTo(BufferedSink sink) throws IOException {
                        Intrinsics.checkNotNullParameter(sink, "sink");
                        sink.write(bodyBytes);
                    }
                }), token2).header(HttpHeaders.CONTENT_TYPE, "application/json");
                OpenAIProvider.this.applyProviderHeaders(builder, imagePath2, bodyStr);
                for (Map.Entry<String, String> entry : OpenAIProvider.this.getImageExtraHeaders().entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    builder.header(key, value);
                }
                OpenAIProvider.this.applyProviderUserAgent(builder);
                Request request = builder.build();
                AppLogger appLogger = AppLogger.INSTANCE;
                String id = OpenAIProvider.this.getModel().getId();
                int i2 = this.$n;
                String str = this.$quality;
                boolean z = agnes;
                String token3 = token2;
                int size = this.$referenceImageDataUris.size();
                boolean agnes2 = agnes;
                Iterator<String> itKeys2 = jSONObjectPut.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                appLogger.info("OpenAIProvider", "[ModelUseRoute] → images/generations url=" + imagePath2 + " model=" + id + " n=" + i2 + " size=" + effSize + " quality=" + str + " attempt=" + attempt + " agnes=" + z + " refs=" + size + " keys=" + CollectionsKt.sorted(SequencesKt.toList(SequencesKt.asSequence(itKeys2))));
                Response response = OpenAIProvider.this.getClient().newCall(request).execute();
                int statusCode = response.code();
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody == null || (responseBody = responseBodyBody.string()) == null) {
                    responseBody = "";
                }
                response.close();
                if (!(200 <= statusCode && statusCode < 300)) {
                    AppLogger.INSTANCE.warning("OpenAIProvider", "[ModelUseRoute] images/generations HTTP " + statusCode + " attempt=" + attempt + " body=" + StringsKt.take(responseBody, 300));
                    LLMError err = OpenAIProvider.this.mapHttpError(statusCode, responseBody);
                    if (((!SetsKt.setOf((Object[]) new Integer[]{Boxing.boxInt(400), Boxing.boxInt(415), Boxing.boxInt(422), Boxing.boxInt(500)}).contains(Boxing.boxInt(statusCode)) || attempt >= 2) ? 0 : 1) == 0) {
                        throw err;
                    }
                    lastError = err;
                    attempt++;
                    r3 = 1;
                    $result = $result3;
                    userSetResponseFormat = userSetResponseFormat2;
                    token2 = token3;
                    agnes = agnes2;
                    obj2 = null;
                    i = 2;
                } else {
                    try {
                        JSONObject json = new JSONObject(responseBody);
                        return OpenAIProvider.this.parseImageGenerationsResult(json);
                    } catch (Exception e) {
                        throw new LLMError.ProviderError("images/generations returned non-JSON body: " + e.getMessage(), null, 2, null);
                    }
                }
            }
            ?? r6 = obj2;
            int i3 = i;
            if (lastError == null) {
                throw new LLMError.ProviderError("images/generations failed", r6, i3, r6);
            }
            throw lastError;
        }
    }

    public final Object generateImage(String prompt, int n, String size, String quality, List<String> list, Continuation<? super LLMResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C16692(prompt, n, size, quality, list, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object toJsonValue(Object v) throws JSONException {
        if (v == null) {
            Object NULL = JSONObject.NULL;
            Intrinsics.checkNotNullExpressionValue(NULL, "NULL");
            return NULL;
        }
        if (!(v instanceof Map)) {
            if (!(v instanceof List)) {
                return v;
            }
            JSONArray a = new JSONArray();
            Iterable $this$forEach$iv = (Iterable) v;
            Iterator it = $this$forEach$iv.iterator();
            while (it.hasNext()) {
                a.put(toJsonValue(it.next()));
            }
            return a;
        }
        JSONObject o = new JSONObject();
        Map $this$forEach$iv2 = (Map) v;
        for (Map.Entry element$iv : $this$forEach$iv2.entrySet()) {
            Object k = element$iv.getKey();
            Object x = element$iv.getValue();
            o.put(String.valueOf(k), toJsonValue(x));
        }
        return o;
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.openai.OpenAIProvider$editImage$2, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAIProvider.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/model/LLMResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.openai.OpenAIProvider$editImage$2", f = "OpenAIProvider.kt", i = {}, l = {2207}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LLMResponse>, Object> {
        final /* synthetic */ List<LLMMessage.ImagePart> $images;
        final /* synthetic */ int $n;
        final /* synthetic */ String $prompt;
        final /* synthetic */ String $quality;
        final /* synthetic */ String $size;
        int label;
        final /* synthetic */ OpenAIProvider this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<LLMMessage.ImagePart> list, OpenAIProvider openAIProvider, String str, int i, String str2, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$images = list;
            this.this$0 = openAIProvider;
            this.$prompt = str;
            this.$n = i;
            this.$size = str2;
            this.$quality = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$images, this.this$0, this.$prompt, this.$n, this.$size, this.$quality, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LLMResponse> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0058  */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws LLMError, IOException {
            Object $result;
            Object $result2;
            String abs;
            int statusCode;
            String responseBody;
            boolean z;
            String strString;
            String string;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = 1;
            ?? r5 = 0;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    $result = obj;
                    if (!this.$images.isEmpty()) {
                        this.label = 1;
                        Object token = this.this$0.getToken(this);
                        if (token == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = token;
                    } else {
                        throw new LLMError.ProviderError("images/edits requires at least one input image", null, 2, null);
                    }
                    break;
                case 1:
                    $result2 = obj;
                    ResultKt.throwOnFailure($result2);
                    $result = $result2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String token2 = (String) $result2;
            String imagePath = this.this$0.getImagePathOverride();
            int i2 = 0;
            if (imagePath == null) {
                imagePath = "/images/edits";
            } else {
                if (!(!StringsKt.isBlank(imagePath))) {
                    imagePath = null;
                }
                if (imagePath == null) {
                    imagePath = "/images/edits";
                }
            }
            String abs2 = this.this$0.getAbsoluteEndpointOverride();
            if (abs2 != null && StringsKt.startsWith$default(abs2, "/", false, 2, (Object) null)) {
                abs = this.this$0.hostRootURL(abs2);
                if (abs == null) {
                    abs = this.this$0.basePath + imagePath;
                }
            } else if (this.this$0.isAzure) {
                abs = this.this$0.azureUrl(imagePath);
                if (abs == null) {
                    abs = this.this$0.basePath + imagePath;
                }
            } else {
                abs = this.this$0.basePath + imagePath;
            }
            String imagePath2 = abs;
            boolean userSetResponseFormat = this.this$0.getImageExtraBody().containsKey("response_format");
            boolean triedWithoutFormat = userSetResponseFormat;
            while (true) {
                MultipartBody.Builder multipart = new MultipartBody.Builder(r5, i, r5).setType(MultipartBody.FORM);
                multipart.addFormDataPart("model", this.this$0.getModel().getId());
                multipart.addFormDataPart(PageDialog.PROMPT, this.$prompt);
                multipart.addFormDataPart("n", String.valueOf(this.$n));
                if (this.$size != null) {
                    multipart.addFormDataPart("size", this.$size);
                }
                if (this.$quality != null) {
                    multipart.addFormDataPart("quality", this.$quality);
                }
                if (!triedWithoutFormat) {
                    multipart.addFormDataPart("response_format", "b64_json");
                }
                Iterator<Map.Entry<String, Object>> it = this.this$0.getImageExtraBody().entrySet().iterator();
                while (true) {
                    String str = "";
                    if (it.hasNext()) {
                        Map.Entry<String, Object> next = it.next();
                        String k = next.getKey();
                        Object v = next.getValue();
                        if (!Intrinsics.areEqual(k, "model")) {
                            if (v != null && (string = v.toString()) != null) {
                                str = string;
                            }
                            multipart.addFormDataPart(k, str);
                        }
                    } else {
                        int i3 = i2;
                        for (LLMMessage.ImagePart img : this.$images) {
                            int idx = i3;
                            i3 += i;
                            String strSubstringAfterLast = StringsKt.substringAfterLast(img.getMimeType(), IOUtils.DIR_SEPARATOR_UNIX, "");
                            if (strSubstringAfterLast.length() == 0) {
                                strSubstringAfterLast = "png";
                            }
                            String ext = strSubstringAfterLast;
                            String fieldName = idx == 0 ? Verifier.IMAGE : "image[]";
                            multipart.addFormDataPart(fieldName, Verifier.IMAGE + idx + "." + ext, RequestBody.Companion.create$default(RequestBody.INSTANCE, img.getData(), MediaType.INSTANCE.get(img.getMimeType()), 0, 0, 6, (Object) null));
                            $result = $result;
                            i = 1;
                        }
                        Object $result3 = $result;
                        Request.Builder builder = this.this$0.applyKeyAuth(new Request.Builder().url(imagePath2).post(multipart.build()), token2);
                        this.this$0.applyProviderHeaders(builder, imagePath2, null);
                        for (Map.Entry<String, String> entry : this.this$0.getImageExtraHeaders().entrySet()) {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            builder.header(key, value);
                        }
                        this.this$0.applyProviderUserAgent(builder);
                        Request request = builder.build();
                        String token3 = token2;
                        AppLogger.INSTANCE.info("OpenAIProvider", "[ModelUseRoute] → images/edits url=" + imagePath2 + " model=" + this.this$0.getModel().getId() + " n=" + this.$n + " size=" + this.$size + " quality=" + this.$quality + " images=" + this.$images.size() + " respFormat=" + (triedWithoutFormat ? "<none>" : "b64_json"));
                        Response response = this.this$0.getClient().newCall(request).execute();
                        statusCode = response.code();
                        ResponseBody responseBodyBody = response.body();
                        if (responseBodyBody != null && (strString = responseBodyBody.string()) != null) {
                            str = strString;
                        }
                        responseBody = str;
                        response.close();
                        if (triedWithoutFormat || statusCode != 400) {
                            z = false;
                        } else {
                            String lowerCase = responseBody.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            z = false;
                            if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "response_format", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) responseBody, (CharSequence) "b64_json", false, 2, (Object) null)) {
                                AppLogger.INSTANCE.info("OpenAIProvider", "[ModelUseRoute] images/edits rejected b64_json — retrying without response_format");
                                triedWithoutFormat = true;
                                i2 = 0;
                                token2 = token3;
                                $result = $result3;
                                i = 1;
                                r5 = 0;
                            }
                        }
                    }
                }
            }
            if (200 <= statusCode && statusCode < 300) {
                z = true;
            }
            if (!z) {
                AppLogger.INSTANCE.warning("OpenAIProvider", "[ModelUseRoute] images/edits HTTP " + statusCode + " body=" + StringsKt.take(responseBody, 300));
                throw this.this$0.mapHttpError(statusCode, responseBody);
            }
            try {
                JSONObject json = new JSONObject(responseBody);
                return this.this$0.parseImageGenerationsResult(json);
            } catch (Exception e) {
                throw new LLMError.ProviderError("images/edits returned non-JSON body: " + e.getMessage(), null, 2, null);
            }
        }
    }

    public final Object editImage(String prompt, List<LLMMessage.ImagePart> list, int n, String size, String quality, Continuation<? super LLMResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(list, this, prompt, n, size, quality, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:63:0x0145  */
    /* JADX WARN: Code duplicated, block: B:72:0x018a  */
    /* JADX WARN: Code duplicated, block: B:73:0x018d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0191  */
    /* JADX WARN: Code duplicated, block: B:91:0x0194 A[SYNTHETIC] */
    public final LLMResponse parseImageGenerationsResult(JSONObject json) throws LLMError.ProviderError {
        JSONArray dataArray;
        int i;
        String mime;
        String revised;
        boolean z;
        byte[] dlBytes;
        String mime2;
        JSONArray dataArray2 = json.optJSONArray("data");
        String str = null;
        if (dataArray2 == null) {
            if (json.has("choices")) {
                throw new LLMError.ProviderError("[404] /images/generations not supported (got chat completions response)", null, 2, null);
            }
            return new LLMResponse("", "end_turn", null, CollectionsKt.emptyList());
        }
        List attachments = new ArrayList();
        List revisedPrompts = new ArrayList();
        int length = dataArray2.length();
        int i2 = 0;
        while (i2 < length) {
            JSONObject item = dataArray2.optJSONObject(i2);
            if (item == null) {
                dataArray = dataArray2;
                i = length;
            } else {
                String strSafeOptString = JsonExtKt.safeOptString(item, "mime_type", "");
                if (strSafeOptString.length() == 0) {
                    strSafeOptString = str;
                }
                String hintMime = strSafeOptString;
                String b64 = JsonExtKt.safeOptString(item, "b64_json", "");
                if (b64.length() > 0) {
                    try {
                        byte[] bytes = Base64.decode(b64, 0);
                        if (hintMime == null) {
                            Intrinsics.checkNotNull(bytes);
                            mime = detectImageMime(bytes);
                        } else {
                            mime = hintMime;
                        }
                        LLMMediaAttachment.MediaType mediaType = LLMMediaAttachment.MediaType.IMAGE;
                        Intrinsics.checkNotNull(bytes);
                        attachments.add(new LLMMediaAttachment(mediaType, mime, bytes));
                        dataArray = dataArray2;
                        i = length;
                    } catch (IllegalArgumentException e) {
                        AppLogger.INSTANCE.warning("OpenAIProvider", "[ModelUseRoute] images/generations b64 decode failed: " + e.getMessage());
                        dataArray = dataArray2;
                        i = length;
                    }
                } else {
                    String urlStr = JsonExtKt.safeOptString(item, ImagesContract.URL, "");
                    if (!(urlStr.length() > 0)) {
                        dataArray = dataArray2;
                        i = length;
                    } else {
                        try {
                            Request dlReq = new Request.Builder().url(urlStr).get().build();
                            Response dlResp = getClient().newCall(dlReq).execute();
                            ResponseBody responseBodyBody = dlResp.body();
                            if (responseBodyBody == null) {
                                dlBytes = null;
                            } else {
                                try {
                                    dlBytes = responseBodyBody.bytes();
                                } catch (Exception e2) {
                                    e = e2;
                                    dataArray = dataArray2;
                                    i = length;
                                    AppLogger.INSTANCE.warning("OpenAIProvider", "[ModelUseRoute] failed to download image from " + urlStr + ": " + e.getMessage());
                                    revised = JsonExtKt.safeOptString(item, "revised_prompt", "");
                                    if (revised.length() > 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        revisedPrompts.add(revised);
                                    }
                                    i2++;
                                    length = i;
                                    dataArray2 = dataArray;
                                    str = null;
                                }
                            }
                            dataArray = dataArray2;
                            i = length;
                            try {
                                String ctMime = Response.header$default(dlResp, HttpHeaders.CONTENT_TYPE, null, 2, null);
                                dlResp.close();
                                if (dlBytes != null) {
                                    if (!(dlBytes.length == 0)) {
                                        if (hintMime == null) {
                                            mime2 = ctMime == null ? detectImageMime(dlBytes) : ctMime;
                                        } else {
                                            mime2 = hintMime;
                                        }
                                        attachments.add(new LLMMediaAttachment(LLMMediaAttachment.MediaType.IMAGE, mime2, dlBytes));
                                    }
                                }
                            } catch (Exception e3) {
                                e = e3;
                                AppLogger.INSTANCE.warning("OpenAIProvider", "[ModelUseRoute] failed to download image from " + urlStr + ": " + e.getMessage());
                            }
                        } catch (Exception e4) {
                            e = e4;
                            dataArray = dataArray2;
                            i = length;
                        }
                    }
                }
                revised = JsonExtKt.safeOptString(item, "revised_prompt", "");
                if (revised.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    revisedPrompts.add(revised);
                }
            }
            i2++;
            length = i;
            dataArray2 = dataArray;
            str = null;
        }
        String text = CollectionsKt.joinToString$default(revisedPrompts, StringUtils.LF, null, null, 0, null, null, 62, null);
        return new LLMResponse(text, "end_turn", null, attachments);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JSONObject buildRequestBody$app_githubDebug$default(OpenAIProvider openAIProvider, List list, String str, int i, boolean z, Double d, List list2, List list3, ThinkingLevel thinkingLevel, int i2, Object obj) {
        List listEmptyList;
        ThinkingLevel thinkingLevel2;
        if ((i2 & 64) == 0) {
            listEmptyList = list3;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        if ((i2 & 128) == 0) {
            thinkingLevel2 = thinkingLevel;
        } else {
            thinkingLevel2 = ThinkingLevel.OFF;
        }
        return openAIProvider.buildRequestBody$app_githubDebug(list, str, i, z, d, list2, listEmptyList, thinkingLevel2);
    }

    /* JADX WARN: Code duplicated, block: B:244:0x083d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v4, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.openminis.app.provider.openai.ChatCompletionsToolPairing] */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v40, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r45v0, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r45v1 */
    /* JADX WARN: Type inference failed for: r45v2 */
    /* JADX WARN: Type inference failed for: r56v0, types: [com.openminis.app.provider.openai.OpenAIProvider] */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r6v1, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r6v16, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r6v2, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r7v43, types: [java.lang.Object, org.json.JSONObject] */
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
    public final JSONObject buildRequestBody$app_githubDebug(List<LLMMessage> messages, String systemPrompt, int maxTokens, boolean stream, Double temperature, List<LLMMessage.ImagePart> imageParts, List<AgentToolDefinition> tools, ThinkingLevel thinkingLevel) throws JSONException {
        int iNextIndex;
        WireToolIdMap wireToolIdMap;
        ?? r6;
        boolean z;
        int i;
        String str;
        int i2;
        int i3;
        JSONObject jSONObject;
        String str2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String str3 = "messages";
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(imageParts, "imageParts");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(thinkingLevel, "thinkingLevel");
        boolean hasImageInput = VoiceModalityKt.getHasImageInput(getModel());
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("model", getModel().getId());
        if (this.isOpenRouter) {
            jSONObject4.put("max_tokens", maxTokens);
        } else {
            jSONObject4.put("max_completion_tokens", maxTokens);
        }
        jSONObject4.put("stream", stream);
        String strResolvedServiceTier$app_githubDebug = resolvedServiceTier$app_githubDebug();
        if (strResolvedServiceTier$app_githubDebug != null) {
            jSONObject4.put("service_tier", strResolvedServiceTier$app_githubDebug);
        }
        if (temperature != null) {
            jSONObject4.put("temperature", temperature.doubleValue());
        }
        if (stream && !this.isOpenRouter) {
            jSONObject4.put("stream_options", new JSONObject().put("include_usage", true));
        }
        if (!this.isMistral) {
            injectThinkingParams(jSONObject4, thinkingLevel, maxTokens);
        }
        if (getNeedsOpenRouterAnthropicCacheControl()) {
            jSONObject4.put("cache_control", new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "ephemeral"));
        }
        if (!tools.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator<AgentToolDefinition> it = tools.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().toOpenAIJson());
            }
            jSONObject4.put("tools", jSONArray);
            jSONObject4.put("tool_choice", DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
        }
        WireToolIdMap wireToolIdMap2 = getKeepsKimiToolIds() ? new WireToolIdMap(OpenAIProvider$buildRequestBody$wireIds$1.INSTANCE) : new WireToolIdMap(null, 1, null);
        JSONArray jSONArray2 = new JSONArray();
        String str4 = InterfacesKt.DESCRIBED_ROLE;
        if (systemPrompt != null) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put(InterfacesKt.DESCRIBED_ROLE, "system");
            jSONObject5.put("content", systemPrompt);
            jSONArray2.put(jSONObject5);
        }
        boolean zAreEqual = Intrinsics.areEqual((Object) getModel().getSupportsReasoning(), (Object) true);
        Boolean supportsReasoning = getModel().getSupportsReasoning();
        boolean zBooleanValue = supportsReasoning != null ? supportsReasoning.booleanValue() : true;
        boolean z2 = this.isMistral || this.isCerebras;
        boolean z3 = (thinkingLevel.isEnabled() || zAreEqual) && zBooleanValue && !z2;
        boolean z4 = z3;
        boolean z5 = z3;
        List<LLMMessage> list = messages;
        ListIterator<LLMMessage> listIterator = list.listIterator(messages.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            List<LLMMessage> list2 = list;
            boolean z6 = zBooleanValue;
            if (listIterator.previous().getRole() == LLMMessage.Role.USER) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
            list = list2;
            zBooleanValue = z6;
        }
        int i4 = iNextIndex;
        Iterator it2 = messages.iterator();
        int i5 = 0;
        ?? r10 = jSONArray2;
        while (it2.hasNext()) {
            int i6 = i5;
            int i7 = i5 + 1;
            LLMMessage lLMMessage = (LLMMessage) it2.next();
            boolean zIsEmpty = lLMMessage.getContentParts().isEmpty();
            String str5 = ImagesContract.URL;
            Iterator it3 = it2;
            String str6 = "";
            boolean z7 = z2;
            String str7 = str3;
            if (zIsEmpty) {
                int i8 = i4;
                wireToolIdMap = wireToolIdMap2;
                r6 = r10;
                z = hasImageInput;
                String str8 = str4;
                ?? jSONObject6 = new JSONObject();
                jSONObject6.put(str8, lLMMessage.getRole().getValue());
                if (z4 && lLMMessage.getRole() == LLMMessage.Role.ASSISTANT) {
                    String reasoningContent = lLMMessage.getReasoningContent();
                    if (reasoningContent != null) {
                        jSONObject6.put("reasoning_content", reasoningContent);
                    } else if (z5) {
                        jSONObject6.put("reasoning_content", "");
                    }
                }
                int i9 = i6;
                int i10 = i8;
                boolean z8 = i9 == i10 && lLMMessage.getRole() == LLMMessage.Role.USER && !imageParts.isEmpty();
                if (z8 || !lLMMessage.getAudioParts().isEmpty()) {
                    ?? jSONArray3 = new JSONArray();
                    if (z8) {
                        for (LLMMessage.ImagePart imagePart : imageParts) {
                            if (z) {
                                i2 = i10;
                                i3 = i9;
                                ImageBudget.UploadImage uploadImagePrepareForUpload = ImageBudget.INSTANCE.prepareForUpload(imagePart.getData(), imagePart.getMimeType());
                                if (uploadImagePrepareForUpload != null) {
                                    JSONObject jSONObject7 = new JSONObject();
                                    jSONObject7.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "image_url");
                                    jSONObject7.put("image_url", new JSONObject().put(str5, uploadImagePrepareForUpload.dataUrl()));
                                    jSONObject = jSONObject7;
                                } else {
                                    jSONObject = new JSONObject();
                                    jSONObject.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
                                    jSONObject.put("text", ImageBudget.UNSENDABLE_IMAGE_PLACEHOLDER);
                                }
                                jSONArray3.put(jSONObject);
                                String strVisionImagePathNote = VisionGroupResolver.INSTANCE.visionImagePathNote(imagePart.getLinuxPath());
                                if (strVisionImagePathNote != null) {
                                    JSONObject jSONObject8 = new JSONObject();
                                    jSONObject8.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
                                    jSONObject8.put("text", strVisionImagePathNote);
                                    jSONArray3.put(jSONObject8);
                                }
                            } else {
                                i2 = i10;
                                i3 = i9;
                                str8 = str8;
                                JSONObject jSONObject9 = new JSONObject();
                                jSONObject9.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
                                String noVisionPlaceholder = imagePart.getNoVisionPlaceholder();
                                if (noVisionPlaceholder == null) {
                                    noVisionPlaceholder = "[Image attached but this model does not support vision input]";
                                }
                                jSONObject9.put("text", noVisionPlaceholder);
                                jSONArray3.put(jSONObject9);
                            }
                            i9 = i3;
                            str5 = str5;
                            i10 = i2;
                            str8 = str8;
                        }
                        i = i10;
                        str = str8;
                    } else {
                        i = i10;
                        str = str8;
                    }
                    Iterator<LLMMessage.AudioPart> it4 = lLMMessage.getAudioParts().iterator();
                    while (it4.hasNext()) {
                        LLMMessage.AudioPart next = it4.next();
                        JSONObject jSONObject10 = new JSONObject();
                        jSONObject10.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "input_audio");
                        JSONObject jSONObject11 = new JSONObject();
                        Iterator<LLMMessage.AudioPart> it5 = it4;
                        jSONObject11.put("data", next.getBase64Data());
                        jSONObject11.put("format", next.getFormat());
                        Unit unit = Unit.INSTANCE;
                        jSONObject10.put("input_audio", jSONObject11);
                        jSONArray3.put(jSONObject10);
                        it4 = it5;
                    }
                    if (z8) {
                        JSONObject jSONObject12 = new JSONObject();
                        jSONObject12.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
                        jSONObject12.put("text", lLMMessage.getContent());
                        jSONArray3.put(jSONObject12);
                    } else if (lLMMessage.getContent().length() > 0) {
                        JSONObject jSONObject13 = new JSONObject();
                        jSONObject13.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
                        jSONObject13.put("text", lLMMessage.getContent());
                        jSONArray3.put(jSONObject13);
                    }
                    jSONObject6.put("content", jSONArray3);
                } else {
                    jSONObject6.put("content", lLMMessage.getContent());
                    i = i10;
                    str = str8;
                }
                r6.put(jSONObject6);
            } else {
                if (lLMMessage.getRole() == LLMMessage.Role.ASSISTANT) {
                    ?? jSONObject14 = new JSONObject();
                    jSONObject14.put(str4, "assistant");
                    if (z4) {
                        String reasoningContent2 = lLMMessage.getReasoningContent();
                        if (reasoningContent2 != null) {
                            jSONObject14.put("reasoning_content", reasoningContent2);
                        } else if (z5) {
                            jSONObject14.put("reasoning_content", "");
                        }
                    }
                    List<AgentContentPart> contentParts = lLMMessage.getContentParts();
                    int i11 = 0;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : contentParts) {
                        List<AgentContentPart> list3 = contentParts;
                        int i12 = i11;
                        if (obj instanceof AgentContentPart.Text) {
                            arrayList.add(obj);
                        }
                        contentParts = list3;
                        i11 = i12;
                    }
                    ArrayList arrayList2 = arrayList;
                    List<AgentContentPart> contentParts2 = lLMMessage.getContentParts();
                    int i13 = 0;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : contentParts2) {
                        List<AgentContentPart> list4 = contentParts2;
                        int i14 = i13;
                        if (obj2 instanceof AgentContentPart.ToolUse) {
                            arrayList3.add(obj2);
                        }
                        contentParts2 = list4;
                        i13 = i14;
                    }
                    ArrayList arrayList4 = arrayList3;
                    if (!arrayList2.isEmpty() || !arrayList4.isEmpty()) {
                        jSONObject14.put("content", CollectionsKt.joinToString$default(arrayList2, "", null, null, 0, null, new Function1() { // from class: com.openminis.app.provider.openai.OpenAIProvider$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return OpenAIProvider.buildRequestBody$lambda$14((AgentContentPart.Text) obj3);
                            }
                        }, 30, null));
                    }
                    if (arrayList4.isEmpty()) {
                        i = i4;
                    } else {
                        ?? jSONArray4 = new JSONArray();
                        Iterator it6 = arrayList4.iterator();
                        while (it6.hasNext()) {
                            AgentContentPart.ToolUse toolUse = (AgentContentPart.ToolUse) it6.next();
                            JSONObject jSONObject15 = new JSONObject();
                            ArrayList arrayList5 = arrayList4;
                            jSONObject15.put("id", wireToolIdMap2.idFor(toolUse.getId()));
                            jSONObject15.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "function");
                            JSONObject jSONObject16 = new JSONObject();
                            int i15 = i4;
                            jSONObject16.put(HintConstants.AUTOFILL_HINT_NAME, toolUse.getName());
                            jSONObject16.put("arguments", toolUse.getInput().toString());
                            Unit unit2 = Unit.INSTANCE;
                            jSONObject15.put("function", jSONObject16);
                            jSONArray4.put(jSONObject15);
                            arrayList2 = arrayList2;
                            arrayList4 = arrayList5;
                            it6 = it6;
                            i4 = i15;
                        }
                        i = i4;
                        jSONObject14.put("tool_calls", jSONArray4);
                    }
                    r10.put(jSONObject14);
                    wireToolIdMap = wireToolIdMap2;
                    r6 = r10;
                    z = hasImageInput;
                    str2 = str4;
                } else {
                    i = i4;
                    if (lLMMessage.getRole() == LLMMessage.Role.USER) {
                        List<AgentContentPart> contentParts3 = lLMMessage.getContentParts();
                        int i16 = 0;
                        ArrayList arrayList6 = new ArrayList();
                        for (Object obj3 : contentParts3) {
                            List<AgentContentPart> list5 = contentParts3;
                            int i17 = i16;
                            if (obj3 instanceof AgentContentPart.ToolResult) {
                                arrayList6.add(obj3);
                            }
                            contentParts3 = list5;
                            i16 = i17;
                        }
                        ArrayList arrayList7 = arrayList6;
                        List<AgentContentPart> contentParts4 = lLMMessage.getContentParts();
                        int i18 = 0;
                        ArrayList arrayList8 = new ArrayList();
                        for (Object obj4 : contentParts4) {
                            List<AgentContentPart> list6 = contentParts4;
                            int i19 = i18;
                            if (obj4 instanceof AgentContentPart.Text) {
                                arrayList8.add(obj4);
                            }
                            contentParts4 = list6;
                            i18 = i19;
                        }
                        ArrayList arrayList9 = arrayList8;
                        List<AgentContentPart> contentParts5 = lLMMessage.getContentParts();
                        int i20 = 0;
                        ArrayList arrayList10 = new ArrayList();
                        for (Object obj5 : contentParts5) {
                            List<AgentContentPart> list7 = contentParts5;
                            int i21 = i20;
                            if (obj5 instanceof AgentContentPart.ImageData) {
                                arrayList10.add(obj5);
                            }
                            contentParts5 = list7;
                            i20 = i21;
                        }
                        ArrayList arrayList11 = arrayList10;
                        ArrayList arrayList12 = new ArrayList();
                        Iterator it7 = arrayList7.iterator();
                        while (true) {
                            arrayList7 = arrayList7;
                            if (!it7.hasNext()) {
                                break;
                            }
                            AgentContentPart.ToolResult toolResult = (AgentContentPart.ToolResult) it7.next();
                            it7 = it7;
                            JSONObject jSONObject17 = new JSONObject();
                            str6 = str6;
                            arrayList9 = arrayList9;
                            jSONObject17.put(str4, "tool");
                            arrayList11 = arrayList11;
                            jSONObject17.put("tool_call_id", wireToolIdMap2.idFor(toolResult.getId()));
                            jSONObject17.put("content", toolResult.getContent());
                            r10.put(jSONObject17);
                            byte[] imageData = toolResult.getImageData();
                            if (imageData != null) {
                                if (!(imageData.length == 0) && hasImageInput) {
                                    ImageBudget.UploadImage uploadImagePrepareForUpload2 = ImageBudget.INSTANCE.prepareForUpload(imageData, toolResult.getImageMimeType());
                                    ?? jSONObject18 = new JSONObject();
                                    jSONObject18.put(str4, "user");
                                    JSONArray jSONArray5 = new JSONArray();
                                    JSONObject jSONObject19 = new JSONObject();
                                    String str9 = str4;
                                    jSONObject19.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
                                    boolean z9 = hasImageInput;
                                    ?? r45 = r10;
                                    WireToolIdMap wireToolIdMap3 = wireToolIdMap2;
                                    jSONObject19.put("text", "[Image returned by " + toolResult.getName() + " (tool_call_id: " + wireToolIdMap2.idFor(toolResult.getId()) + ")]");
                                    jSONArray5.put(jSONObject19);
                                    if (uploadImagePrepareForUpload2 != null) {
                                        JSONObject jSONObject20 = new JSONObject();
                                        jSONObject20.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "image_url");
                                        JSONObject jSONObject21 = new JSONObject();
                                        jSONObject21.put(ImagesContract.URL, uploadImagePrepareForUpload2.dataUrl());
                                        Unit unit3 = Unit.INSTANCE;
                                        jSONObject20.put("image_url", jSONObject21);
                                        jSONObject3 = jSONObject20;
                                    } else {
                                        jSONObject3 = new JSONObject();
                                        jSONObject3.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
                                        jSONObject3.put("text", ImageBudget.UNSENDABLE_IMAGE_PLACEHOLDER);
                                    }
                                    jSONArray5.put(jSONObject3);
                                    Unit unit4 = Unit.INSTANCE;
                                    jSONObject18.put("content", jSONArray5);
                                    arrayList12.add(jSONObject18);
                                    hasImageInput = z9;
                                    str4 = str9;
                                    r10 = r45;
                                    wireToolIdMap2 = wireToolIdMap3;
                                }
                            }
                        }
                        ArrayList arrayList13 = arrayList9;
                        wireToolIdMap = wireToolIdMap2;
                        ArrayList arrayList14 = arrayList11;
                        String str10 = str6;
                        ?? r46 = r10;
                        z = hasImageInput;
                        String str11 = str4;
                        Iterator it8 = arrayList12.iterator();
                        while (it8.hasNext()) {
                            r46.put((JSONObject) it8.next());
                        }
                        ?? r7 = r46;
                        boolean z10 = true;
                        boolean z11 = !arrayList14.isEmpty();
                        if (!z11 && arrayList13.isEmpty()) {
                            str2 = str11;
                            r6 = r7;
                        } else if (z11) {
                            ?? jSONArray6 = new JSONArray();
                            Iterator<AgentContentPart> it9 = lLMMessage.getContentParts().iterator();
                            while (it9.hasNext()) {
                                AgentContentPart next2 = it9.next();
                                if (next2 instanceof AgentContentPart.Text) {
                                    if (((AgentContentPart.Text) next2).getText().length() > 0 ? z10 : false) {
                                        JSONObject jSONObject22 = new JSONObject();
                                        jSONObject22.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
                                        jSONObject22.put("text", ((AgentContentPart.Text) next2).getText());
                                        jSONArray6.put(jSONObject22);
                                    }
                                    Unit unit5 = Unit.INSTANCE;
                                    z11 = z11;
                                    it9 = it9;
                                    arrayList12 = arrayList12;
                                } else if (!(next2 instanceof AgentContentPart.ImageData)) {
                                    z11 = z11;
                                    it9 = it9;
                                    arrayList12 = arrayList12;
                                    Unit unit6 = Unit.INSTANCE;
                                } else if (z) {
                                    ImageBudget.UploadImage uploadImagePrepareForUpload3 = ImageBudget.INSTANCE.prepareForUpload(((AgentContentPart.ImageData) next2).getData(), ((AgentContentPart.ImageData) next2).getMimeType());
                                    if (uploadImagePrepareForUpload3 != null) {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "image_url");
                                        JSONObject jSONObject23 = new JSONObject();
                                        jSONObject23.put(ImagesContract.URL, uploadImagePrepareForUpload3.dataUrl());
                                        Unit unit7 = Unit.INSTANCE;
                                        jSONObject2.put("image_url", jSONObject23);
                                    } else {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
                                        jSONObject2.put("text", ImageBudget.UNSENDABLE_IMAGE_PLACEHOLDER);
                                    }
                                    jSONArray6.put(jSONObject2);
                                } else {
                                    z11 = z11;
                                    it9 = it9;
                                    arrayList12 = arrayList12;
                                    JSONObject jSONObject24 = new JSONObject();
                                    jSONObject24.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
                                    String noVisionPlaceholder2 = ((AgentContentPart.ImageData) next2).getNoVisionPlaceholder();
                                    if (noVisionPlaceholder2 == null) {
                                        noVisionPlaceholder2 = "[Image attached but this model does not support vision input]";
                                    }
                                    jSONObject24.put("text", noVisionPlaceholder2);
                                    jSONArray6.put(jSONObject24);
                                }
                                z11 = z11;
                                it9 = it9;
                                arrayList12 = arrayList12;
                                z10 = true;
                            }
                            ?? jSONObject25 = new JSONObject();
                            str2 = str11;
                            jSONObject25.put(str2, "user");
                            jSONObject25.put("content", jSONArray6);
                            r7.put(jSONObject25);
                            r6 = r7;
                        } else {
                            str2 = str11;
                            JSONObject jSONObject26 = new JSONObject();
                            jSONObject26.put(str2, "user");
                            jSONObject26.put("content", CollectionsKt.joinToString$default(arrayList13, str10, null, null, 0, null, new Function1() { // from class: com.openminis.app.provider.openai.OpenAIProvider$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return OpenAIProvider.buildRequestBody$lambda$31$lambda$30((AgentContentPart.Text) obj6);
                                }
                            }, 30, null));
                            r7.put(jSONObject26);
                            r6 = r7;
                        }
                    } else {
                        wireToolIdMap = wireToolIdMap2;
                        r6 = r10;
                        z = hasImageInput;
                        str2 = str4;
                    }
                }
                Unit unit8 = Unit.INSTANCE;
                str = str2;
            }
            r10 = r6;
            jSONObject4 = jSONObject4;
            it2 = it3;
            i5 = i7;
            z2 = z7;
            str3 = str7;
            i4 = i;
            hasImageInput = z;
            str4 = str;
            wireToolIdMap2 = wireToolIdMap;
        }
        String str12 = str3;
        ?? r8 = r10;
        JSONObject jSONObject27 = jSONObject4;
        globallyDedupeToolCallIds(r8);
        AgentTypesKt.logWireToolIds("chat", wireToolIdMap2);
        ChatCompletionsToolPairing.Result resultSanitize = ChatCompletionsToolPairing.INSTANCE.sanitize(r8);
        if (resultSanitize.getChanged()) {
            Log.w("OpenAIProvider", "[sanitize-chat] repaired outgoing tool pairing: movedReplies=" + resultSanitize.getMovedReplies() + " droppedDuplicateReplies=" + resultSanitize.getDroppedDuplicateReplies() + " droppedOrphanReplies=" + resultSanitize.getDroppedOrphanReplies() + " placeholderCalls=" + resultSanitize.getPlaceholderCalls() + " messages=" + r8.length());
        }
        jSONObject27.put(str12, resultSanitize.getMessages());
        mergeModelOverridesBody(jSONObject27, temperature);
        mergeChatExtraBody(jSONObject27);
        return jSONObject27;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildRequestBody$lambda$14(AgentContentPart.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildRequestBody$lambda$31$lambda$30(AgentContentPart.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    private final void mergeModelOverridesBody(JSONObject body, Double explicitTemperature) throws JSONException {
        Object objM13175constructorimpl;
        Double temperature;
        ModelOverrides o = this.modelOverrides;
        if (o == null) {
            return;
        }
        if (!isOAuth() || this.forceChatCompletions) {
            if (explicitTemperature == null && (temperature = o.getTemperature()) != null) {
                double it = temperature.doubleValue();
                body.put("temperature", it);
            }
            Double topP = o.getTopP();
            if (topP != null) {
                double it2 = topP.doubleValue();
                body.put("top_p", it2);
            }
            JsonObject extra = o.getExtraBodyParams();
            if (extra != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    OpenAIProvider openAIProvider = this;
                    objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(extra.toString()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                JSONObject parsed = (JSONObject) objM13175constructorimpl;
                if (parsed != null) {
                    Iterator<String> itKeys = parsed.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String k = itKeys.next();
                        body.put(k, parsed.get(k));
                    }
                }
            }
            body.put("model", getModel().getId());
        }
    }

    private final void mergeChatExtraBody(JSONObject body) throws JSONException {
        if (this.chatExtraBody.isEmpty()) {
            return;
        }
        if (!isOAuth() || this.forceChatCompletions) {
            for (Map.Entry<String, ? extends Object> entry : this.chatExtraBody.entrySet()) {
                String k = entry.getKey();
                Object v = entry.getValue();
                body.put(k, v == null ? JSONObject.NULL : v);
            }
            body.put("model", getModel().getId());
        }
    }

    private final void globallyDedupeToolCallIds(JSONArray messagesArray) throws JSONException {
        int n;
        String renamedId;
        String renamedId2;
        HashMap seen = new HashMap();
        HashMap renameForPendingResults = new HashMap();
        int renamedCount = 0;
        int n2 = messagesArray.length();
        int i = 0;
        while (i < n2) {
            JSONObject msg = messagesArray.optJSONObject(i);
            if (msg == null) {
                n = n2;
            } else {
                String role = msg.optString(InterfacesKt.DESCRIBED_ROLE);
                int i2 = 1;
                if (Intrinsics.areEqual(role, "assistant")) {
                    JSONArray toolCalls = msg.optJSONArray("tool_calls");
                    if (toolCalls == null) {
                        n = n2;
                    } else {
                        int j = 0;
                        int length = toolCalls.length();
                        while (j < length) {
                            JSONObject call = toolCalls.optJSONObject(j);
                            if (call == null) {
                                n2 = n2;
                            } else {
                                String rawId = call.optString("id", "");
                                Intrinsics.checkNotNull(rawId);
                                if ((rawId.length() == 0 ? i2 : 0) != 0) {
                                    n2 = n2;
                                } else {
                                    Integer num = (Integer) seen.get(rawId);
                                    int used = num != null ? num.intValue() : 0;
                                    if (used == 0) {
                                        renamedId2 = rawId;
                                        seen.put(rawId, Integer.valueOf(i2));
                                    } else {
                                        int n3 = used + 1;
                                        String renamedId3 = AgentTypesKt.wireToolIdWithSuffix(rawId, n3);
                                        seen.put(rawId, Integer.valueOf(n3));
                                        renamedCount++;
                                        call.put("id", renamedId3);
                                        renamedId2 = renamedId3;
                                    }
                                    renameForPendingResults.put(rawId, renamedId2);
                                }
                            }
                            j++;
                            n2 = n2;
                            i2 = 1;
                        }
                        n = n2;
                    }
                } else {
                    n = n2;
                    if (Intrinsics.areEqual(role, "tool")) {
                        String rawId2 = msg.optString("tool_call_id", "");
                        Intrinsics.checkNotNull(rawId2);
                        if (!(rawId2.length() == 0) && (renamedId = (String) renameForPendingResults.get(rawId2)) != null && !Intrinsics.areEqual(renamedId, rawId2)) {
                            msg.put("tool_call_id", renamedId);
                        }
                    }
                }
            }
            i++;
            n2 = n;
        }
        if (renamedCount > 0) {
            Log.w("OpenAIProvider", "[dedupe-tool-call-id] renamed " + renamedCount + " duplicate tool_call_id(s) across messages — likely DB-loaded history or cross-provider switch");
        }
    }

    public static /* synthetic */ Object buildRequest$app_githubDebug$default(OpenAIProvider openAIProvider, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return openAIProvider.buildRequest$app_githubDebug(str, str2, str3, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object buildRequest$app_githubDebug(String str, String str2, String promptCacheKey, Continuation<? super Request> continuation) throws LLMError.InvalidApiKey {
        OpenAIProvider$buildRequest$1 openAIProvider$buildRequest$1;
        OpenAIProvider openAIProvider;
        String routingHint;
        String bodyStr;
        Object token;
        String promptCacheKey2;
        String strAzureUrl;
        if (continuation instanceof OpenAIProvider$buildRequest$1) {
            openAIProvider$buildRequest$1 = (OpenAIProvider$buildRequest$1) continuation;
            if ((openAIProvider$buildRequest$1.label & Integer.MIN_VALUE) != 0) {
                openAIProvider$buildRequest$1.label -= Integer.MIN_VALUE;
            } else {
                openAIProvider$buildRequest$1 = new OpenAIProvider$buildRequest$1(this, continuation);
            }
        } else {
            openAIProvider$buildRequest$1 = new OpenAIProvider$buildRequest$1(this, continuation);
        }
        Object $result = openAIProvider$buildRequest$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (openAIProvider$buildRequest$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                openAIProvider = this;
                routingHint = str2;
                bodyStr = str;
                openAIProvider$buildRequest$1.L$0 = openAIProvider;
                openAIProvider$buildRequest$1.L$1 = bodyStr;
                openAIProvider$buildRequest$1.L$2 = routingHint;
                openAIProvider$buildRequest$1.L$3 = promptCacheKey;
                openAIProvider$buildRequest$1.label = 1;
                token = openAIProvider.getToken(openAIProvider$buildRequest$1);
                if (token == coroutine_suspended) {
                    return coroutine_suspended;
                }
                promptCacheKey2 = promptCacheKey;
                break;
                break;
            case 1:
                promptCacheKey2 = (String) openAIProvider$buildRequest$1.L$3;
                routingHint = (String) openAIProvider$buildRequest$1.L$2;
                bodyStr = (String) openAIProvider$buildRequest$1.L$1;
                openAIProvider = (OpenAIProvider) openAIProvider$buildRequest$1.L$0;
                ResultKt.throwOnFailure($result);
                token = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String token2 = (String) token;
        if (openAIProvider.isOAuth() && !openAIProvider.forceChatCompletions) {
            final MediaType jsonMediaType = MediaType.INSTANCE.get("application/json");
            final byte[] bodyBytes = bodyStr.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bodyBytes, "getBytes(...)");
            Request.Builder builder = new Request.Builder().url("https://chatgpt.com/backend-api/codex/responses").post(new RequestBody() { // from class: com.openminis.app.provider.openai.OpenAIProvider$buildRequest$requestBody$1
                @Override // okhttp3.RequestBody
                /* JADX INFO: renamed from: contentType, reason: from getter */
                public MediaType get$jsonMediaType() {
                    return jsonMediaType;
                }

                @Override // okhttp3.RequestBody
                public long contentLength() {
                    return bodyBytes.length;
                }

                @Override // okhttp3.RequestBody
                public void writeTo(BufferedSink sink) throws IOException {
                    Intrinsics.checkNotNullParameter(sink, "sink");
                    sink.write(bodyBytes);
                }
            }).header(HttpHeaders.AUTHORIZATION, "Bearer " + token2).header("Version", CODEX_CLIENT_VERSION).header("Openai-Beta", "responses=experimental").header(HttpHeaders.USER_AGENT, "codex_cli_rs/0.159.0 (Android; arm64)").header("Originator", "codex_cli_rs");
            String it = openAIProvider.codexAccountId;
            if (it != null) {
                builder.header("Chatgpt-Account-Id", it);
            }
            if (routingHint != null) {
                builder.header(CODEX_ROUTING_HINT_HEADER, routingHint);
            }
            for (Map.Entry<String, String> entry : INSTANCE.codexConversationHeaders$app_githubDebug(promptCacheKey2).entrySet()) {
                String name = entry.getKey();
                String value = entry.getValue();
                builder.header(name, value);
            }
            UserAgentOverrideKt.applyUserAgentOverride(builder, openAIProvider.customUserAgent, null);
            return builder.build();
        }
        String endpointPath = openAIProvider.useResponsesAPI ? "/responses" : "/chat/completions";
        String str3 = openAIProvider.absoluteEndpointOverride;
        if (str3 != null && StringsKt.startsWith$default(str3, "/", false, 2, (Object) null)) {
            strAzureUrl = openAIProvider.endpointURL(endpointPath);
        } else if (openAIProvider.isAzure) {
            strAzureUrl = openAIProvider.azureUrl(endpointPath);
            if (strAzureUrl == null) {
                strAzureUrl = openAIProvider.basePath + endpointPath;
            }
        } else {
            strAzureUrl = openAIProvider.basePath + endpointPath;
        }
        String endpointPath2 = strAzureUrl;
        final MediaType jsonMediaType2 = MediaType.INSTANCE.get("application/json");
        final byte[] bodyBytes2 = bodyStr.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bodyBytes2, "getBytes(...)");
        Request.Builder builder2 = openAIProvider.applyKeyAuth(new Request.Builder().url(endpointPath2).post(new RequestBody() { // from class: com.openminis.app.provider.openai.OpenAIProvider$buildRequest$requestBody$2
            @Override // okhttp3.RequestBody
            /* JADX INFO: renamed from: contentType, reason: from getter */
            public MediaType get$jsonMediaType() {
                return jsonMediaType2;
            }

            @Override // okhttp3.RequestBody
            public long contentLength() {
                return bodyBytes2.length;
            }

            @Override // okhttp3.RequestBody
            public void writeTo(BufferedSink sink) throws IOException {
                Intrinsics.checkNotNullParameter(sink, "sink");
                sink.write(bodyBytes2);
            }
        }), token2).header(HttpHeaders.CONTENT_TYPE, "application/json");
        openAIProvider.applyProviderHeaders(builder2, endpointPath2, bodyStr);
        for (Map.Entry<String, String> entry2 : openAIProvider.chatExtraHeaders.entrySet()) {
            String key = entry2.getKey();
            String value2 = entry2.getValue();
            builder2.header(key, value2);
        }
        openAIProvider.applyProviderUserAgent(builder2);
        return builder2.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Request.Builder applyProviderHeaders(Request.Builder $this$applyProviderHeaders, String requestUrl, String jsonBody) {
        Map<String, String> customHeaders;
        Function1<? super JSONObject, ? extends Map<String, String>> function1;
        Object objM13175constructorimpl;
        for (Map.Entry<String, String> entry : this.extraHeaders.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            $this$applyProviderHeaders.header(key, value);
        }
        if (jsonBody != null && (function1 = this.perRequestHeaders) != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(jsonBody));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            JSONObject parsed = (JSONObject) objM13175constructorimpl;
            if (parsed != null) {
                for (Map.Entry<String, String> entry2 : function1.invoke(parsed).entrySet()) {
                    String key2 = entry2.getKey();
                    String value2 = entry2.getValue();
                    $this$applyProviderHeaders.header(key2, value2);
                }
            }
        }
        for (Map.Entry<String, String> entry3 : OpenCodeSessionHeader.INSTANCE.headersFor(requestUrl, this.sessionId).entrySet()) {
            String key3 = entry3.getKey();
            String value3 = entry3.getValue();
            $this$applyProviderHeaders.header(key3, value3);
        }
        ModelOverrides modelOverrides = this.modelOverrides;
        if (modelOverrides != null && (customHeaders = modelOverrides.getCustomHeaders()) != null) {
            for (Map.Entry<String, String> entry4 : customHeaders.entrySet()) {
                String key4 = entry4.getKey();
                String value4 = entry4.getValue();
                $this$applyProviderHeaders.header(key4, value4);
            }
        }
        return $this$applyProviderHeaders;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Request.Builder applyProviderUserAgent(Request.Builder $this$applyProviderUserAgent) {
        String str;
        String str2 = this.customUserAgent;
        Iterable $this$any$iv = this.extraHeaders.keySet();
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (StringsKt.equals(it, HttpHeaders.USER_AGENT, true)) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            str = null;
        } else {
            str = MinisUserAgent.INSTANCE.getDEFAULT();
        }
        return UserAgentOverrideKt.applyUserAgentOverride($this$applyProviderUserAgent, str2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LLMUsage parseChatCompletionsUsage(JSONObject usage) {
        return ProviderUsageParser.INSTANCE.openAIChat(usage).toLLMUsage();
    }

    private final String clampEffortForModel(String effort) {
        String lid = getModel().getId().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lid, "toLowerCase(...)");
        return (Intrinsics.areEqual(effort, "xhigh") && (StringsKt.contains$default((CharSequence) lid, (CharSequence) "mimo", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lid, (CharSequence) "agnes", false, 2, (Object) null))) ? "high" : effort;
    }

    private final void injectThinkingParams(JSONObject body, ThinkingLevel level, int maxTokens) throws JSONException {
        ThinkingResolveContext ctx = new ThinkingResolveContext(getModel().getId(), this.thinkingRuleInstanceId, getModel().getSupportsReasoning(), getModel().getReasoningEffortValues(), Intrinsics.areEqual((Object) getModel().getDeclaresNoEffortTiers(), (Object) true), level, maxTokens, this.isOpenRouter, this.usesUnifiedReasoningEffort, this.isMistral, this.isDashScope, this.isCerebras, this.isXAI, explicitOffEffort());
        ThinkingResolveTrace trace = ThinkingRuleResolver.INSTANCE.apply(body, ctx);
        AppLogger.INSTANCE.info("Thinking", "[resolve] model=" + getModel().getId() + " level=" + level.name() + StringUtils.SPACE + trace.getLogLine());
    }

    public final String clampEffort$app_githubDebug(String effort, List<String> values) {
        List ladder;
        int want;
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(effort, "effort");
        List<String> list = values;
        if ((list == null || list.isEmpty()) || values.contains(effort) || (want = (ladder = CollectionsKt.listOf((Object[]) new String[]{VoiceRole.NONE, "minimal", "low", "medium", "high", "xhigh", "max"})).indexOf(effort)) < 0) {
            return effort;
        }
        List<String> $this$mapNotNull$iv = values;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$mapNotNull$iv.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv$iv = it.next();
            String v = (String) element$iv$iv$iv;
            int i = ladder.indexOf(v);
            obj = i >= 0 ? TuplesKt.to(Integer.valueOf(i), v) : null;
            if (obj != null) {
                Object it$iv$iv = obj;
                destination$iv$iv.add(it$iv$iv);
            }
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv;
        List declared = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.provider.openai.OpenAIProvider$clampEffort$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it2 = (Pair) t;
                Integer num = (Integer) it2.getFirst();
                Pair it3 = (Pair) t2;
                return ComparisonsKt.compareValues(num, (Integer) it3.getFirst());
            }
        });
        if (declared.isEmpty()) {
            return effort;
        }
        ListIterator iterator$iv = declared.listIterator(declared.size());
        while (iterator$iv.hasPrevious()) {
            Object element$iv = iterator$iv.previous();
            Pair it2 = (Pair) element$iv;
            if (((Number) it2.getFirst()).intValue() <= want) {
                obj = element$iv;
                break;
            }
        }
        Pair pair = (Pair) obj;
        return (pair == null || (str = (String) pair.getSecond()) == null) ? (String) ((Pair) CollectionsKt.first(declared)).getSecond() : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject buildCodexImageBody(List<LLMMessage> messages) throws JSONException {
        String string;
        Object element$iv;
        ListIterator<LLMMessage> listIterator = messages.listIterator(messages.size());
        do {
            string = null;
            if (listIterator.hasPrevious()) {
                element$iv = listIterator.previous();
            } else {
                element$iv = null;
                break;
            }
        } while (!(((LLMMessage) element$iv).getRole() == LLMMessage.Role.USER));
        LLMMessage lastUser = (LLMMessage) element$iv;
        if (lastUser != null) {
            String it = lastUser.getContent();
            string = StringsKt.isBlank(it) ? null : it;
            if (string == null) {
                Iterable $this$filterIsInstance$iv = lastUser.getContentParts();
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterIsInstance$iv) {
                    if (element$iv$iv instanceof AgentContentPart.Text) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                string = StringsKt.trim((CharSequence) CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.SPACE, null, null, 0, null, new Function1() { // from class: com.openminis.app.provider.openai.OpenAIProvider$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OpenAIProvider.buildCodexImageBody$lambda$57$lambda$56((AgentContentPart.Text) obj);
                    }
                }, 30, null)).toString();
            }
        }
        if (string == null) {
            string = "";
        }
        String prompt = string;
        JSONObject $this$buildCodexImageBody_u24lambda_u2459 = new JSONObject();
        $this$buildCodexImageBody_u24lambda_u2459.put("model", "gpt-5.5");
        $this$buildCodexImageBody_u24lambda_u2459.put("instructions", "You are a helpful assistant. Use tools when available.");
        JSONArray jSONArray = new JSONArray();
        JSONObject $this$buildCodexImageBody_u24lambda_u2459_u24lambda_u2458 = new JSONObject();
        $this$buildCodexImageBody_u24lambda_u2459_u24lambda_u2458.put(InterfacesKt.DESCRIBED_ROLE, "user");
        $this$buildCodexImageBody_u24lambda_u2459_u24lambda_u2458.put("content", "Use the image generation tool to create: " + prompt);
        Unit unit = Unit.INSTANCE;
        $this$buildCodexImageBody_u24lambda_u2459.put("input", jSONArray.put($this$buildCodexImageBody_u24lambda_u2459_u24lambda_u2458));
        $this$buildCodexImageBody_u24lambda_u2459.put("store", false);
        JSONObject imageTool = new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "image_generation");
        if (CODEX_IMAGE_25_MODEL_IDS.contains(getModel().getId())) {
            imageTool.put("model", getModel().getId());
        }
        $this$buildCodexImageBody_u24lambda_u2459.put("tools", new JSONArray().put(imageTool));
        $this$buildCodexImageBody_u24lambda_u2459.put("reasoning", new JSONObject().put("effort", "low"));
        $this$buildCodexImageBody_u24lambda_u2459.put("include", new JSONArray());
        $this$buildCodexImageBody_u24lambda_u2459.put("tool_choice", DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
        $this$buildCodexImageBody_u24lambda_u2459.put("parallel_tool_calls", true);
        $this$buildCodexImageBody_u24lambda_u2459.put("stream", true);
        return $this$buildCodexImageBody_u24lambda_u2459;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildCodexImageBody$lambda$57$lambda$56(AgentContentPart.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:142:0x0251  */
    /* JADX WARN: Code duplicated, block: B:160:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:71:0x010a  */
    /* JADX WARN: Code duplicated, block: B:73:0x010d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0120  */
    /* JADX WARN: Code duplicated, block: B:81:0x0134  */
    /* JADX WARN: Code duplicated, block: B:82:0x0136  */
    /* JADX WARN: Code duplicated, block: B:85:0x013a  */
    /* JADX WARN: Code duplicated, block: B:87:0x013d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0141  */
    /* JADX WARN: Code duplicated, block: B:90:0x0155  */
    /* JADX WARN: Code duplicated, block: B:91:0x0158  */
    /* JADX WARN: Code duplicated, block: B:93:0x015c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0160  */
    /* JADX WARN: Code duplicated, block: B:97:0x0168  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r9v21, types: [T, java.lang.String] */
    public final Object handleCodexImageStream(BufferedReader reader, Function1<? super LLMStreamChunk, Unit> function1, Continuation<? super Unit> continuation) throws LLMError.ProviderError, IOException {
        String it;
        JSONObject it2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String it3;
        String it4;
        JSONObject jSONObjectOptJSONObject3;
        T tOptString;
        boolean z;
        Object it5;
        boolean z2;
        Object obj;
        String str;
        Ref.ObjectRef b64Result = new Ref.ObjectRef();
        Ref.ObjectRef revisedPrompt = new Ref.ObjectRef();
        Ref.BooleanRef imageCallFailed = new Ref.BooleanRef();
        Ref.ObjectRef refusalText = new Ref.ObjectRef();
        while (true) {
            String l = reader.readLine();
            if (l != null) {
                if (l != null && StringsKt.startsWith$default(l, "data:", false, 2, (Object) null)) {
                    String it6 = StringsKt.removePrefix(l, (CharSequence) "data:");
                    if (StringsKt.startsWith$default(it6, StringUtils.SPACE, false, 2, (Object) null)) {
                        it6 = StringsKt.removePrefix(it6, (CharSequence) StringUtils.SPACE);
                    }
                    if (!Intrinsics.areEqual(it6, OpenAiCompatModel.STREAM_DONE)) {
                        try {
                            JSONObject event = new JSONObject(it6);
                            String strOptString = event.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                            if (strOptString != null) {
                                switch (strOptString.hashCode()) {
                                    case -1737091636:
                                        if (strOptString.equals("response.output_item.done") && (it2 = event.optJSONObject("item")) != null) {
                                            handleCodexImageStream$scanItem(imageCallFailed, b64Result, revisedPrompt, refusalText, it2);
                                        }
                                        break;
                                    case -633500686:
                                        if (strOptString.equals("response.output_text.done")) {
                                            tOptString = event.optString("text");
                                            Intrinsics.checkNotNull(tOptString);
                                            if (((CharSequence) tOptString).length() > 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (!z) {
                                                tOptString = 0;
                                            }
                                            if (tOptString != 0) {
                                                refusalText.element = tOptString;
                                            } else {
                                                it5 = event.optString("delta");
                                                Intrinsics.checkNotNull(it5);
                                                if (((CharSequence) it5).length() > 0) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                obj = z2 ? it5 : null;
                                                if (obj != null) {
                                                    String str2 = obj;
                                                    str = (String) refusalText.element;
                                                    if (str == null) {
                                                        str = "";
                                                    }
                                                    refusalText.element = str + str2;
                                                }
                                            }
                                        }
                                        break;
                                    case -183760246:
                                        if (strOptString.equals("response.failed")) {
                                            jSONObjectOptJSONObject = event.optJSONObject("response");
                                            if (jSONObjectOptJSONObject != null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("error")) == null || (it3 = jSONObjectOptJSONObject3.optString("message")) == null) {
                                                jSONObjectOptJSONObject2 = event.optJSONObject("error");
                                                if (jSONObjectOptJSONObject2 != null || (it4 = jSONObjectOptJSONObject2.optString("message")) == null) {
                                                    it3 = null;
                                                } else {
                                                    if (!(it4.length() > 0)) {
                                                        it4 = null;
                                                    }
                                                    it3 = it4;
                                                }
                                                if (it3 == null) {
                                                    it3 = "Codex image generation failed";
                                                }
                                            } else {
                                                if (!(it3.length() > 0)) {
                                                    it3 = null;
                                                }
                                                if (it3 == null) {
                                                    jSONObjectOptJSONObject2 = event.optJSONObject("error");
                                                    if (jSONObjectOptJSONObject2 != null) {
                                                        it3 = null;
                                                    } else {
                                                        it3 = null;
                                                    }
                                                    if (it3 == null) {
                                                        it3 = "Codex image generation failed";
                                                    }
                                                }
                                            }
                                            String msg = it3;
                                            throw new LLMError.ProviderError(msg, null, 2, null);
                                        }
                                        break;
                                        break;
                                    case 96784904:
                                        if (strOptString.equals("error")) {
                                            jSONObjectOptJSONObject = event.optJSONObject("response");
                                            if (jSONObjectOptJSONObject != null) {
                                                jSONObjectOptJSONObject2 = event.optJSONObject("error");
                                                if (jSONObjectOptJSONObject2 != null) {
                                                    it3 = null;
                                                } else {
                                                    it3 = null;
                                                }
                                                if (it3 == null) {
                                                    it3 = "Codex image generation failed";
                                                }
                                            } else {
                                                jSONObjectOptJSONObject2 = event.optJSONObject("error");
                                                if (jSONObjectOptJSONObject2 != null) {
                                                    it3 = null;
                                                } else {
                                                    it3 = null;
                                                }
                                                if (it3 == null) {
                                                    it3 = "Codex image generation failed";
                                                }
                                            }
                                            String msg2 = it3;
                                            throw new LLMError.ProviderError(msg2, null, 2, null);
                                        }
                                        break;
                                        break;
                                    case 814923998:
                                        if (strOptString.equals("response.completed") && b64Result.element == 0) {
                                            JSONObject jSONObjectOptJSONObject4 = event.optJSONObject("response");
                                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONArray("output") : null;
                                            if (jSONArrayOptJSONArray != 0) {
                                                int length = jSONArrayOptJSONArray.length();
                                                for (int i = 0; i < length; i++) {
                                                    JSONObject it7 = jSONArrayOptJSONArray.optJSONObject(i);
                                                    if (it7 != null) {
                                                        handleCodexImageStream$scanItem(imageCallFailed, b64Result, revisedPrompt, refusalText, it7);
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    case 1836015944:
                                        if (strOptString.equals("response.output_text.delta")) {
                                            tOptString = event.optString("text");
                                            Intrinsics.checkNotNull(tOptString);
                                            if (((CharSequence) tOptString).length() > 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (!z) {
                                                tOptString = 0;
                                            }
                                            if (tOptString != 0) {
                                                refusalText.element = tOptString;
                                            } else {
                                                it5 = event.optString("delta");
                                                Intrinsics.checkNotNull(it5);
                                                if (((CharSequence) it5).length() > 0) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                if (z2) {
                                                }
                                                if (obj != null) {
                                                    String str3 = obj;
                                                    str = (String) refusalText.element;
                                                    if (str == null) {
                                                        str = "";
                                                    }
                                                    refusalText.element = str + str3;
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        continue;
                                }
                            } else {
                                continue;
                            }
                        } catch (Exception e) {
                        }
                    }
                }
            }
            String b64 = (String) b64Result.element;
            if (b64 != null) {
                try {
                    byte[] bytes = Base64.decode(b64, 0);
                    Intrinsics.checkNotNull(bytes);
                    if (!(bytes.length == 0)) {
                        function1.invoke(new LLMStreamChunk.MediaAttachment(new LLMMediaAttachment(LLMMediaAttachment.MediaType.IMAGE, detectImageMime(bytes), bytes)));
                        function1.invoke(new LLMStreamChunk.Finished("end_turn", null, null, 6, null));
                        return Unit.INSTANCE;
                    }
                } catch (Exception e2) {
                    throw new LLMError.ProviderError("Failed to decode generated image: " + e2.getMessage(), null, 2, null);
                }
            }
            if (!imageCallFailed.element && refusalText.element == 0) {
                throw new LLMError.ProviderError("No image data in Codex response", null, 2, null);
            }
            String str4 = (String) refusalText.element;
            String reason = str4 != null ? StringsKt.trim((CharSequence) str4).toString() : null;
            if (reason != null) {
                String it8 = reason;
                String it9 = !StringsKt.isBlank(it8) ? reason : null;
                if (it9 == null || (it = ": " + it9) == null) {
                    it = ".";
                }
            } else {
                it = ".";
            }
            throw new LLMError.ProviderError("Image generation was rejected by the safety system" + it, null, 2, null);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v7 */
    private static final void handleCodexImageStream$scanItem(Ref.BooleanRef imageCallFailed, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<String> objectRef3, JSONObject item) {
        String str;
        String strOptString = item.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
        if (strOptString != null) {
            switch (strOptString.hashCode()) {
                case -824418901:
                    if (!strOptString.equals("output_text")) {
                        return;
                    }
                    break;
                case 954925063:
                    if (!strOptString.equals("message")) {
                        return;
                    }
                    break;
                case 2033345089:
                    if (strOptString.equals("image_generation_call")) {
                        if (Intrinsics.areEqual(item.optString(NotificationCompat.CATEGORY_STATUS), "failed")) {
                            imageCallFailed.element = true;
                        }
                        T tOptString = item.optString("result");
                        Intrinsics.checkNotNull(tOptString);
                        if (!(((CharSequence) tOptString).length() > 0)) {
                            tOptString = 0;
                        }
                        if (tOptString != 0) {
                            objectRef.element = tOptString;
                        }
                        String it = item.optString("revised_prompt");
                        Intrinsics.checkNotNull(it);
                        str = it.length() > 0 ? it : null;
                        if (str != null) {
                            objectRef2.element = str;
                            return;
                        }
                        return;
                    }
                    return;
            }
            JSONArray content = item.optJSONArray("content");
            if (content == null) {
                String it2 = item.optString("text");
                Intrinsics.checkNotNull(it2);
                str = it2.length() > 0 ? it2 : null;
                if (str != null) {
                    objectRef3.element = str;
                    return;
                }
                return;
            }
            int length = content.length();
            for (int i = 0; i < length; i++) {
                JSONObject c = content.optJSONObject(i);
                if (c != null) {
                    String strOptString2 = c.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    if (StringsKt.contains$default((CharSequence) strOptString2, (CharSequence) "text", false, 2, (Object) null)) {
                        T tOptString2 = c.optString("text");
                        Intrinsics.checkNotNull(tOptString2);
                        if (!(((CharSequence) tOptString2).length() > 0)) {
                            tOptString2 = 0;
                        }
                        if (tOptString2 != 0) {
                            objectRef3.element = tOptString2;
                        }
                    }
                }
            }
        }
    }

    private final String detectImageMime(byte[] data) {
        if (data.length < 4) {
            return "image/png";
        }
        Collection destination$iv$iv = new ArrayList(data.length);
        for (byte item$iv$iv : data) {
            destination$iv$iv.add(Integer.valueOf(255 & item$iv$iv));
        }
        List b = (List) destination$iv$iv;
        if (((Number) b.get(0)).intValue() == 137 && ((Number) b.get(1)).intValue() == 80 && ((Number) b.get(2)).intValue() == 78 && ((Number) b.get(3)).intValue() == 71) {
            return "image/png";
        }
        if (((Number) b.get(0)).intValue() == 255 && ((Number) b.get(1)).intValue() == 216) {
            return Utils.MIME_TYPE_JPEG;
        }
        if (((Number) b.get(0)).intValue() == 82 && ((Number) b.get(1)).intValue() == 73 && ((Number) b.get(2)).intValue() == 70 && ((Number) b.get(3)).intValue() == 70) {
            return Utils.MIME_TYPE_WEBP;
        }
        return (((Number) b.get(0)).intValue() == 71 && ((Number) b.get(1)).intValue() == 73 && ((Number) b.get(2)).intValue() == 70) ? "image/gif" : "image/png";
    }

    private final JSONObject responsesImageBlock(byte[] data, String mimeType, boolean supportsImages, String noVisionPlaceholder) throws JSONException {
        String str;
        if (supportsImages) {
            ImageBudget.UploadImage upload = ImageBudget.INSTANCE.prepareForUpload(data, mimeType);
            if (upload != null) {
                JSONObject $this$responsesImageBlock_u24lambda_u2481 = new JSONObject();
                $this$responsesImageBlock_u24lambda_u2481.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "input_image");
                $this$responsesImageBlock_u24lambda_u2481.put("image_url", upload.dataUrl());
                return $this$responsesImageBlock_u24lambda_u2481;
            }
            JSONObject $this$responsesImageBlock_u24lambda_u2482 = new JSONObject();
            $this$responsesImageBlock_u24lambda_u2482.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "input_text");
            $this$responsesImageBlock_u24lambda_u2482.put("text", ImageBudget.UNSENDABLE_IMAGE_PLACEHOLDER);
            return $this$responsesImageBlock_u24lambda_u2482;
        }
        JSONObject $this$responsesImageBlock_u24lambda_u2483 = new JSONObject();
        $this$responsesImageBlock_u24lambda_u2483.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "input_text");
        if (noVisionPlaceholder != null) {
            str = noVisionPlaceholder;
        } else {
            str = "[Image attached but this model does not support vision input]";
        }
        $this$responsesImageBlock_u24lambda_u2483.put("text", str);
        return $this$responsesImageBlock_u24lambda_u2483;
    }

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
    public final JSONObject buildResponsesAPIBody$app_githubDebug(List<LLMMessage> messages, String systemPrompt, int maxTokens, boolean stream, List<LLMMessage.ImagePart> imageParts, List<AgentToolDefinition> tools, ThinkingLevel thinkingLevel) throws JSONException {
        boolean supportsImages;
        int i;
        int iNextIndex;
        int lastUserIdx;
        Iterator it;
        JSONObject body;
        int i2;
        boolean supportsImages2;
        String str;
        JSONArray jSONArray;
        String it2;
        String str2;
        String str3;
        String str4;
        JSONObject $this$buildResponsesAPIBody_u24lambda_u24101;
        Object it3;
        String offEffort;
        String it4;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(imageParts, "imageParts");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(thinkingLevel, "thinkingLevel");
        boolean supportsImages3 = VoiceModalityKt.getHasImageInput(getModel());
        JSONObject body2 = new JSONObject();
        body2.put("model", getModel().getId());
        body2.put("stream", stream);
        String it5 = resolvedServiceTier$app_githubDebug();
        if (it5 != null) {
            body2.put("service_tier", it5);
        }
        body2.put("store", false);
        body2.put("parallel_tool_calls", true);
        body2.put("prompt_cache_key", derivePromptCacheKey(messages));
        if (isOAuth()) {
            body2.put("include", new JSONArray().put(ResponsesModel.ENCRYPTED_REASONING));
        }
        String it6 = (!thinkingLevel.isEnabled() || (it4 = mapThinkingLevelToResponsesEffort(thinkingLevel)) == null) ? null : clampEffortForModel(it4);
        if (this.isMistral) {
            supportsImages = supportsImages3;
            i = 0;
        } else if (it6 != null) {
            body2.put("reasoning", new JSONObject().put("effort", it6).put(ShellService.KEY_COPY_SUMMARY, DebugKt.DEBUG_PROPERTY_VALUE_AUTO));
            supportsImages = supportsImages3;
            i = 0;
        } else if (isOAuth()) {
            body2.put("reasoning", new JSONObject().put("effort", "low").put(ShellService.KEY_COPY_SUMMARY, DebugKt.DEBUG_PROPERTY_VALUE_AUTO));
            supportsImages = supportsImages3;
            i = 0;
        } else if (thinkingLevel.isEnabled() || !Intrinsics.areEqual((Object) getModel().getSupportsReasoning(), (Object) true)) {
            supportsImages = supportsImages3;
            i = 0;
        } else {
            String it7 = getModel().getId().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(it7, "toLowerCase(...)");
            supportsImages = supportsImages3;
            i = 0;
            if (!(StringsKt.contains$default((CharSequence) it7, (CharSequence) "mimo", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) it7, (CharSequence) "agnes", false, 2, (Object) null)) && (offEffort = explicitOffEffort()) != null) {
                String safe = ThinkingRuleResolver.INSTANCE.clampOffEffort(offEffort, getModel().getReasoningEffortValues());
                body2.put("reasoning", new JSONObject().put("effort", safe));
            }
        }
        if (maxTokens > 0 && !isOAuth()) {
            body2.put("max_output_tokens", maxTokens);
        }
        if (!body2.has("service_tier") && StringsKt.contains((CharSequence) getModel().getId(), (CharSequence) "gpt", true) && (it3 = SpeedTiers.effective$default(SpeedTiers.INSTANCE, FastModePrefs.INSTANCE.tier(), getModel(), false, null, 12, null).getWireValue()) != null) {
            body2.put("service_tier", it3);
        }
        String it8 = SpeedTiers.ultrafastUnsupportedNote$default(SpeedTiers.INSTANCE, FastModePrefs.INSTANCE.tier(), getModel(), null, 4, null);
        String str5 = "OpenAIProvider";
        if (it8 != null) {
            AppLogger.INSTANCE.info("OpenAIProvider", "[SpeedTier] " + it8);
            Unit unit = Unit.INSTANCE;
            Unit unit2 = Unit.INSTANCE;
        }
        if (systemPrompt != null) {
            body2.put("instructions", systemPrompt);
        }
        if (!tools.isEmpty()) {
            JSONArray toolsArray = new JSONArray();
            for (AgentToolDefinition tool : tools) {
                toolsArray.put(toResponsesAPIJson(tool));
            }
            body2.put("tools", toolsArray);
            body2.put("tool_choice", DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
        }
        JSONArray jSONArray2 = new JSONArray();
        ListIterator<LLMMessage> listIterator = messages.listIterator(messages.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            if ((listIterator.previous().getRole() == LLMMessage.Role.USER ? 1 : i) != 0) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        int lastUserIdx2 = iNextIndex;
        Iterator it9 = messages.iterator();
        int i3 = i;
        while (it9.hasNext()) {
            int msgIndex = i3;
            int i4 = i3 + 1;
            LLMMessage msg = (LLMMessage) it9.next();
            int i5 = (msgIndex == lastUserIdx2 && msg.getRole() == LLMMessage.Role.USER && !imageParts.isEmpty()) ? 1 : i;
            boolean zIsEmpty = msg.getContentParts().isEmpty();
            String str6 = "input_text";
            String str7 = "content";
            String str8 = InterfacesKt.DESCRIBED_ROLE;
            String str9 = ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY;
            if (!zIsEmpty) {
                lastUserIdx = lastUserIdx2;
                String str10 = "call_id";
                switch (WhenMappings.$EnumSwitchMapping$0[msg.getRole().ordinal()]) {
                    case 1:
                        it = it9;
                        body = body2;
                        i2 = i4;
                        supportsImages2 = supportsImages;
                        String str11 = str5;
                        Iterable $this$filterIsInstance$iv = msg.getContentParts();
                        Collection destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$filterIsInstance$iv) {
                            if (element$iv$iv instanceof AgentContentPart.Text) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        List textParts = (List) destination$iv$iv;
                        if (!textParts.isEmpty()) {
                            String text = CollectionsKt.joinToString$default(textParts, "", null, null, 0, null, new Function1() { // from class: com.openminis.app.provider.openai.OpenAIProvider$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OpenAIProvider.buildResponsesAPIBody$lambda$91((AgentContentPart.Text) obj);
                                }
                            }, 30, null);
                            if (text.length() > 0) {
                                JSONObject $this$buildResponsesAPIBody_u24lambda_u2492 = new JSONObject();
                                $this$buildResponsesAPIBody_u24lambda_u2492.put(InterfacesKt.DESCRIBED_ROLE, "assistant");
                                $this$buildResponsesAPIBody_u24lambda_u2492.put("content", text);
                                jSONArray2.put($this$buildResponsesAPIBody_u24lambda_u2492);
                            }
                        }
                        Iterable $this$filterIsInstance$iv2 = msg.getContentParts();
                        Collection destination$iv$iv2 = new ArrayList();
                        for (Object element$iv$iv2 : $this$filterIsInstance$iv2) {
                            if (element$iv$iv2 instanceof AgentContentPart.ToolUse) {
                                destination$iv$iv2.add(element$iv$iv2);
                            }
                        }
                        Iterator it10 = ((List) destination$iv$iv2).iterator();
                        while (it10.hasNext()) {
                            AgentContentPart.ToolUse tu = (AgentContentPart.ToolUse) it10.next();
                            Pair<String, String> pairSplitResponsesAPIIds = splitResponsesAPIIds(tu.getId());
                            String callId = pairSplitResponsesAPIIds.component1();
                            String fcId = pairSplitResponsesAPIIds.component2();
                            String safeCallId = capResponsesId(callId);
                            if (fcId == null || (it2 = capResponsesId(fcId)) == null) {
                                it2 = "fc_syn_" + StringsKt.takeLast(safeCallId, 24);
                            }
                            JSONObject $this$buildResponsesAPIBody_u24lambda_u2494 = new JSONObject();
                            $this$buildResponsesAPIBody_u24lambda_u2494.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "function_call");
                            $this$buildResponsesAPIBody_u24lambda_u2494.put("id", it2);
                            $this$buildResponsesAPIBody_u24lambda_u2494.put("call_id", safeCallId);
                            $this$buildResponsesAPIBody_u24lambda_u2494.put(HintConstants.AUTOFILL_HINT_NAME, tu.getName());
                            $this$buildResponsesAPIBody_u24lambda_u2494.put("arguments", tu.getInput().toString());
                            jSONArray2.put($this$buildResponsesAPIBody_u24lambda_u2494);
                            it10 = it10;
                            textParts = textParts;
                        }
                        Unit unit3 = Unit.INSTANCE;
                        jSONArray = jSONArray2;
                        str = str11;
                        break;
                    case 2:
                        List<Object> imageCarriers = new ArrayList();
                        Iterable $this$filterIsInstance$iv3 = msg.getContentParts();
                        it = it9;
                        Collection destination$iv$iv3 = new ArrayList();
                        for (Object element$iv$iv3 : $this$filterIsInstance$iv3) {
                            int i6 = i4;
                            int msgIndex2 = msgIndex;
                            if (element$iv$iv3 instanceof AgentContentPart.ToolResult) {
                                destination$iv$iv3.add(element$iv$iv3);
                            }
                            i4 = i6;
                            msgIndex = msgIndex2;
                        }
                        i2 = i4;
                        Iterator it11 = ((List) destination$iv$iv3).iterator();
                        while (it11.hasNext()) {
                            AgentContentPart.ToolResult tr = (AgentContentPart.ToolResult) it11.next();
                            it11 = it11;
                            String callId2 = splitResponsesAPIIds(tr.getId()).component1();
                            body2 = body2;
                            JSONObject $this$buildResponsesAPIBody_u24lambda_u2495 = new JSONObject();
                            i5 = i5;
                            str5 = str5;
                            $this$buildResponsesAPIBody_u24lambda_u2495.put(str9, "function_call_output");
                            $this$buildResponsesAPIBody_u24lambda_u2495.put(str10, capResponsesId(callId2));
                            String callId3 = tr.getContent();
                            $this$buildResponsesAPIBody_u24lambda_u2495.put("output", callId3);
                            jSONArray2.put($this$buildResponsesAPIBody_u24lambda_u2495);
                            byte[] trBytes = tr.getImageData();
                            if (trBytes != null) {
                                if (!(trBytes.length == 0) && supportsImages) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put(str8, "user");
                                    JSONArray $this$buildResponsesAPIBody_u24lambda_u2498_u24lambda_u2497 = new JSONArray();
                                    JSONObject $this$buildResponsesAPIBody_u24lambda_u2498_u24lambda_u2497_u24lambda_u2496 = new JSONObject();
                                    String str12 = str10;
                                    $this$buildResponsesAPIBody_u24lambda_u2498_u24lambda_u2497_u24lambda_u2496.put(str9, str6);
                                    String str13 = str8;
                                    String str14 = str9;
                                    String str15 = str6;
                                    $this$buildResponsesAPIBody_u24lambda_u2498_u24lambda_u2497_u24lambda_u2496.put("text", "[Image returned by " + tr.getName() + "]");
                                    $this$buildResponsesAPIBody_u24lambda_u2498_u24lambda_u2497.put($this$buildResponsesAPIBody_u24lambda_u2498_u24lambda_u2497_u24lambda_u2496);
                                    String imageMimeType = tr.getImageMimeType();
                                    if (imageMimeType == null) {
                                        imageMimeType = Utils.MIME_TYPE_JPEG;
                                    }
                                    $this$buildResponsesAPIBody_u24lambda_u2498_u24lambda_u2497.put(responsesImageBlock(trBytes, imageMimeType, supportsImages, null));
                                    Unit unit4 = Unit.INSTANCE;
                                    jSONObject.put("content", $this$buildResponsesAPIBody_u24lambda_u2498_u24lambda_u2497);
                                    imageCarriers.add(jSONObject);
                                    str8 = str13;
                                    str10 = str12;
                                    str9 = str14;
                                    str6 = str15;
                                }
                            }
                            str10 = str10;
                        }
                        String str16 = str8;
                        String str17 = str9;
                        String str18 = str5;
                        body = body2;
                        String str19 = str6;
                        int i7 = i5;
                        supportsImages2 = supportsImages;
                        for (Object carrier : imageCarriers) {
                            jSONArray2.put(carrier);
                        }
                        Iterable $this$filterIsInstance$iv4 = msg.getContentParts();
                        Collection destination$iv$iv4 = new ArrayList();
                        for (Object element$iv$iv4 : $this$filterIsInstance$iv4) {
                            if (element$iv$iv4 instanceof AgentContentPart.Text) {
                                destination$iv$iv4.add(element$iv$iv4);
                            }
                        }
                        List textParts2 = (List) destination$iv$iv4;
                        Iterable $this$filterIsInstance$iv5 = msg.getContentParts();
                        Collection destination$iv$iv5 = new ArrayList();
                        for (Object element$iv$iv5 : $this$filterIsInstance$iv5) {
                            Iterable $this$filterIsInstance$iv6 = $this$filterIsInstance$iv5;
                            if (element$iv$iv5 instanceof AgentContentPart.ImageData) {
                                destination$iv$iv5.add(element$iv$iv5);
                            }
                            $this$filterIsInstance$iv5 = $this$filterIsInstance$iv6;
                        }
                        List imgParts = (List) destination$iv$iv5;
                        if (imgParts.isEmpty()) {
                            str2 = str18;
                            if (i7 != 0) {
                                JSONArray contentArray = new JSONArray();
                                String text2 = CollectionsKt.joinToString$default(textParts2, "", null, null, 0, null, new Function1() { // from class: com.openminis.app.provider.openai.OpenAIProvider$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OpenAIProvider.buildResponsesAPIBody$lambda$104((AgentContentPart.Text) obj);
                                    }
                                }, 30, null);
                                if (text2.length() > 0) {
                                    JSONObject $this$buildResponsesAPIBody_u24lambda_u24105 = new JSONObject();
                                    $this$buildResponsesAPIBody_u24lambda_u24105.put(str17, str19);
                                    $this$buildResponsesAPIBody_u24lambda_u24105.put("text", text2);
                                    contentArray.put($this$buildResponsesAPIBody_u24lambda_u24105);
                                }
                                for (LLMMessage.ImagePart p : imageParts) {
                                    contentArray.put(responsesImageBlock(p.getData(), p.getMimeType(), supportsImages2, p.getNoVisionPlaceholder()));
                                }
                                JSONObject $this$buildResponsesAPIBody_u24lambda_u24106 = new JSONObject();
                                $this$buildResponsesAPIBody_u24lambda_u24106.put(str16, "user");
                                $this$buildResponsesAPIBody_u24lambda_u24106.put("content", contentArray);
                                jSONArray2.put($this$buildResponsesAPIBody_u24lambda_u24106);
                            } else if (!textParts2.isEmpty()) {
                                JSONObject $this$buildResponsesAPIBody_u24lambda_u24108 = new JSONObject();
                                $this$buildResponsesAPIBody_u24lambda_u24108.put(str16, "user");
                                $this$buildResponsesAPIBody_u24lambda_u24108.put("content", CollectionsKt.joinToString$default(textParts2, "", null, null, 0, null, new Function1() { // from class: com.openminis.app.provider.openai.OpenAIProvider$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OpenAIProvider.buildResponsesAPIBody$lambda$108$lambda$107((AgentContentPart.Text) obj);
                                    }
                                }, 30, null));
                                jSONArray2.put($this$buildResponsesAPIBody_u24lambda_u24108);
                            }
                        } else {
                            JSONArray contentArray2 = new JSONArray();
                            Iterator<AgentContentPart> it12 = msg.getContentParts().iterator();
                            while (it12.hasNext()) {
                                AgentContentPart part = it12.next();
                                if (part instanceof AgentContentPart.Text) {
                                    if (((AgentContentPart.Text) part).getText().length() > 0) {
                                        JSONObject $this$buildResponsesAPIBody_u24lambda_u2499 = new JSONObject();
                                        str3 = str17;
                                        str4 = str19;
                                        $this$buildResponsesAPIBody_u24lambda_u2499.put(str3, str4);
                                        $this$buildResponsesAPIBody_u24lambda_u2499.put("text", ((AgentContentPart.Text) part).getText());
                                        contentArray2.put($this$buildResponsesAPIBody_u24lambda_u2499);
                                    } else {
                                        str3 = str17;
                                        str4 = str19;
                                    }
                                    Unit unit5 = Unit.INSTANCE;
                                    imageCarriers = imageCarriers;
                                    str18 = str18;
                                } else {
                                    imgParts = imgParts;
                                    it12 = it12;
                                    str3 = str17;
                                    str4 = str19;
                                    if (!(part instanceof AgentContentPart.ImageData)) {
                                        imageCarriers = imageCarriers;
                                        if ((part instanceof AgentContentPart.ToolUse) || (part instanceof AgentContentPart.ToolResult)) {
                                            Unit unit6 = Unit.INSTANCE;
                                        } else {
                                            str18 = str18;
                                            AppLogger.INSTANCE.error(str18, "[responses] DROPPED unconvertible content part " + part.getClass().getSimpleName() + " on role=user — it will NOT reach the model. Add an encoding branch for it.");
                                            Unit unit7 = Unit.INSTANCE;
                                        }
                                    } else if (supportsImages2) {
                                        ImageBudget.UploadImage upload = ImageBudget.INSTANCE.prepareForUpload(((AgentContentPart.ImageData) part).getData(), ((AgentContentPart.ImageData) part).getMimeType());
                                        if (upload != null) {
                                            JSONObject $this$buildResponsesAPIBody_u24lambda_u24100 = new JSONObject();
                                            $this$buildResponsesAPIBody_u24lambda_u24100.put(str3, "input_image");
                                            $this$buildResponsesAPIBody_u24lambda_u24100.put("image_url", upload.dataUrl());
                                            $this$buildResponsesAPIBody_u24lambda_u24101 = $this$buildResponsesAPIBody_u24lambda_u24100;
                                        } else {
                                            $this$buildResponsesAPIBody_u24lambda_u24101 = new JSONObject();
                                            $this$buildResponsesAPIBody_u24lambda_u24101.put(str3, str4);
                                            $this$buildResponsesAPIBody_u24lambda_u24101.put("text", ImageBudget.UNSENDABLE_IMAGE_PLACEHOLDER);
                                        }
                                        contentArray2.put($this$buildResponsesAPIBody_u24lambda_u24101);
                                        str18 = str18;
                                    } else {
                                        imageCarriers = imageCarriers;
                                        JSONObject $this$buildResponsesAPIBody_u24lambda_u24102 = new JSONObject();
                                        $this$buildResponsesAPIBody_u24lambda_u24102.put(str3, str4);
                                        String noVisionPlaceholder = ((AgentContentPart.ImageData) part).getNoVisionPlaceholder();
                                        if (noVisionPlaceholder == null) {
                                            noVisionPlaceholder = "[Image attached but this model does not support vision input]";
                                        }
                                        $this$buildResponsesAPIBody_u24lambda_u24102.put("text", noVisionPlaceholder);
                                        contentArray2.put($this$buildResponsesAPIBody_u24lambda_u24102);
                                        str18 = str18;
                                    }
                                }
                                str19 = str4;
                                str17 = str3;
                                str18 = str18;
                                imgParts = imgParts;
                                it12 = it12;
                                imageCarriers = imageCarriers;
                            }
                            str2 = str18;
                            if (i7 != 0) {
                                for (LLMMessage.ImagePart p2 : imageParts) {
                                    contentArray2.put(responsesImageBlock(p2.getData(), p2.getMimeType(), supportsImages2, p2.getNoVisionPlaceholder()));
                                }
                            }
                            JSONObject $this$buildResponsesAPIBody_u24lambda_u24103 = new JSONObject();
                            $this$buildResponsesAPIBody_u24lambda_u24103.put(str16, "user");
                            $this$buildResponsesAPIBody_u24lambda_u24103.put("content", contentArray2);
                            jSONArray2.put($this$buildResponsesAPIBody_u24lambda_u24103);
                        }
                        Unit unit8 = Unit.INSTANCE;
                        jSONArray = jSONArray2;
                        str = str2;
                        break;
                    default:
                        it = it9;
                        body = body2;
                        i2 = i4;
                        supportsImages2 = supportsImages;
                        JSONObject $this$buildResponsesAPIBody_u24lambda_u24109 = new JSONObject();
                        $this$buildResponsesAPIBody_u24lambda_u24109.put(InterfacesKt.DESCRIBED_ROLE, msg.getRole().getValue());
                        $this$buildResponsesAPIBody_u24lambda_u24109.put("content", msg.getContent());
                        jSONArray2.put($this$buildResponsesAPIBody_u24lambda_u24109);
                        jSONArray = jSONArray2;
                        str = str5;
                        break;
                }
            } else {
                lastUserIdx = lastUserIdx2;
                it = it9;
                body = body2;
                i2 = i4;
                int i8 = i5;
                supportsImages2 = supportsImages;
                String str20 = str5;
                if (msg.getAudioParts().isEmpty()) {
                    str = str20;
                    jSONArray = jSONArray2;
                    if (i8 != 0) {
                        JSONArray contentArray3 = new JSONArray();
                        if (msg.getContent().length() > 0) {
                            JSONObject $this$buildResponsesAPIBody_u24lambda_u24114 = new JSONObject();
                            $this$buildResponsesAPIBody_u24lambda_u24114.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "input_text");
                            $this$buildResponsesAPIBody_u24lambda_u24114.put("text", msg.getContent());
                            contentArray3.put($this$buildResponsesAPIBody_u24lambda_u24114);
                        }
                        for (LLMMessage.ImagePart p3 : imageParts) {
                            contentArray3.put(responsesImageBlock(p3.getData(), p3.getMimeType(), supportsImages2, p3.getNoVisionPlaceholder()));
                        }
                        JSONObject $this$buildResponsesAPIBody_u24lambda_u24115 = new JSONObject();
                        $this$buildResponsesAPIBody_u24lambda_u24115.put(InterfacesKt.DESCRIBED_ROLE, msg.getRole().getValue());
                        $this$buildResponsesAPIBody_u24lambda_u24115.put("content", contentArray3);
                        jSONArray.put($this$buildResponsesAPIBody_u24lambda_u24115);
                    } else {
                        JSONObject $this$buildResponsesAPIBody_u24lambda_u24116 = new JSONObject();
                        $this$buildResponsesAPIBody_u24lambda_u24116.put(InterfacesKt.DESCRIBED_ROLE, msg.getRole().getValue());
                        $this$buildResponsesAPIBody_u24lambda_u24116.put("content", msg.getContent());
                        jSONArray.put($this$buildResponsesAPIBody_u24lambda_u24116);
                    }
                } else {
                    JSONArray jSONArray3 = new JSONArray();
                    Iterator<LLMMessage.AudioPart> it13 = msg.getAudioParts().iterator();
                    while (it13.hasNext()) {
                        LLMMessage.AudioPart audio = it13.next();
                        JSONObject $this$buildResponsesAPIBody_u24lambda_u24111 = new JSONObject();
                        $this$buildResponsesAPIBody_u24lambda_u24111.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "input_audio");
                        JSONObject $this$buildResponsesAPIBody_u24lambda_u24111_u24lambda_u24110 = new JSONObject();
                        JSONArray jSONArray4 = jSONArray2;
                        $this$buildResponsesAPIBody_u24lambda_u24111_u24lambda_u24110.put("data", audio.getBase64Data());
                        $this$buildResponsesAPIBody_u24lambda_u24111_u24lambda_u24110.put("format", audio.getFormat());
                        Unit unit9 = Unit.INSTANCE;
                        $this$buildResponsesAPIBody_u24lambda_u24111.put("input_audio", $this$buildResponsesAPIBody_u24lambda_u24111_u24lambda_u24110);
                        jSONArray3.put($this$buildResponsesAPIBody_u24lambda_u24111);
                        it13 = it13;
                        jSONArray2 = jSONArray4;
                        str20 = str20;
                        str7 = str7;
                    }
                    JSONArray jSONArray5 = jSONArray2;
                    String str21 = str7;
                    str = str20;
                    if (msg.getContent().length() > 0) {
                        JSONObject $this$buildResponsesAPIBody_u24lambda_u24112 = new JSONObject();
                        $this$buildResponsesAPIBody_u24lambda_u24112.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "input_text");
                        $this$buildResponsesAPIBody_u24lambda_u24112.put("text", msg.getContent());
                        jSONArray3.put($this$buildResponsesAPIBody_u24lambda_u24112);
                    }
                    if (i8 != 0) {
                        for (LLMMessage.ImagePart p4 : imageParts) {
                            jSONArray3.put(responsesImageBlock(p4.getData(), p4.getMimeType(), supportsImages2, p4.getNoVisionPlaceholder()));
                        }
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(InterfacesKt.DESCRIBED_ROLE, msg.getRole().getValue());
                    jSONObject2.put(str21, jSONArray3);
                    jSONArray = jSONArray5;
                    jSONArray.put(jSONObject2);
                }
            }
            jSONArray2 = jSONArray;
            supportsImages = supportsImages2;
            lastUserIdx2 = lastUserIdx;
            body2 = body;
            it9 = it;
            i3 = i2;
            str5 = str;
            i = 0;
        }
        JSONArray jSONArray6 = jSONArray2;
        String str22 = str5;
        JSONObject body3 = body2;
        ResponsesToolPairing.Result paired = ResponsesToolPairing.INSTANCE.sanitize(jSONArray6);
        if (paired.getChanged()) {
            Log.w(str22, "[sanitize-responses] repaired outgoing tool pairing: droppedOrphanOutputs=" + paired.getDroppedOrphanOutputs() + " droppedDuplicateOutputs=" + paired.getDroppedDuplicateOutputs() + " placeholderCalls=" + paired.getPlaceholderCalls() + " items=" + jSONArray6.length());
        }
        body3.put("input", paired.getItems());
        mergeModelOverridesBody(body3, null);
        mergeChatExtraBody(body3);
        return body3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildResponsesAPIBody$lambda$91(AgentContentPart.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildResponsesAPIBody$lambda$104(AgentContentPart.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildResponsesAPIBody$lambda$108$lambda$107(AgentContentPart.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String combineResponsesAPIIds(String callId, String fcId) {
        return fcId.length() == 0 ? callId : callId + "|" + fcId;
    }

    private final Pair<String, String> splitResponsesAPIIds(String combined) {
        int sep = StringsKt.indexOf$default((CharSequence) combined, '|', 0, false, 6, (Object) null);
        if (sep < 0) {
            return TuplesKt.to(combined, null);
        }
        String strSubstring = combined.substring(0, sep);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = combined.substring(sep + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return TuplesKt.to(strSubstring, strSubstring2);
    }

    private final String capResponsesId(String id) {
        if (id.length() <= 64) {
            return id;
        }
        String strSubstring = id.substring(0, 64);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final String derivePromptCacheKey(List<LLMMessage> messages) throws NoSuchAlgorithmException {
        for (LLMMessage msg : messages) {
            if (msg.getRole() == LLMMessage.Role.USER) {
                Iterable $this$filterIsInstance$iv = msg.getContentParts();
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterIsInstance$iv) {
                    if (element$iv$iv instanceof AgentContentPart.Text) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                String strJoinToString$default = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.openminis.app.provider.openai.OpenAIProvider$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OpenAIProvider.derivePromptCacheKey$lambda$117((AgentContentPart.Text) obj);
                    }
                }, 30, null);
                if (strJoinToString$default.length() == 0) {
                    strJoinToString$default = msg.getContent();
                }
                String text = strJoinToString$default;
                if (text.length() > 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
                    byte[] bytes = text.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    byte[] digest = messageDigest.digest(bytes);
                    Intrinsics.checkNotNull(digest);
                    String hex = ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.provider.openai.OpenAIProvider$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OpenAIProvider.derivePromptCacheKey$lambda$119(((Byte) obj).byteValue());
                        }
                    }, 30, (Object) null);
                    return "minis-" + StringsKt.take(hex, 32);
                }
            }
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return "minis-" + lowerCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence derivePromptCacheKey$lambda$117(AgentContentPart.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence derivePromptCacheKey$lambda$119(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String mapThinkingLevelToResponsesEffort(ThinkingLevel level) {
        switch (WhenMappings.$EnumSwitchMapping$1[level.ordinal()]) {
            case 1:
                return null;
            case 2:
                return "low";
            case 3:
                return "medium";
            case 4:
                return "high";
            case 5:
                return "xhigh";
            case 6:
            case 7:
                return "max";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final JSONObject toResponsesAPIJson(AgentToolDefinition $this$toResponsesAPIJson) throws JSONException {
        JSONObject props = new JSONObject();
        for (Map.Entry<String, AgentToolParam> entry : $this$toResponsesAPIJson.getParameters().entrySet()) {
            String key = entry.getKey();
            AgentToolParam param = entry.getValue();
            props.put(key, param.toJson());
        }
        JSONObject params = new JSONObject();
        params.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "object");
        params.put("properties", props);
        if (!$this$toResponsesAPIJson.getRequired().isEmpty()) {
            params.put("required", new JSONArray((Collection) $this$toResponsesAPIJson.getRequired()));
        }
        JSONObject $this$toResponsesAPIJson_u24lambda_u24121 = new JSONObject();
        $this$toResponsesAPIJson_u24lambda_u24121.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "function");
        $this$toResponsesAPIJson_u24lambda_u24121.put(HintConstants.AUTOFILL_HINT_NAME, $this$toResponsesAPIJson.getName());
        $this$toResponsesAPIJson_u24lambda_u24121.put("description", $this$toResponsesAPIJson.getDescription());
        $this$toResponsesAPIJson_u24lambda_u24121.put("parameters", params);
        return $this$toResponsesAPIJson_u24lambda_u24121;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LLMUsage parseResponsesAPIUsage(JSONObject usage) {
        return ProviderUsageParser.INSTANCE.openAIResponses(usage).toLLMUsage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LLMError mapHttpError(int statusCode, String body) {
        String str;
        String errorMessage;
        switch (statusCode) {
            case 401:
            case 403:
                return new LLMError.InvalidApiKey(null, 1, null);
            case 402:
            default:
                if (statusCode == 429) {
                    return new LLMError.RateLimited();
                }
                try {
                    JSONObject json = new JSONObject(body);
                    JSONObject error = json.optJSONObject("error");
                    if (error == null || (errorMessage = JsonExtKt.safeOptString(error, "message", "")) == null) {
                        errorMessage = body;
                    }
                    str = "[" + statusCode + "] " + errorMessage;
                    break;
                } catch (Exception e) {
                    str = "HTTP " + statusCode + ": " + StringsKt.take(body, 500);
                }
                String message = str;
                Set transientCodes = SetsKt.setOf((Object[]) new Integer[]{500, 502, 503, Integer.valueOf(TarConstants.SPARSELEN_GNU_SPARSE), 529});
                if (transientCodes.contains(Integer.valueOf(statusCode))) {
                    if (statusCode == 503 && (StringsKt.contains$default((CharSequence) body, (CharSequence) "no_available_providers", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) body, (CharSequence) "model_not_found", false, 2, (Object) null))) {
                        return new LLMError.ProviderError(message, Integer.valueOf(statusCode));
                    }
                    return new LLMError.TransientError(message, Integer.valueOf(statusCode));
                }
                return new LLMError.ProviderError(message, Integer.valueOf(statusCode));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LLMError mapError(Throwable error) {
        if (error instanceof LLMError) {
            return (LLMError) error;
        }
        LLMError it = TlsFailure.INSTANCE.toLLMError(error, this.basePath);
        if (it != null) {
            return it;
        }
        return error instanceof IOException ? new LLMError.NetworkError(error) : new LLMError.Unknown(error);
    }
}
