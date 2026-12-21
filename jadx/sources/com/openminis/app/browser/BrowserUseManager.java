package com.openminis.app.browser;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.HttpAuthHandler;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.core.view.PointerIconCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import androidx.webkit.ProxyConfig;
import coil.util.Utils;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.google.common.primitives.Ints;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.InterfacesKt;
import com.mibot.core.uistate.PageDialog;
import com.openminis.app.BuildConfig;
import com.openminis.app.agent.userask.UserAskDeferred;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.network.WebViewNetworkProxy;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.ui.browser.BrowserExternalSchemeHandler;
import com.openminis.app.ui.chat.ToolTextTail;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.webview.WebViewRenderProcess;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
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
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.acra.ACRAConstants;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.compress.compressors.CompressorStreamFactory;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.TimeZones;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrowserUseManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0083\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\b*\u0001_\b\u0007\u0018\u0000 ö\u00012\u00020\u0001:\u0002ö\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ$\u0010a\u001a\u0002062\u0006\u0010b\u001a\u00020\b2\b\u0010D\u001a\u0004\u0018\u00010\b2\b\u0010E\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u0010d\u001a\u0002062\u0006\u0010e\u001a\u00020.H\u0002J\u000e\u0010m\u001a\u0002062\u0006\u0010n\u001a\u00020\bJ\b\u0010o\u001a\u000206H\u0002J\u0012\u0010p\u001a\u0004\u0018\u00010q2\u0006\u0010r\u001a\u00020sH\u0002J\u0018\u0010t\u001a\u00020u2\u0006\u0010v\u001a\u00020N2\u0006\u0010e\u001a\u00020.H\u0002J\u0010\u0010w\u001a\u00020\b2\u0006\u0010P\u001a\u00020\bH\u0002J\b\u0010x\u001a\u000206H\u0002J*\u0010y\u001a\u0002062\u0006\u0010z\u001a\u00020\b2\u0006\u0010{\u001a\u00020\b2\b\u0010|\u001a\u0004\u0018\u00010\b2\u0006\u0010}\u001a\u00020\bH\u0002J\b\u0010~\u001a\u0004\u0018\u00010\bJ\u001a\u0010\u007f\u001a\u00030\u0080\u00012\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001H\u0086@¢\u0006\u0003\u0010\u0083\u0001J\u001b\u0010\u0084\u0001\u001a\u00030\u0080\u00012\b\u0010\u0085\u0001\u001a\u00030\u0080\u0001H\u0082@¢\u0006\u0003\u0010\u0086\u0001J\u001c\u0010\u0087\u0001\u001a\u00030\u0080\u00012\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0003\u0010\u0089\u0001J\u0010\u0010\u008a\u0001\u001a\u00020\bH\u0082@¢\u0006\u0003\u0010\u008b\u0001J\u001c\u0010\u008c\u0001\u001a\u00030\u0080\u00012\t\b\u0002\u0010\u008d\u0001\u001a\u00020\u001bH\u0082@¢\u0006\u0003\u0010\u008e\u0001JL\u0010\u008f\u0001\u001a\u00020\b2\u0007\u0010\u0090\u0001\u001a\u00020.2\u0007\u0010\u0091\u0001\u001a\u00020.2\u0007\u0010\u0092\u0001\u001a\u00020.2\t\b\u0002\u0010\u008d\u0001\u001a\u00020\u001b2\t\b\u0002\u0010\u0093\u0001\u001a\u00020\u001b2\t\b\u0002\u0010\u0094\u0001\u001a\u00020.H\u0082@¢\u0006\u0003\u0010\u0095\u0001J\u0013\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0086@¢\u0006\u0003\u0010\u008b\u0001J\u001e\u0010\u0098\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0099\u0001\u0012\u0005\u0012\u00030\u0099\u00010-H\u0082@¢\u0006\u0003\u0010\u008b\u0001J\u001e\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0097\u00012\t\b\u0002\u0010\u009b\u0001\u001a\u00020\u001bH\u0082@¢\u0006\u0003\u0010\u008e\u0001J'\u0010\u009c\u0001\u001a\u00020X2\b\u0010\u009d\u0001\u001a\u00030\u0097\u00012\u0007\u0010\u009e\u0001\u001a\u00020\b2\t\b\u0002\u0010\u009f\u0001\u001a\u00020.H\u0002J2\u0010 \u0001\u001a\u00030\u0080\u00012\t\u0010¡\u0001\u001a\u0004\u0018\u00010\b2\t\u0010¢\u0001\u001a\u0004\u0018\u00010.2\t\u0010£\u0001\u001a\u0004\u0018\u00010.H\u0082@¢\u0006\u0003\u0010¤\u0001J'\u0010¥\u0001\u001a\u00030\u0080\u00012\t\u0010¡\u0001\u001a\u0004\u0018\u00010\b2\t\u0010¦\u0001\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0003\u0010§\u0001J\u001c\u0010¨\u0001\u001a\u00030\u0080\u00012\t\u0010¡\u0001\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0003\u0010\u0089\u0001J\u0011\u0010©\u0001\u001a\u00030\u0080\u0001H\u0082@¢\u0006\u0003\u0010\u008b\u0001J3\u0010ª\u0001\u001a\u00030\u0080\u00012\t\u0010¡\u0001\u001a\u0004\u0018\u00010\b2\n\u0010«\u0001\u001a\u0005\u0018\u00010¬\u00012\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010.H\u0082@¢\u0006\u0003\u0010®\u0001J\u0011\u0010¯\u0001\u001a\u00030\u0080\u0001H\u0082@¢\u0006\u0003\u0010\u008b\u0001J\u001c\u0010°\u0001\u001a\u00030\u0080\u00012\t\u0010±\u0001\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0003\u0010\u0089\u0001J\u001c\u0010²\u0001\u001a\u00030\u0080\u00012\t\u0010¡\u0001\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0003\u0010\u0089\u0001J\u001c\u0010³\u0001\u001a\u00030\u0080\u00012\t\u0010¡\u0001\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0003\u0010\u0089\u0001J\u001c\u0010´\u0001\u001a\u00030\u0080\u00012\t\u0010µ\u0001\u001a\u0004\u0018\u00010.H\u0082@¢\u0006\u0003\u0010¶\u0001J\u001c\u0010·\u0001\u001a\u00030\u0080\u00012\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0003\u0010\u0089\u0001J\u001b\u0010¸\u0001\u001a\u0004\u0018\u00010\b2\u0007\u0010¹\u0001\u001a\u00020\bH\u0082@¢\u0006\u0003\u0010\u0089\u0001J\u001c\u0010º\u0001\u001a\u0002062\u0006\u0010\u0004\u001a\u00020\u00052\u000b\b\u0002\u0010»\u0001\u001a\u0004\u0018\u00010\bJ\u0007\u0010¼\u0001\u001a\u000206J\u0018\u0010¼\u0001\u001a\u0002062\u0006\u0010e\u001a\u00020.2\u0007\u0010¾\u0001\u001a\u00020.J&\u0010º\u0001\u001a\u00030\u0080\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\t\u0010¿\u0001\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0003\u0010À\u0001J\u0007\u0010Á\u0001\u001a\u000206J\u0007\u0010Â\u0001\u001a\u000206J\u0007\u0010Ã\u0001\u001a\u000206J\u0007\u0010Ä\u0001\u001a\u000206J\u0010\u0010Å\u0001\u001a\u000206H\u0086@¢\u0006\u0003\u0010\u008b\u0001J\u0010\u0010Æ\u0001\u001a\u000206H\u0086@¢\u0006\u0003\u0010\u008b\u0001J\u0010\u0010Ç\u0001\u001a\u0002062\u0007\u0010\u0088\u0001\u001a\u00020\bJ$\u0010È\u0001\u001a\u00020\b2\u0007\u0010¹\u0001\u001a\u00020\b2\t\b\u0002\u0010É\u0001\u001a\u00020FH\u0082@¢\u0006\u0003\u0010Ê\u0001J&\u0010Ë\u0001\u001a\u0004\u0018\u00010\b2\u0007\u0010¹\u0001\u001a\u00020\b2\t\b\u0002\u0010É\u0001\u001a\u00020FH\u0082@¢\u0006\u0003\u0010Ê\u0001J\u001a\u0010Ì\u0001\u001a\u00030\u0080\u00012\u0007\u0010¹\u0001\u001a\u00020\bH\u0082@¢\u0006\u0003\u0010\u0089\u0001J\u001a\u0010Í\u0001\u001a\u00030\u0080\u00012\u0007\u0010¹\u0001\u001a\u00020\bH\u0082@¢\u0006\u0003\u0010\u0089\u0001J1\u0010Î\u0001\u001a\u00030\u0080\u00012\u0007\u0010¹\u0001\u001a\u00020\b2\u0015\u0010Ï\u0001\u001a\u0010\u0012\u0005\u0012\u00030Ð\u0001\u0012\u0005\u0012\u00030\u0080\u000104H\u0082@¢\u0006\u0003\u0010Ñ\u0001J\u0013\u0010Ò\u0001\u001a\u00020\b2\b\u0010Ó\u0001\u001a\u00030Ð\u0001H\u0002J\u0013\u0010Ô\u0001\u001a\u00020\b2\b\u0010Ó\u0001\u001a\u00030Ð\u0001H\u0002J+\u0010Õ\u0001\u001a\u0002062\b\u0010Ö\u0001\u001a\u00030Ð\u00012\u0007\u0010×\u0001\u001a\u00020.2\r\u0010Ø\u0001\u001a\b0Ù\u0001j\u0003`Ú\u0001H\u0002J\u0012\u0010Û\u0001\u001a\u00020\b2\u0007\u0010Ü\u0001\u001a\u00020\bH\u0002J\u0012\u0010Ý\u0001\u001a\u00020\b2\u0007\u0010Þ\u0001\u001a\u00020.H\u0002J%\u0010ß\u0001\u001a\u00030\u0080\u00012\u0010\u0010à\u0001\u001a\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010á\u00012\u0007\u0010â\u0001\u001a\u00020\u001bH\u0002J+\u0010ã\u0001\u001a\u00030\u0080\u00012\u001f\u0010ä\u0001\u001a\u001a\u0012\u0013\u0012\u0011\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010å\u0001\u0018\u00010á\u0001H\u0002J?\u0010æ\u0001\u001a\u0004\u0018\u00010\u00012\u0016\u0010¿\u0001\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010å\u00012\u0014\u0010ç\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020\b0è\u0001\"\u00020\bH\u0002¢\u0006\u0003\u0010é\u0001J?\u0010ê\u0001\u001a\u0004\u0018\u00010\b2\u0016\u0010¿\u0001\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010å\u00012\u0014\u0010ç\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020\b0è\u0001\"\u00020\bH\u0002¢\u0006\u0003\u0010ë\u0001J?\u0010ì\u0001\u001a\u0004\u0018\u00010\u001b2\u0016\u0010¿\u0001\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010å\u00012\u0014\u0010ç\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020\b0è\u0001\"\u00020\bH\u0002¢\u0006\u0003\u0010í\u0001J@\u0010î\u0001\u001a\u0005\u0018\u00010ï\u00012\u0016\u0010¿\u0001\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010å\u00012\u0014\u0010ç\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020\b0è\u0001\"\u00020\bH\u0002¢\u0006\u0003\u0010ð\u0001J\u001c\u0010ñ\u0001\u001a\u00030\u0080\u00012\t\u0010É\u0001\u001a\u0004\u0018\u00010.H\u0082@¢\u0006\u0003\u0010¶\u0001J9\u0010ò\u0001\u001a\u00030\u0080\u00012\t\u0010ó\u0001\u001a\u0004\u0018\u00010.2\t\u0010ô\u0001\u001a\u0004\u0018\u00010\b2\u0010\u0010à\u0001\u001a\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010á\u0001H\u0082@¢\u0006\u0003\u0010õ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0014R$\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00058B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R.\u0010,\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.\u0018\u00010-0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R(\u00103\u001a\u0010\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000206\u0018\u000104X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010;\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u00100\"\u0004\b=\u00102R\u0091\u0001\u0010>\u001ay\u0012\u0013\u0012\u00110\b¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(B\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(C\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(D\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(E\u0012\u0013\u0012\u00110F¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(G\u0012\u0004\u0012\u000206\u0018\u00010?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KRc\u0010L\u001aK\u0012\u0013\u0012\u00110N¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(O\u0012\u0013\u0012\u00110\b¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(P\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(E\u0012\u0004\u0012\u000206\u0018\u00010MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0016\u0010U\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010VX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010W\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\bY\u0010ZR\u0016\u0010]\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010VX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010^\u001a\u00020_X\u0082\u0004¢\u0006\u0004\n\u0002\u0010`R\u000e\u0010c\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010f\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u001b8\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\bf\u0010gR\u001e\u0010h\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u001b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bh\u0010gR\"\u0010i\u001a\u0004\u0018\u00010\b2\b\u0010&\u001a\u0004\u0018\u00010\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bj\u0010kR\u0011\u0010l\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\bl\u0010gR\u001d\u0010½\u0001\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006÷\u0001"}, d2 = {"Lcom/openminis/app/browser/BrowserUseManager;", "", "webView", "Landroid/webkit/WebView;", Scopes.PROFILE, "Lcom/openminis/app/browser/UserAgentProfile;", "sessionIdProvider", "Lkotlin/Function0;", "", "appContext", "Landroid/content/Context;", "<init>", "(Landroid/webkit/WebView;Lcom/openminis/app/browser/UserAgentProfile;Lkotlin/jvm/functions/Function0;Landroid/content/Context;)V", "getWebView", "()Landroid/webkit/WebView;", "_currentURL", "Lkotlinx/coroutines/flow/MutableStateFlow;", "currentURL", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentURL", "()Lkotlinx/coroutines/flow/StateFlow;", "dialogQueue", "Lcom/openminis/app/browser/InterceptedDialogQueue;", "_pageTitle", "pageTitle", "getPageTitle", "_isLoading", "", "isLoading", "_canGoBack", "canGoBack", "getCanGoBack", "_canGoForward", "canGoForward", "getCanGoForward", "_profile", "profileFlow", "getProfileFlow", "value", "currentProfile", "getCurrentProfile", "()Lcom/openminis/app/browser/UserAgentProfile;", "setCurrentProfile", "(Lcom/openminis/app/browser/UserAgentProfile;)V", "viewportOverride", "Lkotlin/Pair;", "", "getViewportOverride", "()Lkotlin/jvm/functions/Function0;", "setViewportOverride", "(Lkotlin/jvm/functions/Function0;)V", "onNewWindow", "Lkotlin/Function1;", "Landroid/os/Message;", "", "getOnNewWindow", "()Lkotlin/jvm/functions/Function1;", "setOnNewWindow", "(Lkotlin/jvm/functions/Function1;)V", "onCloseWindow", "getOnCloseWindow", "setOnCloseWindow", "onDownloadStart", "Lkotlin/Function5;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, ImagesContract.URL, "userAgent", "contentDisposition", "mimeType", "", "contentLength", "getOnDownloadStart", "()Lkotlin/jvm/functions/Function5;", "setOnDownloadStart", "(Lkotlin/jvm/functions/Function5;)V", "onBlobDownloadData", "Lkotlin/Function3;", "", "data", "filename", "getOnBlobDownloadData", "()Lkotlin/jvm/functions/Function3;", "setOnBlobDownloadData", "(Lkotlin/jvm/functions/Function3;)V", "navigationDeferred", "Lkotlinx/coroutines/CompletableDeferred;", "screenshotsDir", "Ljava/io/File;", "getScreenshotsDir", "()Ljava/io/File;", "screenshotsDir$delegate", "Lkotlin/Lazy;", "asyncJsDeferred", "jsBridge", "com/openminis/app/browser/BrowserUseManager$jsBridge$1", "Lcom/openminis/app/browser/BrowserUseManager$jsBridge$1;", "fetchBlobDownload", "blobUrl", "lastKnownContainerWidthPx", "applyShrinkToFit", "cssWidth", "isRendererDead", "()Z", "isWedged", "wedgeReason", "getWedgeReason", "()Ljava/lang/String;", "isUnusable", "markWedged", HelperHandoff.KEY_REASON, "setupWebViewClient", "interceptMinisURL", "Landroid/webkit/WebResourceResponse;", "uri", "Landroid/net/Uri;", "ensureMetaViewport", "Ljava/io/InputStream;", "html", "guessMimeType", "setupWebChromeClient", "recordInterceptedDialog", "kind", "message", "defaultText", "defaultResponse", "drainInterceptedDialogReport", "execute", "Lcom/openminis/app/browser/BrowserActionResult;", "input", "Lcom/openminis/app/browser/BrowserActionInput;", "(Lcom/openminis/app/browser/BrowserActionInput;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attachSnapshot", "result", "(Lcom/openminis/app/browser/BrowserActionResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "navigate", "urlString", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "navigationMetadata", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "screenshot", "fullPage", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "viewportMetadata", "imageW", "imageH", "fileSize", "truncated", "originalHeightPx", "(IIIZZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "captureLiveSnapshot", "Landroid/graphics/Bitmap;", "readCssScrollOffset", "", "captureWebViewBitmap", "gpu", "saveBitmapToFile", "bitmap", "prefix", "quality", "click", "selector", "x", "y", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getText", "getReadable", "scroll", "direction", "Lcom/openminis/app/browser/ScrollDirection;", "amount", "(Ljava/lang/String;Lcom/openminis/app/browser/ScrollDirection;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPageInfo", "executeJS", "script", "findElements", "hover", "getBackbone", "maxDepth", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetch", "awaitPromiseJs", "js", "setUserAgent", "customUA", "applyViewport", "lastAppliedViewport", "cssHeight", "raw", "(Lcom/openminis/app/browser/UserAgentProfile;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "goBack", "goForward", "reload", "stopLoading", "reloadAndWait", "loadBlankPage", "loadURL", "evaluateJavascript", "timeoutMs", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "evaluateJavascriptValue", "evaluateAndReturn", "evaluateJSAndParse", "evaluateActionScript", "onJson", "Lorg/json/JSONObject;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "formatJSONResult", "json", "formatBackboneResult", "formatBackboneNode", "node", "indent", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "extensionForMimeType", "mime", "formatBytes", "bytes", "getCookies", "keywords", "", "fuzzy", "setCookies", "cookies", "", "cookieValue", "aliases", "", "(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/Object;", "cookieString", "(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;", "cookieBool", "(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/Boolean;", "cookieNumber", "", "(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/Double;", "waitForDomStable", "scrollAndCollect", "scrollCount", "itemSelector", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserUseManager {
    private static final String BLANK_PAGE_HTML = "<!doctype html><html><head><meta name=\"viewport\" content=\"width=device-width\"></head><body></body></html>";
    private static final int DEFAULT_DOM_STABLE_TIMEOUT_MS = 5000;
    private static final String EXECUTE_JS_DID_NOT_PARSE = "\u0000minis:execute_js-did-not-parse";
    private static final long FULL_PAGE_REPAINT_DELAY_MS = 120;
    private static final int MAX_DOM_STABLE_TIMEOUT_MS = 60000;
    private static final int MAX_FULL_PAGE_HEIGHT_PX = 32768;
    private static final int MIN_DOM_STABLE_TIMEOUT_MS = 1000;
    private static final long NAVIGATION_TIMEOUT_MS = 30000;
    private static final int SCREENSHOT_QUALITY = 80;
    private static final long SCROLL_PROBE_TIMEOUT_MS = 500;
    private static final int SNAPSHOT_QUALITY = 70;
    private static final String TAG = "BrowserUseManager";
    private final MutableStateFlow<Boolean> _canGoBack;
    private final MutableStateFlow<Boolean> _canGoForward;
    private final MutableStateFlow<String> _currentURL;
    private final MutableStateFlow<Boolean> _isLoading;
    private final MutableStateFlow<String> _pageTitle;
    private final MutableStateFlow<UserAgentProfile> _profile;
    private final Context appContext;
    private CompletableDeferred<String> asyncJsDeferred;
    private final StateFlow<Boolean> canGoBack;
    private final StateFlow<Boolean> canGoForward;
    private final StateFlow<String> currentURL;
    private final InterceptedDialogQueue dialogQueue;
    private final StateFlow<Boolean> isLoading;
    private volatile boolean isRendererDead;
    private volatile boolean isWedged;
    private final BrowserUseManager$jsBridge$1 jsBridge;
    private Pair<Integer, Integer> lastAppliedViewport;
    private int lastKnownContainerWidthPx;
    private CompletableDeferred<Unit> navigationDeferred;
    private Function3<? super byte[], ? super String, ? super String, Unit> onBlobDownloadData;
    private Function0<Unit> onCloseWindow;
    private Function5<? super String, ? super String, ? super String, ? super String, ? super Long, Unit> onDownloadStart;
    private Function1<? super Message, Unit> onNewWindow;
    private final StateFlow<String> pageTitle;
    private final StateFlow<UserAgentProfile> profileFlow;

    /* JADX INFO: renamed from: screenshotsDir$delegate, reason: from kotlin metadata */
    private final Lazy screenshotsDir;
    private final Function0<String> sessionIdProvider;
    private Function0<Pair<Integer, Integer>> viewportOverride;
    private final WebView webView;
    private volatile String wedgeReason;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BrowserAction.values().length];
            try {
                iArr[BrowserAction.NAVIGATE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[BrowserAction.SCREENSHOT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[BrowserAction.CLICK.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[BrowserAction.TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[BrowserAction.GET_TEXT.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[BrowserAction.SCROLL.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[BrowserAction.GET_PAGE_INFO.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[BrowserAction.EXECUTE_JS.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[BrowserAction.FIND_ELEMENTS.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[BrowserAction.HOVER.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr[BrowserAction.GET_READABLE.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr[BrowserAction.SET_USER_AGENT.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr[BrowserAction.SET_VIEWPORT.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                iArr[BrowserAction.GET_BACKBONE.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
            try {
                iArr[BrowserAction.FETCH.ordinal()] = 15;
            } catch (NoSuchFieldError e15) {
            }
            try {
                iArr[BrowserAction.GET_COOKIES.ordinal()] = 16;
            } catch (NoSuchFieldError e16) {
            }
            try {
                iArr[BrowserAction.SET_COOKIES.ordinal()] = 17;
            } catch (NoSuchFieldError e17) {
            }
            try {
                iArr[BrowserAction.SCROLL_AND_COLLECT.ordinal()] = 18;
            } catch (NoSuchFieldError e18) {
            }
            try {
                iArr[BrowserAction.WAIT_FOR_DOM_STABLE.ordinal()] = 19;
            } catch (NoSuchFieldError e19) {
            }
            try {
                iArr[BrowserAction.NEW_TAB.ordinal()] = 20;
            } catch (NoSuchFieldError e20) {
            }
            try {
                iArr[BrowserAction.CLOSE_TAB.ordinal()] = 21;
            } catch (NoSuchFieldError e21) {
            }
            try {
                iArr[BrowserAction.LIST_TABS.ordinal()] = 22;
            } catch (NoSuchFieldError e22) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$attachSnapshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {0, 0, 1, 1}, l = {819, 820}, m = "attachSnapshot", n = {"this", "result", "this", "result"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C14501 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14501(Continuation<? super C14501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.attachSnapshot(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$awaitPromiseJs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {0, 0, 1}, l = {1416, 1419}, m = "awaitPromiseJs", n = {"this", UserAskDeferred.STATUS, "this"}, s = {"L$0", "L$1", "L$0"})
    static final class C14511 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14511(Continuation<? super C14511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.awaitPromiseJs(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$evaluateActionScript$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {0}, l = {1674}, m = "evaluateActionScript", n = {"onJson"}, s = {"L$0"})
    static final class C14531 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14531(Continuation<? super C14531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.evaluateActionScript(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$evaluateJavascript$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {}, l = {1629}, m = "evaluateJavascript", n = {}, s = {})
    static final class C14541 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14541(Continuation<? super C14541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.evaluateJavascript(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$evaluateJavascriptValue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {0, 0, 0, 1, 1}, l = {1643, 1646}, m = "evaluateJavascriptValue", n = {"this", UserAskDeferred.STATUS, "timeoutMs", "this", "timeoutMs"}, s = {"L$0", "L$1", "J$0", "L$0", "J$0"})
    static final class C14551 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14551(Continuation<? super C14551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.evaluateJavascriptValue(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$execute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {0, 0, 1, 1, 1, 3, 3, 3, 4, 4, 4, 6, 6, 6, 10, 10, 10, 17, 17, 17, 18, 18}, l = {767, 769, 770, 771, 772, 773, 774, 775, 776, 777, 778, 779, 780, 783, 784, 787, 790, 797, 802}, m = "execute", n = {"this", "input", "this", "input", "prevUrl", "this", "input", "prevUrl", "this", "input", "prevUrl", "this", "input", "prevUrl", "this", "input", "prevUrl", "this", "input", "prevUrl", "prevUrl", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class C14571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C14571(Continuation<? super C14571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.execute(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$executeJS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {0, 0, 0, 1, 1, 2}, l = {1278, 1287, 1295}, m = "executeJS", n = {"this", "script", UserAskDeferred.STATUS, "this", "script", "this"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0"})
    static final class C14581 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C14581(Continuation<? super C14581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.executeJS(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$fetch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {0, 0}, l = {1349}, m = "fetch", n = {"this", "urlString"}, s = {"L$0", "L$1"})
    static final class C14601 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14601(Continuation<? super C14601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.fetch(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$loadBlankPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {0, 0, 0}, l = {1603}, m = "loadBlankPage", n = {"this", "handler", "timeoutRunnable"}, s = {"L$0", "L$1", "L$2"})
    static final class C14611 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C14611(Continuation<? super C14611> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.loadBlankPage(this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$navigate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {842, 865, 873}, m = "navigate", n = {"this", "normalized", UserAskDeferred.STATUS, "this", "normalized", "handler", "timeoutRunnable"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    static final class C14621 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C14621(Continuation<? super C14621> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.navigate(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$navigationMetadata$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {0, 0, 0}, l = {889}, m = "navigationMetadata", n = {"this", ImagesContract.URL, ChatSearchUnits.TITLE}, s = {"L$0", "L$1", "L$2"})
    static final class C14641 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C14641(Continuation<? super C14641> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.navigationMetadata(this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$readCssScrollOffset$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {}, l = {1097}, m = "readCssScrollOffset", n = {}, s = {})
    static final class C14651 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14651(Continuation<? super C14651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.readCssScrollOffset(this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$reloadAndWait$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {0, 0, 0}, l = {1575}, m = "reloadAndWait", n = {"this", "handler", "timeoutRunnable"}, s = {"L$0", "L$1", "L$2"})
    static final class C14661 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C14661(Continuation<? super C14661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.reloadAndWait(this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$screenshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 9, 9}, l = {939, 946, 954, 964, 971, 981, 987, 990, 990, PointerIconCompat.TYPE_TEXT}, m = "screenshot", n = {"this", "savedW", "savedH", "fullPage", "this", "savedW", "savedH", "fullPage", "density", "this", "savedW", "savedH", "fullPage", "truncated", "originalHeightPx", "density", "scrollHeightPx", "cappedPx", "this", "savedW", "savedH", "fullPage", "truncated", "originalHeightPx", "density", "scrollHeightPx", "cappedPx", "this", "savedW", "savedH", "fullPage", "truncated", "originalHeightPx", "scrollHeightPx", "cappedPx", "cssCappedHeight", "this", "savedW", "savedH", "fullPage", "truncated", "originalHeightPx", "didStretch", "scrollHeightPx", "cappedPx", "cssCappedHeight", "this", "savedW", "savedH", "fullPage", "truncated", "originalHeightPx", "didStretch", "this", "fullPage", "truncated", "originalHeightPx", "file", "base64"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0", "F$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "F$0", "I$2", "I$3", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "F$0", "I$2", "I$3", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "I$2", "L$0", "Z$0", "I$0", "I$1", "L$0", "L$1"})
    static final class C14671 extends ContinuationImpl {
        float F$0;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C14671(Continuation<? super C14671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.screenshot(false, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$scrollAndCollect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {2095, 2117, 2118}, m = "scrollAndCollect", n = {"this", "keywords", "selector", "collected", "iterations", "i", "this", "keywords", "selector", "collected", "iterations", "i", "this", "keywords", "selector", "collected", "iterations", "i"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1"})
    static final class C14681 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C14681(Continuation<? super C14681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.scrollAndCollect(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$setUserAgent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {0, 0}, l = {1511}, m = "setUserAgent", n = {"this", "newProfile"}, s = {"L$0", "L$1"})
    static final class C14691 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14691(Continuation<? super C14691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.setUserAgent(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$viewportMetadata$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {1034}, m = "viewportMetadata", n = {"this", ImagesContract.URL, ChatSearchUnits.TITLE, "imageW", "imageH", "fileSize", "fullPage", "truncated", "originalHeightPx"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "Z$0", "Z$1", "I$3"})
    static final class C14731 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C14731(Continuation<? super C14731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.viewportMetadata(0, 0, 0, false, false, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$waitForDomStable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager", f = "BrowserUseManager.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5}, l = {2028, 2032, 2035, 2036, 2057, 2063}, m = "waitForDomStable", n = {"this", "budget", "pollInterval", "lastSize", BuildConfig.UPDATE_CHANNEL, "deadline", "this", "budget", "pollInterval", "lastSize", BuildConfig.UPDATE_CHANNEL, "deadline", "this", "budget", "pollInterval", "lastSize", BuildConfig.UPDATE_CHANNEL, "deadline", "first", "this", "budget", "pollInterval", "lastSize", BuildConfig.UPDATE_CHANNEL, "deadline", "first", "this", "budget", "pollInterval", "lastSize", BuildConfig.UPDATE_CHANNEL, "deadline", "this", "budget", "pollInterval", "lastSize", BuildConfig.UPDATE_CHANNEL, "deadline"}, s = {"L$0", "I$0", "J$0", "J$1", "I$1", "J$2", "L$0", "I$0", "J$0", "J$1", "I$1", "J$2", "L$0", "I$0", "J$0", "J$1", "I$1", "J$2", "J$3", "L$0", "I$0", "J$0", "J$1", "I$1", "J$2", "J$3", "L$0", "I$0", "J$0", "J$1", "I$1", "J$2", "L$0", "I$0", "J$0", "J$1", "I$1", "J$2"})
    static final class C14741 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        long J$2;
        long J$3;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14741(Continuation<? super C14741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserUseManager.this.waitForDomStable(null, this);
        }
    }

    public BrowserUseManager(WebView webView, UserAgentProfile profile, Function0<String> sessionIdProvider, Context appContext) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(sessionIdProvider, "sessionIdProvider");
        this.webView = webView;
        this.sessionIdProvider = sessionIdProvider;
        this.appContext = appContext;
        this._currentURL = StateFlowKt.MutableStateFlow("");
        this.currentURL = FlowKt.asStateFlow(this._currentURL);
        this.dialogQueue = new InterceptedDialogQueue(0, 1, null);
        this._pageTitle = StateFlowKt.MutableStateFlow("");
        this.pageTitle = FlowKt.asStateFlow(this._pageTitle);
        this._isLoading = StateFlowKt.MutableStateFlow(false);
        this.isLoading = FlowKt.asStateFlow(this._isLoading);
        this._canGoBack = StateFlowKt.MutableStateFlow(false);
        this.canGoBack = FlowKt.asStateFlow(this._canGoBack);
        this._canGoForward = StateFlowKt.MutableStateFlow(false);
        this.canGoForward = FlowKt.asStateFlow(this._canGoForward);
        this._profile = StateFlowKt.MutableStateFlow(profile);
        this.profileFlow = FlowKt.asStateFlow(this._profile);
        this.viewportOverride = new Function0() { // from class: com.openminis.app.browser.BrowserUseManager$viewportOverride$1
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        };
        this.screenshotsDir = LazyKt.lazy(new Function0() { // from class: com.openminis.app.browser.BrowserUseManager$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BrowserUseManager.screenshotsDir_delegate$lambda$1(this.f$0);
            }
        });
        this.jsBridge = new BrowserUseManager$jsBridge$1(this);
        Companion.configureWebView$default(INSTANCE, this.webView, profile, null, 4, null);
        this.webView.addJavascriptInterface(this.jsBridge, "__minis__");
        setupWebViewClient();
        setupWebChromeClient();
        this.webView.setDownloadListener(new DownloadListener() { // from class: com.openminis.app.browser.BrowserUseManager$$ExternalSyntheticLambda5
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                BrowserUseManager._init_$lambda$2(this.f$0, str, str2, str3, str4, j);
            }
        });
        this.webView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.openminis.app.browser.BrowserUseManager$$ExternalSyntheticLambda6
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                BrowserUseManager._init_$lambda$4(this.f$0, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    public /* synthetic */ BrowserUseManager(WebView webView, UserAgentProfile userAgentProfile, AnonymousClass1 anonymousClass1, Context context, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(webView, (i & 2) != 0 ? UserAgentProfile.MOBILE_CHROME : userAgentProfile, (i & 4) != 0 ? new Function0() { // from class: com.openminis.app.browser.BrowserUseManager.1
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : anonymousClass1, (i & 8) != 0 ? null : context);
    }

    public final WebView getWebView() {
        return this.webView;
    }

    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/browser/BrowserUseManager$Companion;", "", "<init>", "()V", "TAG", "", "NAVIGATION_TIMEOUT_MS", "", "SCREENSHOT_QUALITY", "", "SNAPSHOT_QUALITY", "DEFAULT_DOM_STABLE_TIMEOUT_MS", "EXECUTE_JS_DID_NOT_PARSE", "MAX_FULL_PAGE_HEIGHT_PX", "SCROLL_PROBE_TIMEOUT_MS", "FULL_PAGE_REPAINT_DELAY_MS", "BLANK_PAGE_HTML", "MIN_DOM_STABLE_TIMEOUT_MS", "MAX_DOM_STABLE_TIMEOUT_MS", "configureWebView", "", "webView", "Landroid/webkit/WebView;", Scopes.PROFILE, "Lcom/openminis/app/browser/UserAgentProfile;", "customUA", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void configureWebView$default(Companion companion, WebView webView, UserAgentProfile userAgentProfile, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = null;
            }
            companion.configureWebView(webView, userAgentProfile, str);
        }

        public final void configureWebView(WebView webView, UserAgentProfile profile, String customUA) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            Intrinsics.checkNotNullParameter(profile, "profile");
            webView.setLayerType(2, null);
            WebSettings $this$configureWebView_u24lambda_u240 = webView.getSettings();
            $this$configureWebView_u24lambda_u240.setJavaScriptEnabled(true);
            $this$configureWebView_u24lambda_u240.setDomStorageEnabled(true);
            $this$configureWebView_u24lambda_u240.setDatabaseEnabled(true);
            $this$configureWebView_u24lambda_u240.setLoadWithOverviewMode(true);
            $this$configureWebView_u24lambda_u240.setUseWideViewPort(true);
            $this$configureWebView_u24lambda_u240.setBuiltInZoomControls(false);
            $this$configureWebView_u24lambda_u240.setSupportMultipleWindows(true);
            $this$configureWebView_u24lambda_u240.setMixedContentMode(0);
            String ua = customUA == null ? profile.getUserAgentString() : customUA;
            if (ua != null) {
                $this$configureWebView_u24lambda_u240.setUserAgentString(ua);
            }
            CookieManager $this$configureWebView_u24lambda_u241 = CookieManager.getInstance();
            $this$configureWebView_u24lambda_u241.setAcceptCookie(true);
            $this$configureWebView_u24lambda_u241.setAcceptThirdPartyCookies(webView, true);
        }
    }

    public final StateFlow<String> getCurrentURL() {
        return this.currentURL;
    }

    public final StateFlow<String> getPageTitle() {
        return this.pageTitle;
    }

    public final StateFlow<Boolean> isLoading() {
        return this.isLoading;
    }

    public final StateFlow<Boolean> getCanGoBack() {
        return this.canGoBack;
    }

    public final StateFlow<Boolean> getCanGoForward() {
        return this.canGoForward;
    }

    public final StateFlow<UserAgentProfile> getProfileFlow() {
        return this.profileFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserAgentProfile getCurrentProfile() {
        return this._profile.getValue();
    }

    private final void setCurrentProfile(UserAgentProfile value) {
        this._profile.setValue(value);
    }

    public final Function0<Pair<Integer, Integer>> getViewportOverride() {
        return this.viewportOverride;
    }

    public final void setViewportOverride(Function0<Pair<Integer, Integer>> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.viewportOverride = function0;
    }

    public final Function1<Message, Unit> getOnNewWindow() {
        return this.onNewWindow;
    }

    public final void setOnNewWindow(Function1<? super Message, Unit> function1) {
        this.onNewWindow = function1;
    }

    public final Function0<Unit> getOnCloseWindow() {
        return this.onCloseWindow;
    }

    public final void setOnCloseWindow(Function0<Unit> function0) {
        this.onCloseWindow = function0;
    }

    public final Function5<String, String, String, String, Long, Unit> getOnDownloadStart() {
        return this.onDownloadStart;
    }

    public final void setOnDownloadStart(Function5<? super String, ? super String, ? super String, ? super String, ? super Long, Unit> function5) {
        this.onDownloadStart = function5;
    }

    public final Function3<byte[], String, String, Unit> getOnBlobDownloadData() {
        return this.onBlobDownloadData;
    }

    public final void setOnBlobDownloadData(Function3<? super byte[], ? super String, ? super String, Unit> function3) {
        this.onBlobDownloadData = function3;
    }

    private final File getScreenshotsDir() {
        return (File) this.screenshotsDir.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File screenshotsDir_delegate$lambda$1(BrowserUseManager this$0) {
        File it = new File(this$0.webView.getContext().getCacheDir(), "browser_screenshots");
        it.mkdirs();
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(BrowserUseManager this$0, String url, String userAgent, String contentDisposition, String mimetype, long contentLength) {
        Intrinsics.checkNotNull(url);
        Log.i(TAG, "onDownloadStart: " + StringsKt.take(url, 120) + " mime=" + mimetype + " len=" + contentLength);
        if (!StringsKt.startsWith$default(url, "blob:", false, 2, (Object) null)) {
            if (StringsKt.startsWith$default(url, "data:", false, 2, (Object) null)) {
                String name = URLUtil.guessFileName(url, contentDisposition, mimetype);
                BrowserUseManager$jsBridge$1 browserUseManager$jsBridge$1 = this$0.jsBridge;
                Intrinsics.checkNotNull(name);
                browserUseManager$jsBridge$1.saveBlobDownload(url, name);
                return;
            }
            Function5<? super String, ? super String, ? super String, ? super String, ? super Long, Unit> function5 = this$0.onDownloadStart;
            if (function5 != null) {
                function5.invoke(url, userAgent, contentDisposition, mimetype, Long.valueOf(contentLength));
                return;
            }
            return;
        }
        this$0.fetchBlobDownload(url, contentDisposition, mimetype);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$4(BrowserUseManager this$0, View view, int l, int i, int r, int i2, int i3, int i4, int i5, int i6) {
        int w = r - l;
        if (w > 0 && w != this$0.lastKnownContainerWidthPx) {
            this$0.lastKnownContainerWidthPx = w;
            Pair<Integer, Integer> pair = this$0.lastAppliedViewport;
            if (pair != null) {
                int vw = pair.component1().intValue();
                this$0.applyShrinkToFit(vw);
            }
        }
    }

    private final void fetchBlobDownload(String blobUrl, String contentDisposition, String mimeType) {
        String guessedName = URLUtil.guessFileName(blobUrl, contentDisposition, mimeType);
        final String js = StringsKt.trimIndent("\n            (function() {\n                fetch(" + JSONObject.quote(blobUrl) + ")\n                    .then(function(r) { return r.blob(); })\n                    .then(function(blob) {\n                        var reader = new FileReader();\n                        reader.onloadend = function() {\n                            __minis__.saveBlobDownload(reader.result, " + JSONObject.quote(guessedName) + ");\n                        };\n                        reader.onerror = function() { __minis__.blobDownloadError('FileReader error'); };\n                        reader.readAsDataURL(blob);\n                    })\n                    .catch(function(e) { __minis__.blobDownloadError(String(e)); });\n            })();\n        ");
        this.webView.post(new Runnable() { // from class: com.openminis.app.browser.BrowserUseManager$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                BrowserUseManager.fetchBlobDownload$lambda$5(this.f$0, js);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchBlobDownload$lambda$5(BrowserUseManager this$0, String $js) {
        this$0.webView.evaluateJavascript($js, null);
    }

    private final void applyShrinkToFit(int cssWidth) {
        int scalePct;
        int containerPx = this.lastKnownContainerWidthPx;
        if (containerPx <= 0 || cssWidth <= 0) {
            return;
        }
        float density = this.webView.getResources().getDisplayMetrics().density;
        int cssWidthPx = (int) (cssWidth * density);
        if (cssWidthPx > containerPx) {
            scalePct = RangesKt.coerceAtLeast((int) ((((long) containerPx) * ((long) 100)) / ((long) cssWidthPx)), 1);
        } else {
            scalePct = 0;
        }
        if (1 <= scalePct && scalePct < 10) {
            Log.w(TAG, "applyShrinkToFit: implausible scale " + scalePct + "% (container=" + containerPx + "px, css=" + cssWidthPx + "px) — using default");
            scalePct = 0;
        }
        this.webView.setInitialScale(scalePct);
    }

    /* JADX INFO: renamed from: isRendererDead, reason: from getter */
    public final boolean getIsRendererDead() {
        return this.isRendererDead;
    }

    /* JADX INFO: renamed from: isWedged, reason: from getter */
    public final boolean getIsWedged() {
        return this.isWedged;
    }

    public final String getWedgeReason() {
        return this.wedgeReason;
    }

    public final boolean isUnusable() {
        return this.isRendererDead || this.isWedged;
    }

    public final void markWedged(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.isWedged) {
            return;
        }
        this.wedgeReason = reason;
        this.isWedged = true;
        Log.w(TAG, "Tab marked unresponsive: " + reason);
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$setupWebViewClient$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(d1 = {"\u0000G\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0016J \u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0019"}, d2 = {"com/openminis/app/browser/BrowserUseManager$setupWebViewClient$1", "Landroid/webkit/WebViewClient;", "onReceivedHttpAuthRequest", "", "view", "Landroid/webkit/WebView;", "handler", "Landroid/webkit/HttpAuthHandler;", "host", "", "realm", "onRenderProcessGone", "", "detail", "Landroid/webkit/RenderProcessGoneDetail;", "shouldOverrideUrlLoading", "request", "Landroid/webkit/WebResourceRequest;", "onPageFinished", ImagesContract.URL, "onReceivedError", "error", "Landroid/webkit/WebResourceError;", "shouldInterceptRequest", "Landroid/webkit/WebResourceResponse;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C14721 extends WebViewClient {
        C14721() {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(WebView view, HttpAuthHandler handler, String host, String realm) {
            if (handler != null) {
                if (WebViewNetworkProxy.INSTANCE.answerAuth(handler, host, realm, view != null ? view.getUrl() : null)) {
                    return;
                }
            }
            super.onReceivedHttpAuthRequest(view, handler, host, realm);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
            BrowserUseManager.this.isRendererDead = true;
            return WebViewRenderProcess.INSTANCE.handle(BrowserUseManager.TAG, detail);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(request, "request");
            Uri url = request.getUrl();
            String urlStr = url != null ? url.toString() : null;
            if (GoogleAuthRouter.INSTANCE.shouldRouteExternally(urlStr)) {
                if (urlStr != null) {
                    GoogleAuthRouter googleAuthRouter = GoogleAuthRouter.INSTANCE;
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    googleAuthRouter.openInCustomTab(context, urlStr);
                    return true;
                }
                return true;
            }
            BrowserExternalSchemeHandler browserExternalSchemeHandler = BrowserExternalSchemeHandler.INSTANCE;
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            return browserExternalSchemeHandler.handle(context2, request.getUrl(), BrowserExternalSchemeHandler.Origin.AGENT_BACKGROUND);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(final WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            BrowserUseManager.this._isLoading.setValue(false);
            BrowserUseManager.this._currentURL.setValue(url == null ? "" : url);
            MutableStateFlow mutableStateFlow = BrowserUseManager.this._pageTitle;
            String title = view.getTitle();
            if (title == null) {
                title = "";
            }
            mutableStateFlow.setValue(title);
            BrowserUseManager.this._canGoBack.setValue(Boolean.valueOf(view.canGoBack()));
            BrowserUseManager.this._canGoForward.setValue(Boolean.valueOf(view.canGoForward()));
            CompletableDeferred completableDeferred = BrowserUseManager.this.navigationDeferred;
            if (completableDeferred != null) {
                completableDeferred.complete(Unit.INSTANCE);
            }
            BrowserUseManager.this.navigationDeferred = null;
            String histUrl = url == null ? "" : url;
            String title2 = view.getTitle();
            String histTitle = title2 != null ? title2 : "";
            if ((histUrl.length() > 0) && !Intrinsics.areEqual(histUrl, "about:blank")) {
                BrowserHistoryStore.Companion companion = BrowserHistoryStore.INSTANCE;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                companion.getInstance(context).record(histUrl, histTitle);
            }
            view.postDelayed(new Runnable() { // from class: com.openminis.app.browser.BrowserUseManager$setupWebViewClient$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    view.evaluateJavascript("window.dispatchEvent(new Event('resize'));", null);
                }
            }, 80L);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(error, "error");
            if (request.isForMainFrame()) {
                BrowserUseManager.this._isLoading.setValue(false);
                Log.e(BrowserUseManager.TAG, "Navigation error: " + ((Object) error.getDescription()));
                CompletableDeferred completableDeferred = BrowserUseManager.this.navigationDeferred;
                if (completableDeferred != null) {
                    completableDeferred.complete(Unit.INSTANCE);
                }
                BrowserUseManager.this.navigationDeferred = null;
            }
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(request, "request");
            Uri url = request.getUrl();
            if (url != null && Intrinsics.areEqual(url.getScheme(), "minis")) {
                return BrowserUseManager.this.interceptMinisURL(url);
            }
            return null;
        }
    }

    private final void setupWebViewClient() {
        this.webView.setWebViewClient(new C14721());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x004d A[Catch: Exception -> 0x0100, TryCatch #0 {Exception -> 0x0100, blocks: (B:3:0x0003, B:6:0x000a, B:9:0x0012, B:12:0x0037, B:14:0x0040, B:24:0x005d, B:26:0x0063, B:29:0x006a, B:31:0x007f, B:33:0x0083, B:35:0x00a4, B:34:0x009c, B:37:0x00c1, B:20:0x004d, B:21:0x0054), top: B:42:0x0003 }] */
    public final WebResourceResponse interceptMinisURL(Uri uri) {
        File localFile;
        InputStream stream;
        try {
            String host = uri.getHost();
            if (host == null) {
                return null;
            }
            String path = uri.getPath();
            if (path == null) {
                path = "";
            }
            String linuxPath = "/var/minis/" + host + path;
            String sessionId = this.sessionIdProvider.invoke();
            Context ctx = this.appContext;
            if (sessionId != null && ctx != null && (localFile = PRootKernel.INSTANCE.resolveSessionHostPath(sessionId, linuxPath, ctx)) != null) {
                if (!localFile.isFile()) {
                    localFile = null;
                }
                if (localFile == null) {
                    localFile = PRootKernel.INSTANCE.resolveHostPath(linuxPath);
                }
            } else {
                localFile = PRootKernel.INSTANCE.resolveHostPath(linuxPath);
            }
            if (localFile != null && localFile.exists() && localFile.isFile()) {
                String name = localFile.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                String mimeType = guessMimeType(name);
                if (Intrinsics.areEqual(mimeType, "text/html") && this.lastAppliedViewport != null) {
                    byte[] bytes = FilesKt.readBytes(localFile);
                    Pair<Integer, Integer> pair = this.lastAppliedViewport;
                    Intrinsics.checkNotNull(pair);
                    stream = ensureMetaViewport(bytes, pair.getFirst().intValue());
                } else {
                    stream = new FileInputStream(localFile);
                }
                return new WebResourceResponse(mimeType, ACRAConstants.UTF8, 200, "OK", MapsKt.mapOf(TuplesKt.to(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ProxyConfig.MATCH_ALL_SCHEMES)), stream);
            }
            Map mapEmptyMap = MapsKt.emptyMap();
            byte[] bytes2 = ("File not found: " + host + path).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            return new WebResourceResponse("text/plain", ACRAConstants.UTF8, 404, "Not Found", mapEmptyMap, new ByteArrayInputStream(bytes2));
        } catch (Exception e) {
            Log.w(TAG, "minis:// intercept error: " + e.getMessage());
            return null;
        }
    }

    private final InputStream ensureMetaViewport(byte[] html, int cssWidth) {
        String rewritten;
        String text = new String(html, Charsets.UTF_8);
        if (StringsKt.contains((CharSequence) text, (CharSequence) "name=\"viewport\"", true) || StringsKt.contains((CharSequence) text, (CharSequence) "name='viewport'", true)) {
            byte[] bytes = text.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return new ByteArrayInputStream(bytes);
        }
        String meta = "<meta name=\"viewport\" content=\"width=" + cssWidth + ", initial-scale=1.0, user-scalable=yes\">";
        Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) text, "<head", 0, true, 2, (Object) null));
        int it = numValueOf.intValue();
        int it2 = it >= 0 ? 1 : 0;
        Integer numValueOf2 = null;
        if (it2 == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int it3 = numValueOf.intValue();
            Integer numValueOf3 = Integer.valueOf(StringsKt.indexOf$default((CharSequence) text, '>', it3, false, 4, (Object) null));
            int gt = numValueOf3.intValue();
            int gt2 = gt >= 0 ? 1 : 0;
            if (gt2 == 0) {
                numValueOf3 = null;
            }
            if (numValueOf3 != null) {
                numValueOf2 = Integer.valueOf(numValueOf3.intValue() + 1);
            }
        }
        Integer headIdx = numValueOf2;
        if (headIdx != null) {
            String strSubstring = text.substring(0, headIdx.intValue());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = text.substring(headIdx.intValue());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            rewritten = strSubstring + meta + strSubstring2;
        } else {
            rewritten = meta + text;
        }
        byte[] bytes2 = rewritten.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        return new ByteArrayInputStream(bytes2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:49:0x00a9 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b6 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00dd A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ed A[ORIG_RETURN, RETURN] */
    private final String guessMimeType(String filename) {
        String ext = StringsKt.substringAfterLast(filename, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        switch (ext) {
            case "js":
                return "application/javascript";
            case "md":
                return "text/plain";
            case "css":
                return "text/css";
            case "gif":
                return "image/gif";
            case "htm":
                return "text/html";
            case "jpg":
                return Utils.MIME_TYPE_JPEG;
            case "mp3":
                return "audio/mpeg";
            case "mp4":
                return "video/mp4";
            case "pdf":
                return "application/pdf";
            case "png":
                return "image/png";
            case "svg":
                return "image/svg+xml";
            case "txt":
                return "text/plain";
            case "xml":
                return "text/xml";
            case "html":
                return "text/html";
            case "jpeg":
                return Utils.MIME_TYPE_JPEG;
            case "json":
                return "application/json";
            case "webp":
                return Utils.MIME_TYPE_WEBP;
            default:
                return "application/octet-stream";
        }
    }

    private final void setupWebChromeClient() {
        this.webView.setWebChromeClient(new WebChromeClient() { // from class: com.openminis.app.browser.BrowserUseManager.setupWebChromeClient.1
            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView view, String title) {
                Intrinsics.checkNotNullParameter(view, "view");
                BrowserUseManager.this._pageTitle.setValue(title == null ? "" : title);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
                Function1<Message, Unit> onNewWindow = BrowserUseManager.this.getOnNewWindow();
                if (onNewWindow != null) {
                    onNewWindow.invoke(resultMsg);
                }
                return BrowserUseManager.this.getOnNewWindow() != null;
            }

            @Override // android.webkit.WebChromeClient
            public void onCloseWindow(WebView window) {
                Intrinsics.checkNotNullParameter(window, "window");
                Function0<Unit> onCloseWindow = BrowserUseManager.this.getOnCloseWindow();
                if (onCloseWindow != null) {
                    onCloseWindow.invoke();
                }
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsAlert(WebView view, String url, String message, JsResult result) {
                BrowserUseManager.this.recordInterceptedDialog(PageDialog.ALERT, message == null ? "" : message, null, "(dismissed)");
                if (result != null) {
                    result.confirm();
                    return true;
                }
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsConfirm(WebView view, String url, String message, JsResult result) {
                BrowserUseManager.this.recordInterceptedDialog(PageDialog.CONFIRM, message == null ? "" : message, null, "false");
                if (result != null) {
                    result.cancel();
                    return true;
                }
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsPrompt(WebView view, String url, String message, String defaultValue, JsPromptResult result) {
                BrowserUseManager.this.recordInterceptedDialog(PageDialog.PROMPT, message == null ? "" : message, defaultValue, AbstractJsonLexerKt.NULL);
                if (result != null) {
                    result.cancel();
                    return true;
                }
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordInterceptedDialog(String kind, String message, String defaultText, String defaultResponse) {
        String url = this._currentURL.getValue();
        InterceptedDialogQueue interceptedDialogQueue = this.dialogQueue;
        String str = url;
        if (str.length() == 0) {
            str = null;
        }
        interceptedDialogQueue.record(kind, message, defaultText, str, defaultResponse);
        Log.i(TAG, "[JSDialog] intercepted " + kind + " on " + url + " — answered " + defaultResponse);
    }

    public final String drainInterceptedDialogReport() {
        return this.dialogQueue.drainReport();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0289 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:101:0x028a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0293  */
    /* JADX WARN: Code duplicated, block: B:105:0x02a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:107:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:109:0x02bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:110:0x02be  */
    /* JADX WARN: Code duplicated, block: B:112:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:119:0x02fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:121:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:123:0x030f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x0310  */
    /* JADX WARN: Code duplicated, block: B:128:0x031e  */
    /* JADX WARN: Code duplicated, block: B:132:0x033e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:136:0x0347  */
    /* JADX WARN: Code duplicated, block: B:147:0x038e  */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0169  */
    /* JADX WARN: Code duplicated, block: B:49:0x016f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0178  */
    /* JADX WARN: Code duplicated, block: B:53:0x018a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x018c  */
    /* JADX WARN: Code duplicated, block: B:57:0x01a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:63:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x01d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:69:0x01e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:75:0x0206 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x0208  */
    /* JADX WARN: Code duplicated, block: B:79:0x0216 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x0218  */
    /* JADX WARN: Code duplicated, block: B:83:0x022c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x022d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0236  */
    /* JADX WARN: Code duplicated, block: B:88:0x0248 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:90:0x024a  */
    /* JADX WARN: Code duplicated, block: B:92:0x025c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x025e  */
    /* JADX WARN: Code duplicated, block: B:96:0x026c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:98:0x026e  */
    public final Object execute(BrowserActionInput browserActionInput, Continuation<? super BrowserActionResult> continuation) throws Throwable {
        C14571 c14571;
        BrowserUseManager browserUseManager;
        BrowserActionInput input;
        Object objWithContext;
        String str;
        String prevUrl;
        Object objNavigate;
        BrowserUseManager browserUseManager2;
        String prevUrl2;
        Object objScreenshot;
        Object objClick;
        Object objType;
        Object text;
        Object objScroll;
        Object pageInfo;
        Object objExecuteJS;
        Object objFindElements;
        Object objHover;
        Object readable;
        Object userAgent;
        Object backbone;
        Object objFetch;
        Object objScrollAndCollect;
        Object objWaitForDomStable;
        BrowserActionResult result;
        Object objAttachSnapshot;
        Object objWithContext2;
        BrowserActionResult result2;
        String newUrl;
        String prevNoHash;
        String curNoHash;
        if (continuation instanceof C14571) {
            c14571 = (C14571) continuation;
            if ((c14571.label & Integer.MIN_VALUE) != 0) {
                c14571.label -= Integer.MIN_VALUE;
            } else {
                c14571 = new C14571(continuation);
            }
        } else {
            c14571 = new C14571(continuation);
        }
        Object $result = c14571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14571.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                browserUseManager = this;
                input = browserActionInput;
                if (browserUseManager.isUnusable()) {
                    if (browserUseManager.isRendererDead) {
                        str = "browser tab renderer process died";
                    } else {
                        String str2 = browserUseManager.wedgeReason;
                        if (str2 == null) {
                            str2 = "unknown";
                        }
                        str = "browser tab stopped responding (" + str2 + ")";
                    }
                    throw new WebViewWedgedException(str);
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                BrowserUseManager$execute$prevUrl$1 browserUseManager$execute$prevUrl$1 = new BrowserUseManager$execute$prevUrl$1(browserUseManager, null);
                c14571.L$0 = browserUseManager;
                c14571.L$1 = input;
                c14571.label = 1;
                objWithContext = BuildersKt.withContext(main, browserUseManager$execute$prevUrl$1, c14571);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                prevUrl = (String) objWithContext;
                switch (WhenMappings.$EnumSwitchMapping$0[input.getAction().ordinal()]) {
                    case 1:
                        String url = input.getUrl();
                        c14571.L$0 = browserUseManager;
                        c14571.L$1 = input;
                        c14571.L$2 = prevUrl;
                        c14571.label = 2;
                        objNavigate = browserUseManager.navigate(url, c14571);
                        if (objNavigate == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        browserUseManager2 = browserUseManager;
                        prevUrl2 = prevUrl;
                        result = (BrowserActionResult) objNavigate;
                        if (result.getSuccess() && BrowserAction.INSTANCE.getVisualChangeActions().contains(input.getAction())) {
                            c14571.L$0 = browserUseManager2;
                            c14571.L$1 = input;
                            c14571.L$2 = prevUrl2;
                            c14571.label = 18;
                            objAttachSnapshot = browserUseManager2.attachSnapshot(result, c14571);
                            if (objAttachSnapshot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            result = (BrowserActionResult) objAttachSnapshot;
                        }
                        if (result.getSuccess() || !BrowserAction.INSTANCE.getVisualChangeActions().contains(input.getAction())) {
                            return result;
                        }
                        MainCoroutineDispatcher main2 = Dispatchers.getMain();
                        BrowserUseManager$execute$newUrl$1 browserUseManager$execute$newUrl$1 = new BrowserUseManager$execute$newUrl$1(browserUseManager2, null);
                        c14571.L$0 = prevUrl2;
                        c14571.L$1 = result;
                        c14571.L$2 = null;
                        c14571.label = 19;
                        objWithContext2 = BuildersKt.withContext(main2, browserUseManager$execute$newUrl$1, c14571);
                        if (objWithContext2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        result2 = result;
                        newUrl = (String) objWithContext2;
                        if (prevUrl2 != null && newUrl != null) {
                            prevNoHash = StringsKt.substringBefore$default(prevUrl2, "#", (String) null, 2, (Object) null);
                            curNoHash = StringsKt.substringBefore$default(newUrl, "#", (String) null, 2, (Object) null);
                            if (!Intrinsics.areEqual(prevNoHash, curNoHash)) {
                                return result2.copy((254 & 1) != 0 ? result2.text : result2.getText() + "\n[URL Changed] Page navigated: " + prevUrl2 + " -> " + newUrl + ". Take a screenshot to see the current state before continuing.", (254 & 2) != 0 ? result2.success : false, (254 & 4) != 0 ? result2.base64Image : null, (254 & 8) != 0 ? result2.imageFilePath : null, (254 & 16) != 0 ? result2.fetchedFileData : null, (254 & 32) != 0 ? result2.fetchedFileName : null, (254 & 64) != 0 ? result2.pageURL : null, (254 & 128) != 0 ? result2.tabId : null);
                            }
                        }
                        return result2;
                    case 2:
                        boolean fullPage = input.getFullPage();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 3;
                        objScreenshot = browserUseManager.screenshot(fullPage, c14571);
                        if (objScreenshot == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objScreenshot;
                    case 3:
                        String selector = input.getSelector();
                        Integer coordinateX = input.getCoordinateX();
                        Integer coordinateY = input.getCoordinateY();
                        c14571.L$0 = browserUseManager;
                        c14571.L$1 = input;
                        c14571.L$2 = prevUrl;
                        c14571.label = 4;
                        objClick = browserUseManager.click(selector, coordinateX, coordinateY, c14571);
                        if (objClick == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        browserUseManager2 = browserUseManager;
                        prevUrl2 = prevUrl;
                        result = (BrowserActionResult) objClick;
                        if (result.getSuccess()) {
                            c14571.L$0 = browserUseManager2;
                            c14571.L$1 = input;
                            c14571.L$2 = prevUrl2;
                            c14571.label = 18;
                            objAttachSnapshot = browserUseManager2.attachSnapshot(result, c14571);
                            if (objAttachSnapshot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            result = (BrowserActionResult) objAttachSnapshot;
                        }
                        if (result.getSuccess()) {
                            return result;
                        }
                        return result;
                    case 4:
                        String selector2 = input.getSelector();
                        String text2 = input.getText();
                        c14571.L$0 = browserUseManager;
                        c14571.L$1 = input;
                        c14571.L$2 = prevUrl;
                        c14571.label = 5;
                        objType = browserUseManager.type(selector2, text2, c14571);
                        if (objType == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        browserUseManager2 = browserUseManager;
                        prevUrl2 = prevUrl;
                        result = (BrowserActionResult) objType;
                        if (result.getSuccess()) {
                            c14571.L$0 = browserUseManager2;
                            c14571.L$1 = input;
                            c14571.L$2 = prevUrl2;
                            c14571.label = 18;
                            objAttachSnapshot = browserUseManager2.attachSnapshot(result, c14571);
                            if (objAttachSnapshot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            result = (BrowserActionResult) objAttachSnapshot;
                        }
                        if (result.getSuccess()) {
                            return result;
                        }
                        return result;
                    case 5:
                        String selector3 = input.getSelector();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 6;
                        text = browserUseManager.getText(selector3, c14571);
                        if (text == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return text;
                    case 6:
                        String selector4 = input.getSelector();
                        ScrollDirection direction = input.getDirection();
                        Integer amount = input.getAmount();
                        c14571.L$0 = browserUseManager;
                        c14571.L$1 = input;
                        c14571.L$2 = prevUrl;
                        c14571.label = 7;
                        objScroll = browserUseManager.scroll(selector4, direction, amount, c14571);
                        if (objScroll == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        browserUseManager2 = browserUseManager;
                        prevUrl2 = prevUrl;
                        result = (BrowserActionResult) objScroll;
                        if (result.getSuccess()) {
                            c14571.L$0 = browserUseManager2;
                            c14571.L$1 = input;
                            c14571.L$2 = prevUrl2;
                            c14571.label = 18;
                            objAttachSnapshot = browserUseManager2.attachSnapshot(result, c14571);
                            if (objAttachSnapshot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            result = (BrowserActionResult) objAttachSnapshot;
                        }
                        if (result.getSuccess()) {
                            return result;
                        }
                        return result;
                    case 7:
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 8;
                        pageInfo = browserUseManager.getPageInfo(c14571);
                        if (pageInfo == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return pageInfo;
                    case 8:
                        String script = input.getScript();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 9;
                        objExecuteJS = browserUseManager.executeJS(script, c14571);
                        if (objExecuteJS == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objExecuteJS;
                    case 9:
                        String selector5 = input.getSelector();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 10;
                        objFindElements = browserUseManager.findElements(selector5, c14571);
                        if (objFindElements == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objFindElements;
                    case 10:
                        String selector6 = input.getSelector();
                        c14571.L$0 = browserUseManager;
                        c14571.L$1 = input;
                        c14571.L$2 = prevUrl;
                        c14571.label = 11;
                        objHover = browserUseManager.hover(selector6, c14571);
                        if (objHover == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        browserUseManager2 = browserUseManager;
                        prevUrl2 = prevUrl;
                        result = (BrowserActionResult) objHover;
                        if (result.getSuccess()) {
                            c14571.L$0 = browserUseManager2;
                            c14571.L$1 = input;
                            c14571.L$2 = prevUrl2;
                            c14571.label = 18;
                            objAttachSnapshot = browserUseManager2.attachSnapshot(result, c14571);
                            if (objAttachSnapshot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            result = (BrowserActionResult) objAttachSnapshot;
                        }
                        if (result.getSuccess()) {
                            return result;
                        }
                        return result;
                    case 11:
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 12;
                        readable = browserUseManager.getReadable(c14571);
                        if (readable == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return readable;
                    case 12:
                        UserAgentProfile userAgent2 = input.getUserAgent();
                        String userAgentRaw = input.getUserAgentRaw();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 13;
                        userAgent = browserUseManager.setUserAgent(userAgent2, userAgentRaw, c14571);
                        if (userAgent == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return userAgent;
                    case 13:
                        return BrowserActionResult.INSTANCE.error("set_viewport must be routed through BrowserTabPool");
                    case 14:
                        Integer maxDepth = input.getMaxDepth();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 14;
                        backbone = browserUseManager.getBackbone(maxDepth, c14571);
                        if (backbone == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return backbone;
                    case 15:
                        String url2 = input.getUrl();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 15;
                        objFetch = browserUseManager.fetch(url2, c14571);
                        if (objFetch == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objFetch;
                    case 16:
                        return browserUseManager.getCookies(input.getKeywords(), input.getFuzzy());
                    case 17:
                        return browserUseManager.setCookies(input.getCookies());
                    case 18:
                        Integer scrollCount = input.getScrollCount();
                        String itemSelector = input.getItemSelector();
                        List<String> keywords = input.getKeywords();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 16;
                        objScrollAndCollect = browserUseManager.scrollAndCollect(scrollCount, itemSelector, keywords, c14571);
                        if (objScrollAndCollect == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objScrollAndCollect;
                    case 19:
                        Integer timeoutMs = input.getTimeoutMs();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 17;
                        objWaitForDomStable = browserUseManager.waitForDomStable(timeoutMs, c14571);
                        if (objWaitForDomStable == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objWaitForDomStable;
                    case 20:
                    case 21:
                    case 22:
                        return BrowserActionResult.INSTANCE.error("Tab management actions must be routed through BrowserTabPool");
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 1:
                BrowserActionInput input2 = (BrowserActionInput) c14571.L$1;
                BrowserUseManager browserUseManager3 = (BrowserUseManager) c14571.L$0;
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                input = input2;
                browserUseManager = browserUseManager3;
                prevUrl = (String) objWithContext;
                switch (WhenMappings.$EnumSwitchMapping$0[input.getAction().ordinal()]) {
                    case 1:
                        String url3 = input.getUrl();
                        c14571.L$0 = browserUseManager;
                        c14571.L$1 = input;
                        c14571.L$2 = prevUrl;
                        c14571.label = 2;
                        objNavigate = browserUseManager.navigate(url3, c14571);
                        if (objNavigate == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        browserUseManager2 = browserUseManager;
                        prevUrl2 = prevUrl;
                        result = (BrowserActionResult) objNavigate;
                        if (result.getSuccess()) {
                            c14571.L$0 = browserUseManager2;
                            c14571.L$1 = input;
                            c14571.L$2 = prevUrl2;
                            c14571.label = 18;
                            objAttachSnapshot = browserUseManager2.attachSnapshot(result, c14571);
                            if (objAttachSnapshot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            result = (BrowserActionResult) objAttachSnapshot;
                        }
                        if (result.getSuccess()) {
                            return result;
                        }
                        return result;
                    case 2:
                        boolean fullPage2 = input.getFullPage();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 3;
                        objScreenshot = browserUseManager.screenshot(fullPage2, c14571);
                        if (objScreenshot == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objScreenshot;
                    case 3:
                        String selector7 = input.getSelector();
                        Integer coordinateX2 = input.getCoordinateX();
                        Integer coordinateY2 = input.getCoordinateY();
                        c14571.L$0 = browserUseManager;
                        c14571.L$1 = input;
                        c14571.L$2 = prevUrl;
                        c14571.label = 4;
                        objClick = browserUseManager.click(selector7, coordinateX2, coordinateY2, c14571);
                        if (objClick == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        browserUseManager2 = browserUseManager;
                        prevUrl2 = prevUrl;
                        result = (BrowserActionResult) objClick;
                        if (result.getSuccess()) {
                            c14571.L$0 = browserUseManager2;
                            c14571.L$1 = input;
                            c14571.L$2 = prevUrl2;
                            c14571.label = 18;
                            objAttachSnapshot = browserUseManager2.attachSnapshot(result, c14571);
                            if (objAttachSnapshot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            result = (BrowserActionResult) objAttachSnapshot;
                        }
                        if (result.getSuccess()) {
                            return result;
                        }
                        return result;
                    case 4:
                        String selector8 = input.getSelector();
                        String text3 = input.getText();
                        c14571.L$0 = browserUseManager;
                        c14571.L$1 = input;
                        c14571.L$2 = prevUrl;
                        c14571.label = 5;
                        objType = browserUseManager.type(selector8, text3, c14571);
                        if (objType == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        browserUseManager2 = browserUseManager;
                        prevUrl2 = prevUrl;
                        result = (BrowserActionResult) objType;
                        if (result.getSuccess()) {
                            c14571.L$0 = browserUseManager2;
                            c14571.L$1 = input;
                            c14571.L$2 = prevUrl2;
                            c14571.label = 18;
                            objAttachSnapshot = browserUseManager2.attachSnapshot(result, c14571);
                            if (objAttachSnapshot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            result = (BrowserActionResult) objAttachSnapshot;
                        }
                        if (result.getSuccess()) {
                            return result;
                        }
                        return result;
                    case 5:
                        String selector9 = input.getSelector();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 6;
                        text = browserUseManager.getText(selector9, c14571);
                        if (text == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return text;
                    case 6:
                        String selector10 = input.getSelector();
                        ScrollDirection direction2 = input.getDirection();
                        Integer amount2 = input.getAmount();
                        c14571.L$0 = browserUseManager;
                        c14571.L$1 = input;
                        c14571.L$2 = prevUrl;
                        c14571.label = 7;
                        objScroll = browserUseManager.scroll(selector10, direction2, amount2, c14571);
                        if (objScroll == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        browserUseManager2 = browserUseManager;
                        prevUrl2 = prevUrl;
                        result = (BrowserActionResult) objScroll;
                        if (result.getSuccess()) {
                            c14571.L$0 = browserUseManager2;
                            c14571.L$1 = input;
                            c14571.L$2 = prevUrl2;
                            c14571.label = 18;
                            objAttachSnapshot = browserUseManager2.attachSnapshot(result, c14571);
                            if (objAttachSnapshot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            result = (BrowserActionResult) objAttachSnapshot;
                        }
                        if (result.getSuccess()) {
                            return result;
                        }
                        return result;
                    case 7:
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 8;
                        pageInfo = browserUseManager.getPageInfo(c14571);
                        if (pageInfo == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return pageInfo;
                    case 8:
                        String script2 = input.getScript();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 9;
                        objExecuteJS = browserUseManager.executeJS(script2, c14571);
                        if (objExecuteJS == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objExecuteJS;
                    case 9:
                        String selector11 = input.getSelector();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 10;
                        objFindElements = browserUseManager.findElements(selector11, c14571);
                        if (objFindElements == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objFindElements;
                    case 10:
                        String selector12 = input.getSelector();
                        c14571.L$0 = browserUseManager;
                        c14571.L$1 = input;
                        c14571.L$2 = prevUrl;
                        c14571.label = 11;
                        objHover = browserUseManager.hover(selector12, c14571);
                        if (objHover == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        browserUseManager2 = browserUseManager;
                        prevUrl2 = prevUrl;
                        result = (BrowserActionResult) objHover;
                        if (result.getSuccess()) {
                            c14571.L$0 = browserUseManager2;
                            c14571.L$1 = input;
                            c14571.L$2 = prevUrl2;
                            c14571.label = 18;
                            objAttachSnapshot = browserUseManager2.attachSnapshot(result, c14571);
                            if (objAttachSnapshot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            result = (BrowserActionResult) objAttachSnapshot;
                        }
                        if (result.getSuccess()) {
                            return result;
                        }
                        return result;
                    case 11:
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 12;
                        readable = browserUseManager.getReadable(c14571);
                        if (readable == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return readable;
                    case 12:
                        UserAgentProfile userAgent3 = input.getUserAgent();
                        String userAgentRaw2 = input.getUserAgentRaw();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 13;
                        userAgent = browserUseManager.setUserAgent(userAgent3, userAgentRaw2, c14571);
                        if (userAgent == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return userAgent;
                    case 13:
                        return BrowserActionResult.INSTANCE.error("set_viewport must be routed through BrowserTabPool");
                    case 14:
                        Integer maxDepth2 = input.getMaxDepth();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 14;
                        backbone = browserUseManager.getBackbone(maxDepth2, c14571);
                        if (backbone == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return backbone;
                    case 15:
                        String url4 = input.getUrl();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 15;
                        objFetch = browserUseManager.fetch(url4, c14571);
                        if (objFetch == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objFetch;
                    case 16:
                        return browserUseManager.getCookies(input.getKeywords(), input.getFuzzy());
                    case 17:
                        return browserUseManager.setCookies(input.getCookies());
                    case 18:
                        Integer scrollCount2 = input.getScrollCount();
                        String itemSelector2 = input.getItemSelector();
                        List<String> keywords2 = input.getKeywords();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 16;
                        objScrollAndCollect = browserUseManager.scrollAndCollect(scrollCount2, itemSelector2, keywords2, c14571);
                        if (objScrollAndCollect == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objScrollAndCollect;
                    case 19:
                        Integer timeoutMs2 = input.getTimeoutMs();
                        c14571.L$0 = null;
                        c14571.L$1 = null;
                        c14571.label = 17;
                        objWaitForDomStable = browserUseManager.waitForDomStable(timeoutMs2, c14571);
                        if (objWaitForDomStable == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objWaitForDomStable;
                    case 20:
                    case 21:
                    case 22:
                        return BrowserActionResult.INSTANCE.error("Tab management actions must be routed through BrowserTabPool");
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 2:
                prevUrl2 = (String) c14571.L$2;
                input = (BrowserActionInput) c14571.L$1;
                browserUseManager2 = (BrowserUseManager) c14571.L$0;
                ResultKt.throwOnFailure($result);
                objNavigate = $result;
                result = (BrowserActionResult) objNavigate;
                if (result.getSuccess()) {
                    c14571.L$0 = browserUseManager2;
                    c14571.L$1 = input;
                    c14571.L$2 = prevUrl2;
                    c14571.label = 18;
                    objAttachSnapshot = browserUseManager2.attachSnapshot(result, c14571);
                    if (objAttachSnapshot == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    result = (BrowserActionResult) objAttachSnapshot;
                }
                if (result.getSuccess()) {
                    return result;
                }
                return result;
            case 3:
                ResultKt.throwOnFailure($result);
                return $result;
            case 4:
                prevUrl2 = (String) c14571.L$2;
                input = (BrowserActionInput) c14571.L$1;
                browserUseManager2 = (BrowserUseManager) c14571.L$0;
                ResultKt.throwOnFailure($result);
                objClick = $result;
                result = (BrowserActionResult) objClick;
                if (result.getSuccess()) {
                    c14571.L$0 = browserUseManager2;
                    c14571.L$1 = input;
                    c14571.L$2 = prevUrl2;
                    c14571.label = 18;
                    objAttachSnapshot = browserUseManager2.attachSnapshot(result, c14571);
                    if (objAttachSnapshot == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    result = (BrowserActionResult) objAttachSnapshot;
                }
                if (result.getSuccess()) {
                    return result;
                }
                return result;
            case 5:
                prevUrl2 = (String) c14571.L$2;
                input = (BrowserActionInput) c14571.L$1;
                browserUseManager2 = (BrowserUseManager) c14571.L$0;
                ResultKt.throwOnFailure($result);
                objType = $result;
                result = (BrowserActionResult) objType;
                if (result.getSuccess()) {
                    c14571.L$0 = browserUseManager2;
                    c14571.L$1 = input;
                    c14571.L$2 = prevUrl2;
                    c14571.label = 18;
                    objAttachSnapshot = browserUseManager2.attachSnapshot(result, c14571);
                    if (objAttachSnapshot == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    result = (BrowserActionResult) objAttachSnapshot;
                }
                if (result.getSuccess()) {
                    return result;
                }
                return result;
            case 6:
                ResultKt.throwOnFailure($result);
                return $result;
            case 7:
                prevUrl2 = (String) c14571.L$2;
                input = (BrowserActionInput) c14571.L$1;
                browserUseManager2 = (BrowserUseManager) c14571.L$0;
                ResultKt.throwOnFailure($result);
                objScroll = $result;
                result = (BrowserActionResult) objScroll;
                if (result.getSuccess()) {
                    c14571.L$0 = browserUseManager2;
                    c14571.L$1 = input;
                    c14571.L$2 = prevUrl2;
                    c14571.label = 18;
                    objAttachSnapshot = browserUseManager2.attachSnapshot(result, c14571);
                    if (objAttachSnapshot == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    result = (BrowserActionResult) objAttachSnapshot;
                }
                if (result.getSuccess()) {
                    return result;
                }
                return result;
            case 8:
                ResultKt.throwOnFailure($result);
                return $result;
            case 9:
                ResultKt.throwOnFailure($result);
                return $result;
            case 10:
                ResultKt.throwOnFailure($result);
                return $result;
            case 11:
                prevUrl2 = (String) c14571.L$2;
                input = (BrowserActionInput) c14571.L$1;
                browserUseManager2 = (BrowserUseManager) c14571.L$0;
                ResultKt.throwOnFailure($result);
                objHover = $result;
                result = (BrowserActionResult) objHover;
                if (result.getSuccess()) {
                    c14571.L$0 = browserUseManager2;
                    c14571.L$1 = input;
                    c14571.L$2 = prevUrl2;
                    c14571.label = 18;
                    objAttachSnapshot = browserUseManager2.attachSnapshot(result, c14571);
                    if (objAttachSnapshot == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    result = (BrowserActionResult) objAttachSnapshot;
                }
                if (result.getSuccess()) {
                    return result;
                }
                return result;
            case 12:
                ResultKt.throwOnFailure($result);
                return $result;
            case 13:
                ResultKt.throwOnFailure($result);
                return $result;
            case 14:
                ResultKt.throwOnFailure($result);
                return $result;
            case 15:
                ResultKt.throwOnFailure($result);
                return $result;
            case 16:
                ResultKt.throwOnFailure($result);
                return $result;
            case 17:
                ResultKt.throwOnFailure($result);
                return $result;
            case 18:
                prevUrl2 = (String) c14571.L$2;
                input = (BrowserActionInput) c14571.L$1;
                browserUseManager2 = (BrowserUseManager) c14571.L$0;
                ResultKt.throwOnFailure($result);
                objAttachSnapshot = $result;
                result = (BrowserActionResult) objAttachSnapshot;
                if (result.getSuccess()) {
                    return result;
                }
                return result;
            case 19:
                BrowserActionResult result3 = (BrowserActionResult) c14571.L$1;
                prevUrl2 = (String) c14571.L$0;
                ResultKt.throwOnFailure($result);
                objWithContext2 = $result;
                result2 = result3;
                newUrl = (String) objWithContext2;
                if (prevUrl2 != null) {
                    prevNoHash = StringsKt.substringBefore$default(prevUrl2, "#", (String) null, 2, (Object) null);
                    curNoHash = StringsKt.substringBefore$default(newUrl, "#", (String) null, 2, (Object) null);
                    if (!Intrinsics.areEqual(prevNoHash, curNoHash)) {
                        return result2.copy((254 & 1) != 0 ? result2.text : result2.getText() + "\n[URL Changed] Page navigated: " + prevUrl2 + " -> " + newUrl + ". Take a screenshot to see the current state before continuing.", (254 & 2) != 0 ? result2.success : false, (254 & 4) != 0 ? result2.base64Image : null, (254 & 8) != 0 ? result2.imageFilePath : null, (254 & 16) != 0 ? result2.fetchedFileData : null, (254 & 32) != 0 ? result2.fetchedFileName : null, (254 & 64) != 0 ? result2.pageURL : null, (254 & 128) != 0 ? result2.tabId : null);
                    }
                }
                return result2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0084 A[Catch: Exception -> 0x00ab, TRY_LEAVE, TryCatch #1 {Exception -> 0x00ab, blocks: (B:28:0x007f, B:31:0x0084), top: B:41:0x007f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final Object attachSnapshot(BrowserActionResult browserActionResult, Continuation<? super BrowserActionResult> continuation) {
        C14501 c14501;
        BrowserUseManager browserUseManager;
        BrowserActionResult result;
        Object objCaptureWebViewBitmap;
        BrowserUseManager browserUseManager2;
        BrowserActionResult result2;
        Bitmap bitmap;
        if (continuation instanceof C14501) {
            c14501 = (C14501) continuation;
            if ((c14501.label & Integer.MIN_VALUE) != 0) {
                c14501.label -= Integer.MIN_VALUE;
            } else {
                c14501 = new C14501(continuation);
            }
        } else {
            c14501 = new C14501(continuation);
        }
        C14501 c14502 = c14501;
        Object $result = c14502.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object obj = c14502.label;
        try {
            switch (obj) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    browserUseManager = this;
                    result = browserActionResult;
                    try {
                        c14502.L$0 = browserUseManager;
                        c14502.L$1 = result;
                        c14502.label = 1;
                        if (DelayKt.delay(300L, c14502) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        c14502.L$0 = browserUseManager;
                        c14502.L$1 = result;
                        c14502.label = 2;
                        objCaptureWebViewBitmap = browserUseManager.captureWebViewBitmap(true, c14502);
                        if (objCaptureWebViewBitmap == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        browserUseManager2 = browserUseManager;
                        result2 = result;
                        try {
                            bitmap = (Bitmap) objCaptureWebViewBitmap;
                            if (bitmap == null) {
                                return result2;
                            }
                            File file = browserUseManager2.saveBitmapToFile(bitmap, "snapshot", SNAPSHOT_QUALITY);
                            bitmap.recycle();
                            String absolutePath = file.getAbsolutePath();
                            BrowserActionResult browserActionResult2 = result2;
                            return browserActionResult2.copy((254 & 1) != 0 ? browserActionResult2.text : null, (254 & 2) != 0 ? browserActionResult2.success : false, (254 & 4) != 0 ? browserActionResult2.base64Image : null, (254 & 8) != 0 ? browserActionResult2.imageFilePath : absolutePath, (254 & 16) != 0 ? browserActionResult2.fetchedFileData : null, (254 & 32) != 0 ? browserActionResult2.fetchedFileName : null, (254 & 64) != 0 ? browserActionResult2.pageURL : null, (254 & 128) != 0 ? browserActionResult2.tabId : null);
                        } catch (Exception e) {
                            e = e;
                            obj = result2;
                            Log.w(TAG, "Auto-snapshot failed: " + e.getMessage());
                            return obj;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        obj = result;
                        Log.w(TAG, "Auto-snapshot failed: " + e.getMessage());
                        return obj;
                    }
                case 1:
                    BrowserActionResult result3 = (BrowserActionResult) c14502.L$1;
                    BrowserUseManager browserUseManager3 = (BrowserUseManager) c14502.L$0;
                    ResultKt.throwOnFailure($result);
                    result = result3;
                    browserUseManager = browserUseManager3;
                    c14502.L$0 = browserUseManager;
                    c14502.L$1 = result;
                    c14502.label = 2;
                    objCaptureWebViewBitmap = browserUseManager.captureWebViewBitmap(true, c14502);
                    if (objCaptureWebViewBitmap == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    browserUseManager2 = browserUseManager;
                    result2 = result;
                    bitmap = (Bitmap) objCaptureWebViewBitmap;
                    if (bitmap == null) {
                        return result2;
                    }
                    File file2 = browserUseManager2.saveBitmapToFile(bitmap, "snapshot", SNAPSHOT_QUALITY);
                    bitmap.recycle();
                    String absolutePath2 = file2.getAbsolutePath();
                    BrowserActionResult browserActionResult3 = result2;
                    return browserActionResult3.copy((254 & 1) != 0 ? browserActionResult3.text : null, (254 & 2) != 0 ? browserActionResult3.success : false, (254 & 4) != 0 ? browserActionResult3.base64Image : null, (254 & 8) != 0 ? browserActionResult3.imageFilePath : absolutePath2, (254 & 16) != 0 ? browserActionResult3.fetchedFileData : null, (254 & 32) != 0 ? browserActionResult3.fetchedFileName : null, (254 & 64) != 0 ? browserActionResult3.pageURL : null, (254 & 128) != 0 ? browserActionResult3.tabId : null);
                case 2:
                    BrowserActionResult result4 = (BrowserActionResult) c14502.L$1;
                    browserUseManager2 = (BrowserUseManager) c14502.L$0;
                    ResultKt.throwOnFailure($result);
                    objCaptureWebViewBitmap = $result;
                    result2 = result4;
                    bitmap = (Bitmap) objCaptureWebViewBitmap;
                    if (bitmap == null) {
                        return result2;
                    }
                    File file3 = browserUseManager2.saveBitmapToFile(bitmap, "snapshot", SNAPSHOT_QUALITY);
                    bitmap.recycle();
                    String absolutePath3 = file3.getAbsolutePath();
                    BrowserActionResult browserActionResult4 = result2;
                    return browserActionResult4.copy((254 & 1) != 0 ? browserActionResult4.text : null, (254 & 2) != 0 ? browserActionResult4.success : false, (254 & 4) != 0 ? browserActionResult4.base64Image : null, (254 & 8) != 0 ? browserActionResult4.imageFilePath : absolutePath3, (254 & 16) != 0 ? browserActionResult4.fetchedFileData : null, (254 & 32) != 0 ? browserActionResult4.fetchedFileName : null, (254 & 64) != 0 ? browserActionResult4.pageURL : null, (254 & 128) != 0 ? browserActionResult4.tabId : null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x0108 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0109  */
    /* JADX WARN: Code duplicated, block: B:44:0x0120  */
    /* JADX WARN: Code duplicated, block: B:46:0x0123  */
    /* JADX WARN: Code duplicated, block: B:49:0x0147 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v8, types: [T, java.lang.String] */
    public final Object navigate(String str, Continuation<? super BrowserActionResult> continuation) throws Throwable {
        C14621 c14621;
        final BrowserUseManager browserUseManager;
        final CompletableDeferred<Unit> completableDeferred;
        final Ref.ObjectRef normalized;
        Handler handler;
        Runnable timeoutRunnable;
        Handler handler2;
        Runnable timeoutRunnable2;
        String value;
        Object objNavigationMetadata;
        if (continuation instanceof C14621) {
            c14621 = (C14621) continuation;
            if ((c14621.label & Integer.MIN_VALUE) != 0) {
                c14621.label -= Integer.MIN_VALUE;
            } else {
                c14621 = new C14621(continuation);
            }
        } else {
            c14621 = new C14621(continuation);
        }
        C14621 c14622 = c14621;
        Object $result = c14622.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14622.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String str2 = str;
                if (str2 == null || str2.length() == 0) {
                    return BrowserActionResult.INSTANCE.error("Missing 'url' parameter");
                }
                Ref.ObjectRef normalized2 = new Ref.ObjectRef();
                normalized2.element = str;
                if (!StringsKt.contains$default((CharSequence) normalized2.element, (CharSequence) "://", false, 2, (Object) null)) {
                    normalized2.element = "https://" + normalized2.element;
                }
                CompletableDeferred<Unit> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                this.navigationDeferred = completableDeferredCompletableDeferred$default;
                this._isLoading.setValue(Boxing.boxBoolean(true));
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C14632 c14632 = new C14632(normalized2, null);
                c14622.L$0 = this;
                c14622.L$1 = normalized2;
                c14622.L$2 = completableDeferredCompletableDeferred$default;
                c14622.label = 1;
                if (BuildersKt.withContext(main, c14632, c14622) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                browserUseManager = this;
                completableDeferred = completableDeferredCompletableDeferred$default;
                normalized = normalized2;
                handler = new Handler(Looper.getMainLooper());
                timeoutRunnable = new Runnable() { // from class: com.openminis.app.browser.BrowserUseManager$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        BrowserUseManager.navigate$lambda$11(this.f$0, completableDeferred, normalized);
                    }
                };
                handler.postDelayed(timeoutRunnable, 30000L);
                try {
                    c14622.L$0 = browserUseManager;
                    c14622.L$1 = normalized;
                    c14622.L$2 = handler;
                    c14622.L$3 = timeoutRunnable;
                    c14622.label = 2;
                    if (completableDeferred.await(c14622) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    handler2 = handler;
                    timeoutRunnable2 = timeoutRunnable;
                    handler2.removeCallbacks(timeoutRunnable2);
                    MutableStateFlow<String> mutableStateFlow = browserUseManager._currentURL;
                    value = browserUseManager._currentURL.getValue();
                    if (value.length() == 0) {
                        value = (String) normalized.element;
                    }
                    mutableStateFlow.setValue(value);
                    browserUseManager._isLoading.setValue(Boxing.boxBoolean(false));
                    c14622.L$0 = null;
                    c14622.L$1 = null;
                    c14622.L$2 = null;
                    c14622.L$3 = null;
                    c14622.label = 3;
                    objNavigationMetadata = browserUseManager.navigationMetadata(c14622);
                    if (objNavigationMetadata == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String meta = (String) objNavigationMetadata;
                    return new BrowserActionResult(meta, false, null, null, null, null, null, null, 254, null);
                } catch (Throwable th) {
                    th = th;
                    handler2 = handler;
                    timeoutRunnable2 = timeoutRunnable;
                    handler2.removeCallbacks(timeoutRunnable2);
                    throw th;
                }
            case 1:
                completableDeferred = (CompletableDeferred) c14622.L$2;
                normalized = (Ref.ObjectRef) c14622.L$1;
                browserUseManager = (BrowserUseManager) c14622.L$0;
                ResultKt.throwOnFailure($result);
                handler = new Handler(Looper.getMainLooper());
                timeoutRunnable = new Runnable() { // from class: com.openminis.app.browser.BrowserUseManager$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        BrowserUseManager.navigate$lambda$11(this.f$0, completableDeferred, normalized);
                    }
                };
                handler.postDelayed(timeoutRunnable, 30000L);
                c14622.L$0 = browserUseManager;
                c14622.L$1 = normalized;
                c14622.L$2 = handler;
                c14622.L$3 = timeoutRunnable;
                c14622.label = 2;
                if (completableDeferred.await(c14622) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                handler2 = handler;
                timeoutRunnable2 = timeoutRunnable;
                handler2.removeCallbacks(timeoutRunnable2);
                MutableStateFlow<String> mutableStateFlow2 = browserUseManager._currentURL;
                value = browserUseManager._currentURL.getValue();
                if (value.length() == 0) {
                    value = (String) normalized.element;
                }
                mutableStateFlow2.setValue(value);
                browserUseManager._isLoading.setValue(Boxing.boxBoolean(false));
                c14622.L$0 = null;
                c14622.L$1 = null;
                c14622.L$2 = null;
                c14622.L$3 = null;
                c14622.label = 3;
                objNavigationMetadata = browserUseManager.navigationMetadata(c14622);
                if (objNavigationMetadata == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String meta2 = (String) objNavigationMetadata;
                return new BrowserActionResult(meta2, false, null, null, null, null, null, null, 254, null);
            case 2:
                timeoutRunnable2 = (Runnable) c14622.L$3;
                handler2 = (Handler) c14622.L$2;
                normalized = (Ref.ObjectRef) c14622.L$1;
                browserUseManager = (BrowserUseManager) c14622.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    handler2.removeCallbacks(timeoutRunnable2);
                    MutableStateFlow<String> mutableStateFlow3 = browserUseManager._currentURL;
                    value = browserUseManager._currentURL.getValue();
                    if (value.length() == 0) {
                        value = (String) normalized.element;
                    }
                    mutableStateFlow3.setValue(value);
                    browserUseManager._isLoading.setValue(Boxing.boxBoolean(false));
                    c14622.L$0 = null;
                    c14622.L$1 = null;
                    c14622.L$2 = null;
                    c14622.L$3 = null;
                    c14622.label = 3;
                    objNavigationMetadata = browserUseManager.navigationMetadata(c14622);
                    if (objNavigationMetadata == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String meta3 = (String) objNavigationMetadata;
                    return new BrowserActionResult(meta3, false, null, null, null, null, null, null, 254, null);
                } catch (Throwable th2) {
                    th = th2;
                    handler2.removeCallbacks(timeoutRunnable2);
                    throw th;
                }
            case 3:
                ResultKt.throwOnFailure($result);
                objNavigationMetadata = $result;
                String meta4 = (String) objNavigationMetadata;
                return new BrowserActionResult(meta4, false, null, null, null, null, null, null, 254, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$navigate$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager$navigate$2", f = "BrowserUseManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14632 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<String> $normalized;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14632(Ref.ObjectRef<String> objectRef, Continuation<? super C14632> continuation) {
            super(2, continuation);
            this.$normalized = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserUseManager.this.new C14632(this.$normalized, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14632) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Pair pair = BrowserUseManager.this.lastAppliedViewport;
                    if (pair != null) {
                        BrowserUseManager browserUseManager = BrowserUseManager.this;
                        int w = ((Number) pair.component1()).intValue();
                        int h = ((Number) pair.component2()).intValue();
                        browserUseManager.applyViewport(w, h);
                    }
                    BrowserUseManager.this.getWebView().loadUrl(this.$normalized.element);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void navigate$lambda$11(BrowserUseManager this$0, CompletableDeferred $deferred, Ref.ObjectRef $normalized) {
        if (this$0.navigationDeferred == $deferred) {
            Log.w(TAG, "Navigation timed out for " + $normalized.element);
            this$0._isLoading.setValue(false);
            $deferred.complete(Unit.INSTANCE);
            this$0.navigationDeferred = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:38:0x0130  */
    /* JADX WARN: Code duplicated, block: B:39:0x0133  */
    /* JADX WARN: Code duplicated, block: B:41:0x0137  */
    /* JADX WARN: Code duplicated, block: B:45:0x017b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0208  */
    /* JADX WARN: Code duplicated, block: B:57:0x020b  */
    /* JADX WARN: Code duplicated, block: B:59:0x020e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object navigationMetadata(Continuation<? super String> continuation) {
        C14641 c14641;
        boolean z;
        String url;
        String title;
        BrowserUseManager browserUseManager;
        Object objEvaluateJavascript$default;
        String url2;
        String url3;
        StringBuilder $this$navigationMetadata_u24lambda_u2413;
        boolean z2;
        int pageW;
        int pageH;
        int vpW;
        int vpH;
        Pair<Integer, Integer> viewportSize;
        StringBuilder $this$navigationMetadata_u24lambda_u2414;
        boolean z3;
        if (continuation instanceof C14641) {
            c14641 = (C14641) continuation;
            if ((c14641.label & Integer.MIN_VALUE) != 0) {
                c14641.label -= Integer.MIN_VALUE;
            } else {
                c14641 = new C14641(continuation);
            }
        } else {
            c14641 = new C14641(continuation);
        }
        C14641 c14642 = c14641;
        Object $result = c14642.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14642.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String url4 = this._currentURL.getValue();
                String title2 = this._pageTitle.getValue();
                try {
                    c14642.L$0 = this;
                    c14642.L$1 = url4;
                    c14642.L$2 = title2;
                    c14642.label = 1;
                    browserUseManager = this;
                    z = true;
                    try {
                        objEvaluateJavascript$default = evaluateJavascript$default(this, "JSON.stringify({sx:window.scrollX||0,sy:window.scrollY||0,pw:document.documentElement.scrollWidth||0,ph:document.documentElement.scrollHeight||0,vw:window.innerWidth||0,vh:window.innerHeight||0})", 0L, c14642, 2, null);
                        if (objEvaluateJavascript$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        url2 = url4;
                        url3 = title2;
                        try {
                            String scrollInfo = (String) objEvaluateJavascript$default;
                            int scrollX = 0;
                            int scrollY = 0;
                            pageW = 0;
                            pageH = 0;
                            vpW = 0;
                            vpH = 0;
                            try {
                                JSONObject info = new JSONObject(scrollInfo);
                                scrollX = info.optInt("sx");
                                scrollY = info.optInt("sy");
                                pageW = info.optInt("pw");
                                pageH = info.optInt("ph");
                                vpW = info.optInt("vw");
                                vpH = info.optInt("vh");
                            } catch (Exception e) {
                            }
                            viewportSize = browserUseManager.getCurrentProfile().getViewportSize();
                            if (vpW <= 0) {
                                vpW = viewportSize.getFirst().intValue();
                            }
                            if (vpH <= 0) {
                                vpH = viewportSize.getSecond().intValue();
                            }
                            int effectiveVpH = vpH;
                            $this$navigationMetadata_u24lambda_u2414 = new StringBuilder();
                            $this$navigationMetadata_u24lambda_u2414.append("Navigated to " + url2).append('\n');
                            if (url3.length() > 0) {
                                z3 = z;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                $this$navigationMetadata_u24lambda_u2414.append("  Title: " + url3).append('\n');
                            }
                            $this$navigationMetadata_u24lambda_u2414.append("  Viewport: " + vpW + "x" + effectiveVpH).append('\n');
                            if (pageW <= 0 || pageH > 0) {
                                $this$navigationMetadata_u24lambda_u2414.append("  Page size: " + pageW + "x" + pageH).append('\n');
                            }
                            $this$navigationMetadata_u24lambda_u2414.append("  Scroll position: (" + scrollX + ReadableCore.listSeparatorKey + scrollY + ")");
                            return $this$navigationMetadata_u24lambda_u2414.toString();
                        } catch (WebViewWedgedException e2) {
                            e = e2;
                            title = url3;
                            url = url2;
                            $this$navigationMetadata_u24lambda_u2413 = new StringBuilder();
                            $this$navigationMetadata_u24lambda_u2413.append("Navigated to " + url).append('\n');
                            if (title.length() > 0) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                $this$navigationMetadata_u24lambda_u2413.append("  Title: " + title).append('\n');
                            }
                            $this$navigationMetadata_u24lambda_u2413.append("  (page metrics unavailable: " + e.getMessage() + ")");
                            return $this$navigationMetadata_u24lambda_u2413.toString();
                        }
                    } catch (WebViewWedgedException e3) {
                        e = e3;
                        url = url4;
                        title = title2;
                        $this$navigationMetadata_u24lambda_u2413 = new StringBuilder();
                        $this$navigationMetadata_u24lambda_u2413.append("Navigated to " + url).append('\n');
                        if (title.length() > 0) {
                            z2 = z;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            $this$navigationMetadata_u24lambda_u2413.append("  Title: " + title).append('\n');
                        }
                        $this$navigationMetadata_u24lambda_u2413.append("  (page metrics unavailable: " + e.getMessage() + ")");
                        return $this$navigationMetadata_u24lambda_u2413.toString();
                    }
                } catch (WebViewWedgedException e4) {
                    e = e4;
                    z = true;
                    url = url4;
                    title = title2;
                }
                break;
            case 1:
                title = (String) c14642.L$2;
                url = (String) c14642.L$1;
                BrowserUseManager browserUseManager2 = (BrowserUseManager) c14642.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    browserUseManager = browserUseManager2;
                    url2 = url;
                    z = true;
                    url3 = title;
                    objEvaluateJavascript$default = $result;
                    String scrollInfo2 = (String) objEvaluateJavascript$default;
                    int scrollX2 = 0;
                    int scrollY2 = 0;
                    pageW = 0;
                    pageH = 0;
                    vpW = 0;
                    vpH = 0;
                    JSONObject info2 = new JSONObject(scrollInfo2);
                    scrollX2 = info2.optInt("sx");
                    scrollY2 = info2.optInt("sy");
                    pageW = info2.optInt("pw");
                    pageH = info2.optInt("ph");
                    vpW = info2.optInt("vw");
                    vpH = info2.optInt("vh");
                    viewportSize = browserUseManager.getCurrentProfile().getViewportSize();
                    if (vpW <= 0) {
                        vpW = viewportSize.getFirst().intValue();
                    }
                    if (vpH <= 0) {
                        vpH = viewportSize.getSecond().intValue();
                    }
                    int effectiveVpH2 = vpH;
                    $this$navigationMetadata_u24lambda_u2414 = new StringBuilder();
                    $this$navigationMetadata_u24lambda_u2414.append("Navigated to " + url2).append('\n');
                    if (url3.length() > 0) {
                        z3 = z;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        $this$navigationMetadata_u24lambda_u2414.append("  Title: " + url3).append('\n');
                    }
                    $this$navigationMetadata_u24lambda_u2414.append("  Viewport: " + vpW + "x" + effectiveVpH2).append('\n');
                    if (pageW <= 0) {
                        $this$navigationMetadata_u24lambda_u2414.append("  Page size: " + pageW + "x" + pageH).append('\n');
                    } else {
                        $this$navigationMetadata_u24lambda_u2414.append("  Page size: " + pageW + "x" + pageH).append('\n');
                    }
                    $this$navigationMetadata_u24lambda_u2414.append("  Scroll position: (" + scrollX2 + ReadableCore.listSeparatorKey + scrollY2 + ")");
                    return $this$navigationMetadata_u24lambda_u2414.toString();
                } catch (WebViewWedgedException e5) {
                    e = e5;
                    z = true;
                    $this$navigationMetadata_u24lambda_u2413 = new StringBuilder();
                    $this$navigationMetadata_u24lambda_u2413.append("Navigated to " + url).append('\n');
                    if (title.length() > 0) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $this$navigationMetadata_u24lambda_u2413.append("  Title: " + title).append('\n');
                    }
                    $this$navigationMetadata_u24lambda_u2413.append("  (page metrics unavailable: " + e.getMessage() + ")");
                    return $this$navigationMetadata_u24lambda_u2413.toString();
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x042f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0452 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:103:0x0453  */
    /* JADX WARN: Code duplicated, block: B:105:0x045d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0461  */
    /* JADX WARN: Code duplicated, block: B:109:0x046a  */
    /* JADX WARN: Code duplicated, block: B:111:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:112:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:115:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:116:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:118:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:121:0x051d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:122:0x051e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0549  */
    /* JADX WARN: Code duplicated, block: B:132:0x0567 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:134:0x0569 A[ORIG_RETURN] */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:39:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:42:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:43:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:45:0x0214 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0215  */
    /* JADX WARN: Code duplicated, block: B:50:0x0234  */
    /* JADX WARN: Code duplicated, block: B:51:0x0237  */
    /* JADX WARN: Code duplicated, block: B:59:0x027a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x027b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0308 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x0309  */
    /* JADX WARN: Code duplicated, block: B:75:0x0315  */
    /* JADX WARN: Code duplicated, block: B:78:0x036b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x036c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x0393 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x0394  */
    /* JADX WARN: Code duplicated, block: B:86:0x039a  */
    /* JADX WARN: Code duplicated, block: B:87:0x039d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0407  */
    /* JADX WARN: Code duplicated, block: B:93:0x040a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0423 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:0x0424  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v52, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v77, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v23, types: [com.openminis.app.browser.BrowserUseManager, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v27, types: [com.openminis.app.browser.BrowserUseManager] */
    /* JADX WARN: Type inference failed for: r10v28, types: [com.openminis.app.browser.BrowserUseManager, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r12v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.openminis.app.browser.BrowserUseManager] */
    /* JADX WARN: Type inference failed for: r22v7, types: [com.openminis.app.browser.BrowserUseManager] */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r7v42, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v41, types: [boolean] */
    public final Object screenshot(boolean z, Continuation<? super BrowserActionResult> continuation) throws Throwable {
        C14671 c14671;
        int i;
        Ref.IntRef intRef;
        String str;
        Continuation continuation2;
        int i2;
        int i3;
        int i4;
        Ref.IntRef intRef2;
        Ref.IntRef intRef3;
        ?? r10;
        boolean z2;
        Object objEvaluateJavascript$default;
        BrowserUseManager browserUseManager;
        boolean z3;
        Ref.IntRef intRef4;
        Ref.IntRef intRef5;
        Integer intOrNull;
        int iIntValue;
        float f;
        Object objWithContext;
        boolean z4;
        float f2;
        BrowserUseManager browserUseManager2;
        Ref.IntRef intRef6;
        Ref.IntRef intRef7;
        int iIntValue2;
        float f3;
        boolean z5;
        BrowserUseManager browserUseManager3;
        int i5;
        int iCoerceAtMost;
        int i6;
        int i7;
        float f4;
        int i8;
        int i9;
        boolean z6;
        int i10;
        int i11;
        BrowserUseManager browserUseManager4;
        Ref.IntRef intRef8;
        Ref.IntRef intRef9;
        Ref.IntRef intRef10;
        BrowserUseManager browserUseManager5;
        Ref.IntRef intRef11;
        boolean z7;
        int i12;
        float f5;
        Ref.IntRef intRef12;
        BrowserUseManager browserUseManager6;
        Ref.IntRef intRef13;
        int i13;
        int i14;
        float f6;
        int i15;
        int i16;
        boolean z8;
        Ref.IntRef intRef14;
        Ref.IntRef intRef15;
        Pair<Integer, Integer> viewportSize;
        int iCoerceAtLeast;
        MainCoroutineDispatcher main;
        String str2;
        AnonymousClass3 anonymousClass3;
        int i17;
        boolean z9;
        int i18;
        int i19;
        int i20;
        BrowserUseManager browserUseManager7;
        boolean z10;
        Ref.IntRef intRef16;
        boolean z11;
        ?? r8;
        Ref.IntRef intRef17;
        Object objCaptureWebViewBitmap;
        boolean z12;
        int i21;
        int i22;
        ?? r12;
        ?? r11;
        MainCoroutineDispatcher main2;
        BrowserUseManager$screenshot$bitmap$1 browserUseManager$screenshot$bitmap$1;
        ?? r13;
        Bitmap bitmap;
        int i23;
        ?? r3;
        MainCoroutineDispatcher main3;
        BrowserUseManager$screenshot$bitmap$1 browserUseManager$screenshot$bitmap$2;
        int i24;
        boolean z13;
        Bitmap bitmap2;
        ?? r6;
        File fileSaveBitmapToFile$default;
        ?? r14;
        int i25;
        String str3;
        Object objViewportMetadata;
        File file;
        if (continuation instanceof C14671) {
            c14671 = (C14671) continuation;
            if ((c14671.label & Integer.MIN_VALUE) != 0) {
                c14671.label -= Integer.MIN_VALUE;
            } else {
                c14671 = new C14671(continuation);
            }
        } else {
            c14671 = new C14671(continuation);
        }
        C14671 c14672 = c14671;
        Object obj = c14672.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i26 = c14672.label;
        String str4 = TAG;
        switch (i26) {
            case 0:
                ResultKt.throwOnFailure(obj);
                i = 0;
                Ref.IntRef intRef18 = new Ref.IntRef();
                intRef = new Ref.IntRef();
                if (z) {
                    c14672.L$0 = this;
                    c14672.L$1 = intRef18;
                    c14672.L$2 = intRef;
                    c14672.Z$0 = z;
                    c14672.label = 1;
                    i2 = 1;
                    objEvaluateJavascript$default = evaluateJavascript$default(this, "document.documentElement.scrollHeight", 0L, c14672, 2, null);
                    if (objEvaluateJavascript$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    browserUseManager = this;
                    z3 = z;
                    intRef4 = intRef;
                    intRef5 = intRef18;
                    intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) objEvaluateJavascript$default).toString());
                    if (intOrNull != null) {
                        iIntValue = intOrNull.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    f = browserUseManager.webView.getResources().getDisplayMetrics().density;
                    if (iIntValue > 0) {
                        iIntValue2 = (int) (iIntValue * f);
                        f3 = f;
                        z5 = z3;
                        Ref.IntRef intRef19 = intRef5;
                        intRef7 = intRef4;
                        browserUseManager3 = browserUseManager;
                        intRef6 = intRef19;
                    } else {
                        MainCoroutineDispatcher main4 = Dispatchers.getMain();
                        BrowserUseManager$screenshot$scrollHeightPx$1 browserUseManager$screenshot$scrollHeightPx$1 = new BrowserUseManager$screenshot$scrollHeightPx$1(browserUseManager, null);
                        c14672.L$0 = browserUseManager;
                        c14672.L$1 = intRef5;
                        c14672.L$2 = intRef4;
                        c14672.Z$0 = z3;
                        c14672.F$0 = f;
                        c14672.label = 2;
                        objWithContext = BuildersKt.withContext(main4, browserUseManager$screenshot$scrollHeightPx$1, c14672);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Ref.IntRef intRef20 = intRef4;
                        z4 = z3;
                        f2 = f;
                        browserUseManager2 = browserUseManager;
                        intRef6 = intRef5;
                        intRef7 = intRef20;
                        iIntValue2 = ((Number) objWithContext).intValue();
                        f3 = f2;
                        BrowserUseManager browserUseManager8 = browserUseManager2;
                        z5 = z4;
                        browserUseManager3 = browserUseManager8;
                    }
                    i5 = iIntValue2;
                    iCoerceAtMost = RangesKt.coerceAtMost(iIntValue2, 32768);
                    if (iIntValue2 > 32768) {
                        i6 = i2;
                    } else {
                        i6 = 0;
                    }
                    i7 = i6;
                    try {
                        c14672.L$0 = browserUseManager3;
                        c14672.L$1 = intRef6;
                        c14672.L$2 = intRef7;
                        c14672.Z$0 = z5;
                        intRef10 = intRef7;
                        try {
                            c14672.I$0 = i7;
                            c14672.I$1 = i5;
                            c14672.F$0 = f3;
                            c14672.I$2 = iIntValue2;
                            c14672.I$3 = iCoerceAtMost;
                            c14672.label = 3;
                            browserUseManager5 = browserUseManager3;
                            intRef11 = intRef6;
                            z7 = z5;
                            i12 = iIntValue2;
                            f5 = f3;
                            try {
                                if (evaluateJavascript$default(browserUseManager3, "(async () => {\n    document.querySelectorAll('img[loading=\"lazy\"]').forEach(i => i.loading = 'eager');\n    await new Promise(r => requestAnimationFrame(() => requestAnimationFrame(r)));\n    return 'ok';\n})()", 0L, c14672, 2, null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                f4 = f5;
                                i8 = iCoerceAtMost;
                                i9 = i7;
                                z6 = z7;
                                i10 = i12;
                                i11 = i5;
                                browserUseManager4 = browserUseManager5;
                                intRef8 = intRef11;
                                intRef9 = intRef10;
                                intRef12 = intRef8;
                                browserUseManager6 = browserUseManager4;
                                c14672.L$0 = browserUseManager6;
                                c14672.L$1 = intRef12;
                                c14672.L$2 = intRef9;
                                c14672.Z$0 = z6;
                                c14672.I$0 = i9;
                                c14672.I$1 = i11;
                                c14672.F$0 = f4;
                                c14672.I$2 = i10;
                                c14672.I$3 = i8;
                                c14672.label = 4;
                                intRef13 = intRef12;
                                i13 = i8;
                                if (DelayKt.delay(50L, c14672) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                i14 = i10;
                                f6 = f4;
                                i15 = i11;
                                i16 = i9;
                                z8 = z6;
                                intRef14 = intRef9;
                                intRef15 = intRef13;
                                viewportSize = browserUseManager6.lastAppliedViewport;
                                if (viewportSize == null) {
                                    viewportSize = browserUseManager6.getCurrentProfile().getViewportSize();
                                }
                                intRef15.element = viewportSize.getFirst().intValue();
                                intRef14.element = viewportSize.getSecond().intValue();
                                iCoerceAtLeast = RangesKt.coerceAtLeast((int) (i13 / f6), intRef14.element);
                                main = Dispatchers.getMain();
                                str2 = str4;
                                anonymousClass3 = browserUseManager6.new AnonymousClass3(intRef15, iCoerceAtLeast, null);
                                c14672.L$0 = browserUseManager6;
                                c14672.L$1 = intRef15;
                                c14672.L$2 = intRef14;
                                c14672.Z$0 = z8;
                                c14672.I$0 = i16;
                                c14672.I$1 = i15;
                                c14672.I$2 = i14;
                                c14672.I$3 = i13;
                                c14672.I$4 = iCoerceAtLeast;
                                c14672.label = 5;
                                if (BuildersKt.withContext(main, anonymousClass3, c14672) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                i17 = i14;
                                z9 = z8;
                                i18 = i13;
                                i3 = i16;
                                i19 = i15;
                                i20 = 1;
                                c14672.L$0 = browserUseManager6;
                                c14672.L$1 = intRef15;
                                c14672.L$2 = intRef14;
                                c14672.Z$0 = z9;
                                c14672.I$0 = i3;
                                c14672.I$1 = i19;
                                c14672.I$2 = 1;
                                c14672.I$3 = i17;
                                c14672.I$4 = i18;
                                c14672.I$5 = iCoerceAtLeast;
                                c14672.label = 6;
                                browserUseManager7 = browserUseManager6;
                                z10 = z9;
                                if (DelayKt.delay(120L, c14672) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                intRef16 = intRef15;
                                z11 = z10;
                                int i27 = intRef16.element;
                                if (i3 != 0) {
                                    r12 = i2;
                                } else {
                                    r12 = 0;
                                }
                                Ref.IntRef intRef21 = intRef16;
                                String str5 = "full_page stretch: " + i27 + "x" + iCoerceAtLeast + " CSS (px=" + i18 + ", original=" + i17 + ", truncated=" + r12 + ")";
                                str = str2;
                                Log.i(str, str5);
                                i4 = i20;
                                i = i19;
                                intRef2 = intRef14;
                                z2 = z11;
                                intRef3 = intRef21;
                                continuation2 = null;
                                r10 = browserUseManager7;
                            } catch (Exception e) {
                                f4 = f5;
                                i8 = iCoerceAtMost;
                                i9 = i7;
                                z6 = z7;
                                i10 = i12;
                                i11 = i5;
                                browserUseManager4 = browserUseManager5;
                                intRef8 = intRef11;
                                intRef9 = intRef10;
                                intRef12 = intRef8;
                                browserUseManager6 = browserUseManager4;
                            }
                        } catch (Exception e2) {
                            BrowserUseManager browserUseManager9 = browserUseManager3;
                            Ref.IntRef intRef22 = intRef6;
                            boolean z14 = z5;
                            int i28 = iIntValue2;
                            f4 = f3;
                            i8 = iCoerceAtMost;
                            i9 = i7;
                            z6 = z14;
                            i10 = i28;
                            i11 = i5;
                            browserUseManager4 = browserUseManager9;
                            intRef8 = intRef22;
                            intRef9 = intRef10;
                        }
                    } catch (Exception e3) {
                        BrowserUseManager browserUseManager10 = browserUseManager3;
                        Ref.IntRef intRef23 = intRef7;
                        Ref.IntRef intRef24 = intRef6;
                        boolean z15 = z5;
                        int i29 = iIntValue2;
                        f4 = f3;
                        i8 = iCoerceAtMost;
                        i9 = i7;
                        z6 = z15;
                        i10 = i29;
                        i11 = i5;
                        browserUseManager4 = browserUseManager10;
                        intRef8 = intRef24;
                        intRef9 = intRef23;
                    }
                } else {
                    str = TAG;
                    continuation2 = null;
                    i2 = 1;
                    i3 = 0;
                    i4 = 0;
                    intRef3 = intRef18;
                    r10 = this;
                    z2 = z;
                }
                if (i4 == 0) {
                    intRef2 = intRef;
                    r8 = i2;
                } else {
                    intRef2 = intRef;
                    r8 = 0;
                }
                try {
                    c14672.L$0 = r10;
                    c14672.L$1 = intRef3;
                    c14672.L$2 = intRef2;
                    c14672.Z$0 = z2;
                    c14672.I$0 = i3;
                    c14672.I$1 = i;
                    c14672.I$2 = i4;
                    c14672.label = 7;
                    objCaptureWebViewBitmap = r10.captureWebViewBitmap(r8, c14672);
                    if (objCaptureWebViewBitmap == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Ref.IntRef intRef25 = intRef3;
                    z12 = z2;
                    i21 = i;
                    i22 = i3;
                    intRef17 = intRef25;
                    r13 = r10;
                    try {
                        bitmap = (Bitmap) objCaptureWebViewBitmap;
                        if (i4 != 0) {
                            main3 = Dispatchers.getMain();
                            browserUseManager$screenshot$bitmap$2 = new BrowserUseManager$screenshot$bitmap$1(r13, intRef17, intRef2, continuation2);
                            c14672.L$0 = r13;
                            c14672.L$1 = bitmap;
                            c14672.L$2 = continuation2;
                            c14672.Z$0 = z12;
                            c14672.I$0 = i22;
                            c14672.I$1 = i21;
                            c14672.label = 8;
                            if (BuildersKt.withContext(main3, browserUseManager$screenshot$bitmap$2, c14672) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i24 = i22;
                            z13 = z12;
                            bitmap2 = bitmap;
                            r6 = r13;
                            i23 = i21;
                            bitmap = bitmap2;
                            z12 = z13;
                            i22 = i24;
                            r3 = r6;
                        } else {
                            i23 = i21;
                            r3 = r13;
                        }
                        if (bitmap == null) {
                            return BrowserActionResult.INSTANCE.error("Failed to capture screenshot");
                        }
                        Bitmap bitmap3 = bitmap;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        bitmap3.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        fileSaveBitmapToFile$default = saveBitmapToFile$default(r3, bitmap3, "screenshot", 0, 4, null);
                        String strEncodeToString = Base64.encodeToString(byteArray, 2);
                        int width = bitmap3.getWidth();
                        int height = bitmap3.getHeight();
                        bitmap3.recycle();
                        String absolutePath = fileSaveBitmapToFile$default.getAbsolutePath();
                        int length = byteArray.length;
                        if (z12) {
                            r14 = i2;
                        } else {
                            r14 = 0;
                        }
                        int i30 = i23;
                        ?? r18 = r3;
                        Log.i(str, "Screenshot saved: " + absolutePath + ReadableCore.listSeparatorKey + width + "x" + height + ReadableCore.listSeparatorKey + length + " bytes (full_page=" + r14 + ")");
                        int length2 = byteArray.length;
                        if (z12) {
                            i25 = i2;
                        } else {
                            i25 = 0;
                        }
                        int i31 = i22 != 0 ? i2 : 0;
                        c14672.L$0 = fileSaveBitmapToFile$default;
                        c14672.L$1 = strEncodeToString;
                        c14672.L$2 = null;
                        c14672.label = 10;
                        str3 = strEncodeToString;
                        objViewportMetadata = r18.viewportMetadata(width, height, length2, i25, i31, i30, c14672);
                        if (objViewportMetadata == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        file = fileSaveBitmapToFile$default;
                        return new BrowserActionResult((String) objViewportMetadata, false, str3, file.getAbsolutePath(), null, null, null, null, 242, null);
                    } catch (Throwable th) {
                        th = th;
                        r11 = r13;
                        if (i4 == 0) {
                            throw th;
                        }
                        main2 = Dispatchers.getMain();
                        browserUseManager$screenshot$bitmap$1 = new BrowserUseManager$screenshot$bitmap$1(r11, intRef17, intRef2, null);
                        c14672.L$0 = th;
                        c14672.L$1 = null;
                        c14672.L$2 = null;
                        c14672.label = 9;
                        if (BuildersKt.withContext(main2, browserUseManager$screenshot$bitmap$1, c14672) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    intRef17 = intRef3;
                    r11 = r10;
                    if (i4 == 0) {
                        throw th;
                    }
                    main2 = Dispatchers.getMain();
                    browserUseManager$screenshot$bitmap$1 = new BrowserUseManager$screenshot$bitmap$1(r11, intRef17, intRef2, null);
                    c14672.L$0 = th;
                    c14672.L$1 = null;
                    c14672.L$2 = null;
                    c14672.label = 9;
                    if (BuildersKt.withContext(main2, browserUseManager$screenshot$bitmap$1, c14672) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw th;
                }
            case 1:
                z3 = c14672.Z$0;
                Ref.IntRef intRef26 = (Ref.IntRef) c14672.L$2;
                Ref.IntRef intRef27 = (Ref.IntRef) c14672.L$1;
                BrowserUseManager browserUseManager11 = (BrowserUseManager) c14672.L$0;
                ResultKt.throwOnFailure(obj);
                browserUseManager = browserUseManager11;
                i2 = 1;
                intRef5 = intRef27;
                intRef4 = intRef26;
                objEvaluateJavascript$default = obj;
                intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) objEvaluateJavascript$default).toString());
                if (intOrNull != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 0;
                }
                f = browserUseManager.webView.getResources().getDisplayMetrics().density;
                if (iIntValue > 0) {
                    iIntValue2 = (int) (iIntValue * f);
                    f3 = f;
                    z5 = z3;
                    Ref.IntRef intRef110 = intRef5;
                    intRef7 = intRef4;
                    browserUseManager3 = browserUseManager;
                    intRef6 = intRef110;
                } else {
                    MainCoroutineDispatcher main5 = Dispatchers.getMain();
                    BrowserUseManager$screenshot$scrollHeightPx$1 browserUseManager$screenshot$scrollHeightPx$2 = new BrowserUseManager$screenshot$scrollHeightPx$1(browserUseManager, null);
                    c14672.L$0 = browserUseManager;
                    c14672.L$1 = intRef5;
                    c14672.L$2 = intRef4;
                    c14672.Z$0 = z3;
                    c14672.F$0 = f;
                    c14672.label = 2;
                    objWithContext = BuildersKt.withContext(main5, browserUseManager$screenshot$scrollHeightPx$2, c14672);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Ref.IntRef intRef28 = intRef4;
                    z4 = z3;
                    f2 = f;
                    browserUseManager2 = browserUseManager;
                    intRef6 = intRef5;
                    intRef7 = intRef28;
                    iIntValue2 = ((Number) objWithContext).intValue();
                    f3 = f2;
                    BrowserUseManager browserUseManager12 = browserUseManager2;
                    z5 = z4;
                    browserUseManager3 = browserUseManager12;
                }
                i5 = iIntValue2;
                iCoerceAtMost = RangesKt.coerceAtMost(iIntValue2, 32768);
                if (iIntValue2 > 32768) {
                    i6 = i2;
                } else {
                    i6 = 0;
                }
                i7 = i6;
                c14672.L$0 = browserUseManager3;
                c14672.L$1 = intRef6;
                c14672.L$2 = intRef7;
                c14672.Z$0 = z5;
                intRef10 = intRef7;
                c14672.I$0 = i7;
                c14672.I$1 = i5;
                c14672.F$0 = f3;
                c14672.I$2 = iIntValue2;
                c14672.I$3 = iCoerceAtMost;
                c14672.label = 3;
                browserUseManager5 = browserUseManager3;
                intRef11 = intRef6;
                z7 = z5;
                i12 = iIntValue2;
                f5 = f3;
                if (evaluateJavascript$default(browserUseManager3, "(async () => {\n    document.querySelectorAll('img[loading=\"lazy\"]').forEach(i => i.loading = 'eager');\n    await new Promise(r => requestAnimationFrame(() => requestAnimationFrame(r)));\n    return 'ok';\n})()", 0L, c14672, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                f4 = f5;
                i8 = iCoerceAtMost;
                i9 = i7;
                z6 = z7;
                i10 = i12;
                i11 = i5;
                browserUseManager4 = browserUseManager5;
                intRef8 = intRef11;
                intRef9 = intRef10;
                intRef12 = intRef8;
                browserUseManager6 = browserUseManager4;
                c14672.L$0 = browserUseManager6;
                c14672.L$1 = intRef12;
                c14672.L$2 = intRef9;
                c14672.Z$0 = z6;
                c14672.I$0 = i9;
                c14672.I$1 = i11;
                c14672.F$0 = f4;
                c14672.I$2 = i10;
                c14672.I$3 = i8;
                c14672.label = 4;
                intRef13 = intRef12;
                i13 = i8;
                if (DelayKt.delay(50L, c14672) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i14 = i10;
                f6 = f4;
                i15 = i11;
                i16 = i9;
                z8 = z6;
                intRef14 = intRef9;
                intRef15 = intRef13;
                viewportSize = browserUseManager6.lastAppliedViewport;
                if (viewportSize == null) {
                    viewportSize = browserUseManager6.getCurrentProfile().getViewportSize();
                }
                intRef15.element = viewportSize.getFirst().intValue();
                intRef14.element = viewportSize.getSecond().intValue();
                iCoerceAtLeast = RangesKt.coerceAtLeast((int) (i13 / f6), intRef14.element);
                main = Dispatchers.getMain();
                str2 = str4;
                anonymousClass3 = browserUseManager6.new AnonymousClass3(intRef15, iCoerceAtLeast, null);
                c14672.L$0 = browserUseManager6;
                c14672.L$1 = intRef15;
                c14672.L$2 = intRef14;
                c14672.Z$0 = z8;
                c14672.I$0 = i16;
                c14672.I$1 = i15;
                c14672.I$2 = i14;
                c14672.I$3 = i13;
                c14672.I$4 = iCoerceAtLeast;
                c14672.label = 5;
                if (BuildersKt.withContext(main, anonymousClass3, c14672) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i17 = i14;
                z9 = z8;
                i18 = i13;
                i3 = i16;
                i19 = i15;
                i20 = 1;
                c14672.L$0 = browserUseManager6;
                c14672.L$1 = intRef15;
                c14672.L$2 = intRef14;
                c14672.Z$0 = z9;
                c14672.I$0 = i3;
                c14672.I$1 = i19;
                c14672.I$2 = 1;
                c14672.I$3 = i17;
                c14672.I$4 = i18;
                c14672.I$5 = iCoerceAtLeast;
                c14672.label = 6;
                browserUseManager7 = browserUseManager6;
                z10 = z9;
                if (DelayKt.delay(120L, c14672) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                intRef16 = intRef15;
                z11 = z10;
                int i210 = intRef16.element;
                if (i3 != 0) {
                    r12 = i2;
                } else {
                    r12 = 0;
                }
                Ref.IntRef intRef29 = intRef16;
                String str6 = "full_page stretch: " + i210 + "x" + iCoerceAtLeast + " CSS (px=" + i18 + ", original=" + i17 + ", truncated=" + r12 + ")";
                str = str2;
                Log.i(str, str6);
                i4 = i20;
                i = i19;
                intRef2 = intRef14;
                z2 = z11;
                intRef3 = intRef29;
                continuation2 = null;
                r10 = browserUseManager7;
                if (i4 == 0) {
                    intRef2 = intRef;
                    r8 = i2;
                } else {
                    intRef2 = intRef;
                    r8 = 0;
                }
                c14672.L$0 = r10;
                c14672.L$1 = intRef3;
                c14672.L$2 = intRef2;
                c14672.Z$0 = z2;
                c14672.I$0 = i3;
                c14672.I$1 = i;
                c14672.I$2 = i4;
                c14672.label = 7;
                objCaptureWebViewBitmap = r10.captureWebViewBitmap(r8, c14672);
                if (objCaptureWebViewBitmap == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.IntRef intRef210 = intRef3;
                z12 = z2;
                i21 = i;
                i22 = i3;
                intRef17 = intRef210;
                r13 = r10;
                bitmap = (Bitmap) objCaptureWebViewBitmap;
                if (i4 != 0) {
                    main3 = Dispatchers.getMain();
                    browserUseManager$screenshot$bitmap$2 = new BrowserUseManager$screenshot$bitmap$1(r13, intRef17, intRef2, continuation2);
                    c14672.L$0 = r13;
                    c14672.L$1 = bitmap;
                    c14672.L$2 = continuation2;
                    c14672.Z$0 = z12;
                    c14672.I$0 = i22;
                    c14672.I$1 = i21;
                    c14672.label = 8;
                    if (BuildersKt.withContext(main3, browserUseManager$screenshot$bitmap$2, c14672) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i24 = i22;
                    z13 = z12;
                    bitmap2 = bitmap;
                    r6 = r13;
                    i23 = i21;
                    bitmap = bitmap2;
                    z12 = z13;
                    i22 = i24;
                    r3 = r6;
                } else {
                    i23 = i21;
                    r3 = r13;
                }
                if (bitmap == null) {
                    return BrowserActionResult.INSTANCE.error("Failed to capture screenshot");
                }
                Bitmap bitmap4 = bitmap;
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                bitmap4.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream2);
                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                fileSaveBitmapToFile$default = saveBitmapToFile$default(r3, bitmap4, "screenshot", 0, 4, null);
                String strEncodeToString2 = Base64.encodeToString(byteArray2, 2);
                int width2 = bitmap4.getWidth();
                int height2 = bitmap4.getHeight();
                bitmap4.recycle();
                String absolutePath2 = fileSaveBitmapToFile$default.getAbsolutePath();
                int length3 = byteArray2.length;
                if (z12) {
                    r14 = i2;
                } else {
                    r14 = 0;
                }
                int i32 = i23;
                ?? r19 = r3;
                Log.i(str, "Screenshot saved: " + absolutePath2 + ReadableCore.listSeparatorKey + width2 + "x" + height2 + ReadableCore.listSeparatorKey + length3 + " bytes (full_page=" + r14 + ")");
                int length4 = byteArray2.length;
                if (z12) {
                    i25 = i2;
                } else {
                    i25 = 0;
                }
                if (i22 != 0) {
                }
                c14672.L$0 = fileSaveBitmapToFile$default;
                c14672.L$1 = strEncodeToString2;
                c14672.L$2 = null;
                c14672.label = 10;
                str3 = strEncodeToString2;
                objViewportMetadata = r19.viewportMetadata(width2, height2, length4, i25, i31, i32, c14672);
                if (objViewportMetadata == coroutine_suspended) {
                    return coroutine_suspended;
                }
                file = fileSaveBitmapToFile$default;
                return new BrowserActionResult((String) objViewportMetadata, false, str3, file.getAbsolutePath(), null, null, null, null, 242, null);
            case 2:
                f2 = c14672.F$0;
                boolean z16 = c14672.Z$0;
                Ref.IntRef intRef30 = (Ref.IntRef) c14672.L$2;
                Ref.IntRef intRef31 = (Ref.IntRef) c14672.L$1;
                BrowserUseManager browserUseManager13 = (BrowserUseManager) c14672.L$0;
                ResultKt.throwOnFailure(obj);
                browserUseManager2 = browserUseManager13;
                str4 = TAG;
                i2 = 1;
                intRef6 = intRef31;
                intRef7 = intRef30;
                z4 = z16;
                objWithContext = obj;
                iIntValue2 = ((Number) objWithContext).intValue();
                f3 = f2;
                BrowserUseManager browserUseManager14 = browserUseManager2;
                z5 = z4;
                browserUseManager3 = browserUseManager14;
                i5 = iIntValue2;
                iCoerceAtMost = RangesKt.coerceAtMost(iIntValue2, 32768);
                if (iIntValue2 > 32768) {
                    i6 = i2;
                } else {
                    i6 = 0;
                }
                i7 = i6;
                c14672.L$0 = browserUseManager3;
                c14672.L$1 = intRef6;
                c14672.L$2 = intRef7;
                c14672.Z$0 = z5;
                intRef10 = intRef7;
                c14672.I$0 = i7;
                c14672.I$1 = i5;
                c14672.F$0 = f3;
                c14672.I$2 = iIntValue2;
                c14672.I$3 = iCoerceAtMost;
                c14672.label = 3;
                browserUseManager5 = browserUseManager3;
                intRef11 = intRef6;
                z7 = z5;
                i12 = iIntValue2;
                f5 = f3;
                if (evaluateJavascript$default(browserUseManager3, "(async () => {\n    document.querySelectorAll('img[loading=\"lazy\"]').forEach(i => i.loading = 'eager');\n    await new Promise(r => requestAnimationFrame(() => requestAnimationFrame(r)));\n    return 'ok';\n})()", 0L, c14672, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                f4 = f5;
                i8 = iCoerceAtMost;
                i9 = i7;
                z6 = z7;
                i10 = i12;
                i11 = i5;
                browserUseManager4 = browserUseManager5;
                intRef8 = intRef11;
                intRef9 = intRef10;
                intRef12 = intRef8;
                browserUseManager6 = browserUseManager4;
                c14672.L$0 = browserUseManager6;
                c14672.L$1 = intRef12;
                c14672.L$2 = intRef9;
                c14672.Z$0 = z6;
                c14672.I$0 = i9;
                c14672.I$1 = i11;
                c14672.F$0 = f4;
                c14672.I$2 = i10;
                c14672.I$3 = i8;
                c14672.label = 4;
                intRef13 = intRef12;
                i13 = i8;
                if (DelayKt.delay(50L, c14672) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i14 = i10;
                f6 = f4;
                i15 = i11;
                i16 = i9;
                z8 = z6;
                intRef14 = intRef9;
                intRef15 = intRef13;
                viewportSize = browserUseManager6.lastAppliedViewport;
                if (viewportSize == null) {
                    viewportSize = browserUseManager6.getCurrentProfile().getViewportSize();
                }
                intRef15.element = viewportSize.getFirst().intValue();
                intRef14.element = viewportSize.getSecond().intValue();
                iCoerceAtLeast = RangesKt.coerceAtLeast((int) (i13 / f6), intRef14.element);
                main = Dispatchers.getMain();
                str2 = str4;
                anonymousClass3 = browserUseManager6.new AnonymousClass3(intRef15, iCoerceAtLeast, null);
                c14672.L$0 = browserUseManager6;
                c14672.L$1 = intRef15;
                c14672.L$2 = intRef14;
                c14672.Z$0 = z8;
                c14672.I$0 = i16;
                c14672.I$1 = i15;
                c14672.I$2 = i14;
                c14672.I$3 = i13;
                c14672.I$4 = iCoerceAtLeast;
                c14672.label = 5;
                if (BuildersKt.withContext(main, anonymousClass3, c14672) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i17 = i14;
                z9 = z8;
                i18 = i13;
                i3 = i16;
                i19 = i15;
                i20 = 1;
                c14672.L$0 = browserUseManager6;
                c14672.L$1 = intRef15;
                c14672.L$2 = intRef14;
                c14672.Z$0 = z9;
                c14672.I$0 = i3;
                c14672.I$1 = i19;
                c14672.I$2 = 1;
                c14672.I$3 = i17;
                c14672.I$4 = i18;
                c14672.I$5 = iCoerceAtLeast;
                c14672.label = 6;
                browserUseManager7 = browserUseManager6;
                z10 = z9;
                if (DelayKt.delay(120L, c14672) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                intRef16 = intRef15;
                z11 = z10;
                int i211 = intRef16.element;
                if (i3 != 0) {
                    r12 = i2;
                } else {
                    r12 = 0;
                }
                Ref.IntRef intRef211 = intRef16;
                String str7 = "full_page stretch: " + i211 + "x" + iCoerceAtLeast + " CSS (px=" + i18 + ", original=" + i17 + ", truncated=" + r12 + ")";
                str = str2;
                Log.i(str, str7);
                i4 = i20;
                i = i19;
                intRef2 = intRef14;
                z2 = z11;
                intRef3 = intRef211;
                continuation2 = null;
                r10 = browserUseManager7;
                if (i4 == 0) {
                    intRef2 = intRef;
                    r8 = i2;
                } else {
                    intRef2 = intRef;
                    r8 = 0;
                }
                c14672.L$0 = r10;
                c14672.L$1 = intRef3;
                c14672.L$2 = intRef2;
                c14672.Z$0 = z2;
                c14672.I$0 = i3;
                c14672.I$1 = i;
                c14672.I$2 = i4;
                c14672.label = 7;
                objCaptureWebViewBitmap = r10.captureWebViewBitmap(r8, c14672);
                if (objCaptureWebViewBitmap == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.IntRef intRef212 = intRef3;
                z12 = z2;
                i21 = i;
                i22 = i3;
                intRef17 = intRef212;
                r13 = r10;
                bitmap = (Bitmap) objCaptureWebViewBitmap;
                if (i4 != 0) {
                    main3 = Dispatchers.getMain();
                    browserUseManager$screenshot$bitmap$2 = new BrowserUseManager$screenshot$bitmap$1(r13, intRef17, intRef2, continuation2);
                    c14672.L$0 = r13;
                    c14672.L$1 = bitmap;
                    c14672.L$2 = continuation2;
                    c14672.Z$0 = z12;
                    c14672.I$0 = i22;
                    c14672.I$1 = i21;
                    c14672.label = 8;
                    if (BuildersKt.withContext(main3, browserUseManager$screenshot$bitmap$2, c14672) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i24 = i22;
                    z13 = z12;
                    bitmap2 = bitmap;
                    r6 = r13;
                    i23 = i21;
                    bitmap = bitmap2;
                    z12 = z13;
                    i22 = i24;
                    r3 = r6;
                } else {
                    i23 = i21;
                    r3 = r13;
                }
                if (bitmap == null) {
                    return BrowserActionResult.INSTANCE.error("Failed to capture screenshot");
                }
                Bitmap bitmap5 = bitmap;
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                bitmap5.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream3);
                byte[] byteArray3 = byteArrayOutputStream3.toByteArray();
                fileSaveBitmapToFile$default = saveBitmapToFile$default(r3, bitmap5, "screenshot", 0, 4, null);
                String strEncodeToString3 = Base64.encodeToString(byteArray3, 2);
                int width3 = bitmap5.getWidth();
                int height3 = bitmap5.getHeight();
                bitmap5.recycle();
                String absolutePath3 = fileSaveBitmapToFile$default.getAbsolutePath();
                int length5 = byteArray3.length;
                if (z12) {
                    r14 = i2;
                } else {
                    r14 = 0;
                }
                int i33 = i23;
                ?? r110 = r3;
                Log.i(str, "Screenshot saved: " + absolutePath3 + ReadableCore.listSeparatorKey + width3 + "x" + height3 + ReadableCore.listSeparatorKey + length5 + " bytes (full_page=" + r14 + ")");
                int length6 = byteArray3.length;
                if (z12) {
                    i25 = i2;
                } else {
                    i25 = 0;
                }
                if (i22 != 0) {
                }
                c14672.L$0 = fileSaveBitmapToFile$default;
                c14672.L$1 = strEncodeToString3;
                c14672.L$2 = null;
                c14672.label = 10;
                str3 = strEncodeToString3;
                objViewportMetadata = r110.viewportMetadata(width3, height3, length6, i25, i31, i33, c14672);
                if (objViewportMetadata == coroutine_suspended) {
                    return coroutine_suspended;
                }
                file = fileSaveBitmapToFile$default;
                return new BrowserActionResult((String) objViewportMetadata, false, str3, file.getAbsolutePath(), null, null, null, null, 242, null);
            case 3:
                i8 = c14672.I$3;
                i10 = c14672.I$2;
                f4 = c14672.F$0;
                i11 = c14672.I$1;
                i9 = c14672.I$0;
                z6 = c14672.Z$0;
                intRef9 = (Ref.IntRef) c14672.L$2;
                intRef8 = (Ref.IntRef) c14672.L$1;
                browserUseManager4 = (BrowserUseManager) c14672.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    str4 = TAG;
                    i2 = 1;
                    intRef12 = intRef8;
                    browserUseManager6 = browserUseManager4;
                } catch (Exception e4) {
                    str4 = TAG;
                    i2 = 1;
                    intRef12 = intRef8;
                    browserUseManager6 = browserUseManager4;
                }
                c14672.L$0 = browserUseManager6;
                c14672.L$1 = intRef12;
                c14672.L$2 = intRef9;
                c14672.Z$0 = z6;
                c14672.I$0 = i9;
                c14672.I$1 = i11;
                c14672.F$0 = f4;
                c14672.I$2 = i10;
                c14672.I$3 = i8;
                c14672.label = 4;
                intRef13 = intRef12;
                i13 = i8;
                if (DelayKt.delay(50L, c14672) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i14 = i10;
                f6 = f4;
                i15 = i11;
                i16 = i9;
                z8 = z6;
                intRef14 = intRef9;
                intRef15 = intRef13;
                viewportSize = browserUseManager6.lastAppliedViewport;
                if (viewportSize == null) {
                    viewportSize = browserUseManager6.getCurrentProfile().getViewportSize();
                }
                intRef15.element = viewportSize.getFirst().intValue();
                intRef14.element = viewportSize.getSecond().intValue();
                iCoerceAtLeast = RangesKt.coerceAtLeast((int) (i13 / f6), intRef14.element);
                main = Dispatchers.getMain();
                str2 = str4;
                anonymousClass3 = browserUseManager6.new AnonymousClass3(intRef15, iCoerceAtLeast, null);
                c14672.L$0 = browserUseManager6;
                c14672.L$1 = intRef15;
                c14672.L$2 = intRef14;
                c14672.Z$0 = z8;
                c14672.I$0 = i16;
                c14672.I$1 = i15;
                c14672.I$2 = i14;
                c14672.I$3 = i13;
                c14672.I$4 = iCoerceAtLeast;
                c14672.label = 5;
                if (BuildersKt.withContext(main, anonymousClass3, c14672) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i17 = i14;
                z9 = z8;
                i18 = i13;
                i3 = i16;
                i19 = i15;
                i20 = 1;
                c14672.L$0 = browserUseManager6;
                c14672.L$1 = intRef15;
                c14672.L$2 = intRef14;
                c14672.Z$0 = z9;
                c14672.I$0 = i3;
                c14672.I$1 = i19;
                c14672.I$2 = 1;
                c14672.I$3 = i17;
                c14672.I$4 = i18;
                c14672.I$5 = iCoerceAtLeast;
                c14672.label = 6;
                browserUseManager7 = browserUseManager6;
                z10 = z9;
                if (DelayKt.delay(120L, c14672) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                intRef16 = intRef15;
                z11 = z10;
                int i212 = intRef16.element;
                if (i3 != 0) {
                    r12 = i2;
                } else {
                    r12 = 0;
                }
                Ref.IntRef intRef213 = intRef16;
                String str8 = "full_page stretch: " + i212 + "x" + iCoerceAtLeast + " CSS (px=" + i18 + ", original=" + i17 + ", truncated=" + r12 + ")";
                str = str2;
                Log.i(str, str8);
                i4 = i20;
                i = i19;
                intRef2 = intRef14;
                z2 = z11;
                intRef3 = intRef213;
                continuation2 = null;
                r10 = browserUseManager7;
                if (i4 == 0) {
                    intRef2 = intRef;
                    r8 = i2;
                } else {
                    intRef2 = intRef;
                    r8 = 0;
                }
                c14672.L$0 = r10;
                c14672.L$1 = intRef3;
                c14672.L$2 = intRef2;
                c14672.Z$0 = z2;
                c14672.I$0 = i3;
                c14672.I$1 = i;
                c14672.I$2 = i4;
                c14672.label = 7;
                objCaptureWebViewBitmap = r10.captureWebViewBitmap(r8, c14672);
                if (objCaptureWebViewBitmap == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.IntRef intRef214 = intRef3;
                z12 = z2;
                i21 = i;
                i22 = i3;
                intRef17 = intRef214;
                r13 = r10;
                bitmap = (Bitmap) objCaptureWebViewBitmap;
                if (i4 != 0) {
                    main3 = Dispatchers.getMain();
                    browserUseManager$screenshot$bitmap$2 = new BrowserUseManager$screenshot$bitmap$1(r13, intRef17, intRef2, continuation2);
                    c14672.L$0 = r13;
                    c14672.L$1 = bitmap;
                    c14672.L$2 = continuation2;
                    c14672.Z$0 = z12;
                    c14672.I$0 = i22;
                    c14672.I$1 = i21;
                    c14672.label = 8;
                    if (BuildersKt.withContext(main3, browserUseManager$screenshot$bitmap$2, c14672) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i24 = i22;
                    z13 = z12;
                    bitmap2 = bitmap;
                    r6 = r13;
                    i23 = i21;
                    bitmap = bitmap2;
                    z12 = z13;
                    i22 = i24;
                    r3 = r6;
                } else {
                    i23 = i21;
                    r3 = r13;
                }
                if (bitmap == null) {
                    return BrowserActionResult.INSTANCE.error("Failed to capture screenshot");
                }
                Bitmap bitmap6 = bitmap;
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                bitmap6.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream4);
                byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                fileSaveBitmapToFile$default = saveBitmapToFile$default(r3, bitmap6, "screenshot", 0, 4, null);
                String strEncodeToString4 = Base64.encodeToString(byteArray4, 2);
                int width4 = bitmap6.getWidth();
                int height4 = bitmap6.getHeight();
                bitmap6.recycle();
                String absolutePath4 = fileSaveBitmapToFile$default.getAbsolutePath();
                int length7 = byteArray4.length;
                if (z12) {
                    r14 = i2;
                } else {
                    r14 = 0;
                }
                int i34 = i23;
                ?? r111 = r3;
                Log.i(str, "Screenshot saved: " + absolutePath4 + ReadableCore.listSeparatorKey + width4 + "x" + height4 + ReadableCore.listSeparatorKey + length7 + " bytes (full_page=" + r14 + ")");
                int length8 = byteArray4.length;
                if (z12) {
                    i25 = i2;
                } else {
                    i25 = 0;
                }
                if (i22 != 0) {
                }
                c14672.L$0 = fileSaveBitmapToFile$default;
                c14672.L$1 = strEncodeToString4;
                c14672.L$2 = null;
                c14672.label = 10;
                str3 = strEncodeToString4;
                objViewportMetadata = r111.viewportMetadata(width4, height4, length8, i25, i31, i34, c14672);
                if (objViewportMetadata == coroutine_suspended) {
                    return coroutine_suspended;
                }
                file = fileSaveBitmapToFile$default;
                return new BrowserActionResult((String) objViewportMetadata, false, str3, file.getAbsolutePath(), null, null, null, null, 242, null);
            case 4:
                int i35 = c14672.I$3;
                i14 = c14672.I$2;
                f6 = c14672.F$0;
                i15 = c14672.I$1;
                i16 = c14672.I$0;
                z8 = c14672.Z$0;
                intRef14 = (Ref.IntRef) c14672.L$2;
                intRef15 = (Ref.IntRef) c14672.L$1;
                browserUseManager6 = (BrowserUseManager) c14672.L$0;
                ResultKt.throwOnFailure(obj);
                str4 = TAG;
                i13 = i35;
                i2 = 1;
                viewportSize = browserUseManager6.lastAppliedViewport;
                if (viewportSize == null) {
                    viewportSize = browserUseManager6.getCurrentProfile().getViewportSize();
                }
                intRef15.element = viewportSize.getFirst().intValue();
                intRef14.element = viewportSize.getSecond().intValue();
                iCoerceAtLeast = RangesKt.coerceAtLeast((int) (i13 / f6), intRef14.element);
                main = Dispatchers.getMain();
                str2 = str4;
                anonymousClass3 = browserUseManager6.new AnonymousClass3(intRef15, iCoerceAtLeast, null);
                c14672.L$0 = browserUseManager6;
                c14672.L$1 = intRef15;
                c14672.L$2 = intRef14;
                c14672.Z$0 = z8;
                c14672.I$0 = i16;
                c14672.I$1 = i15;
                c14672.I$2 = i14;
                c14672.I$3 = i13;
                c14672.I$4 = iCoerceAtLeast;
                c14672.label = 5;
                if (BuildersKt.withContext(main, anonymousClass3, c14672) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i17 = i14;
                z9 = z8;
                i18 = i13;
                i3 = i16;
                i19 = i15;
                i20 = 1;
                c14672.L$0 = browserUseManager6;
                c14672.L$1 = intRef15;
                c14672.L$2 = intRef14;
                c14672.Z$0 = z9;
                c14672.I$0 = i3;
                c14672.I$1 = i19;
                c14672.I$2 = 1;
                c14672.I$3 = i17;
                c14672.I$4 = i18;
                c14672.I$5 = iCoerceAtLeast;
                c14672.label = 6;
                browserUseManager7 = browserUseManager6;
                z10 = z9;
                if (DelayKt.delay(120L, c14672) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                intRef16 = intRef15;
                z11 = z10;
                int i213 = intRef16.element;
                if (i3 != 0) {
                    r12 = i2;
                } else {
                    r12 = 0;
                }
                Ref.IntRef intRef215 = intRef16;
                String str9 = "full_page stretch: " + i213 + "x" + iCoerceAtLeast + " CSS (px=" + i18 + ", original=" + i17 + ", truncated=" + r12 + ")";
                str = str2;
                Log.i(str, str9);
                i4 = i20;
                i = i19;
                intRef2 = intRef14;
                z2 = z11;
                intRef3 = intRef215;
                continuation2 = null;
                r10 = browserUseManager7;
                if (i4 == 0) {
                    intRef2 = intRef;
                    r8 = i2;
                } else {
                    intRef2 = intRef;
                    r8 = 0;
                }
                c14672.L$0 = r10;
                c14672.L$1 = intRef3;
                c14672.L$2 = intRef2;
                c14672.Z$0 = z2;
                c14672.I$0 = i3;
                c14672.I$1 = i;
                c14672.I$2 = i4;
                c14672.label = 7;
                objCaptureWebViewBitmap = r10.captureWebViewBitmap(r8, c14672);
                if (objCaptureWebViewBitmap == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.IntRef intRef216 = intRef3;
                z12 = z2;
                i21 = i;
                i22 = i3;
                intRef17 = intRef216;
                r13 = r10;
                bitmap = (Bitmap) objCaptureWebViewBitmap;
                if (i4 != 0) {
                    main3 = Dispatchers.getMain();
                    browserUseManager$screenshot$bitmap$2 = new BrowserUseManager$screenshot$bitmap$1(r13, intRef17, intRef2, continuation2);
                    c14672.L$0 = r13;
                    c14672.L$1 = bitmap;
                    c14672.L$2 = continuation2;
                    c14672.Z$0 = z12;
                    c14672.I$0 = i22;
                    c14672.I$1 = i21;
                    c14672.label = 8;
                    if (BuildersKt.withContext(main3, browserUseManager$screenshot$bitmap$2, c14672) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i24 = i22;
                    z13 = z12;
                    bitmap2 = bitmap;
                    r6 = r13;
                    i23 = i21;
                    bitmap = bitmap2;
                    z12 = z13;
                    i22 = i24;
                    r3 = r6;
                } else {
                    i23 = i21;
                    r3 = r13;
                }
                if (bitmap == null) {
                    return BrowserActionResult.INSTANCE.error("Failed to capture screenshot");
                }
                Bitmap bitmap7 = bitmap;
                ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                bitmap7.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream5);
                byte[] byteArray5 = byteArrayOutputStream5.toByteArray();
                fileSaveBitmapToFile$default = saveBitmapToFile$default(r3, bitmap7, "screenshot", 0, 4, null);
                String strEncodeToString5 = Base64.encodeToString(byteArray5, 2);
                int width5 = bitmap7.getWidth();
                int height5 = bitmap7.getHeight();
                bitmap7.recycle();
                String absolutePath5 = fileSaveBitmapToFile$default.getAbsolutePath();
                int length9 = byteArray5.length;
                if (z12) {
                    r14 = i2;
                } else {
                    r14 = 0;
                }
                int i36 = i23;
                ?? r112 = r3;
                Log.i(str, "Screenshot saved: " + absolutePath5 + ReadableCore.listSeparatorKey + width5 + "x" + height5 + ReadableCore.listSeparatorKey + length9 + " bytes (full_page=" + r14 + ")");
                int length10 = byteArray5.length;
                if (z12) {
                    i25 = i2;
                } else {
                    i25 = 0;
                }
                if (i22 != 0) {
                }
                c14672.L$0 = fileSaveBitmapToFile$default;
                c14672.L$1 = strEncodeToString5;
                c14672.L$2 = null;
                c14672.label = 10;
                str3 = strEncodeToString5;
                objViewportMetadata = r112.viewportMetadata(width5, height5, length10, i25, i31, i36, c14672);
                if (objViewportMetadata == coroutine_suspended) {
                    return coroutine_suspended;
                }
                file = fileSaveBitmapToFile$default;
                return new BrowserActionResult((String) objViewportMetadata, false, str3, file.getAbsolutePath(), null, null, null, null, 242, null);
            case 5:
                int i37 = c14672.I$4;
                i18 = c14672.I$3;
                i17 = c14672.I$2;
                int i38 = c14672.I$1;
                int i39 = c14672.I$0;
                boolean z17 = c14672.Z$0;
                intRef14 = (Ref.IntRef) c14672.L$2;
                intRef15 = (Ref.IntRef) c14672.L$1;
                browserUseManager6 = (BrowserUseManager) c14672.L$0;
                ResultKt.throwOnFailure(obj);
                z9 = z17;
                str2 = TAG;
                iCoerceAtLeast = i37;
                i2 = 1;
                i3 = i39;
                i19 = i38;
                i20 = 1;
                c14672.L$0 = browserUseManager6;
                c14672.L$1 = intRef15;
                c14672.L$2 = intRef14;
                c14672.Z$0 = z9;
                c14672.I$0 = i3;
                c14672.I$1 = i19;
                c14672.I$2 = 1;
                c14672.I$3 = i17;
                c14672.I$4 = i18;
                c14672.I$5 = iCoerceAtLeast;
                c14672.label = 6;
                browserUseManager7 = browserUseManager6;
                z10 = z9;
                if (DelayKt.delay(120L, c14672) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                intRef16 = intRef15;
                z11 = z10;
                int i214 = intRef16.element;
                if (i3 != 0) {
                    r12 = i2;
                } else {
                    r12 = 0;
                }
                Ref.IntRef intRef217 = intRef16;
                String str10 = "full_page stretch: " + i214 + "x" + iCoerceAtLeast + " CSS (px=" + i18 + ", original=" + i17 + ", truncated=" + r12 + ")";
                str = str2;
                Log.i(str, str10);
                i4 = i20;
                i = i19;
                intRef2 = intRef14;
                z2 = z11;
                intRef3 = intRef217;
                continuation2 = null;
                r10 = browserUseManager7;
                if (i4 == 0) {
                    intRef2 = intRef;
                    r8 = i2;
                } else {
                    intRef2 = intRef;
                    r8 = 0;
                }
                c14672.L$0 = r10;
                c14672.L$1 = intRef3;
                c14672.L$2 = intRef2;
                c14672.Z$0 = z2;
                c14672.I$0 = i3;
                c14672.I$1 = i;
                c14672.I$2 = i4;
                c14672.label = 7;
                objCaptureWebViewBitmap = r10.captureWebViewBitmap(r8, c14672);
                if (objCaptureWebViewBitmap == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.IntRef intRef218 = intRef3;
                z12 = z2;
                i21 = i;
                i22 = i3;
                intRef17 = intRef218;
                r13 = r10;
                bitmap = (Bitmap) objCaptureWebViewBitmap;
                if (i4 != 0) {
                    main3 = Dispatchers.getMain();
                    browserUseManager$screenshot$bitmap$2 = new BrowserUseManager$screenshot$bitmap$1(r13, intRef17, intRef2, continuation2);
                    c14672.L$0 = r13;
                    c14672.L$1 = bitmap;
                    c14672.L$2 = continuation2;
                    c14672.Z$0 = z12;
                    c14672.I$0 = i22;
                    c14672.I$1 = i21;
                    c14672.label = 8;
                    if (BuildersKt.withContext(main3, browserUseManager$screenshot$bitmap$2, c14672) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i24 = i22;
                    z13 = z12;
                    bitmap2 = bitmap;
                    r6 = r13;
                    i23 = i21;
                    bitmap = bitmap2;
                    z12 = z13;
                    i22 = i24;
                    r3 = r6;
                } else {
                    i23 = i21;
                    r3 = r13;
                }
                if (bitmap == null) {
                    return BrowserActionResult.INSTANCE.error("Failed to capture screenshot");
                }
                Bitmap bitmap8 = bitmap;
                ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                bitmap8.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream6);
                byte[] byteArray6 = byteArrayOutputStream6.toByteArray();
                fileSaveBitmapToFile$default = saveBitmapToFile$default(r3, bitmap8, "screenshot", 0, 4, null);
                String strEncodeToString6 = Base64.encodeToString(byteArray6, 2);
                int width6 = bitmap8.getWidth();
                int height6 = bitmap8.getHeight();
                bitmap8.recycle();
                String absolutePath6 = fileSaveBitmapToFile$default.getAbsolutePath();
                int length11 = byteArray6.length;
                if (z12) {
                    r14 = i2;
                } else {
                    r14 = 0;
                }
                int i310 = i23;
                ?? r113 = r3;
                Log.i(str, "Screenshot saved: " + absolutePath6 + ReadableCore.listSeparatorKey + width6 + "x" + height6 + ReadableCore.listSeparatorKey + length11 + " bytes (full_page=" + r14 + ")");
                int length12 = byteArray6.length;
                if (z12) {
                    i25 = i2;
                } else {
                    i25 = 0;
                }
                if (i22 != 0) {
                }
                c14672.L$0 = fileSaveBitmapToFile$default;
                c14672.L$1 = strEncodeToString6;
                c14672.L$2 = null;
                c14672.label = 10;
                str3 = strEncodeToString6;
                objViewportMetadata = r113.viewportMetadata(width6, height6, length12, i25, i31, i310, c14672);
                if (objViewportMetadata == coroutine_suspended) {
                    return coroutine_suspended;
                }
                file = fileSaveBitmapToFile$default;
                return new BrowserActionResult((String) objViewportMetadata, false, str3, file.getAbsolutePath(), null, null, null, null, 242, null);
            case 6:
                int i40 = c14672.I$5;
                i18 = c14672.I$4;
                i17 = c14672.I$3;
                i20 = c14672.I$2;
                i19 = c14672.I$1;
                i3 = c14672.I$0;
                z11 = c14672.Z$0;
                intRef14 = (Ref.IntRef) c14672.L$2;
                Ref.IntRef intRef32 = (Ref.IntRef) c14672.L$1;
                BrowserUseManager browserUseManager15 = (BrowserUseManager) c14672.L$0;
                ResultKt.throwOnFailure(obj);
                iCoerceAtLeast = i40;
                str2 = TAG;
                i2 = 1;
                browserUseManager7 = browserUseManager15;
                intRef16 = intRef32;
                int i215 = intRef16.element;
                if (i3 != 0) {
                    r12 = i2;
                } else {
                    r12 = 0;
                }
                Ref.IntRef intRef219 = intRef16;
                String str11 = "full_page stretch: " + i215 + "x" + iCoerceAtLeast + " CSS (px=" + i18 + ", original=" + i17 + ", truncated=" + r12 + ")";
                str = str2;
                Log.i(str, str11);
                i4 = i20;
                i = i19;
                intRef2 = intRef14;
                z2 = z11;
                intRef3 = intRef219;
                continuation2 = null;
                r10 = browserUseManager7;
                if (i4 == 0) {
                    intRef2 = intRef;
                    r8 = i2;
                } else {
                    intRef2 = intRef;
                    r8 = 0;
                }
                c14672.L$0 = r10;
                c14672.L$1 = intRef3;
                c14672.L$2 = intRef2;
                c14672.Z$0 = z2;
                c14672.I$0 = i3;
                c14672.I$1 = i;
                c14672.I$2 = i4;
                c14672.label = 7;
                objCaptureWebViewBitmap = r10.captureWebViewBitmap(r8, c14672);
                if (objCaptureWebViewBitmap == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.IntRef intRef2110 = intRef3;
                z12 = z2;
                i21 = i;
                i22 = i3;
                intRef17 = intRef2110;
                r13 = r10;
                bitmap = (Bitmap) objCaptureWebViewBitmap;
                if (i4 != 0) {
                    main3 = Dispatchers.getMain();
                    browserUseManager$screenshot$bitmap$2 = new BrowserUseManager$screenshot$bitmap$1(r13, intRef17, intRef2, continuation2);
                    c14672.L$0 = r13;
                    c14672.L$1 = bitmap;
                    c14672.L$2 = continuation2;
                    c14672.Z$0 = z12;
                    c14672.I$0 = i22;
                    c14672.I$1 = i21;
                    c14672.label = 8;
                    if (BuildersKt.withContext(main3, browserUseManager$screenshot$bitmap$2, c14672) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i24 = i22;
                    z13 = z12;
                    bitmap2 = bitmap;
                    r6 = r13;
                    i23 = i21;
                    bitmap = bitmap2;
                    z12 = z13;
                    i22 = i24;
                    r3 = r6;
                } else {
                    i23 = i21;
                    r3 = r13;
                }
                if (bitmap == null) {
                    return BrowserActionResult.INSTANCE.error("Failed to capture screenshot");
                }
                Bitmap bitmap9 = bitmap;
                ByteArrayOutputStream byteArrayOutputStream7 = new ByteArrayOutputStream();
                bitmap9.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream7);
                byte[] byteArray7 = byteArrayOutputStream7.toByteArray();
                fileSaveBitmapToFile$default = saveBitmapToFile$default(r3, bitmap9, "screenshot", 0, 4, null);
                String strEncodeToString7 = Base64.encodeToString(byteArray7, 2);
                int width7 = bitmap9.getWidth();
                int height7 = bitmap9.getHeight();
                bitmap9.recycle();
                String absolutePath7 = fileSaveBitmapToFile$default.getAbsolutePath();
                int length13 = byteArray7.length;
                if (z12) {
                    r14 = i2;
                } else {
                    r14 = 0;
                }
                int i311 = i23;
                ?? r114 = r3;
                Log.i(str, "Screenshot saved: " + absolutePath7 + ReadableCore.listSeparatorKey + width7 + "x" + height7 + ReadableCore.listSeparatorKey + length13 + " bytes (full_page=" + r14 + ")");
                int length14 = byteArray7.length;
                if (z12) {
                    i25 = i2;
                } else {
                    i25 = 0;
                }
                if (i22 != 0) {
                }
                c14672.L$0 = fileSaveBitmapToFile$default;
                c14672.L$1 = strEncodeToString7;
                c14672.L$2 = null;
                c14672.label = 10;
                str3 = strEncodeToString7;
                objViewportMetadata = r114.viewportMetadata(width7, height7, length14, i25, i31, i311, c14672);
                if (objViewportMetadata == coroutine_suspended) {
                    return coroutine_suspended;
                }
                file = fileSaveBitmapToFile$default;
                return new BrowserActionResult((String) objViewportMetadata, false, str3, file.getAbsolutePath(), null, null, null, null, 242, null);
            case 7:
                i4 = c14672.I$2;
                i21 = c14672.I$1;
                i22 = c14672.I$0;
                z12 = c14672.Z$0;
                intRef2 = (Ref.IntRef) c14672.L$2;
                intRef17 = (Ref.IntRef) c14672.L$1;
                BrowserUseManager browserUseManager16 = (BrowserUseManager) c14672.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    str = TAG;
                    objCaptureWebViewBitmap = obj;
                    continuation2 = null;
                    i2 = 1;
                    r13 = browserUseManager16;
                    bitmap = (Bitmap) objCaptureWebViewBitmap;
                    if (i4 != 0) {
                        main3 = Dispatchers.getMain();
                        browserUseManager$screenshot$bitmap$2 = new BrowserUseManager$screenshot$bitmap$1(r13, intRef17, intRef2, continuation2);
                        c14672.L$0 = r13;
                        c14672.L$1 = bitmap;
                        c14672.L$2 = continuation2;
                        c14672.Z$0 = z12;
                        c14672.I$0 = i22;
                        c14672.I$1 = i21;
                        c14672.label = 8;
                        if (BuildersKt.withContext(main3, browserUseManager$screenshot$bitmap$2, c14672) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i24 = i22;
                        z13 = z12;
                        bitmap2 = bitmap;
                        r6 = r13;
                        i23 = i21;
                        bitmap = bitmap2;
                        z12 = z13;
                        i22 = i24;
                        r3 = r6;
                    } else {
                        i23 = i21;
                        r3 = r13;
                    }
                    if (bitmap == null) {
                        return BrowserActionResult.INSTANCE.error("Failed to capture screenshot");
                    }
                    Bitmap bitmap10 = bitmap;
                    ByteArrayOutputStream byteArrayOutputStream8 = new ByteArrayOutputStream();
                    bitmap10.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream8);
                    byte[] byteArray8 = byteArrayOutputStream8.toByteArray();
                    fileSaveBitmapToFile$default = saveBitmapToFile$default(r3, bitmap10, "screenshot", 0, 4, null);
                    String strEncodeToString8 = Base64.encodeToString(byteArray8, 2);
                    int width8 = bitmap10.getWidth();
                    int height8 = bitmap10.getHeight();
                    bitmap10.recycle();
                    String absolutePath8 = fileSaveBitmapToFile$default.getAbsolutePath();
                    int length15 = byteArray8.length;
                    if (z12) {
                        r14 = i2;
                    } else {
                        r14 = 0;
                    }
                    int i312 = i23;
                    ?? r115 = r3;
                    Log.i(str, "Screenshot saved: " + absolutePath8 + ReadableCore.listSeparatorKey + width8 + "x" + height8 + ReadableCore.listSeparatorKey + length15 + " bytes (full_page=" + r14 + ")");
                    int length16 = byteArray8.length;
                    if (z12) {
                        i25 = i2;
                    } else {
                        i25 = 0;
                    }
                    if (i22 != 0) {
                    }
                    c14672.L$0 = fileSaveBitmapToFile$default;
                    c14672.L$1 = strEncodeToString8;
                    c14672.L$2 = null;
                    c14672.label = 10;
                    str3 = strEncodeToString8;
                    objViewportMetadata = r115.viewportMetadata(width8, height8, length16, i25, i31, i312, c14672);
                    if (objViewportMetadata == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    file = fileSaveBitmapToFile$default;
                    return new BrowserActionResult((String) objViewportMetadata, false, str3, file.getAbsolutePath(), null, null, null, null, 242, null);
                } catch (Throwable th3) {
                    th = th3;
                    r11 = browserUseManager16;
                    if (i4 == 0) {
                        throw th;
                    }
                    main2 = Dispatchers.getMain();
                    browserUseManager$screenshot$bitmap$1 = new BrowserUseManager$screenshot$bitmap$1(r11, intRef17, intRef2, null);
                    c14672.L$0 = th;
                    c14672.L$1 = null;
                    c14672.L$2 = null;
                    c14672.label = 9;
                    if (BuildersKt.withContext(main2, browserUseManager$screenshot$bitmap$1, c14672) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw th;
                }
            case 8:
                i21 = c14672.I$1;
                i24 = c14672.I$0;
                z13 = c14672.Z$0;
                bitmap2 = (Bitmap) c14672.L$1;
                BrowserUseManager browserUseManager17 = (BrowserUseManager) c14672.L$0;
                ResultKt.throwOnFailure(obj);
                str = TAG;
                i2 = 1;
                r6 = browserUseManager17;
                i23 = i21;
                bitmap = bitmap2;
                z12 = z13;
                i22 = i24;
                r3 = r6;
                if (bitmap == null) {
                    return BrowserActionResult.INSTANCE.error("Failed to capture screenshot");
                }
                Bitmap bitmap11 = bitmap;
                ByteArrayOutputStream byteArrayOutputStream9 = new ByteArrayOutputStream();
                bitmap11.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream9);
                byte[] byteArray9 = byteArrayOutputStream9.toByteArray();
                fileSaveBitmapToFile$default = saveBitmapToFile$default(r3, bitmap11, "screenshot", 0, 4, null);
                String strEncodeToString9 = Base64.encodeToString(byteArray9, 2);
                int width9 = bitmap11.getWidth();
                int height9 = bitmap11.getHeight();
                bitmap11.recycle();
                String absolutePath9 = fileSaveBitmapToFile$default.getAbsolutePath();
                int length17 = byteArray9.length;
                if (z12) {
                    r14 = i2;
                } else {
                    r14 = 0;
                }
                int i313 = i23;
                ?? r116 = r3;
                Log.i(str, "Screenshot saved: " + absolutePath9 + ReadableCore.listSeparatorKey + width9 + "x" + height9 + ReadableCore.listSeparatorKey + length17 + " bytes (full_page=" + r14 + ")");
                int length18 = byteArray9.length;
                if (z12) {
                    i25 = i2;
                } else {
                    i25 = 0;
                }
                if (i22 != 0) {
                }
                c14672.L$0 = fileSaveBitmapToFile$default;
                c14672.L$1 = strEncodeToString9;
                c14672.L$2 = null;
                c14672.label = 10;
                str3 = strEncodeToString9;
                objViewportMetadata = r116.viewportMetadata(width9, height9, length18, i25, i31, i313, c14672);
                if (objViewportMetadata == coroutine_suspended) {
                    return coroutine_suspended;
                }
                file = fileSaveBitmapToFile$default;
                return new BrowserActionResult((String) objViewportMetadata, false, str3, file.getAbsolutePath(), null, null, null, null, 242, null);
            case 9:
                Throwable th4 = (Throwable) c14672.L$0;
                ResultKt.throwOnFailure(obj);
                throw th4;
            case 10:
                str3 = (String) c14672.L$1;
                file = (File) c14672.L$0;
                ResultKt.throwOnFailure(obj);
                objViewportMetadata = obj;
                return new BrowserActionResult((String) objViewportMetadata, false, str3, file.getAbsolutePath(), null, null, null, null, 242, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static /* synthetic */ Object screenshot$default(BrowserUseManager browserUseManager, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return browserUseManager.screenshot(z, continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$screenshot$3, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager$screenshot$3", f = "BrowserUseManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $cssCappedHeight;
        final /* synthetic */ Ref.IntRef $savedW;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Ref.IntRef intRef, int i, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$savedW = intRef;
            this.$cssCappedHeight = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserUseManager.this.new AnonymousClass3(this.$savedW, this.$cssCappedHeight, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    BrowserUseManager.this.applyViewport(this.$savedW.element, this.$cssCappedHeight);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object viewportMetadata(int imageW, int imageH, int fileSize, boolean fullPage, boolean truncated, int i, Continuation<? super String> continuation) {
        C14731 c14731;
        BrowserUseManager browserUseManager;
        int originalHeightPx;
        boolean truncated2;
        Object objEvaluateJavascript$default;
        int imageH2;
        int fileSize2;
        int imageW2;
        boolean fullPage2;
        String title;
        String url;
        int pageW;
        int pageH;
        char c;
        char c2;
        if (continuation instanceof C14731) {
            c14731 = (C14731) continuation;
            if ((c14731.label & Integer.MIN_VALUE) != 0) {
                c14731.label -= Integer.MIN_VALUE;
            } else {
                c14731 = new C14731(continuation);
            }
        } else {
            c14731 = new C14731(continuation);
        }
        C14731 c14732 = c14731;
        Object $result = c14732.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14732.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                browserUseManager = this;
                originalHeightPx = i;
                String url2 = browserUseManager._currentURL.getValue();
                String title2 = browserUseManager._pageTitle.getValue();
                c14732.L$0 = browserUseManager;
                c14732.L$1 = url2;
                c14732.L$2 = title2;
                c14732.I$0 = imageW;
                c14732.I$1 = imageH;
                c14732.I$2 = fileSize;
                c14732.Z$0 = fullPage;
                c14732.Z$1 = truncated;
                c14732.I$3 = originalHeightPx;
                c14732.label = 1;
                truncated2 = truncated;
                objEvaluateJavascript$default = evaluateJavascript$default(browserUseManager, "JSON.stringify({sx:window.scrollX||0,sy:window.scrollY||0,pw:document.documentElement.scrollWidth||0,ph:document.documentElement.scrollHeight||0,vw:window.innerWidth||0,vh:window.innerHeight||0})", 0L, c14732, 2, null);
                if (objEvaluateJavascript$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                imageH2 = imageH;
                fileSize2 = fileSize;
                imageW2 = imageW;
                fullPage2 = fullPage;
                title = title2;
                url = url2;
                break;
                break;
            case 1:
                int originalHeightPx2 = c14732.I$3;
                boolean truncated3 = c14732.Z$1;
                fullPage2 = c14732.Z$0;
                fileSize2 = c14732.I$2;
                imageH2 = c14732.I$1;
                imageW2 = c14732.I$0;
                title = (String) c14732.L$2;
                url = (String) c14732.L$1;
                browserUseManager = (BrowserUseManager) c14732.L$0;
                ResultKt.throwOnFailure($result);
                originalHeightPx = originalHeightPx2;
                truncated2 = truncated3;
                objEvaluateJavascript$default = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String scrollInfo = (String) objEvaluateJavascript$default;
        int scrollX = 0;
        int scrollY = 0;
        int pageW2 = 0;
        int pageH2 = 0;
        int vpW = 0;
        int vpH = 0;
        try {
            JSONObject info = new JSONObject(scrollInfo);
            scrollX = info.optInt("sx");
            scrollY = info.optInt("sy");
            pageW2 = info.optInt("pw");
            pageH2 = info.optInt("ph");
            vpW = info.optInt("vw");
            vpH = info.optInt("vh");
            pageW = pageW2;
            pageH = pageH2;
        } catch (Exception e) {
            pageW = pageW2;
            pageH = pageH2;
        }
        Pair<Integer, Integer> viewportSize = browserUseManager.getCurrentProfile().getViewportSize();
        if (vpW <= 0) {
            vpW = viewportSize.getFirst().intValue();
        }
        int effectiveVpW = vpW;
        if (vpH <= 0) {
            vpH = viewportSize.getSecond().intValue();
        }
        int effectiveVpH = vpH;
        StringBuilder $this$viewportMetadata_u24lambda_u2416 = new StringBuilder();
        $this$viewportMetadata_u24lambda_u2416.append("Screenshot captured").append('\n');
        $this$viewportMetadata_u24lambda_u2416.append("  URL: " + url).append('\n');
        if (title.length() > 0) {
            $this$viewportMetadata_u24lambda_u2416.append("  Title: " + title).append('\n');
        }
        $this$viewportMetadata_u24lambda_u2416.append("  Image: " + imageW2 + "x" + imageH2 + " (" + (fileSize2 / 1024) + "KB)").append('\n');
        $this$viewportMetadata_u24lambda_u2416.append("  Viewport: " + effectiveVpW + "x" + effectiveVpH).append('\n');
        if (pageW > 0 || pageH > 0) {
            c = '\n';
            $this$viewportMetadata_u24lambda_u2416.append("  Page size: " + pageW + "x" + pageH).append('\n');
        } else {
            c = '\n';
        }
        if (fullPage2) {
            $this$viewportMetadata_u24lambda_u2416.append("  Full page: true").append(c);
            if (originalHeightPx > 0) {
                c2 = '\n';
                $this$viewportMetadata_u24lambda_u2416.append("  Original height: " + originalHeightPx + "px").append('\n');
            } else {
                c2 = '\n';
            }
            if (truncated2) {
                $this$viewportMetadata_u24lambda_u2416.append("  Truncated: true (capped at 32768px)").append(c2);
            }
        }
        $this$viewportMetadata_u24lambda_u2416.append("  Scroll position: (" + scrollX + ReadableCore.listSeparatorKey + scrollY + ")");
        return $this$viewportMetadata_u24lambda_u2416.toString();
    }

    public final Object captureLiveSnapshot(Continuation<? super Bitmap> continuation) {
        return captureWebViewBitmap$default(this, false, continuation, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object readCssScrollOffset(Continuation<? super Pair<Float, Float>> continuation) {
        C14651 c14651;
        Object objWithTimeoutOrNull;
        if (continuation instanceof C14651) {
            c14651 = (C14651) continuation;
            if ((c14651.label & Integer.MIN_VALUE) != 0) {
                c14651.label -= Integer.MIN_VALUE;
            } else {
                c14651 = new C14651(continuation);
            }
        } else {
            c14651 = new C14651(continuation);
        }
        Object $result = c14651.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14651.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                BrowserUseManager$readCssScrollOffset$raw$1 browserUseManager$readCssScrollOffset$raw$1 = new BrowserUseManager$readCssScrollOffset$raw$1(this, null);
                c14651.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(500L, browserUseManager$readCssScrollOffset$raw$1, c14651);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithTimeoutOrNull = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String raw = (String) objWithTimeoutOrNull;
        if (raw == null) {
            return TuplesKt.to(Boxing.boxFloat(0.0f), Boxing.boxFloat(0.0f));
        }
        String cleaned = StringsKt.removeSurrounding(StringsKt.trim((CharSequence) raw).toString(), (CharSequence) "\"");
        List parts = StringsKt.split$default((CharSequence) cleaned, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
        if (parts.size() != 2) {
            return TuplesKt.to(Boxing.boxFloat(0.0f), Boxing.boxFloat(0.0f));
        }
        Float floatOrNull = StringsKt.toFloatOrNull((String) parts.get(0));
        float x = floatOrNull != null ? floatOrNull.floatValue() : 0.0f;
        Float floatOrNull2 = StringsKt.toFloatOrNull((String) parts.get(1));
        float y = floatOrNull2 != null ? floatOrNull2.floatValue() : 0.0f;
        return TuplesKt.to(Boxing.boxFloat(x), Boxing.boxFloat(y));
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$captureWebViewBitmap$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager$captureWebViewBitmap$2", f = "BrowserUseManager.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {1142, 1181}, m = "invokeSuspend", n = {"density", "w", "h", "bitmap", "canvas", "density", "w", "h"}, s = {"F$0", "I$0", "I$1", "L$0", "L$1", "F$0", "I$0", "I$1"})
    static final class C14522 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ boolean $gpu;
        float F$0;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14522(boolean z, Continuation<? super C14522> continuation) {
            super(2, continuation);
            this.$gpu = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserUseManager.this.new C14522(this.$gpu, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((C14522) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:32:0x0112 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:33:0x0113  */
        /* JADX WARN: Code duplicated, block: B:36:0x0122 A[Catch: Exception -> 0x01f7, TryCatch #0 {Exception -> 0x01f7, blocks: (B:34:0x0114, B:36:0x0122, B:38:0x0139, B:40:0x0145, B:52:0x0173, B:51:0x016e, B:41:0x0151, B:37:0x012e, B:12:0x003e, B:26:0x00e3, B:30:0x00ea, B:15:0x004a, B:21:0x00c5, B:23:0x00c9, B:20:0x0080), top: B:58:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:37:0x012e A[Catch: Exception -> 0x01f7, TryCatch #0 {Exception -> 0x01f7, blocks: (B:34:0x0114, B:36:0x0122, B:38:0x0139, B:40:0x0145, B:52:0x0173, B:51:0x016e, B:41:0x0151, B:37:0x012e, B:12:0x003e, B:26:0x00e3, B:30:0x00ea, B:15:0x004a, B:21:0x00c5, B:23:0x00c9, B:20:0x0080), top: B:58:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:40:0x0145 A[Catch: Exception -> 0x01f7, TryCatch #0 {Exception -> 0x01f7, blocks: (B:34:0x0114, B:36:0x0122, B:38:0x0139, B:40:0x0145, B:52:0x0173, B:51:0x016e, B:41:0x0151, B:37:0x012e, B:12:0x003e, B:26:0x00e3, B:30:0x00ea, B:15:0x004a, B:21:0x00c5, B:23:0x00c9, B:20:0x0080), top: B:58:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:41:0x0151 A[Catch: Exception -> 0x01f7, TryCatch #0 {Exception -> 0x01f7, blocks: (B:34:0x0114, B:36:0x0122, B:38:0x0139, B:40:0x0145, B:52:0x0173, B:51:0x016e, B:41:0x0151, B:37:0x012e, B:12:0x003e, B:26:0x00e3, B:30:0x00ea, B:15:0x004a, B:21:0x00c5, B:23:0x00c9, B:20:0x0080), top: B:58:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:44:0x0162  */
        /* JADX WARN: Code duplicated, block: B:45:0x0164  */
        /* JADX WARN: Code duplicated, block: B:47:0x0167  */
        /* JADX WARN: Code duplicated, block: B:49:0x016b  */
        /* JADX WARN: Code duplicated, block: B:51:0x016e A[Catch: Exception -> 0x01f7, TryCatch #0 {Exception -> 0x01f7, blocks: (B:34:0x0114, B:36:0x0122, B:38:0x0139, B:40:0x0145, B:52:0x0173, B:51:0x016e, B:41:0x0151, B:37:0x012e, B:12:0x003e, B:26:0x00e3, B:30:0x00ea, B:15:0x004a, B:21:0x00c5, B:23:0x00c9, B:20:0x0080), top: B:58:0x000e }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v8 */
        /* JADX WARN: Type inference failed for: r3v0, types: [int] */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v11 */
        /* JADX WARN: Type inference failed for: r3v12 */
        /* JADX WARN: Type inference failed for: r3v4 */
        /* JADX WARN: Type inference failed for: r3v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ?? r2;
            Object obj2;
            float f;
            int width;
            int i;
            Object obj3;
            Bitmap bitmapCreateBitmap;
            Canvas canvas;
            Object cssScrollOffset;
            ?? r3;
            Object obj4;
            Object obj5;
            Bitmap bitmap;
            Pair pair;
            float fFloatValue;
            float fFloatValue2;
            float f2;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r4 = this.label;
            try {
                switch (r4) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        obj2 = obj;
                        Pair<Integer, Integer> viewportSize = BrowserUseManager.this.getCurrentProfile().getViewportSize();
                        f = BrowserUseManager.this.getWebView().getResources().getDisplayMetrics().density;
                        width = BrowserUseManager.this.getWebView().getWidth();
                        int height = BrowserUseManager.this.getWebView().getHeight();
                        if (width <= 0 || height <= 0) {
                            int iCoerceAtLeast = RangesKt.coerceAtLeast((int) (viewportSize.getFirst().floatValue() * f), 1);
                            int iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) (viewportSize.getSecond().floatValue() * f), 1);
                            BrowserUseManager.this.getWebView().measure(View.MeasureSpec.makeMeasureSpec(iCoerceAtLeast, Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec(iCoerceAtLeast2, Ints.MAX_POWER_OF_TWO));
                            BrowserUseManager.this.getWebView().layout(0, 0, iCoerceAtLeast, iCoerceAtLeast2);
                            width = iCoerceAtLeast;
                            i = iCoerceAtLeast2;
                        } else {
                            i = height;
                        }
                        obj3 = obj2;
                        if (this.$gpu) {
                            this.F$0 = f;
                            this.I$0 = width;
                            this.I$1 = i;
                            this.label = 1;
                            Object objCapture = HeadlessRenderHost.INSTANCE.capture(BrowserUseManager.this.getWebView(), width, i, this);
                            if (objCapture == coroutine_suspended) {
                                obj5 = obj2;
                                obj4 = objCapture;
                                return coroutine_suspended;
                            }
                            obj5 = obj2;
                            obj4 = objCapture;
                            bitmap = (Bitmap) obj4;
                            obj3 = obj5;
                            if (bitmap != null) {
                                return bitmap;
                            }
                        }
                        bitmapCreateBitmap = Bitmap.createBitmap(width, i, Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                        canvas = new Canvas(bitmapCreateBitmap);
                        this.L$0 = bitmapCreateBitmap;
                        this.L$1 = canvas;
                        this.F$0 = f;
                        this.I$0 = width;
                        this.I$1 = i;
                        this.label = 2;
                        cssScrollOffset = BrowserUseManager.this.readCssScrollOffset(this);
                        if (cssScrollOffset == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r3 = cssScrollOffset;
                        r4 = obj3;
                        pair = (Pair) r3;
                        if (BrowserUseManager.this.getWebView().getScrollX() != 0) {
                            fFloatValue = BrowserUseManager.this.getWebView().getScrollX();
                        } else {
                            fFloatValue = ((Number) pair.getFirst()).floatValue() * f;
                        }
                        if (BrowserUseManager.this.getWebView().getScrollY() != 0) {
                            fFloatValue2 = BrowserUseManager.this.getWebView().getScrollY();
                        } else {
                            fFloatValue2 = ((Number) pair.getSecond()).floatValue() * f;
                        }
                        f2 = fFloatValue2;
                        if (fFloatValue == 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            if (!(f2 == 0.0f)) {
                                canvas.translate(-fFloatValue, -f2);
                            }
                        } else {
                            canvas.translate(-fFloatValue, -f2);
                        }
                        BrowserUseManager.this.getWebView().draw(canvas);
                        Log.d(BrowserUseManager.TAG, "captureWebViewBitmap " + width + "x" + i + " offset=(" + fFloatValue + "," + f2 + ") css=(" + pair.getFirst() + "," + pair.getSecond() + ") view=(" + BrowserUseManager.this.getWebView().getScrollX() + "," + BrowserUseManager.this.getWebView().getScrollY() + ")");
                        return bitmapCreateBitmap;
                    case 1:
                        Object obj6 = obj;
                        i = this.I$1;
                        width = this.I$0;
                        f = this.F$0;
                        ResultKt.throwOnFailure(obj6);
                        obj4 = obj6;
                        obj5 = obj6;
                        obj5 = obj2;
                        obj4 = objCapture;
                        bitmap = (Bitmap) obj4;
                        obj3 = obj5;
                        if (bitmap != null) {
                            return bitmap;
                        }
                        bitmapCreateBitmap = Bitmap.createBitmap(width, i, Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                        canvas = new Canvas(bitmapCreateBitmap);
                        this.L$0 = bitmapCreateBitmap;
                        this.L$1 = canvas;
                        this.F$0 = f;
                        this.I$0 = width;
                        this.I$1 = i;
                        this.label = 2;
                        cssScrollOffset = BrowserUseManager.this.readCssScrollOffset(this);
                        if (cssScrollOffset == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r3 = cssScrollOffset;
                        r4 = obj3;
                        pair = (Pair) r3;
                        if (BrowserUseManager.this.getWebView().getScrollX() != 0) {
                            fFloatValue = BrowserUseManager.this.getWebView().getScrollX();
                        } else {
                            fFloatValue = ((Number) pair.getFirst()).floatValue() * f;
                        }
                        if (BrowserUseManager.this.getWebView().getScrollY() != 0) {
                            fFloatValue2 = BrowserUseManager.this.getWebView().getScrollY();
                        } else {
                            fFloatValue2 = ((Number) pair.getSecond()).floatValue() * f;
                        }
                        f2 = fFloatValue2;
                        if (fFloatValue == 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            canvas.translate(-fFloatValue, -f2);
                        } else {
                            if (!(f2 == 0.0f)) {
                                canvas.translate(-fFloatValue, -f2);
                            }
                        }
                        BrowserUseManager.this.getWebView().draw(canvas);
                        Log.d(BrowserUseManager.TAG, "captureWebViewBitmap " + width + "x" + i + " offset=(" + fFloatValue + "," + f2 + ") css=(" + pair.getFirst() + "," + pair.getSecond() + ") view=(" + BrowserUseManager.this.getWebView().getScrollX() + "," + BrowserUseManager.this.getWebView().getScrollY() + ")");
                        return bitmapCreateBitmap;
                    case 2:
                        r2 = obj;
                        int i2 = this.I$1;
                        int i3 = this.I$0;
                        float f3 = this.F$0;
                        Canvas canvas2 = (Canvas) this.L$1;
                        bitmapCreateBitmap = (Bitmap) this.L$0;
                        try {
                            ResultKt.throwOnFailure(r2);
                            canvas = canvas2;
                            f = f3;
                            width = i3;
                            i = i2;
                            r4 = r2;
                            r3 = r2;
                            pair = (Pair) r3;
                            if (BrowserUseManager.this.getWebView().getScrollX() != 0) {
                                fFloatValue = BrowserUseManager.this.getWebView().getScrollX();
                            } else {
                                fFloatValue = ((Number) pair.getFirst()).floatValue() * f;
                            }
                            if (BrowserUseManager.this.getWebView().getScrollY() != 0) {
                                fFloatValue2 = BrowserUseManager.this.getWebView().getScrollY();
                            } else {
                                fFloatValue2 = ((Number) pair.getSecond()).floatValue() * f;
                            }
                            f2 = fFloatValue2;
                            if (fFloatValue == 0.0f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                canvas.translate(-fFloatValue, -f2);
                            } else {
                                if (!(f2 == 0.0f)) {
                                    canvas.translate(-fFloatValue, -f2);
                                }
                            }
                            BrowserUseManager.this.getWebView().draw(canvas);
                            Log.d(BrowserUseManager.TAG, "captureWebViewBitmap " + width + "x" + i + " offset=(" + fFloatValue + "," + f2 + ") css=(" + pair.getFirst() + "," + pair.getSecond() + ") view=(" + BrowserUseManager.this.getWebView().getScrollX() + "," + BrowserUseManager.this.getWebView().getScrollY() + ")");
                            return bitmapCreateBitmap;
                        } catch (Exception e) {
                            e = e;
                            Log.e(BrowserUseManager.TAG, "captureWebViewBitmap failed: " + e.getMessage());
                            return null;
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e2) {
                e = e2;
                r2 = r4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object captureWebViewBitmap(boolean gpu, Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C14522(gpu, null), continuation);
    }

    static /* synthetic */ Object captureWebViewBitmap$default(BrowserUseManager browserUseManager, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return browserUseManager.captureWebViewBitmap(z, continuation);
    }

    static /* synthetic */ File saveBitmapToFile$default(BrowserUseManager browserUseManager, Bitmap bitmap, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 80;
        }
        return browserUseManager.saveBitmapToFile(bitmap, str, i);
    }

    private final File saveBitmapToFile(Bitmap bitmap, String prefix, int quality) {
        String filename = prefix + "_" + System.currentTimeMillis() + ".jpg";
        File file = new File(getScreenshotsDir(), filename);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            FileOutputStream out = fileOutputStream;
            bitmap.compress(Bitmap.CompressFormat.JPEG, quality, out);
            CloseableKt.closeFinally(fileOutputStream, null);
            return file;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object click(String selector, Integer x, Integer y, Continuation<? super BrowserActionResult> continuation) {
        String js;
        if (selector != null) {
            js = BrowserUseJS.INSTANCE.click(selector);
        } else {
            if (x == null || y == null) {
                return BrowserActionResult.INSTANCE.error("click requires 'selector' or 'coordinate_x'/'coordinate_y'");
            }
            js = BrowserUseJS.INSTANCE.clickCoordinate(x.intValue(), y.intValue());
        }
        return evaluateAndReturn(js, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object type(String selector, String text, Continuation<? super BrowserActionResult> continuation) {
        if (selector == null) {
            return BrowserActionResult.INSTANCE.error("type requires 'selector'");
        }
        return text == null ? BrowserActionResult.INSTANCE.error("type requires 'text'") : evaluateAndReturn(BrowserUseJS.INSTANCE.type(selector, text), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getText(String selector, Continuation<? super BrowserActionResult> continuation) {
        String js = BrowserUseJS.INSTANCE.getText(selector);
        return evaluateJSAndParse(js, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getReadable(Continuation<? super BrowserActionResult> continuation) {
        return evaluateJSAndParse(BrowserUseJS.INSTANCE.getReadable(), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object scroll(String selector, ScrollDirection direction, Integer amount, Continuation<? super BrowserActionResult> continuation) {
        ScrollDirection dir = direction == null ? ScrollDirection.DOWN : direction;
        int px = amount != null ? amount.intValue() : 500;
        String js = BrowserUseJS.INSTANCE.scroll(dir, px, selector);
        return evaluateJSAndParse(js, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getPageInfo(Continuation<? super BrowserActionResult> continuation) {
        return evaluateAndReturn(BrowserUseJS.INSTANCE.getPageInfo(), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f5 A[Catch: Exception -> 0x019a, TryCatch #1 {Exception -> 0x019a, blocks: (B:46:0x00f1, B:48:0x00f5, B:50:0x0104, B:68:0x014a, B:70:0x0150, B:71:0x0160, B:72:0x017e), top: B:80:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0104 A[Catch: Exception -> 0x019a, TRY_LEAVE, TryCatch #1 {Exception -> 0x019a, blocks: (B:46:0x00f1, B:48:0x00f5, B:50:0x0104, B:68:0x014a, B:70:0x0150, B:71:0x0160, B:72:0x017e), top: B:80:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0129 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x014a A[Catch: Exception -> 0x019a, TRY_ENTER, TryCatch #1 {Exception -> 0x019a, blocks: (B:46:0x00f1, B:48:0x00f5, B:50:0x0104, B:68:0x014a, B:70:0x0150, B:71:0x0160, B:72:0x017e), top: B:80:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0150 A[Catch: Exception -> 0x019a, TryCatch #1 {Exception -> 0x019a, blocks: (B:46:0x00f1, B:48:0x00f5, B:50:0x0104, B:68:0x014a, B:70:0x0150, B:71:0x0160, B:72:0x017e), top: B:80:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0160 A[Catch: Exception -> 0x019a, TryCatch #1 {Exception -> 0x019a, blocks: (B:46:0x00f1, B:48:0x00f5, B:50:0x0104, B:68:0x014a, B:70:0x0150, B:71:0x0160, B:72:0x017e), top: B:80:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x017e A[Catch: Exception -> 0x019a, TRY_LEAVE, TryCatch #1 {Exception -> 0x019a, blocks: (B:46:0x00f1, B:48:0x00f5, B:50:0x0104, B:68:0x014a, B:70:0x0150, B:71:0x0160, B:72:0x017e), top: B:80:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0140 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Object executeJS(String script, Continuation<? super BrowserActionResult> continuation) {
        C14581 c14581;
        BrowserUseManager browserUseManager;
        String script2;
        CompletableDeferred<String> completableDeferred;
        BrowserUseManager browserUseManager2;
        Object objWithTimeoutOrNull;
        String script3;
        BrowserUseManager browserUseManager3;
        String raw;
        JSONObject json;
        Object objEvaluateJavascriptValue$default;
        BrowserUseManager browserUseManager4;
        String str;
        if (continuation instanceof C14581) {
            c14581 = (C14581) continuation;
            if ((c14581.label & Integer.MIN_VALUE) != 0) {
                c14581.label -= Integer.MIN_VALUE;
            } else {
                c14581 = new C14581(continuation);
            }
        } else {
            c14581 = new C14581(continuation);
        }
        C14581 c14582 = c14581;
        Object $result = c14582.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c14582.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String str2 = script;
                    if (str2 == null || str2.length() == 0) {
                        return BrowserActionResult.INSTANCE.error("execute_js requires 'script'");
                    }
                    CompletableDeferred<String> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                    this.asyncJsDeferred = completableDeferredCompletableDeferred$default;
                    String wrapped = StringsKt.trimIndent("\n                (async function(){\n                    try {\n                        var __r__ = (async function(){ " + script + " })();\n                        var __v__ = await __r__;\n                        if (__v__ === undefined || __v__ === null) {\n                            __minis__.resolve(String(__v__));\n                        } else if (typeof __v__ === 'object') {\n                            __minis__.resolve(JSON.stringify(__v__));\n                        } else {\n                            __minis__.resolve(String(__v__));\n                        }\n                    } catch(e) {\n                        __minis__.reject('Script threw: ' + ((e && e.name) || 'Error') + ': ' + ((e && e.message) || String(e)));\n                    }\n                })();\n            ");
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    C14592 c14592 = new C14592(wrapped, completableDeferredCompletableDeferred$default, null);
                    c14582.L$0 = this;
                    c14582.L$1 = script;
                    c14582.L$2 = completableDeferredCompletableDeferred$default;
                    c14582.label = 1;
                    if (BuildersKt.withContext(main, c14592, c14582) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    script2 = script;
                    completableDeferred = completableDeferredCompletableDeferred$default;
                    browserUseManager2 = this;
                    BrowserUseManager$executeJS$raw$1 browserUseManager$executeJS$raw$1 = new BrowserUseManager$executeJS$raw$1(completableDeferred, null);
                    c14582.L$0 = browserUseManager2;
                    c14582.L$1 = script2;
                    c14582.L$2 = null;
                    c14582.label = 2;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(30000L, browserUseManager$executeJS$raw$1, c14582);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    script3 = script2;
                    browserUseManager3 = browserUseManager2;
                    try {
                        raw = (String) objWithTimeoutOrNull;
                        if (raw == null) {
                            BrowserUseManager $this$executeJS_u24lambda_u2418 = browserUseManager3;
                            $this$executeJS_u24lambda_u2418.asyncJsDeferred = null;
                            return BrowserActionResult.INSTANCE.error("JavaScript execution timed out (30s)");
                        }
                        browserUseManager3.asyncJsDeferred = null;
                        if (!Intrinsics.areEqual(raw, EXECUTE_JS_DID_NOT_PARSE)) {
                            try {
                                json = new JSONObject(raw);
                                break;
                            } catch (Exception e) {
                                json = null;
                            }
                            if (json == null) {
                                return new BrowserActionResult(raw, false, null, null, null, null, null, null, 254, null);
                            }
                            if (!json.has("error")) {
                                return new BrowserActionResult(browserUseManager3.formatJSONResult(json), false, null, null, null, null, null, null, 254, null);
                            }
                            BrowserActionResult.Companion companion = BrowserActionResult.INSTANCE;
                            String string = json.getString("error");
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            return companion.error(string);
                        }
                        try {
                            String strSyntaxCheck = BrowserUseJS.INSTANCE.syntaxCheck(script3);
                            c14582.L$0 = browserUseManager3;
                            c14582.L$1 = null;
                            c14582.label = 3;
                            objEvaluateJavascriptValue$default = evaluateJavascriptValue$default(browserUseManager3, strSyntaxCheck, 0L, c14582, 2, null);
                            if (objEvaluateJavascriptValue$default == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str = (String) objEvaluateJavascriptValue$default;
                            browserUseManager = browserUseManager3;
                        } catch (Exception e2) {
                            browserUseManager4 = browserUseManager3;
                            browserUseManager = browserUseManager4;
                            str = null;
                        }
                        String detail = str;
                        return BrowserActionResult.INSTANCE.error(BrowserJSResult.INSTANCE.syntaxErrorMessage(detail));
                    } catch (Exception e3) {
                        e = e3;
                        browserUseManager = browserUseManager3;
                        browserUseManager.asyncJsDeferred = null;
                        return BrowserActionResult.INSTANCE.error("JavaScript error: " + e.getMessage());
                    }
                case 1:
                    completableDeferred = (CompletableDeferred) c14582.L$2;
                    script2 = (String) c14582.L$1;
                    browserUseManager2 = (BrowserUseManager) c14582.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        BrowserUseManager$executeJS$raw$1 browserUseManager$executeJS$raw$2 = new BrowserUseManager$executeJS$raw$1(completableDeferred, null);
                        c14582.L$0 = browserUseManager2;
                        c14582.L$1 = script2;
                        c14582.L$2 = null;
                        c14582.label = 2;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(30000L, browserUseManager$executeJS$raw$2, c14582);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        script3 = script2;
                        browserUseManager3 = browserUseManager2;
                        raw = (String) objWithTimeoutOrNull;
                        if (raw == null) {
                            BrowserUseManager $this$executeJS_u24lambda_u2419 = browserUseManager3;
                            $this$executeJS_u24lambda_u2419.asyncJsDeferred = null;
                            return BrowserActionResult.INSTANCE.error("JavaScript execution timed out (30s)");
                        }
                        browserUseManager3.asyncJsDeferred = null;
                        if (!Intrinsics.areEqual(raw, EXECUTE_JS_DID_NOT_PARSE)) {
                            json = new JSONObject(raw);
                            if (json == null) {
                                return new BrowserActionResult(raw, false, null, null, null, null, null, null, 254, null);
                            }
                            if (!json.has("error")) {
                                return new BrowserActionResult(browserUseManager3.formatJSONResult(json), false, null, null, null, null, null, null, 254, null);
                            }
                            BrowserActionResult.Companion companion2 = BrowserActionResult.INSTANCE;
                            String string2 = json.getString("error");
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            return companion2.error(string2);
                        }
                        String strSyntaxCheck2 = BrowserUseJS.INSTANCE.syntaxCheck(script3);
                        c14582.L$0 = browserUseManager3;
                        c14582.L$1 = null;
                        c14582.label = 3;
                        objEvaluateJavascriptValue$default = evaluateJavascriptValue$default(browserUseManager3, strSyntaxCheck2, 0L, c14582, 2, null);
                        if (objEvaluateJavascriptValue$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str = (String) objEvaluateJavascriptValue$default;
                        browserUseManager = browserUseManager3;
                        String detail2 = str;
                        return BrowserActionResult.INSTANCE.error(BrowserJSResult.INSTANCE.syntaxErrorMessage(detail2));
                    } catch (Exception e4) {
                        e = e4;
                        browserUseManager = browserUseManager2;
                        browserUseManager.asyncJsDeferred = null;
                        return BrowserActionResult.INSTANCE.error("JavaScript error: " + e.getMessage());
                    }
                case 2:
                    String script4 = (String) c14582.L$1;
                    BrowserUseManager browserUseManager5 = (BrowserUseManager) c14582.L$0;
                    ResultKt.throwOnFailure($result);
                    script3 = script4;
                    browserUseManager3 = browserUseManager5;
                    objWithTimeoutOrNull = $result;
                    raw = (String) objWithTimeoutOrNull;
                    if (raw == null) {
                        BrowserUseManager $this$executeJS_u24lambda_u24110 = browserUseManager3;
                        $this$executeJS_u24lambda_u24110.asyncJsDeferred = null;
                        return BrowserActionResult.INSTANCE.error("JavaScript execution timed out (30s)");
                    }
                    browserUseManager3.asyncJsDeferred = null;
                    if (!Intrinsics.areEqual(raw, EXECUTE_JS_DID_NOT_PARSE)) {
                        json = new JSONObject(raw);
                        if (json == null) {
                            return new BrowserActionResult(raw, false, null, null, null, null, null, null, 254, null);
                        }
                        if (!json.has("error")) {
                            return new BrowserActionResult(browserUseManager3.formatJSONResult(json), false, null, null, null, null, null, null, 254, null);
                        }
                        BrowserActionResult.Companion companion3 = BrowserActionResult.INSTANCE;
                        String string3 = json.getString("error");
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        return companion3.error(string3);
                    }
                    String strSyntaxCheck3 = BrowserUseJS.INSTANCE.syntaxCheck(script3);
                    c14582.L$0 = browserUseManager3;
                    c14582.L$1 = null;
                    c14582.label = 3;
                    objEvaluateJavascriptValue$default = evaluateJavascriptValue$default(browserUseManager3, strSyntaxCheck3, 0L, c14582, 2, null);
                    if (objEvaluateJavascriptValue$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = (String) objEvaluateJavascriptValue$default;
                    browserUseManager = browserUseManager3;
                    String detail3 = str;
                    return BrowserActionResult.INSTANCE.error(BrowserJSResult.INSTANCE.syntaxErrorMessage(detail3));
                case 3:
                    browserUseManager4 = (BrowserUseManager) c14582.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        browserUseManager3 = browserUseManager4;
                        objEvaluateJavascriptValue$default = $result;
                        str = (String) objEvaluateJavascriptValue$default;
                        browserUseManager = browserUseManager3;
                    } catch (Exception e5) {
                        browserUseManager = browserUseManager4;
                        str = null;
                    }
                    String detail4 = str;
                    return BrowserActionResult.INSTANCE.error(BrowserJSResult.INSTANCE.syntaxErrorMessage(detail4));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e6) {
            e = e6;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$executeJS$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager$executeJS$2", f = "BrowserUseManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14592 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CompletableDeferred<String> $deferred;
        final /* synthetic */ String $wrapped;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14592(String str, CompletableDeferred<String> completableDeferred, Continuation<? super C14592> continuation) {
            super(2, continuation);
            this.$wrapped = str;
            this.$deferred = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserUseManager.this.new C14592(this.$wrapped, this.$deferred, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14592) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    WebView webView = BrowserUseManager.this.getWebView();
                    String str = this.$wrapped;
                    final CompletableDeferred<String> completableDeferred = this.$deferred;
                    webView.evaluateJavascript(str, new ValueCallback() { // from class: com.openminis.app.browser.BrowserUseManager$executeJS$2$$ExternalSyntheticLambda0
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj2) {
                            BrowserUseManager.C14592.invokeSuspend$lambda$0(completableDeferred, (String) obj2);
                        }
                    });
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(CompletableDeferred $deferred, String value) {
            if (BrowserJSResult.INSTANCE.decode(value) == null) {
                $deferred.complete(BrowserUseManager.EXECUTE_JS_DID_NOT_PARSE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object findElements(String selector, Continuation<? super BrowserActionResult> continuation) {
        return selector == null ? BrowserActionResult.INSTANCE.error("find_elements requires 'selector'") : evaluateAndReturn(BrowserUseJS.INSTANCE.findElements(selector), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object hover(String selector, Continuation<? super BrowserActionResult> continuation) {
        return selector == null ? BrowserActionResult.INSTANCE.error("hover requires 'selector'") : evaluateAndReturn(BrowserUseJS.INSTANCE.hover(selector), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getBackbone(Integer maxDepth, Continuation<? super BrowserActionResult> continuation) {
        int depth = maxDepth != null ? maxDepth.intValue() : 5;
        return evaluateActionScript(BrowserUseJS.INSTANCE.getBackbone(depth), new Function1() { // from class: com.openminis.app.browser.BrowserUseManager$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BrowserUseManager.getBackbone$lambda$19(this.f$0, (JSONObject) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BrowserActionResult getBackbone$lambda$19(BrowserUseManager this$0, JSONObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new BrowserActionResult(this$0.formatBackboneResult(it), false, null, null, null, null, null, null, 254, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:55:0x00f8 A[Catch: Exception -> 0x0228, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x0228, blocks: (B:32:0x0087, B:38:0x00b6, B:68:0x0142, B:55:0x00f8), top: B:78:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x010d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0111  */
    /* JADX WARN: Code duplicated, block: B:63:0x0114 A[Catch: Exception -> 0x00b1, TRY_ENTER, TryCatch #3 {Exception -> 0x00b1, blocks: (B:34:0x0093, B:66:0x0122, B:63:0x0114), top: B:84:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object fetch(String urlString, Continuation<? super BrowserActionResult> continuation) {
        C14601 c14601;
        BrowserUseManager browserUseManager;
        Object objAwaitPromiseJs;
        String urlString2;
        String it;
        byte[] bArrDecode;
        if (continuation instanceof C14601) {
            c14601 = (C14601) continuation;
            if ((c14601.label & Integer.MIN_VALUE) != 0) {
                c14601.label -= Integer.MIN_VALUE;
            } else {
                c14601 = new C14601(continuation);
            }
        } else {
            c14601 = new C14601(continuation);
        }
        Object $result = c14601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14601.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                browserUseManager = this;
                String str = urlString;
                if (str == null || str.length() == 0) {
                    return BrowserActionResult.INSTANCE.error("fetch requires 'url' parameter");
                }
                String strFetch = BrowserUseJS.INSTANCE.fetch(urlString);
                c14601.L$0 = browserUseManager;
                c14601.L$1 = urlString;
                c14601.label = 1;
                objAwaitPromiseJs = browserUseManager.awaitPromiseJs(strFetch, c14601);
                if (objAwaitPromiseJs == coroutine_suspended) {
                    return coroutine_suspended;
                }
                urlString2 = urlString;
                break;
            case 1:
                urlString2 = (String) c14601.L$1;
                browserUseManager = (BrowserUseManager) c14601.L$0;
                ResultKt.throwOnFailure($result);
                objAwaitPromiseJs = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String raw = (String) objAwaitPromiseJs;
        if (raw == null) {
            return BrowserActionResult.INSTANCE.error("fetch timed out");
        }
        try {
            JSONObject json = new JSONObject(raw);
            try {
                if (json.has("error")) {
                    return BrowserActionResult.INSTANCE.error("Fetch failed: " + json.getString("error"));
                }
                String contentType = json.optString("contentType", "");
                int status = json.optInt(NotificationCompat.CATEGORY_STATUS, 0);
                String finalURL = json.optString(ImagesContract.URL, urlString2);
                String it2 = json.optString("base64");
                Intrinsics.checkNotNull(it2);
                byte[] bytes = null;
                if (!(it2.length() > 0)) {
                    it2 = null;
                }
                if (it2 != null) {
                    try {
                        bArrDecode = Base64.decode(it2, 0);
                    } catch (Exception e) {
                        bArrDecode = null;
                    }
                    if (bArrDecode == null) {
                        it = json.optString("text");
                        Intrinsics.checkNotNull(it);
                        if (!(it.length() > 0)) {
                            it = null;
                        }
                        if (it != null) {
                            bytes = it.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        }
                    } else {
                        bytes = bArrDecode;
                    }
                } else {
                    it = json.optString("text");
                    Intrinsics.checkNotNull(it);
                    if (!(it.length() > 0)) {
                        it = null;
                    }
                    if (it != null) {
                        bytes = it.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    }
                }
                byte[] data = bytes;
                if (data == null) {
                    return BrowserActionResult.INSTANCE.error("Fetch returned no body (status=" + status + ")");
                }
                int size = json.optInt("size", data.length);
                long jCurrentTimeMillis = System.currentTimeMillis();
                Intrinsics.checkNotNull(contentType);
                String filename = "fetch_" + jCurrentTimeMillis + "." + browserUseManager.extensionForMimeType(contentType);
                StringBuilder $this$fetch_u24lambda_u2423 = new StringBuilder();
                $this$fetch_u24lambda_u2423.append("Fetched " + finalURL).append('\n');
                $this$fetch_u24lambda_u2423.append("  Status: " + status).append('\n');
                $this$fetch_u24lambda_u2423.append("  Content-Type: " + contentType).append('\n');
                try {
                    $this$fetch_u24lambda_u2423.append("  Size: " + browserUseManager.formatBytes(size)).append('\n');
                    $this$fetch_u24lambda_u2423.append("  Filename: " + filename);
                    String text = $this$fetch_u24lambda_u2423.toString();
                    return new BrowserActionResult(text, false, null, null, data, filename, null, null, 206, null);
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e = e4;
        }
        return BrowserActionResult.INSTANCE.error("Fetch parse error: " + e.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x009e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitPromiseJs(String js, Continuation<? super String> continuation) {
        C14511 c14511;
        BrowserUseManager browserUseManager;
        CompletableDeferred<String> completableDeferred;
        Object objWithTimeoutOrNull;
        if (continuation instanceof C14511) {
            c14511 = (C14511) continuation;
            if ((c14511.label & Integer.MIN_VALUE) != 0) {
                c14511.label -= Integer.MIN_VALUE;
            } else {
                c14511 = new C14511(continuation);
            }
        } else {
            c14511 = new C14511(continuation);
        }
        Object $result = c14511.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14511.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                browserUseManager = this;
                CompletableDeferred<String> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                browserUseManager.asyncJsDeferred = completableDeferredCompletableDeferred$default;
                String wrapped = StringsKt.trimIndent("\n            (async function(){\n                try {\n                    var __v__ = await (" + js + ");\n                    if (__v__ === undefined || __v__ === null) {\n                        __minis__.resolve('null');\n                    } else if (typeof __v__ === 'object') {\n                        __minis__.resolve(JSON.stringify(__v__));\n                    } else {\n                        __minis__.resolve(String(__v__));\n                    }\n                } catch(e) {\n                    __minis__.reject(e && e.message ? e.message : String(e));\n                }\n            })();\n        ");
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = browserUseManager.new AnonymousClass2(wrapped, null);
                c14511.L$0 = browserUseManager;
                c14511.L$1 = completableDeferredCompletableDeferred$default;
                c14511.label = 1;
                if (BuildersKt.withContext(main, anonymousClass2, c14511) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                completableDeferred = completableDeferredCompletableDeferred$default;
                BrowserUseManager$awaitPromiseJs$raw$1 browserUseManager$awaitPromiseJs$raw$1 = new BrowserUseManager$awaitPromiseJs$raw$1(completableDeferred, null);
                c14511.L$0 = browserUseManager;
                c14511.L$1 = null;
                c14511.label = 2;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(60000L, browserUseManager$awaitPromiseJs$raw$1, c14511);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String raw = (String) objWithTimeoutOrNull;
                browserUseManager.asyncJsDeferred = null;
                return raw;
            case 1:
                completableDeferred = (CompletableDeferred) c14511.L$1;
                browserUseManager = (BrowserUseManager) c14511.L$0;
                ResultKt.throwOnFailure($result);
                BrowserUseManager$awaitPromiseJs$raw$1 browserUseManager$awaitPromiseJs$raw$2 = new BrowserUseManager$awaitPromiseJs$raw$1(completableDeferred, null);
                c14511.L$0 = browserUseManager;
                c14511.L$1 = null;
                c14511.label = 2;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(60000L, browserUseManager$awaitPromiseJs$raw$2, c14511);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String raw2 = (String) objWithTimeoutOrNull;
                browserUseManager.asyncJsDeferred = null;
                return raw2;
            case 2:
                BrowserUseManager browserUseManager2 = (BrowserUseManager) c14511.L$0;
                ResultKt.throwOnFailure($result);
                browserUseManager = browserUseManager2;
                objWithTimeoutOrNull = $result;
                String raw3 = (String) objWithTimeoutOrNull;
                browserUseManager.asyncJsDeferred = null;
                return raw3;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$awaitPromiseJs$2, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager$awaitPromiseJs$2", f = "BrowserUseManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $wrapped;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$wrapped = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserUseManager.this.new AnonymousClass2(this.$wrapped, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    BrowserUseManager.this.getWebView().evaluateJavascript(this.$wrapped, null);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static /* synthetic */ void setUserAgent$default(BrowserUseManager browserUseManager, UserAgentProfile userAgentProfile, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        browserUseManager.setUserAgent(userAgentProfile, str);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021  */
    public final void setUserAgent(UserAgentProfile profile, String customUA) {
        String ua;
        Intrinsics.checkNotNullParameter(profile, "profile");
        setCurrentProfile(profile);
        if (profile != UserAgentProfile.CUSTOM) {
            ua = profile.getUserAgentString();
        } else {
            String str = customUA;
            if (str == null || str.length() == 0) {
                ua = profile.getUserAgentString();
            } else {
                ua = customUA;
            }
        }
        if (ua != null) {
            this.webView.getSettings().setUserAgentString(ua);
        }
        applyViewport();
        if (this._currentURL.getValue().length() > 0) {
            this.webView.reload();
        }
    }

    public final void applyViewport() {
        Pair<Integer, Integer> viewportSize = getCurrentProfile().getViewportSize();
        applyViewport(viewportSize.getFirst().intValue(), viewportSize.getSecond().intValue());
    }

    public final void applyViewport(int cssWidth, int cssHeight) {
        float density = this.webView.getResources().getDisplayMetrics().density;
        int w = RangesKt.coerceAtLeast((int) (cssWidth * density), 1);
        int h = RangesKt.coerceAtLeast((int) (cssHeight * density), 1);
        this.webView.measure(View.MeasureSpec.makeMeasureSpec(w, Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec(h, Ints.MAX_POWER_OF_TWO));
        this.webView.layout(0, 0, w, h);
        this.lastAppliedViewport = TuplesKt.to(Integer.valueOf(cssWidth), Integer.valueOf(cssHeight));
        applyShrinkToFit(cssWidth);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object setUserAgent(UserAgentProfile profile, String raw, Continuation<? super BrowserActionResult> continuation) {
        C14691 c14691;
        BrowserUseManager browserUseManager;
        String it;
        UserAgentProfile newProfile;
        if (continuation instanceof C14691) {
            c14691 = (C14691) continuation;
            if ((c14691.label & Integer.MIN_VALUE) != 0) {
                c14691.label -= Integer.MIN_VALUE;
            } else {
                c14691 = new C14691(continuation);
            }
        } else {
            c14691 = new C14691(continuation);
        }
        Object $result = c14691.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14691.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                browserUseManager = this;
                if (profile == null || profile == UserAgentProfile.CUSTOM) {
                    BrowserActionResult.Companion companion = BrowserActionResult.INSTANCE;
                    if (raw == null || (it = "'" + raw + "'") == null) {
                        it = "nothing";
                    }
                    return companion.error("set_user_agent needs user_agent desktop_chrome or mobile_chrome (aliases: desktop, mobile); got " + it);
                }
                browserUseManager.setCurrentProfile(profile);
                String ua = profile.getUserAgentString();
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C14703 c14703 = new C14703(ua, browserUseManager, profile, null);
                c14691.L$0 = browserUseManager;
                c14691.L$1 = profile;
                c14691.label = 1;
                if (BuildersKt.withContext(main, c14703, c14691) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                newProfile = profile;
                break;
                break;
            case 1:
                newProfile = (UserAgentProfile) c14691.L$1;
                browserUseManager = (BrowserUseManager) c14691.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Pair<Integer, Integer> pairInvoke = browserUseManager.viewportOverride.invoke();
        if (pairInvoke == null) {
            pairInvoke = newProfile.getViewportSize();
        }
        Pair<Integer, Integer> pair = pairInvoke;
        return new BrowserActionResult("Switched this tab to " + newProfile.getValue() + " (" + pair.getFirst() + "x" + pair.getSecond() + "). Other tabs and the default in Browser Settings are unchanged; a tab opened or rebuilt later uses the default.", false, null, null, null, null, null, null, 254, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$setUserAgent$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager$setUserAgent$3", f = "BrowserUseManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14703 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UserAgentProfile $newProfile;
        final /* synthetic */ String $ua;
        int label;
        final /* synthetic */ BrowserUseManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14703(String str, BrowserUseManager browserUseManager, UserAgentProfile userAgentProfile, Continuation<? super C14703> continuation) {
            super(2, continuation);
            this.$ua = str;
            this.this$0 = browserUseManager;
            this.$newProfile = userAgentProfile;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14703(this.$ua, this.this$0, this.$newProfile, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14703) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (this.$ua != null) {
                        this.this$0.getWebView().getSettings().setUserAgentString(this.$ua);
                    }
                    Pair<Integer, Integer> pairInvoke = this.this$0.getViewportOverride().invoke();
                    if (pairInvoke == null) {
                        pairInvoke = this.$newProfile.getViewportSize();
                    }
                    int vw = pairInvoke.component1().intValue();
                    int vh = pairInvoke.component2().intValue();
                    this.this$0.applyViewport(vw, vh);
                    String oldUrl = (String) this.this$0._currentURL.getValue();
                    if (oldUrl.length() > 0) {
                        this.this$0.getWebView().reload();
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void goBack() {
        if (this.webView.canGoBack()) {
            this.webView.goBack();
        }
    }

    public final void goForward() {
        if (this.webView.canGoForward()) {
            this.webView.goForward();
        }
    }

    public final void reload() {
        this.webView.reload();
    }

    public final void stopLoading() {
        this.webView.stopLoading();
        this._isLoading.setValue(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object reloadAndWait(Continuation<? super Unit> continuation) throws Throwable {
        C14661 c14661;
        final BrowserUseManager browserUseManager;
        Handler handler;
        Runnable timeoutRunnable;
        if (continuation instanceof C14661) {
            c14661 = (C14661) continuation;
            if ((c14661.label & Integer.MIN_VALUE) != 0) {
                c14661.label -= Integer.MIN_VALUE;
            } else {
                c14661 = new C14661(continuation);
            }
        } else {
            c14661 = new C14661(continuation);
        }
        Object $result = c14661.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14661.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                browserUseManager = this;
                final CompletableDeferred<Unit> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                browserUseManager.navigationDeferred = completableDeferredCompletableDeferred$default;
                browserUseManager._isLoading.setValue(Boxing.boxBoolean(true));
                String url = browserUseManager._currentURL.getValue();
                if ((url.length() == 0) || Intrinsics.areEqual(url, "about:blank")) {
                    browserUseManager.webView.loadDataWithBaseURL(null, BLANK_PAGE_HTML, "text/html", "utf-8", null);
                } else {
                    browserUseManager.webView.reload();
                }
                Handler handler2 = new Handler(Looper.getMainLooper());
                Runnable timeoutRunnable2 = new Runnable() { // from class: com.openminis.app.browser.BrowserUseManager$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        BrowserUseManager.reloadAndWait$lambda$25(this.f$0, completableDeferredCompletableDeferred$default);
                    }
                };
                handler2.postDelayed(timeoutRunnable2, 30000L);
                try {
                    c14661.L$0 = browserUseManager;
                    c14661.L$1 = handler2;
                    c14661.L$2 = timeoutRunnable2;
                    c14661.label = 1;
                    if (completableDeferredCompletableDeferred$default.await(c14661) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    handler = handler2;
                    timeoutRunnable = timeoutRunnable2;
                    handler.removeCallbacks(timeoutRunnable);
                    browserUseManager._isLoading.setValue(Boxing.boxBoolean(false));
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    handler = handler2;
                    timeoutRunnable = timeoutRunnable2;
                    handler.removeCallbacks(timeoutRunnable);
                    throw th;
                }
            case 1:
                timeoutRunnable = (Runnable) c14661.L$2;
                handler = (Handler) c14661.L$1;
                browserUseManager = (BrowserUseManager) c14661.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    handler.removeCallbacks(timeoutRunnable);
                    browserUseManager._isLoading.setValue(Boxing.boxBoolean(false));
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    handler.removeCallbacks(timeoutRunnable);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reloadAndWait$lambda$25(BrowserUseManager this$0, CompletableDeferred $deferred) {
        if (this$0.navigationDeferred == $deferred) {
            this$0._isLoading.setValue(false);
            $deferred.complete(Unit.INSTANCE);
            this$0.navigationDeferred = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object loadBlankPage(Continuation<? super Unit> continuation) throws Throwable {
        C14611 c14611;
        final BrowserUseManager browserUseManager;
        Handler handler;
        Runnable timeoutRunnable;
        if (continuation instanceof C14611) {
            c14611 = (C14611) continuation;
            if ((c14611.label & Integer.MIN_VALUE) != 0) {
                c14611.label -= Integer.MIN_VALUE;
            } else {
                c14611 = new C14611(continuation);
            }
        } else {
            c14611 = new C14611(continuation);
        }
        Object $result = c14611.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14611.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                browserUseManager = this;
                final CompletableDeferred<Unit> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                browserUseManager.navigationDeferred = completableDeferredCompletableDeferred$default;
                browserUseManager._isLoading.setValue(Boxing.boxBoolean(true));
                browserUseManager.webView.loadDataWithBaseURL(null, BLANK_PAGE_HTML, "text/html", "utf-8", null);
                Handler handler2 = new Handler(Looper.getMainLooper());
                Runnable timeoutRunnable2 = new Runnable() { // from class: com.openminis.app.browser.BrowserUseManager$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        BrowserUseManager.loadBlankPage$lambda$26(this.f$0, completableDeferredCompletableDeferred$default);
                    }
                };
                handler2.postDelayed(timeoutRunnable2, 30000L);
                try {
                    c14611.L$0 = browserUseManager;
                    c14611.L$1 = handler2;
                    c14611.L$2 = timeoutRunnable2;
                    c14611.label = 1;
                    if (completableDeferredCompletableDeferred$default.await(c14611) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    handler = handler2;
                    timeoutRunnable = timeoutRunnable2;
                    handler.removeCallbacks(timeoutRunnable);
                    browserUseManager._isLoading.setValue(Boxing.boxBoolean(false));
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    handler = handler2;
                    timeoutRunnable = timeoutRunnable2;
                    handler.removeCallbacks(timeoutRunnable);
                    throw th;
                }
            case 1:
                timeoutRunnable = (Runnable) c14611.L$2;
                handler = (Handler) c14611.L$1;
                browserUseManager = (BrowserUseManager) c14611.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    handler.removeCallbacks(timeoutRunnable);
                    browserUseManager._isLoading.setValue(Boxing.boxBoolean(false));
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    handler.removeCallbacks(timeoutRunnable);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadBlankPage$lambda$26(BrowserUseManager this$0, CompletableDeferred $deferred) {
        if (this$0.navigationDeferred == $deferred) {
            this$0._isLoading.setValue(false);
            $deferred.complete(Unit.INSTANCE);
            this$0.navigationDeferred = null;
        }
    }

    public final void loadURL(String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        String normalized = urlString;
        if (!StringsKt.contains$default((CharSequence) normalized, (CharSequence) "://", false, 2, (Object) null)) {
            normalized = "https://" + normalized;
        }
        this._isLoading.setValue(true);
        this.webView.loadUrl(normalized);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object evaluateJavascript(String js, long timeoutMs, Continuation<? super String> continuation) {
        C14541 c14541;
        Object objEvaluateJavascriptValue;
        if (continuation instanceof C14541) {
            c14541 = (C14541) continuation;
            if ((c14541.label & Integer.MIN_VALUE) != 0) {
                c14541.label -= Integer.MIN_VALUE;
            } else {
                c14541 = new C14541(continuation);
            }
        } else {
            c14541 = new C14541(continuation);
        }
        Object $result = c14541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14541.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c14541.label = 1;
                objEvaluateJavascriptValue = evaluateJavascriptValue(js, timeoutMs, c14541);
                if (objEvaluateJavascriptValue == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objEvaluateJavascriptValue = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str = (String) objEvaluateJavascriptValue;
        return str == null ? AbstractJsonLexerKt.NULL : str;
    }

    static /* synthetic */ Object evaluateJavascript$default(BrowserUseManager browserUseManager, String str, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 15000;
        }
        return browserUseManager.evaluateJavascript(str, j, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x0088 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x008e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0095  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object evaluateJavascriptValue(String js, long timeoutMs, Continuation<? super String> continuation) {
        C14551 c14551;
        BrowserUseManager browserUseManager;
        long timeoutMs2;
        CompletableDeferred deferred;
        Object objWithTimeoutOrNull;
        String raw;
        if (continuation instanceof C14551) {
            c14551 = (C14551) continuation;
            if ((c14551.label & Integer.MIN_VALUE) != 0) {
                c14551.label -= Integer.MIN_VALUE;
            } else {
                c14551 = new C14551(continuation);
            }
        } else {
            c14551 = new C14551(continuation);
        }
        Object $result = c14551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14551.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                browserUseManager = this;
                if (browserUseManager.isRendererDead) {
                    throw new WebViewWedgedException("browser tab renderer process died");
                }
                CompletableDeferred deferred2 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C14562 c14562 = browserUseManager.new C14562(js, deferred2, null);
                c14551.L$0 = browserUseManager;
                c14551.L$1 = deferred2;
                c14551.J$0 = timeoutMs;
                c14551.label = 1;
                if (BuildersKt.withContext(main, c14562, c14551) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                timeoutMs2 = timeoutMs;
                deferred = deferred2;
                BrowserUseManager$evaluateJavascriptValue$raw$1 browserUseManager$evaluateJavascriptValue$raw$1 = new BrowserUseManager$evaluateJavascriptValue$raw$1(deferred, null);
                c14551.L$0 = browserUseManager;
                c14551.L$1 = null;
                c14551.J$0 = timeoutMs2;
                c14551.label = 2;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(timeoutMs2, browserUseManager$evaluateJavascriptValue$raw$1, c14551);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                raw = (String) objWithTimeoutOrNull;
                if (raw == null) {
                    BrowserUseManager $this$evaluateJavascriptValue_u24lambda_u2427 = browserUseManager;
                    long j = 1000;
                    $this$evaluateJavascriptValue_u24lambda_u2427.markWedged("evaluateJavascript got no callback within " + (timeoutMs2 / j) + "s");
                    throw new WebViewWedgedException("browser tab stopped responding (JS evaluation timed out after " + (timeoutMs2 / j) + "s)");
                }
                return BrowserJSResult.INSTANCE.decode(raw);
            case 1:
                timeoutMs2 = c14551.J$0;
                deferred = (CompletableDeferred) c14551.L$1;
                browserUseManager = (BrowserUseManager) c14551.L$0;
                ResultKt.throwOnFailure($result);
                BrowserUseManager$evaluateJavascriptValue$raw$1 browserUseManager$evaluateJavascriptValue$raw$2 = new BrowserUseManager$evaluateJavascriptValue$raw$1(deferred, null);
                c14551.L$0 = browserUseManager;
                c14551.L$1 = null;
                c14551.J$0 = timeoutMs2;
                c14551.label = 2;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(timeoutMs2, browserUseManager$evaluateJavascriptValue$raw$2, c14551);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                raw = (String) objWithTimeoutOrNull;
                if (raw == null) {
                    BrowserUseManager $this$evaluateJavascriptValue_u24lambda_u2428 = browserUseManager;
                    long j2 = 1000;
                    $this$evaluateJavascriptValue_u24lambda_u2428.markWedged("evaluateJavascript got no callback within " + (timeoutMs2 / j2) + "s");
                    throw new WebViewWedgedException("browser tab stopped responding (JS evaluation timed out after " + (timeoutMs2 / j2) + "s)");
                }
                return BrowserJSResult.INSTANCE.decode(raw);
            case 2:
                timeoutMs2 = c14551.J$0;
                BrowserUseManager browserUseManager2 = (BrowserUseManager) c14551.L$0;
                ResultKt.throwOnFailure($result);
                browserUseManager = browserUseManager2;
                objWithTimeoutOrNull = $result;
                raw = (String) objWithTimeoutOrNull;
                if (raw == null) {
                    BrowserUseManager $this$evaluateJavascriptValue_u24lambda_u2429 = browserUseManager;
                    long j3 = 1000;
                    $this$evaluateJavascriptValue_u24lambda_u2429.markWedged("evaluateJavascript got no callback within " + (timeoutMs2 / j3) + "s");
                    throw new WebViewWedgedException("browser tab stopped responding (JS evaluation timed out after " + (timeoutMs2 / j3) + "s)");
                }
                return BrowserJSResult.INSTANCE.decode(raw);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static /* synthetic */ Object evaluateJavascriptValue$default(BrowserUseManager browserUseManager, String str, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 15000;
        }
        return browserUseManager.evaluateJavascriptValue(str, j, continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserUseManager$evaluateJavascriptValue$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserUseManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager$evaluateJavascriptValue$2", f = "BrowserUseManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14562 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CompletableDeferred<String> $deferred;
        final /* synthetic */ String $js;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14562(String str, CompletableDeferred<String> completableDeferred, Continuation<? super C14562> continuation) {
            super(2, continuation);
            this.$js = str;
            this.$deferred = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserUseManager.this.new C14562(this.$js, this.$deferred, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14562) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    WebView webView = BrowserUseManager.this.getWebView();
                    String str = this.$js;
                    final CompletableDeferred<String> completableDeferred = this.$deferred;
                    webView.evaluateJavascript(str, new ValueCallback() { // from class: com.openminis.app.browser.BrowserUseManager$evaluateJavascriptValue$2$$ExternalSyntheticLambda0
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj2) {
                            BrowserUseManager.C14562.invokeSuspend$lambda$0(completableDeferred, (String) obj2);
                        }
                    });
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(CompletableDeferred $deferred, String result) {
            $deferred.complete(result == null ? AbstractJsonLexerKt.NULL : result);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object evaluateAndReturn(String js, Continuation<? super BrowserActionResult> continuation) {
        return evaluateActionScript(js, new Function1() { // from class: com.openminis.app.browser.BrowserUseManager$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BrowserUseManager.evaluateAndReturn$lambda$28(this.f$0, (JSONObject) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BrowserActionResult evaluateAndReturn$lambda$28(BrowserUseManager this$0, JSONObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new BrowserActionResult(this$0.formatJSONResult(it), false, null, null, null, null, null, null, 254, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object evaluateJSAndParse(String js, Continuation<? super BrowserActionResult> continuation) {
        return evaluateActionScript(js, new Function1() { // from class: com.openminis.app.browser.BrowserUseManager$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BrowserUseManager.evaluateJSAndParse$lambda$29(this.f$0, (JSONObject) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BrowserActionResult evaluateJSAndParse$lambda$29(BrowserUseManager this$0, JSONObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new BrowserActionResult(this$0.formatJSONResult(it), false, null, null, null, null, null, null, 254, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object evaluateActionScript(String js, Function1<? super JSONObject, BrowserActionResult> function1, Continuation<? super BrowserActionResult> continuation) throws JSONException {
        C14531 c14531;
        Object objEvaluateJavascriptValue$default;
        Function1<? super JSONObject, BrowserActionResult> function2;
        if (continuation instanceof C14531) {
            c14531 = (C14531) continuation;
            if ((c14531.label & Integer.MIN_VALUE) != 0) {
                c14531.label -= Integer.MIN_VALUE;
            } else {
                c14531 = new C14531(continuation);
            }
        } else {
            c14531 = new C14531(continuation);
        }
        C14531 c14532 = c14531;
        Object $result = c14532.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c14532.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    c14532.L$0 = function1;
                    c14532.label = 1;
                    objEvaluateJavascriptValue$default = evaluateJavascriptValue$default(this, js, 0L, c14532, 2, null);
                    if (objEvaluateJavascriptValue$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    function2 = function1;
                    break;
                    break;
                case 1:
                    function2 = (Function1) c14532.L$0;
                    ResultKt.throwOnFailure($result);
                    objEvaluateJavascriptValue$default = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String decoded = (String) objEvaluateJavascriptValue$default;
            BrowserJSResult.Outcome outcome = BrowserJSResult.INSTANCE.classify(decoded);
            if (Intrinsics.areEqual(outcome, BrowserJSResult.Outcome.NoResult.INSTANCE)) {
                return BrowserActionResult.INSTANCE.error(BrowserJSResult.NO_RESULT_ERROR);
            }
            if (outcome instanceof BrowserJSResult.Outcome.ScriptError) {
                return BrowserActionResult.INSTANCE.error(((BrowserJSResult.Outcome.ScriptError) outcome).getMessage());
            }
            if (outcome instanceof BrowserJSResult.Outcome.Json) {
                try {
                    return function2.invoke(((BrowserJSResult.Outcome.Json) outcome).getJson());
                } catch (Exception e) {
                    return BrowserActionResult.INSTANCE.error("JavaScript error: " + e.getMessage());
                }
            }
            if (outcome instanceof BrowserJSResult.Outcome.Text) {
                return new BrowserActionResult(((BrowserJSResult.Outcome.Text) outcome).getText(), false, null, null, null, null, null, null, 254, null);
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e2) {
            return BrowserActionResult.INSTANCE.error("JavaScript error: " + e2.getMessage());
        }
    }

    private final String formatJSONResult(JSONObject json) throws JSONException {
        StringBuilder $this$formatJSONResult_u24lambda_u2431 = new StringBuilder();
        int i = 0;
        String str = ">";
        String str2 = "tag";
        if (!json.optBoolean("clicked")) {
            if (json.optBoolean("typed")) {
                String sel = json.optString("selector", "?");
                int len = json.optInt("length", 0);
                $this$formatJSONResult_u24lambda_u2431.append("Typed " + len + " chars into " + sel);
            } else if (json.optBoolean("scrolled")) {
                String dir = json.optString("direction", "?");
                int amt = json.optInt("amount", 0);
                $this$formatJSONResult_u24lambda_u2431.append("Scrolled " + dir + StringUtils.SPACE + amt + "px").append('\n');
                if (json.has("scrollY")) {
                    $this$formatJSONResult_u24lambda_u2431.append("  Scroll Y: " + json.optInt("scrollY")).append('\n');
                }
                if (json.has("scrollHeight")) {
                    $this$formatJSONResult_u24lambda_u2431.append("  Page height: " + json.optInt("scrollHeight")).append('\n');
                }
                if (json.has("viewportHeight")) {
                    $this$formatJSONResult_u24lambda_u2431.append("  Viewport height: " + json.optInt("viewportHeight"));
                }
            } else if (!json.has("scrolledTo")) {
                if (json.optBoolean("hovered")) {
                    String tag = json.optString("tag", "?");
                    $this$formatJSONResult_u24lambda_u2431.append("Hovered <" + tag + ">").append('\n');
                    String text = json.optString("text", "");
                    Intrinsics.checkNotNull(text);
                    if (text.length() > 0) {
                        $this$formatJSONResult_u24lambda_u2431.append("  Text: " + StringsKt.take(text, 200));
                    }
                } else if (!json.has("text") || !json.has("length")) {
                    if (json.has("count") && json.has("elements")) {
                        int count = json.optInt("count");
                        JSONArray elements = json.optJSONArray("elements");
                        int shown = json.optInt("shown", elements != null ? elements.length() : 0);
                        $this$formatJSONResult_u24lambda_u2431.append("Found " + count + " element(s) (showing " + shown + "):").append('\n');
                        if (elements != null) {
                            int i2 = 0;
                            int length = elements.length();
                            while (i2 < length) {
                                JSONObject el = elements.getJSONObject(i2);
                                int idx = el.optInt("index");
                                int i3 = i;
                                String tag2 = el.optString(str2, "?");
                                int count2 = count;
                                String strOptString = el.optString("text", "");
                                JSONArray elements2 = elements;
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                String text2 = StringsKt.take(strOptString, 80);
                                StringBuilder $this$formatJSONResult_u24lambda_u2431_u24lambda_u2430 = new StringBuilder();
                                int shown2 = shown;
                                String str3 = str2;
                                $this$formatJSONResult_u24lambda_u2431_u24lambda_u2430.append("  [" + idx + "] <" + tag2 + str);
                                String id = el.optString("id", "");
                                Intrinsics.checkNotNull(id);
                                if (id.length() > 0) {
                                    $this$formatJSONResult_u24lambda_u2431_u24lambda_u2430.append(" #" + id);
                                }
                                if (text2.length() > 0) {
                                    $this$formatJSONResult_u24lambda_u2431_u24lambda_u2430.append(" \"" + text2 + "\"");
                                }
                                String href = el.optString("href", "");
                                Intrinsics.checkNotNull(href);
                                if (href.length() > 0) {
                                    $this$formatJSONResult_u24lambda_u2431_u24lambda_u2430.append(" -> " + href);
                                }
                                String line = $this$formatJSONResult_u24lambda_u2431_u24lambda_u2430.toString();
                                $this$formatJSONResult_u24lambda_u2431.append(line).append('\n');
                                i2++;
                                i = i3;
                                count = count2;
                                elements = elements2;
                                shown = shown2;
                                str2 = str3;
                                str = str;
                            }
                        }
                    } else {
                        Iterator<String> itKeys = json.keys();
                        while (itKeys.hasNext()) {
                            String key = itKeys.next();
                            $this$formatJSONResult_u24lambda_u2431.append("  " + key + ": " + json.opt(key)).append('\n');
                        }
                    }
                } else {
                    String title = json.optString(ChatSearchUnits.TITLE, "");
                    Intrinsics.checkNotNull(title);
                    if (title.length() > 0) {
                        $this$formatJSONResult_u24lambda_u2431.append("Title: " + title).append('\n');
                    }
                    String text3 = json.optString("text", "");
                    int len2 = json.optInt("length", text3.length());
                    $this$formatJSONResult_u24lambda_u2431.append("Text (" + len2 + " chars):").append('\n');
                    Intrinsics.checkNotNull(text3);
                    $this$formatJSONResult_u24lambda_u2431.append(StringsKt.take(text3, 10000));
                }
            } else {
                String sel2 = json.optString("scrolledTo");
                String tag3 = json.optString("tag", "?");
                $this$formatJSONResult_u24lambda_u2431.append("Scrolled to <" + tag3 + "> (" + sel2 + ")");
            }
        } else {
            String tag4 = json.optString("tag", "?");
            $this$formatJSONResult_u24lambda_u2431.append("Clicked <" + tag4 + ">").append('\n');
            if (json.has("x") && json.has("y")) {
                $this$formatJSONResult_u24lambda_u2431.append("  Position: (" + json.optInt("x") + ReadableCore.listSeparatorKey + json.optInt("y") + ")").append('\n');
            }
            String text4 = json.optString("text", "");
            Intrinsics.checkNotNull(text4);
            if (text4.length() > 0) {
                $this$formatJSONResult_u24lambda_u2431.append("  Text: " + StringsKt.take(text4, 200));
            }
        }
        return StringsKt.trimEnd((CharSequence) $this$formatJSONResult_u24lambda_u2431.toString()).toString();
    }

    private final String formatBackboneResult(JSONObject json) throws JSONException {
        StringBuilder $this$formatBackboneResult_u24lambda_u2432 = new StringBuilder();
        int nodeCount = json.optInt("nodeCount");
        int depth = json.optInt("depth");
        int merged = json.optInt("merged");
        $this$formatBackboneResult_u24lambda_u2432.append("Page backbone: " + nodeCount + " nodes, depth " + depth + ReadableCore.listSeparatorKey + merged + " merged").append('\n');
        JSONArray backbone = json.optJSONArray("backbone");
        if (backbone != null) {
            int length = backbone.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = backbone.getJSONObject(i);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                formatBackboneNode(jSONObject, 0, $this$formatBackboneResult_u24lambda_u2432);
            }
        }
        return StringsKt.trimEnd((CharSequence) $this$formatBackboneResult_u24lambda_u2432.toString()).toString();
    }

    private final void formatBackboneNode(JSONObject node, int indent, StringBuilder sb) throws JSONException {
        int i = indent;
        String pad = StringsKt.repeat("  ", i);
        String tag = node.optString("tag", "?");
        String sel = node.optString("sel", "");
        String rect = node.optString("rect", "");
        StringBuilder $this$formatBackboneNode_u24lambda_u2433 = new StringBuilder();
        $this$formatBackboneNode_u24lambda_u2433.append(pad + "<" + tag + ">");
        String id = node.optString("id", "");
        Intrinsics.checkNotNull(id);
        if (id.length() > 0) {
            $this$formatBackboneNode_u24lambda_u2433.append(" #" + id);
        }
        String cls = node.optString("cls", "");
        Intrinsics.checkNotNull(cls);
        if (cls.length() > 0) {
            $this$formatBackboneNode_u24lambda_u2433.append(" ." + StringsKt.replace$default(cls, StringUtils.SPACE, ".", false, 4, (Object) null));
        }
        String role = node.optString(InterfacesKt.DESCRIBED_ROLE, "");
        Intrinsics.checkNotNull(role);
        if (role.length() > 0) {
            $this$formatBackboneNode_u24lambda_u2433.append(" [" + role + "]");
        }
        $this$formatBackboneNode_u24lambda_u2433.append(" | " + sel + " | " + rect);
        String header = $this$formatBackboneNode_u24lambda_u2433.toString();
        sb.append(header).append('\n');
        String text = node.optString("text", "");
        Intrinsics.checkNotNull(text);
        if (text.length() > 0) {
            sb.append(pad + "  \"" + text + "\"").append('\n');
        }
        String href = node.optString("href", "");
        Intrinsics.checkNotNull(href);
        if (href.length() > 0) {
            sb.append(pad + "  -> " + href).append('\n');
        }
        String img = node.optString("img", "");
        Intrinsics.checkNotNull(img);
        if (img.length() > 0) {
            sb.append(pad + "  img: " + img).append('\n');
        }
        String input = node.optString("input", "");
        Intrinsics.checkNotNull(input);
        if (input.length() > 0) {
            sb.append(pad + "  input: " + input).append('\n');
        }
        JSONArray children = node.optJSONArray("children");
        if (children != null) {
            int i2 = 0;
            int length = children.length();
            while (i2 < length) {
                JSONObject jSONObject = children.getJSONObject(i2);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                formatBackboneNode(jSONObject, i + 1, sb);
                i2++;
                i = indent;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:56:0x00cf A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f9 A[ORIG_RETURN, RETURN] */
    private final String extensionForMimeType(String mime) {
        String lower;
        String lowerCase = mime.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) lowerCase, new String[]{";"}, false, 0, 6, (Object) null));
        if (str == null || (lower = StringsKt.trim((CharSequence) str).toString()) == null) {
            lower = "";
        }
        switch (lower) {
            case "image/jpeg":
                return "jpg";
            case "image/webp":
                return "webp";
            case "application/pdf":
                return "pdf";
            case "application/xml":
                return "xml";
            case "application/zip":
                return ArchiveStreamFactory.ZIP;
            case "text/html":
                return "html";
            case "text/css":
                return "css";
            case "text/csv":
                return "csv";
            case "text/xml":
                return "xml";
            case "image/gif":
                return "gif";
            case "image/png":
                return "png";
            case "image/svg+xml":
                return "svg";
            case "application/gzip":
                return CompressorStreamFactory.GZIP;
            case "application/json":
                return "json";
            case "text/plain":
                return "txt";
            default:
                return "bin";
        }
    }

    private final String formatBytes(int bytes) {
        if (bytes < 1024) {
            return bytes + " B";
        }
        if (bytes >= 1048576) {
            String str = String.format("%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1048576.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String str2 = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    private final BrowserActionResult getCookies(List<String> keywords, boolean fuzzy) {
        Object objM13175constructorimpl;
        List<Pair> filtered;
        Iterable $this$filter$iv;
        boolean z;
        boolean z2;
        boolean zEquals;
        Pair pair;
        String it = this._currentURL.getValue();
        int i = 0;
        if (!(it.length() > 0)) {
            it = null;
        }
        String url = it;
        if (url == null) {
            return BrowserActionResult.INSTANCE.error("get_cookies: no page is loaded (navigate first)");
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            BrowserUseManager browserUseManager = this;
            objM13175constructorimpl = Result.m13175constructorimpl(CookieManager.getInstance());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        CookieManager cookieMgr = (CookieManager) objM13175constructorimpl;
        if (cookieMgr == null) {
            return BrowserActionResult.INSTANCE.error("get_cookies: CookieManager unavailable");
        }
        String raw = cookieMgr.getCookie(url);
        if (raw == null) {
            raw = "";
        }
        if (raw.length() == 0) {
            return new BrowserActionResult("No cookies set for " + url, false, null, null, null, null, null, null, 254, null);
        }
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) raw, new String[]{";"}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(StringsKt.trim((CharSequence) item$iv$iv).toString());
        }
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : (List) destination$iv$iv) {
            if (((String) element$iv$iv).length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$mapNotNull$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String it2 = (String) element$iv$iv$iv;
            int eq = StringsKt.indexOf$default((CharSequence) it2, '=', 0, false, 6, (Object) null);
            CookieManager cookieMgr2 = cookieMgr;
            if (eq <= 0) {
                pair = null;
            } else {
                String strSubstring = it2.substring(i, eq);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String string = StringsKt.trim((CharSequence) strSubstring).toString();
                String strSubstring2 = it2.substring(eq + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                pair = TuplesKt.to(string, StringsKt.trim((CharSequence) strSubstring2).toString());
            }
            if (pair != null) {
                destination$iv$iv3.add(pair);
            }
            i = 0;
            cookieMgr = cookieMgr2;
        }
        List pairs = (List) destination$iv$iv3;
        List<String> list = keywords;
        if (list == null || list.isEmpty()) {
            filtered = pairs;
        } else {
            List $this$filter$iv2 = pairs;
            int $i$f$filter = 0;
            Collection destination$iv$iv4 = new ArrayList();
            Iterable $this$filterTo$iv$iv = $this$filter$iv2;
            for (Object element$iv$iv2 : $this$filterTo$iv$iv) {
                String name = (String) ((Pair) element$iv$iv2).component1();
                List<String> $this$any$iv = keywords;
                if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                    $this$filter$iv = $this$filter$iv2;
                    $i$f$filter = $i$f$filter;
                    raw = raw;
                    $this$filterTo$iv$iv = $this$filterTo$iv$iv;
                    z = false;
                } else {
                    Iterator it3 = $this$any$iv.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            $this$filter$iv = $this$filter$iv2;
                            $i$f$filter = $i$f$filter;
                            raw = raw;
                            $this$filterTo$iv$iv = $this$filterTo$iv$iv;
                            z = false;
                            break;
                        }
                        Object element$iv = it3.next();
                        $this$filter$iv = $this$filter$iv2;
                        String kw = (String) element$iv;
                        if (fuzzy) {
                            z2 = true;
                            zEquals = StringsKt.contains((CharSequence) name, (CharSequence) kw, true);
                        } else {
                            z2 = true;
                            zEquals = StringsKt.equals(name, kw, true);
                        }
                        if (zEquals) {
                            z = z2;
                            break;
                        }
                        $this$filter$iv2 = $this$filter$iv;
                        $i$f$filter = $i$f$filter;
                        raw = raw;
                        $this$filterTo$iv$iv = $this$filterTo$iv$iv;
                    }
                }
                if (z) {
                    destination$iv$iv4.add(element$iv$iv2);
                }
                $this$filter$iv2 = $this$filter$iv;
                $i$f$filter = $i$f$filter;
                raw = raw;
                $this$filterTo$iv$iv = $this$filterTo$iv$iv;
            }
            filtered = (List) destination$iv$iv4;
        }
        StringBuilder $this$getCookies_u24lambda_u2441 = new StringBuilder();
        $this$getCookies_u24lambda_u2441.append("Cookies for " + url + " (" + filtered.size() + " of " + pairs.size() + "):").append('\n');
        for (Pair pair2 : filtered) {
            String name2 = (String) pair2.component1();
            String value = (String) pair2.component2();
            String preview = value.length() > 80 ? StringsKt.take(value, 77) + ToolTextTail.ELLIPSIS : value;
            $this$getCookies_u24lambda_u2441.append("  " + name2 + " = " + preview).append('\n');
        }
        String text = StringsKt.trimEnd((CharSequence) $this$getCookies_u24lambda_u2441.toString()).toString();
        return new BrowserActionResult(text, false, null, null, null, null, null, null, 254, null);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x022d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0100  */
    /* JADX WARN: Code duplicated, block: B:69:0x013f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0167  */
    private final BrowserActionResult setCookies(List<? extends Map<String, ? extends Object>> cookies) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        String value = this._currentURL.getValue();
        String it = value;
        int i = 0;
        int i2 = 1;
        Boolean bool = true;
        if (!(it.length() > 0)) {
            value = null;
        }
        String url = value;
        if (url == null) {
            return BrowserActionResult.INSTANCE.error("set_cookies: no page is loaded (navigate first)");
        }
        if (cookies == null) {
            return BrowserActionResult.INSTANCE.error("set_cookies: 'cookies' must be a JSON array of cookie objects (e.g. [{\"name\":\"foo\",\"value\":\"bar\"}]). It was missing or could not be parsed — if you passed it as a string, ensure it is valid JSON; from the CLI prefer --cookies-file <path> to avoid shell escaping.");
        }
        if (cookies.isEmpty()) {
            return BrowserActionResult.INSTANCE.error("set_cookies: 'cookies' array is empty — provide at least one {name, value} object.");
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            BrowserUseManager browserUseManager = this;
            objM13175constructorimpl = Result.m13175constructorimpl(CookieManager.getInstance());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        CookieManager cookieMgr = (CookieManager) objM13175constructorimpl;
        if (cookieMgr == null) {
            return BrowserActionResult.INSTANCE.error("set_cookies: CookieManager unavailable");
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            BrowserUseManager browserUseManager2 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl(new URI(url).getHost());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = null;
        }
        String defaultDomain = (String) objM13175constructorimpl2;
        if (defaultDomain == null) {
            defaultDomain = "";
        }
        SimpleDateFormat httpDateFmt = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        httpDateFmt.setTimeZone(TimeZone.getTimeZone(TimeZones.GMT_ID));
        List setNames = new ArrayList();
        LinkedHashSet domainsTouched = new LinkedHashSet();
        List failures = new ArrayList();
        Iterator<? extends Map<String, ? extends Object>> it2 = cookies.iterator();
        while (it2.hasNext()) {
            Map<String, ? extends Object> next = it2.next();
            String[] strArr = new String[i2];
            strArr[i] = HintConstants.AUTOFILL_HINT_NAME;
            String name = cookieString(next, strArr);
            if (name == null) {
                name = null;
            } else {
                if ((name.length() > 0 ? i2 : i) == 0) {
                    name = null;
                }
            }
            String[] strArr2 = new String[i2];
            strArr2[i] = "value";
            String value2 = cookieString(next, strArr2);
            if (name == null || value2 == null) {
                List failures2 = failures;
                failures2.add("(missing name/value)");
                failures = failures2;
                i = i;
                defaultDomain = defaultDomain;
                it2 = it2;
                bool = bool;
                i2 = 1;
            } else {
                String[] strArr3 = new String[i2];
                strArr3[i] = "domain";
                String domain = cookieString(next, strArr3);
                if (domain == null) {
                    domain = defaultDomain;
                } else {
                    if ((domain.length() > 0 ? i2 : i) == 0) {
                        domain = null;
                    }
                    if (domain == null) {
                        domain = defaultDomain;
                    }
                }
                String defaultDomain2 = defaultDomain;
                String[] strArr4 = new String[i2];
                strArr4[i] = "path";
                String path = cookieString(next, strArr4);
                if (path == null) {
                    path = "/";
                } else {
                    if ((path.length() > 0 ? i2 : i) == 0) {
                        path = null;
                    }
                    if (path == null) {
                        path = "/";
                    }
                }
                StringBuilder sb = new StringBuilder();
                Iterator<? extends Map<String, ? extends Object>> it3 = it2;
                sb.append(name).append('=').append(value2);
                if (domain.length() > 0) {
                    sb.append("; Domain=").append(domain);
                }
                sb.append("; Path=").append(path);
                if (Intrinsics.areEqual(cookieBool(next, "secure"), bool)) {
                    sb.append("; Secure");
                }
                if (Intrinsics.areEqual(cookieBool(next, "http_only", "httpOnly"), bool)) {
                    sb.append("; HttpOnly");
                }
                Double dCookieNumber = cookieNumber(next, "expires", "expirationDate");
                if (dCookieNumber != null) {
                    double it4 = dCookieNumber.doubleValue();
                    if (!(it4 > 0.0d)) {
                        dCookieNumber = null;
                    }
                    if (dCookieNumber != null) {
                        double expires = dCookieNumber.doubleValue();
                        Date date = new Date(((long) expires) * 1000);
                        sb.append("; Expires=").append(httpDateFmt.format(date));
                    }
                }
                cookieString(next, "sameSite", "same_site");
                cookieMgr.setCookie(url, sb.toString());
                setNames.add(name);
                domainsTouched.add(domain);
                i = 0;
                defaultDomain = defaultDomain2;
                it2 = it3;
                bool = bool;
                failures = failures;
                i2 = 1;
            }
        }
        List failures3 = failures;
        cookieMgr.flush();
        if (setNames.isEmpty()) {
            return BrowserActionResult.INSTANCE.error("set_cookies: no cookies were set (every entry was invalid: " + CollectionsKt.joinToString$default(failures3, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null) + ")");
        }
        String domainLabel = domainsTouched.size() == 1 ? (String) CollectionsKt.first(domainsTouched) : CollectionsKt.joinToString$default(domainsTouched, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null);
        String text = "Set " + setNames.size() + " cookie(s) for " + domainLabel + ": " + CollectionsKt.joinToString$default(setNames, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null);
        if (!failures3.isEmpty()) {
            text = text + "\nSkipped " + failures3.size() + " invalid entry(ies): " + CollectionsKt.joinToString$default(failures3, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null);
        }
        return new BrowserActionResult(text, false, null, null, null, null, null, null, 254, null);
    }

    private final Object cookieValue(Map<String, ? extends Object> raw, String... aliases) {
        for (String key : aliases) {
            Object it = raw.get(key);
            if (it != null) {
                return it;
            }
        }
        Collection destination$iv$iv = new ArrayList(aliases.length);
        for (String str : aliases) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            destination$iv$iv.add(lowerCase);
        }
        Set lowered = CollectionsKt.toSet((List) destination$iv$iv);
        for (Map.Entry<String, ? extends Object> entry : raw.entrySet()) {
            String k = entry.getKey();
            Object v = entry.getValue();
            String lowerCase2 = k.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (lowered.contains(lowerCase2) && v != null) {
                return v;
            }
        }
        return null;
    }

    private final String cookieString(Map<String, ? extends Object> raw, String... aliases) {
        Object v = cookieValue(raw, (String[]) Arrays.copyOf(aliases, aliases.length));
        if (v instanceof String) {
            return (String) v;
        }
        if (v instanceof Number) {
            return ((Number) v).toString();
        }
        return null;
    }

    private final Boolean cookieBool(Map<String, ? extends Object> raw, String... aliases) {
        Object v = cookieValue(raw, (String[]) Arrays.copyOf(aliases, aliases.length));
        if (v instanceof Boolean) {
            return (Boolean) v;
        }
        if (v instanceof Number) {
            return Boolean.valueOf(((Number) v).intValue() != 0);
        }
        if (!(v instanceof String)) {
            return null;
        }
        Set of = SetsKt.setOf((Object[]) new String[]{"true", "1", BooleanUtils.YES});
        String lowerCase = ((String) v).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return Boolean.valueOf(of.contains(lowerCase));
    }

    private final Double cookieNumber(Map<String, ? extends Object> raw, String... aliases) {
        Object v = cookieValue(raw, (String[]) Arrays.copyOf(aliases, aliases.length));
        if (v instanceof Number) {
            return Double.valueOf(((Number) v).doubleValue());
        }
        if (v instanceof String) {
            return StringsKt.toDoubleOrNull((String) v);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:58:0x026d  */
    /* JADX WARN: Code duplicated, block: B:60:0x029a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x029b  */
    /* JADX WARN: Code duplicated, block: B:64:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:71:0x02c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x02db A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x02dc -> B:56:0x0263). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object waitForDomStable(java.lang.Integer r48, kotlin.coroutines.Continuation<? super com.openminis.app.browser.BrowserActionResult> r49) {
        /*
            Method dump skipped, instruction units count: 892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.browser.BrowserUseManager.waitForDomStable(java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:34:0x0131 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0132  */
    /* JADX WARN: Code duplicated, block: B:39:0x014f A[Catch: Exception -> 0x0165, TryCatch #0 {Exception -> 0x0165, blocks: (B:37:0x0142, B:39:0x014f, B:41:0x015f), top: B:94:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x015f A[Catch: Exception -> 0x0165, TRY_LEAVE, TryCatch #0 {Exception -> 0x0165, blocks: (B:37:0x0142, B:39:0x014f, B:41:0x015f), top: B:94:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x018c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x018d  */
    /* JADX WARN: Code duplicated, block: B:50:0x01b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:98:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x01b2 -> B:52:0x01ba). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object scrollAndCollect(java.lang.Integer r28, java.lang.String r29, java.util.List<java.lang.String> r30, kotlin.coroutines.Continuation<? super com.openminis.app.browser.BrowserActionResult> r31) {
        /*
            Method dump skipped, instruction units count: 868
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.browser.BrowserUseManager.scrollAndCollect(java.lang.Integer, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
