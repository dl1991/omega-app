package com.openminis.app.browser;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Message;
import android.text.format.Formatter;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import android.webkit.WebView;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.protobuf.DescriptorProtos;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.cap.web.WebOwner;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.R;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.data.session.SessionStorage;
import com.openminis.app.ui.chat.ToolTextTail;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrowserTabPool.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 é\u00012\u00020\u0001:\né\u0001ê\u0001ë\u0001ì\u0001í\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\u0012\u00104\u001a\u00020\u001d2\b\u00105\u001a\u0004\u0018\u00010\u0010H\u0002J\u000e\u00106\u001a\b\u0012\u0004\u0012\u00020\u001007H\u0002J\u0012\u00108\u001a\u00020\u000b2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0010J\u001f\u0010:\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020\u000b2\b\u00105\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0002\b<J\u001b\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00132\u0006\u00105\u001a\u00020\u0010H\u0000¢\u0006\u0002\b>J\u0018\u0010?\u001a\u00020@2\u0006\u0010;\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u0010H\u0002J\u0019\u0010A\u001a\u0004\u0018\u00010\u000b2\b\u00105\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0002\u0010BJ\u0016\u0010C\u001a\u00020D2\u0006\u00105\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010EJ\u000e\u0010\\\u001a\u00020D2\u0006\u0010]\u001a\u00020\u000bJ\u000e\u0010^\u001a\u00020D2\u0006\u0010.\u001a\u00020\u0010J\u0018\u0010q\u001a\u00020X2\u0006\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020XH\u0002J$\u0010u\u001a\u00020D2\u0006\u0010\u000e\u001a\u00020X2\u0012\u0010v\u001a\u000e\u0012\u0004\u0012\u00020d\u0012\u0004\u0012\u00020d0kH\u0002J(\u0010w\u001a\u00020D2\u0006\u0010\u000e\u001a\u00020X2\u0006\u0010x\u001a\u00020\u00102\u0006\u0010y\u001a\u00020X2\u0006\u0010z\u001a\u00020XH\u0002J6\u0010{\u001a\u00020D2\u0006\u0010\u000e\u001a\u00020X2\u0006\u0010|\u001a\u00020}2\n\b\u0002\u0010~\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u007f\u001a\u0004\u0018\u00010XH\u0002¢\u0006\u0003\u0010\u0080\u0001J\u000f\u0010\u0081\u0001\u001a\u00020D2\u0006\u0010\u000e\u001a\u00020XJ\u0016\u0010\u0082\u0001\u001a\u00020\u000b2\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020d0\u0013J\u0007\u0010\u0084\u0001\u001a\u00020DJ\u0007\u0010\u0085\u0001\u001a\u00020DJ\u000b\u0010\u0086\u0001\u001a\u0004\u0018\u00010sH\u0002J\u001a\u0010\u0087\u0001\u001a\u00020s2\u0007\u0010\u0088\u0001\u001a\u00020s2\u0006\u0010x\u001a\u00020\u0010H\u0002JB\u0010\u0089\u0001\u001a\u00020D2\u0007\u0010\u008a\u0001\u001a\u00020\u00102\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u008e\u0001\u001a\u00020XH\u0000¢\u0006\u0003\b\u008f\u0001J-\u0010\u0090\u0001\u001a\u00020D2\b\u0010\u0091\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u0093\u0001\u001a\u00020\u00102\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0003\b\u0094\u0001J\u0019\u0010\u0095\u0001\u001a\u00020D2\u0006\u0010\u000e\u001a\u00020X2\u0006\u0010r\u001a\u00020sH\u0002J\u0012\u0010\u0096\u0001\u001a\u00020D2\u0007\u0010\u0097\u0001\u001a\u00020 H\u0002J1\u0010\u0098\u0001\u001a\u00020@2\b\u0010\u0099\u0001\u001a\u00030\u009a\u00012\t\b\u0002\u0010\u009b\u0001\u001a\u00020\u001d2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0003\u0010\u009c\u0001J\"\u0010\u009d\u0001\u001a\u00020@2\u0006\u0010;\u001a\u00020\u000b2\b\u0010\u0099\u0001\u001a\u00030\u009a\u0001H\u0082@¢\u0006\u0003\u0010\u009e\u0001J<\u0010\u009f\u0001\u001a\u00020@2\b\u0010\u0099\u0001\u001a\u00030\u009a\u00012\u0007\u0010 \u0001\u001a\u00020\u001d2\u000b\b\u0002\u0010¡\u0001\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0010H\u0082@¢\u0006\u0003\u0010¢\u0001J\u001d\u0010£\u0001\u001a\u00020\u00102\t\u0010¤\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010¥\u0001\u001a\u00020\u0010H\u0002J\u001b\u0010¦\u0001\u001a\u00020@2\u0007\u0010§\u0001\u001a\u00020@2\u0007\u0010¨\u0001\u001a\u00020\u000bH\u0002J\u0012\u0010©\u0001\u001a\u00020D2\u0007\u0010ª\u0001\u001a\u00020\u0014H\u0002J+\u0010«\u0001\u001a\u0004\u0018\u00010\u00142\u000b\b\u0002\u0010¬\u0001\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0010H\u0082@¢\u0006\u0003\u0010\u00ad\u0001J\u001c\u0010®\u0001\u001a\u0004\u0018\u00010\u000b2\t\u0010¬\u0001\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0003\u0010¯\u0001J3\u0010°\u0001\u001a\u0004\u0018\u00010\u00142\r\u0010\u0015\u001a\t\u0012\u0004\u0012\u00020\u00140±\u00012\u000b\b\u0002\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0010H\u0002J'\u0010²\u0001\u001a\u00020@2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0010H\u0082@¢\u0006\u0003\u0010³\u0001J(\u0010´\u0001\u001a\u0004\u0018\u00010\u000b2\b\u0010;\u001a\u0004\u0018\u00010\u000b2\b\u00105\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u001a\u0010·\u0001\u001a\u00020@2\b\u0010;\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0003\u0010¸\u0001J\u0015\u0010¹\u0001\u001a\u00020@2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0010H\u0002J\u0013\u0010º\u0001\u001a\u00020D2\b\u0010»\u0001\u001a\u00030¼\u0001H\u0002J\u0012\u0010½\u0001\u001a\u00020D2\u0007\u0010\u0097\u0001\u001a\u00020 H\u0002J\u000f\u0010¾\u0001\u001a\u00020D2\u0006\u0010\u000e\u001a\u00020\u000bJ\u0012\u0010¿\u0001\u001a\u0004\u0018\u00010\u0014H\u0086@¢\u0006\u0003\u0010À\u0001J\u0018\u0010Á\u0001\u001a\u00020D2\u0006\u0010;\u001a\u00020\u000bH\u0086@¢\u0006\u0003\u0010Â\u0001J\u0012\u0010Ã\u0001\u001a\u0004\u0018\u00010\u00142\u0007\u0010\u008a\u0001\u001a\u00020\u0010J\u0012\u0010Ä\u0001\u001a\u00020\u00102\u0007\u0010Å\u0001\u001a\u00020\u0010H\u0002J\u0007\u0010Æ\u0001\u001a\u00020\u0014J\t\u0010Ç\u0001\u001a\u00020DH\u0002J\u001d\u0010È\u0001\u001a\u00020D2\u0007\u0010É\u0001\u001a\u00020$2\u000b\b\u0002\u0010Ê\u0001\u001a\u0004\u0018\u00010\u0010J\u0007\u0010Ë\u0001\u001a\u00020DJ\u0007\u0010Ì\u0001\u001a\u00020DJ\u0007\u0010Í\u0001\u001a\u00020DJ\u0013\u0010Ð\u0001\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\u0012\u0010Ñ\u0001\u001a\u00020D2\u0007\u0010ª\u0001\u001a\u00020\u0014H\u0002J \u0010Ò\u0001\u001a\u00020D2\u0006\u0010\u000e\u001a\u00020\u000b2\r\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J\u0010\u0010Ô\u0001\u001a\t\u0012\u0005\u0012\u00030Õ\u00010\u0013H\u0016J\u0011\u0010Ö\u0001\u001a\u00020D2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0011\u0010×\u0001\u001a\u00020D2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\t\u0010Ø\u0001\u001a\u00020\u000bH\u0016J\u0014\u0010Ù\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0Ú\u0001J\u0018\u0010Û\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010Ú\u0001H\u0002J\u0007\u0010Ü\u0001\u001a\u00020\u001dJ\"\u0010Ý\u0001\u001a\u00020D2\u0007\u0010Þ\u0001\u001a\u00020\u000b2\u0007\u0010ß\u0001\u001a\u00020\u000bH\u0086@¢\u0006\u0003\u0010à\u0001J\"\u0010á\u0001\u001a\u00020D2\u0007\u0010Þ\u0001\u001a\u00020\u000b2\u0007\u0010ß\u0001\u001a\u00020\u000bH\u0086@¢\u0006\u0003\u0010à\u0001J\u0010\u0010â\u0001\u001a\u00020DH\u0086@¢\u0006\u0003\u0010À\u0001J\u0010\u0010ã\u0001\u001a\u00020DH\u0082@¢\u0006\u0003\u0010À\u0001J\u001a\u0010ä\u0001\u001a\u00020@2\b\u0010\u0099\u0001\u001a\u00030\u009a\u0001H\u0082@¢\u0006\u0003\u0010å\u0001J\t\u0010æ\u0001\u001a\u00020DH\u0002J\t\u0010ç\u0001\u001a\u00020DH\u0002J\t\u0010è\u0001\u001a\u00020DH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001eR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0016¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R$\u0010(\u001a\u00020$2\u0006\u0010'\u001a\u00020$8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0010\u0010-\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001000X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001000X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b00X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010F\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\b\n\u0000\u001a\u0004\bH\u0010\u0018R\u0014\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0018R\u0014\u0010L\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\b\n\u0000\u001a\u0004\bN\u0010\u0018R\u0014\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u0018R\u000e\u0010R\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020TX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010U\u001a\u0004\u0018\u00010VX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020XX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010Y\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0016\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010`0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010`0\u0016¢\u0006\b\n\u0000\u001a\u0004\bb\u0010\u0018R\u001a\u0010c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020d0\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020d0\u00130\u0016¢\u0006\b\n\u0000\u001a\u0004\bf\u0010\u0018R\u001a\u0010g\u001a\u000e\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020V0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020iX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010j\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020D\u0018\u00010kX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u000e\u0010p\u001a\u00020TX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010Î\u0001\u001a\t\u0012\u0004\u0012\u00020\u000b0Ï\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006î\u0001"}, d2 = {"Lcom/openminis/app/browser/BrowserTabPool;", "Lcom/openminis/app/browser/BrowserTabPoolRegistry$RegistryPool;", "context", "Landroid/content/Context;", "mika", "Lcom/openminis/app/browser/MikaBrowserAdapter;", "<init>", "(Landroid/content/Context;Lcom/openminis/app/browser/MikaBrowserAdapter;)V", "mikaEngine", "tabLocks", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/coroutines/sync/Mutex;", "lockForTab", "id", "rebuildNotices", "", "_tabs", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/browser/BrowserTabPool$Tab;", "tabs", "Lkotlinx/coroutines/flow/StateFlow;", "getTabs", "()Lkotlinx/coroutines/flow/StateFlow;", "_selectedTabId", "selectedTabId", "getSelectedTabId", "isAgentBusy", "", "()Z", "activeManager", "Lcom/openminis/app/browser/BrowserUseManager;", "getActiveManager", "()Lcom/openminis/app/browser/BrowserUseManager;", "_userAgentProfile", "Lcom/openminis/app/browser/UserAgentProfile;", "currentUserAgentProfile", "getCurrentUserAgentProfile", "value", "userAgentProfile", "getUserAgentProfile", "()Lcom/openminis/app/browser/UserAgentProfile;", "setUserAgentProfile", "(Lcom/openminis/app/browser/UserAgentProfile;)V", "customUserAgentString", "sessionId", "savedURLs", "", "tabOwner", "lastTabByOwner", "agentTabQuota", "isPrivileged", "owner", "agentOwners", "", "effectiveMaxTabs", "requestingOwner", "mayUse", "tabId", "mayUse$app_githubDebug", "tabIdsOwnedBy", "tabIdsOwnedBy$app_githubDebug", "notYourTabError", "Lcom/openminis/app/browser/BrowserActionResult;", "preferredTab", "(Ljava/lang/String;)Ljava/lang/Integer;", "releaseTabs", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "_customViewportWidth", "customViewportWidth", "getCustomViewportWidth", "_customViewportHeight", "customViewportHeight", "getCustomViewportHeight", "_sessionViewportWidth", "sessionViewportWidth", "getSessionViewportWidth", "_sessionViewportHeight", "sessionViewportHeight", "getSessionViewportHeight", "nextTabId", "evictionScope", "Lkotlinx/coroutines/CoroutineScope;", "evictionJob", "Lkotlinx/coroutines/Job;", "idleTimeoutMs", "", "idleTimeoutMinutes", "getIdleTimeoutMinutes", "()I", "setIdleTimeoutMinutes", "minutes", "setSession", "_activeDownload", "Lcom/openminis/app/browser/BrowserTabPool$DownloadUiState;", "activeDownload", "getActiveDownload", "_downloads", "Lcom/openminis/app/browser/BrowserTabPool$DownloadEntry;", "downloads", "getDownloads", "downloadJobs", "nextDownloadId", "Ljava/util/concurrent/atomic/AtomicLong;", "onDownloadEvent", "Lkotlin/Function1;", "getOnDownloadEvent", "()Lkotlin/jvm/functions/Function1;", "setOnDownloadEvent", "(Lkotlin/jvm/functions/Function1;)V", "downloadScope", "registerDownload", "dest", "Ljava/io/File;", "totalBytes", "updateDownloadEntry", "transform", "updateDownloadProgress", HintConstants.AUTOFILL_HINT_NAME, "copied", "total", "settleDownload", "state", "Lcom/openminis/app/browser/BrowserTabPool$DownloadState;", HelperHandoff.KEY_REASON, "bytes", "(JLcom/openminis/app/browser/BrowserTabPool$DownloadState;Ljava/lang/String;Ljava/lang/Long;)V", "cancelDownload", "downloadBadgeCount", "entries", "markDownloadsSeen", "clearFinishedDownloads", "sessionWorkspaceDir", "uniqueFile", "dir", "startUrlDownload", ImagesContract.URL, "userAgent", "contentDisposition", "mimeType", "contentLength", "startUrlDownload$app_githubDebug", "saveBlobDownload", "data", "", "filename", "saveBlobDownload$app_githubDebug", "finishDownload", "wireDownloadHandlers", "manager", "execute", "input", "Lcom/openminis/app/browser/BrowserActionInput;", "singleTab", "(Lcom/openminis/app/browser/BrowserActionInput;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeSerialized", "(ILcom/openminis/app/browser/BrowserActionInput;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runAcquiredAction", "implicitTab", "acquireTabId", "(Lcom/openminis/app/browser/BrowserActionInput;ZLjava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withRebuildNote", AppsAfterTask.KEY_NOTE, "text", "stampTabId", "result", "targetId", "armImplicitGraceRelease", "tab", "acquireTab", "requestedTabId", "(Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dropAndRebuildUnusableTabs", "(Ljava/lang/Integer;)Ljava/lang/Integer;", "createTab", "", "newTab", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveCloseTarget", "resolveCloseTarget$app_githubDebug", "(Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/Integer;", "closeTab", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listTabs", "handleNewWindow", "resultMsg", "Landroid/os/Message;", "handleCloseWindow", "selectTab", "newTabFromUI", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeTabFromUI", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectOrCreateTabForURL", "normalizeUrlForMatch", "raw", "ensureTabForUI", "syncGlobalDefaultsFromStore", "setUserAgentFromUI", Scopes.PROFILE, "customUA", "releaseAllTabsToUser", "destroyAllTabs", "evictIdleTabs", "preemptedTabIds", "", "consumePreemptNotice", "releaseTabResources", "forgetTab", "remaining", "registrySnapshot", "Lcom/openminis/app/browser/BrowserTabPoolRegistry$TabInfo;", "evictTabForRegistry", "preemptTabForRegistry", "evictAllIdleForMemoryPressure", "resolvedViewportSize", "Lkotlin/Pair;", "customViewportOverride", "hasCustomViewport", "setGlobalViewport", "width", "height", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSessionViewport", "resetSessionViewport", "applyViewportToAllTabs", "handleSetViewport", "(Lcom/openminis/app/browser/BrowserActionInput;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveState", "loadSavedState", "updateTabs", "Companion", "Tab", "DownloadUiState", "DownloadState", "DownloadEntry", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserTabPool implements BrowserTabPoolRegistry.RegistryPool {
    public static final int AGENT_TAB_QUOTA = 2;
    public static final int DEFAULT_IDLE_TIMEOUT_MINUTES = 15;
    private static final long IDLE_CHECK_INTERVAL_MS = 60000;
    private static final long IMPLICIT_TAB_GRACE_MS = 15000;
    private static final long IMPLICIT_TAB_WAIT_MS = 20000;
    private static final long IMPLICIT_TAB_WAIT_POLL_MS = 250;
    public static final int MAX_IDLE_TIMEOUT_MINUTES = 240;
    private static final int MAX_TABS = 3;
    public static final int MAX_TABS_WITH_AGENTS = 6;
    public static final int MIN_IDLE_TIMEOUT_MINUTES = 1;
    public static final String PREF_GLOBAL_VIEWPORT_HEIGHT = "browser_custom_viewport_height";
    public static final String PREF_GLOBAL_VIEWPORT_WIDTH = "browser_custom_viewport_width";
    public static final String PREF_IDLE_TIMEOUT_MINUTES = "idle_timeout_minutes";
    private static final long TAB_SERIAL_WAIT_TIMEOUT_MS = 60000;
    private static final String TAG = "BrowserTabPool";
    private final MutableStateFlow<DownloadUiState> _activeDownload;
    private final MutableStateFlow<Integer> _customViewportHeight;
    private final MutableStateFlow<Integer> _customViewportWidth;
    private final MutableStateFlow<List<DownloadEntry>> _downloads;
    private final MutableStateFlow<Integer> _selectedTabId;
    private final MutableStateFlow<Integer> _sessionViewportHeight;
    private final MutableStateFlow<Integer> _sessionViewportWidth;
    private final MutableStateFlow<List<Tab>> _tabs;
    private final MutableStateFlow<UserAgentProfile> _userAgentProfile;
    private final StateFlow<DownloadUiState> activeDownload;
    private final int agentTabQuota;
    private final Context context;
    private final StateFlow<UserAgentProfile> currentUserAgentProfile;
    private String customUserAgentString;
    private final StateFlow<Integer> customViewportHeight;
    private final StateFlow<Integer> customViewportWidth;
    private final ConcurrentHashMap<Long, Job> downloadJobs;
    private final CoroutineScope downloadScope;
    private final StateFlow<List<DownloadEntry>> downloads;
    private Job evictionJob;
    private final CoroutineScope evictionScope;
    private volatile long idleTimeoutMs;
    private final Map<String, Integer> lastTabByOwner;
    private final MikaBrowserAdapter mika;
    private final MikaBrowserAdapter mikaEngine;
    private final AtomicLong nextDownloadId;
    private int nextTabId;
    private Function1<? super String, Unit> onDownloadEvent;
    private final Set<Integer> preemptedTabIds;
    private final ConcurrentHashMap<Integer, String> rebuildNotices;
    private final Map<Integer, String> savedURLs;
    private final StateFlow<Integer> selectedTabId;
    private String sessionId;
    private final StateFlow<Integer> sessionViewportHeight;
    private final StateFlow<Integer> sessionViewportWidth;
    private final ConcurrentHashMap<Integer, Mutex> tabLocks;
    private final Map<Integer, String> tabOwner;
    private final StateFlow<List<Tab>> tabs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BrowserAction.values().length];
            try {
                iArr[BrowserAction.NEW_TAB.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[BrowserAction.CLOSE_TAB.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[BrowserAction.LIST_TABS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[BrowserAction.SET_VIEWPORT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserTabPool$execute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool", f = "BrowserTabPool.kt", i = {5, 5, 5}, l = {694, 725, 728, 732, 747, 781, 782, 786, 795, 799}, m = "execute", n = {"this", "input", "agentTarget"}, s = {"L$0", "L$1", "L$2"})
    static final class C14401 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C14401(Continuation<? super C14401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserTabPool.this.execute(null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserTabPool$executeSerialized$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool", f = "BrowserTabPool.kt", i = {0, 0, 0, 0, 1}, l = {822, 839}, m = "executeSerialized", n = {"this", "input", "mutex", "tabId", "mutex"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0"})
    static final class C14411 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C14411(Continuation<? super C14411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserTabPool.this.executeSerialized(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserTabPool$releaseTabs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool", f = "BrowserTabPool.kt", i = {0, 0, 0}, l = {315}, m = "releaseTabs", n = {"this", "owner", "mine"}, s = {"L$0", "L$1", "L$2"})
    static final class C14461 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C14461(Continuation<? super C14461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserTabPool.this.releaseTabs(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserTabPool$resetSessionViewport$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool", f = "BrowserTabPool.kt", i = {0}, l = {1870}, m = "resetSessionViewport", n = {"this"}, s = {"L$0"})
    static final class C14471 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14471(Continuation<? super C14471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserTabPool.this.resetSessionViewport(this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserTabPool$runAcquiredAction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool", f = "BrowserTabPool.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {871, 884}, m = "runAcquiredAction", n = {"this", "input", "implicitTab", "this", "input", "tab", "rebuildNote", "implicitTab"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0"})
    static final class C14481 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C14481(Continuation<? super C14481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserTabPool.this.runAcquiredAction(null, false, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserTabPool$setSessionViewport$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool", f = "BrowserTabPool.kt", i = {0}, l = {1858}, m = "setSessionViewport", n = {"this"}, s = {"L$0"})
    static final class C14491 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14491(Continuation<? super C14491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserTabPool.this.setSessionViewport(0, 0, this);
        }
    }

    public BrowserTabPool(Context context, MikaBrowserAdapter mika) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.mika = mika;
        MikaBrowserAdapter mikaBrowserAdapter = this.mika;
        if (mikaBrowserAdapter == null) {
            Object applicationContext = this.context.getApplicationContext();
            mikaBrowserAdapter = (applicationContext instanceof WebOwner ? (WebOwner) applicationContext : null) != null ? new MikaBrowserAdapter(this.context, null, null, null, 14, null) : null;
        }
        this.mikaEngine = mikaBrowserAdapter;
        this.tabLocks = new ConcurrentHashMap<>();
        this.rebuildNotices = new ConcurrentHashMap<>();
        this._tabs = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.tabs = FlowKt.asStateFlow(this._tabs);
        this._selectedTabId = StateFlowKt.MutableStateFlow(0);
        this.selectedTabId = FlowKt.asStateFlow(this._selectedTabId);
        this._userAgentProfile = StateFlowKt.MutableStateFlow(UserAgentProfile.MOBILE_CHROME);
        this.currentUserAgentProfile = FlowKt.asStateFlow(this._userAgentProfile);
        this.savedURLs = new LinkedHashMap();
        this.tabOwner = new LinkedHashMap();
        this.lastTabByOwner = new LinkedHashMap();
        this.agentTabQuota = 2;
        this._customViewportWidth = StateFlowKt.MutableStateFlow(0);
        this.customViewportWidth = FlowKt.asStateFlow(this._customViewportWidth);
        this._customViewportHeight = StateFlowKt.MutableStateFlow(0);
        this.customViewportHeight = FlowKt.asStateFlow(this._customViewportHeight);
        this._sessionViewportWidth = StateFlowKt.MutableStateFlow(0);
        this.sessionViewportWidth = FlowKt.asStateFlow(this._sessionViewportWidth);
        this._sessionViewportHeight = StateFlowKt.MutableStateFlow(0);
        this.sessionViewportHeight = FlowKt.asStateFlow(this._sessionViewportHeight);
        this.evictionScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        this.idleTimeoutMs = 900000L;
        SharedPreferences prefs = this.context.getSharedPreferences("browser_prefs", 0);
        syncGlobalDefaultsFromStore();
        int storedMinutes = prefs.getInt(PREF_IDLE_TIMEOUT_MINUTES, 15);
        this.idleTimeoutMs = ((long) RangesKt.coerceIn(storedMinutes, 1, 240)) * 60000;
        BrowserTabPoolRegistry.INSTANCE.register(this);
        this.evictionJob = INSTANCE.startEvictionLoop$app_githubDebug(this.evictionScope, new WeakReference<>(this));
        this._activeDownload = StateFlowKt.MutableStateFlow(null);
        this.activeDownload = FlowKt.asStateFlow(this._activeDownload);
        this._downloads = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.downloads = FlowKt.asStateFlow(this._downloads);
        this.downloadJobs = new ConcurrentHashMap<>();
        this.nextDownloadId = new AtomicLong(1L);
        this.downloadScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.preemptedTabIds = new LinkedHashSet();
    }

    public /* synthetic */ BrowserTabPool(Context context, MikaBrowserAdapter mikaBrowserAdapter, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : mikaBrowserAdapter);
    }

    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0000¢\u0006\u0002\b\u000bJ\"\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\b\b\u0002\u0010\u001d\u001a\u00020\u000f2\b\b\u0002\u0010\u001e\u001a\u00020\u000fR\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/openminis/app/browser/BrowserTabPool$Companion;", "", "<init>", "()V", "startEvictionLoop", "Lkotlinx/coroutines/Job;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "pool", "Ljava/lang/ref/WeakReference;", "Lcom/openminis/app/browser/BrowserTabPool;", "startEvictionLoop$app_githubDebug", "TAG", "", "MAX_TABS", "", "AGENT_TAB_QUOTA", "MAX_TABS_WITH_AGENTS", "IDLE_CHECK_INTERVAL_MS", "", "DEFAULT_IDLE_TIMEOUT_MINUTES", "PREF_IDLE_TIMEOUT_MINUTES", "MIN_IDLE_TIMEOUT_MINUTES", "MAX_IDLE_TIMEOUT_MINUTES", "PREF_GLOBAL_VIEWPORT_WIDTH", "PREF_GLOBAL_VIEWPORT_HEIGHT", "TAB_SERIAL_WAIT_TIMEOUT_MS", "middleTruncated", HintConstants.AUTOFILL_HINT_NAME, "head", "tail", "IMPLICIT_TAB_GRACE_MS", "IMPLICIT_TAB_WAIT_MS", "IMPLICIT_TAB_WAIT_POLL_MS", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Job startEvictionLoop$app_githubDebug(CoroutineScope scope, WeakReference<BrowserTabPool> pool) {
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(pool, "pool");
            return BuildersKt__Builders_commonKt.launch$default(scope, null, null, new BrowserTabPool$Companion$startEvictionLoop$1(pool, null), 3, null);
        }

        public static /* synthetic */ String middleTruncated$default(Companion companion, String str, int i, int i2, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                i = 22;
            }
            if ((i3 & 4) != 0) {
                i2 = 10;
            }
            return companion.middleTruncated(str, i, i2);
        }

        public final String middleTruncated(String name, int head, int tail) {
            Intrinsics.checkNotNullParameter(name, "name");
            if (name.length() <= head + tail + 1) {
                return name;
            }
            return StringsKt.take(name, head) + ToolTextTail.ELLIPSIS + StringsKt.takeLast(name, tail);
        }
    }

    private final Mutex lockForTab(int id) {
        Mutex mutexPutIfAbsent;
        ConcurrentMap $this$getOrPut$iv = this.tabLocks;
        Integer numValueOf = Integer.valueOf(id);
        Mutex mutexMutex$default = $this$getOrPut$iv.get(numValueOf);
        if (mutexMutex$default == null && (mutexPutIfAbsent = $this$getOrPut$iv.putIfAbsent(numValueOf, (mutexMutex$default = MutexKt.Mutex$default(false, 1, null)))) != null) {
            mutexMutex$default = mutexPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(mutexMutex$default, "getOrPut(...)");
        return mutexMutex$default;
    }

    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003JG\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010(\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020,HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006-"}, d2 = {"Lcom/openminis/app/browser/BrowserTabPool$Tab;", "", "id", "", "manager", "Lcom/openminis/app/browser/BrowserUseManager;", "inUse", "", "lastActivityDate", "Ljava/util/Date;", "needsInitialBlankPage", "inUseGraceJob", "Lkotlinx/coroutines/Job;", "<init>", "(ILcom/openminis/app/browser/BrowserUseManager;ZLjava/util/Date;ZLkotlinx/coroutines/Job;)V", "getId", "()I", "getManager", "()Lcom/openminis/app/browser/BrowserUseManager;", "getInUse", "()Z", "setInUse", "(Z)V", "getLastActivityDate", "()Ljava/util/Date;", "setLastActivityDate", "(Ljava/util/Date;)V", "getNeedsInitialBlankPage", "setNeedsInitialBlankPage", "getInUseGraceJob", "()Lkotlinx/coroutines/Job;", "setInUseGraceJob", "(Lkotlinx/coroutines/Job;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Tab {
        public static final int $stable = 8;
        private final int id;
        private boolean inUse;
        private Job inUseGraceJob;
        private Date lastActivityDate;
        private final BrowserUseManager manager;
        private boolean needsInitialBlankPage;

        public static /* synthetic */ Tab copy$default(Tab tab, int i, BrowserUseManager browserUseManager, boolean z, Date date, boolean z2, Job job, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = tab.id;
            }
            if ((i2 & 2) != 0) {
                browserUseManager = tab.manager;
            }
            BrowserUseManager browserUseManager2 = browserUseManager;
            if ((i2 & 4) != 0) {
                z = tab.inUse;
            }
            boolean z3 = z;
            if ((i2 & 8) != 0) {
                date = tab.lastActivityDate;
            }
            Date date2 = date;
            if ((i2 & 16) != 0) {
                z2 = tab.needsInitialBlankPage;
            }
            boolean z4 = z2;
            if ((i2 & 32) != 0) {
                job = tab.inUseGraceJob;
            }
            return tab.copy(i, browserUseManager2, z3, date2, z4, job);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BrowserUseManager getManager() {
            return this.manager;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getInUse() {
            return this.inUse;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Date getLastActivityDate() {
            return this.lastActivityDate;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getNeedsInitialBlankPage() {
            return this.needsInitialBlankPage;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Job getInUseGraceJob() {
            return this.inUseGraceJob;
        }

        public final Tab copy(int id, BrowserUseManager manager, boolean inUse, Date lastActivityDate, boolean needsInitialBlankPage, Job inUseGraceJob) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            Intrinsics.checkNotNullParameter(lastActivityDate, "lastActivityDate");
            return new Tab(id, manager, inUse, lastActivityDate, needsInitialBlankPage, inUseGraceJob);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tab)) {
                return false;
            }
            Tab tab = (Tab) other;
            return this.id == tab.id && Intrinsics.areEqual(this.manager, tab.manager) && this.inUse == tab.inUse && Intrinsics.areEqual(this.lastActivityDate, tab.lastActivityDate) && this.needsInitialBlankPage == tab.needsInitialBlankPage && Intrinsics.areEqual(this.inUseGraceJob, tab.inUseGraceJob);
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.id) * 31) + this.manager.hashCode()) * 31) + Boolean.hashCode(this.inUse)) * 31) + this.lastActivityDate.hashCode()) * 31) + Boolean.hashCode(this.needsInitialBlankPage)) * 31) + (this.inUseGraceJob == null ? 0 : this.inUseGraceJob.hashCode());
        }

        public String toString() {
            return "Tab(id=" + this.id + ", manager=" + this.manager + ", inUse=" + this.inUse + ", lastActivityDate=" + this.lastActivityDate + ", needsInitialBlankPage=" + this.needsInitialBlankPage + ", inUseGraceJob=" + this.inUseGraceJob + ")";
        }

        public Tab(int id, BrowserUseManager manager, boolean inUse, Date lastActivityDate, boolean needsInitialBlankPage, Job inUseGraceJob) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            Intrinsics.checkNotNullParameter(lastActivityDate, "lastActivityDate");
            this.id = id;
            this.manager = manager;
            this.inUse = inUse;
            this.lastActivityDate = lastActivityDate;
            this.needsInitialBlankPage = needsInitialBlankPage;
            this.inUseGraceJob = inUseGraceJob;
        }

        public /* synthetic */ Tab(int i, BrowserUseManager browserUseManager, boolean z, Date date, boolean z2, Job job, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, browserUseManager, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? new Date() : date, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? null : job);
        }

        public final int getId() {
            return this.id;
        }

        public final BrowserUseManager getManager() {
            return this.manager;
        }

        public final boolean getInUse() {
            return this.inUse;
        }

        public final void setInUse(boolean z) {
            this.inUse = z;
        }

        public final Date getLastActivityDate() {
            return this.lastActivityDate;
        }

        public final void setLastActivityDate(Date date) {
            Intrinsics.checkNotNullParameter(date, "<set-?>");
            this.lastActivityDate = date;
        }

        public final boolean getNeedsInitialBlankPage() {
            return this.needsInitialBlankPage;
        }

        public final void setNeedsInitialBlankPage(boolean z) {
            this.needsInitialBlankPage = z;
        }

        public final Job getInUseGraceJob() {
            return this.inUseGraceJob;
        }

        public final void setInUseGraceJob(Job job) {
            this.inUseGraceJob = job;
        }
    }

    public final StateFlow<List<Tab>> getTabs() {
        return this.tabs;
    }

    public final StateFlow<Integer> getSelectedTabId() {
        return this.selectedTabId;
    }

    public final boolean isAgentBusy() {
        Iterable $this$any$iv = this._tabs.getValue();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            Tab it = (Tab) element$iv;
            if (it.getInUse()) {
                return true;
            }
        }
        return false;
    }

    public final BrowserUseManager getActiveManager() {
        BrowserUseManager manager;
        List<Tab> value = this._tabs.getValue();
        Object obj = null;
        if (value.isEmpty()) {
            return null;
        }
        List<Tab> $this$firstOrNull$iv = value;
        for (Object element$iv : $this$firstOrNull$iv) {
            Tab it = (Tab) element$iv;
            if (it.getId() == this._selectedTabId.getValue().intValue()) {
                obj = element$iv;
                break;
            }
        }
        Tab tab = (Tab) obj;
        return (tab == null || (manager = tab.getManager()) == null) ? ((Tab) CollectionsKt.first((List) value)).getManager() : manager;
    }

    public final StateFlow<UserAgentProfile> getCurrentUserAgentProfile() {
        return this.currentUserAgentProfile;
    }

    private final UserAgentProfile getUserAgentProfile() {
        return this._userAgentProfile.getValue();
    }

    private final void setUserAgentProfile(UserAgentProfile value) {
        this._userAgentProfile.setValue(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPrivileged(String owner) {
        return owner == null || Intrinsics.areEqual(owner, this.sessionId);
    }

    private final Set<String> agentOwners() {
        return SetsKt.minus(CollectionsKt.toSet(this.tabOwner.values()), (Iterable) SetsKt.setOfNotNull(this.sessionId));
    }

    public static /* synthetic */ int effectiveMaxTabs$default(BrowserTabPool browserTabPool, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return browserTabPool.effectiveMaxTabs(str);
    }

    public final int effectiveMaxTabs(String requestingOwner) {
        Set owners = CollectionsKt.toMutableSet(agentOwners());
        if (requestingOwner != null && !isPrivileged(requestingOwner)) {
            owners.add(requestingOwner);
        }
        if (owners.isEmpty()) {
            return 3;
        }
        return Math.min((owners.size() * 2) + 3, 6);
    }

    public final boolean mayUse$app_githubDebug(int tabId, String owner) {
        if (isPrivileged(owner)) {
            return true;
        }
        return Intrinsics.areEqual(this.tabOwner.get(Integer.valueOf(tabId)), owner);
    }

    public final List<Integer> tabIdsOwnedBy$app_githubDebug(String owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Map<Integer, String> map = this.tabOwner;
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            String it = entry.getValue();
            if (Intrinsics.areEqual(it, owner)) {
                result$iv.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap $this$filterValues$iv = result$iv;
        return CollectionsKt.sorted($this$filterValues$iv.keySet());
    }

    private final BrowserActionResult notYourTabError(int tabId, String owner) {
        String hint;
        List<Integer> listTabIdsOwnedBy$app_githubDebug = tabIdsOwnedBy$app_githubDebug(owner);
        if (listTabIdsOwnedBy$app_githubDebug.isEmpty()) {
            hint = "open one with action: new_tab";
        } else {
            hint = "use your own tab id(s) " + CollectionsKt.joinToString$default(listTabIdsOwnedBy$app_githubDebug, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null) + " or action: new_tab";
        }
        return BrowserActionResult.INSTANCE.error("Tab " + tabId + " belongs to another agent or to the main chat and cannot be used from here — " + hint + ". list_tabs shows only your tabs.");
    }

    private final Integer preferredTab(String owner) {
        Integer num;
        if (owner == null || (num = this.lastTabByOwner.get(owner)) == null) {
            return null;
        }
        int id = num.intValue();
        Iterable $this$any$iv = this._tabs.getValue();
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                Tab it = (Tab) element$iv;
                if (it.getId() == id) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            return Integer.valueOf(id);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object releaseTabs(String owner, Continuation<? super Unit> continuation) {
        C14461 c14461;
        String owner2;
        Iterator<Integer> it;
        BrowserTabPool browserTabPool;
        List<Integer> list;
        if (continuation instanceof C14461) {
            c14461 = (C14461) continuation;
            if ((c14461.label & Integer.MIN_VALUE) != 0) {
                c14461.label -= Integer.MIN_VALUE;
            } else {
                c14461 = new C14461(continuation);
            }
        } else {
            c14461 = new C14461(continuation);
        }
        Object $result = c14461.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14461.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                List<Integer> listTabIdsOwnedBy$app_githubDebug = tabIdsOwnedBy$app_githubDebug(owner);
                Iterator<Integer> it2 = listTabIdsOwnedBy$app_githubDebug.iterator();
                owner2 = owner;
                it = it2;
                browserTabPool = this;
                list = listTabIdsOwnedBy$app_githubDebug;
                break;
            case 1:
                it = (Iterator) c14461.L$3;
                list = (List) c14461.L$2;
                owner2 = (String) c14461.L$1;
                browserTabPool = (BrowserTabPool) c14461.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it.hasNext()) {
            int id = it.next().intValue();
            Integer numBoxInt = Boxing.boxInt(id);
            c14461.L$0 = browserTabPool;
            c14461.L$1 = owner2;
            c14461.L$2 = list;
            c14461.L$3 = it;
            c14461.label = 1;
            if (browserTabPool.closeTab(numBoxInt, c14461) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        browserTabPool.lastTabByOwner.remove(owner2);
        if (!list.isEmpty()) {
            Log.i(TAG, "[agent] released " + list.size() + " tab(s) of owner " + StringsKt.take(owner2, 8));
        }
        return Unit.INSTANCE;
    }

    public final StateFlow<Integer> getCustomViewportWidth() {
        return this.customViewportWidth;
    }

    public final StateFlow<Integer> getCustomViewportHeight() {
        return this.customViewportHeight;
    }

    public final StateFlow<Integer> getSessionViewportWidth() {
        return this.sessionViewportWidth;
    }

    public final StateFlow<Integer> getSessionViewportHeight() {
        return this.sessionViewportHeight;
    }

    public final int getIdleTimeoutMinutes() {
        return (int) (this.idleTimeoutMs / 60000);
    }

    public final void setIdleTimeoutMinutes(int minutes) {
        int clamped = RangesKt.coerceIn(minutes, 1, 240);
        this.idleTimeoutMs = ((long) clamped) * 60000;
        SharedPreferences prefs = this.context.getSharedPreferences("browser_prefs", 0);
        prefs.edit().putInt(PREF_IDLE_TIMEOUT_MINUTES, clamped).apply();
        Log.i(TAG, "Idle timeout set to " + clamped + " min");
    }

    public final void setSession(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.sessionId = sessionId;
        loadSavedState();
    }

    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/browser/BrowserTabPool$DownloadUiState;", "", "filename", "", NotificationCompat.CATEGORY_PROGRESS, "", "<init>", "(Ljava/lang/String;F)V", "getFilename", "()Ljava/lang/String;", "getProgress", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DownloadUiState {
        public static final int $stable = 0;
        private final String filename;
        private final float progress;

        public static /* synthetic */ DownloadUiState copy$default(DownloadUiState downloadUiState, String str, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                str = downloadUiState.filename;
            }
            if ((i & 2) != 0) {
                f = downloadUiState.progress;
            }
            return downloadUiState.copy(str, f);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFilename() {
            return this.filename;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getProgress() {
            return this.progress;
        }

        public final DownloadUiState copy(String filename, float progress) {
            Intrinsics.checkNotNullParameter(filename, "filename");
            return new DownloadUiState(filename, progress);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadUiState)) {
                return false;
            }
            DownloadUiState downloadUiState = (DownloadUiState) other;
            return Intrinsics.areEqual(this.filename, downloadUiState.filename) && Float.compare(this.progress, downloadUiState.progress) == 0;
        }

        public int hashCode() {
            return (this.filename.hashCode() * 31) + Float.hashCode(this.progress);
        }

        public String toString() {
            return "DownloadUiState(filename=" + this.filename + ", progress=" + this.progress + ")";
        }

        public DownloadUiState(String filename, float progress) {
            Intrinsics.checkNotNullParameter(filename, "filename");
            this.filename = filename;
            this.progress = progress;
        }

        public final String getFilename() {
            return this.filename;
        }

        public final float getProgress() {
            return this.progress;
        }
    }

    public final StateFlow<DownloadUiState> getActiveDownload() {
        return this.activeDownload;
    }

    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/browser/BrowserTabPool$DownloadState;", "", "<init>", "(Ljava/lang/String;I)V", "DOWNLOADING", "COMPLETED", "FAILED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum DownloadState {
        DOWNLOADING,
        COMPLETED,
        FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<DownloadState> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000fHÆ\u0003Jg\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010*\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/openminis/app/browser/BrowserTabPool$DownloadEntry;", "", "id", "", "filename", "", "destination", "Ljava/io/File;", "bytesDone", "totalBytes", "state", "Lcom/openminis/app/browser/BrowserTabPool$DownloadState;", "failureReason", "startedAt", "seen", "", "<init>", "(JLjava/lang/String;Ljava/io/File;JJLcom/openminis/app/browser/BrowserTabPool$DownloadState;Ljava/lang/String;JZ)V", "getId", "()J", "getFilename", "()Ljava/lang/String;", "getDestination", "()Ljava/io/File;", "getBytesDone", "getTotalBytes", "getState", "()Lcom/openminis/app/browser/BrowserTabPool$DownloadState;", "getFailureReason", "getStartedAt", "getSeen", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DownloadEntry {
        public static final int $stable = 8;
        private final long bytesDone;
        private final File destination;
        private final String failureReason;
        private final String filename;
        private final long id;
        private final boolean seen;
        private final long startedAt;
        private final DownloadState state;
        private final long totalBytes;

        public static /* synthetic */ DownloadEntry copy$default(DownloadEntry downloadEntry, long j, String str, File file, long j2, long j3, DownloadState downloadState, String str2, long j4, boolean z, int i, Object obj) {
            return downloadEntry.copy((i & 1) != 0 ? downloadEntry.id : j, (i & 2) != 0 ? downloadEntry.filename : str, (i & 4) != 0 ? downloadEntry.destination : file, (i & 8) != 0 ? downloadEntry.bytesDone : j2, (i & 16) != 0 ? downloadEntry.totalBytes : j3, (i & 32) != 0 ? downloadEntry.state : downloadState, (i & 64) != 0 ? downloadEntry.failureReason : str2, (i & 128) != 0 ? downloadEntry.startedAt : j4, (i & 256) != 0 ? downloadEntry.seen : z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFilename() {
            return this.filename;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final File getDestination() {
            return this.destination;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getBytesDone() {
            return this.bytesDone;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getTotalBytes() {
            return this.totalBytes;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final DownloadState getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getFailureReason() {
            return this.failureReason;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final long getStartedAt() {
            return this.startedAt;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getSeen() {
            return this.seen;
        }

        public final DownloadEntry copy(long id, String filename, File destination, long bytesDone, long totalBytes, DownloadState state, String failureReason, long startedAt, boolean seen) {
            Intrinsics.checkNotNullParameter(filename, "filename");
            Intrinsics.checkNotNullParameter(state, "state");
            return new DownloadEntry(id, filename, destination, bytesDone, totalBytes, state, failureReason, startedAt, seen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadEntry)) {
                return false;
            }
            DownloadEntry downloadEntry = (DownloadEntry) other;
            return this.id == downloadEntry.id && Intrinsics.areEqual(this.filename, downloadEntry.filename) && Intrinsics.areEqual(this.destination, downloadEntry.destination) && this.bytesDone == downloadEntry.bytesDone && this.totalBytes == downloadEntry.totalBytes && this.state == downloadEntry.state && Intrinsics.areEqual(this.failureReason, downloadEntry.failureReason) && this.startedAt == downloadEntry.startedAt && this.seen == downloadEntry.seen;
        }

        public int hashCode() {
            return (((((((((((((((Long.hashCode(this.id) * 31) + this.filename.hashCode()) * 31) + (this.destination == null ? 0 : this.destination.hashCode())) * 31) + Long.hashCode(this.bytesDone)) * 31) + Long.hashCode(this.totalBytes)) * 31) + this.state.hashCode()) * 31) + (this.failureReason != null ? this.failureReason.hashCode() : 0)) * 31) + Long.hashCode(this.startedAt)) * 31) + Boolean.hashCode(this.seen);
        }

        public String toString() {
            return "DownloadEntry(id=" + this.id + ", filename=" + this.filename + ", destination=" + this.destination + ", bytesDone=" + this.bytesDone + ", totalBytes=" + this.totalBytes + ", state=" + this.state + ", failureReason=" + this.failureReason + ", startedAt=" + this.startedAt + ", seen=" + this.seen + ")";
        }

        public DownloadEntry(long id, String filename, File destination, long bytesDone, long totalBytes, DownloadState state, String failureReason, long startedAt, boolean seen) {
            Intrinsics.checkNotNullParameter(filename, "filename");
            Intrinsics.checkNotNullParameter(state, "state");
            this.id = id;
            this.filename = filename;
            this.destination = destination;
            this.bytesDone = bytesDone;
            this.totalBytes = totalBytes;
            this.state = state;
            this.failureReason = failureReason;
            this.startedAt = startedAt;
            this.seen = seen;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ DownloadEntry(long j, String str, File file, long j2, long j3, DownloadState downloadState, String str2, long j4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            String str3;
            boolean z2;
            if ((i & 64) == 0) {
                str3 = str2;
            } else {
                str3 = null;
            }
            if ((i & 256) == 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            this(j, str, file, j2, j3, downloadState, str3, j4, z2);
        }

        public final long getId() {
            return this.id;
        }

        public final String getFilename() {
            return this.filename;
        }

        public final File getDestination() {
            return this.destination;
        }

        public final long getBytesDone() {
            return this.bytesDone;
        }

        public final long getTotalBytes() {
            return this.totalBytes;
        }

        public final DownloadState getState() {
            return this.state;
        }

        public final String getFailureReason() {
            return this.failureReason;
        }

        public final long getStartedAt() {
            return this.startedAt;
        }

        public final boolean getSeen() {
            return this.seen;
        }
    }

    public final StateFlow<List<DownloadEntry>> getDownloads() {
        return this.downloads;
    }

    public final Function1<String, Unit> getOnDownloadEvent() {
        return this.onDownloadEvent;
    }

    public final void setOnDownloadEvent(Function1<? super String, Unit> function1) {
        this.onDownloadEvent = function1;
    }

    private final long registerDownload(File dest, long totalBytes) {
        long id = this.nextDownloadId.getAndIncrement();
        String name = dest.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        DownloadEntry entry = new DownloadEntry(id, name, dest, 0L, totalBytes, DownloadState.DOWNLOADING, null, System.currentTimeMillis(), false, 320, null);
        this._downloads.setValue(CollectionsKt.plus((Collection) CollectionsKt.listOf(entry), (Iterable) this._downloads.getValue()));
        MutableStateFlow<DownloadUiState> mutableStateFlow = this._activeDownload;
        String name2 = dest.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        mutableStateFlow.setValue(new DownloadUiState(name2, totalBytes > 0 ? 0.0f : -1.0f));
        return id;
    }

    private final void updateDownloadEntry(long id, Function1<? super DownloadEntry, DownloadEntry> transform) {
        MutableStateFlow<List<DownloadEntry>> mutableStateFlow = this._downloads;
        Iterable $this$map$iv = this._downloads.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            DownloadEntry it = (DownloadEntry) item$iv$iv;
            if (it.getId() == id) {
                it = transform.invoke(it);
            }
            destination$iv$iv.add(it);
        }
        mutableStateFlow.setValue((List) destination$iv$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateDownloadProgress(long id, String name, final long copied, final long total) {
        updateDownloadEntry(id, new Function1() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BrowserTabPool.updateDownloadProgress$lambda$7(copied, total, (BrowserTabPool.DownloadEntry) obj);
            }
        });
        this._activeDownload.setValue(new DownloadUiState(name, total > 0 ? RangesKt.coerceIn(copied / total, 0.0f, 1.0f) : -1.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DownloadEntry updateDownloadProgress$lambda$7(long $copied, long $total, DownloadEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return DownloadEntry.copy$default(it, 0L, null, null, $copied, $total, null, null, 0L, false, 487, null);
    }

    static /* synthetic */ void settleDownload$default(BrowserTabPool browserTabPool, long j, DownloadState downloadState, String str, Long l, int i, Object obj) {
        browserTabPool.settleDownload(j, downloadState, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : l);
    }

    private final void settleDownload(long id, final DownloadState state, final String reason, final Long bytes) {
        this.downloadJobs.remove(Long.valueOf(id));
        updateDownloadEntry(id, new Function1() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BrowserTabPool.settleDownload$lambda$8(bytes, state, reason, (BrowserTabPool.DownloadEntry) obj);
            }
        });
        this._activeDownload.setValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DownloadEntry settleDownload$lambda$8(Long $bytes, DownloadState $state, String $reason, DownloadEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return DownloadEntry.copy$default(it, 0L, null, null, $bytes != null ? $bytes.longValue() : it.getBytesDone(), 0L, $state, $reason, 0L, false, 407, null);
    }

    public final void cancelDownload(long id) {
        Job job = this.downloadJobs.get(Long.valueOf(id));
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final int downloadBadgeCount(List<DownloadEntry> entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        List<DownloadEntry> $this$count$iv = entries;
        if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
            return 0;
        }
        int count$iv = 0;
        for (Object element$iv : $this$count$iv) {
            DownloadEntry it = (DownloadEntry) element$iv;
            if ((it.getState() == DownloadState.DOWNLOADING || !it.getSeen()) && (count$iv = count$iv + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return count$iv;
    }

    public final void markDownloadsSeen() {
        MutableStateFlow<List<DownloadEntry>> mutableStateFlow = this._downloads;
        Iterable $this$map$iv = this._downloads.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            DownloadEntry it = (DownloadEntry) item$iv$iv;
            destination$iv$iv.add(it.getState() != DownloadState.DOWNLOADING ? DownloadEntry.copy$default(it, 0L, null, null, 0L, 0L, null, null, 0L, true, 255, null) : it);
        }
        mutableStateFlow.setValue((List) destination$iv$iv);
    }

    public final void clearFinishedDownloads() {
        MutableStateFlow<List<DownloadEntry>> mutableStateFlow = this._downloads;
        Iterable $this$filter$iv = this._downloads.getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            DownloadEntry it = (DownloadEntry) element$iv$iv;
            if (it.getState() == DownloadState.DOWNLOADING) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        mutableStateFlow.setValue((List) destination$iv$iv);
    }

    private final File sessionWorkspaceDir() {
        String sid = this.sessionId;
        if (sid == null) {
            return null;
        }
        File $this$sessionWorkspaceDir_u24lambda_u2412 = new File(new File(new File(this.context.getFilesDir(), SessionStorage.SESSIONS_DIR), sid), "workspace");
        $this$sessionWorkspaceDir_u24lambda_u2412.mkdirs();
        return $this$sessionWorkspaceDir_u24lambda_u2412;
    }

    private final File uniqueFile(File dir, String name) {
        File f = new File(dir, name);
        if (!f.exists()) {
            return f;
        }
        String base = StringsKt.substringBeforeLast(name, '.', name);
        String ext = StringsKt.substringAfterLast(name, '.', "");
        int i = 1;
        while (f.exists()) {
            f = new File(dir, (ext.length() == 0 ? new StringBuilder().append(base).append("-").append(i) : new StringBuilder().append(base).append("-").append(i).append(".").append(ext)).toString());
            i++;
        }
        return f;
    }

    public final void startUrlDownload$app_githubDebug(String url, String userAgent, String contentDisposition, String mimeType, long contentLength) {
        Intrinsics.checkNotNullParameter(url, "url");
        File fileSessionWorkspaceDir = sessionWorkspaceDir();
        if (fileSessionWorkspaceDir == null) {
            Log.w(TAG, "download rejected: no session bound to pool");
            return;
        }
        String name = URLUtil.guessFileName(url, contentDisposition, mimeType);
        Intrinsics.checkNotNull(name);
        File dest = uniqueFile(fileSessionWorkspaceDir, name);
        Function1<? super String, Unit> function1 = this.onDownloadEvent;
        if (function1 != null) {
            Companion companion = INSTANCE;
            String name2 = dest.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            function1.invoke("Downloading " + Companion.middleTruncated$default(companion, name2, 0, 0, 6, null) + ToolTextTail.ELLIPSIS);
        }
        long id = registerDownload(dest, contentLength);
        Job job = BuildersKt__Builders_commonKt.launch$default(this.downloadScope, null, null, new BrowserTabPool$startUrlDownload$job$1(url, contentLength, this, id, dest, userAgent, null), 3, null);
        this.downloadJobs.put(Long.valueOf(id), job);
    }

    public final void saveBlobDownload$app_githubDebug(byte[] data, String filename, String mimeType) {
        String ext;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(filename, "filename");
        File fileSessionWorkspaceDir = sessionWorkspaceDir();
        if (fileSessionWorkspaceDir == null) {
            Log.w(TAG, "blob download rejected: no session bound to pool");
            return;
        }
        if ((StringsKt.endsWith$default(filename, ".bin", false, 2, (Object) null) || !StringsKt.contains$default((CharSequence) filename, '.', false, 2, (Object) null)) && mimeType != null && (ext = MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeType)) != null) {
            str = StringsKt.substringBeforeLast$default(filename, '.', (String) null, 2, (Object) null) + "." + ext;
        } else {
            str = filename;
        }
        File dest = uniqueFile(fileSessionWorkspaceDir, str);
        long id = registerDownload(dest, data.length);
        Job job = BuildersKt__Builders_commonKt.launch$default(this.downloadScope, null, null, new BrowserTabPool$saveBlobDownload$job$1(dest, data, this, id, null), 3, null);
        this.downloadJobs.put(Long.valueOf(id), job);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishDownload(long id, File dest) {
        long size = dest.length();
        settleDownload$default(this, id, DownloadState.COMPLETED, null, Long.valueOf(size), 4, null);
        String sizeText = Formatter.formatShortFileSize(this.context, size);
        Log.i(TAG, "download finished: " + dest.getName() + " (" + sizeText + ") → " + dest.getAbsolutePath());
        Function1<? super String, Unit> function1 = this.onDownloadEvent;
        if (function1 != null) {
            Companion companion = INSTANCE;
            String name = dest.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            function1.invoke("Downloaded " + Companion.middleTruncated$default(companion, name, 0, 0, 6, null) + " (" + sizeText + ")");
        }
    }

    private final void wireDownloadHandlers(BrowserUseManager manager) {
        manager.setOnDownloadStart(new Function5() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return BrowserTabPool.wireDownloadHandlers$lambda$16(this.f$0, (String) obj, (String) obj2, (String) obj3, (String) obj4, ((Long) obj5).longValue());
            }
        });
        manager.setOnBlobDownloadData(new Function3() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BrowserTabPool.wireDownloadHandlers$lambda$17(this.f$0, (byte[]) obj, (String) obj2, (String) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wireDownloadHandlers$lambda$16(BrowserTabPool this$0, String url, String ua, String cd, String mime, long len) {
        Intrinsics.checkNotNullParameter(url, "url");
        this$0.startUrlDownload$app_githubDebug(url, ua, cd, mime, len);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wireDownloadHandlers$lambda$17(BrowserTabPool this$0, byte[] data, String name, String mime) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(name, "name");
        this$0.saveBlobDownload$app_githubDebug(data, name, mime);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object execute$default(BrowserTabPool browserTabPool, BrowserActionInput browserActionInput, boolean z, String str, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return browserTabPool.execute(browserActionInput, z, str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:76:0x013c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object execute(BrowserActionInput input, boolean singleTab, String owner, Continuation<? super BrowserActionResult> continuation) throws Throwable {
        C14401 c14401;
        Integer numPreferredTab;
        Object element$iv;
        Tab tab;
        Tab it;
        boolean z;
        Object obj;
        Integer agentTarget;
        BrowserTabPool browserTabPool;
        BrowserActionInput input2;
        boolean z2;
        if (continuation instanceof C14401) {
            c14401 = (C14401) continuation;
            if ((c14401.label & Integer.MIN_VALUE) != 0) {
                c14401.label -= Integer.MIN_VALUE;
            } else {
                c14401 = new C14401(continuation);
            }
        } else {
            c14401 = new C14401(continuation);
        }
        Object $result = c14401.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14401.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                MikaBrowserAdapter mikaBrowserAdapter = this.mikaEngine;
                if (mikaBrowserAdapter != null) {
                    boolean z3 = singleTab;
                    c14401.label = 1;
                    Object objExecute = mikaBrowserAdapter.execute(input, z3, owner, c14401);
                    return objExecute == coroutine_suspended ? coroutine_suspended : objExecute;
                }
                switch (WhenMappings.$EnumSwitchMapping$0[input.getAction().ordinal()]) {
                    case 1:
                        String url = input.getUrl();
                        c14401.label = 2;
                        Object objNewTab = newTab(url, owner, c14401);
                        return objNewTab == coroutine_suspended ? coroutine_suspended : objNewTab;
                    case 2:
                        Integer target = resolveCloseTarget$app_githubDebug(input.getTabId(), owner);
                        BrowserActionResult browserActionResultExecute$ownershipViolation = execute$ownershipViolation(this, owner, target);
                        if (browserActionResultExecute$ownershipViolation != null) {
                            return browserActionResultExecute$ownershipViolation;
                        }
                        c14401.label = 3;
                        Object objCloseTab = closeTab(target, c14401);
                        return objCloseTab == coroutine_suspended ? coroutine_suspended : objCloseTab;
                    case 3:
                        return listTabs(owner);
                    case 4:
                        c14401.label = 4;
                        Object objHandleSetViewport = handleSetViewport(input, c14401);
                        return objHandleSetViewport == coroutine_suspended ? coroutine_suspended : objHandleSetViewport;
                    default:
                        BrowserActionResult it2 = execute$ownershipViolation(this, owner, input.getTabId());
                        if (it2 != null) {
                            return it2;
                        }
                        Integer serialTabId = input.getTabId();
                        if (serialTabId != null) {
                            int reqId = serialTabId.intValue();
                            Iterable $this$any$iv = this._tabs.getValue();
                            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                                z2 = false;
                            } else {
                                Iterator it3 = $this$any$iv.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        Object element$iv2 = it3.next();
                                        if (((Tab) element$iv2).getId() == reqId) {
                                            z2 = true;
                                        }
                                    } else {
                                        z2 = false;
                                    }
                                }
                            }
                            if (!z2) {
                                serialTabId = null;
                            }
                        } else {
                            serialTabId = null;
                        }
                        if (serialTabId != null) {
                            int iIntValue = serialTabId.intValue();
                            c14401.label = 5;
                            Object objExecuteSerialized = executeSerialized(iIntValue, input, c14401);
                            return objExecuteSerialized == coroutine_suspended ? coroutine_suspended : objExecuteSerialized;
                        }
                        boolean singleTab2 = singleTab || !input.getAction().getOpensNewPage();
                        if (isPrivileged(owner)) {
                            numPreferredTab = null;
                        } else {
                            numPreferredTab = preferredTab(owner);
                            if (numPreferredTab == null) {
                                Iterable $this$firstOrNull$iv = this._tabs.getValue();
                                Iterator it4 = $this$firstOrNull$iv.iterator();
                                do {
                                    if (it4.hasNext()) {
                                        element$iv = it4.next();
                                        it = (Tab) element$iv;
                                    } else {
                                        element$iv = null;
                                    }
                                    tab = (Tab) element$iv;
                                    if (tab != null) {
                                        numPreferredTab = Boxing.boxInt(tab.getId());
                                    } else {
                                        numPreferredTab = null;
                                    }
                                } while (!(!it.getInUse() && Intrinsics.areEqual(this.tabOwner.get(Boxing.boxInt(it.getId())), owner)));
                                tab = (Tab) element$iv;
                                if (tab != null) {
                                    numPreferredTab = Boxing.boxInt(tab.getId());
                                } else {
                                    numPreferredTab = null;
                                }
                            }
                        }
                        Integer agentTarget2 = numPreferredTab;
                        if (agentTarget2 == null) {
                            if (!isPrivileged(owner)) {
                                c14401.label = 8;
                                Object objRunAcquiredAction$default = runAcquiredAction$default(this, input, true, null, owner, c14401, 4, null);
                                return objRunAcquiredAction$default == coroutine_suspended ? coroutine_suspended : objRunAcquiredAction$default;
                            }
                            if (!singleTab2 || this._tabs.getValue().isEmpty()) {
                                c14401.label = 10;
                                Object objRunAcquiredAction$default2 = runAcquiredAction$default(this, input, true, null, owner, c14401, 4, null);
                                return objRunAcquiredAction$default2 == coroutine_suspended ? coroutine_suspended : objRunAcquiredAction$default2;
                            }
                            int targetId = this._selectedTabId.getValue().intValue();
                            Iterable $this$any$iv2 = this._tabs.getValue();
                            if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
                                z = false;
                            } else {
                                Iterator it5 = $this$any$iv2.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        Object element$iv3 = it5.next();
                                        if (((Tab) element$iv3).getId() == targetId) {
                                            z = true;
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                            }
                            if (!z) {
                                Iterable $this$maxByOrNull$iv = this._tabs.getValue();
                                Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
                                if (iterator$iv.hasNext()) {
                                    Object maxElem$iv = iterator$iv.next();
                                    if (iterator$iv.hasNext()) {
                                        Comparable maxValue$iv = ((Tab) maxElem$iv).getLastActivityDate();
                                        do {
                                            Object e$iv = iterator$iv.next();
                                            Date lastActivityDate = ((Tab) e$iv).getLastActivityDate();
                                            if (maxValue$iv.compareTo(lastActivityDate) < 0) {
                                                maxElem$iv = e$iv;
                                                maxValue$iv = lastActivityDate;
                                            }
                                        } while (iterator$iv.hasNext());
                                        obj = maxElem$iv;
                                    } else {
                                        obj = maxElem$iv;
                                    }
                                } else {
                                    obj = null;
                                }
                                Intrinsics.checkNotNull(obj);
                                targetId = ((Tab) obj).getId();
                            }
                            c14401.label = 9;
                            Object objExecuteSerialized2 = executeSerialized(targetId, input, c14401);
                            return objExecuteSerialized2 == coroutine_suspended ? coroutine_suspended : objExecuteSerialized2;
                        }
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        AnonymousClass4 anonymousClass4 = new AnonymousClass4(owner, agentTarget2, null);
                        c14401.L$0 = this;
                        c14401.L$1 = input;
                        c14401.L$2 = agentTarget2;
                        c14401.label = 6;
                        if (BuildersKt.withContext(main, anonymousClass4, c14401) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        agentTarget = agentTarget2;
                        browserTabPool = this;
                        input2 = input;
                        break;
                        break;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            case 3:
                ResultKt.throwOnFailure($result);
                return $result;
            case 4:
                ResultKt.throwOnFailure($result);
                return $result;
            case 5:
                ResultKt.throwOnFailure($result);
                return $result;
            case 6:
                agentTarget = (Integer) c14401.L$2;
                input2 = (BrowserActionInput) c14401.L$1;
                browserTabPool = (BrowserTabPool) c14401.L$0;
                ResultKt.throwOnFailure($result);
                break;
            case 7:
                ResultKt.throwOnFailure($result);
                return $result;
            case 8:
                ResultKt.throwOnFailure($result);
                return $result;
            case 9:
                ResultKt.throwOnFailure($result);
                return $result;
            case 10:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int iIntValue2 = agentTarget.intValue();
        c14401.L$0 = null;
        c14401.L$1 = null;
        c14401.L$2 = null;
        c14401.label = 7;
        Object objExecuteSerialized3 = browserTabPool.executeSerialized(iIntValue2, input2, c14401);
        return objExecuteSerialized3 == coroutine_suspended ? coroutine_suspended : objExecuteSerialized3;
    }

    private static final BrowserActionResult execute$ownershipViolation(BrowserTabPool this$0, String $owner, Integer tabId) {
        if (tabId == null || this$0.isPrivileged($owner)) {
            return null;
        }
        Iterable $this$any$iv = this$0._tabs.getValue();
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                Tab it = (Tab) element$iv;
                if (tabId != null && it.getId() == tabId.intValue()) {
                    z = true;
                    break;
                }
            }
        }
        if (!z || this$0.mayUse$app_githubDebug(tabId.intValue(), $owner)) {
            return null;
        }
        int iIntValue = tabId.intValue();
        Intrinsics.checkNotNull($owner);
        return this$0.notYourTabError(iIntValue, $owner);
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserTabPool$execute$4, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool$execute$4", f = "BrowserTabPool.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Integer $agentTarget;
        final /* synthetic */ String $owner;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(String str, Integer num, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$owner = str;
            this.$agentTarget = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserTabPool.this.new AnonymousClass4(this.$owner, this.$agentTarget, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Map map = BrowserTabPool.this.lastTabByOwner;
                    String str = this.$owner;
                    Intrinsics.checkNotNull(str);
                    map.put(str, this.$agentTarget);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object executeSerialized(int tabId, BrowserActionInput input, Continuation<? super BrowserActionResult> continuation) throws Throwable {
        C14411 c14411;
        Object objLockWithin;
        int tabId2;
        Mutex mutex;
        BrowserActionInput input2;
        BrowserTabPool browserTabPool;
        Mutex mutex2;
        Mutex mutex3;
        Object objRunAcquiredAction$default;
        Mutex mutex4;
        if (continuation instanceof C14411) {
            c14411 = (C14411) continuation;
            if ((c14411.label & Integer.MIN_VALUE) != 0) {
                c14411.label -= Integer.MIN_VALUE;
            } else {
                c14411 = new C14411(continuation);
            }
        } else {
            c14411 = new C14411(continuation);
        }
        C14411 c14412 = c14411;
        Object $result = c14412.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14412.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Mutex mutex5 = lockForTab(tabId);
                BrowserActionGuard browserActionGuard = BrowserActionGuard.INSTANCE;
                c14412.L$0 = this;
                c14412.L$1 = input;
                c14412.L$2 = mutex5;
                c14412.I$0 = tabId;
                c14412.label = 1;
                objLockWithin = browserActionGuard.lockWithin(mutex5, 60000L, c14412);
                if (objLockWithin == coroutine_suspended) {
                    return coroutine_suspended;
                }
                tabId2 = tabId;
                mutex = mutex5;
                input2 = input;
                browserTabPool = this;
                if (!((Boolean) objLockWithin).booleanValue()) {
                    BrowserActionResult.Companion companion = BrowserActionResult.INSTANCE;
                    String string = browserTabPool.context.getString(R.string.browser_use_tab_busy_timeout, Boxing.boxInt(tabId2), Boxing.boxInt(60));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return companion.error(string);
                }
                try {
                    Integer numBoxInt = Boxing.boxInt(tabId2);
                    c14412.L$0 = mutex;
                    c14412.L$1 = null;
                    c14412.L$2 = null;
                    c14412.label = 2;
                    mutex3 = mutex;
                    try {
                        objRunAcquiredAction$default = runAcquiredAction$default(browserTabPool, input2, false, numBoxInt, null, c14412, 8, null);
                        if (objRunAcquiredAction$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex4 = mutex3;
                        Mutex.DefaultImpls.unlock$default(mutex4, null, 1, null);
                        return objRunAcquiredAction$default;
                    } catch (Throwable th) {
                        th = th;
                        mutex2 = mutex3;
                        Mutex.DefaultImpls.unlock$default(mutex2, null, 1, null);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    mutex2 = mutex;
                }
                break;
            case 1:
                int tabId3 = c14412.I$0;
                Mutex mutex6 = (Mutex) c14412.L$2;
                BrowserActionInput input3 = (BrowserActionInput) c14412.L$1;
                BrowserTabPool browserTabPool2 = (BrowserTabPool) c14412.L$0;
                ResultKt.throwOnFailure($result);
                tabId2 = tabId3;
                mutex = mutex6;
                input2 = input3;
                browserTabPool = browserTabPool2;
                objLockWithin = $result;
                if (!((Boolean) objLockWithin).booleanValue()) {
                    BrowserActionResult.Companion companion2 = BrowserActionResult.INSTANCE;
                    String string2 = browserTabPool.context.getString(R.string.browser_use_tab_busy_timeout, Boxing.boxInt(tabId2), Boxing.boxInt(60));
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    return companion2.error(string2);
                }
                Integer numBoxInt2 = Boxing.boxInt(tabId2);
                c14412.L$0 = mutex;
                c14412.L$1 = null;
                c14412.L$2 = null;
                c14412.label = 2;
                mutex3 = mutex;
                objRunAcquiredAction$default = runAcquiredAction$default(browserTabPool, input2, false, numBoxInt2, null, c14412, 8, null);
                if (objRunAcquiredAction$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex4 = mutex3;
                Mutex.DefaultImpls.unlock$default(mutex4, null, 1, null);
                return objRunAcquiredAction$default;
            case 2:
                mutex2 = (Mutex) c14412.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    mutex4 = mutex2;
                    objRunAcquiredAction$default = $result;
                    Mutex.DefaultImpls.unlock$default(mutex4, null, 1, null);
                    return objRunAcquiredAction$default;
                } catch (Throwable th3) {
                    th = th3;
                    Mutex.DefaultImpls.unlock$default(mutex2, null, 1, null);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x02e8 A[Catch: all -> 0x02ee, TRY_ENTER, TryCatch #4 {all -> 0x02ee, blocks: (B:57:0x0165, B:59:0x0171, B:65:0x01a7, B:67:0x01ca, B:78:0x0221, B:80:0x0225, B:90:0x0285, B:92:0x0289, B:102:0x02e8, B:103:0x02ed), top: B:129:0x011a }] */
    /* JADX WARN: Code duplicated, block: B:114:0x031d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0323  */
    /* JADX WARN: Code duplicated, block: B:118:0x032d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:39:0x010c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x010d  */
    /* JADX WARN: Code duplicated, block: B:43:0x011c A[Catch: all -> 0x02f2, TryCatch #2 {all -> 0x02f2, blocks: (B:41:0x0115, B:43:0x011c, B:45:0x0132), top: B:125:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0132 A[Catch: all -> 0x02f2, TRY_LEAVE, TryCatch #2 {all -> 0x02f2, blocks: (B:41:0x0115, B:43:0x011c, B:45:0x0132), top: B:125:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0145  */
    /* JADX WARN: Code duplicated, block: B:49:0x0149  */
    /* JADX WARN: Code duplicated, block: B:51:0x014f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0155  */
    /* JADX WARN: Code duplicated, block: B:56:0x0163  */
    /* JADX WARN: Code duplicated, block: B:59:0x0171 A[Catch: all -> 0x02ee, TryCatch #4 {all -> 0x02ee, blocks: (B:57:0x0165, B:59:0x0171, B:65:0x01a7, B:67:0x01ca, B:78:0x0221, B:80:0x0225, B:90:0x0285, B:92:0x0289, B:102:0x02e8, B:103:0x02ed), top: B:129:0x011a }] */
    /* JADX WARN: Code duplicated, block: B:61:0x019f  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a7 A[Catch: all -> 0x02ee, TryCatch #4 {all -> 0x02ee, blocks: (B:57:0x0165, B:59:0x0171, B:65:0x01a7, B:67:0x01ca, B:78:0x0221, B:80:0x0225, B:90:0x0285, B:92:0x0289, B:102:0x02e8, B:103:0x02ed), top: B:129:0x011a }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x0204  */
    /* JADX WARN: Code duplicated, block: B:71:0x0208  */
    /* JADX WARN: Code duplicated, block: B:73:0x020e  */
    /* JADX WARN: Code duplicated, block: B:77:0x021f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0225 A[Catch: all -> 0x02ee, TRY_LEAVE, TryCatch #4 {all -> 0x02ee, blocks: (B:57:0x0165, B:59:0x0171, B:65:0x01a7, B:67:0x01ca, B:78:0x0221, B:80:0x0225, B:90:0x0285, B:92:0x0289, B:102:0x02e8, B:103:0x02ed), top: B:129:0x011a }] */
    /* JADX WARN: Code duplicated, block: B:83:0x026b  */
    /* JADX WARN: Code duplicated, block: B:84:0x026f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0275  */
    /* JADX WARN: Code duplicated, block: B:90:0x0285 A[Catch: all -> 0x02ee, TRY_ENTER, TryCatch #4 {all -> 0x02ee, blocks: (B:57:0x0165, B:59:0x0171, B:65:0x01a7, B:67:0x01ca, B:78:0x0221, B:80:0x0225, B:90:0x0285, B:92:0x0289, B:102:0x02e8, B:103:0x02ed), top: B:129:0x011a }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0289 A[Catch: all -> 0x02ee, TRY_LEAVE, TryCatch #4 {all -> 0x02ee, blocks: (B:57:0x0165, B:59:0x0171, B:65:0x01a7, B:67:0x01ca, B:78:0x0221, B:80:0x0225, B:90:0x0285, B:92:0x0289, B:102:0x02e8, B:103:0x02ed), top: B:129:0x011a }] */
    /* JADX WARN: Code duplicated, block: B:95:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:96:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:98:0x02d8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12, types: [com.openminis.app.browser.BrowserTabPool$Tab] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.openminis.app.browser.BrowserTabPool] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [int] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object, java.util.concurrent.CancellationException, kotlinx.coroutines.Job] */
    public final Object runAcquiredAction(BrowserActionInput browserActionInput, boolean z, Integer num, String str, Continuation<? super BrowserActionResult> continuation) throws Throwable {
        C14481 c14481;
        Object objAcquireTab;
        BrowserTabPool browserTabPool;
        boolean z2;
        BrowserActionInput browserActionInput2;
        String strConsumePreemptNotice;
        final Tab tab;
        String strRemove;
        ?? r8;
        ?? r7;
        boolean z3;
        ?? r4;
        ?? r6;
        boolean z4;
        BrowserTabPool browserTabPool2;
        BrowserActionInput browserActionInput3;
        boolean z5;
        Object objRunGuarded;
        Tab tab2;
        String str2;
        BrowserTabPool browserTabPool3;
        BrowserActionInput browserActionInput4;
        Job inUseGraceJob;
        BrowserActionGuard.Outcome outcome;
        boolean z6;
        Job inUseGraceJob2;
        Job inUseGraceJob3;
        BrowserActionResult browserActionResult;
        String strConsumePreemptNotice2;
        String strDrainInterceptedDialogReport;
        BrowserActionResult browserActionResult2;
        BrowserActionResult browserActionResultCopy;
        Job inUseGraceJob4;
        BrowserActionResult browserActionResultCopy2;
        Job inUseGraceJob5;
        Job job;
        if (continuation instanceof C14481) {
            c14481 = (C14481) continuation;
            if ((c14481.label & Integer.MIN_VALUE) != 0) {
                c14481.label -= Integer.MIN_VALUE;
            } else {
                c14481 = new C14481(continuation);
            }
        } else {
            c14481 = new C14481(continuation);
        }
        C14481 c14482 = c14481;
        Object obj = c14482.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14482.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Integer tabId = num;
                if (tabId == null) {
                    tabId = browserActionInput.getTabId();
                }
                if (tabId != null && (strConsumePreemptNotice = consumePreemptNotice(tabId.intValue())) != null) {
                    return BrowserActionResult.INSTANCE.error(strConsumePreemptNotice);
                }
                c14482.L$0 = this;
                c14482.L$1 = browserActionInput;
                c14482.Z$0 = z;
                c14482.label = 1;
                objAcquireTab = acquireTab(tabId, str, c14482);
                if (objAcquireTab == coroutine_suspended) {
                    return coroutine_suspended;
                }
                browserTabPool = this;
                z2 = z;
                browserActionInput2 = browserActionInput;
                tab = (Tab) objAcquireTab;
                if (tab == null) {
                    return BrowserActionResult.INSTANCE.error("Failed to acquire browser tab");
                }
                strRemove = browserTabPool.rebuildNotices.remove(Boxing.boxInt(tab.getId()));
                try {
                    BrowserActionGuard browserActionGuard = BrowserActionGuard.INSTANCE;
                    Function1 function1 = new Function1() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return BrowserTabPool.runAcquiredAction$lambda$27(tab, (String) obj2);
                        }
                    };
                    BrowserTabPool$runAcquiredAction$outcome$2 browserTabPool$runAcquiredAction$outcome$2 = new BrowserTabPool$runAcquiredAction$outcome$2(tab, browserActionInput2, null);
                    c14482.L$0 = browserTabPool;
                    c14482.L$1 = browserActionInput2;
                    c14482.L$2 = tab;
                    c14482.L$3 = strRemove;
                    c14482.Z$0 = z2;
                    c14482.label = 2;
                    browserTabPool2 = browserTabPool;
                    r8 = 0;
                    browserActionInput3 = browserActionInput2;
                    z5 = z2;
                    z3 = false;
                    try {
                        objRunGuarded = browserActionGuard.runGuarded((7 & 1) != 0 ? 75000L : 0L, (7 & 2) != 0 ? 30000L : 0L, (7 & 4) != 0 ? new Function0() { // from class: com.openminis.app.browser.BrowserActionGuard$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Long.valueOf(BrowserActionGuard.runGuarded$lambda$0());
                            }
                        } : null, function1, browserTabPool$runAcquiredAction$outcome$2, c14482);
                        if (objRunGuarded == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        tab2 = tab;
                        str2 = strRemove;
                        browserTabPool3 = browserTabPool2;
                        browserActionInput4 = browserActionInput3;
                        try {
                            outcome = (BrowserActionGuard.Outcome) objRunGuarded;
                            z6 = outcome instanceof BrowserActionGuard.Outcome.Done;
                            try {
                                if (!z6) {
                                    if (outcome instanceof BrowserActionGuard.Outcome.DeadlineExceeded) {
                                        BrowserActionResult browserActionResultError = BrowserActionResult.INSTANCE.error(browserTabPool3.withRebuildNote(str2, "Browser action '" + browserActionInput4.getAction().getValue() + "' timed out on tab " + tab2.getId() + " after 75s — the page stopped responding. The tab has been reset and will be rebuilt on your next browser call; retry the action."));
                                        tab2.setLastActivityDate(new Date());
                                        if (z5) {
                                            browserTabPool3.armImplicitGraceRelease(tab2);
                                        } else {
                                            inUseGraceJob3 = tab2.getInUseGraceJob();
                                            if (inUseGraceJob3 != null) {
                                                Job.DefaultImpls.cancel$default(inUseGraceJob3, (CancellationException) null, 1, (Object) null);
                                            }
                                            tab2.setInUseGraceJob(null);
                                            tab2.setInUse(z3);
                                        }
                                        browserTabPool3.updateTabs();
                                        browserTabPool3.saveState();
                                        return browserActionResultError;
                                    }
                                    if (!(outcome instanceof BrowserActionGuard.Outcome.Wedged)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    BrowserActionResult browserActionResultError2 = BrowserActionResult.INSTANCE.error(browserTabPool3.withRebuildNote(str2, "Browser tab " + tab2.getId() + " is not usable: " + ((BrowserActionGuard.Outcome.Wedged) outcome).getMessage() + ". It will be rebuilt on your next browser call; retry the action."));
                                    tab2.setLastActivityDate(new Date());
                                    if (z5) {
                                        browserTabPool3.armImplicitGraceRelease(tab2);
                                    } else {
                                        inUseGraceJob2 = tab2.getInUseGraceJob();
                                        if (inUseGraceJob2 != null) {
                                            Job.DefaultImpls.cancel$default(inUseGraceJob2, (CancellationException) null, 1, (Object) null);
                                        }
                                        tab2.setInUseGraceJob(null);
                                        tab2.setInUse(z3);
                                    }
                                    browserTabPool3.updateTabs();
                                    browserTabPool3.saveState();
                                    return browserActionResultError2;
                                }
                                browserActionResult = (BrowserActionResult) ((BrowserActionGuard.Outcome.Done) outcome).getValue();
                                strConsumePreemptNotice2 = browserTabPool3.consumePreemptNotice(tab2.getId());
                                if (strConsumePreemptNotice2 != null) {
                                    BrowserActionResult browserActionResultError3 = BrowserActionResult.INSTANCE.error(strConsumePreemptNotice2);
                                    tab2.setLastActivityDate(new Date());
                                    if (z5) {
                                        browserTabPool3.armImplicitGraceRelease(tab2);
                                    } else {
                                        inUseGraceJob5 = tab2.getInUseGraceJob();
                                        if (inUseGraceJob5 != null) {
                                            job = null;
                                            Job.DefaultImpls.cancel$default(inUseGraceJob5, (CancellationException) null, 1, (Object) null);
                                        } else {
                                            job = null;
                                        }
                                        tab2.setInUseGraceJob(job);
                                        tab2.setInUse(z3);
                                    }
                                    browserTabPool3.updateTabs();
                                    browserTabPool3.saveState();
                                    return browserActionResultError3;
                                }
                                strDrainInterceptedDialogReport = tab2.getManager().drainInterceptedDialogReport();
                                if (strDrainInterceptedDialogReport != null) {
                                    browserActionResultCopy2 = browserActionResult.copy((254 & 1) != 0 ? browserActionResult.text : strDrainInterceptedDialogReport + browserActionResult.getText(), (254 & 2) != 0 ? browserActionResult.success : false, (254 & 4) != 0 ? browserActionResult.base64Image : null, (254 & 8) != 0 ? browserActionResult.imageFilePath : null, (254 & 16) != 0 ? browserActionResult.fetchedFileData : null, (254 & 32) != 0 ? browserActionResult.fetchedFileName : null, (254 & 64) != 0 ? browserActionResult.pageURL : null, (254 & 128) != 0 ? browserActionResult.tabId : null);
                                    if (browserActionResultCopy2 != null) {
                                        browserActionResult2 = browserActionResultCopy2;
                                    } else {
                                        browserActionResult2 = browserActionResult;
                                    }
                                } else {
                                    browserActionResult2 = browserActionResult;
                                }
                                if (str2 != null) {
                                    browserActionResultCopy = browserActionResult2.copy((254 & 1) != 0 ? browserActionResult2.text : browserTabPool3.withRebuildNote(str2, browserActionResult2.getText()), (254 & 2) != 0 ? browserActionResult2.success : false, (254 & 4) != 0 ? browserActionResult2.base64Image : null, (254 & 8) != 0 ? browserActionResult2.imageFilePath : null, (254 & 16) != 0 ? browserActionResult2.fetchedFileData : null, (254 & 32) != 0 ? browserActionResult2.fetchedFileName : null, (254 & 64) != 0 ? browserActionResult2.pageURL : null, (254 & 128) != 0 ? browserActionResult2.tabId : null);
                                } else {
                                    browserActionResultCopy = browserActionResult2;
                                }
                                BrowserActionResult browserActionResultStampTabId = browserTabPool3.stampTabId(browserActionResultCopy.copy((254 & 1) != 0 ? browserActionResultCopy.text : null, (254 & 2) != 0 ? browserActionResultCopy.success : false, (254 & 4) != 0 ? browserActionResultCopy.base64Image : null, (254 & 8) != 0 ? browserActionResultCopy.imageFilePath : null, (254 & 16) != 0 ? browserActionResultCopy.fetchedFileData : null, (254 & 32) != 0 ? browserActionResultCopy.fetchedFileName : null, (254 & 64) != 0 ? browserActionResultCopy.pageURL : tab2.getManager().getCurrentURL().getValue(), (254 & 128) != 0 ? browserActionResultCopy.tabId : null), tab2.getId());
                                tab2.setLastActivityDate(new Date());
                                if (z5) {
                                    browserTabPool3.armImplicitGraceRelease(tab2);
                                } else {
                                    inUseGraceJob4 = tab2.getInUseGraceJob();
                                    if (inUseGraceJob4 != null) {
                                        Job.DefaultImpls.cancel$default(inUseGraceJob4, (CancellationException) null, 1, (Object) null);
                                    }
                                    tab2.setInUseGraceJob(null);
                                    tab2.setInUse(z3);
                                }
                                browserTabPool3.updateTabs();
                                browserTabPool3.saveState();
                                return browserActionResultStampTabId;
                            } catch (Throwable th) {
                                th = th;
                                z4 = z5;
                                r4 = tab2;
                                r6 = browserTabPool3;
                                r7 = z6;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r7 = 1;
                            r8 = 0;
                            z4 = z5;
                            r4 = tab2;
                            r6 = browserTabPool3;
                        }
                        r4.setLastActivityDate(new Date());
                        if (z4) {
                            r6.armImplicitGraceRelease(r4);
                        } else {
                            inUseGraceJob = r4.getInUseGraceJob();
                            if (inUseGraceJob != null) {
                                Job.DefaultImpls.cancel$default(inUseGraceJob, (CancellationException) r8, (int) r7, (Object) r8);
                            }
                            r4.setInUseGraceJob(r8);
                            r4.setInUse(z3);
                        }
                        r6.updateTabs();
                        r6.saveState();
                        throw th;
                    } catch (Throwable th3) {
                        th = th3;
                        r7 = 1;
                        r8 = 0;
                        r4 = tab;
                        r6 = browserTabPool2;
                        z4 = z5;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    BrowserTabPool browserTabPool4 = browserTabPool;
                    r8 = 0;
                    r7 = 1;
                    z3 = false;
                    r4 = tab;
                    r6 = browserTabPool4;
                    z4 = z2;
                }
                break;
            case 1:
                boolean z7 = c14482.Z$0;
                BrowserActionInput browserActionInput5 = (BrowserActionInput) c14482.L$1;
                BrowserTabPool browserTabPool5 = (BrowserTabPool) c14482.L$0;
                ResultKt.throwOnFailure(obj);
                z2 = z7;
                browserActionInput2 = browserActionInput5;
                browserTabPool = browserTabPool5;
                objAcquireTab = obj;
                tab = (Tab) objAcquireTab;
                if (tab == null) {
                    return BrowserActionResult.INSTANCE.error("Failed to acquire browser tab");
                }
                strRemove = browserTabPool.rebuildNotices.remove(Boxing.boxInt(tab.getId()));
                BrowserActionGuard browserActionGuard2 = BrowserActionGuard.INSTANCE;
                Function1 function2 = new Function1() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return BrowserTabPool.runAcquiredAction$lambda$27(tab, (String) obj2);
                    }
                };
                BrowserTabPool$runAcquiredAction$outcome$2 browserTabPool$runAcquiredAction$outcome$3 = new BrowserTabPool$runAcquiredAction$outcome$2(tab, browserActionInput2, null);
                c14482.L$0 = browserTabPool;
                c14482.L$1 = browserActionInput2;
                c14482.L$2 = tab;
                c14482.L$3 = strRemove;
                c14482.Z$0 = z2;
                c14482.label = 2;
                browserTabPool2 = browserTabPool;
                r8 = 0;
                browserActionInput3 = browserActionInput2;
                z5 = z2;
                z3 = false;
                objRunGuarded = browserActionGuard2.runGuarded((7 & 1) != 0 ? 75000L : 0L, (7 & 2) != 0 ? 30000L : 0L, (7 & 4) != 0 ? new Function0() { // from class: com.openminis.app.browser.BrowserActionGuard$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Long.valueOf(BrowserActionGuard.runGuarded$lambda$0());
                    }
                } : null, function2, browserTabPool$runAcquiredAction$outcome$3, c14482);
                if (objRunGuarded == coroutine_suspended) {
                    return coroutine_suspended;
                }
                tab2 = tab;
                str2 = strRemove;
                browserTabPool3 = browserTabPool2;
                browserActionInput4 = browserActionInput3;
                outcome = (BrowserActionGuard.Outcome) objRunGuarded;
                z6 = outcome instanceof BrowserActionGuard.Outcome.Done;
                if (!z6) {
                    if (outcome instanceof BrowserActionGuard.Outcome.DeadlineExceeded) {
                        BrowserActionResult browserActionResultError4 = BrowserActionResult.INSTANCE.error(browserTabPool3.withRebuildNote(str2, "Browser action '" + browserActionInput4.getAction().getValue() + "' timed out on tab " + tab2.getId() + " after 75s — the page stopped responding. The tab has been reset and will be rebuilt on your next browser call; retry the action."));
                        tab2.setLastActivityDate(new Date());
                        if (z5) {
                            browserTabPool3.armImplicitGraceRelease(tab2);
                        } else {
                            inUseGraceJob3 = tab2.getInUseGraceJob();
                            if (inUseGraceJob3 != null) {
                                Job.DefaultImpls.cancel$default(inUseGraceJob3, (CancellationException) null, 1, (Object) null);
                            }
                            tab2.setInUseGraceJob(null);
                            tab2.setInUse(z3);
                        }
                        browserTabPool3.updateTabs();
                        browserTabPool3.saveState();
                        return browserActionResultError4;
                    }
                    if (!(outcome instanceof BrowserActionGuard.Outcome.Wedged)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    BrowserActionResult browserActionResultError5 = BrowserActionResult.INSTANCE.error(browserTabPool3.withRebuildNote(str2, "Browser tab " + tab2.getId() + " is not usable: " + ((BrowserActionGuard.Outcome.Wedged) outcome).getMessage() + ". It will be rebuilt on your next browser call; retry the action."));
                    tab2.setLastActivityDate(new Date());
                    if (z5) {
                        browserTabPool3.armImplicitGraceRelease(tab2);
                    } else {
                        inUseGraceJob2 = tab2.getInUseGraceJob();
                        if (inUseGraceJob2 != null) {
                            Job.DefaultImpls.cancel$default(inUseGraceJob2, (CancellationException) null, 1, (Object) null);
                        }
                        tab2.setInUseGraceJob(null);
                        tab2.setInUse(z3);
                    }
                    browserTabPool3.updateTabs();
                    browserTabPool3.saveState();
                    return browserActionResultError5;
                }
                browserActionResult = (BrowserActionResult) ((BrowserActionGuard.Outcome.Done) outcome).getValue();
                strConsumePreemptNotice2 = browserTabPool3.consumePreemptNotice(tab2.getId());
                if (strConsumePreemptNotice2 != null) {
                    BrowserActionResult browserActionResultError6 = BrowserActionResult.INSTANCE.error(strConsumePreemptNotice2);
                    tab2.setLastActivityDate(new Date());
                    if (z5) {
                        browserTabPool3.armImplicitGraceRelease(tab2);
                    } else {
                        inUseGraceJob5 = tab2.getInUseGraceJob();
                        if (inUseGraceJob5 != null) {
                            job = null;
                            Job.DefaultImpls.cancel$default(inUseGraceJob5, (CancellationException) null, 1, (Object) null);
                        } else {
                            job = null;
                        }
                        tab2.setInUseGraceJob(job);
                        tab2.setInUse(z3);
                    }
                    browserTabPool3.updateTabs();
                    browserTabPool3.saveState();
                    return browserActionResultError6;
                }
                strDrainInterceptedDialogReport = tab2.getManager().drainInterceptedDialogReport();
                if (strDrainInterceptedDialogReport != null) {
                    browserActionResultCopy2 = browserActionResult.copy((254 & 1) != 0 ? browserActionResult.text : strDrainInterceptedDialogReport + browserActionResult.getText(), (254 & 2) != 0 ? browserActionResult.success : false, (254 & 4) != 0 ? browserActionResult.base64Image : null, (254 & 8) != 0 ? browserActionResult.imageFilePath : null, (254 & 16) != 0 ? browserActionResult.fetchedFileData : null, (254 & 32) != 0 ? browserActionResult.fetchedFileName : null, (254 & 64) != 0 ? browserActionResult.pageURL : null, (254 & 128) != 0 ? browserActionResult.tabId : null);
                    if (browserActionResultCopy2 != null) {
                        browserActionResult2 = browserActionResultCopy2;
                    } else {
                        browserActionResult2 = browserActionResult;
                    }
                } else {
                    browserActionResult2 = browserActionResult;
                }
                if (str2 != null) {
                    browserActionResultCopy = browserActionResult2.copy((254 & 1) != 0 ? browserActionResult2.text : browserTabPool3.withRebuildNote(str2, browserActionResult2.getText()), (254 & 2) != 0 ? browserActionResult2.success : false, (254 & 4) != 0 ? browserActionResult2.base64Image : null, (254 & 8) != 0 ? browserActionResult2.imageFilePath : null, (254 & 16) != 0 ? browserActionResult2.fetchedFileData : null, (254 & 32) != 0 ? browserActionResult2.fetchedFileName : null, (254 & 64) != 0 ? browserActionResult2.pageURL : null, (254 & 128) != 0 ? browserActionResult2.tabId : null);
                } else {
                    browserActionResultCopy = browserActionResult2;
                }
                BrowserActionResult browserActionResultStampTabId2 = browserTabPool3.stampTabId(browserActionResultCopy.copy((254 & 1) != 0 ? browserActionResultCopy.text : null, (254 & 2) != 0 ? browserActionResultCopy.success : false, (254 & 4) != 0 ? browserActionResultCopy.base64Image : null, (254 & 8) != 0 ? browserActionResultCopy.imageFilePath : null, (254 & 16) != 0 ? browserActionResultCopy.fetchedFileData : null, (254 & 32) != 0 ? browserActionResultCopy.fetchedFileName : null, (254 & 64) != 0 ? browserActionResultCopy.pageURL : tab2.getManager().getCurrentURL().getValue(), (254 & 128) != 0 ? browserActionResultCopy.tabId : null), tab2.getId());
                tab2.setLastActivityDate(new Date());
                if (z5) {
                    browserTabPool3.armImplicitGraceRelease(tab2);
                } else {
                    inUseGraceJob4 = tab2.getInUseGraceJob();
                    if (inUseGraceJob4 != null) {
                        Job.DefaultImpls.cancel$default(inUseGraceJob4, (CancellationException) null, 1, (Object) null);
                    }
                    tab2.setInUseGraceJob(null);
                    tab2.setInUse(z3);
                }
                browserTabPool3.updateTabs();
                browserTabPool3.saveState();
                return browserActionResultStampTabId2;
                r4.setLastActivityDate(new Date());
                if (z4) {
                    inUseGraceJob = r4.getInUseGraceJob();
                    if (inUseGraceJob != null) {
                        Job.DefaultImpls.cancel$default(inUseGraceJob, (CancellationException) r8, (int) r7, (Object) r8);
                    }
                    r4.setInUseGraceJob(r8);
                    r4.setInUse(z3);
                } else {
                    r6.armImplicitGraceRelease(r4);
                }
                r6.updateTabs();
                r6.saveState();
                throw th;
            case 2:
                z4 = c14482.Z$0;
                str2 = (String) c14482.L$3;
                Tab tab3 = (Tab) c14482.L$2;
                browserActionInput4 = (BrowserActionInput) c14482.L$1;
                BrowserTabPool browserTabPool6 = (BrowserTabPool) c14482.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    z5 = z4;
                    z3 = false;
                    objRunGuarded = obj;
                    tab2 = tab3;
                    browserTabPool3 = browserTabPool6;
                    outcome = (BrowserActionGuard.Outcome) objRunGuarded;
                    z6 = outcome instanceof BrowserActionGuard.Outcome.Done;
                    if (!z6) {
                        if (outcome instanceof BrowserActionGuard.Outcome.DeadlineExceeded) {
                            BrowserActionResult browserActionResultError7 = BrowserActionResult.INSTANCE.error(browserTabPool3.withRebuildNote(str2, "Browser action '" + browserActionInput4.getAction().getValue() + "' timed out on tab " + tab2.getId() + " after 75s — the page stopped responding. The tab has been reset and will be rebuilt on your next browser call; retry the action."));
                            tab2.setLastActivityDate(new Date());
                            if (z5) {
                                browserTabPool3.armImplicitGraceRelease(tab2);
                            } else {
                                inUseGraceJob3 = tab2.getInUseGraceJob();
                                if (inUseGraceJob3 != null) {
                                    Job.DefaultImpls.cancel$default(inUseGraceJob3, (CancellationException) null, 1, (Object) null);
                                }
                                tab2.setInUseGraceJob(null);
                                tab2.setInUse(z3);
                            }
                            browserTabPool3.updateTabs();
                            browserTabPool3.saveState();
                            return browserActionResultError7;
                        }
                        if (!(outcome instanceof BrowserActionGuard.Outcome.Wedged)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        BrowserActionResult browserActionResultError8 = BrowserActionResult.INSTANCE.error(browserTabPool3.withRebuildNote(str2, "Browser tab " + tab2.getId() + " is not usable: " + ((BrowserActionGuard.Outcome.Wedged) outcome).getMessage() + ". It will be rebuilt on your next browser call; retry the action."));
                        tab2.setLastActivityDate(new Date());
                        if (z5) {
                            browserTabPool3.armImplicitGraceRelease(tab2);
                        } else {
                            inUseGraceJob2 = tab2.getInUseGraceJob();
                            if (inUseGraceJob2 != null) {
                                Job.DefaultImpls.cancel$default(inUseGraceJob2, (CancellationException) null, 1, (Object) null);
                            }
                            tab2.setInUseGraceJob(null);
                            tab2.setInUse(z3);
                        }
                        browserTabPool3.updateTabs();
                        browserTabPool3.saveState();
                        return browserActionResultError8;
                    }
                    browserActionResult = (BrowserActionResult) ((BrowserActionGuard.Outcome.Done) outcome).getValue();
                    strConsumePreemptNotice2 = browserTabPool3.consumePreemptNotice(tab2.getId());
                    if (strConsumePreemptNotice2 != null) {
                        BrowserActionResult browserActionResultError9 = BrowserActionResult.INSTANCE.error(strConsumePreemptNotice2);
                        tab2.setLastActivityDate(new Date());
                        if (z5) {
                            browserTabPool3.armImplicitGraceRelease(tab2);
                        } else {
                            inUseGraceJob5 = tab2.getInUseGraceJob();
                            if (inUseGraceJob5 != null) {
                                job = null;
                                Job.DefaultImpls.cancel$default(inUseGraceJob5, (CancellationException) null, 1, (Object) null);
                            } else {
                                job = null;
                            }
                            tab2.setInUseGraceJob(job);
                            tab2.setInUse(z3);
                        }
                        browserTabPool3.updateTabs();
                        browserTabPool3.saveState();
                        return browserActionResultError9;
                    }
                    strDrainInterceptedDialogReport = tab2.getManager().drainInterceptedDialogReport();
                    if (strDrainInterceptedDialogReport != null) {
                        browserActionResultCopy2 = browserActionResult.copy((254 & 1) != 0 ? browserActionResult.text : strDrainInterceptedDialogReport + browserActionResult.getText(), (254 & 2) != 0 ? browserActionResult.success : false, (254 & 4) != 0 ? browserActionResult.base64Image : null, (254 & 8) != 0 ? browserActionResult.imageFilePath : null, (254 & 16) != 0 ? browserActionResult.fetchedFileData : null, (254 & 32) != 0 ? browserActionResult.fetchedFileName : null, (254 & 64) != 0 ? browserActionResult.pageURL : null, (254 & 128) != 0 ? browserActionResult.tabId : null);
                        if (browserActionResultCopy2 != null) {
                            browserActionResult2 = browserActionResultCopy2;
                        } else {
                            browserActionResult2 = browserActionResult;
                        }
                    } else {
                        browserActionResult2 = browserActionResult;
                    }
                    if (str2 != null) {
                        browserActionResultCopy = browserActionResult2.copy((254 & 1) != 0 ? browserActionResult2.text : browserTabPool3.withRebuildNote(str2, browserActionResult2.getText()), (254 & 2) != 0 ? browserActionResult2.success : false, (254 & 4) != 0 ? browserActionResult2.base64Image : null, (254 & 8) != 0 ? browserActionResult2.imageFilePath : null, (254 & 16) != 0 ? browserActionResult2.fetchedFileData : null, (254 & 32) != 0 ? browserActionResult2.fetchedFileName : null, (254 & 64) != 0 ? browserActionResult2.pageURL : null, (254 & 128) != 0 ? browserActionResult2.tabId : null);
                    } else {
                        browserActionResultCopy = browserActionResult2;
                    }
                    BrowserActionResult browserActionResultStampTabId3 = browserTabPool3.stampTabId(browserActionResultCopy.copy((254 & 1) != 0 ? browserActionResultCopy.text : null, (254 & 2) != 0 ? browserActionResultCopy.success : false, (254 & 4) != 0 ? browserActionResultCopy.base64Image : null, (254 & 8) != 0 ? browserActionResultCopy.imageFilePath : null, (254 & 16) != 0 ? browserActionResultCopy.fetchedFileData : null, (254 & 32) != 0 ? browserActionResultCopy.fetchedFileName : null, (254 & 64) != 0 ? browserActionResultCopy.pageURL : tab2.getManager().getCurrentURL().getValue(), (254 & 128) != 0 ? browserActionResultCopy.tabId : null), tab2.getId());
                    tab2.setLastActivityDate(new Date());
                    if (z5) {
                        browserTabPool3.armImplicitGraceRelease(tab2);
                    } else {
                        inUseGraceJob4 = tab2.getInUseGraceJob();
                        if (inUseGraceJob4 != null) {
                            Job.DefaultImpls.cancel$default(inUseGraceJob4, (CancellationException) null, 1, (Object) null);
                        }
                        tab2.setInUseGraceJob(null);
                        tab2.setInUse(z3);
                    }
                    browserTabPool3.updateTabs();
                    browserTabPool3.saveState();
                    return browserActionResultStampTabId3;
                } catch (Throwable th5) {
                    th = th5;
                    r8 = 0;
                    r7 = 1;
                    z3 = false;
                    r4 = tab3;
                    r6 = browserTabPool6;
                }
                r4.setLastActivityDate(new Date());
                if (z4) {
                    inUseGraceJob = r4.getInUseGraceJob();
                    if (inUseGraceJob != null) {
                        Job.DefaultImpls.cancel$default(inUseGraceJob, (CancellationException) r8, (int) r7, (Object) r8);
                    }
                    r4.setInUseGraceJob(r8);
                    r4.setInUse(z3);
                } else {
                    r6.armImplicitGraceRelease(r4);
                }
                r6.updateTabs();
                r6.saveState();
                throw th;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static /* synthetic */ Object runAcquiredAction$default(BrowserTabPool browserTabPool, BrowserActionInput browserActionInput, boolean z, Integer num, String str, Continuation continuation, int i, Object obj) {
        Integer num2;
        String str2;
        if ((i & 4) == 0) {
            num2 = num;
        } else {
            num2 = null;
        }
        if ((i & 8) == 0) {
            str2 = str;
        } else {
            str2 = null;
        }
        return browserTabPool.runAcquiredAction(browserActionInput, z, num2, str2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runAcquiredAction$lambda$27(Tab $tab, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        $tab.getManager().markWedged(reason);
        return Unit.INSTANCE;
    }

    private final String withRebuildNote(String note, String text) {
        return note == null ? text : note + StringUtils.LF + text;
    }

    private final BrowserActionResult stampTabId(BrowserActionResult result, int targetId) {
        String text;
        boolean z = false;
        boolean needsLine = !StringsKt.contains$default((CharSequence) result.getText(), (CharSequence) "tab_id:", false, 2, (Object) null);
        if (needsLine) {
            boolean z2 = result.getText().length() > 0;
            String str = StringUtils.LF;
            if (z2 && !StringsKt.endsWith$default(result.getText(), StringUtils.LF, false, 2, (Object) null)) {
                z = true;
            }
            boolean needsNewline = z;
            String text2 = result.getText();
            if (!needsNewline) {
                str = "";
            }
            text = text2 + str + "  tab_id: " + targetId;
        } else {
            text = result.getText();
        }
        return result.copy((254 & 1) != 0 ? result.text : text, (254 & 2) != 0 ? result.success : false, (254 & 4) != 0 ? result.base64Image : null, (254 & 8) != 0 ? result.imageFilePath : null, (254 & 16) != 0 ? result.fetchedFileData : null, (254 & 32) != 0 ? result.fetchedFileName : null, (254 & 64) != 0 ? result.pageURL : null, (254 & 128) != 0 ? result.tabId : Integer.valueOf(targetId));
    }

    private final void armImplicitGraceRelease(Tab tab) {
        tab.setInUse(true);
        Job inUseGraceJob = tab.getInUseGraceJob();
        if (inUseGraceJob != null) {
            Job.DefaultImpls.cancel$default(inUseGraceJob, (CancellationException) null, 1, (Object) null);
        }
        tab.setInUseGraceJob(BuildersKt__Builders_commonKt.launch$default(this.evictionScope, null, null, new AnonymousClass1(tab, this, null), 3, null));
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserTabPool$armImplicitGraceRelease$1, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool$armImplicitGraceRelease$1", f = "BrowserTabPool.kt", i = {}, l = {997, DescriptorProtos.Edition.EDITION_PROTO2_VALUE}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Tab $tab;
        int label;
        final /* synthetic */ BrowserTabPool this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Tab tab, BrowserTabPool browserTabPool, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$tab = tab;
            this.this$0 = browserTabPool;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$tab, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0049 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(15000L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.label = 2;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new C01791(this.$tab, this.this$0, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    this.label = 2;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new C01791(this.$tab, this.this$0, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.browser.BrowserTabPool$armImplicitGraceRelease$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: BrowserTabPool.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool$armImplicitGraceRelease$1$1", f = "BrowserTabPool.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Tab $tab;
            int label;
            final /* synthetic */ BrowserTabPool this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01791(Tab tab, BrowserTabPool browserTabPool, Continuation<? super C01791> continuation) {
                super(2, continuation);
                this.$tab = tab;
                this.this$0 = browserTabPool;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01791(this.$tab, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.$tab.setInUse(false);
                        this.$tab.setInUseGraceJob(null);
                        this.$tab.setLastActivityDate(new Date());
                        this.this$0.updateTabs();
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    static /* synthetic */ Object acquireTab$default(BrowserTabPool browserTabPool, Integer num, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return browserTabPool.acquireTab(num, str, continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserTabPool$acquireTab$2, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/browser/BrowserTabPool$Tab;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool$acquireTab$2", f = "BrowserTabPool.kt", i = {0, 0, 1}, l = {1074, 1116}, m = "invokeSuspend", n = {"waitDeadline", "waited", "tab"}, s = {"J$0", "J$1", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Tab>, Object> {
        final /* synthetic */ String $owner;
        final /* synthetic */ Integer $requestedTabId;
        long J$0;
        long J$1;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Integer num, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$requestedTabId = num;
            this.$owner = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserTabPool.this.new AnonymousClass2(this.$requestedTabId, this.$owner, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Tab> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:126:0x0186 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:35:0x009e  */
        /* JADX WARN: Code duplicated, block: B:72:0x012f  */
        /* JADX WARN: Code duplicated, block: B:74:0x013e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:78:0x0163  */
        /* JADX WARN: Code duplicated, block: B:80:0x0173  */
        /* JADX WARN: Code duplicated, block: B:83:0x017f  */
        /* JADX WARN: Code duplicated, block: B:90:0x018b  */
        /* JADX WARN: Code duplicated, block: B:93:0x01a2  */
        /* JADX WARN: Code duplicated, block: B:94:0x01a5  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x013c -> B:75:0x013f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r26) {
            /*
                Method dump skipped, instruction units count: 628
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.browser.BrowserTabPool.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object acquireTab(Integer requestedTabId, String owner, Continuation<? super Tab> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(requestedTabId, owner, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:91:0x0348  */
    /* JADX WARN: Code duplicated, block: B:92:0x034b  */
    public final Integer dropAndRebuildUnusableTabs(Integer requestedTabId) {
        boolean z;
        Integer replacementForRequested;
        Iterator it;
        String str;
        String str2;
        Iterable $this$filter$iv = this._tabs.getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((Tab) element$iv$iv).getManager().isUnusable()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List bad = (List) destination$iv$iv;
        String str3 = null;
        if (bad.isEmpty()) {
            return null;
        }
        Log.w(TAG, "acquireTab: dropping " + bad.size() + " unusable tab(s) " + CollectionsKt.joinToString$default(bad, null, "(", ")", 0, null, new Function1() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BrowserTabPool.dropAndRebuildUnusableTabs$lambda$31((BrowserTabPool.Tab) obj);
            }
        }, 25, null));
        List $this$map$iv = bad;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv2.add(Integer.valueOf(((Tab) item$iv$iv).getId()));
        }
        Set badIds = CollectionsKt.toSet((List) destination$iv$iv2);
        Iterable $this$filterNot$iv = this._tabs.getValue();
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterNot$iv) {
            if (!badIds.contains(Integer.valueOf(((Tab) element$iv$iv2).getId()))) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        List<Tab> mutableList = CollectionsKt.toMutableList(destination$iv$iv3);
        this._tabs.setValue(CollectionsKt.toList(mutableList));
        Integer replacementForRequested2 = null;
        Iterator it2 = bad.iterator();
        while (it2.hasNext()) {
            final Tab dead = (Tab) it2.next();
            String value = dead.getManager().getCurrentURL().getValue();
            String it3 = value;
            if (!((it3.length() > 0) && !Intrinsics.areEqual(it3, "about:blank"))) {
                value = str3;
            }
            String url = value;
            String owner = this.tabOwner.get(Integer.valueOf(dead.getId()));
            boolean wasSelected = this._selectedTabId.getValue().intValue() == dead.getId();
            Map<String, Integer> map = this.lastTabByOwner;
            LinkedHashMap result$iv = new LinkedHashMap();
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                if ((entry.getValue().intValue() == dead.getId() ? 1 : 0) != 0) {
                    result$iv.put(entry.getKey(), entry.getValue());
                }
            }
            List pointingOwners = CollectionsKt.toList(result$iv.keySet());
            String cause = dead.getManager().getIsRendererDead() ? "crashed (its renderer process died)" : "stopped responding";
            releaseTabResources(dead);
            this.tabOwner.remove(Integer.valueOf(dead.getId()));
            CollectionsKt.removeAll(this.lastTabByOwner.entrySet(), new Function1() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(BrowserTabPool.dropAndRebuildUnusableTabs$lambda$36(dead, (Map.Entry) obj));
                }
            });
            this.savedURLs.remove(Integer.valueOf(dead.getId()));
            int id = dead.getId();
            if ((requestedTabId != null && id == requestedTabId.intValue()) || wasSelected) {
                Tab fresh = createTab(mutableList, url, owner);
                if (fresh == null) {
                    Log.w(TAG, "acquireTab: could not rebuild tab " + dead.getId() + " (no slot)");
                } else {
                    List bad2 = bad;
                    Set badIds2 = badIds;
                    if (owner != null) {
                        this.tabOwner.put(Integer.valueOf(fresh.getId()), owner);
                    }
                    List $this$forEach$iv = pointingOwners;
                    int $i$f$forEach = 0;
                    for (Object element$iv : $this$forEach$iv) {
                        this.lastTabByOwner.put((String) element$iv, Integer.valueOf(fresh.getId()));
                        $this$forEach$iv = $this$forEach$iv;
                        $i$f$forEach = $i$f$forEach;
                        pointingOwners = pointingOwners;
                    }
                    if (wasSelected) {
                        this._selectedTabId.setValue(Integer.valueOf(fresh.getId()));
                    }
                    int id2 = dead.getId();
                    if (requestedTabId != null && id2 == requestedTabId.intValue()) {
                        replacementForRequested2 = Integer.valueOf(fresh.getId());
                    }
                    ConcurrentHashMap<Integer, String> concurrentHashMap = this.rebuildNotices;
                    Integer numValueOf = Integer.valueOf(fresh.getId());
                    int id3 = dead.getId();
                    int id4 = fresh.getId();
                    if (url != null) {
                        replacementForRequested = replacementForRequested2;
                        it = it2;
                        str = "; page reloaded from " + url;
                        if (str == null) {
                        }
                        concurrentHashMap.put(numValueOf, "[Tab rebuilt] Browser tab " + id3 + StringUtils.SPACE + cause + " and was rebuilt as tab " + id4 + str + ". Earlier element references and page state are gone — re-locate elements before interacting, and use tab_id " + fresh.getId() + " from now on.");
                        int id5 = dead.getId();
                        int id6 = fresh.getId();
                        if (url == null) {
                            str2 = VoiceRole.NONE;
                        } else {
                            str2 = url;
                        }
                        Log.i(TAG, "acquireTab: rebuilt tab " + id5 + " as " + id6 + " (url=" + str2 + ")");
                        bad = bad2;
                        badIds = badIds2;
                        replacementForRequested2 = replacementForRequested;
                        it2 = it;
                        str3 = null;
                    } else {
                        replacementForRequested = replacementForRequested2;
                        it = it2;
                    }
                    str = "; it had no page to reload";
                    concurrentHashMap.put(numValueOf, "[Tab rebuilt] Browser tab " + id3 + StringUtils.SPACE + cause + " and was rebuilt as tab " + id4 + str + ". Earlier element references and page state are gone — re-locate elements before interacting, and use tab_id " + fresh.getId() + " from now on.");
                    int id7 = dead.getId();
                    int id8 = fresh.getId();
                    if (url == null) {
                        str2 = VoiceRole.NONE;
                    } else {
                        str2 = url;
                    }
                    Log.i(TAG, "acquireTab: rebuilt tab " + id7 + " as " + id8 + " (url=" + str2 + ")");
                    bad = bad2;
                    badIds = badIds2;
                    replacementForRequested2 = replacementForRequested;
                    it2 = it;
                    str3 = null;
                }
            }
            bad = bad;
            badIds = badIds;
            str3 = null;
        }
        if (!mutableList.isEmpty()) {
            List<Tab> $this$none$iv = mutableList;
            if (!($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
                Iterator it4 = $this$none$iv.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        Object element$iv2 = it4.next();
                        if (((Tab) element$iv2).getId() == this._selectedTabId.getValue().intValue()) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                this._selectedTabId.setValue(Integer.valueOf(((Tab) CollectionsKt.first((List) mutableList)).getId()));
            }
        }
        saveState();
        return replacementForRequested2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence dropAndRebuildUnusableTabs$lambda$31(Tab it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId() + ":" + (it.getManager().getIsRendererDead() ? "renderer-gone" : "unresponsive");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dropAndRebuildUnusableTabs$lambda$36(Tab $dead, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Integer num = (Integer) it.getValue();
        return num != null && num.intValue() == $dead.getId();
    }

    static /* synthetic */ Tab createTab$default(BrowserTabPool browserTabPool, List list, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return browserTabPool.createTab(list, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Tab createTab(List<Tab> tabs, String url, String owner) {
        if (tabs.size() >= effectiveMaxTabs(owner)) {
            return null;
        }
        if (!BrowserTabPoolRegistry.INSTANCE.requestSlot(this)) {
            Log.i(TAG, "Registry denied a global tab slot (cap 8)");
            return null;
        }
        syncGlobalDefaultsFromStore();
        int id = this.nextTabId;
        this.nextTabId = id + 1;
        WebView webView = new WebView(this.context);
        final BrowserUseManager manager = new BrowserUseManager(webView, getUserAgentProfile(), new Function0() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.sessionId;
            }
        }, this.context.getApplicationContext());
        if (getUserAgentProfile() == UserAgentProfile.CUSTOM) {
            String str = this.customUserAgentString;
            if (!(str == null || str.length() == 0)) {
                manager.setUserAgent(getUserAgentProfile(), this.customUserAgentString);
            }
        }
        Pair<Integer, Integer> pairResolvedViewportSize = resolvedViewportSize();
        int vpW = pairResolvedViewportSize.component1().intValue();
        int vpH = pairResolvedViewportSize.component2().intValue();
        manager.applyViewport(vpW, vpH);
        manager.setViewportOverride(new Function0() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.customViewportOverride();
            }
        });
        manager.setOnNewWindow(new Function1() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BrowserTabPool.createTab$lambda$42(this.f$0, (Message) obj);
            }
        });
        manager.setOnCloseWindow(new Function0() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BrowserTabPool.createTab$lambda$43(this.f$0, manager);
            }
        });
        wireDownloadHandlers(manager);
        Tab tab = new Tab(id, manager, false, null, false, null, 60, null);
        tabs.add(tab);
        this._tabs.setValue(CollectionsKt.toList(tabs));
        String loadUrl = url == null ? this.savedURLs.remove(Integer.valueOf(id)) : url;
        if (loadUrl != null) {
            manager.loadURL(loadUrl);
        } else {
            tab.setNeedsInitialBlankPage(true);
        }
        Log.i(TAG, "Created tab " + id + " (total: " + tabs.size() + ")");
        return tab;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createTab$lambda$42(BrowserTabPool this$0, Message resultMsg) {
        Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
        this$0.handleNewWindow(resultMsg);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createTab$lambda$43(BrowserTabPool this$0, BrowserUseManager $manager) {
        this$0.handleCloseWindow($manager);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserTabPool$newTab$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/browser/BrowserActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool$newTab$2", f = "BrowserTabPool.kt", i = {0}, l = {1312}, m = "invokeSuspend", n = {"tab"}, s = {"L$0"})
    static final class C14442 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BrowserActionResult>, Object> {
        final /* synthetic */ String $owner;
        final /* synthetic */ String $url;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14442(String str, String str2, Continuation<? super C14442> continuation) {
            super(2, continuation);
            this.$owner = str;
            this.$url = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserTabPool.this.new C14442(this.$owner, this.$url, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BrowserActionResult> continuation) {
            return ((C14442) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:44:0x0171  */
        /* JADX WARN: Code duplicated, block: B:45:0x0187  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Tab tab;
            Object $result2;
            Tab tab2;
            String str;
            String str2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    List currentTabs = CollectionsKt.toMutableList((Collection) BrowserTabPool.this._tabs.getValue());
                    if (this.$owner != null && !BrowserTabPool.this.isPrivileged(this.$owner)) {
                        List<Integer> listTabIdsOwnedBy$app_githubDebug = BrowserTabPool.this.tabIdsOwnedBy$app_githubDebug(this.$owner);
                        if (listTabIdsOwnedBy$app_githubDebug.size() >= BrowserTabPool.this.agentTabQuota) {
                            return BrowserActionResult.INSTANCE.error("You already have " + listTabIdsOwnedBy$app_githubDebug.size() + " tab(s) (limit " + BrowserTabPool.this.agentTabQuota + " per agent). Reuse tab id(s) " + CollectionsKt.joinToString$default(listTabIdsOwnedBy$app_githubDebug, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null) + " — navigate them to the next page — or close_tab one of yours first.");
                        }
                    }
                    int ceiling = BrowserTabPool.this.effectiveMaxTabs(this.$owner);
                    if (currentTabs.size() < ceiling) {
                        tab = BrowserTabPool.this.createTab(currentTabs, this.$url, this.$owner);
                        if (tab == null) {
                            BrowserActionResult.Companion companion = BrowserActionResult.INSTANCE;
                            if (currentTabs.size() < ceiling) {
                                str = "Cannot open another browser tab: the device-wide limit of 8 is reached and every other tab is busy. Reuse one of your existing tabs (list_tabs) or close_tab one first.";
                            } else {
                                str = "Failed to create new tab";
                            }
                            return companion.error(str);
                        }
                        if (this.$owner != null && !BrowserTabPool.this.isPrivileged(this.$owner)) {
                            BrowserTabPool.this.tabOwner.put(Boxing.boxInt(tab.getId()), this.$owner);
                            BrowserTabPool.this.lastTabByOwner.put(this.$owner, Boxing.boxInt(tab.getId()));
                        }
                        if (BrowserTabPool.this.isPrivileged(this.$owner)) {
                            BrowserTabPool.this._selectedTabId.setValue(Boxing.boxInt(tab.getId()));
                        }
                        if (tab.getNeedsInitialBlankPage()) {
                            tab.setNeedsInitialBlankPage(false);
                            this.L$0 = tab;
                            this.label = 1;
                            if (tab.getManager().loadBlankPage(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result2 = $result;
                            tab2 = tab;
                            tab = tab2;
                        }
                        BrowserTabPool.this.saveState();
                        int id = tab.getId();
                        if (this.$url != null) {
                            str2 = " at " + this.$url;
                        } else {
                            str2 = "";
                        }
                        return new BrowserActionResult("Opened new tab " + id + str2 + ". Use tab_id: " + tab.getId() + " to target this tab.", false, null, null, null, null, null, Boxing.boxInt(tab.getId()), 126, null);
                    }
                    return BrowserActionResult.INSTANCE.error("Maximum " + ceiling + " tabs reached");
                case 1:
                    $result2 = $result;
                    tab2 = (Tab) this.L$0;
                    ResultKt.throwOnFailure($result2);
                    tab = tab2;
                    BrowserTabPool.this.saveState();
                    int id2 = tab.getId();
                    if (this.$url != null) {
                        str2 = " at " + this.$url;
                    } else {
                        str2 = "";
                    }
                    return new BrowserActionResult("Opened new tab " + id2 + str2 + ". Use tab_id: " + tab.getId() + " to target this tab.", false, null, null, null, null, null, Boxing.boxInt(tab.getId()), 126, null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object newTab(String url, String owner, Continuation<? super BrowserActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C14442(owner, url, null), continuation);
    }

    static /* synthetic */ Object newTab$default(BrowserTabPool browserTabPool, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return browserTabPool.newTab(str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0010 A[PHI: r0
      0x0010: PHI (r0v8 java.lang.Integer) = (r0v1 java.lang.Integer), (r0v4 java.lang.Integer) binds: [B:8:0x000e, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    public final Integer resolveCloseTarget$app_githubDebug(Integer tabId, String owner) {
        int iIntValue;
        if (isPrivileged(owner) || tabId != null) {
            return tabId;
        }
        Integer numPreferredTab = preferredTab(owner);
        if (numPreferredTab != null) {
            iIntValue = numPreferredTab.intValue();
        } else {
            Intrinsics.checkNotNull(owner);
            numPreferredTab = (Integer) CollectionsKt.firstOrNull((List) tabIdsOwnedBy$app_githubDebug(owner));
            if (numPreferredTab != null) {
                iIntValue = numPreferredTab.intValue();
            } else {
                iIntValue = -1;
            }
        }
        return Integer.valueOf(iIntValue);
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserTabPool$closeTab$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/browser/BrowserActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool$closeTab$2", f = "BrowserTabPool.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14382 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BrowserActionResult>, Object> {
        final /* synthetic */ Integer $tabId;
        int label;
        final /* synthetic */ BrowserTabPool this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14382(Integer num, BrowserTabPool browserTabPool, Continuation<? super C14382> continuation) {
            super(2, continuation);
            this.$tabId = num;
            this.this$0 = browserTabPool;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14382(this.$tabId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BrowserActionResult> continuation) {
            return ((C14382) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Integer num = this.$tabId;
                    final int id = num != null ? num.intValue() : ((Number) this.this$0._selectedTabId.getValue()).intValue();
                    List currentTabs = CollectionsKt.toMutableList((Collection) this.this$0._tabs.getValue());
                    int index$iv = 0;
                    Iterator it = currentTabs.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object item$iv = it.next();
                            Tab it2 = (Tab) item$iv;
                            if (!(it2.getId() == id)) {
                                index$iv++;
                            }
                        } else {
                            index$iv = -1;
                        }
                    }
                    int idx = index$iv;
                    if (idx < 0) {
                        return BrowserActionResult.INSTANCE.error("Tab " + id + " not found");
                    }
                    Tab closing = (Tab) currentTabs.remove(idx);
                    this.this$0._tabs.setValue(currentTabs);
                    this.this$0.releaseTabResources(closing);
                    this.this$0.tabOwner.remove(Boxing.boxInt(id));
                    CollectionsKt.removeAll(this.this$0.lastTabByOwner.entrySet(), new Function1() { // from class: com.openminis.app.browser.BrowserTabPool$closeTab$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(BrowserTabPool.C14382.invokeSuspend$lambda$1(id, (Map.Entry) obj2));
                        }
                    });
                    if (!currentTabs.isEmpty() && ((Number) this.this$0._selectedTabId.getValue()).intValue() == id) {
                        this.this$0._selectedTabId.setValue(Boxing.boxInt(((Tab) CollectionsKt.first(currentTabs)).getId()));
                    }
                    this.this$0.saveState();
                    return new BrowserActionResult("Closed tab " + id, false, null, null, null, null, null, null, 254, null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$1(int $id, Map.Entry it) {
            Integer num = (Integer) it.getValue();
            return num != null && num.intValue() == $id;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object closeTab(Integer tabId, Continuation<? super BrowserActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C14382(tabId, this, null), continuation);
    }

    static /* synthetic */ BrowserActionResult listTabs$default(BrowserTabPool browserTabPool, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return browserTabPool.listTabs(str);
    }

    private final BrowserActionResult listTabs(String owner) {
        Iterable $this$filter$iv;
        BrowserTabPool browserTabPool = this;
        if (isPrivileged(owner)) {
            $this$filter$iv = (List) browserTabPool._tabs.getValue();
        } else {
            Iterable $this$filter$iv2 = browserTabPool._tabs.getValue();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv2) {
                Tab it = (Tab) element$iv$iv;
                if (Intrinsics.areEqual(browserTabPool.tabOwner.get(Integer.valueOf(it.getId())), owner)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            $this$filter$iv = (List) destination$iv$iv;
        }
        Iterable $this$map$iv = $this$filter$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Tab tab = (Tab) item$iv$iv;
            String marker = tab.getId() == browserTabPool._selectedTabId.getValue().intValue() ? ProxyConfig.MATCH_ALL_SCHEMES : StringUtils.SPACE;
            String value = tab.getManager().getPageTitle().getValue();
            if (value.length() == 0) {
                value = "(blank)";
            }
            String title = value;
            String value2 = tab.getManager().getCurrentURL().getValue();
            if (value2.length() == 0) {
                value2 = "about:blank";
            }
            String url = value2;
            Iterable visible = $this$filter$iv;
            destination$iv$iv2.add(marker + " Tab " + tab.getId() + ": " + title + " — " + url);
            browserTabPool = this;
            $this$filter$iv = visible;
        }
        List lines = (List) destination$iv$iv2;
        if (lines.isEmpty()) {
            return new BrowserActionResult(isPrivileged(owner) ? "No open tabs" : "You have no tabs open. Use action: new_tab to open one.", false, null, null, null, null, null, null, 254, null);
        }
        return new BrowserActionResult(CollectionsKt.joinToString$default(lines, StringUtils.LF, null, null, 0, null, null, 62, null), false, null, null, null, null, null, null, 254, null);
    }

    private final void handleNewWindow(Message resultMsg) {
        List<Tab> mutableList = CollectionsKt.toMutableList((Collection) this._tabs.getValue());
        if (mutableList.size() >= 3) {
            Log.w(TAG, "window.open rejected: max tabs reached");
            return;
        }
        syncGlobalDefaultsFromStore();
        int id = this.nextTabId;
        this.nextTabId = id + 1;
        WebView newWebView = new WebView(this.context);
        final BrowserUseManager manager = new BrowserUseManager(newWebView, getUserAgentProfile(), new Function0() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.sessionId;
            }
        }, this.context.getApplicationContext());
        if (getUserAgentProfile() == UserAgentProfile.CUSTOM) {
            String str = this.customUserAgentString;
            if (!(str == null || str.length() == 0)) {
                manager.setUserAgent(getUserAgentProfile(), this.customUserAgentString);
            }
        }
        Pair<Integer, Integer> pairResolvedViewportSize = resolvedViewportSize();
        int vpW = pairResolvedViewportSize.component1().intValue();
        int vpH = pairResolvedViewportSize.component2().intValue();
        manager.applyViewport(vpW, vpH);
        manager.setViewportOverride(new Function0() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.customViewportOverride();
            }
        });
        manager.setOnNewWindow(new Function1() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BrowserTabPool.handleNewWindow$lambda$50(this.f$0, (Message) obj);
            }
        });
        manager.setOnCloseWindow(new Function0() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BrowserTabPool.handleNewWindow$lambda$51(this.f$0, manager);
            }
        });
        wireDownloadHandlers(manager);
        Tab tab = new Tab(id, manager, false, null, false, null, 60, null);
        mutableList.add(tab);
        this._tabs.setValue(mutableList);
        this._selectedTabId.setValue(Integer.valueOf(id));
        Object obj = resultMsg.obj;
        WebView.WebViewTransport transport = obj instanceof WebView.WebViewTransport ? (WebView.WebViewTransport) obj : null;
        if (transport != null) {
            transport.setWebView(newWebView);
        }
        resultMsg.sendToTarget();
        Log.i(TAG, "window.open → created tab " + id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleNewWindow$lambda$50(BrowserTabPool this$0, Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this$0.handleNewWindow(msg);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleNewWindow$lambda$51(BrowserTabPool this$0, BrowserUseManager $manager) {
        this$0.handleCloseWindow($manager);
        return Unit.INSTANCE;
    }

    private final void handleCloseWindow(BrowserUseManager manager) {
        List<Tab> mutableList = CollectionsKt.toMutableList((Collection) this._tabs.getValue());
        int index$iv = 0;
        Iterator<Tab> it = mutableList.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                Tab it2 = (Tab) item$iv;
                if (it2.getManager() == manager) {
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
            final Tab closing = mutableList.remove(idx);
            int closedId = closing.getId();
            this._tabs.setValue(mutableList);
            if (this._selectedTabId.getValue().intValue() == closedId && !mutableList.isEmpty()) {
                this._selectedTabId.setValue(Integer.valueOf(((Tab) CollectionsKt.first((List) mutableList)).getId()));
            }
            closing.getManager().getWebView().post(new Runnable() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.releaseTabResources(closing);
                }
            });
            Log.i(TAG, "window.close → removed tab " + closedId);
        }
    }

    public final void selectTab(int id) {
        Iterable $this$any$iv = this._tabs.getValue();
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                Tab it = (Tab) element$iv;
                if (it.getId() == id) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            this._selectedTabId.setValue(Integer.valueOf(id));
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserTabPool$newTabFromUI$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/browser/BrowserTabPool$Tab;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool$newTabFromUI$2", f = "BrowserTabPool.kt", i = {0}, l = {1466}, m = "invokeSuspend", n = {"tab"}, s = {"L$0"})
    static final class C14452 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Tab>, Object> {
        Object L$0;
        int label;

        C14452(Continuation<? super C14452> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserTabPool.this.new C14452(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Tab> continuation) {
            return ((C14452) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Tab tab;
            Tab tab2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    List currentTabs = CollectionsKt.toMutableList((Collection) BrowserTabPool.this._tabs.getValue());
                    if (currentTabs.size() >= 3 || (tab = BrowserTabPool.createTab$default(BrowserTabPool.this, currentTabs, null, null, 6, null)) == null) {
                        return null;
                    }
                    BrowserTabPool.this._selectedTabId.setValue(Boxing.boxInt(tab.getId()));
                    if (tab.getNeedsInitialBlankPage()) {
                        tab.setNeedsInitialBlankPage(false);
                        this.L$0 = tab;
                        this.label = 1;
                        if (tab.getManager().loadBlankPage(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        tab2 = tab;
                        tab = tab2;
                    }
                    BrowserTabPool.this.saveState();
                    return tab;
                case 1:
                    tab2 = (Tab) this.L$0;
                    ResultKt.throwOnFailure($result);
                    tab = tab2;
                    BrowserTabPool.this.saveState();
                    return tab;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object newTabFromUI(Continuation<? super Tab> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C14452(null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserTabPool$closeTabFromUI$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool$closeTabFromUI$2", f = "BrowserTabPool.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14392 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $tabId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14392(int i, Continuation<? super C14392> continuation) {
            super(2, continuation);
            this.$tabId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserTabPool.this.new C14392(this.$tabId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14392) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    List currentTabs = CollectionsKt.toMutableList((Collection) BrowserTabPool.this._tabs.getValue());
                    int i = this.$tabId;
                    int index$iv = 0;
                    Iterator it = currentTabs.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object item$iv = it.next();
                            Tab it2 = (Tab) item$iv;
                            if (!(it2.getId() == i)) {
                                index$iv++;
                            }
                        } else {
                            index$iv = -1;
                        }
                    }
                    int idx = index$iv;
                    if (idx < 0) {
                        return Unit.INSTANCE;
                    }
                    Tab closing = (Tab) currentTabs.remove(idx);
                    BrowserTabPool.this._tabs.setValue(currentTabs);
                    BrowserTabPool.this.releaseTabResources(closing);
                    if (((Number) BrowserTabPool.this._selectedTabId.getValue()).intValue() == this.$tabId && !currentTabs.isEmpty()) {
                        BrowserTabPool.this._selectedTabId.setValue(Boxing.boxInt(((Tab) CollectionsKt.first(currentTabs)).getId()));
                    }
                    BrowserTabPool.this.saveState();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object closeTabFromUI(int tabId, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C14392(tabId, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Tab selectOrCreateTabForURL(String url) {
        Object element$iv;
        Tab it;
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt.isBlank(url)) {
            return (Tab) CollectionsKt.firstOrNull((List) this._tabs.getValue());
        }
        String target = normalizeUrlForMatch(url);
        List currentTabs = CollectionsKt.toMutableList((Collection) this._tabs.getValue());
        List $this$firstOrNull$iv = currentTabs;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (Tab) element$iv;
        } while (!Intrinsics.areEqual(normalizeUrlForMatch(it.getManager().getCurrentURL().getValue()), target));
        Tab match = (Tab) element$iv;
        if (match != null) {
            this._selectedTabId.setValue(Integer.valueOf(match.getId()));
            match.setLastActivityDate(new Date());
            updateTabs();
            return match;
        }
        Tab tab = createTab$default(this, currentTabs, url, null, 4, null);
        if (tab == null) {
            return null;
        }
        this._selectedTabId.setValue(Integer.valueOf(tab.getId()));
        saveState();
        return tab;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    private final String normalizeUrlForMatch(String raw) {
        String scheme;
        String lowerCase;
        String str = "";
        if (raw.length() == 0) {
            return "";
        }
        try {
            Uri uri = Uri.parse(raw);
            String scheme2 = uri.getScheme();
            if (scheme2 != null) {
                scheme = scheme2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(scheme, "toLowerCase(...)");
                if (scheme == null) {
                    scheme = "";
                }
            } else {
                scheme = "";
            }
            String host = uri.getHost();
            if (host != null) {
                lowerCase = host.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null) {
                    lowerCase = "";
                }
            } else {
                lowerCase = "";
            }
            String host2 = lowerCase;
            String path = uri.getPath();
            if (path != null) {
                str = path;
            }
            String path2 = StringsKt.trimEnd(str, IOUtils.DIR_SEPARATOR_UNIX);
            return scheme + "://" + host2 + path2;
        } catch (Exception e) {
            return StringsKt.trimEnd(raw, IOUtils.DIR_SEPARATOR_UNIX);
        }
    }

    public final Tab ensureTabForUI() {
        List currentTabs = CollectionsKt.toMutableList((Collection) this._tabs.getValue());
        Tab existing = (Tab) CollectionsKt.firstOrNull(currentTabs);
        if (existing != null) {
            if (this._selectedTabId.getValue().intValue() != existing.getId()) {
                List $this$none$iv = currentTabs;
                boolean z = true;
                if (!($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
                    for (Object element$iv : $this$none$iv) {
                        Tab it = (Tab) element$iv;
                        if (it.getId() == this._selectedTabId.getValue().intValue()) {
                            z = false;
                            break;
                        }
                    }
                }
                if (z) {
                    this._selectedTabId.setValue(Integer.valueOf(existing.getId()));
                }
            }
            return existing;
        }
        Tab tab = createTab$default(this, currentTabs, null, null, 6, null);
        Intrinsics.checkNotNull(tab);
        this._selectedTabId.setValue(Integer.valueOf(tab.getId()));
        saveState();
        return tab;
    }

    private final void syncGlobalDefaultsFromStore() {
        UserAgentProfile userAgentProfile;
        Object objM13175constructorimpl;
        SharedPreferences prefs = this.context.getSharedPreferences("browser_prefs", 0);
        String str = null;
        String profileName = prefs.getString("user_agent_profile", null);
        if (profileName != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                BrowserTabPool browserTabPool = this;
                objM13175constructorimpl = Result.m13175constructorimpl(UserAgentProfile.valueOf(profileName));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            userAgentProfile = (UserAgentProfile) objM13175constructorimpl;
        } else {
            userAgentProfile = null;
        }
        UserAgentProfile profile = userAgentProfile;
        if (profile != null) {
            this._userAgentProfile.setValue(profile);
        }
        String string = prefs.getString("custom_user_agent", null);
        if (string != null) {
            String str2 = string;
            if (!(str2.length() == 0)) {
                str = str2;
            }
            str = str;
        }
        this.customUserAgentString = str;
        this._customViewportWidth.setValue(Integer.valueOf(RangesKt.coerceAtLeast(prefs.getInt(PREF_GLOBAL_VIEWPORT_WIDTH, 0), 0)));
        this._customViewportHeight.setValue(Integer.valueOf(RangesKt.coerceAtLeast(prefs.getInt(PREF_GLOBAL_VIEWPORT_HEIGHT, 0), 0)));
    }

    public static /* synthetic */ void setUserAgentFromUI$default(BrowserTabPool browserTabPool, UserAgentProfile userAgentProfile, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        browserTabPool.setUserAgentFromUI(userAgentProfile, str);
    }

    public final void setUserAgentFromUI(UserAgentProfile profile, String customUA) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        setUserAgentProfile(profile);
        this.customUserAgentString = customUA;
    }

    public final void releaseAllTabsToUser() {
        MutableStateFlow<List<Tab>> mutableStateFlow = this._tabs;
        Iterable $this$map$iv = this._tabs.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Tab it = (Tab) item$iv$iv;
            destination$iv$iv.add(Tab.copy$default(it, 0, null, false, null, false, null, 59, null));
        }
        mutableStateFlow.setValue((List) destination$iv$iv);
        saveState();
    }

    public final void destroyAllTabs() {
        List<Tab> value = this._tabs.getValue();
        if (value.isEmpty()) {
            return;
        }
        this._tabs.setValue(CollectionsKt.emptyList());
        for (final Tab tab : value) {
            releaseTabResources(tab);
            this.tabOwner.remove(Integer.valueOf(tab.getId()));
            CollectionsKt.removeAll(this.lastTabByOwner.entrySet(), new Function1() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(BrowserTabPool.destroyAllTabs$lambda$61(tab, (Map.Entry) obj));
                }
            });
        }
        this.savedURLs.clear();
        saveState();
        Log.i(TAG, "destroyed " + value.size() + " tab(s) and released their WebViews");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean destroyAllTabs$lambda$61(Tab $tab, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Integer num = (Integer) it.getValue();
        return num != null && num.intValue() == $tab.getId();
    }

    public final void evictIdleTabs() {
        boolean z;
        long now = System.currentTimeMillis();
        List<Tab> mutableList = CollectionsKt.toMutableList((Collection) this._tabs.getValue());
        long timeoutMs = this.idleTimeoutMs;
        List<Tab> $this$filter$iv = mutableList;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Tab it = (Tab) element$iv$iv;
            if (!it.getInUse() && now - it.getLastActivityDate().getTime() >= timeoutMs) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List<Tab> toRemove = (List) destination$iv$iv;
        for (Tab tab : toRemove) {
            String url = tab.getManager().getCurrentURL().getValue();
            if (url.length() > 0) {
                this.savedURLs.put(Integer.valueOf(tab.getId()), url);
            }
            mutableList.remove(tab);
            releaseTabResources(tab);
            Log.i(TAG, "Evicted idle tab " + tab.getId());
        }
        if (!toRemove.isEmpty()) {
            this._tabs.setValue(mutableList);
            if (!mutableList.isEmpty()) {
                List<Tab> $this$none$iv = mutableList;
                if (!($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
                    Iterator it2 = $this$none$iv.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object element$iv = it2.next();
                            if (((Tab) element$iv).getId() == this._selectedTabId.getValue().intValue()) {
                                z = false;
                                break;
                            }
                        } else {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = true;
                }
                if (z) {
                    this._selectedTabId.setValue(Integer.valueOf(((Tab) CollectionsKt.first((List) mutableList)).getId()));
                }
            }
            saveState();
        }
    }

    private final String consumePreemptNotice(int id) {
        if (this.preemptedTabIds.remove(Integer.valueOf(id))) {
            return "Browser tab " + id + " was reclaimed under memory pressure (another session needed the slot). Please retry — the page URL was saved and will be restored.";
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releaseTabResources(Tab tab) {
        Job inUseGraceJob = tab.getInUseGraceJob();
        if (inUseGraceJob != null) {
            Job.DefaultImpls.cancel$default(inUseGraceJob, (CancellationException) null, 1, (Object) null);
        }
        tab.setInUseGraceJob(null);
        this.tabLocks.remove(Integer.valueOf(tab.getId()));
        try {
            WebView webView = tab.getManager().getWebView();
            webView.stopLoading();
            ViewParent parent = webView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(webView);
            }
            webView.loadUrl("about:blank");
            webView.destroy();
        } catch (Throwable t) {
            Log.w(TAG, "Tab " + tab.getId() + " teardown failed: " + t.getMessage());
        }
    }

    private final void forgetTab(final int id, List<Tab> remaining) {
        this.tabOwner.remove(Integer.valueOf(id));
        CollectionsKt.removeAll(this.lastTabByOwner.entrySet(), new Function1() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BrowserTabPool.forgetTab$lambda$64(id, (Map.Entry) obj));
            }
        });
        if (remaining.isEmpty()) {
            return;
        }
        List<Tab> $this$none$iv = remaining;
        boolean z = true;
        if (!($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
            for (Object element$iv : $this$none$iv) {
                Tab it = (Tab) element$iv;
                if (it.getId() == this._selectedTabId.getValue().intValue()) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            this._selectedTabId.setValue(Integer.valueOf(((Tab) CollectionsKt.first((List) remaining)).getId()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean forgetTab$lambda$64(int $id, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Integer num = (Integer) it.getValue();
        return num != null && num.intValue() == $id;
    }

    @Override // com.openminis.app.browser.BrowserTabPoolRegistry.RegistryPool
    public List<BrowserTabPoolRegistry.TabInfo> registrySnapshot() {
        Iterable $this$map$iv = this._tabs.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Tab it = (Tab) item$iv$iv;
            destination$iv$iv.add(new BrowserTabPoolRegistry.TabInfo(it.getId(), it.getInUse(), it.getLastActivityDate()));
        }
        return (List) destination$iv$iv;
    }

    @Override // com.openminis.app.browser.BrowserTabPoolRegistry.RegistryPool
    public void evictTabForRegistry(int id) {
        List<Tab> mutableList = CollectionsKt.toMutableList((Collection) this._tabs.getValue());
        int index$iv = 0;
        Iterator<Tab> it = mutableList.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                Tab it2 = (Tab) item$iv;
                if (it2.getId() == id) {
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
        if (idx < 0) {
            return;
        }
        Tab tab = mutableList.get(idx);
        if (tab.getInUse()) {
            return;
        }
        String url = tab.getManager().getCurrentURL().getValue();
        if (url.length() > 0) {
            this.savedURLs.put(Integer.valueOf(id), url);
        }
        mutableList.remove(idx);
        this._tabs.setValue(mutableList);
        releaseTabResources(tab);
        forgetTab(id, mutableList);
        saveState();
        Log.i(TAG, "Evicted tab " + id + " at registry request (url=" + StringsKt.take(url, 60) + ")");
    }

    @Override // com.openminis.app.browser.BrowserTabPoolRegistry.RegistryPool
    public void preemptTabForRegistry(int id) {
        List<Tab> mutableList = CollectionsKt.toMutableList((Collection) this._tabs.getValue());
        int index$iv = 0;
        Iterator<Tab> it = mutableList.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                Tab it2 = (Tab) item$iv;
                if (it2.getId() == id) {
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
        if (idx < 0) {
            return;
        }
        Tab tab = mutableList.get(idx);
        String url = tab.getManager().getCurrentURL().getValue();
        if (url.length() > 0) {
            this.savedURLs.put(Integer.valueOf(id), url);
        }
        mutableList.remove(idx);
        this._tabs.setValue(mutableList);
        releaseTabResources(tab);
        this.preemptedTabIds.add(Integer.valueOf(id));
        forgetTab(id, mutableList);
        saveState();
        Log.i(TAG, "Preempted in-use tab " + id + " at registry request (url=" + StringsKt.take(url, 60) + ")");
    }

    @Override // com.openminis.app.browser.BrowserTabPoolRegistry.RegistryPool
    public int evictAllIdleForMemoryPressure() {
        Tab it;
        List<Tab> mutableList = CollectionsKt.toMutableList((Collection) this._tabs.getValue());
        List<Tab> $this$filter$iv = mutableList;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Tab it2 = (Tab) element$iv$iv;
            if (!it2.getInUse()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List toRemove = (List) destination$iv$iv;
        boolean zIsEmpty = toRemove.isEmpty();
        boolean z = false;
        if (zIsEmpty) {
            return 0;
        }
        Iterator it3 = toRemove.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            final Tab tab = (Tab) it3.next();
            String url = tab.getManager().getCurrentURL().getValue();
            if (url.length() > 0) {
                this.savedURLs.put(Integer.valueOf(tab.getId()), url);
            }
            mutableList.remove(tab);
            releaseTabResources(tab);
            this.tabOwner.remove(Integer.valueOf(tab.getId()));
            CollectionsKt.removeAll(this.lastTabByOwner.entrySet(), new Function1() { // from class: com.openminis.app.browser.BrowserTabPool$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(BrowserTabPool.evictAllIdleForMemoryPressure$lambda$70(tab, (Map.Entry) obj));
                }
            });
        }
        this._tabs.setValue(mutableList);
        if (!mutableList.isEmpty()) {
            List<Tab> $this$none$iv = mutableList;
            if (($this$none$iv instanceof Collection) && $this$none$iv.isEmpty()) {
                z = true;
            } else {
                Iterator it4 = $this$none$iv.iterator();
                do {
                    if (!it4.hasNext()) {
                        z = true;
                        break;
                    }
                    Object element$iv = it4.next();
                    it = (Tab) element$iv;
                } while (!(it.getId() == this._selectedTabId.getValue().intValue()));
            }
            if (z) {
                this._selectedTabId.setValue(Integer.valueOf(((Tab) CollectionsKt.first((List) mutableList)).getId()));
            }
        }
        saveState();
        Log.i(TAG, "Evicted " + toRemove.size() + " idle tab(s) under memory pressure");
        return toRemove.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean evictAllIdleForMemoryPressure$lambda$70(Tab $tab, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Integer num = (Integer) it.getValue();
        return num != null && num.intValue() == $tab.getId();
    }

    public final Pair<Integer, Integer> resolvedViewportSize() {
        if (this._sessionViewportWidth.getValue().intValue() > 0 && this._sessionViewportHeight.getValue().intValue() > 0) {
            return TuplesKt.to(this._sessionViewportWidth.getValue(), this._sessionViewportHeight.getValue());
        }
        if (this._customViewportWidth.getValue().intValue() > 0 && this._customViewportHeight.getValue().intValue() > 0) {
            return TuplesKt.to(this._customViewportWidth.getValue(), this._customViewportHeight.getValue());
        }
        return getUserAgentProfile().getViewportSize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Integer, Integer> customViewportOverride() {
        if (this._sessionViewportWidth.getValue().intValue() > 0 && this._sessionViewportHeight.getValue().intValue() > 0) {
            return TuplesKt.to(this._sessionViewportWidth.getValue(), this._sessionViewportHeight.getValue());
        }
        if (this._customViewportWidth.getValue().intValue() > 0 && this._customViewportHeight.getValue().intValue() > 0) {
            return TuplesKt.to(this._customViewportWidth.getValue(), this._customViewportHeight.getValue());
        }
        return null;
    }

    public final boolean hasCustomViewport() {
        return (this._sessionViewportWidth.getValue().intValue() > 0 && this._sessionViewportHeight.getValue().intValue() > 0) || (this._customViewportWidth.getValue().intValue() > 0 && this._customViewportHeight.getValue().intValue() > 0);
    }

    public final Object setGlobalViewport(int width, int height, Continuation<? super Unit> continuation) {
        this._customViewportWidth.setValue(Boxing.boxInt(RangesKt.coerceAtLeast(width, 0)));
        this._customViewportHeight.setValue(Boxing.boxInt(RangesKt.coerceAtLeast(height, 0)));
        SharedPreferences prefs = this.context.getSharedPreferences("browser_prefs", 0);
        prefs.edit().putInt(PREF_GLOBAL_VIEWPORT_WIDTH, this._customViewportWidth.getValue().intValue()).putInt(PREF_GLOBAL_VIEWPORT_HEIGHT, this._customViewportHeight.getValue().intValue()).apply();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object setSessionViewport(int width, int height, Continuation<? super Unit> continuation) {
        C14491 c14491;
        BrowserTabPool browserTabPool;
        if (continuation instanceof C14491) {
            c14491 = (C14491) continuation;
            if ((c14491.label & Integer.MIN_VALUE) != 0) {
                c14491.label -= Integer.MIN_VALUE;
            } else {
                c14491 = new C14491(continuation);
            }
        } else {
            c14491 = new C14491(continuation);
        }
        Object $result = c14491.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14491.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this._sessionViewportWidth.setValue(Boxing.boxInt(RangesKt.coerceAtLeast(width, 0)));
                this._sessionViewportHeight.setValue(Boxing.boxInt(RangesKt.coerceAtLeast(height, 0)));
                c14491.L$0 = this;
                c14491.label = 1;
                if (applyViewportToAllTabs(c14491) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                browserTabPool = this;
                break;
                break;
            case 1:
                browserTabPool = (BrowserTabPool) c14491.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        browserTabPool.saveState();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object resetSessionViewport(Continuation<? super Unit> continuation) {
        C14471 c14471;
        BrowserTabPool browserTabPool;
        if (continuation instanceof C14471) {
            c14471 = (C14471) continuation;
            if ((c14471.label & Integer.MIN_VALUE) != 0) {
                c14471.label -= Integer.MIN_VALUE;
            } else {
                c14471 = new C14471(continuation);
            }
        } else {
            c14471 = new C14471(continuation);
        }
        Object $result = c14471.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14471.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this._sessionViewportWidth.setValue(Boxing.boxInt(0));
                this._sessionViewportHeight.setValue(Boxing.boxInt(0));
                c14471.L$0 = this;
                c14471.label = 1;
                if (applyViewportToAllTabs(c14471) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                browserTabPool = this;
                break;
                break;
            case 1:
                browserTabPool = (BrowserTabPool) c14471.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        browserTabPool.saveState();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserTabPool$applyViewportToAllTabs$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool$applyViewportToAllTabs$2", f = "BrowserTabPool.kt", i = {}, l = {1896}, m = "invokeSuspend", n = {}, s = {})
    static final class C14372 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Pair<Integer, Integer> $override;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14372(Pair<Integer, Integer> pair, Continuation<? super C14372> continuation) {
            super(2, continuation);
            this.$override = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserTabPool.this.new C14372(this.$override, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14372) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Iterator it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    it = ((List) BrowserTabPool.this._tabs.getValue()).iterator();
                    break;
                case 1:
                    it = (Iterator) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            while (it.hasNext()) {
                Tab tab = (Tab) it.next();
                Pair<Integer, Integer> viewportSize = this.$override;
                if (viewportSize == null) {
                    viewportSize = tab.getManager().getProfileFlow().getValue().getViewportSize();
                }
                int w = viewportSize.component1().intValue();
                int h = viewportSize.component2().intValue();
                tab.getManager().applyViewport(w, h);
                this.L$0 = it;
                this.label = 1;
                if (tab.getManager().reloadAndWait(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object applyViewportToAllTabs(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C14372(customViewportOverride(), null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserTabPool$handleSetViewport$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/browser/BrowserActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool$handleSetViewport$2", f = "BrowserTabPool.kt", i = {1, 1}, l = {1903, 1914}, m = "invokeSuspend", n = {"w", "h"}, s = {"L$0", "L$1"})
    static final class C14422 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BrowserActionResult>, Object> {
        final /* synthetic */ BrowserActionInput $input;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ BrowserTabPool this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14422(BrowserActionInput browserActionInput, BrowserTabPool browserTabPool, Continuation<? super C14422> continuation) {
            super(2, continuation);
            this.$input = browserActionInput;
            this.this$0 = browserTabPool;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14422(this.$input, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BrowserActionResult> continuation) {
            return ((C14422) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Integer w;
            Object $result2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (this.$input.getReset()) {
                        this.label = 1;
                        if (this.this$0.resetSessionViewport(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Pair<Integer, Integer> pairResolvedViewportSize = this.this$0.resolvedViewportSize();
                        return new BrowserActionResult("Viewport reset to default (" + pairResolvedViewportSize.component1().intValue() + "x" + pairResolvedViewportSize.component2().intValue() + ")", false, null, null, null, null, null, null, 254, null);
                    }
                    w = this.$input.getViewportWidth();
                    Integer h = this.$input.getViewportHeight();
                    if (w == null || h == null || w.intValue() <= 0 || h.intValue() <= 0) {
                        return BrowserActionResult.INSTANCE.error("set_viewport requires positive --width and --height, or --reset to restore defaults");
                    }
                    this.L$0 = w;
                    this.L$1 = h;
                    this.label = 2;
                    if (this.this$0.setSessionViewport(w.intValue(), h.intValue(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result2 = h;
                    return new BrowserActionResult("Viewport set to " + w + "x" + $result2 + " (session override)", false, null, null, null, null, null, null, 254, null);
                case 1:
                    ResultKt.throwOnFailure($result);
                    Pair<Integer, Integer> pairResolvedViewportSize2 = this.this$0.resolvedViewportSize();
                    return new BrowserActionResult("Viewport reset to default (" + pairResolvedViewportSize2.component1().intValue() + "x" + pairResolvedViewportSize2.component2().intValue() + ")", false, null, null, null, null, null, null, 254, null);
                case 2:
                    $result2 = (Integer) this.L$1;
                    w = (Integer) this.L$0;
                    ResultKt.throwOnFailure($result);
                    return new BrowserActionResult("Viewport set to " + w + "x" + $result2 + " (session override)", false, null, null, null, null, null, null, 254, null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleSetViewport(BrowserActionInput input, Continuation<? super BrowserActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C14422(input, this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveState() {
        String sid = this.sessionId;
        if (sid == null) {
            return;
        }
        try {
            File dir = new File(this.context.getFilesDir(), "browser_tabs");
            dir.mkdirs();
            File file = new File(dir, sid + ".json");
            JSONObject json = new JSONObject();
            JSONObject urlsJson = new JSONObject();
            for (Tab tab : this._tabs.getValue()) {
                String url = tab.getManager().getCurrentURL().getValue();
                if (url.length() > 0) {
                    urlsJson.put(String.valueOf(tab.getId()), url);
                }
            }
            for (Map.Entry<Integer, String> entry : this.savedURLs.entrySet()) {
                int id = entry.getKey().intValue();
                urlsJson.put(String.valueOf(id), entry.getValue());
            }
            json.put("tabURLs", urlsJson);
            json.put("selectedTabId", this._selectedTabId.getValue().intValue());
            if (this._sessionViewportWidth.getValue().intValue() > 0 && this._sessionViewportHeight.getValue().intValue() > 0) {
                json.put("sessionViewportWidth", this._sessionViewportWidth.getValue().intValue());
                json.put("sessionViewportHeight", this._sessionViewportHeight.getValue().intValue());
            }
            String string = json.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            FilesKt.writeText$default(file, string, null, 2, null);
        } catch (Exception e) {
            Log.w(TAG, "Failed to save tab state: " + e.getMessage());
        }
    }

    private final void loadSavedState() {
        String sid = this.sessionId;
        if (sid == null) {
            return;
        }
        try {
            File file = new File(this.context.getFilesDir(), "browser_tabs/" + sid + ".json");
            if (file.exists()) {
                JSONObject json = new JSONObject(FilesKt.readText$default(file, null, 1, null));
                JSONObject urlsJson = json.optJSONObject("tabURLs");
                if (urlsJson != null) {
                    Iterator<String> itKeys = urlsJson.keys();
                    while (itKeys.hasNext()) {
                        String key = itKeys.next();
                        Map<Integer, String> map = this.savedURLs;
                        Intrinsics.checkNotNull(key);
                        map.put(Integer.valueOf(Integer.parseInt(key)), urlsJson.getString(key));
                    }
                    this._selectedTabId.setValue(Integer.valueOf(json.optInt("selectedTabId", 0)));
                }
                int w = json.optInt("sessionViewportWidth", 0);
                int h = json.optInt("sessionViewportHeight", 0);
                if (w > 0 && h > 0) {
                    this._sessionViewportWidth.setValue(Integer.valueOf(w));
                    this._sessionViewportHeight.setValue(Integer.valueOf(h));
                    if (!this._tabs.getValue().isEmpty()) {
                        BuildersKt__Builders_commonKt.launch$default(this.evictionScope, null, null, new C14431(null), 3, null);
                    }
                }
            }
        } catch (Exception e) {
            Log.w(TAG, "Failed to load tab state: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserTabPool$loadSavedState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserTabPool.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool$loadSavedState$1", f = "BrowserTabPool.kt", i = {}, l = {1977}, m = "invokeSuspend", n = {}, s = {})
    static final class C14431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C14431(Continuation<? super C14431> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserTabPool.this.new C14431(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (BrowserTabPool.this.applyViewportToAllTabs(this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTabs() {
        this._tabs.setValue(CollectionsKt.toList(this._tabs.getValue()));
    }
}
